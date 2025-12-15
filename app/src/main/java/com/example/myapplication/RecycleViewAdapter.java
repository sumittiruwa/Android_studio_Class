package com.example.myapplication;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class RecycleViewAdapter  extends RecyclerView.Adapter <RecycleViewAdapter.ViewHolder> {



    Activity context;
    String[] name;
    String[] description;
    int[] image;


    public RecycleViewAdapter(Activity context, String[] name, String[] description, int[] image) {

        this.context = context;
        this.name = name;
        this.description = description;
        this.image = image;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater layoutInflater = LayoutInflater.from(context);
        View listiteam = layoutInflater.inflate(R.layout.listview_item, parent,false );
        ViewHolder viewHolder = new ViewHolder(listiteam);


        return viewHolder;



    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        holder.txtname.setText(name[position]);
        holder.txtdescription.setText(description[position]);
        holder.imageView.setImageResource(image[position]);
    }

    @Override
    public int getItemCount() {

        return name.length;
    }

    public static class ViewHolder extends  RecyclerView.ViewHolder {
        TextView txtname, txtdescription;
        ImageView imageView;
        public ViewHolder(View iteamview) {
            super(iteamview);
            txtname = iteamview.findViewById(R.id.item1);
            txtdescription = iteamview.findViewById(R.id.item2);
            imageView = iteamview.findViewById(R.id.image1);

        }
    }
}
