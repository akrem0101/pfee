package com.example.pfe.repository;

import android.content.Context;
import android.util.Log;

import com.example.pfe.api.ApiService;
import com.example.pfe.api.RetrofitClient;
import com.example.pfe.models.ApiResponse;
import com.example.pfe.models.Application;
import com.example.pfe.utils.SharedPreferencesManager;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ApplicationRepository {
    private ApiService apiService;
    private SharedPreferencesManager prefsManager;
    private static final String TAG = "ApplicationRepository";

    public ApplicationRepository(Context context) {
        apiService = RetrofitClient.getInstance().getApiService();
        prefsManager = new SharedPreferencesManager(context);
    }

    public interface ApplicationListCallback {
        void onSuccess(List<Application> applications);

        void onError(String error);
    }

    public interface ApplicationCallback {
        void onSuccess(Application application);

        void onError(String error);
    }

    public void getApplications(String studentId, String jobId, String status, ApplicationListCallback callback) {
        Call<ApiResponse<List<Application>>> call = apiService.getApplications(studentId, jobId, status);

        call.enqueue(new Callback<ApiResponse<List<Application>>>() {
            @Override
            public void onResponse(Call<ApiResponse<List<Application>>> call,
                    Response<ApiResponse<List<Application>>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().getSuccess()) {
                        callback.onSuccess(response.body().getData());
                    } else {
                        callback.onError(response.body().getMessage());
                    }
                } else {
                    callback.onError("Erreur lors de la récupération des candidatures");
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<List<Application>>> call, Throwable t) {
                Log.e(TAG, "Error fetching applications", t);
                callback.onError("Erreur de connexion: " + t.getMessage());
            }
        });
    }

    public void createApplication(Application application, ApplicationCallback callback) {
        Call<ApiResponse<Application>> call = apiService.createApplication(application);

        call.enqueue(new Callback<ApiResponse<Application>>() {
            @Override
            public void onResponse(Call<ApiResponse<Application>> call, Response<ApiResponse<Application>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().getSuccess()) {
                        callback.onSuccess(response.body().getData());
                    } else {
                        callback.onError(response.body().getMessage());
                    }
                } else {
                    callback.onError("Erreur lors de la création de la candidature");
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<Application>> call, Throwable t) {
                Log.e(TAG, "Error creating application", t);
                callback.onError("Erreur de connexion: " + t.getMessage());
            }
        });
    }

    public void getApplicationById(String applicationId, ApplicationCallback callback) {
        Call<ApiResponse<Application>> call = apiService.getApplicationById(applicationId);

        call.enqueue(new Callback<ApiResponse<Application>>() {
            @Override
            public void onResponse(Call<ApiResponse<Application>> call, Response<ApiResponse<Application>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().getSuccess()) {
                        callback.onSuccess(response.body().getData());
                    } else {
                        callback.onError(response.body().getMessage());
                    }
                } else {
                    callback.onError("Erreur lors de la récupération de la candidature");
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<Application>> call, Throwable t) {
                Log.e(TAG, "Error fetching application", t);
                callback.onError("Erreur de connexion: " + t.getMessage());
            }
        });
    }
}
