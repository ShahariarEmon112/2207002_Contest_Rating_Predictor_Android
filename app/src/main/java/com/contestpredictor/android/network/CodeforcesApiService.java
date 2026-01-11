package com.contestpredictor.android.network;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

/**
 * Retrofit API Service for Codeforces API
 */
public interface CodeforcesApiService {
    
    @GET("user.ratedList")
    Call<CodeforcesResponse> getRatedUsers(@Query("activeOnly") boolean activeOnly);
}
