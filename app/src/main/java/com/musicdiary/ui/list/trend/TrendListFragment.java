package com.musicdiary.ui.list.trend;


import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.carousel.FullScreenCarouselStrategy;
import com.google.android.material.snackbar.Snackbar;
import com.musicdiary.R;
import com.musicdiary.adapter.TrendRecyclerViewAdapter;
import com.musicdiary.databinding.FragmentTrendListBinding;
import com.musicdiary.model.trend.Trend;
import com.musicdiary.model.Result;
import com.musicdiary.model.user.User;
import com.musicdiary.repository.trend.TrendRepository;
import com.musicdiary.service.ServiceLocator;
import com.musicdiary.utils.NetworkUtil;
import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class TrendListFragment extends Fragment {
    private List<Trend> trends;
    private TrendViewModel trendViewModel;
    private SwipeRefreshLayout swipeRefreshLayout;
    private TrendRecyclerViewAdapter adapter;
    private FragmentTrendListBinding binding;

    private boolean stopped;


    public TrendListFragment() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        trends = new ArrayList<>();

        TrendRepository trendRepository =
                ServiceLocator.getInstance().getTrendRepository(requireActivity().getApplication());

        String currentUserId = ((User) Objects.requireNonNull(requireActivity().getIntent().getParcelableExtra("user"))).getIdToken();

        trendViewModel = new ViewModelProvider(
                requireActivity(), new TrendViewModelFactory(trendRepository, currentUserId))
                .get(TrendViewModel.class);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentTrendListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        trends = new ArrayList<>();

        swipeRefreshLayout = binding.swiperefresh;
        FrameLayout noInternetView = binding.noInternetMessage;


        swipeRefreshLayout.setOnRefreshListener(() ->
                trendViewModel.getAllTrends(NetworkUtil.isInternetAvailable(requireContext())));

        if (!NetworkUtil.isInternetAvailable(requireContext())) {
            noInternetView.setVisibility(View.VISIBLE);
            noInternetView.bringToFront();
            new Handler(Looper.getMainLooper()).postDelayed(() ->
                    noInternetView.setVisibility(View.GONE), 3000);
        }

        setList(view);

    }

    @SuppressLint("NotifyDataSetChanged")
    public void setList(View view){

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        TextView lastUpdatedTextView = binding.textViewTrendLastUpdate;
        RecyclerView recyclerView = binding.recyclerViewTrends;
        recyclerView.setLayoutManager(new CarouselLayoutManager(new FullScreenCarouselStrategy(), RecyclerView.VERTICAL));
        recyclerView.setItemViewCacheSize(10);


        adapter = new TrendRecyclerViewAdapter(trends, trend -> trendViewModel.deleteTrend(trend));

        recyclerView.setAdapter(adapter);

        MutableLiveData<Result> trendAllMutableLiveData = trendViewModel.getTrendAllMutableLiveData();
        trendAllMutableLiveData.observe(getViewLifecycleOwner(),
                result -> {

                    if (result.isSuccess()) {
                        swipeRefreshLayout.setRefreshing(false);
                        this.trends.clear();

                        List<Trend> trendsReturned = ((Result.TrendSuccess) result).getData().getTrends();
                        if (trendsReturned != null) {
                            this.trends.addAll(trendsReturned);
                        }

                        adapter.notifyDataSetChanged();

                        SharedPreferences sharedPreferences = requireContext().getSharedPreferences("app_prefs", Context.MODE_PRIVATE);

                        if (((Result.TrendSuccess) result).isFromRemote()) {

                            String datetime = sdf.format(Calendar.getInstance().getTime());
                            sharedPreferences.edit().putString("trends_last_update", datetime).apply();
                            lastUpdatedTextView.setText(getString(R.string.last_update_label, datetime));

                            if (isVisible()) {
                                Snackbar.make(view,
                                        "Retrieved online",
                                        Snackbar.LENGTH_SHORT).show();
                            }
                        }
                        else {

                            String datetime = sharedPreferences.getString("trends_last_update", "Not retrieved yet");
                            lastUpdatedTextView.setText(getString(R.string.last_update_label, datetime));

                            if (isVisible()) {
                            Snackbar.make(view,
                                    "Retrieved offline",
                                    Snackbar.LENGTH_SHORT).show();
                            }
                        }

                    } else {
                        if (isVisible()) {
                            Snackbar.make(view,
                                    ((Result.Error) result).getMessage(),
                                    Snackbar.LENGTH_SHORT).show();
                        }
                    }
                });


        MutableLiveData<Result> trendOperationsMutableLiveData = trendViewModel.getTrendOperationsMutableLiveData();
        trendOperationsMutableLiveData.observe(getViewLifecycleOwner(), result -> {
            if (result.isSuccess()) {
                trendViewModel.getAllTrends(NetworkUtil.isInternetAvailable(requireContext()));
            }
            else {
                if (isVisible()) {
                    Snackbar.make(view,
                            ((Result.Error) result).getMessage(),
                            Snackbar.LENGTH_SHORT).show();
                }
            }
        });

        trendViewModel.getAllTrends(NetworkUtil.isInternetAvailable(requireContext()));
    }


    @Override
    public void onResume() {
        super.onResume();

        if (stopped) {
            trendViewModel.getAllTrends(NetworkUtil.isInternetAvailable(requireContext()));
            stopped = false;
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        stopped = true;
    }

    @Override
    public void onStop() {
        super.onStop();
        stopped = true;
    }
}

