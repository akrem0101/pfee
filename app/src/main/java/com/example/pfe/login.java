package com.example.pfe;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pfe.models.User;
import com.example.pfe.repository.AuthRepository;

public class login extends AppCompatActivity {
    private EditText etEmail, etPassword;
    private Button btnConnect;
    private TextView btnStudent, btnCompany, tvSignup;
    private AuthRepository authRepository;
    private boolean isStudent = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.login), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        authRepository = new AuthRepository(this);
        initViews();
        setupClickListeners();
    }

    private void initViews() {
        etEmail = findViewById(R.id.editText_email);
        etPassword = findViewById(R.id.editText_password);
        btnConnect = findViewById(R.id.button_connect);
        btnStudent = findViewById(R.id.btn_student);
        btnCompany = findViewById(R.id.btn_company);
        tvSignup = findViewById(R.id.textView_signup_link);
    }

    private void setupClickListeners() {
        btnStudent.setOnClickListener(v -> {
            isStudent = true;
            updateRoleSelector(true);
        });

        btnCompany.setOnClickListener(v -> {
            isStudent = false;
            updateRoleSelector(false);
        });

        btnConnect.setOnClickListener(v -> performLogin());

        tvSignup.setOnClickListener(v -> {
            Intent intent = new Intent(login.this, RegisterActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void updateRoleSelector(boolean studentSelected) {
        if (studentSelected) {
            btnStudent.setBackgroundResource(R.drawable.bg_button_selected);
            btnStudent.setTextColor(getResources().getColor(android.R.color.white, getTheme()));
            btnCompany.setBackgroundResource(android.R.color.transparent);
            btnCompany.setTextColor(getResources().getColor(android.R.color.darker_gray, getTheme()));
        } else {
            btnCompany.setBackgroundResource(R.drawable.bg_button_selected);
            btnCompany.setTextColor(getResources().getColor(android.R.color.white, getTheme()));
            btnStudent.setBackgroundResource(android.R.color.transparent);
            btnStudent.setTextColor(getResources().getColor(android.R.color.darker_gray, getTheme()));
        }
    }

    private void performLogin() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show();
            return;
        }

        btnConnect.setEnabled(false);
        btnConnect.setText("Connexion...");

        authRepository.login(email, password, new AuthRepository.LoginCallback() {
            @Override
            public void onSuccess(User user, String token) {
                runOnUiThread(() -> {
                    btnConnect.setEnabled(true);
                    btnConnect.setText("Se connecter");
                    Toast.makeText(login.this, "Connexion réussie!", Toast.LENGTH_SHORT).show();
                    
                    // Navigate to HomeActivity
                    Intent intent = new Intent(login.this, HomeActivity.class);
                    startActivity(intent);
                    finish();
                });
            }

            @Override
            public void onError(String error) {
                runOnUiThread(() -> {
                    btnConnect.setEnabled(true);
                    btnConnect.setText("Se connecter");
                    Toast.makeText(login.this, error, Toast.LENGTH_LONG).show();
                });
            }
        });
    }
}