package com.contestpredictor.android.network;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/**
 * API Response model for Codeforces user.ratedList API
 */
public class CodeforcesResponse {
    @SerializedName("status")
    private String status;
    
    @SerializedName("result")
    private List<UserData> result;
    
    @SerializedName("comment")
    private String comment;
    
    public String getStatus() {
        return status;
    }
    
    public List<UserData> getResult() {
        return result;
    }
    
    public String getComment() {
        return comment;
    }
    
    public static class UserData {
        @SerializedName("handle")
        private String handle;
        
        @SerializedName("rating")
        private int rating;
        
        @SerializedName("rank")
        private String rank;
        
        @SerializedName("maxRating")
        private int maxRating;
        
        public String getHandle() {
            return handle;
        }
        
        public int getRating() {
            return rating;
        }
        
        public String getRank() {
            return rank;
        }
        
        public int getMaxRating() {
            return maxRating;
        }
    }
}
