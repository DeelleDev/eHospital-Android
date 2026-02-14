package com.eprog.ehospital.ui.doctor.patients.patient.medcard;

import static com.eprog.ehospital.ui.doctor.patients.patient.medcard.MedrecordFragment.setListViewHeightBasedOnChildren;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.R;
import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientExamination;

import java.util.ArrayList;
import java.util.List;

public class ListViewAdapterDiagnose extends ArrayAdapter<ItemListPatientExamination.Diagnose> {

    Context mContext;
    Fragment fragment;
    ListView listView;

    LayoutInflater inflater;
    private List<ItemListPatientExamination.Diagnose> ItemList = null;
    private ArrayList<ItemListPatientExamination.Diagnose> arraylist;

    public ListViewAdapterDiagnose(Fragment fragment, ListView listView, Context context, List<ItemListPatientExamination.Diagnose> itemLists) {
        super(context, R.layout.fragment_doctor_patients_patient_medcard_record_sympt_item, itemLists);
        mContext = context;
        this.ItemList = itemLists;
        inflater = LayoutInflater.from(mContext);
        this.fragment = fragment;
        this.arraylist = new ArrayList<>();
        this.arraylist.addAll(itemLists);
        this.listView = listView;

    }

    public class ViewHolder {

        TextView title;
        TextView date;
        TextView doctor;
    }

    @Override
    public int getCount() {
        return ItemList.size();
    }

    @Override
    public ItemListPatientExamination.Diagnose getItem(int position) {
        return ItemList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    public View getView(final int position, View view, ViewGroup parent) {
        final ViewHolder holder;
        if (view == null) {
            holder = new ViewHolder();
            view = inflater.inflate(R.layout.fragment_doctor_patients_patient_medcard_record_sympt_item, parent, false);

            holder.title = (TextView) view.findViewById(R.id.sympt_title);
            holder.date = (TextView) view.findViewById(R.id.sympt_date);
            holder.doctor = (TextView) view.findViewById(R.id.sympt_doctor);

            view.setTag(holder);
        } else {
            holder = (ViewHolder) view.getTag();
        }
        // Set the results into TextViews
        holder.title.setText(ItemList.get(position).getName());
        holder.date.setText(ItemList.get(position).getDate());
        holder.doctor.setText(ItemList.get(position).getDoctor());
        view.findViewById(R.id.sympt_button).setOnClickListener(arg0 -> {
            inform_del_sympt(position);
        });

        if (!((MainActivity) fragment.getActivity()).medrecord.getStatus())view.findViewById(R.id.sympt_button).setVisibility(View.INVISIBLE);

        return view;
    }

    private void inform_del_sympt( int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle("Увага!");
        builder.setMessage("Видалити діагнози: " + ItemList.get(position).getName());
        builder.setPositiveButton("Так", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int id) {
               ((MainActivity) fragment.getActivity()).medrecord.getDiagnoses().remove(position);
                notifyDataSetChanged();
                setListViewHeightBasedOnChildren(listView);

                dialog.cancel();
            }});
        builder.setNegativeButton("Ні", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int id) {
                dialog.cancel();
            }});

        builder.show();

    }
}
