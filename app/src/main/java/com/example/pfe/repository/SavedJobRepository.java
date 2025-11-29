package com.example.pfe.repository;

import android.content.Context;
import android.util.Log;

import com.example.pfe.api.ApiService;
import com.example.pfe.api.RetrofitClient;
import com.example.pfe.models.ApiResponse;
import com.example.pfe.models.Job;
import com.example.pfe.utils.SharedPreferencesManager;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SavedJobRepository {
    private ApiService apiService;
    private SharedPreferencesManager prefsManager;
    private static final String TAG = "SavedJobRepository";

    public SavedJobRepository(Context context) {
        apiService = RetrofitClient.getInstance().getApiService();
        prefsManager = new SharedPreferencesManager(context);
    }

    public interface SavedJobsCallback {
        void onSuccess(List<Job> jobs);

        void onError(String error);
    }

    public interface SaveJobCallback {
        void onSuccess();

        void onError(String error);
    }

    public void getSavedJobs(String userId, SavedJobsCallback callback) {
        Call<ApiResponse<List<Job>>> call = apiService.getSavedJobs(userId);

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
                    callback.onError("Erreur lors de la récupération des offres sauvegardées");
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<List<Job>>> call, Throwable t) {
                Log.e(TAG, "Error fetching saved jobs", t);
                callback.onError("Erreur de connexion: " + t.getMessage());
            }
        });
    }

    public void saveJob(String userId, String jobId, SaveJobCallback callback) {
        Call<ApiResponse<Object>> call = apiService.saveJob(userId, jobId);

        call.enqueue(new Callback<ApiResponse<Object>>() {
            @Override
            public void onResponse(Call<ApiResponse<Object>> call, Response<ApiResponse<Object>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().getSuccess()) {
                        callback.onSuccess();
                    } else {
                        callback.onError(response.body().getMessage());
                    }
                } else {
                    callback.onError("Erreur lors de la sauvegarde de l'offre");
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<Object>> call, Throwable t) {
                Log.e(TAG, "Error saving job", t);
                callback.onError("Erreur de connexion: " + t.getMessage());
            }
        });
    }

    public void unsaveJob(String userId, String jobId, SaveJobCallback callback) {
        Call<ApiResponse<Object>> call = apiService.unsaveJob(userId, jobId);

        call.enqueue(new Callback<ApiResponse<Object>>() {
            @Override
            public void onResponse(Call<ApiResponse<Object>> call, Response<ApiResponse<Object>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().getSuccess()) {
                        callback.onSuccess();
                    } else {
                        callback.onError(response.body().getMessage());
                    }
                } else {
                    callback.onError("Erreur lors de la suppression de l'offre");
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<Object>> call, Throwable t) {
                Log.e(TAG, "Error unsaving job", t);
                callback.onError("Erreur de connexion: " + t.getMessage());
            }
        });
    }
}
