package com.example.pfe.api;

import com.example.pfe.models.ApiResponse;
import com.example.pfe.models.Application;
import com.example.pfe.models.DomainStats;
import com.example.pfe.models.Job;
import com.example.pfe.models.LoginRequest;
import com.example.pfe.models.LoginResponse;
import com.example.pfe.models.StatsResponse;
import com.example.pfe.models.User;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface ApiService {
    
    // Authentication
    @POST("auth/login")
    Call<ApiResponse<LoginResponse>> login(@Body LoginRequest loginRequest);
    
    @POST("auth/register")
    Call<ApiResponse<LoginResponse>> register(@Body User user);
    
    @GET("auth/me")
    Call<ApiResponse<User>> getCurrentUser(@Header("Authorization") String token);
    
    // Jobs
    @GET("jobs")
    Call<ApiResponse<List<Job>>> getJobs(
        @Query("domain") String domain,
        @Query("location") String location,
        @Query("search") String search,
        @Query("page") Integer page,
        @Query("limit") Integer limit
    );
    
    @GET("jobs/{id}")
    Call<ApiResponse<Job>> getJobById(@Path("id") String id);
    
    @GET("jobs/featured")
    Call<ApiResponse<List<Job>>> getFeaturedJobs();
    
    @POST("jobs")
    Call<ApiResponse<Job>> createJob(@Header("Authorization") String token, @Body Job job);
    
    @PUT("jobs/{id}")
    Call<ApiResponse<Job>> updateJob(@Header("Authorization") String token, @Path("id") String id, @Body Job job);
    
    @DELETE("jobs/{id}")
    Call<ApiResponse<Void>> deleteJob(@Header("Authorization") String token, @Path("id") String id);
    
    // Applications
    @GET("applications")
    Call<ApiResponse<List<Application>>> getApplications(
        @Header("Authorization") String token,
        @Query("studentId") String studentId,
        @Query("jobId") String jobId,
        @Query("status") String status
    );
    
    @GET("applications/{id}")
    Call<ApiResponse<Application>> getApplicationById(@Header("Authorization") String token, @Path("id") String id);
    
    @POST("applications")
    Call<ApiResponse<Application>> createApplication(@Header("Authorization") String token, @Body Application application);
    
    @PUT("applications/{id}")
    Call<ApiResponse<Application>> updateApplication(@Header("Authorization") String token, @Path("id") String id, @Body Application application);
    
    @DELETE("applications/{id}")
    Call<ApiResponse<Void>> deleteApplication(@Header("Authorization") String token, @Path("id") String id);
    
    // Users
    @GET("users/{id}")
    Call<ApiResponse<User>> getUserById(@Header("Authorization") String token, @Path("id") String id);
    
    @PUT("users/{id}")
    Call<ApiResponse<User>> updateUser(@Header("Authorization") String token, @Path("id") String id, @Body User user);
    
    // Statistics
    @GET("stats/overview")
    Call<ApiResponse<StatsResponse>> getStats();
    
    @GET("stats/domains")
    Call<ApiResponse<List<DomainStats>>> getDomainStats();
    
    // Saved Jobs (Favorites)
    @GET("users/{userId}/saved")
    Call<ApiResponse<List<Job>>> getSavedJobs(@Header("Authorization") String token, @Path("userId") String userId);
    
    @POST("users/{userId}/saved/{jobId}")
    Call<ApiResponse<Void>> saveJob(@Header("Authorization") String token, @Path("userId") String userId, @Path("jobId") String jobId);
    
    @DELETE("users/{userId}/saved/{jobId}")
    Call<ApiResponse<Void>> unsaveJob(@Header("Authorization") String token, @Path("userId") String userId, @Path("jobId") String jobId);
}

