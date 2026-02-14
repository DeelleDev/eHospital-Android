package com.eprog.ehospital.ui.doctor.stationar;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.R;
import com.eprog.ehospital.ui.admin.personal.ItemListDoctor;
import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientExamination;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;


public class ListViewAdapter extends ArrayAdapter<ItemListPatientExamination> {

	Context mContext;
	Fragment fragment;
	LayoutInflater inflater;
	private List<ItemListPatientExamination> ItemListPatientExamination = null;
	private ArrayList<ItemListPatientExamination> arraylist;
	ItemListDoctor doctor;
	private ArrayList<ItemListPatientExamination> itemListSpinnerDepartment = new ArrayList<>();
	private ArrayList<ItemListPatientExamination> itemListRadio = new ArrayList<>();


	public ListViewAdapter(Fragment fragment, Context context, List<ItemListPatientExamination> itemLists, ItemListDoctor doc) {
		super(context, R.layout.fragment_admin_paersonal_list_item, itemLists);
		mContext = context;
		this.ItemListPatientExamination = itemLists;
		inflater = LayoutInflater.from(mContext);
		this.fragment = fragment;
		this.arraylist = new ArrayList<>();
		this.arraylist.addAll(itemLists);
		doctor = doc;
	}



	public class ViewHolder {

		TextView name_surname;
		TextView date;
		TextView status;
		TextView doctor;
		TextView data;
		TextView department;
		ImageView statusImage;
	}

	@Override
	public int getCount() {
		return ItemListPatientExamination.size();
	}

	@Override
	public ItemListPatientExamination getItem(int position) {
		return arraylist.get(position);
	}

	@Override
	public long getItemId(int position) {
		return position;
	}

	public View getView(final int position, View view, ViewGroup parent) {
		final ViewHolder holder;
		if (view == null) {
			holder = new ViewHolder();
			view = inflater.inflate(R.layout.fragment_doctor_stationar_medcard_item, parent, false);

			holder.name_surname = (TextView) view.findViewById(R.id.stationar_name);
			holder.date = (TextView) view.findViewById(R.id.stationa_date);
			holder.status = (TextView) view.findViewById(R.id.stationar_condition);
			holder.department = (TextView) view.findViewById(R.id.stationar_department);
			holder.doctor = (TextView) view.findViewById(R.id.stationar_doctor);
			holder.data = (TextView) view.findViewById(R.id.stationar_data);
			holder.statusImage = (ImageView) view.findViewById(R.id.stationar_condition_image);

			view.setTag(holder);
		} else {
			holder = (ViewHolder) view.getTag();
		}
		// Set the results into TextViews
		holder.name_surname.setText(ItemListPatientExamination.get(position).getParent().getSurname() + " " + ItemListPatientExamination.get(position).getParent().getName() + " " + ItemListPatientExamination.get(position).getParent().getMidname());
		holder.date.setText(ItemListPatientExamination.get(position).getParent().getDate());
		switch (ItemListPatientExamination.get(position).getCondition()){
			case 0:{
				holder.status.setText("Добрий");
				holder.statusImage.setImageResource(R.drawable.image_circle_green);
				break;
			}
			case 1:{
				holder.status.setText("Середньої важкості");
				holder.statusImage.setImageResource(R.drawable.image_circle_orange);
				break;
			}
			case 2:{
				holder.status.setText("Важкий");
				holder.statusImage.setImageResource(R.drawable.image_circle_red);
				break;
			}
		}
		holder.department.setText(ItemListPatientExamination.get(position).getDepartment());
String doc = ItemListPatientExamination.get(position).getDoctor();
		Scanner scanner = new Scanner(doc);
		String[] strings = scanner.nextLine().split(" ");
		String f = strings[0].substring(1);
		String name = strings[0].toUpperCase().charAt(0)+f+" "+strings[1].toUpperCase().charAt(0)+". "+strings[2].toUpperCase().charAt(0)+".";

		holder.doctor.setText(name);
		holder.data.setText(ItemListPatientExamination.get(position).getStartDate() + " - " + ItemListPatientExamination.get(position).getEndDate());


		view.setOnClickListener(arg0 -> {
			((MainActivity)mContext).patient = ItemListPatientExamination.get(position).getParent();
			((MainActivity)mContext).medrecord = ItemListPatientExamination.get(position);
			((MainActivity)mContext).replaceFragments();
		});
		view.findViewById(R.id.stationar_button).setOnClickListener(arg0 -> {
			((MainActivity)mContext).patient = ItemListPatientExamination.get(position).getParent();
			((MainActivity)mContext).medrecord = ItemListPatientExamination.get(position);
			((MainActivity)mContext).replaceFragments();
		});


		return view;
	}

