package com.eprog.ehospital.ui.doctor.patients;

import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.R;
import com.eprog.ehospital.ui.home.HomeFragment;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;


public class ListViewAdapter extends ArrayAdapter<ItemListPatient> {

	Context mContext;
	Fragment fragment;
	LayoutInflater inflater;
	private List<ItemListPatient> ItemListPatient = null;
	private ArrayList<ItemListPatient> arraylist;

	private ArrayList<ItemListPatient> itemListSpinnerDepartment = new ArrayList<>();
	private ArrayList<ItemListPatient> itemListSpinnerSpeciality = new ArrayList<>();


	public ListViewAdapter(Fragment fragment, Context context, List<ItemListPatient> itemLists) {
		super(context, R.layout.fragment_admin_paersonal_list_item, itemLists);
		mContext = context;
		this.ItemListPatient = itemLists;
		inflater = LayoutInflater.from(mContext);
		this.fragment = fragment;
		this.arraylist = new ArrayList<>();
		this.arraylist.addAll(itemLists);
	}

	public class ViewHolder {

		TextView name_surname;
		TextView date;
		TextView status;
	}

	@Override
	public int getCount() {
		return ItemListPatient.size();
	}

	@Override
	public ItemListPatient getItem(int position) {
		return ItemListPatient.get(position);
	}

	@Override
	public long getItemId(int position) {
		return position;
	}

	public View getView(final int position, View view, ViewGroup parent) {
		final ViewHolder holder;
		if (view == null) {
			holder = new ViewHolder();
			view = inflater.inflate(R.layout.fragment_doctor_patients_list_item, parent, false);

			holder.name_surname = (TextView) view.findViewById(R.id.patients_name_surname);
			holder.date = (TextView) view.findViewById(R.id.patients_date);

			view.setTag(holder);
		} else {
			holder = (ViewHolder) view.getTag();
		}
		// Set the results into TextViews
		holder.name_surname.setText(ItemListPatient.get(position).getSurname() + " " + ItemListPatient.get(position).getName() + " " + ItemListPatient.get(position).getMidname());
		holder.date.setText(ItemListPatient.get(position).getDate());
			/*if(ItemListPatient.get(position).getGender() == 0)holder.image.setImageResource(R.drawable.image_doctor_m);
			else holder.image.setImageResource(R.drawable.image_doctor_f);*/
		view.setOnClickListener(arg0 -> {
			((MainActivity)mContext).patient = ItemListPatient.get(position);
			((MainActivity)mContext).replaceFragments();
		});
		view.findViewById(R.id.patients_item_button).setOnClickListener(arg0 -> {
			((MainActivity)mContext).patient = ItemListPatient.get(position);
			((MainActivity)mContext).replaceFragments();
		});


		return view;
	}

	// Filter Class
	public void filter(String charText) {
		charText = charText.toLowerCase(Locale.getDefault());
		ItemListPatient.clear();
			String[] words = charText.split("\\s");
			List<ItemListPatient> newArraylist = new ArrayList<>(arraylist);
			for (String word : words) {

				for (ItemListPatient wp : newArraylist) {
					if (wp.getName().toLowerCase(Locale.getDefault()).contains(word)) {
						if (!ItemListPatient.contains(wp)) {
							ItemListPatient.add(wp);
						}
					} else if (wp.getSurname().toLowerCase(Locale.getDefault()).contains(word)) {
						if (!ItemListPatient.contains(wp)) {
							ItemListPatient.add(wp);
						}
					} else if (wp.getMidname().toLowerCase(Locale.getDefault()).contains(word)) {
						if (!ItemListPatient.contains(wp)) {
							ItemListPatient.add(wp);
						}
					}
				}
			}
			newArraylist.clear();
		notifyDataSetChanged();

	}

	}

