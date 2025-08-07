package com.websolvia.educationapplication.ui.home.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.websolvia.educationapplication.R;
import com.websolvia.educationapplication.ui.home.model.StreakItem;

import java.util.List;

public class StreakAdapter extends RecyclerView.Adapter<StreakAdapter.StreakViewHolder> {
    private List<StreakItem> streakItems;

    public StreakAdapter(List<StreakItem> streakItems) {
        this.streakItems = streakItems;
    }

    @NonNull
    @Override
    public StreakViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_streak, parent, false);
        return new StreakViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StreakViewHolder holder, int position) {
        StreakItem item = streakItems.get(position);
        holder.days.setText(item.getDayLabel());
    }

    @Override
    public int getItemCount() {
        return streakItems.size();
    }

    static class StreakViewHolder extends RecyclerView.ViewHolder {
        TextView days;

        public StreakViewHolder(@NonNull View itemView) {
            super(itemView);
            days = itemView.findViewById(R.id.days);
        }
    }
}

