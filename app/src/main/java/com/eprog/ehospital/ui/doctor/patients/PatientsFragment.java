package com.eprog.ehospital.ui.doctor.patients;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RadioGroup;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.R;
import com.eprog.ehospital.databinding.FragmentAdminPersonalBinding;
import com.eprog.ehospital.databinding.FragmentDoctorPatientsBinding;
import com.eprog.ehospital.ui.doctor.patients.ListViewAdapter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class PatientsFragment extends Fragment {
    // List view
    private ListView lv;

    // Listview Adapter
    //ArrayAdapter<String> adapter;

    // Search EditText
    EditText inputSearch;

    ArrayList<ItemListPatient> arraylist;

    ListViewAdapter adapter;
    private FragmentDoctorPatientsBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentDoctorPatientsBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        arraylist = ((MainActivity) getActivity()).patients;

        lv = (ListView) binding.listView;
        inputSearch = (EditText) binding.inputSearch;


        // Adding items to listview

        adapter = new ListViewAdapter(this, getContext(), arraylist);
        lv.setAdapter(adapter);


        inputSearch.addTextChangedListener(new TextWatcher() {

            @Override
            public void onTextChanged(CharSequence cs, int arg1, int arg2, int arg3) {
                // When user changed the Text

                String text = inputSearch.getText().toString().toString().toLowerCase(Locale.getDefault());
                adapter.filter(text);

            }

            @Override
            public void beforeTextChanged(CharSequence arg0, int arg1, int arg2,
                                          int arg3) {
                String text = inputSearch.getText().toString().toString().toLowerCase(Locale.getDefault());
                adapter.filter(text);
            }

            @Override
            public void afterTextChanged(Editable arg0) {
                String text = inputSearch.getText().toString().toString().toLowerCase(Locale.getDefault());
                adapter.filter(text);
            }
        });


        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}