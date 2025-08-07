package com.websolvia.educationapplication.ui.home.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.websolvia.educationapplication.R;
import com.websolvia.educationapplication.ui.home.model.Course;

import java.util.List;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {

    private List<Course> courseList;

    public CourseAdapter(List<Course> courseList) {
        this.courseList = courseList;
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_course, parent, false);
        return new CourseViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Course course = courseList.get(position);
        holder.imageResId.setImageResource(course.getImageResId());
        holder.imgStar.setImageResource(course.getImgStar());
        holder.title.setText(course.getTitle());
        holder.category.setText(course.getCategory());
        holder.rating.setText(course.getRating());
    }

    @Override
    public int getItemCount() {
        return courseList.size();
    }

    public static class CourseViewHolder extends RecyclerView.ViewHolder {
        ImageView imageResId, imgStar;
        TextView title, category, rating;



        public CourseViewHolder(@NonNull View itemView) {
            super(itemView);
            imageResId = itemView.findViewById(R.id.imgCourse);
            imgStar = itemView.findViewById(R.id.imgStar);
            title = itemView.findViewById(R.id.tvTitle);
            category = itemView.findViewById(R.id.tvCategory);
            rating = itemView.findViewById(R.id.tvRating);

            }
    }
}
