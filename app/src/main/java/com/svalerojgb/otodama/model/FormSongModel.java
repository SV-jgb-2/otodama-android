package com.svalerojgb.otodama.model;

import androidx.annotation.NonNull;

import com.svalerojgb.otodama.R;
import com.svalerojgb.otodama.api.OtodamaApi;
import com.svalerojgb.otodama.api.OtodamaApiInterface;
import com.svalerojgb.otodama.contract.FormSongContract;
import com.svalerojgb.otodama.domain.Song;
import com.svalerojgb.otodama.domain.SongIn;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FormSongModel implements FormSongContract.Model {
    private final OtodamaApiInterface otodamaApi = OtodamaApi.buildInstance();

    @Override
    public void loadSong(long songId, OnFormSongListener listener) {
        Call<Song> callSong = otodamaApi.getSongById(songId);
        callSong.enqueue(new Callback<Song>() {
            @Override
            public void onResponse(@NonNull Call<Song> call, @NonNull Response<Song> response) {
                if (response.code() == 200) {
                    listener.onLoadSongSuccess(response.body());
                } else if (response.code() == 400) {
                    listener.onFormSongError(R.string.error_400_bad_request);
                } else if (response.code() == 404) {
                    listener.onFormSongError(R.string.error_404_song_not_found);
                } else if (response.code() == 500) {
                    listener.onFormSongError(R.string.error_500_server);
                } else {
                    listener.onFormSongError(R.string.error_load_song);
                }
            }

            @Override
            public void onFailure(@NonNull Call<Song> call, @NonNull Throwable t) {
                //noinspection CallToPrintStackTrace
                t.printStackTrace();
                listener.onFormSongError(R.string.error_network);
            }
        });
    }

    @Override
    public void createSong(SongIn songIn, OnFormSongListener listener) {
        Call<Song> callSong = otodamaApi.addSong(songIn);
        callSong.enqueue(new Callback<Song>() {
            @Override
            public void onResponse(@NonNull Call<Song> call, @NonNull Response<Song> response) {
                if (response.code() == 201) {
                    listener.onSaveSongSuccess(R.string.msg_song_created);
                } else if (response.code() == 400) {
                    listener.onFormSongError(R.string.error_400_invalid_data);
                } else if (response.code() == 409) {
                    listener.onFormSongError(R.string.error_409_song_duplicate);
                } else if (response.code() == 500) {
                    listener.onFormSongError(R.string.error_500_server);
                } else {
                    listener.onFormSongError(R.string.error_save_song);
                }
            }

            @Override
            public void onFailure(@NonNull Call<Song> call, @NonNull Throwable t) {
                //noinspection CallToPrintStackTrace
                t.printStackTrace();
                listener.onFormSongError(R.string.error_network);
            }
        });
    }

    @Override
    public void updateSong(long songId, SongIn songIn, OnFormSongListener listener) {
        Call<Song> callSong = otodamaApi.updateSong(songId, songIn);
        callSong.enqueue(new Callback<Song>() {
            @Override
            public void onResponse(@NonNull Call<Song> call, @NonNull Response<Song> response) {
                if (response.code() == 200) {
                    listener.onSaveSongSuccess(R.string.msg_song_updated);
                } else if (response.code() == 400) {
                    listener.onFormSongError(R.string.error_400_invalid_data);
                } else if (response.code() == 404) {
                    listener.onFormSongError(R.string.error_404_song_not_found);
                } else if (response.code() == 409) {
                    listener.onFormSongError(R.string.error_409_song_update_conflict);
                } else if (response.code() == 500) {
                    listener.onFormSongError(R.string.error_500_server);
                } else {
                    listener.onFormSongError(R.string.error_save_song);
                }
            }

            @Override
            public void onFailure(@NonNull Call<Song> call, @NonNull Throwable t) {
                //noinspection CallToPrintStackTrace
                t.printStackTrace();
                listener.onFormSongError(R.string.error_network);
            }
        });
    }
}
