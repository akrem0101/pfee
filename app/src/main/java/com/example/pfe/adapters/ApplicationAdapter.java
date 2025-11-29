package com.example.pfe.adapters;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pfe.R;
import com.example.pfe.models.Application;
import com.google.android.material.card.MaterialCardView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ApplicationAdapter extends RecyclerView.Adapter<ApplicationAdapter.ApplicationViewHolder> {

    private List<Application> applications;
    private OnApplicationClickListener listener;

    public interface OnApplicationClickListener {
        void onApplicationClick(Application application);
    }

    public ApplicationAdapter(List<Application> applications, OnApplicationClickListener listener) {
        this.applications = applications;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ApplicationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_application_card, parent, false);
        return new ApplicationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ApplicationViewHolder holder, int position) {
        Application application = applications.get(position);
        holder.bind(application, listener);
    }

    @Override
    public int getItemCount() {
        return applications.size();
    }

    public void updateApplications(List<Application> newApplications) {
        this.applications = newApplications;
        notifyDataSetChanged();
    }

    static class ApplicationViewHolder extends RecyclerView.ViewHolder {
        private MaterialCardView cardView;
        private TextView tvJobTitle;
        private TextView tvCompanyName;
        private TextView tvStatus;
        private TextView tvAppliedDate;

        public ApplicationViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.card_application);
            tvJobTitle = itemView.findViewById(R.id.tv_job_title);
            tvCompanyName = itemView.findViewById(R.id.tv_company_name);
            tvStatus = itemView.findViewById(R.id.tv_status);
            tvAppliedDate = itemView.findViewById(R.id.tv_applied_date);
        }

        public void bind(Application application, OnApplicationClickListener listener) {
            // Display job info if available
            if (application.getJob() != null) {
                tvJobTitle.setText(application.getJob().getTitle());
                if (application.getJob().getCompany() != null) {
                    tvCompanyName.setText(application.getJob().getCompany().getCompanyName());
                } else {
                    tvCompanyName.setText("Entreprise");
                }
            } else {
                tvJobTitle.setText("Offre");
                tvCompanyName.setText("Entreprise");
            }

            // Format and display status
            String status = application.getStatus();
            if (status != null) {
                switch (status.toLowerCase()) {
                    case "pending":
                        tvStatus.setText("En attente");
                        tvStatus.setTextColor(Color.parseColor("#FFA500")); // Orange
                        break;
                    case "accepted":
                        tvStatus.setText("Acceptée");
                        tvStatus.setTextColor(Color.parseColor("#4CAF50")); // Green
                        break;
                    case "rejected":
                        tvStatus.setText("Rejetée");
                        tvStatus.setTextColor(Color.parseColor("#F44336")); // Red
                        break;
                    default:
                        tvStatus.setText(status);
                }
            }

            // Format and display applied date
            if (application.getAppliedAt() != null) {
                try {
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                    tvAppliedDate.setText("Postulé le " + sdf.format(new Date(application.getAppliedAt())));
                } catch (Exception e) {
                    tvAppliedDate.setText("Date inconnue");
                }
            }

            cardView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onApplicationClick(application);
                }
            });
        }
    }
}
