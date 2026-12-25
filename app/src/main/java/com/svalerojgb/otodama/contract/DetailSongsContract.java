package com.svalerojgb.otodama.contract;

import androidx.annotation.StringRes;

import com.svalerojgb.otodama.domain.Song;

import java.util.List;

public interface DetailSongsContract {

    // solo avisa al Presenter por el listener
    interface Model {
        interface OnDetailSongsListener {
            void onDetailSongSuccess(Song song);
            void onDeleteSongSuccess();
            void onDetailSongError(@StringRes int errorResId);
        }
        void getSongById(long songId, OnDetailSongsListener listener);
        void deleteSong(long songId, OnDetailSongsListener listener);
    }

    // solo habla con presenter
    interface View {
        void showSong(Song song);
        void onSongDeleted();
        void showMessage(@StringRes int messageResId);
        void showErrorMessage(@StringRes int errorResId);
    }

    // Hace de puente entre ambos
    interface Presenter {
        // es el propio listener
        void deleteSong(long songId);
        void songById(long songIds);
    }
}
