package com.eprog.ehospital.ui.patient.calendar;

import static com.eprog.ehospital.ui.doctor.patients.patient.medcard.MedrecordFragment.setListViewHeightBasedOnChildren;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.R;
import com.eprog.ehospital.ui.doctor.patients.ItemListPatient;
import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientExamination;
import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientPrescription;
import com.eprog.ehospital.ui.patient.doctors.doctor.ItemEvent;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;


public class ListViewAdapter extends ArrayAdapter<ItemEvent> {

	Context mContext;
	LayoutInflater inflater;
	private List<ItemEvent> itemListEvents = null;
	private List<ItemEvent> arraylist;

	private ArrayList<ItemEvent> itemListSpinnerStatus = new ArrayList<>();
	private ArrayList<ItemEvent> itemListSpinnerSpeciality = new ArrayList<>();


	public ListViewAdapter(Context context, List<ItemEvent> itemLists)
	{
		super(context, R.layout.fragment_patient_calendar_event_item, itemLists);
		mContext = context;
		this.itemListEvents = itemLists;
		this.arraylist = new ArrayList<>();
		this.arraylist.addAll(itemLists);
		this.arraylist = arraylist.stream()
				.sorted(Comparator.comparing(o -> o.getEvent().getStartTime()))
				.collect(Collectors.toList());
		inflater = LayoutInflater.from(mContext);
	}

	public class ViewHolder {

		TextView name_surname;
		TextView specialty;
		TextView date;
		TextView status;
ImageButton button;
	}

	@Override
	public int getCount() {
		return itemListEvents.size();
	}

	@Override
	public ItemEvent getItem(int position) {
		return itemListEvents.get(position);
	}

	@Override
	public long getItemId(int position) {
		return position;
	}

