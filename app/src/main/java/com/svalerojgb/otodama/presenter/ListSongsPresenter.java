package com.svalerojgb.otodama.presenter;

import com.svalerojgb.otodama.contract.ListSongsContract;
import com.svalerojgb.otodama.domain.Song;
import com.svalerojgb.otodama.model.ListSongsModel;

import java.util.List;

public class ListSongsPresenter implements ListSongsContract.Presenter, ListSongsContract.Model.OnListSongsListener {

    private ListSongsContract.Model model;
    private ListSongsContract.View view;

    public ListSongsPresenter(ListSongsContract.View view) {
        this.view = view;
        this.model = new ListSongsModel();
    }

    // Presenter
    @Override
    public void listSongs() {
        model.getSongs(this);
    }

    @Override
    public void listSongsByUser(long userId, String artistName, Long emotionId, Long spotId) {
        model.getSongsByUser(userId,artistName,emotionId,spotId, this);
    }

    // Model
    @Override
    public void onListSongsSuccess(List<Song> songs) {
        view.showSongs(songs);

    }

    @Override
    public void onListSongsError(String errorMessage) {
        view.showErrorMessage(errorMessage);
    }

}