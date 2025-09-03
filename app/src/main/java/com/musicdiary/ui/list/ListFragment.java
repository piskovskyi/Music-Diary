package com.musicdiary.ui.list;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.musicdiary.R;
import com.musicdiary.adapter.ListsCollectionAdapter;
import com.musicdiary.databinding.FragmentListBinding;


public class ListFragment extends Fragment {

    ListsCollectionAdapter listsCollectionAdapter;
    ViewPager2 viewPager;
    private FragmentListBinding binding;

    public ListFragment() {
        // Required empty public constructor
    }



    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentListBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TabLayout listTabLayout = binding.tabLayoutList;


        listsCollectionAdapter = new ListsCollectionAdapter(this);
        viewPager = binding.viewPagerLists;
        viewPager.setAdapter(listsCollectionAdapter);
        viewPager.setUserInputEnabled(false);

        String[] tabs = {getString(R.string.artist), getString(R.string.album), getString(R.string.trend)};

        new TabLayoutMediator(listTabLayout, viewPager,
                (tab, position) -> tab.setText(tabs[position])
        ).attach();


    }

    public TabLayout getTabLayout() {
        return binding.tabLayoutList;
    }
}