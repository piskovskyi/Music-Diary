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
import com.musicdiary.model.trend.Trend;

import java.util.List;

public class TrendRecyclerViewAdapter extends RecyclerView.Adapter<TrendRecyclerViewAdapter.ViewHolder> {

    public interface OnTrendClickListener {
        void onTrendDeleteClick(Trend trend);
    }


    private final List<Trend> trends;
    private Context context;
    private final OnTrendClickListener onTrendClickListener;

    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        private final TextView textViewName;
        private final TextView textViewTrendArtistName;
        private final FloatingActionButton buttonDelete;
        private final ImageView imageViewTrendThumb;

        public ViewHolder(View view) {
            super(view);
            // Define click listener for the ViewHolder's View

            textViewName = view.findViewById(R.id.textViewTrendAlbumName);
            textViewTrendArtistName = view.findViewById(R.id.textViewTrendArtistName);
            buttonDelete = view.findViewById(R.id.buttonDeleteTrend);
            imageViewTrendThumb = view.findViewById(R.id.imageViewTrendThumb);

            //view.setOnClickListener(this);
            getButtonDelete().setOnClickListener(this);
        }


        public TextView getTextViewName() {
            return textViewName;
        }
        public TextView getTextViewTrendArtistName() {
            return textViewTrendArtistName;
        }
        public ImageView getImageViewTrendThumb() {
            return imageViewTrendThumb;
        }
        public FloatingActionButton getButtonDelete() {
            return buttonDelete;
        }

        @Override
        public void onClick(View v) {
            onTrendClickListener.onTrendDeleteClick(trends.get(getAdapterPosition()));
        }
    }


    public TrendRecyclerViewAdapter(List<Trend> trends,
                                    OnTrendClickListener onTrendClickListener) {
        this.trends = trends;
        this.onTrendClickListener = onTrendClickListener;
    }

    // Create new views (invoked by the layout manager)
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        // Create a new view, which defines the UI of the list item
        View view = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.trend_card, viewGroup, false);

        if (this.context == null) this.context = viewGroup.getContext();

        return new ViewHolder(view);
    }

    // Replace the contents of a view (invoked by the layout manager)
    @Override
    public void onBindViewHolder(ViewHolder viewHolder, final int position) {
        Trend trend = trends.get(position);

        viewHolder.getTextViewName().setText(trend.getNameAlbum());
        viewHolder.getTextViewTrendArtistName().setText(trend.getNameArtist());

        Glide.with(context)
                .load(trends.get(position).getImageAlbumUrl())
                .placeholder(new ColorDrawable(context.getColor(R.color.main_grey)))
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .centerCrop()
                .dontAnimate()
                .into(viewHolder.getImageViewTrendThumb());

    }


    // Return the size of your dataset (invoked by the layout manager)
    @Override
    public int getItemCount() {
        return trends.size();
    }
}
