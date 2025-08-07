package com.websolvia.educationapplication.ui.home.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageSwitcher;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.websolvia.educationapplication.R;
import com.websolvia.educationapplication.ui.home.model.Promo;

import java.util.List;

public class PromoAdapter extends RecyclerView.Adapter<PromoAdapter.PromoViewHolder> {

    private List<Promo> promoList;

    public PromoAdapter(List<Promo> promoList) {
        this.promoList = promoList;
    }

    @NonNull
    @Override
    public PromoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_promo, parent, false);
        return new PromoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PromoViewHolder holder, int position) {
        Promo promo = promoList.get(position);
        holder.imageResId.setImageResource(promo.getImageResId());
        holder.title.setText(promo.getTitle());
        holder.description.setText(promo.getDescription());
        holder.desc.setText(promo.getDesc());

    }

    @Override
    public int getItemCount() {
        return promoList.size();
    }


    public static class PromoViewHolder extends RecyclerView.ViewHolder {
        TextView title;
        TextView description;
        TextView desc;
        ImageView imageResId;



        public PromoViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.txtPromo);
            description = itemView.findViewById(R.id.txtPromo1);
            desc = itemView.findViewById(R.id.txtPromo2);
            imageResId = itemView.findViewById(R.id.imgPromo);
        }
    }
}

