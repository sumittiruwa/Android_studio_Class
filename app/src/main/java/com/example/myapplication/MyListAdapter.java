package com.example.myapplication;

import android.app.Activity;
import android.content.Context;
import android.media.Image;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class MyListAdapter extends ArrayAdapter {
    Activity context;
    String[] name;
    String[] description;
    int[] image;

    public MyListAdapter(Activity context, String[] name, String[] description, int[] image) {
        super(context, R.layout.listview_item, name);
        this.context = context;
        this.name = name;
        this.description = description;
        this.image = image;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View view, @NonNull ViewGroup parent) {
        LayoutInflater inflater = context.getLayoutInflater();
        View rowView = inflater.inflate(R.layout.listview_item, null, true);
        TextView txtName = (TextView) rowView.findViewById(R.id.item1);
        TextView txtDescription = (TextView) rowView.findViewById(R.id.item2);
        ImageView imgView = (ImageView) rowView.findViewById(R.id.image1);

        txtName.setText(name[position]);
        txtDescription.setText(description[position]);
        imgView.setImageResource(image[position]);

        return rowView;
    }
}
