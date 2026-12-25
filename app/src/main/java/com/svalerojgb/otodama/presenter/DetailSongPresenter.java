package com.svalerojgb.otodama.presenter;

import androidx.annotation.StringRes;

import com.svalerojgb.otodama.contract.DetailSongsContract;
import com.svalerojgb.otodama.contract.ListSongsContract;
import com.svalerojgb.otodama.domain.Song;
import com.svalerojgb.otodama.model.DetailSongModel;
import com.svalerojgb.otodama.model.ListSongsModel;

import java.util.List;

public class DetailSongPresenter implements DetailSongsContract.Presenter, DetailSongsContract.Model.OnDetailSongsListener {
    private final DetailSongsContract.Model model;
    private final DetailSongsContract.View view;

    public DetailSongPresenter(DetailSongsContract.View view) {
        this.model = new DetailSongModel();
        this.view = view;
    }

    // Métodos de ida hacía (presenter de pada así mismo: this)
    @Override
    public void onDetailSongError(@StringRes int errorResId) {
        view.showErrorMessage(errorResId);
    }

    @Override
    public void songById(long songId) {
        model.getSongById(songId, this);
    }

    @Override
    public void deleteSong(long songId) {
        model.deleteSong(songId, this);
    }

    // Métodos de vuelta hacía view
    @Override
    public void onDetailSongSuccess(Song song) {
        view.showSong(song);
    }

    @Override
    public void onDeleteSongSuccess() {
        view.onSongDeleted();
    }
}