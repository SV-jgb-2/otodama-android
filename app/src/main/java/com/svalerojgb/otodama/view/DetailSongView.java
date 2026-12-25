package com.svalerojgb.otodama.view;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.svalerojgb.otodama.R;
import com.svalerojgb.otodama.contract.DetailSongsContract;
import com.svalerojgb.otodama.domain.EmotionSummary;
import com.svalerojgb.otodama.domain.Song;
import com.svalerojgb.otodama.presenter.DetailSongPresenter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

public class DetailSongView extends AppCompatActivity implements DetailSongsContract.View {
    long songId;
     DetailSongsContract.Presenter presenter;

    ImageView ivCover;
    TextView tvTitle;
    private TextView tvArtist;
    private Chip chipVisibility;
    private Chip chipEmotion;
    private TextView tvPersonalizedName;
    private TextView tvAlbum;
    private TextView tvReleaseDate;
    private  TextView tvRating;
    private  TextView tvDuration;

    private TextView tvAuthor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail_song);

        // Respeta las barras del sistema (hora, bateria y barra inferior)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.detail_root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Configura Toolbar con flecha tras
        Toolbar toolbar = findViewById(R.id.toolbar_detail_song);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            // dibujamos flecha <-
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // Lee el id que envía SongAdapter en el Intent
        songId = getIntent().getLongExtra("songId", -1L);
        if (songId == -1L) {
            showErrorMessage(R.string.error_404_song_not_found);
            finish();
            return;
        }

        initViews();
        presenter = new DetailSongPresenter(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        presenter.songById(songId);
    }

    @Override
    public void showSong(Song song) {
        if (song == null) return;

        // todo: cargar song.getCoverurl() con Glide/Picasso 8extra #5)
        ivCover.setImageResource(R.drawable.refuge);
        tvTitle.setText(song.getTitle());
        tvArtist.setText(song.getArtistName());

        setVisibilityChip(Boolean.TRUE.equals(song.getIsPublic()));
        setEmotionChip(song.getEmotion());

        tvPersonalizedName.setText(valueIfNull(song.getPersonalizedName()));
        tvAlbum.setText(valueIfNull(song.getAlbumTitle()));
        tvDuration.setText(formatDuration(song.getDurationSeconds()));
        tvReleaseDate.setText(formatDate(song.getReleaseDate()) != null ? song.getReleaseDate().toString() : "-");
        tvRating.setText(song.getReputationRating() != null
                ? String.format(Locale.getDefault(), "★ %.1f", song.getReputationRating())
                : "-");
        tvAuthor.setText(song.getUser() != null ? valueIfNull(song.getUser().getUserName()) : "-");
    }
    @Override
    public void onSongDeleted() {
        showMessage(R.string.msg_song_deleted);
        finish();
    }

    @Override
    public void showMessage(@StringRes int messageResId) {
        Toast.makeText(this, messageResId, Toast.LENGTH_SHORT).show();
    }

    @Override
    public void showErrorMessage(@StringRes int errorResId) {
        Toast.makeText(this, errorResId, Toast.LENGTH_LONG).show();
    }
    // evento que se dispara cuando el usuario toca la flecha
    @Override
    public boolean onSupportNavigateUp(){
        finish(); // cierra pantalla y te devuelve a la anterior
        return true; // avisamos android que hemos manejado el click
    }
    private void initViews() {
        ivCover = findViewById(R.id.iv_detail_cover);
        tvTitle = findViewById(R.id.tv_detail_title);
        tvArtist = findViewById(R.id.tv_detail_artist);
        chipVisibility = findViewById(R.id.chip_detail_visibility);
        chipEmotion = findViewById(R.id.chip_detail_emotion);
        tvPersonalizedName = findViewById(R.id.tv_detail_personalized_name);
        tvAlbum = findViewById(R.id.tv_detail_album);
        tvDuration = findViewById(R.id.tv_detail_duration);
        tvReleaseDate = findViewById(R.id.tv_detail_release_date);
        tvRating = findViewById(R.id.tv_detail_rating);
        tvAuthor = findViewById(R.id.tv_detail_author);

        MaterialButton btnEdit = findViewById(R.id.btn_detail_edit);
        MaterialButton btnDelete = findViewById(R.id.btn_detail_delete);

        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(this, FormSongView.class);
            intent.putExtra("songId", songId);
            startActivity(intent);
        });
        btnDelete.setOnClickListener(v -> confirmDelete());
    }

    // Pide confirmación antes de borrar la canción
    private void confirmDelete() {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.dialog_delete_title)
                .setMessage(R.string.dialog_delete_message)
                .setNegativeButton(R.string.action_cancel, (dialog, which) -> dialog.dismiss())
                .setPositiveButton(R.string.action_delete, (dialog, which) -> presenter.deleteSong(songId))
                .show();
    }
    // Evita mostrar "null" si un campo opcional viene vacío
    private String valueIfNull(String value) {
        return (value != null && !value.isEmpty()) ? value : "-";
    }

    // Pasa segundos (ej. 357) a formato minutos:segundos (5:57)
    private String formatDuration(Integer seconds) {
        if (seconds == null || seconds <= 0) return "-";
        int min = seconds / 60;
        int sec = seconds % 60;
        return String.format(Locale.getDefault(), "%d:%02d", min, sec);
    }
    // Parseamos la fecha
    private String formatDate(LocalDate date) {
        if (date == null) return "-";
        DateTimeFormatter formatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM);
        return date.format(formatter);
    }

    private void setVisibilityChip(boolean isPublic) {
        int bgColor = ContextCompat.getColor(this, isPublic ? R.color.btn_primary_bg : R.color.bg_screen);
        int strokeColor = ContextCompat.getColor(this, isPublic ? R.color.btn_primary_bg : R.color.border_subtle);
        int textColor = ContextCompat.getColor(this, isPublic ? R.color.btn_primary_text : R.color.text_subtitle);

        chipVisibility.setText(isPublic ? R.string.status_public : R.string.status_private);
        chipVisibility.setChipIconResource(isPublic ? R.drawable.ic_public : R.drawable.ic_lock);
        chipVisibility.setChipBackgroundColor(ColorStateList.valueOf(bgColor));
        chipVisibility.setChipStrokeColor(ColorStateList.valueOf(strokeColor));
        chipVisibility.setTextColor(textColor);
        chipVisibility.setChipIconTint(ColorStateList.valueOf(textColor));
    }

    private void setEmotionChip(EmotionSummary emotion) {
        if (emotion == null) {
            chipEmotion.setVisibility(View.GONE);
            return;
        }

        chipEmotion.setVisibility(View.VISIBLE);
        chipEmotion.setText(emotion.getName());

        try {
            int color = Color.parseColor(emotion.getHexColor());
            int softBg = ColorUtils.setAlphaComponent(color, 60);
            chipEmotion.setChipBackgroundColor(ColorStateList.valueOf(softBg));
            chipEmotion.setChipStrokeColor(ColorStateList.valueOf(color));
            chipEmotion.setChipIconTint(ColorStateList.valueOf(color));
        } catch (Exception e) {
            int defaultBg = ContextCompat.getColor(this, R.color.bg_screen);
            int defaultStroke = ContextCompat.getColor(this, R.color.border_subtle);
            chipEmotion.setChipBackgroundColor(ColorStateList.valueOf(defaultBg));
            chipEmotion.setChipStrokeColor(ColorStateList.valueOf(defaultStroke));
            chipEmotion.setChipIconTint(ColorStateList.valueOf(defaultStroke));
        }
    }

}