	public View getView(final int position, View view, ViewGroup parent) 	{
		final ViewHolder holder;
		if (view == null) 
		{
			holder = new ViewHolder();
			view = inflater.inflate(R.layout.fragment_patient_calendar_event_item, parent, false);
            
			holder.name_surname = (TextView) view.findViewById(R.id.patient_event_doctor);
			holder.specialty = (TextView) view.findViewById(R.id.patient_event_doctor_spec);
			holder.date = (TextView) view.findViewById(R.id.patient_event_date);
			holder.status = (TextView) view.findViewById(R.id.patient_event_status);
			holder.button = view.findViewById(R.id.patient_event_button);
			view.setTag(holder);
		} 
		else 
		{
			holder = (ViewHolder) view.getTag();
		}

		// Set the results into TextViews
		holder.name_surname.setText(itemListEvents.get(position).getDoctor().getSurname() + " " + itemListEvents.get(position).getDoctor().getName() + " " + itemListEvents.get(position).getDoctor().getMidname());
		holder.specialty.setText(itemListEvents.get(position).getDoctor().getSpecialty());
		holder.date.setText(itemListEvents.get(position).getEvent().getStartTime().get(Calendar.DAY_OF_MONTH)+"."+itemListEvents.get(position).getEvent().getStartTime().get(Calendar.MONTH)+ " " +itemListEvents.get(position).getEventTitle());
		holder.status.setText(itemListEvents.get(position).getStatus());
		holder.button.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View view) {
				inform_del(position);
			}
		});
		/*
		view.setOnClickListener(arg0 -> inform(parent, position));
		view.findViewById(R.id.personal_item_button).setOnClickListener(arg0 -> inform(parent, position));
		*/
		return view;
	}

	// Filter Class
	public void filter(String charText) {
		charText = charText.toLowerCase(Locale.getDefault());
		itemListEvents.clear();
		ArrayList<ItemEvent> itemListSpinner = new ArrayList<>();

		if (itemListSpinnerStatus.size() == 0 && itemListSpinnerSpeciality.size() == 0) itemListSpinner.addAll(arraylist);
		if (itemListSpinnerStatus.size() != 0 && itemListSpinnerSpeciality.size() == 0) itemListSpinner.addAll(itemListSpinnerStatus);
		if (itemListSpinnerStatus.size() == 0 && itemListSpinnerSpeciality.size() != 0) itemListSpinner.addAll(itemListSpinnerSpeciality);

		if (itemListSpinnerStatus.size() != 0 && itemListSpinnerSpeciality.size() != 0){

			for (ItemEvent wp : itemListSpinnerSpeciality) {
				if (!itemListSpinner.contains(wp) && itemListSpinnerStatus.contains(wp)) {
					itemListSpinner.add(wp);
				}
			}
		}


		if (charText.length() == 0) {
			itemListEvents.addAll(itemListSpinner);
		} else {
			String[] words = charText.split("\\s");
			List<ItemEvent> newArraylist = new ArrayList<>(itemListSpinner);
			for (String word : words) {

				for (ItemEvent wp : newArraylist) {
					if (wp.getDoctor().getName().toLowerCase(Locale.getDefault()).contains(word)) {
						if (!itemListEvents.contains(wp)) {
							itemListEvents.add(wp);
						}
					} else if (wp.getDoctor().getSurname().toLowerCase(Locale.getDefault()).contains(word)) {
						if (!itemListEvents.contains(wp)) {
							itemListEvents.add(wp);
						}
					} else if (wp.getDoctor().getMidname().toLowerCase(Locale.getDefault()).contains(word)) {
						if (!itemListEvents.contains(wp)) {
							itemListEvents.add(wp);
						}
					} else if (wp.getDoctor().getSpecialty().toLowerCase(Locale.getDefault()).contains(word)) {
						if (!itemListEvents.contains(wp)) {
							itemListEvents.add(wp);
						}
					}
				}
				newArraylist.clear();
				newArraylist.addAll(itemListEvents);
				itemListEvents.clear();
			}
			itemListEvents.addAll(newArraylist);



			notifyDataSetChanged();
		}
	}
	public void filterSpinnerSpeciality(String text) {
		text = text.toLowerCase(Locale.getDefault());
		itemListSpinnerSpeciality.clear();
		if (!text.equals("———")) {
				for (ItemEvent wp : arraylist) {
					if (wp.getDoctor().getSpecialty().toLowerCase(Locale.getDefault()).contains(text)) {
						if (!itemListSpinnerSpeciality.contains(wp)) {
							itemListSpinnerSpeciality.add(wp);
						}
					}
				}
			}
		filter("");
			notifyDataSetChanged();
		}
	public void filterSpinnerStatus(String text) {
		text = text.toLowerCase(Locale.getDefault());
		itemListSpinnerStatus.clear();
		if (!text.equals("———")) {
			for (ItemEvent wp : arraylist) {
				if (wp.getStatus().toLowerCase(Locale.getDefault()).contains(text)) {
					if (!itemListSpinnerStatus.contains(wp)) {
						itemListSpinnerStatus.add(wp);
					}
				}
			}
		}
filter("");
		notifyDataSetChanged();
	}

	private void inform_del( int position) {
		AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
		builder.setTitle("Увага!");
		builder.setMessage("Відмінити запис к лікарю: " + itemListEvents.get(position).getDoctor().getSurname() + " " + itemListEvents.get(position).getDoctor().getName() + " " +itemListEvents.get(position).getDoctor().getMidname()  + " " +itemListEvents.get(position).getEventTitle());
		builder.setPositiveButton("Так", new DialogInterface.OnClickListener() {
			public void onClick(DialogInterface dialog, int id) {
				ItemListPatientPrescription pre = itemListEvents.get(position).getPrescription();
				if(pre != null){
					pre.setStatus("Активний");
					itemListEvents.get(position).setPrescription(null);
				}
				ItemListPatient pt =itemListEvents.get(position).getPatient();
				itemListEvents.get(position).setPatient(null);
				ItemEvent e = itemListEvents.get(position);
				arraylist =  pt.removeEvent(itemListEvents.get(position)).stream()
						.sorted(Comparator.comparing(o -> o.getEvent().getStartTime()))
						.collect(Collectors.toList());

				List<ItemEvent> eve = new ArrayList<>();
				for (ItemEvent ev: itemListEvents) {
					if(ev != e){
						eve.add(ev);
					}
				}
				itemListEvents = eve;
				notifyDataSetChanged();
				dialog.cancel();
			}});
		builder.setNegativeButton("Ні", new DialogInterface.OnClickListener() {
			public void onClick(DialogInterface dialog, int id) {
				dialog.cancel();
			}});

		builder.show();

	}
	}

