package com.svalerojgb.otodama.model;

import androidx.annotation.NonNull;

import com.svalerojgb.otodama.api.OtodamaApi;
import com.svalerojgb.otodama.api.OtodamaApiInterface;
import com.svalerojgb.otodama.contract.ListSongsContract;
import com.svalerojgb.otodama.domain.Song;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ListSongsModel implements ListSongsContract.Model{
    private final OtodamaApiInterface otodamaApi = OtodamaApi.buildInstance();
    @Override
    public void getSongs(OnListSongsListener listener) {
        Call<List<Song>> callSongs = otodamaApi.getSongs();
        callSongs.enqueue(new Callback<List<Song>>() {
            @Override
            public void onResponse(@NonNull Call<List<Song>> call, @NonNull Response<List<Song>> response) {
                if (response.code() == 200) {
                    listener.onListSongsSuccess(response.body());
                } else  {
                    listener.onListSongsError("No se ha podido cargar los datos");
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Song>> call, @NonNull Throwable t) {
                //noinspection CallToPrintStackTrace
                t.printStackTrace();
                listener.onListSongsError("Error invocando a la API");
            }
        });
    }

    @Override
    public void getSongsByUser(long userId, String artistName, Long emotionId, Long spotId, OnListSongsListener listener) {
        Call<List<Song>> callSongs = otodamaApi.getSongsByUser(userId,artistName,emotionId,spotId);
        callSongs.enqueue(new Callback<List<Song>>() {
            @Override
            public void onResponse(@NonNull Call<List<Song>> call, @NonNull Response<List<Song>> response) {
                if (response.code() == 200) {
                    listener.onListSongsSuccess(response.body());
                } else  {
                    listener.onListSongsError("No se ha podido cargar los datos");
                }
            }

            @Override
            public void onFailure(@NonNull Call<List<Song>> call, @NonNull Throwable t) {
                //noinspection CallToPrintStackTrace
                t.printStackTrace();
                listener.onListSongsError("Error invocando a la API");
            }
        });
    }
}
