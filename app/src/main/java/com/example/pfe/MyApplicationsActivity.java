package com.example.pfe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android:widget.ImageButton;
import android:widget.LinearLayout;
import android:widget.ProgressBar;
import android:widget.TextView;
import android:widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pfe.adapters.ApplicationAdapter;
import com.example.pfe.models.Application;
import com.example.pfe.repository.ApplicationRepository;
import com.example.pfe.utils.SharedPreferencesManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class MyApplicationsActivity extends AppCompatActivity {

    private RecyclerView recyclerViewApplications;
    private ApplicationAdapter applicationAdapter;
    private ProgressBar progressBar;
    private LinearLayout emptyStateLayout;
    private ImageButton btnBack;
    private BottomNavigationView bottomNavigationView;

    private ApplicationRepository applicationRepository;
    private SharedPreferencesManager prefsManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_applications);

        applicationRepository = new ApplicationRepository(this);
        prefsManager = new SharedPreferencesManager(this);

        initViews();
        setupRecyclerView();
        setupBottomNavigation();
        loadApplications();
    }

    private void initViews() {
        recyclerViewApplications = findViewById(R.id.recycler_view_applications);
        progressBar = findViewById(R.id.progress_bar);
        emptyStateLayout = findViewById(R.id.empty_state_layout);
        btnBack = findViewById(R.id.btn_back);
        bottomNavigationView = findViewById(R.id.bottom_nav);

        btnBack.setOnClickListener(v -> finish());
    }

    private void setupRecyclerView() {
        applicationAdapter = new ApplicationAdapter(new ArrayList<>(), application -> {
            // Navigate to job details
            Intent intent = new Intent(MyApplicationsActivity.this, JobDetailsActivity.class);
            intent.putExtra("JOB_ID", application.getJobId());
            startActivity(intent);
        });

        recyclerViewApplications.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewApplications.setAdapter(applicationAdapter);
    }

    private void setupBottomNavigation() {
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                startActivity(new Intent(this, HomeActivity.class));
                finish();
                return true;
            } else if (itemId == R.id.nav_search) {
                startActivity(new Intent(this, SearchActivity.class));
                finish();
                return true;
            } else if (itemId == R.id.nav_saved) {
                startActivity(new Intent(this, SavedJobsActivity.class));
                finish();
                return true;
            } else if (itemId == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                finish();
                return true;
            }
            return false;
        });
        bottomNavigationView.setSelectedItemId(R.id.nav_profile);
    }

    private void loadApplications() {
        String userId = prefsManager.getUserId();
        if (userId == null) {
            Toast.makeText(this, "Veuillez vous connecter", Toast.LENGTH_SHORT).show();
            showEmptyState(true);
            return;
        }

        showLoading(true);
        applicationRepository.getApplications(userId, null, null, new ApplicationRepository.ApplicationListCallback() {
            @Override
            public void onSuccess(List<Application> applications) {
                runOnUiThread(() -> {
                    showLoading(false);
                    if (applications.isEmpty()) {
                        showEmptyState(true);
                    } else {
                        showEmptyState(false);
                        applicationAdapter.updateApplications(applications);
                    }
                });
            }

            @Override
            public void onError(String error) {
                runOnUiThread(() -> {
                    showLoading(false);
                    Toast.makeText(MyApplicationsActivity.this, error, Toast.LENGTH_SHORT).show();
                    showEmptyState(true);
                });
            }
        });
    }

    private void showLoading(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        recyclerViewApplications.setVisibility(show ? View.GONE : View.VISIBLE);
    }

    private void showEmptyState(boolean show) {
        emptyStateLayout.setVisibility(show ? View.VISIBLE : View.GONE);
        recyclerViewApplications.setVisibility(show ? View.GONE : View.VISIBLE);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadApplications(); // Refresh when returning to this activity
    }
}
