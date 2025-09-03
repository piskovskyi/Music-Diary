package com.musicdiary.ui.list.album;


import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.carousel.HeroCarouselStrategy;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.musicdiary.R;
import com.musicdiary.adapter.AlbumRecyclerViewAdapter;
import com.musicdiary.databinding.FragmentAlbumListBinding;
import com.musicdiary.model.album.Album;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.model.Result;
import com.musicdiary.model.user.User;
import com.musicdiary.repository.album.AlbumRepository;
import com.musicdiary.repository.artist.ArtistRepository;
import com.musicdiary.service.ServiceLocator;
import com.musicdiary.ui.list.artist.ArtistViewModel;
import com.musicdiary.ui.list.artist.ArtistViewModelFactory;
import com.musicdiary.utils.Constants;
import com.musicdiary.utils.NetworkUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class AlbumListFragment extends Fragment {
    private List<Album> albums;
    private List<Album> albumsInDiary;
    private AlbumRecyclerViewAdapter adapter;
    private AlbumRecyclerViewAdapter adapterInDiary;
    private AlbumViewModel albumViewModel;
    private ArtistViewModel artistViewModel;
    private TextView labelAllAlbums;
    private SwipeRefreshLayout swipeRefreshLayout;
    private Artist selectedArtist;
    private RecyclerView recyclerView;
    private boolean stopped;
    private FragmentAlbumListBinding binding;


    public AlbumListFragment() {
        // Required empty public constructor
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        albums = new ArrayList<>();
        albumsInDiary = new ArrayList<>();
        stopped = false;

        AlbumRepository albumRepository =
                ServiceLocator.getInstance().getAlbumRepository(requireActivity().getApplication());
        ArtistRepository artistRepository =
                ServiceLocator.getInstance().getArtistRepository(requireActivity().getApplication());


        String currentUserId = ((User) Objects.requireNonNull(requireActivity()
                .getIntent().getParcelableExtra(Constants.CURRENT_USER_EXTRA_NAME))).getIdToken();

        albumViewModel = new ViewModelProvider(
                requireActivity(), new AlbumViewModelFactory(albumRepository, currentUserId))
                .get(AlbumViewModel.class);

        artistViewModel = new ViewModelProvider(
                requireActivity(), new ArtistViewModelFactory(artistRepository, currentUserId))
                .get(ArtistViewModel.class);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentAlbumListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        selectedArtist = artistViewModel.getSelectedArtist();
        albums = new ArrayList<>();
        albumsInDiary = new ArrayList<>();

        FloatingActionButton addButton = binding.buttonAddAlbum;
        swipeRefreshLayout = binding.swiperefresh;

        swipeRefreshLayout.setOnRefreshListener(this::updateAlbumLists);

        addButton.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isInsert", true);
            Navigation.findNavController(view).navigate(R.id.action_listFragment_to_addAlbumFragment, bundle);
        });



        setList(view);

    }

    @SuppressLint("NotifyDataSetChanged")
    public void setList(View view){

        labelAllAlbums = binding.textViewLabelOnlineAlbums;

        recyclerView = binding.recyclerViewAlbums;
        recyclerView.setLayoutManager(new CarouselLayoutManager(new HeroCarouselStrategy()));
        recyclerView.setItemViewCacheSize(10);

        if (selectedArtist != null) {
            labelAllAlbums.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.VISIBLE);

        } else {
            labelAllAlbums.setVisibility(View.INVISIBLE);
            recyclerView.setVisibility(View.INVISIBLE);
        }

        adapter = new AlbumRecyclerViewAdapter(albums, new AlbumRecyclerViewAdapter.OnAlbumClickListener() {
            @Override
            public void onAlbumItemClick(Album album) {
                Bundle bundle = new Bundle();
                bundle.putParcelable(Constants.CURRENT_ALBUM_EXTRA_NAME, album);
                bundle.putBoolean("isInsert", false);
                Navigation.findNavController(view).navigate(R.id.action_listFragment_to_addAlbumFragment, bundle);
            }

            @Override
            public void onAlbumDeleteClick(Album album) {
                if (album.getInDiary()) {
                    albumViewModel.deleteAlbum(album);
                }
                else {
                    album.setInDiary(true);
                    albumViewModel.updateAlbum(album);
                }
            }
        });

        recyclerView.setAdapter(adapter);

        MutableLiveData<Result> albumAllMutableLiveData = albumViewModel.getAlbumAllMutableLiveData();
        albumAllMutableLiveData.observe(getViewLifecycleOwner(),
                result -> {

                    if (result.isSuccess()) {
                        swipeRefreshLayout.setRefreshing(false);
                        this.albums.clear();

                        List<Album> albumsReturned = ((Result.AlbumSuccess) result).getData().getAlbums();
                        if (albumsReturned != null) {
                            this.albums.addAll(albumsReturned);
                        }

                        adapter.notifyDataSetChanged();
                    } else {
                        Snackbar.make(view,
                                ((Result.Error) result).getMessage(),
                                Snackbar.LENGTH_SHORT).show();
                    }
                });


        RecyclerView recyclerViewInDiary = binding.recyclerViewAlbumsInDiary;
        recyclerViewInDiary.setLayoutManager(new CarouselLayoutManager(new HeroCarouselStrategy()));
        recyclerViewInDiary.setItemViewCacheSize(10);

        adapterInDiary = new AlbumRecyclerViewAdapter(albumsInDiary, new AlbumRecyclerViewAdapter.OnAlbumClickListener() {
            @Override
            public void onAlbumItemClick(Album album) {
                Bundle bundle = new Bundle();
                bundle.putParcelable(Constants.CURRENT_ALBUM_EXTRA_NAME, album);
                bundle.putBoolean("isInsert", false);
                Navigation.findNavController(view).navigate(R.id.action_listFragment_to_addAlbumFragment, bundle);
            }

            @Override
            public void onAlbumDeleteClick(Album album) {
                if (album.getInDiary()) {
                    albumViewModel.deleteAlbum(album);
                }
                else {
                    Album albumNew = new Album(album); // Creates a copy
                    albumNew.setInDiary(true);
                    albumViewModel.updateAlbum(albumNew);
                }

            }
        });


        recyclerViewInDiary.setAdapter(adapterInDiary);

        MutableLiveData<Result> albumInDiaryMutableLiveData = albumViewModel.getAlbumInDiaryMutableLiveData();
        albumInDiaryMutableLiveData.observe(getViewLifecycleOwner(),
                result -> {

                    if (result.isSuccess()) {
                        swipeRefreshLayout.setRefreshing(false);
                        this.albumsInDiary.clear();

                        List<Album> albumsReturned = ((Result.AlbumSuccess) result).getData().getAlbums();
                        if (albumsReturned != null) {
                            this.albumsInDiary.addAll(albumsReturned);
                        }

                        adapterInDiary.notifyDataSetChanged();
                    } else {
                        Snackbar.make(view,
                                ((Result.Error) result).getMessage(),
                                Snackbar.LENGTH_SHORT).show();
                    }
                });


        MutableLiveData<Result> albumOperationsMutableLiveData = albumViewModel.getAlbumOperationsMutableLiveData();
        albumOperationsMutableLiveData.observe(getViewLifecycleOwner(), result -> {
            if (result.isSuccess()) {
                updateAlbumLists();
            }
            else {
                if (isVisible()) {
                    Snackbar.make(view,
                            ((Result.Error) result).getMessage(),
                            Snackbar.LENGTH_SHORT).show();
                }
            }
        });

        updateAlbumLists();
    }


    @Override
    public void onResume() {
        super.onResume();

        selectedArtist = artistViewModel.getSelectedArtist();
        if (stopped) {

            if (selectedArtist != null) {
                labelAllAlbums.setVisibility(View.VISIBLE);
                recyclerView.setVisibility(View.VISIBLE);
            } else {
                labelAllAlbums.setVisibility(View.INVISIBLE);
                recyclerView.setVisibility(View.INVISIBLE);
            }
            updateAlbumLists();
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

    public void updateAlbumLists() {
        if (selectedArtist == null) {
            albumViewModel.getInDiaryAlbums();
        }
        else {
            albumViewModel.getAlbumsByArtist(selectedArtist, NetworkUtil.isInternetAvailable(requireContext()));
            albumViewModel.getInDiaryAlbumsByArtist(selectedArtist);
        }
    }
}

