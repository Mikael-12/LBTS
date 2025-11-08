package com.example.lbts;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ActivityLogAdapter extends RecyclerView.Adapter<ActivityLogAdapter.ViewHolder> {
    private Context context;
    private List<activitylog> activityLogs;

    public ActivityLogAdapter(Context context, List<activitylog> activityLogs) {
        this.context = context;
        this.activityLogs = activityLogs;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_activity_log, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        activitylog log = activityLogs.get(position);

        // Set data to views
        holder.tvTimeStamp.setText(log.getTimeStamp());
        holder.tvActivityDescription.setText(log.getActivityDescription());
        holder.tvType.setText(log.getType());
    }

    @Override
    public int getItemCount() {
        return activityLogs.size();
    }

    // ViewHolder class
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTimeStamp;
        TextView tvActivityDescription;
        TextView tvType;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            // Initialize views
            tvTimeStamp = itemView.findViewById(R.id.tvTimeStamp);
            tvActivityDescription = itemView.findViewById(R.id.tvActivityDescription);
            tvType = itemView.findViewById(R.id.tvType);
        }
    }

    // Method to update the list
    public void updateList(List<activitylog> newLogs) {
        this.activityLogs = newLogs;
        notifyDataSetChanged();
    }

    // Method to add single item
    public void addItem(activitylog log) {
        this.activityLogs.add(0, log); // Add to top
        notifyItemInserted(0);
    }

    // Method to clear all items
    public void clearAll() {
        this.activityLogs.clear();
        notifyDataSetChanged();
    }
}

