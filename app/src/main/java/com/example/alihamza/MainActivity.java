package com.example.alihamza;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alihamza.activities.AddStudentActivity;
import com.example.alihamza.adapter.StudentAdapter;
import com.example.alihamza.database.DatabaseHelper;
import com.example.alihamza.model.Student;
import com.example.alihamza.utils.ThemeHelper;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private StudentAdapter adapter;
    private DatabaseHelper dbHelper;
    private TextView tvTotalCount;
    private LinearLayout emptyState;
    private List<Student> studentList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeHelper.applyTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);

        Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            toolbar.inflateMenu(R.menu.main_menu);
            toolbar.setOnMenuItemClickListener(item -> {
                if (item.getItemId() == R.id.action_toggle_theme) {
                    ThemeHelper.toggleTheme(this);
                    return true;
                }
                return false;
            });
        }
        
        recyclerView = findViewById(R.id.rv_students);
        tvTotalCount = findViewById(R.id.tv_total_count);
        emptyState = findViewById(R.id.empty_state);
        FloatingActionButton fabAdd = findViewById(R.id.fab_add);
        SearchView searchView = findViewById(R.id.search_view);

        EditText searchEditText = searchView.findViewById(androidx.appcompat.R.id.search_src_text);
        if (searchEditText != null) {
            searchEditText.setTextColor(ContextCompat.getColor(this, R.color.search_text_color));
            searchEditText.setHintTextColor(ContextCompat.getColor(this, R.color.text_secondary));
        }

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        loadStudents();

        fabAdd.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, AddStudentActivity.class));
        });

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                filter(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filter(newText);
                return false;
            }
        });
    }

    private void loadStudents() {
        studentList = dbHelper.getAllStudents();
        if (studentList.isEmpty()) {
            emptyState.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyState.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
        }
        
        adapter = new StudentAdapter(this, studentList);
        recyclerView.setAdapter(adapter);
        updateStudentCount(studentList.size());
    }

    private void filter(String text) {
        List<Student> filteredList = dbHelper.searchStudents(text);
        adapter.updateList(filteredList);
        updateStudentCount(filteredList.size());
        
        if (filteredList.isEmpty()) {
            emptyState.setVisibility(View.VISIBLE);
        } else {
            emptyState.setVisibility(View.GONE);
        }
    }

    private void updateStudentCount(int count) {
        tvTotalCount.setText(getString(R.string.total_students, count));
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadStudents();
    }
}