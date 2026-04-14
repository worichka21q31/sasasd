package ru.magmaout.myapplication;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import java.util.List;

public class PepleAdapter extends ArrayAdapter<People> {
    private LayoutInflater inflater;
    private int layout;
    private List<People> peopleList;

    public PepleAdapter(@NonNull Context context, int resource, @NonNull List<People> objects) {
        super(context, resource, objects);
        layout = resource;
        peopleList = objects;
        inflater = LayoutInflater.from(context);
    }
    @NonNull
    public View getView(int possition, View converView, ViewGroup parent){
        View view = inflater.inflate(this.layout, parent, false);




        return view;
    }
}
