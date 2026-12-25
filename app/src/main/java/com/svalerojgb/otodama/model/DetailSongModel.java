package com.svalerojgb.otodama.model;

import androidx.annotation.NonNull;

import com.svalerojgb.otodama.R;
import com.svalerojgb.otodama.api.OtodamaApi;
import com.svalerojgb.otodama.api.OtodamaApiInterface;
import com.svalerojgb.otodama.contract.DetailSongsContract;
import com.svalerojgb.otodama.domain.Song;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetailSongModel implements DetailSongsContract.Model{
    private final OtodamaApiInterface otodamaApi = OtodamaApi.buildInstance();
    @Override
    public void getSongById(long songId, OnDetailSongsListener listener) {
        Call<Song> callSong = otodamaApi.getSongById(songId);
        callSong.enqueue(new Callback<Song>() {
            @Override
            public void onResponse(@NonNull Call<Song> call, @NonNull Response<Song> response) {
                if (response.code() == 200) {
                    listener.onDetailSongSuccess(response.body());;
                } else if (response.code() == 400) {
                    listener.onDetailSongError(R.string.error_400_bad_request);
                } else if (response.code() == 404) {
                    listener.onDetailSongError(R.string.error_404_song_not_found);
                } else {
                    listener.onDetailSongError(R.string.error_network);
                }
            }

            @Override
            public void onFailure(@NonNull Call<Song> call, @NonNull Throwable t) {
                //noinspection CallToPrintStackTrace
                t.printStackTrace();
                listener.onDetailSongError(R.string.error_network);
            }
        });
    }

    @Override
    public void deleteSong(long songId, OnDetailSongsListener listener) {
        Call<Void> callSong = otodamaApi.deleteSong(songId);
        callSong.enqueue(new Callback<Void>() {
            @Override
            public void onResponse(@NonNull Call<Void> call, @NonNull Response<Void> response) {
                if (response.code() == 204) {
                    listener.onDeleteSongSuccess();
                } else if (response.code() == 400) {
                    listener.onDetailSongError(R.string.error_400_bad_request);
                } else if (response.code() == 404) {
                    listener.onDetailSongError(R.string.error_404_song_not_found);
                } else if (response.code() == 409) {
                    listener.onDetailSongError(R.string.error_409_song_delete_conflict);
                } else {
                    listener.onDetailSongError(R.string.error_network);
                }
            }

            @Override
            public void onFailure(@NonNull Call<Void> call, @NonNull Throwable t) {
                //noinspection CallToPrintStackTrace
                t.printStackTrace();
                listener.onDetailSongError(R.string.error_network);
            }
        });
    }
}
