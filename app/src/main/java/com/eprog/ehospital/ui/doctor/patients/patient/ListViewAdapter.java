package com.eprog.ehospital.ui.doctor.patients.patient;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.R;
import com.eprog.ehospital.ui.doctor.patients.ItemListPatient;
import com.eprog.ehospital.ui.home.HomeFragment;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;


public class ListViewAdapter extends ArrayAdapter<ItemListPatientExamination> {

	Context mContext;
	Fragment fragment;
	LayoutInflater inflater;
	Boolean isDoc;
	private List<ItemListPatientExamination> ItemList = null;
	private ArrayList<ItemListPatientExamination> arraylist;

	public ListViewAdapter(Fragment fragment, Context context, List<ItemListPatientExamination> itemLists, Boolean isDoc) {
		super(context, R.layout.fragment_doctor_patients_patient_medcard_item, itemLists);
		mContext = context;
		this.ItemList = itemLists;
		inflater = LayoutInflater.from(mContext);
		this.fragment = fragment;
		this.arraylist = new ArrayList<>();
		this.arraylist.addAll(itemLists);
		this.isDoc = isDoc;
	}

	public class ViewHolder {

		TextView title;
		TextView date;
		TextView doctor;
		ImageButton button;
	}

	@Override
	public int getCount() {
		return ItemList.size();
	}

	@Override
	public ItemListPatientExamination getItem(int position) {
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
			view = inflater.inflate(R.layout.fragment_doctor_patients_patient_medcard_item, parent, false);

			holder.title = (TextView) view.findViewById(R.id.medcard_title);
			holder.date = (TextView) view.findViewById(R.id.medcard_date);
			holder.doctor = (TextView) view.findViewById(R.id.medcard_doctor);
			holder.button = (ImageButton) view.findViewById(R.id.medcards_button);

			view.setTag(holder);
		} else {
			holder = (ViewHolder) view.getTag();
		}
		// Set the results into TextViews
		holder.title.setText(ItemList.get(position).getTitle());
		holder.date.setText(ItemList.get(position).getStartDate() + " - " + ItemList.get(position).getEndDate());

		if(isDoc) {
			holder.button.setVisibility(View.VISIBLE);
			view.setOnClickListener(arg0 -> {

			((MainActivity)mContext).medrecord = ItemList.get(position);
			((MainActivity)mContext).replaceFragmentsToMedrecord();
		});
		}else { holder.button.setVisibility(View.INVISIBLE);}

		return view;
	}
	}

