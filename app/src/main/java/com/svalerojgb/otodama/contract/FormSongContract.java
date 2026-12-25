package com.svalerojgb.otodama.contract;

import androidx.annotation.StringRes;

import com.svalerojgb.otodama.domain.Song;
import com.svalerojgb.otodama.domain.SongIn;

public interface FormSongContract {

    // solo avisa al Presenter por el listener
    interface Model {
        interface OnFormSongListener {
            void onLoadSongSuccess(Song song);
            void onSaveSongSuccess(@StringRes int messageResId);
            void onFormSongError(@StringRes int errorResId);
        }

        void loadSong(long songId, OnFormSongListener listener);
        void createSong(SongIn songIn, OnFormSongListener listener);
        void updateSong(long songId, SongIn songIn, OnFormSongListener listener);
    }

    // solo habla con presenter
    interface View {
        void showSong(Song song);
        void showSaveMessage(@StringRes int messageResId);
        void showErrorMessage(@StringRes int errorResId);
    }

    // Hace de puente entre ambos
    interface Presenter {
        // es el propio listener
        void loadSong(long songId);
        void createSong(SongIn songIn);
        void updateSong(long songId, SongIn songIn);
    }
}
