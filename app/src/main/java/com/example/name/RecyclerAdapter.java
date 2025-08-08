package com.example.name;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;


public class RecyclerAdapter extends RecyclerView.Adapter<RecyclerAdapter.ViewHolder> { // Use your custom ViewHolder class directly

    private ArrayList<Model> obj;
    Context context;

    // Constructor for Adapter
    RecyclerAdapter(Context context, ArrayList<Model> obj) {
        this.context = context;
        this.obj = obj;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.recycler, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // Get model object for the current position
        Model model = obj.get(position);

        // Bind the data to the views in the ViewHolder (assuming Model has appropriate getters)
        holder.textView.setText(model.getName());
        holder.click.setOnClickListener(v -> {
            if(holder.getAdapterPosition()==0){
                context.startActivity(new Intent(context,Call_Management.class));
            }else if(holder.getAdapterPosition()==1)
                context.startActivity(new Intent(context, emergency.class));
            else
                context.startActivity(new Intent(context, Chat.class));
        });
    }

    @Override
    public int getItemCount() {
        return obj.size();
    }

    // ViewHolder class that holds the views for each item
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textView;
        View click;

        public ViewHolder(View view) {
            super(view);
            textView = view.findViewById(R.id.name);
            click = view.findViewById(R.id.clickable);
        }


    }
}
