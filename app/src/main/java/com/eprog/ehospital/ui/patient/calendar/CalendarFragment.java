package com.eprog.ehospital.ui.patient.calendar;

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
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.databinding.FragmentPatientCalendarlBinding;
import com.eprog.ehospital.ui.patient.doctors.doctor.ItemEvent;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CalendarFragment extends Fragment {

    // List view
    private ListView lv;

    // Listview Adapter
    //ArrayAdapter<String> adapter;

    // Search EditText
    EditText inputSearch;

    List<ItemEvent> arraylist = new ArrayList<>();
    ListViewAdapter adapter;
    private FragmentPatientCalendarlBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentPatientCalendarlBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        arraylist = ((MainActivity) getActivity()).patient.getEvents();

        Spinner spinnerSpecialty = binding.patientCalendarSpinnerSpecialty;
        ArrayAdapter<String> adapterSpecialty = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, getSpecialty());
        adapterSpecialty.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSpecialty.setAdapter(adapterSpecialty);

        AdapterView.OnItemSelectedListener itemSelectedListener = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                String item = (String)parent.getItemAtPosition(position);
                adapter.filterSpinnerSpeciality(item);

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        };
        spinnerSpecialty.setOnItemSelectedListener(itemSelectedListener);

        Spinner spinnerStatus = binding.patientCalendarSpinnerStatus;
        ArrayAdapter<String> adapterDepartment = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, getStatus());
        adapterDepartment.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatus.setAdapter(adapterDepartment);

        AdapterView.OnItemSelectedListener itemSelectedListenerDepartment = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                String item = (String)parent.getItemAtPosition(position);
                adapter.filterSpinnerStatus(item);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        };
        spinnerStatus.setOnItemSelectedListener(itemSelectedListenerDepartment);

        LinearLayout.LayoutParams lpSpinnerSpecialty = (LinearLayout.LayoutParams) spinnerSpecialty.getLayoutParams();
        LinearLayout.LayoutParams lpSpinnerDepartment = (LinearLayout.LayoutParams) spinnerStatus.getLayoutParams();

        if (lpSpinnerSpecialty.width < lpSpinnerDepartment.width){
            lpSpinnerSpecialty.width = lpSpinnerDepartment.width;
            spinnerSpecialty.setLayoutParams(lpSpinnerSpecialty);
        }
        if (lpSpinnerDepartment.width < lpSpinnerSpecialty.width){
            lpSpinnerDepartment.width = lpSpinnerSpecialty.width;
            spinnerStatus.setLayoutParams(lpSpinnerDepartment);
        }

        lv = (ListView) binding.patientCalendarListView;
        inputSearch = (EditText) binding.patientCalendarInputSearch;

        adapter = new ListViewAdapter(getContext(), arraylist);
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

    private ArrayList<String> getSpecialty(){
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("———");
        for (ItemEvent item: arraylist) {
            if(!arrayList.contains(item.getDoctor().getSpecialty())) arrayList.add(item.getDoctor().getSpecialty());
        }
        return arrayList;
    }
    private ArrayList<String> getStatus(){
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("———");
        for (ItemEvent item: arraylist) {
            if(!arrayList.contains(item.getStatus())) arrayList.add(item.getStatus());
        }
        return arrayList;
    }
}