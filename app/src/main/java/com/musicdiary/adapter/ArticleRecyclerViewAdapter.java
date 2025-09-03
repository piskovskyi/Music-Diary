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
import com.musicdiary.R;
import com.musicdiary.model.article.Article;
import java.util.List;

public class ArticleRecyclerViewAdapter extends RecyclerView.Adapter<ArticleRecyclerViewAdapter.ViewHolder> {

    public interface OnArticleClickListener {
        void onArticleItemClick(Article article);
    }

    private final List<Article> articles;
    private Context context;
    private final OnArticleClickListener onArticleClickListener;


    public class ViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
        private final TextView textViewTitle;
        private final TextView textViewAuthor;
        private final TextView textViewArtist;
        private final ImageView imageViewArticle;

        public ViewHolder(View view) {
            super(view);
            // Define click listener for the ViewHolder's View

            textViewTitle = view.findViewById(R.id.textViewTitle);
            textViewAuthor = view.findViewById(R.id.textViewAuthor);
            textViewArtist = view.findViewById(R.id.textViewNewsArtist);
            imageViewArticle = view.findViewById(R.id.articleImageView);

            view.setOnClickListener(this);
        }


        public TextView getTextViewTitle() {
            return textViewTitle;
        }
        public TextView getTextViewAuthor() {
            return textViewAuthor;
        }
        public TextView getTextViewArtist() {return textViewArtist;}
        public ImageView getImageViewArticle() {return imageViewArticle;}

        @Override
        public void onClick(View v) {
            onArticleClickListener.onArticleItemClick(articles.get(getAdapterPosition()));
        }
    }


    public ArticleRecyclerViewAdapter(List<Article> articles,
                                      OnArticleClickListener onArticleClickListener) {
        this.articles = articles;
        this.onArticleClickListener = onArticleClickListener;

    }

    // Create new views (invoked by the layout manager)
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        // Create a new view, which defines the UI of the list item
        View view = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.article_card, viewGroup, false);

        if (this.context == null) this.context = viewGroup.getContext();

        return new ViewHolder(view);
    }

    // Replace the contents of a view (invoked by the layout manager)
    @Override
    public void onBindViewHolder(ViewHolder viewHolder, final int position) {

        viewHolder.getTextViewAuthor().setText(articles.get(position).getAuthor());
        viewHolder.getTextViewTitle().setText(articles.get(position).getTitle());
        viewHolder.getTextViewArtist().setText(viewHolder.getTextViewArtist().getContext()
                .getString(R.string.related_to,articles.get(position).getArtistName()));


        Glide.with(context)
                .load(articles.get(position).getUrlToImage())
                .placeholder(new ColorDrawable(context.getColor(R.color.main_grey)))
                .diskCacheStrategy(DiskCacheStrategy.ALL)
                .centerCrop()
                .into(viewHolder.getImageViewArticle());

    }

    // Return the size of your dataset (invoked by the layout manager)
    @Override
    public int getItemCount() {
        return articles.size();
    }
}
