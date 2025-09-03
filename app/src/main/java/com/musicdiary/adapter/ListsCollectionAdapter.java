package com.musicdiary.adapter;


import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.musicdiary.ui.list.album.AlbumListFragment;
import com.musicdiary.ui.list.artist.ArtistListFragment;
import com.musicdiary.ui.list.trend.TrendListFragment;

public class ListsCollectionAdapter extends FragmentStateAdapter {
    public ListsCollectionAdapter(Fragment fragment) {
        super(fragment);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {

        Fragment fragment = new ArtistListFragment();
        Bundle args = new Bundle();

        switch(position) {

            case 0:
                fragment = new ArtistListFragment();
                break;
            case 1:
                fragment = new AlbumListFragment();
                // args.putInt(DemoObjectFragment.ARG_OBJECT, position + 1);
                break;
            case 2:
                fragment = new TrendListFragment();
                break;


        }

        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
