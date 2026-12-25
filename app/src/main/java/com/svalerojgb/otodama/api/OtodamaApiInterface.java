package com.svalerojgb.otodama.api;

import com.svalerojgb.otodama.domain.Song;
import com.svalerojgb.otodama.domain.SongIn;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface OtodamaApiInterface {

    // Songs
    @POST("songs")
    Call<Song> addSong(@Body SongIn songIn);
    @PUT("songs/{songId}")
    Call<Song> updateSong(@Path("songId") long songId, @Body SongIn songIn);
    @GET("songs")
    Call<List<Song>> getSongs();
    @GET("users/{userId}/songs")
    Call<List<Song>> getSongsByUser(
            @Path("userId") long userId,
            @Query("artistName") String artistName,
            @Query("emotionId") Long emotionId,
            @Query("spotId") Long spotId
    );
    @GET("songs/{songId}")
    Call<Song> getSongById(@Path("songId") long songId);
    @DELETE("songs/{songId}")
    Call<Void> deleteSong(@Path("songId") long songId);
}