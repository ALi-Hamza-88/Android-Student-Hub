package com.example.alihamza.activities;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.alihamza.R;
import com.example.alihamza.database.DatabaseHelper;
import com.example.alihamza.model.Student;
import com.example.alihamza.utils.ThemeHelper;

import java.io.File;

public class StudentDetailsActivity extends AppCompatActivity {

    private TextView tvName, tvRoll, tvDept, tvPhone, tvEmail;
    private ImageView ivProfile;
    private Student student;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeHelper.applyTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_details);

        dbHelper = new DatabaseHelper(this);
        student = (Student) getIntent().getSerializableExtra("student");

        tvName = findViewById(R.id.detail_name);
        tvRoll = findViewById(R.id.detail_roll);
        tvDept = findViewById(R.id.detail_dept);
        tvPhone = findViewById(R.id.detail_phone);
        tvEmail = findViewById(R.id.detail_email);
        ivProfile = findViewById(R.id.iv_detail_profile);
        Button btnEdit = findViewById(R.id.btn_edit);
        Button btnDelete = findViewById(R.id.btn_delete);

        displayData();

        btnEdit.setOnClickListener(v -> {
            Intent intent = new Intent(StudentDetailsActivity.this, EditStudentActivity.class);
            intent.putExtra("student", student);
            startActivity(intent);
        });

        btnDelete.setOnClickListener(v -> showDeleteDialog());
    }

    private void displayData() {
        if (student != null) {
            tvName.setText(student.getName());
            tvRoll.setText("Roll Number: " + student.getRollNumber());
            tvDept.setText(student.getDepartment());
            tvPhone.setText(student.getPhoneNumber());
            tvEmail.setText(student.getEmail());

            String imagePath = student.getImagePath();
            if (imagePath != null && !imagePath.isEmpty()) {
                File file = new File(imagePath);
                ivProfile.setImageTintList(null);
                if (file.exists()) {
                    ivProfile.setImageURI(Uri.fromFile(file));
                } else {
                    ivProfile.setImageURI(Uri.parse(imagePath));
                }
                ivProfile.setPadding(0, 0, 0, 0);
                ivProfile.setScaleType(ImageView.ScaleType.CENTER_CROP);
            } else {
                ivProfile.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(this, R.color.colorPrimary)));
                ivProfile.setImageResource(android.R.drawable.ic_menu_myplaces);
                ivProfile.setPadding(20, 20, 20, 20);
            }
        }
    }

    private void showDeleteDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Delete Student")
                .setMessage("Are you sure you want to delete this record?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    dbHelper.deleteStudent(student.getId());
                    Toast.makeText(this, "Student deleted", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .setNegativeButton("No", null)
                .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (student != null) {
            Student updatedStudent = dbHelper.getStudentById(student.getId());
            if (updatedStudent != null) {
                student = updatedStudent;
                displayData();
            }
        }
    }
}