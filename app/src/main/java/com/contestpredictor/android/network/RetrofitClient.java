package com.contestpredictor.android.network;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Retrofit client for Codeforces API
 */
public class RetrofitClient {
    private static final String BASE_URL = "https://codeforces.com/api/";
    private static Retrofit retrofit = null;
    
    public static Retrofit getClient() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
        }
        return retrofit;
    }
    
    public static CodeforcesApiService getApiService() {
        return getClient().create(CodeforcesApiService.class);
    }
}
