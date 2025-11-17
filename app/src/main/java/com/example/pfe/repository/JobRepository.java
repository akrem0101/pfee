package com.example.pfe.repository;

import android.content.Context;
import android.util.Log;

import com.example.pfe.api.ApiService;
import com.example.pfe.api.RetrofitClient;
import com.example.pfe.models.ApiResponse;
import com.example.pfe.models.Job;
import com.example.pfe.utils.SharedPreferencesManager;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class JobRepository {
    private ApiService apiService;
    private SharedPreferencesManager prefsManager;
    private static final String TAG = "JobRepository";

    public JobRepository(Context context) {
        apiService = RetrofitClient.getInstance().getApiService();
        prefsManager = new SharedPreferencesManager(context);
    }

    public interface JobListCallback {
        void onSuccess(List<Job> jobs);
        void onError(String error);
    }

    public interface JobCallback {
        void onSuccess(Job job);
        void onError(String error);
    }

    public void getJobs(String domain, String location, String search, JobListCallback callback) {
        String token = "Bearer " + prefsManager.getToken();
        Call<ApiResponse<List<Job>>> call = apiService.getJobs(domain, location, search, 1, 50);
        
        call.enqueue(new Callback<ApiResponse<List<Job>>>() {
            @Override
            public void onResponse(Call<ApiResponse<List<Job>>> call, Response<ApiResponse<List<Job>>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().getSuccess()) {
                        callback.onSuccess(response.body().getData());
                    } else {
                        callback.onError(response.body().getMessage());
                    }
                } else {
                    callback.onError("Erreur lors de la récupération des offres");
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<List<Job>>> call, Throwable t) {
                Log.e(TAG, "Error fetching jobs", t);
                callback.onError("Erreur de connexion: " + t.getMessage());
            }
        });
    }

    public void getFeaturedJobs(JobListCallback callback) {
        Call<ApiResponse<List<Job>>> call = apiService.getFeaturedJobs();
        
        call.enqueue(new Callback<ApiResponse<List<Job>>>() {
            @Override
            public void onResponse(Call<ApiResponse<List<Job>>> call, Response<ApiResponse<List<Job>>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().getSuccess()) {
                        callback.onSuccess(response.body().getData());
                    } else {
                        callback.onError(response.body().getMessage());
                    }
                } else {
                    callback.onError("Erreur lors de la récupération des offres");
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<List<Job>>> call, Throwable t) {
                Log.e(TAG, "Error fetching featured jobs", t);
                callback.onError("Erreur de connexion: " + t.getMessage());
            }
        });
    }

    public void getJobById(String jobId, JobCallback callback) {
        Call<ApiResponse<Job>> call = apiService.getJobById(jobId);
        
        call.enqueue(new Callback<ApiResponse<Job>>() {
            @Override
            public void onResponse(Call<ApiResponse<Job>> call, Response<ApiResponse<Job>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().getSuccess()) {
                        callback.onSuccess(response.body().getData());
                    } else {
                        callback.onError(response.body().getMessage());
                    }
                } else {
                    callback.onError("Erreur lors de la récupération de l'offre");
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<Job>> call, Throwable t) {
                Log.e(TAG, "Error fetching job", t);
                callback.onError("Erreur de connexion: " + t.getMessage());
            }
        });
    }
}

