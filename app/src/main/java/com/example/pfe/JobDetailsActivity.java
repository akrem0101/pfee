package com.example.pfe;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.pfe.models.Application;
import com.example.pfe.models.Job;
import com.example.pfe.repository.ApplicationRepository;
import com.example.pfe.repository.JobRepository;
import com.example.pfe.repository.SavedJobRepository;
import com.example.pfe.utils.SharedPreferencesManager;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

public class JobDetailsActivity extends AppCompatActivity {

    private TextView tvJobTitle, tvCompanyName, tvLocation, tvDuration;
    private TextView tvDescription, tvRequirements;
    private ChipGroup chipGroupSkills;
    private Button btnApply;
    private ImageButton btnBack, btnSave;
    private ProgressBar progressBar;
    private LinearLayout contentLayout;

    private JobRepository jobRepository;
    private ApplicationRepository applicationRepository;
    private SavedJobRepository savedJobRepository;
    private SharedPreferencesManager prefsManager;

    private String jobId;
    private Job currentJob;
    private boolean isSaved = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_job_details);

        // Initialize repositories
        jobRepository = new JobRepository(this);
        applicationRepository = new ApplicationRepository(this);
        savedJobRepository = new SavedJobRepository(this);
        prefsManager = new SharedPreferencesManager(this);

        // Get job ID from intent
        jobId = getIntent().getStringExtra("JOB_ID");
        if (jobId == null) {
            Toast.makeText(this, "Erreur: ID de l'offre manquant", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        initViews();
        setupListeners();
        loadJobDetails();
    }

    private void initViews() {
        tvJobTitle = findViewById(R.id.tv_job_title);
        tvCompanyName = findViewById(R.id.tv_company_name);
        tvLocation = findViewById(R.id.tv_location);
        tvDuration = findViewById(R.id.tv_duration);
        tvDescription = findViewById(R.id.tv_description);
        tvRequirements = findViewById(R.id.tv_requirements);
        chipGroupSkills = findViewById(R.id.chip_group_skills);
        btnApply = findViewById(R.id.btn_apply);
        btnBack = findViewById(R.id.btn_back);
        btnSave = findViewById(R.id.btn_save);
        progressBar = findViewById(R.id.progress_bar);
        contentLayout = findViewById(R.id.content_layout);
    }

    private void setupListeners() {
        btnBack.setOnClickListener(v -> finish());

        btnSave.setOnClickListener(v -> toggleSaveJob());

        btnApply.setOnClickListener(v -> applyToJob());
    }

    private void loadJobDetails() {
        showLoading(true);
        jobRepository.getJobById(jobId, new JobRepository.JobCallback() {
            @Override
            public void onSuccess(Job job) {
                currentJob = job;
                runOnUiThread(() -> {
                    displayJobDetails(job);
                    showLoading(false);
                });
            }

            @Override
            public void onError(String error) {
                runOnUiThread(() -> {
                    Toast.makeText(JobDetailsActivity.this, error, Toast.LENGTH_SHORT).show();
                    showLoading(false);
                    finish();
                });
            }
        });
    }

    private void displayJobDetails(Job job) {
        tvJobTitle.setText(job.getTitle());

        if (job.getCompany() != null) {
            tvCompanyName.setText(job.getCompany().getCompanyName());
        } else {
            tvCompanyName.setText("Entreprise");
        }

        tvLocation.setText(job.getLocation() != null ? job.getLocation() : "Non spécifié");

        if (job.getDuration() != null) {
            tvDuration.setText(job.getDuration() + " mois");
        } else {
            tvDuration.setText("Durée non spécifiée");
        }

        tvDescription.setText(job.getDescription());
        tvRequirements.setText(job.getRequirements() != null ? job.getRequirements() : "Aucune exigence spécifiée");

        // Display skills as chips
        if (job.getSkills() != null && !job.getSkills().isEmpty()) {
            chipGroupSkills.removeAllViews();
            for (String skill : job.getSkills()) {
                Chip chip = new Chip(this);
                chip.setText(skill);
                chip.setChipBackgroundColorResource(R.color.primary_blue);
                chip.setTextColor(getResources().getColor(android.R.color.white, getTheme()));
                chipGroupSkills.addView(chip);
            }
        }
    }

    private void toggleSaveJob() {
        String userId = prefsManager.getUserId();
        if (userId == null) {
            Toast.makeText(this, "Veuillez vous connecter", Toast.LENGTH_SHORT).show();
            return;
        }

        if (isSaved) {
            savedJobRepository.unsaveJob(userId, jobId, new SavedJobRepository.SaveJobCallback() {
                @Override
                public void onSuccess() {
                    runOnUiThread(() -> {
                        isSaved = false;
                        btnSave.setImageResource(R.drawable.ic_bookmark_border);
                        Toast.makeText(JobDetailsActivity.this, "Offre retirée des favoris", Toast.LENGTH_SHORT).show();
                    });
                }

                @Override
                public void onError(String error) {
                    runOnUiThread(() -> Toast.makeText(JobDetailsActivity.this, error, Toast.LENGTH_SHORT).show());
                }
            });
        } else {
            savedJobRepository.saveJob(userId, jobId, new SavedJobRepository.SaveJobCallback() {
                @Override
                public void onSuccess() {
                    runOnUiThread(() -> {
                        isSaved = true;
                        btnSave.setImageResource(R.drawable.ic_bookmark);
                        Toast.makeText(JobDetailsActivity.this, "Offre sauvegardée", Toast.LENGTH_SHORT).show();
                    });
                }

                @Override
                public void onError(String error) {
                    runOnUiThread(() -> Toast.makeText(JobDetailsActivity.this, error, Toast.LENGTH_SHORT).show());
                }
            });
        }
    }

    private void applyToJob() {
        String userId = prefsManager.getUserId();
        if (userId == null) {
            Toast.makeText(this, "Veuillez vous connecter", Toast.LENGTH_SHORT).show();
            return;
        }

        Application application = new Application();
        application.setStudentId(userId);
        application.setJobId(jobId);
        application.setStatus("pending");

        btnApply.setEnabled(false);
        btnApply.setText("Candidature en cours...");

        applicationRepository.createApplication(application, new ApplicationRepository.ApplicationCallback() {
            @Override
            public void onSuccess(Application app) {
                runOnUiThread(() -> {
                    Toast.makeText(JobDetailsActivity.this, "Candidature envoyée avec succès!", Toast.LENGTH_SHORT)
                            .show();
                    btnApply.setText("Candidature envoyée");
                    btnApply.setBackgroundColor(getResources().getColor(R.color.success_green, getTheme()));
                });
            }

            @Override
            public void onError(String error) {
                runOnUiThread(() -> {
                    Toast.makeText(JobDetailsActivity.this, error, Toast.LENGTH_SHORT).show();
                    btnApply.setEnabled(true);
                    btnApply.setText("Postuler");
                });
            }
        });
    }

    private void showLoading(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        contentLayout.setVisibility(show ? View.GONE : View.VISIBLE);
    }
}
