package com.svalerojgb.otodama.api;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.time.LocalDate;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class OtodamaApi {

    public static OtodamaApiInterface buildInstance() {
        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .registerTypeAdapter(LocalDate.class, new  LocalDateAdapter())
                .create();


        Retrofit retrofit = new Retrofit.Builder()
                //.baseUrl("http://10.0.2.2:8080/")
                //.baseUrl("http://127.0.2.2:8081") // wireMoc
                .baseUrl("http://10.0.2.2:8081/")  // wireMoc todo: por si me da error
                // .baseUrl("http://127.0.0.1:8080/") todo: por si me da error
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build();

        return retrofit.create(OtodamaApiInterface.class);
    }
}
