package com.example.lab13retrofitgsonnngcao;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    @GET("posts") // Lấy danh sách từ link posts
    Call<List<Post>> getPosts();
}