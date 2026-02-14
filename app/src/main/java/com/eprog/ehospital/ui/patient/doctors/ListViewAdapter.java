package com.eprog.ehospital.ui.patient.doctors;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.R;
import com.eprog.ehospital.ui.admin.personal.ItemListDoctor;
import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientExamination;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;


public class ListViewAdapter extends ArrayAdapter<ItemListDoctor> {

	Context mContext;
	LayoutInflater inflater;
	private List<ItemListDoctor> ItemListDoctor = null;
	private List<ItemListDoctor> arraylist;

	private ArrayList<ItemListDoctor> itemListSpinnerDepartment = new ArrayList<>();
	private ArrayList<ItemListDoctor> itemListSpinnerSpeciality = new ArrayList<>();


	public ListViewAdapter(Context context, List<ItemListDoctor> itemLists)
	{
		super(context, R.layout.fragment_admin_paersonal_list_item, itemLists);
		mContext = context;
		this.ItemListDoctor = itemLists;
		inflater = LayoutInflater.from(mContext);
		this.arraylist = new ArrayList<>();
		this.arraylist = itemLists.stream()
				.filter(i ->i.getSpec() == 0 && i.getColorImage())
				.collect(Collectors.toList());;
	}

	public class ViewHolder {

		TextView name_surname;
		TextView specialty;
		ImageView image;
	}

	@Override
	public int getCount() {
		return ItemListDoctor.size();
	}

	@Override
	public ItemListDoctor getItem(int position) {
		return ItemListDoctor.get(position);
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
			view = inflater.inflate(R.layout.fragment_admin_paersonal_list_item, parent, false);
            
			holder.name_surname = (TextView) view.findViewById(R.id.name_surname);
			holder.specialty = (TextView) view.findViewById(R.id.specialty);
			holder.image = (ImageView) view.findViewById(R.id.personal_icon);

			view.setTag(holder);
		} 
		else 
		{
			holder = (ViewHolder) view.getTag();
		}

		// Set the results into TextViews
		holder.name_surname.setText(ItemListDoctor.get(position).getSurname() + " " + ItemListDoctor.get(position).getName() + " " + ItemListDoctor.get(position).getMidname());
		holder.specialty.setText(ItemListDoctor.get(position).getSpecialty());
		if(ItemListDoctor.get(position).getSpec() == 0){
			if(ItemListDoctor.get(position).getGender() == 0)holder.image.setImageResource(R.drawable.image_doctor_m);
			else holder.image.setImageResource(R.drawable.image_doctor_f);
		}

		if(ItemListDoctor.get(position).getSpec() == 1){
			if(ItemListDoctor.get(position).getGender() == 0)holder.image.setImageResource(R.drawable.image_nurse_m);
			else holder.image.setImageResource(R.drawable.image_nurse_f);
		}
		if(!ItemListDoctor.get(position).getColorImage()) {
			ColorMatrix matrix = new ColorMatrix();
			matrix.setSaturation(0);
			ColorMatrixColorFilter filter = new ColorMatrixColorFilter(matrix);
			holder.image.setColorFilter(filter);
		} else {
			ColorMatrix matrix = new ColorMatrix();
			matrix.setSaturation(1);
			ColorMatrixColorFilter filter = new ColorMatrixColorFilter(matrix);
			holder.image.setColorFilter(filter);
		}
		view.setOnClickListener(arg0 -> {
			((MainActivity)mContext).doctor = ItemListDoctor.get(position);
			((MainActivity)mContext).replaceFragmentsToDoctor();
		});
		view.findViewById(R.id.personal_item_button).setOnClickListener(arg0 -> {
			((MainActivity)mContext).doctor = ItemListDoctor.get(position);
			((MainActivity)mContext).replaceFragmentsToDoctor();
		});





		return view;
	}

	// Filter Class
	public void filter(String charText) {
		charText = charText.toLowerCase(Locale.getDefault());
		ItemListDoctor.clear();
		ArrayList<ItemListDoctor> itemListSpinner = new ArrayList<>();

		if (itemListSpinnerDepartment.size() == 0 && itemListSpinnerSpeciality.size() == 0) itemListSpinner.addAll(arraylist);
		if (itemListSpinnerDepartment.size() != 0 && itemListSpinnerSpeciality.size() == 0) itemListSpinner.addAll(itemListSpinnerDepartment);
		if (itemListSpinnerDepartment.size() == 0 && itemListSpinnerSpeciality.size() != 0) itemListSpinner.addAll(itemListSpinnerSpeciality);

		if (itemListSpinnerDepartment.size() != 0 && itemListSpinnerSpeciality.size() != 0){

			for (ItemListDoctor wp : itemListSpinnerSpeciality) {
				if (!itemListSpinner.contains(wp) && itemListSpinnerDepartment.contains(wp)) {
					itemListSpinner.add(wp);
				}
			}
		}


		if (charText.length() == 0) {
			ItemListDoctor.addAll(itemListSpinner);
		} else {
			String[] words = charText.split("\\s");
			List<ItemListDoctor> newArraylist = new ArrayList<>(itemListSpinner);
			for (String word : words) {

				for (ItemListDoctor wp : newArraylist) {
					if (wp.getName().toLowerCase(Locale.getDefault()).contains(word)) {
						if (!ItemListDoctor.contains(wp)) {
							ItemListDoctor.add(wp);
						}
					} else if (wp.getSurname().toLowerCase(Locale.getDefault()).contains(word)) {
						if (!ItemListDoctor.contains(wp)) {
							ItemListDoctor.add(wp);
						}
					} else if (wp.getMidname().toLowerCase(Locale.getDefault()).contains(word)) {
						if (!ItemListDoctor.contains(wp)) {
							ItemListDoctor.add(wp);
						}
					} else if (wp.getSpecialty().toLowerCase(Locale.getDefault()).contains(word)) {
						if (!ItemListDoctor.contains(wp)) {
							ItemListDoctor.add(wp);
						}
					}
				}
				newArraylist.clear();
				newArraylist.addAll(ItemListDoctor);
				ItemListDoctor.clear();
			}
			ItemListDoctor.addAll(newArraylist);



			notifyDataSetChanged();
		}
	}
	public void filterSpinnerSpeciality(String text) {
		text = text.toLowerCase(Locale.getDefault());
		itemListSpinnerSpeciality.clear();
		if (!text.equals("———")) {
				for (ItemListDoctor wp : arraylist) {
					if (wp.getSpecialty().toLowerCase(Locale.getDefault()).contains(text)) {
						if (!itemListSpinnerSpeciality.contains(wp)) {
							itemListSpinnerSpeciality.add(wp);
						}
					}
				}
			}
		filter("");
			notifyDataSetChanged();
		}

	}

