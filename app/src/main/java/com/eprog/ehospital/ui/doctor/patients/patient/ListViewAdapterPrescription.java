package com.eprog.ehospital.ui.doctor.patients.patient;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.R;

import java.util.ArrayList;
import java.util.List;


public class ListViewAdapterPrescription extends ArrayAdapter<ItemListPatientPrescription> {

	Context mContext;
	Fragment fragment;
	LayoutInflater inflater;
	private List<ItemListPatientPrescription> ItemList = null;
	private ArrayList<ItemListPatientPrescription> arraylist;

	public ListViewAdapterPrescription(Fragment fragment, Context context, List<ItemListPatientPrescription> itemLists) {
		super(context, R.layout.fragment_doctor_patients_patient_prescription_item, itemLists);
		mContext = context;
		this.ItemList = itemLists;
		inflater = LayoutInflater.from(mContext);
		this.fragment = fragment;
		this.arraylist = new ArrayList<>();
		this.arraylist.addAll(itemLists);
	}

	public class ViewHolder {

		TextView title;
		TextView date;
		TextView doctor;
		TextView status;

	}

	@Override
	public int getCount() {
		return ItemList.size();
	}

	@Override
	public ItemListPatientPrescription getItem(int position) {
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
			view = inflater.inflate(R.layout.fragment_doctor_patients_patient_prescription_item, parent, false);

			holder.title = (TextView) view.findViewById(R.id.prescription_title);
			holder.date = (TextView) view.findViewById(R.id.prescription_date);
			holder.doctor = (TextView) view.findViewById(R.id.prescription_doctor);
			holder.status = (TextView) view.findViewById(R.id.prescription_status);

			view.setTag(holder);
		} else {
			holder = (ViewHolder) view.getTag();
		}
		// Set the results into TextViews
		holder.title.setText(ItemList.get(position).getTitle());
		holder.date.setText(ItemList.get(position).getDate());
		holder.doctor.setText(ItemList.get(position).getDoctor());
		holder.status.setText(ItemList.get(position).getStatus());

		return view;
	}
	}

