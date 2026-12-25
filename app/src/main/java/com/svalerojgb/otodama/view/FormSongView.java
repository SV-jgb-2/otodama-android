package com.svalerojgb.otodama.view;

import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.svalerojgb.otodama.R;
import com.svalerojgb.otodama.contract.FormSongContract;
import com.svalerojgb.otodama.domain.Song;
import com.svalerojgb.otodama.domain.SongIn;
import com.svalerojgb.otodama.presenter.FormSongPresenter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class FormSongView extends AppCompatActivity implements FormSongContract.View {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private long songId = -1L;
    private boolean isEditMode = false;
    private FormSongContract.Presenter presenter;

    private TextInputLayout tilTitle;
    private TextInputLayout tilArtist;
    private TextInputLayout tilDuration;
    private TextInputLayout tilRating;
    private TextInputLayout tilReleaseDate;

    private TextInputEditText etTitle;
    private TextInputEditText etArtist;
    private TextInputEditText etPersonalizedName;
    private TextInputEditText etAlbum;
    private TextInputEditText etDuration;
    private TextInputEditText etRating;
    private TextInputEditText etReleaseDate;
    private ChipGroup cgEmotions;
    private CheckBox cbPublic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_form_song_);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.form_song_root), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Si llega songId en el Intent estamos editando; si no, creando
        songId = getIntent().getLongExtra("songId", -1L);
        isEditMode = songId != -1L;

        Toolbar toolbar = findViewById(R.id.toolbar_form_song);
        toolbar.setTitle(isEditMode ? R.string.title_song_edit : R.string.title_song_create);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        initViews();
        presenter = new FormSongPresenter(this);

        if (isEditMode) {
            presenter.loadSong(songId);
        }
    }

    private void initViews() {
        tilTitle = findViewById(R.id.til_song_title);
        tilArtist = findViewById(R.id.til_song_artist);
        tilDuration = findViewById(R.id.til_song_duration);
        tilRating = findViewById(R.id.til_song_rating);
        tilReleaseDate = findViewById(R.id.til_song_release_date);

        etTitle = findViewById(R.id.et_song_title);
        etArtist = findViewById(R.id.et_song_artist);
        etPersonalizedName = findViewById(R.id.et_song_personalized_name);
        etAlbum = findViewById(R.id.et_song_album);
        etDuration = findViewById(R.id.et_song_duration);
        etRating = findViewById(R.id.et_song_rating);
        etReleaseDate = findViewById(R.id.et_song_release_date);
        cgEmotions = findViewById(R.id.cg_song_emotions);
        cbPublic = findViewById(R.id.cb_song_public);

        MaterialButton btnSave = findViewById(R.id.btn_song_save);
        btnSave.setOnClickListener(v -> onSaveClicked());
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    private void onSaveClicked() {
        // Limpia errores previos
        tilTitle.setError(null);
        tilArtist.setError(null);
        tilDuration.setError(null);
        tilRating.setError(null);
        tilReleaseDate.setError(null);

        String title = getText(etTitle);
        String artist = getText(etArtist);
        String personalizedName = getText(etPersonalizedName);
        String album = getText(etAlbum);
        String durationText = getText(etDuration);
        String ratingText = getText(etRating);
        String dateText = getText(etReleaseDate);

        // Validacion de obligatorios
        boolean hasError = false;
        if (title.isEmpty()) {
            tilTitle.setError(getString(R.string.error_empty_field));
            hasError = true;
        }
        if (artist.isEmpty()) {
            tilArtist.setError(getString(R.string.error_empty_field));
            hasError = true;
        }

        Integer duration = 0;
        if (!durationText.isEmpty()) {
            try {
                duration = Integer.parseInt(durationText);
                if (duration < 0) {
                    tilDuration.setError(getString(R.string.error_invalid_duration));
                    hasError = true;
                }
            } catch (NumberFormatException e) {
                tilDuration.setError(getString(R.string.error_invalid_duration));
                hasError = true;
            }
        }

        Float rating = null;
        if (!ratingText.isEmpty()) {
            try {
                rating = Float.parseFloat(ratingText.replace(",", "."));
                if (rating < 1.0f || rating > 5.0f) {
                    tilRating.setError(getString(R.string.error_invalid_rating));
                    hasError = true;
                }
            } catch (NumberFormatException e) {
                tilRating.setError(getString(R.string.error_invalid_rating));
                hasError = true;
            }
        }

        LocalDate releaseDate = null;
        if (!dateText.isEmpty()) {
            try {
                releaseDate = LocalDate.parse(dateText, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                tilReleaseDate.setError(getString(R.string.error_invalid_date));
                hasError = true;
            }
        }

        if (hasError) return;

        // todo: usar userId del usuario logueado cuando exista Login
        SongIn songIn = SongIn.builder()
                .title(title)
                .artistName(artist)
                .personalizedName(personalizedName.isEmpty() ? null : personalizedName)
                .albumTitle(album.isEmpty() ? null : album)
                .durationSeconds(duration)
                .reputationRating(rating)
                .releaseDate(releaseDate)
                .isPublic(cbPublic.isChecked())
                .userId(2L)
                .emotionId(getSelectedEmotionId())
                .build();

        if (isEditMode) {
            confirmUpdate(songIn);
        } else {
            presenter.createSong(songIn);
        }
    }

    // Pide confirmacion antes de modificar (requisito rubrica AlertDialog)
    private void confirmUpdate(SongIn songIn) {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.dialog_edit_title)
                .setMessage(R.string.dialog_edit_message)
                .setNegativeButton(R.string.action_cancel, (dialog, which) -> dialog.dismiss())
                .setPositiveButton(R.string.action_save, (dialog, which) -> presenter.updateSong(songId, songIn))
                .show();
    }

    @Override
    public void showSong(Song song) {
        if (song == null) return;
        etTitle.setText(song.getTitle());
        etArtist.setText(song.getArtistName());
        etPersonalizedName.setText(song.getPersonalizedName());
        etAlbum.setText(song.getAlbumTitle());
        if (song.getDurationSeconds() != null) {
            etDuration.setText(String.valueOf(song.getDurationSeconds()));
        }
        if (song.getReputationRating() != null) {
            etRating.setText(String.valueOf(song.getReputationRating()));
        }
        if (song.getReleaseDate() != null) {
            etReleaseDate.setText(song.getReleaseDate().format(DATE_FORMATTER));
        }
        cbPublic.setChecked(Boolean.TRUE.equals(song.getIsPublic()));
        if (song.getEmotion() != null && song.getEmotion().getId() != null) {
            selectEmotionChip(song.getEmotion().getId());
        }
    }

    @Override
    public void showSaveMessage(@StringRes int messageResId) {
        Toast.makeText(this, messageResId, Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public void showErrorMessage(@StringRes int errorResId) {
        Toast.makeText(this, errorResId, Toast.LENGTH_LONG).show();
    }

    private String getText(TextInputEditText editText) {
        return editText.getText() != null ? editText.getText().toString().trim() : "";
    }

    private Long getSelectedEmotionId() {
        int checkedId = cgEmotions.getCheckedChipId();
        if (checkedId == R.id.chip_emotion_calm) return 1L;
        if (checkedId == R.id.chip_emotion_nostalgia) return 2L;
        if (checkedId == R.id.chip_emotion_euphoria) return 3L;
        if (checkedId == R.id.chip_emotion_healing) return 4L;
        if (checkedId == R.id.chip_emotion_mystery) return 5L;
        if (checkedId == R.id.chip_emotion_inspiration) return 6L;
        return null;
    }

    private void selectEmotionChip(long emotionId) {
        if (emotionId == 1L) cgEmotions.check(R.id.chip_emotion_calm);
        else if (emotionId == 2L) cgEmotions.check(R.id.chip_emotion_nostalgia);
        else if (emotionId == 3L) cgEmotions.check(R.id.chip_emotion_euphoria);
        else if (emotionId == 4L) cgEmotions.check(R.id.chip_emotion_healing);
        else if (emotionId == 5L) cgEmotions.check(R.id.chip_emotion_mystery);
        else if (emotionId == 6L) cgEmotions.check(R.id.chip_emotion_inspiration);
    }
}