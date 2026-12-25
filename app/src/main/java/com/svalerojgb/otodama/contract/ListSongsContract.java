package com.svalerojgb.otodama.contract;

import androidx.annotation.StringRes;

import com.svalerojgb.otodama.R;
import com.svalerojgb.otodama.domain.Song;

import java.util.List;

public interface ListSongsContract {

    // solo avisa al Presenter por el listener
    interface Model {
        interface OnListSongsListener {
            void onListSongsSuccess(List<Song> songs);
            void onListSongsError(@StringRes int errorResId);
        }
        void getSongs(OnListSongsListener listener);
        void getSongsByUser(long userId, String artistName, Long emotionId, Long spotId, OnListSongsListener listener);
    }

    // solo habla con presenter
    interface View {
        void showSongs(List<Song> songs);
        void showMessage(@StringRes int messageResId);
        void showErrorMessage(@StringRes int errorResId);
    }

    // Hace de puente entre ambos
    interface Presenter {
        // es el propio listener
        void listSongs();
        void listSongsByUser(long userId, String artistName, Long emotionId, Long spotId);
    }
}
