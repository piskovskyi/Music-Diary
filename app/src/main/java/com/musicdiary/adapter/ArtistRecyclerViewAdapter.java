package com.musicdiary.adapter;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.musicdiary.R;
import com.musicdiary.model.artist.Artist;

import java.util.List;

public class ArtistRecyclerViewAdapter extends RecyclerView.Adapter<ArtistRecyclerViewAdapter.ViewHolder> {

    public interface OnArtistClickListener {
        void onArtistItemClick(Artist artist);
        void onArtistSelectClick(Artist artist, FloatingActionButton fab);
        void onArtistDeleteClick(Artist artist);

        //void onFavoriteButtonPressed(int position);
    }


    private final List<Artist> artists;
    private Context context;
    private int selectedArtistPosition;
    private final OnArtistClickListener onArtistClickListener;

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        private final TextView textViewName;
        private final TextView textViewGenre;
        private final FloatingActionButton buttonSelect;
        private final FloatingActionButton buttonDelete;
        private final ImageView imageViewArtistThumb;

        public ViewHolder(View view) {
            super(view);
            // Define click listener for the ViewHolder's View

            textViewName = view.findViewById(R.id.textViewName);
            textViewGenre = view.findViewById(R.id.textViewGenre);
            buttonSelect = view.findViewById(R.id.buttonSelectArtist);
            buttonDelete = view.findViewById(R.id.buttonDeleteArtist);
            imageViewArtistThumb = view.findViewById(R.id.imageViewArtistThumb);

            view.setOnClickListener(this);
            getButtonSelect().setOnClickListener(this);
            getButtonDelete().setOnClickListener(this);
        }


        public TextView getTextViewName() {
            return textViewName;
        }
        public TextView getTextViewGenre() {
            return textViewGenre;
        }

        public ImageView getImageViewArtistThumb() {
            return imageViewArtistThumb;
        }

        public FloatingActionButton getButtonSelect() {
            return buttonSelect;
        }

        public FloatingActionButton getButtonDelete() {
            return buttonDelete;
        }

        @Override
        public void onClick(View v) {
            if (v.getId() == R.id.buttonSelectArtist) {
                int pos = getAdapterPosition();
                int prevPos = selectedArtistPosition;

                if (pos == prevPos) {
                    selectedArtistPosition = -1;
                }
                else{
                    selectedArtistPosition = pos;
                    notifyItemChanged(pos);
                }

                if (prevPos != -1) {
                    notifyItemChanged(prevPos);
                }

                onArtistClickListener.onArtistSelectClick(artists.get(pos), buttonSelect);
            }
            else if (v.getId() == R.id.buttonDeleteArtist) {
                int pos = getAdapterPosition();
                onArtistClickListener.onArtistDeleteClick(artists.get(pos));
            }
            else {
                onArtistClickListener.onArtistItemClick(artists.get(getAdapterPosition()));
            }
        }
    }


    public ArtistRecyclerViewAdapter(List<Artist> artists,
                                     OnArtistClickListener onArtistClickListener) {
        this.artists = artists;
        this.onArtistClickListener = onArtistClickListener;
        this.selectedArtistPosition = -1;
    }

    // Create new views (invoked by the layout manager)
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        // Create a new view, which defines the UI of the list item
        View view = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.artist_card, viewGroup, false);

        if (this.context == null) this.context = viewGroup.getContext();

        return new ViewHolder(view);
    }

    // Replace the contents of a view (invoked by the layout manager)
    @Override
    public void onBindViewHolder(ViewHolder viewHolder, final int position) {

        viewHolder.getTextViewName().setText(artists.get(position).getName());
        viewHolder.getTextViewGenre().setText(artists.get(position).getGenre());

        Glide.with(context)
                .load(artists.get(position).getImageUrl())
                .placeholder(new ColorDrawable(context.getColor(R.color.main_grey)))
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .into(viewHolder.getImageViewArtistThumb());

        if (position == selectedArtistPosition) {
            viewHolder.getButtonSelect().setImageResource(R.drawable.checked);
        }
        else{
            viewHolder.getButtonSelect().setImageResource(R.drawable.unchecked);
        }
    }

    // Return the size of your dataset (invoked by the layout manager)
    @Override
    public int getItemCount() {
        return artists.size();
    }

    public void setSelectedArtistPosition(int selectedArtistPosition) {
        this.selectedArtistPosition = selectedArtistPosition;
    }
}
