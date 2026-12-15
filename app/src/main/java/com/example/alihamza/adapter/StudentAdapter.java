package com.example.alihamza.adapter;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.example.alihamza.R;
import com.example.alihamza.activities.StudentDetailsActivity;
import com.example.alihamza.model.Student;

import java.io.File;
import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    private Context context;
    private List<Student> studentList;

    public StudentAdapter(Context context, List<Student> studentList) {
        this.context = context;
        this.studentList = studentList;
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_student, parent, false);
        return new StudentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        Student student = studentList.get(position);
        holder.tvName.setText(student.getName());
        holder.tvRoll.setText("Roll: " + student.getRollNumber());
        holder.tvDept.setText(student.getDepartment());

        String imagePath = student.getImagePath();
        if (imagePath != null && !imagePath.isEmpty()) {
            setScaledImage(holder.imgStudent, imagePath);
        } else {
            holder.imgStudent.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.colorPrimary)));
            holder.imgStudent.setImageResource(android.R.drawable.ic_menu_myplaces);
            holder.imgStudent.setPadding(12, 12, 12, 12);
            holder.imgStudent.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, StudentDetailsActivity.class);
            intent.putExtra("student", student);
            context.startActivity(intent);
        });
    }

    private void setScaledImage(ImageView imageView, String path) {
        try {
            File file = new File(path);
            if (file.exists()) {
                // Get dimensions of the image
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(path, options);

                // Calculate inSampleSize (target 120x120 for list item)
                options.inSampleSize = calculateInSampleSize(options, 120, 120);
                options.inJustDecodeBounds = false;

                Bitmap bitmap = BitmapFactory.decodeFile(path, options);
                imageView.setImageTintList(null);
                imageView.setImageBitmap(bitmap);
                imageView.setPadding(0, 0, 0, 0);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            } else {
                imageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.colorPrimary)));
                imageView.setImageResource(android.R.drawable.ic_menu_myplaces);
                imageView.setPadding(12, 12, 12, 12);
            }
        } catch (Exception e) {
            imageView.setImageTintList(ColorStateList.valueOf(ContextCompat.getColor(context, R.color.colorPrimary)));
            imageView.setImageResource(android.R.drawable.ic_menu_myplaces);
            imageView.setPadding(12, 12, 12, 12);
        }
    }

    private int calculateInSampleSize(BitmapFactory.Options options, int reqWidth, int reqHeight) {
        final int height = options.outHeight;
        final int width = options.outWidth;
        int inSampleSize = 1;

        if (height > reqHeight || width > reqWidth) {
            final int halfHeight = height / 2;
            final int halfWidth = width / 2;
            while ((halfHeight / inSampleSize) >= reqHeight && (halfWidth / inSampleSize) >= reqWidth) {
                inSampleSize *= 2;
            }
        }
        return inSampleSize;
    }

    @Override
    public int getItemCount() {
        return studentList.size();
    }

    public void updateList(List<Student> newList) {
        studentList = newList;
        notifyDataSetChanged();
    }

    public static class StudentViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvRoll, tvDept;
        ImageView imgStudent;

        public StudentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tv_student_name);
            tvRoll = itemView.findViewById(R.id.tv_roll_number);
            tvDept = itemView.findViewById(R.id.tv_department);
            imgStudent = itemView.findViewById(R.id.img_student);
        }
    }
}
