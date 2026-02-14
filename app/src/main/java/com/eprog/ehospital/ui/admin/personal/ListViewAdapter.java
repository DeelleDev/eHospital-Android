package com.eprog.ehospital.ui.admin.personal;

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

import com.eprog.ehospital.R;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;


public class ListViewAdapter extends ArrayAdapter<ItemListDoctor> {

	Context mContext;
	LayoutInflater inflater;
	private List<ItemListDoctor> itemListDoctors = null;
	private ArrayList<ItemListDoctor> arraylist;

	private ArrayList<ItemListDoctor> itemListSpinnerDepartment = new ArrayList<>();
	private ArrayList<ItemListDoctor> itemListSpinnerSpeciality = new ArrayList<>();


	public ListViewAdapter(Context context, List<ItemListDoctor> itemLists)
	{
		super(context, R.layout.fragment_admin_paersonal_list_item, itemLists);
		mContext = context;
		this.itemListDoctors = itemLists;
		inflater = LayoutInflater.from(mContext);
		this.arraylist = new ArrayList<>();
		this.arraylist.addAll(itemLists);
	}

	public class ViewHolder {

		TextView name_surname;
		TextView specialty;
		ImageView image;
	}

	@Override
	public int getCount() {
		return itemListDoctors.size();
	}

	@Override
	public ItemListDoctor getItem(int position) {
		return itemListDoctors.get(position);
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
		holder.name_surname.setText(itemListDoctors.get(position).getSurname() + " " + itemListDoctors.get(position).getName() + " " + itemListDoctors.get(position).getMidname());
		holder.specialty.setText(itemListDoctors.get(position).getSpecialty());
		if(itemListDoctors.get(position).getSpec() == 0){
			if(itemListDoctors.get(position).getGender() == 0)holder.image.setImageResource(R.drawable.image_doctor_m);
			else holder.image.setImageResource(R.drawable.image_doctor_f);
		}

		if(itemListDoctors.get(position).getSpec() == 1){
			if(itemListDoctors.get(position).getGender() == 0)holder.image.setImageResource(R.drawable.image_nurse_m);
			else holder.image.setImageResource(R.drawable.image_nurse_f);
		}
		if(!itemListDoctors.get(position).getColorImage()) {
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
		view.setOnClickListener(arg0 -> inform(parent, position));
		view.findViewById(R.id.personal_item_button).setOnClickListener(arg0 -> inform(parent, position));





		return view;
	}

	// Filter Class
	public void filter(String charText) {
		charText = charText.toLowerCase(Locale.getDefault());
		itemListDoctors.clear();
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
			itemListDoctors.addAll(itemListSpinner);
		} else {
			String[] words = charText.split("\\s");
			List<ItemListDoctor> newArraylist = new ArrayList<>(itemListSpinner);
			for (String word : words) {

				for (ItemListDoctor wp : newArraylist) {
					if (wp.getName().toLowerCase(Locale.getDefault()).contains(word)) {
						if (!itemListDoctors.contains(wp)) {
							itemListDoctors.add(wp);
						}
					} else if (wp.getSurname().toLowerCase(Locale.getDefault()).contains(word)) {
						if (!itemListDoctors.contains(wp)) {
							itemListDoctors.add(wp);
						}
					} else if (wp.getMidname().toLowerCase(Locale.getDefault()).contains(word)) {
						if (!itemListDoctors.contains(wp)) {
							itemListDoctors.add(wp);
						}
					} else if (wp.getSpecialty().toLowerCase(Locale.getDefault()).contains(word)) {
						if (!itemListDoctors.contains(wp)) {
							itemListDoctors.add(wp);
						}
					}
				}
				newArraylist.clear();
				newArraylist.addAll(itemListDoctors);
				itemListDoctors.clear();
			}
			itemListDoctors.addAll(newArraylist);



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

	public void filterSpinnerDepartment(String text) {
		text = text.toLowerCase(Locale.getDefault());
		itemListSpinnerDepartment.clear();
		if (!text.equals("———")) {
			for (ItemListDoctor wp : arraylist) {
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
	private void inform(ViewGroup parent, int position){
		AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
		builder.setTitle(itemListDoctors.get(position).getSurname() + " " + itemListDoctors.get(position).getName() + " " + itemListDoctors.get(position).getMidname());

		View viewInflated = LayoutInflater.from(getContext()).inflate(R.layout.fragment_admin_personal_dialog, parent, false);
		final TextView specialty = (TextView) viewInflated.findViewById(R.id.person_dialog_specialty);
		final TextView accreditation = (TextView) viewInflated.findViewById(R.id.person_dialog_accreditation);
		final TextView department = (TextView) viewInflated.findViewById(R.id.person_dialog_department);
		final TextView phone = (TextView) viewInflated.findViewById(R.id.person_dialog_phone);
		final TextView email = (TextView) viewInflated.findViewById(R.id.person_dialog_email);
		final ImageView image = (ImageView) viewInflated.findViewById(R.id.person_dialog_image);

		specialty.setText(itemListDoctors.get(position).getSpecialty());
		accreditation.setText(itemListDoctors.get(position).getAccreditation());
		department.setText(itemListDoctors.get(position).getDepartment());
		phone.setText(itemListDoctors.get(position).getPhone());
		email.setText(itemListDoctors.get(position).getEmail());

		if(itemListDoctors.get(position).getSpec() == 0){
			if(itemListDoctors.get(position).getGender() == 0)image.setImageResource(R.drawable.image_doctor_m);
			else image.setImageResource(R.drawable.image_doctor_f);
		}

		if(itemListDoctors.get(position).getSpec() == 1){
			if(itemListDoctors.get(position).getGender() == 0)image.setImageResource(R.drawable.image_nurse_m);
			else image.setImageResource(R.drawable.image_nurse_f);
		}

		builder.setView(viewInflated);

		builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
			@Override
			public void onClick(DialogInterface dialog, int which) {
				dialog.dismiss();
			}
		});
		builder.setNegativeButton("Змінити", new DialogInterface.OnClickListener() {
			@Override
			public void onClick(DialogInterface dialog, int which) {
				dialog.dismiss();
			}
		});

		if(!itemListDoctors.get(position).getColorImage()){
			builder.setNeutralButton("Активувати", new DialogInterface.OnClickListener() {
				@Override
				public void onClick(DialogInterface dialog, int which) {
					itemListDoctors.get(position).setColorImage(true);
					dialog.dismiss();
					notifyDataSetChanged();
				}
			});
		} else{
		builder.setNeutralButton("Деактивувати", new DialogInterface.OnClickListener() {
			@Override
			public void onClick(DialogInterface dialog, int which) {
				itemListDoctors.get(position).setColorImage(false);
				dialog.dismiss();
				notifyDataSetChanged();
			}
		});}
		builder.show();
	}

	private void inform_save(ViewGroup parent, int position) {
		AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
		builder.setTitle("Увага!");
		builder.setMessage("Змінити данні для " + itemListDoctors.get(position).getSurname() + " " + itemListDoctors.get(position).getName() + " " + itemListDoctors.get(position).getMidname() + "?");
		builder.setPositiveButton("Так", new DialogInterface.OnClickListener() {
					public void onClick(DialogInterface dialog, int id) {
						dialog.cancel();
					}});
		builder.setNegativeButton("Ні", new DialogInterface.OnClickListener() {
			public void onClick(DialogInterface dialog, int id) {
				dialog.cancel();
			}});

		builder.show();

	}


	}

