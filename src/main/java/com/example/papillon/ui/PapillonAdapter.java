package com.example.papillon.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.papillon.R;
import com.example.papillon.model.Papillon;
import java.util.ArrayList;
import java.util.List;

public class PapillonAdapter extends RecyclerView.Adapter<PapillonAdapter.VH>{
    public interface OnClick { void onClick(Papillon p); }

    private List<Papillon> data = new ArrayList<>();
    private final OnClick listener;

    public PapillonAdapter(OnClick listener) { this.listener = listener; }

    public void setData(List<Papillon> d) { data = d; notifyDataSetChanged(); }

    static class VH extends RecyclerView.ViewHolder {
        TextView nom; ImageView img;
        VH(View v) {
            super(v);
            nom = v.findViewById(R.id.tvNom);
            img = v.findViewById(R.id.ivPapillon);
        }
    }

    @NonNull @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_papillon, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH h, int position) {
        Papillon p = data.get(position);
        h.nom.setText(p.getNom());
        Glide.with(h.img).load(p.getImageUrl()).into(h.img);
        h.itemView.setOnClickListener(v -> listener.onClick(p));
    }

    @Override
    public int getItemCount() { return data.size(); }

}
