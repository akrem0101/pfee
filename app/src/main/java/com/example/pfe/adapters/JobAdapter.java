package com.example.pfe.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.pfe.R;
import com.example.pfe.models.Job;
import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class JobAdapter extends RecyclerView.Adapter<JobAdapter.JobViewHolder> {

    private List<Job> jobs;
    private OnJobClickListener listener;

    public interface OnJobClickListener {
        void onJobClick(Job job);
    }

    public JobAdapter(List<Job> jobs, OnJobClickListener listener) {
        this.jobs = jobs;
        this.listener = listener;
    }

    @NonNull
    @Override
    public JobViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_job_card, parent, false);
        return new JobViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JobViewHolder holder, int position) {
        Job job = jobs.get(position);
        holder.bind(job, listener);
    }

    @Override
    public int getItemCount() {
        return jobs.size();
    }

    public void updateJobs(List<Job> newJobs) {
        this.jobs = newJobs;
        notifyDataSetChanged();
    }

    static class JobViewHolder extends RecyclerView.ViewHolder {
        private MaterialCardView cardView;
        private TextView tvJobTitle;
        private TextView tvCompanyName;
        private TextView tvLocation;
        private TextView tvDomain;

        public JobViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.card_job);
            tvJobTitle = itemView.findViewById(R.id.tv_job_title);
            tvCompanyName = itemView.findViewById(R.id.tv_company_name);
            tvLocation = itemView.findViewById(R.id.tv_location);
            tvDomain = itemView.findViewById(R.id.tv_domain);
        }

        public void bind(Job job, OnJobClickListener listener) {
            tvJobTitle.setText(job.getTitle());

            if (job.getCompany() != null) {
                tvCompanyName.setText(job.getCompany().getCompanyName());
            } else {
                tvCompanyName.setText("Entreprise");
            }

            tvLocation.setText(job.getLocation() != null ? job.getLocation() : "Non spécifié");

            // Format domain name
            String domain = job.getDomain();
            if (domain != null) {
                switch (domain.toLowerCase()) {
                    case "informatique":
                        tvDomain.setText("Informatique");
                        break;
                    case "marketing":
                        tvDomain.setText("Marketing");
                        break;
                    case "finance":
                        tvDomain.setText("Finance");
                        break;
                    case "genie":
                        tvDomain.setText("Génie");
                        break;
                    default:
                        tvDomain.setText(domain);
                }
            }

            cardView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onJobClick(job);
                }
            });
        }
    }
}
