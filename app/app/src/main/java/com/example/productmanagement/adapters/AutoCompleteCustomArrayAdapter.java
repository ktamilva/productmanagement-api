package com.example.productmanagement.adapters;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.productmanagement.AutoCompleteObject;
import com.example.productmanagement.MainActivity;
import com.example.productmanagement.R;

import java.util.List;


public class AutoCompleteCustomArrayAdapter extends ArrayAdapter<AutoCompleteObject> {

    Context mContext;
    int layoutResourceId;
    List<AutoCompleteObject> data;

    public AutoCompleteCustomArrayAdapter(Context mContext, int layoutResourceId, List<AutoCompleteObject> data) {

        super(mContext, layoutResourceId, data);

        this.layoutResourceId = layoutResourceId;
        this.mContext = mContext;
        this.data = data;
    }


    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        try{
            if(convertView==null){
                // inflate the layout
                LayoutInflater inflater = ((MainActivity) mContext).getLayoutInflater();
                convertView = inflater.inflate(layoutResourceId, parent, false);
            }
            AutoCompleteObject objectItem = data.get(position);
            TextView textViewItem = (TextView) convertView.findViewById(R.id.textViewItem);
            textViewItem.setText(objectItem.getName());
        } catch (NullPointerException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return convertView;

    }
}