	// Filter Class
	public void filter(String charText) {
		charText = charText.toLowerCase(Locale.getDefault());
		ItemListPatientExamination.clear();
		ArrayList<com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientExamination> itemListSpinner = new ArrayList<>();

		if (itemListSpinnerDepartment.size() == 0 && itemListRadio.size() == 0)
			itemListSpinner.addAll(arraylist);
		if (itemListSpinnerDepartment.size() != 0 && itemListRadio.size() == 0)
			itemListSpinner.addAll(itemListSpinnerDepartment);
		if (itemListSpinnerDepartment.size() == 0 && itemListRadio.size() != 0)
			itemListSpinner.addAll(itemListRadio);

		if (itemListSpinnerDepartment.size() != 0 && itemListRadio.size() != 0) {

			for (ItemListPatientExamination wp : itemListRadio) {
				if (!itemListSpinner.contains(wp) && itemListSpinnerDepartment.contains(wp)) {
					itemListSpinner.add(wp);
				}
			}
		}


		if (charText.length() == 0) {
			ItemListPatientExamination.addAll(itemListSpinner);
		} else {
			String[] words = charText.split("\\s");
			List<ItemListPatientExamination> newArraylist = new ArrayList<>(itemListSpinner);
			for (String word : words) {

				for (ItemListPatientExamination wp : newArraylist) {
					if (wp.getParent().getName().toLowerCase(Locale.getDefault()).contains(word)) {
						if (!ItemListPatientExamination.contains(wp)) {
							ItemListPatientExamination.add(wp);
						}
					} else if (wp.getParent().getSurname().toLowerCase(Locale.getDefault()).contains(word)) {
						if (!ItemListPatientExamination.contains(wp)) {
							ItemListPatientExamination.add(wp);
						}
					} else if (wp.getParent().getMidname().toLowerCase(Locale.getDefault()).contains(word)) {
						if (!ItemListPatientExamination.contains(wp)) {
							ItemListPatientExamination.add(wp);
						}
					}
				}
			}
			newArraylist.clear();
			newArraylist.addAll(ItemListPatientExamination);
			ItemListPatientExamination.clear();

			ItemListPatientExamination.addAll(newArraylist);
		}

		notifyDataSetChanged();
	}

	public void filterRadioGroup(boolean b) {
		itemListRadio.clear();
		if (b) {
			for (ItemListPatientExamination wp : arraylist) {
				if (wp.getDoctor().equals( doctor.getSurname() +" "+ doctor.getName() +" "+ doctor.getMidname())) {
					if (!itemListRadio.contains(wp)) {
						itemListRadio.add(wp);
					}
				}
			}
		}
		filter("");
		notifyDataSetChanged();
	}

	public void filterSpinnerDepartment(String text) {
		text = text.toLowerCase(Locale.getDefault());
		itemListSpinnerDepartment.clear();
		if (!text.equals("———")) {
			for (ItemListPatientExamination wp : arraylist) {
				if (wp.getDepartment().toLowerCase(Locale.getDefault()).contains(text)) {
					if (!itemListSpinnerDepartment.contains(wp)) {
						itemListSpinnerDepartment.add(wp);
					}
				}
			}
		}
		filter("");
		notifyDataSetChanged();
	}

	}

