package com.svalerojgb.otodama.presenter;

import androidx.annotation.StringRes;

import com.svalerojgb.otodama.contract.ListSongsContract;
import com.svalerojgb.otodama.domain.Song;
import com.svalerojgb.otodama.model.ListSongsModel;

import java.util.List;

public class ListSongsPresenter implements ListSongsContract.Presenter, ListSongsContract.Model.OnListSongsListener {

    private final ListSongsContract.Model model;
    private final ListSongsContract.View view;

    public ListSongsPresenter(ListSongsContract.View view) {
        this.view = view;
        this.model = new ListSongsModel();
    }

    // Métodos de ida hacía (presenter de pada así mismo: this)
    @Override
    public void listSongs() {
        model.getSongs(this);
    }

    @Override
    public void listSongsByUser(long userId, String artistName, Long emotionId, Long spotId) {
        model.getSongsByUser(userId,artistName,emotionId,spotId, this);
    }

    // Métodos de vuelta hacía view
    @Override
    public void onListSongsSuccess(List<Song> songs) {
        view.showSongs(songs);

    }

    @Override
    public void onListSongsError(@StringRes int errorResId) {
        view.showErrorMessage(errorResId);
    }
}