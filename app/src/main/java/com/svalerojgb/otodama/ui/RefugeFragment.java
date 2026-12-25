
package com.svalerojgb.otodama.ui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.svalerojgb.otodama.R;
import com.svalerojgb.otodama.adapter.SongAdapter;
import com.svalerojgb.otodama.contract.ListSongsContract;
import com.svalerojgb.otodama.domain.Song;
import com.svalerojgb.otodama.presenter.ListSongsPresenter;
import com.svalerojgb.otodama.view.FormSongView;

import java.util.ArrayList;
import java.util.List;

public class RefugeFragment extends Fragment implements ListSongsContract.View {

    private final List<Song> songList = new ArrayList<>();
    private SongAdapter songAdapter;
    private ListSongsContract.Presenter presenter;

    public RefugeFragment() {
        super(R.layout.fragment_refuge);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 1. Prepara el RecyclerView y su Adapter
        RecyclerView rvSongs = view.findViewById(R.id.rv_songs);
        rvSongs.setLayoutManager(new LinearLayoutManager(requireContext()));
        songAdapter = new SongAdapter(requireContext(), songList);
        rvSongs.setAdapter(songAdapter);

        // 2. Crea el Presenter pasándole esta View
        presenter = new ListSongsPresenter(this);

        FloatingActionButton fabAddSong = view.findViewById(R.id.fab_add_song);
        fabAddSong.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), FormSongView.class);
            startActivity(intent);
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        // Refresca la lista
        // 3. Pide las canciones de Berto (userId = 2) al entrar en Kakurega
        //  TODO: usar userId del usuario logueado
        presenter.listSongsByUser(2, null, null, null);
    }

    @SuppressLint("NotifyDataSetChanged")
    @Override
    public void showSongs(List<Song> songs) {
        if (!isAdded() || songs == null) return;
        songList.clear();
        songList.addAll(songs);
        songAdapter.notifyDataSetChanged();
    }

    @Override
    public void showMessage(@StringRes int messageResId) {
        if (!isAdded()) return;
        Toast.makeText(requireContext(), messageResId, Toast.LENGTH_SHORT).show();
    }
    @Override
    public void showErrorMessage(@StringRes int errorResId) {
        if (!isAdded()) return; // por si el usuario cambia de pestaña antes de que responda la api, evita que requireContext() pete
        Toast.makeText(requireContext(), errorResId, Toast.LENGTH_LONG).show();
    }
}
