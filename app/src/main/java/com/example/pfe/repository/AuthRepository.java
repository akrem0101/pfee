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
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AuthRepository {
    private ApiService apiService;
    private SharedPreferencesManager prefsManager;
    private FirebaseAuth mAuth;
    private static final String TAG = "AuthRepository";

    public AuthRepository(Context context) {
        apiService = RetrofitClient.getInstance().getApiService();
        prefsManager = new SharedPreferencesManager(context);
        mAuth = FirebaseAuth.getInstance();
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
        // 1. Login with Firebase
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        // Firebase login success
                        Log.d(TAG, "Firebase login success");
                        FirebaseUser firebaseUser = mAuth.getCurrentUser();

                        // 2. Login with Backend (to get JWT and User Data)
                        performBackendLogin(email, password, callback);
                    } else {
                        // Firebase login failed
                        Log.w(TAG, "Firebase login failure", task.getException());

                        // Provide user-friendly error messages
                        String errorMessage = "Erreur de connexion";
                        if (task.getException() != null) {
                            String exceptionMessage = task.getException().getMessage();
                            if (exceptionMessage != null) {
                                if (exceptionMessage.contains("network") ||
                                        exceptionMessage.contains("timeout") ||
                                        exceptionMessage.contains("connection")) {
                                    errorMessage = "Erreur réseau: Vérifiez votre connexion Internet et réessayez";
                                } else if (exceptionMessage.contains("password")) {
                                    errorMessage = "Email ou mot de passe incorrect";
                                } else if (exceptionMessage.contains("user")) {
                                    errorMessage = "Utilisateur non trouvé";
                                } else {
                                    errorMessage = "Erreur Firebase: " + exceptionMessage;
                                }
                            }
                        }
                        callback.onError(errorMessage);
                    }
                });
    }

    private void performBackendLogin(String email, String password, LoginCallback callback) {
        LoginRequest loginRequest = new LoginRequest(email, password);
        Call<ApiResponse<LoginResponse>> call = apiService.login(loginRequest);

        call.enqueue(new Callback<ApiResponse<LoginResponse>>() {
            @Override
            public void onResponse(Call<ApiResponse<LoginResponse>> call,
                    Response<ApiResponse<LoginResponse>> response) {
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
                    // If backend fails but Firebase succeeded, it means data is out of sync
                    // For now, we report the error
                    callback.onError("Erreur Backend: Email ou mot de passe incorrect");
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<LoginResponse>> call, Throwable t) {
                Log.e(TAG, "Login error", t);
                callback.onError("Erreur de connexion Backend: " + t.getMessage());
            }
        });
    }

    public void register(User user, RegisterCallback callback) {
        // 1. Create user in Firebase
        mAuth.createUserWithEmailAndPassword(user.getEmail(), user.getPassword())
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        // Firebase register success
                        Log.d(TAG, "Firebase register success");

                        // 2. Create user in Backend
                        performBackendRegister(user, callback);
                    } else {
                        // Firebase register failed
                        Log.w(TAG, "Firebase register failure", task.getException());
                        callback.onError("Erreur Firebase: " + task.getException().getMessage());
                    }
                });
    }

    private void performBackendRegister(User user, RegisterCallback callback) {
        Call<ApiResponse<LoginResponse>> call = apiService.register(user);

        call.enqueue(new Callback<ApiResponse<LoginResponse>>() {
            @Override
            public void onResponse(Call<ApiResponse<LoginResponse>> call,
                    Response<ApiResponse<LoginResponse>> response) {
                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().getSuccess()) {
                        LoginResponse registerResponse = response.body().getData();
                        if (registerResponse != null) {
                            String token = registerResponse.getToken();
                            User registeredUser = registerResponse.getUser();

                            // Save token and user info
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
                    callback.onError("Erreur lors de l'inscription Backend");
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<LoginResponse>> call, Throwable t) {
                Log.e(TAG, "Register error", t);
                callback.onError("Erreur de connexion Backend: " + t.getMessage());
            }
        });
    }

    public void logout() {
        mAuth.signOut();
        prefsManager.logout();
    }

    public boolean isLoggedIn() {
        return mAuth.getCurrentUser() != null && prefsManager.isLoggedIn();
    }
}
