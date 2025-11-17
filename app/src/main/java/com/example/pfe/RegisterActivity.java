package com.example.pfe;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.pfe.models.User;
import com.example.pfe.repository.AuthRepository;

public class RegisterActivity extends AppCompatActivity {
    private EditText etFirstName, etLastName, etEmail, etPhone, etPassword, etConfirmPassword;
    private EditText etUniversity, etSpecialty, etYear; // Student fields
    private EditText etCompanyName, etCompanyDescription, etCompanyLocation; // Company fields
    private Button btnRegister;
    private TextView btnStudent, btnCompany, tvLogin;
    private LinearLayout studentFields, companyFields;
    private AuthRepository authRepository;
    private boolean isStudent = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.register), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        authRepository = new AuthRepository(this);
        initViews();
        setupClickListeners();
    }

    private void initViews() {
        // Role selector
        btnStudent = findViewById(R.id.btn_student);
        btnCompany = findViewById(R.id.btn_company);
        studentFields = findViewById(R.id.student_fields);
        companyFields = findViewById(R.id.company_fields);

        // Common fields
        etFirstName = findViewById(R.id.editText_firstName);
        etLastName = findViewById(R.id.editText_lastName);
        etEmail = findViewById(R.id.editText_email);
        etPhone = findViewById(R.id.editText_phone);
        etPassword = findViewById(R.id.editText_password);
        etConfirmPassword = findViewById(R.id.editText_confirmPassword);

        // Student fields
        etUniversity = findViewById(R.id.editText_university);
        etSpecialty = findViewById(R.id.editText_specialty);
        etYear = findViewById(R.id.editText_year);

        // Company fields
        etCompanyName = findViewById(R.id.editText_companyName);
        etCompanyDescription = findViewById(R.id.editText_companyDescription);
        etCompanyLocation = findViewById(R.id.editText_companyLocation);

        // Buttons
        btnRegister = findViewById(R.id.button_register);
        tvLogin = findViewById(R.id.textView_login_link);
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

        btnRegister.setOnClickListener(v -> performRegister());

        tvLogin.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, login.class);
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
            studentFields.setVisibility(View.VISIBLE);
            companyFields.setVisibility(View.GONE);
        } else {
            btnCompany.setBackgroundResource(R.drawable.bg_button_selected);
            btnCompany.setTextColor(getResources().getColor(android.R.color.white, getTheme()));
            btnStudent.setBackgroundResource(android.R.color.transparent);
            btnStudent.setTextColor(getResources().getColor(android.R.color.darker_gray, getTheme()));
            studentFields.setVisibility(View.GONE);
            companyFields.setVisibility(View.VISIBLE);
        }
    }

    private void performRegister() {
        // Validate common fields
        String firstName = etFirstName.getText().toString().trim();
        String lastName = etLastName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirmPassword = etConfirmPassword.getText().toString().trim();

        if (TextUtils.isEmpty(firstName)) {
            etFirstName.setError("Le prénom est requis");
            return;
        }

        if (TextUtils.isEmpty(lastName)) {
            etLastName.setError("Le nom est requis");
            return;
        }

        if (TextUtils.isEmpty(email) || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Email invalide");
            return;
        }

        if (TextUtils.isEmpty(password) || password.length() < 6) {
            etPassword.setError("Le mot de passe doit contenir au moins 6 caractères");
            return;
        }

        if (!password.equals(confirmPassword)) {
            etConfirmPassword.setError("Les mots de passe ne correspondent pas");
            return;
        }

        // Validate role-specific fields
        if (isStudent) {
            String university = etUniversity.getText().toString().trim();
            String specialty = etSpecialty.getText().toString().trim();
            String yearStr = etYear.getText().toString().trim();

            if (TextUtils.isEmpty(university)) {
                etUniversity.setError("L'université est requise");
                return;
            }

            if (TextUtils.isEmpty(specialty)) {
                etSpecialty.setError("La spécialité est requise");
                return;
            }

            // Create user object
            User user = new User();
            user.setEmail(email);
            user.setPassword(password);
            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setRole("student");
            user.setPhone(phone);
            user.setUniversity(university);
            user.setSpecialty(specialty);
            if (!TextUtils.isEmpty(yearStr)) {
                try {
                    user.setYear(Integer.parseInt(yearStr));
                } catch (NumberFormatException e) {
                    etYear.setError("Année invalide");
                    return;
                }
            }

            registerUser(user);
        } else {
            String companyName = etCompanyName.getText().toString().trim();
            String companyDescription = etCompanyDescription.getText().toString().trim();
            String companyLocation = etCompanyLocation.getText().toString().trim();

            if (TextUtils.isEmpty(companyName)) {
                etCompanyName.setError("Le nom de l'entreprise est requis");
                return;
            }

            // Create user object
            User user = new User();
            user.setEmail(email);
            user.setPassword(password);
            user.setFirstName(firstName);
            user.setLastName(lastName);
            user.setRole("company");
            user.setPhone(phone);
            user.setCompanyName(companyName);
            user.setCompanyDescription(companyDescription);
            user.setCompanyLocation(companyLocation);

            registerUser(user);
        }
    }

    private void registerUser(User user) {
        btnRegister.setEnabled(false);
        btnRegister.setText("Inscription...");

        authRepository.register(user, new AuthRepository.RegisterCallback() {
            @Override
            public void onSuccess(User registeredUser, String token) {
                runOnUiThread(() -> {
                    btnRegister.setEnabled(true);
                    btnRegister.setText("S'inscrire");
                    Toast.makeText(RegisterActivity.this, "Inscription réussie!", Toast.LENGTH_SHORT).show();
                    
                    // Navigate directly to HomeActivity (user is auto-logged in)
                    Intent intent = new Intent(RegisterActivity.this, HomeActivity.class);
                    startActivity(intent);
                    finish();
                });
            }

            @Override
            public void onError(String error) {
                runOnUiThread(() -> {
                    btnRegister.setEnabled(true);
                    btnRegister.setText("S'inscrire");
                    Toast.makeText(RegisterActivity.this, error, Toast.LENGTH_LONG).show();
                });
            }
        });
    }
}

