package com.example.pfe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pfe.adapters.JobAdapter;
import com.example.pfe.models.Job;
import com.example.pfe.repository.SavedJobRepository;
import com.example.pfe.utils.SharedPreferencesManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class SavedJobsActivity extends AppCompatActivity {

    private RecyclerView recyclerViewSavedJobs;
    private JobAdapter jobAdapter;
    private ProgressBar progressBar;
    private LinearLayout emptyStateLayout;
    private ImageButton btnBack;
    private BottomNavigationView bottomNavigationView;

    private SavedJobRepository savedJobRepository;
    private SharedPreferencesManager prefsManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saved_jobs);

        savedJobRepository = new SavedJobRepository(this);
        prefsManager = new SharedPreferencesManager(this);

        initViews();
        setupRecyclerView();
        setupBottomNavigation();
        loadSavedJobs();
    }

    private void initViews() {
        recyclerViewSavedJobs = findViewById(R.id.recycler_view_saved_jobs);
        progressBar = findViewById(R.id.progress_bar);
        emptyStateLayout = findViewById(R.id.empty_state_layout);
        btnBack = findViewById(R.id.btn_back);
        bottomNavigationView = findViewById(R.id.bottom_nav);

        btnBack.setOnClickListener(v -> finish());
    }

    private void setupRecyclerView() {
        jobAdapter = new JobAdapter(new ArrayList<>(), job -> {
            // Navigate to job details
            Intent intent = new Intent(SavedJobsActivity.this, JobDetailsActivity.class);
            intent.putExtra("JOB_ID", job.getId());
            startActivity(intent);
        });

        recyclerViewSavedJobs.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewSavedJobs.setAdapter(jobAdapter);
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
                // Already on saved screen
                return true;
            } else if (itemId == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                finish();
                return true;
            }
            return false;
        });
        bottomNavigationView.setSelectedItemId(R.id.nav_saved);
    }

    private void loadSavedJobs() {
        String userId = prefsManager.getUserId();
        if (userId == null) {
            Toast.makeText(this, "Veuillez vous connecter", Toast.LENGTH_SHORT).show();
            showEmptyState(true);
            return;
        }

        showLoading(true);
        savedJobRepository.getSavedJobs(userId, new SavedJobRepository.SavedJobsCallback() {
            @Override
            public void onSuccess(List<Job> jobs) {
                runOnUiThread(() -> {
                    showLoading(false);
                    if (jobs.isEmpty()) {
                        showEmptyState(true);
                    } else {
                        showEmptyState(false);
                        jobAdapter.updateJobs(jobs);
                    }
                });
            }

            @Override
            public void onError(String error) {
                runOnUiThread(() -> {
                    showLoading(false);
                    Toast.makeText(SavedJobsActivity.this, error, Toast.LENGTH_SHORT).show();
                    showEmptyState(true);
                });
            }
        });
    }

    private void showLoading(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        recyclerViewSavedJobs.setVisibility(show ? View.GONE : View.VISIBLE);
    }

    private void showEmptyState(boolean show) {
        emptyStateLayout.setVisibility(show ? View.VISIBLE : View.GONE);
        recyclerViewSavedJobs.setVisibility(show ? View.GONE : View.VISIBLE);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadSavedJobs(); // Refresh when returning to this activity
    }
}
