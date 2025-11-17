package com.example.pfe.repository;

import android.content.Context;
import android.util.Log;

import com.example.pfe.api.ApiService;
import com.example.pfe.api.RetrofitClient;
import com.example.pfe.models.ApiResponse;
import com.example.pfe.models.LoginRequest;
import com.example.pfe.models.LoginResponse;
import com.example.pfe.models.User;
import com.example.pfe.utils.SharedPreferencesManager;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AuthRepository {
    private ApiService apiService;
    private SharedPreferencesManager prefsManager;
    private static final String TAG = "AuthRepository";

    public AuthRepository(Context context) {
        apiService = RetrofitClient.getInstance().getApiService();
        prefsManager = new SharedPreferencesManager(context);
    }

    public interface LoginCallback {
        void onSuccess(User user, String token);
        void onError(String error);
    }

    public interface RegisterCallback {
        void onSuccess(User user, String token);
        void onError(String error);
    }

    public void login(String email, String password, LoginCallback callback) {
        LoginRequest loginRequest = new LoginRequest(email, password);
        Call<ApiResponse<LoginResponse>> call = apiService.login(loginRequest);
        
        call.enqueue(new Callback<ApiResponse<LoginResponse>>() {
            @Override
            public void onResponse(Call<ApiResponse<LoginResponse>> call, Response<ApiResponse<LoginResponse>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().getSuccess()) {
                        LoginResponse loginResponse = response.body().getData();
                        if (loginResponse != null) {
                            String token = loginResponse.getToken();
                            User user = loginResponse.getUser();
                            
                            // Save token and user info
                            prefsManager.saveToken(token);
                            if (user != null) {
                                prefsManager.saveUserId(user.getId());
                                prefsManager.saveUserEmail(user.getEmail());
                                prefsManager.saveUserRole(user.getRole());
                            }
                            
                            callback.onSuccess(user, token);
                        } else {
                            callback.onError("Réponse invalide du serveur");
                        }
                    } else {
                        callback.onError(response.body().getMessage());
                    }
                } else {
                    callback.onError("Email ou mot de passe incorrect");
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<LoginResponse>> call, Throwable t) {
                Log.e(TAG, "Login error", t);
                callback.onError("Erreur de connexion: " + t.getMessage());
            }
        });
    }

    public void register(User user, RegisterCallback callback) {
        Call<ApiResponse<LoginResponse>> call = apiService.register(user);
        
        call.enqueue(new Callback<ApiResponse<LoginResponse>>() {
            @Override
            public void onResponse(Call<ApiResponse<LoginResponse>> call, Response<ApiResponse<LoginResponse>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().getSuccess()) {
                        LoginResponse registerResponse = response.body().getData();
                        if (registerResponse != null) {
                            String token = registerResponse.getToken();
                            User registeredUser = registerResponse.getUser();
                            
                            // Save token and user info (auto-login after registration)
                            prefsManager.saveToken(token);
                            if (registeredUser != null) {
                                prefsManager.saveUserId(registeredUser.getId());
                                prefsManager.saveUserEmail(registeredUser.getEmail());
                                prefsManager.saveUserRole(registeredUser.getRole());
                            }
                            
                            callback.onSuccess(registeredUser, token);
                        } else {
                            callback.onError("Réponse invalide du serveur");
                        }
                    } else {
                        callback.onError(response.body().getMessage());
                    }
                } else {
                    callback.onError("Erreur lors de l'inscription");
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<LoginResponse>> call, Throwable t) {
                Log.e(TAG, "Register error", t);
                callback.onError("Erreur de connexion: " + t.getMessage());
            }
        });
    }

    public void logout() {
        prefsManager.logout();
    }

    public boolean isLoggedIn() {
        return prefsManager.isLoggedIn();
    }
}

