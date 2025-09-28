package com.example.recycleview;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// Adapter class that connects the data (List of Strings) with the RecyclerView
public class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyViewHolder> {

    // Data source for RecyclerView (a list of strings in this case)
    private List<String> items;

    // Constructor: takes a list of strings and assigns it to the adapter
    public MyAdapter(List<String> items) {
        this.items = items;
    }

    // Called when RecyclerView needs a new ViewHolder object
    // Here, we inflate (create) a layout for each row/item
    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        // Inflate a simple predefined layout with just one TextView
        View view = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_1, parent, false);
        return new MyViewHolder(view);
    }

    // Called to bind (set) data to each row’s views
    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        // Get the string from the list using position and set it to TextView
        holder.textView.setText(items.get(position));
    }

    // Returns total number of items in the data list
    @Override
    public int getItemCount() {
        return items.size();
    }

    // ViewHolder class: holds references to the views for each item
    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView textView;

        public MyViewHolder(View view) {
            super(view);
            // Link the TextView from layout (simple_list_item_1 contains a TextView with id = text1)
            textView = view.findViewById(android.R.id.text1);
        }
    }
}
