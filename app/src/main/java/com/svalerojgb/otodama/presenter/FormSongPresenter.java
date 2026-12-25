package com.svalerojgb.otodama.presenter;

import com.svalerojgb.otodama.contract.FormSongContract;
import com.svalerojgb.otodama.domain.Song;
import com.svalerojgb.otodama.domain.SongIn;
import com.svalerojgb.otodama.model.FormSongModel;

public class FormSongPresenter implements FormSongContract.Presenter, FormSongContract.Model.OnFormSongListener {
    private final FormSongContract.Model model;
    private  final FormSongContract.View view;

    public FormSongPresenter(FormSongContract.View view) {
        this.model = new FormSongModel();
        this.view = view;
    }

    // Métodos de ida hacía (presenter de pada así mismo: this)
    @Override
    public void createSong(SongIn songIn) {
        model.createSong(songIn, this);
    }

    @Override
    public void updateSong(long songId, SongIn songIn) {
        model.updateSong(songId, songIn, this);
    }
    @Override
    public void loadSong(long songId) {
        model.loadSong(songId, this);
    }

    // Métodos de vuelta hacía view
    @Override
    public void onLoadSongSuccess(Song song) {
        view.showSong(song);
    }

    @Override
    public void onSaveSongSuccess(int messageResId) {
        view.showSaveMessage(messageResId);
    }

    @Override
    public void onFormSongError(int errorResId) {
        view.showErrorMessage(errorResId);
    }



}
