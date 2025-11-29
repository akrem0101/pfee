package com.example.pfe.api;

import com.example.pfe.models.ApiResponse;
import com.example.pfe.models.Application;
import com.example.pfe.models.Job;
import com.example.pfe.models.LoginRequest;
import com.example.pfe.models.LoginResponse;
import com.example.pfe.models.StatsResponse;
import com.example.pfe.models.User;

import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;

public interface ApiService {

    // ==================== Authentication ====================

    @POST("auth/login")
    Call<LoginResponse> login(@Body LoginRequest loginRequest);

    @POST("auth/register")
    Call<ApiResponse<User>> register(@Body User user);

    @GET("auth/me")
    Call<ApiResponse<User>> getCurrentUser();

    // ==================== Jobs ====================

    @GET("jobs")
    Call<ApiResponse<List<Job>>> getJobs(
            @Query("domain") String domain,
            @Query("location") String location,
            @Query("search") String search,
            @Query("page") Integer page,
            @Query("limit") Integer limit);

    @GET("jobs/featured")
    Call<ApiResponse<List<Job>>> getFeaturedJobs();

    @GET("jobs/{id}")
    Call<ApiResponse<Job>> getJobById(@Path("id") String jobId);

    @POST("jobs")
    Call<ApiResponse<Job>> createJob(@Body Job job);

    // ==================== Applications ====================

    @GET("applications")
    Call<ApiResponse<List<Application>>> getApplications(
            @Query("studentId") String studentId,
            @Query("jobId") String jobId,
            @Query("status") String status);

    @POST("applications")
    Call<ApiResponse<Application>> createApplication(@Body Application application);

    @GET("applications/{id}")
    Call<ApiResponse<Application>> getApplicationById(@Path("id") String applicationId);

    // ==================== Statistics ====================

    @GET("stats/overview")
    Call<StatsResponse> getOverviewStats();

    @GET("stats/domains")
    Call<ApiResponse<List<Map<String, Object>>>> getDomainStats();

    // ==================== Saved Jobs ====================

    @GET("users/{userId}/saved")
    Call<ApiResponse<List<Job>>> getSavedJobs(@Path("userId") String userId);

    @POST("users/{userId}/saved/{jobId}")
    Call<ApiResponse<Object>> saveJob(
            @Path("userId") String userId,
            @Path("jobId") String jobId);

    @DELETE("users/{userId}/saved/{jobId}")
    Call<ApiResponse<Object>> unsaveJob(
            @Path("userId") String userId,
            @Path("jobId") String jobId);
}
