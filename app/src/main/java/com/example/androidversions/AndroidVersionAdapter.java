package com.example.androidversions;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.VersionViewHolder> {

    public interface OnItemClickListener {
        void onItemClick(AndroidVersion version);
    }

    private final List<AndroidVersion> versionList;
    private final OnItemClickListener listener;

    public AndroidVersionAdapter(List<AndroidVersion> versionList, OnItemClickListener listener) {
        this.versionList = versionList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.version_item, parent, false);
        return new VersionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
        AndroidVersion current = versionList.get(position);

        holder.imageView.setImageResource(current.getImageResId());
        holder.codeNameText.setText(current.getCodeName());
        holder.versionText.setText(current.getVersion());

        if (position % 2 == 0) {
            holder.cardView.setCardBackgroundColor(Color.parseColor("#EADDFF"));
        } else {
            holder.cardView.setCardBackgroundColor(Color.parseColor("#FFFFFF"));
        }

        holder.codeNameText.setTextColor(Color.parseColor("#1D1B20"));
        holder.versionText.setTextColor(Color.parseColor("#49454F"));

        holder.cardView.setOnClickListener(v -> listener.onItemClick(current));
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }

    public static class VersionViewHolder extends RecyclerView.ViewHolder {
        MaterialCardView cardView;
        ImageView imageView;
        TextView codeNameText;
        TextView versionText;

        public VersionViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = (MaterialCardView) itemView;
            imageView = itemView.findViewById(R.id.version_image);
            codeNameText = itemView.findViewById(R.id.code_name_text);
            versionText = itemView.findViewById(R.id.version_number_text);
        }
    }
}