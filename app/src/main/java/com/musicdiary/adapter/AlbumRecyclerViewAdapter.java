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
import com.musicdiary.model.album.Album;

import java.util.List;

public class AlbumRecyclerViewAdapter extends RecyclerView.Adapter<AlbumRecyclerViewAdapter.ViewHolder> {

    public interface OnAlbumClickListener {
        void onAlbumItemClick(Album album);
        void onAlbumDeleteClick(Album album);
        //void onFavoriteButtonPressed(int position);
    }


    private final List<Album> albums;
    private Context context;
    private final OnAlbumClickListener onAlbumClickListener;

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        private final TextView textViewName;
        private final TextView textViewAlbumArtistName;
        private final FloatingActionButton buttonDelete;
        private final ImageView imageViewAlbumThumb;

        public ViewHolder(View view) {
            super(view);
            // Define click listener for the ViewHolder's View

            textViewName = view.findViewById(R.id.textViewAlbumName);
            textViewAlbumArtistName = view.findViewById(R.id.textViewAlbumArtistName);
            buttonDelete = view.findViewById(R.id.buttonDeleteAlbum);
            imageViewAlbumThumb = view.findViewById(R.id.imageViewAlbumThumb);

            view.setOnClickListener(this);
            getButtonDelete().setOnClickListener(this);
        }


        public TextView getTextViewName() {
            return textViewName;
        }
        public TextView getTextViewAlbumArtistName() {
            return textViewAlbumArtistName;
        }

        public ImageView getImageViewAlbumThumb() {
            return imageViewAlbumThumb;
        }

        public FloatingActionButton getButtonDelete() {
            return buttonDelete;
        }

        @Override
        public void onClick(View v) {
            if (v.getId() == R.id.buttonDeleteAlbum) {
                onAlbumClickListener.onAlbumDeleteClick(albums.get(getAdapterPosition()));
            } else {
                onAlbumClickListener.onAlbumItemClick(albums.get(getAdapterPosition()));
            }
        }
    }


    public AlbumRecyclerViewAdapter(List<Album> albums,
                                    OnAlbumClickListener onAlbumClickListener) {
        this.albums = albums;
        this.onAlbumClickListener = onAlbumClickListener;
    }

    // Create new views (invoked by the layout manager)
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        // Create a new view, which defines the UI of the list item
        View view = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.album_card, viewGroup, false);

        if (this.context == null) this.context = viewGroup.getContext();

        return new ViewHolder(view);
    }

    // Replace the contents of a view (invoked by the layout manager)
    @Override
    public void onBindViewHolder(ViewHolder viewHolder, final int position) {
        Album album = albums.get(position);

        viewHolder.getTextViewName().setText(album.getName());
        viewHolder.getTextViewAlbumArtistName().setText(album.getNameArtist());

        if (album.getInDiary()) {
            viewHolder.getButtonDelete().setImageResource(R.drawable.delete);
        }
        else {
            viewHolder.getButtonDelete().setImageResource(R.drawable.add);
        }

        Glide.with(context)
                .load(albums.get(position).getImageUrl())
                .placeholder(new ColorDrawable(context.getColor(R.color.main_grey)))
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .centerCrop()
                .dontAnimate()
                .into(viewHolder.getImageViewAlbumThumb());

    }


    // Return the size of your dataset (invoked by the layout manager)
    @Override
    public int getItemCount() {
        return albums.size();
    }
}
