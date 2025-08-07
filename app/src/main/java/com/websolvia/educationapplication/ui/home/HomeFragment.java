package com.websolvia.educationapplication.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.websolvia.educationapplication.R;
import com.websolvia.educationapplication.databinding.FragmentHomeBinding;

import com.websolvia.educationapplication.ui.home.adapter.CategoryAdapter;
import com.websolvia.educationapplication.ui.home.adapter.CourseAdapter;
import com.websolvia.educationapplication.ui.home.adapter.PromoAdapter;
import com.websolvia.educationapplication.ui.home.adapter.StreakAdapter;

import com.websolvia.educationapplication.ui.home.model.Category;
import com.websolvia.educationapplication.ui.home.model.Course;
import com.websolvia.educationapplication.ui.home.model.Promo;
import com.websolvia.educationapplication.ui.home.model.StreakItem;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView recyclerPromo, recyclerStreak, recyclerCategory, recyclerCourses;

    private FragmentHomeBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        recyclerPromo = view.findViewById(R.id.recyclerPromo);
        recyclerStreak = view.findViewById(R.id.recyclerStreak);
        recyclerCategory = view.findViewById(R.id.recyclerCategory);
        recyclerCourses = view.findViewById(R.id.recyclerCourses);


        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false);
        recyclerPromo.setLayoutManager(layoutManager);
        recyclerStreak.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        recyclerCategory.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        recyclerCourses.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));

        setupPromoRecyclerView(); // renamed for clarity
        setupStreakRecyclerView();
        setupCategoryRecyclerView();
        setupCourseRecyclerView();

        return view;
    }

    private void setupPromoRecyclerView() {
        List<Promo> promoList = new ArrayList<>();
        promoList.add(new Promo(R.drawable.sample_promo, "Discount 25%", "Every Saturday", "Only this week"));
        promoList.add(new Promo(R.drawable.teacherpromo, "Special Offer", "Only this week", "Buy 1 Get 1"));
        promoList.add(new Promo(R.drawable.promo, "Buy 1 Get 1", "On selected items", "Only this week"));

        PromoAdapter adapter = new PromoAdapter(promoList);
        recyclerPromo.setAdapter(adapter);
    }

    private void setupStreakRecyclerView() {

        List<StreakItem> streakList = new ArrayList<>();
        streakList.add(new StreakItem("Mon"));
        streakList.add(new StreakItem("Tue"));
        streakList.add(new StreakItem("Wed"));
        streakList.add(new StreakItem("Thu"));
        streakList.add(new StreakItem("Fri"));
        streakList.add(new StreakItem("Sat"));
        streakList.add(new StreakItem("Sun"));

        StreakAdapter adapter = new StreakAdapter(streakList);
        recyclerStreak.setAdapter(adapter);
    }

    private void setupCategoryRecyclerView() {
        List<Category> categoryList = new ArrayList<>();
        categoryList.add(new Category("All", R.drawable.app));
        categoryList.add(new Category("Linguistik", R.drawable.bilingual));
        categoryList.add(new Category("Design", R.drawable.design));
        categoryList.add(new Category("Technology", R.drawable.tech));
        categoryList.add(new Category("Geography", R.drawable.geography));


        CategoryAdapter adapter = new CategoryAdapter(categoryList);
        recyclerCategory.setAdapter(adapter);
    }


    private void setupCourseRecyclerView() {
        List<Course> courseList = new ArrayList<>();
        courseList.add(new Course("Crack the Korean Alphabet", "Linguistik", "4.8 (1,512)", R.drawable.sample_course, R.drawable.ic_star));
        courseList.add(new Course("Java Programming", "Technology", "4.7 (1,200)", R.drawable.sample_image, R.drawable.ic_star));
        courseList.add(new Course("Graphic Design", "Design", "4.9 (1,800)", R.drawable.sample_image1, R.drawable.ic_star));
        courseList.add(new Course("World History", "Geography", "4.6 (1,400)", R.drawable.sample_image3, R.drawable.ic_star));

        CourseAdapter adapter = new CourseAdapter(courseList);
        recyclerCourses.setAdapter(adapter);

    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
