package com.musicdiary.ui.article;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Handler;
import android.os.Looper;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.android.material.snackbar.Snackbar;
import com.musicdiary.R;
import com.musicdiary.adapter.ArticleRecyclerViewAdapter;
import com.musicdiary.databinding.FragmentNewsBinding;
import com.musicdiary.model.article.Article;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.model.Result;
import com.musicdiary.model.user.User;
import com.musicdiary.repository.artist.ArtistRepository;
import com.musicdiary.repository.news.ArticleRepository;
import com.musicdiary.service.ServiceLocator;
import com.musicdiary.ui.list.artist.ArtistViewModel;
import com.musicdiary.ui.list.artist.ArtistViewModelFactory;
import com.musicdiary.utils.Constants;
import com.musicdiary.utils.NetworkUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class NewsFragment extends Fragment{

    private RecyclerView recyclerViewNews;
    private CircularProgressIndicator progressIndicatorNews;
    private List<Article> articles;
    private ArticleRecyclerViewAdapter adapter;

    private ArticleViewModel articleViewModel;
    private ArtistViewModel artistViewModel;

    private FragmentNewsBinding binding;

    public NewsFragment() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        String currentUserId = ((User) Objects.requireNonNull(requireActivity()
                .getIntent().getParcelableExtra(Constants.CURRENT_USER_EXTRA_NAME))).getIdToken();

        ArticleRepository articleRepository =
                ServiceLocator.getInstance().getArticleRepository(
                        requireActivity().getApplication(),
                        requireActivity().getApplication().getResources().getString(R.string.mode)
                                .equalsIgnoreCase(Constants.DEBUG_MODE)
                );
        ArtistRepository artistRepository = ServiceLocator.getInstance()
                        .getArtistRepository(requireActivity().getApplication());



        articleViewModel = new ViewModelProvider(
                requireActivity(), new ArticleViewModelFactory(articleRepository))
                .get(ArticleViewModel.class);

        artistViewModel = new ViewModelProvider(
                requireActivity(), new ArtistViewModelFactory(artistRepository, currentUserId))
                .get(ArtistViewModel.class);

        articles = new ArrayList<>();

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentNewsBinding.inflate(inflater, container, false);
        View view = binding.getRoot();

        String currentUserId = ((User) Objects.requireNonNull(requireActivity()
                .getIntent().getParcelableExtra(Constants.CURRENT_USER_EXTRA_NAME))).getIdToken();

        recyclerViewNews = binding.recyclerViewNews;
        progressIndicatorNews = binding.progressIndicatorNews;
        FrameLayout noInternetView = binding.noInternetMessage;

        progressIndicatorNews.setVisibility(View.VISIBLE);

        recyclerViewNews.setLayoutManager(new LinearLayoutManager(view.getContext()));
        articles = new ArrayList<>();
        adapter = new ArticleRecyclerViewAdapter(articles, this::showDialogArticle);

        recyclerViewNews.setAdapter(adapter);

        if (!NetworkUtil.isInternetAvailable(requireContext())) {
            noInternetView.setVisibility(View.VISIBLE);
            noInternetView.bringToFront();
            new Handler(Looper.getMainLooper()).postDelayed(() -> noInternetView.setVisibility(View.GONE), 3000);
        }

        MutableLiveData<Result> articlesMutableLiveData = articleViewModel.getArticleMutableLiveData();

        articlesMutableLiveData.observe(getViewLifecycleOwner(),
            result -> {
                if (result.isSuccess()) {
                    int initialSize = this.articles.size();
                    this.articles.clear();

                    List<Article> articlesRetrieved = ((Result.ArticleSuccess) result).getData().getArticles();
                    articlesRetrieved = articlesRetrieved.subList(0, Math.min(10, articlesRetrieved.size()));
                    this.articles.addAll(articlesRetrieved);
                    adapter.notifyItemRangeRemoved(0, initialSize);
                    adapter.notifyItemRangeInserted(0, this.articles.size());
                    recyclerViewNews.setVisibility(View.VISIBLE);
                    progressIndicatorNews.setVisibility(View.GONE);

                    if (isVisible()) {
                        if (((Result.ArticleSuccess) result).isFromRemote()) {
                            Snackbar.make(view,
                                    requireContext().getString(R.string.retrieved_online),
                                    Snackbar.LENGTH_SHORT).show();
                        }
                        else {
                            Snackbar.make(view,
                                    requireContext().getString(R.string.retrieved_offline),
                                    Snackbar.LENGTH_SHORT).show();
                        }
                    }

                } else {
                    if (isVisible()) {
                        Snackbar.make(view,
                                getString(R.string.error_retrieving_news),
                                Snackbar.LENGTH_SHORT).show();
                    }
                }
            });


        Artist artist = artistViewModel.getSelectedArtist();
        TextView newsRelatedTextView = binding.textViewNewsRelated;

        if (artist == null) {
            articleViewModel.getArticles(currentUserId, getString(R.string.us), NetworkUtil.isInternetAvailable(requireContext()));
            newsRelatedTextView.setText(getString(R.string.news_label, getString(R.string.all_artists)));
        }
        else {
            articleViewModel.getArticlesByArtist(currentUserId, getString(R.string.us), NetworkUtil.isInternetAvailable(requireContext()), artist);
            newsRelatedTextView.setText(getString(R.string.news_label, artist.getName()));
        }


        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
    }

    public void showDialogArticle(Article article) {
        String message = "";

        if (article.getContent() != null && !article.getContent().isEmpty()) {
            message = article.getContent();
        }

        if ((message.isEmpty() || message.equals(requireContext().getString(R.string.null_string)))
                && article.getDescription() != null) {
            message = article.getDescription();
        }

        if (message == null || message.trim().isEmpty() ||
                message.equals(requireContext().getString(R.string.null_string))) {
            message = requireContext().getString(R.string.no_content_available);
        }

        // Creates a TextView
        TextView messageView = new TextView(requireContext());
        int padding = (int) (16 * requireContext().getResources().getDisplayMetrics().density);
        messageView.setPadding(padding, padding, padding, padding);
        messageView.setText(message);
        messageView.setTextSize(16);
        messageView.setLineSpacing(1.2f, 1.2f);
        messageView.setVerticalScrollBarEnabled(true);
        messageView.setMovementMethod(new ScrollingMovementMethod());


        new AlertDialog.Builder(requireContext())
                .setTitle(article.getTitle() != null ? article.getTitle() : getString(R.string.article))
                .setView(messageView)
                .setPositiveButton(R.string.ok, null)
                .show();
    }
}