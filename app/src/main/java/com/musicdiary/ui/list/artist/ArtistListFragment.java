package com.musicdiary.ui.list.artist;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.carousel.FullScreenCarouselStrategy;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.tabs.TabLayout;
import com.musicdiary.R;
import com.musicdiary.adapter.ArtistRecyclerViewAdapter;
import com.musicdiary.databinding.FragmentArtistListBinding;
import com.musicdiary.model.artist.Artist;
import com.musicdiary.model.Result;
import com.musicdiary.model.user.User;
import com.musicdiary.repository.artist.ArtistRepository;
import com.musicdiary.service.ServiceLocator;
import com.musicdiary.ui.list.ListFragment;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ArtistListFragment extends Fragment {

    private boolean stopped;
    private RecyclerView recyclerView;
    private List<Artist> artists;
    private ArtistRecyclerViewAdapter adapter;
    private ArtistViewModel artistViewModel;
    private TabLayout.Tab artistTab;
    private FragmentArtistListBinding binding;

    public ArtistListFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        stopped = false;

        artists = new ArrayList<>();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentArtistListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ArtistRepository artistRepository =
                ServiceLocator.getInstance().getArtistRepository(requireActivity().getApplication());

        String currentUserId = ((User) Objects.requireNonNull(requireActivity().getIntent().getParcelableExtra("user"))).getIdToken();

        artistViewModel = new ViewModelProvider(
                requireActivity(), new ArtistViewModelFactory(artistRepository, currentUserId))
                .get(ArtistViewModel.class);

        artists = new ArrayList<>();
        artistTab = ((ListFragment) getParentFragment()).getTabLayout().getTabAt(0);

        FloatingActionButton addButton = view.findViewById(R.id.buttonAddArtist);

        addButton.setOnClickListener(v -> {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isInsert", true);
            Navigation.findNavController(view).navigate(R.id.action_listFragment_to_addArtistFragment, bundle);
        });

        setRecyclerView(view);
        attachObserver(view);
        artistViewModel.getAllArtists("");

    }

    public void setRecyclerView(View view){
        recyclerView = view.findViewById(R.id.recyclerViewPreferences);
        recyclerView.setLayoutManager(new CarouselLayoutManager(new FullScreenCarouselStrategy()));
        artists = new ArrayList<>();
        adapter = new ArtistRecyclerViewAdapter(artists, new ArtistRecyclerViewAdapter.OnArtistClickListener() {
            @Override
            public void onArtistItemClick(Artist artist) {
                Bundle bundle = new Bundle();
                bundle.putParcelable("artist", artist);
                bundle.putBoolean("isInsert", false);
                Navigation.findNavController(view).navigate(R.id.action_listFragment_to_addArtistFragment, bundle);
            }

            @Override
            public void onArtistSelectClick(Artist artist, FloatingActionButton fab) {
                Artist selectedArtist = artistViewModel.getSelectedArtist();
                if (selectedArtist != null && selectedArtist.equals(artist)) {
                    fab.setImageResource(R.drawable.unchecked);
                    artistViewModel.setSelectedArtist(null);
                    artistTab.setText(getString(R.string.artist));
                }
                else {
                    fab.setImageResource(R.drawable.checked);
                    artistViewModel.setSelectedArtist(artist);
                    artistTab.setText(getString(R.string.artist_tab_placeholder, artist.getName()));
                }
            }

            @Override
            public void onArtistDeleteClick(Artist artist) {

                artistViewModel.deleteArtist(artist);
                int pos = artists.indexOf(artist);
                artists.remove(artist);
                adapter.notifyItemRemoved(pos);
            }
        });

        selectArtist();
        recyclerView.setAdapter(adapter);
    }

    @SuppressLint("NotifyDataSetChanged")
    public void attachObserver(View view) {
        MutableLiveData<Result> artistMutableLiveData = artistViewModel.getArtistAllMutableLiveData();
        if (!artistMutableLiveData.hasObservers()){
            artistMutableLiveData.observe(getViewLifecycleOwner(),
                    result -> {
                        if (result.isSuccess()) {
                            this.artists.clear();
                            this.artists.addAll(((Result.ArtistSuccess) result).getData().getArtists());
                            adapter.notifyDataSetChanged();
                            recyclerView.setVisibility(View.VISIBLE);
                        } else {
                            Snackbar.make(view,
                                    ((Result.Error) result).getMessage(),
                                    Snackbar.LENGTH_SHORT).show();
                        }
                    });
        }
    }


    @Override
    public void onResume() {
        super.onResume();

        selectArtist();

        if (stopped){
            attachObserver(requireView());
            artistViewModel.getAllArtists("");
            stopped = false;
        }
    }


    @Override
    public void onStop() {
        super.onStop();
        stopped = true;
    }

    public void selectArtist() {
        Artist selectedArtist = artistViewModel.getSelectedArtist();
        int selectedArtistPosition = artists.indexOf(selectedArtist);
        adapter.setSelectedArtistPosition(selectedArtistPosition);
        adapter.notifyItemChanged(selectedArtistPosition);
    }
}