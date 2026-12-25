package com.svalerojgb.otodama.adapter;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import com.svalerojgb.otodama.R;
import com.svalerojgb.otodama.domain.EmotionSummary;
import com.svalerojgb.otodama.domain.Song;
import com.svalerojgb.otodama.view.DetailSongView;

import java.util.List;

public class SongAdapter extends RecyclerView.Adapter<SongAdapter.SongHolder> {
    private final Context context;
    private final List<Song> songs;

    public SongAdapter(Context context, List<Song> songs) {
        this.context = context;
        this.songs = songs;
    }

    @NonNull
    @Override
    public SongAdapter.SongHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_song, parent, false);
        return new SongHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SongHolder holder, int position) {
        Song song = songs.get(position);
        // todo: cargar song.getCoverUrl() con Glide/Picasso (Extra #5)
        holder.ivCover.setImageResource(R.drawable.refuge);
        holder.tvTitle.setText(song.getTitle());
        holder.tvArtist.setText(song.getArtistName());

        setVisibilityChip(holder.chipVisibility, Boolean.TRUE.equals(song.getIsPublic()));
        setEmotionChip(holder.chipEmotion, song.getEmotion());

        // al pulsar la tarjeta abre el detalle pasandole el id de la cancion
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailSongView.class);
            intent.putExtra("songId", song.getId());
            context.startActivity(intent);
        });
    }

    // cambia texto, icono y colores del chip segun si la cancion es publica o privada
    private void setVisibilityChip(Chip chip, boolean isPublic) {
        int bgColor = ContextCompat.getColor(context, isPublic ? R.color.btn_primary_bg : R.color.bg_screen);
        int strokeColor = ContextCompat.getColor(context, isPublic ? R.color.btn_primary_bg : R.color.border_subtle);
        int textColor = ContextCompat.getColor(context, isPublic ? R.color.btn_primary_text : R.color.text_subtitle);

        chip.setText(isPublic ? R.string.status_public : R.string.status_private);
        chip.setChipIconResource(isPublic ? R.drawable.ic_public : R.drawable.ic_lock);
        chip.setChipBackgroundColor(ColorStateList.valueOf(bgColor));
        chip.setChipStrokeColor(ColorStateList.valueOf(strokeColor));
        chip.setTextColor(textColor);
        chip.setChipIconTint(ColorStateList.valueOf(textColor));
    }

    // pinta el chip de emocion con el color hex que viene de la api (si tiene emocion)
    private void setEmotionChip(Chip chip, EmotionSummary emotion) {
        if (emotion == null) {
            chip.setVisibility(View.GONE);
            return;
        }

        chip.setVisibility(View.VISIBLE);
        chip.setText(emotion.getName());

        try {
            int color = Color.parseColor(emotion.getHexColor());
            // le bajo la opacidad al fondo para que quede suave y se lea bien el texto
            int softBg = ColorUtils.setAlphaComponent(color, 60);
            chip.setChipBackgroundColor(ColorStateList.valueOf(softBg));
            chip.setChipStrokeColor(ColorStateList.valueOf(color));
            chip.setChipIconTint(ColorStateList.valueOf(color));
        } catch (Exception e) {
            // si el hex viene vacio o mal, dejo los colores por defecto del tema
            int defaultBg = ContextCompat.getColor(context, R.color.bg_screen);
            int defaultStroke = ContextCompat.getColor(context, R.color.border_subtle);
            chip.setChipBackgroundColor(ColorStateList.valueOf(defaultBg));
            chip.setChipStrokeColor(ColorStateList.valueOf(defaultStroke));
            chip.setChipIconTint(ColorStateList.valueOf(defaultStroke));
        }
    }

    @Override
    public int getItemCount() {
        return songs.size();
    }

    // ViewHolder: guarda los findViewById de UNA tarjeta (item_song.xml)
    // para reciclarla al hacer scroll sin volver a buscar las vistas cada vez
    public static class SongHolder extends RecyclerView.ViewHolder {

        public ImageView ivCover;
        public TextView tvTitle;
        public TextView tvArtist;
        public Chip chipVisibility;
        public Chip chipEmotion;

        public SongHolder(@NonNull View view) {
            super(view);
            ivCover = view.findViewById(R.id.iv_song_cover);
            tvTitle = view.findViewById(R.id.tv_song_title);
            tvArtist = view.findViewById(R.id.tv_song_artist);
            chipVisibility = view.findViewById(R.id.chip_song_visibility);
            chipEmotion = view.findViewById(R.id.chip_song_emotion);
        }
    }
}
