package com.eprog.ehospital.ui.doctor.calendar;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.R;
import com.eprog.ehospital.ui.doctor.patients.ItemListPatient;
import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientAnalysis;
import com.eprog.ehospital.ui.patient.doctors.doctor.ItemEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class ListViewAdapterCalendar extends ArrayAdapter<ItemEvent> {

	Context mContext;
	Fragment fragment;
	LayoutInflater inflater;
	private List<ItemEvent> ItemList = null;
	private ArrayList<ItemEvent> arraylist;

	public ListViewAdapterCalendar(Fragment fragment, Context context, List<ItemEvent> itemLists) {
		super(context, R.layout.fragment_doctor_patients_patient_analysis_item, itemLists);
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


	}

	@Override
	public int getCount() {
		return ItemList.size();
	}

	@Override
	public ItemEvent getItem(int position) {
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
			view = inflater.inflate(R.layout.fragment_doctor_calendar_item, parent, false);

			holder.title = (TextView) view.findViewById(R.id.doctor_calendar_item_title);
			holder.date = (TextView) view.findViewById(R.id.doctor_calendar_item_date);
			view.setTag(holder);
		} else {
			holder = (ViewHolder) view.getTag();
		}
		// Set the results into TextViews
		holder.title.setText(ItemList.get(position).getEvent().getName());
		holder.date.setText(ItemList.get(position).getEventTitle());
		view.findViewById(R.id.doctor_calendar_item_layout).setBackgroundTintList(ColorStateList.valueOf((ItemList.get(position).getEvent().getColor())));

		view.setOnClickListener(arg0 -> OnClick(parent, ItemList.get(position)));
		view.setOnLongClickListener(view1 -> {
			ItemList.get(position).setStatus();
			notifyDataSetChanged();
			return true;
		});

		return view;
	}

	void OnClick(ViewGroup parent, ItemEvent event){
		if (event.getStatus().equals("Вільний")) {
			AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
			builder.setTitle("Запис паціента на прийом");
			View viewInflated = LayoutInflater.from(getContext()).inflate(R.layout.fragment_doctor_calendar_dialog, parent, false);
			TextView ID = (TextView) viewInflated.findViewById(R.id.doctor_calendar_dialog_id);
			TextView date = (TextView) viewInflated.findViewById(R.id.doctor_calendar_dialog_date);
			TextView IDText = (TextView) viewInflated.findViewById(R.id.doctor_calendar_dialog_id_text);
			TextView dateText = (TextView) viewInflated.findViewById(R.id.doctor_calendar_dialog_date_text);
			AutoCompleteTextView autoInput = (AutoCompleteTextView) viewInflated.findViewById(R.id.doctor_calendar_dialog_input);
			ID.setVisibility(View.GONE);
			date.setVisibility(View.GONE);
			IDText.setVisibility(View.GONE);
			dateText.setVisibility(View.GONE);
			List<String> autoTexts = ((MainActivity) fragment.getActivity()).patients.stream()
					.map(p -> p.getSurname() + " " + p.getName() + " " + p.getMidname())
					.collect(Collectors.toList());
			autoInput.setHint("Почніть вводити ПІБ паціента...");
			final int[] index = {0};
			autoInput.setAdapter(new ArrayAdapter<>(getContext(), android.R.layout.simple_dropdown_item_1line, autoTexts));
			autoInput.setOnItemClickListener(new AdapterView.OnItemClickListener() {
				@Override
				public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
					ItemListPatient patient = ((MainActivity) fragment.getActivity()).patients.get(i);
					index[0] = i;
					ID.setVisibility(View.VISIBLE);
					date.setVisibility(View.VISIBLE);
					IDText.setVisibility(View.VISIBLE);
					dateText.setVisibility(View.VISIBLE);

					ID.setText(patient.getID());
					date.setText(patient.getDate());
				}
			});
			builder.setView(viewInflated);
			builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface dialog, int which) {
					ItemListPatient patient =((MainActivity) fragment.getActivity()).patients.get(index[0]);
					patient.addEvent(event);
					event.setPatient(patient);
					notifyDataSetChanged();
					dialog.dismiss();
				}
			});
			builder.setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface dialog, int which) {
				}
			});
			builder.show();
		}
		else  if (event.getPatient() != null){
			((MainActivity) fragment.getActivity()).patient = event.getPatient();
			((MainActivity) fragment.getActivity()).replaceFragments();
		}
	}
	}

