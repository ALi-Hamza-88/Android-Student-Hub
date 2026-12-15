package com.example.alihamza.activities;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.alihamza.R;
import com.example.alihamza.database.DatabaseHelper;
import com.example.alihamza.model.Student;
import com.example.alihamza.utils.ThemeHelper;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

public class EditStudentActivity extends AppCompatActivity {

    private TextInputEditText etName, etRoll, etDept, etPhone, etEmail;
    private ImageView ivProfile;
    private String selectedImageUri = null;
    private DatabaseHelper dbHelper;
    private Student student;

    private final ActivityResultLauncher<String> imagePickerLauncher = registerForActivityResult(
            new ActivityResultContracts.GetContent(),
            uri -> {
                if (uri != null) {
                    try {
                        String fileName = "student_" + System.currentTimeMillis() + ".jpg";
                        InputStream inputStream = getContentResolver().openInputStream(uri);
                        File file = new File(getFilesDir(), fileName);
                        FileOutputStream outputStream = new FileOutputStream(file);
                        byte[] buffer = new byte[1024];
                        int read;
                        while ((read = inputStream.read(buffer)) != -1) {
                            outputStream.write(buffer, 0, read);
                        }
                        outputStream.close();
                        inputStream.close();

                        selectedImageUri = file.getAbsolutePath();
                        ivProfile.setImageTintList(null);
                        ivProfile.setImageURI(Uri.fromFile(file));
                        ivProfile.setPadding(0, 0, 0, 0);
                        ivProfile.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Failed to load image", Toast.LENGTH_SHORT).show();
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeHelper.applyTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_student);

        // Add gap from the top (Status Bar)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(v.getPaddingLeft(), systemBars.top, v.getPaddingRight(), v.getPaddingBottom());
            return insets;
        });

        dbHelper = new DatabaseHelper(this);
        student = (Student) getIntent().getSerializableExtra("student");

        etName = findViewById(R.id.et_edit_name);
        etRoll = findViewById(R.id.et_edit_roll);
        etDept = findViewById(R.id.et_edit_dept);
        etPhone = findViewById(R.id.et_edit_phone);
        etEmail = findViewById(R.id.et_edit_email);
        ivProfile = findViewById(R.id.iv_edit_profile);
        FloatingActionButton fabPickImage = findViewById(R.id.fab_edit_pick_image);
        Button btnUpdate = findViewById(R.id.btn_update);

        if (student != null) {
            etName.setText(student.getName());
            etRoll.setText(student.getRollNumber());
            etDept.setText(student.getDepartment());
            etPhone.setText(student.getPhoneNumber());
            etEmail.setText(student.getEmail());
            selectedImageUri = student.getImagePath();

            if (selectedImageUri != null && !selectedImageUri.isEmpty()) {
                File file = new File(selectedImageUri);
                ivProfile.setImageTintList(null);
                if (file.exists()) {
                    ivProfile.setImageURI(Uri.fromFile(file));
                } else {
                    ivProfile.setImageURI(Uri.parse(selectedImageUri));
                }
                ivProfile.setPadding(0, 0, 0, 0);
                ivProfile.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
        }

        fabPickImage.setOnClickListener(v -> imagePickerLauncher.launch("image/*"));
        btnUpdate.setOnClickListener(v -> updateStudent());
    }

    private void updateStudent() {
        String name = etName.getText().toString().trim();
        String roll = etRoll.getText().toString().trim();
        String dept = etDept.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        if (TextUtils.isEmpty(name) || TextUtils.isEmpty(roll) || TextUtils.isEmpty(dept)
                || TextUtils.isEmpty(phone) || TextUtils.isEmpty(email)) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        student.setName(name);
        student.setRollNumber(roll);
        student.setDepartment(dept);
        student.setPhoneNumber(phone);
        student.setEmail(email);
        student.setImagePath(selectedImageUri);

        int result = dbHelper.updateStudent(student);

        if (result > 0) {
            Toast.makeText(this, "Student updated successfully", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Error updating student", Toast.LENGTH_SHORT).show();
        }
    }
}
