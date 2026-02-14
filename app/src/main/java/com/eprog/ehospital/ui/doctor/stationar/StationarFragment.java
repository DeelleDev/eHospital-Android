package com.eprog.ehospital.ui.doctor.stationar;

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
import androidx.fragment.app.Fragment;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.R;
import com.eprog.ehospital.databinding.FragmentDoctorPatientsBinding;
import com.eprog.ehospital.databinding.FragmentDoctorStationarBinding;
import com.eprog.ehospital.ui.doctor.patients.ItemListPatient;
import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientExamination;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class StationarFragment extends Fragment { // List view
    private ListView lv;

    // Listview Adapter
    //ArrayAdapter<String> adapter;

    // Search EditText
    EditText inputSearch;

    List<ItemListPatientExamination> arraylist;

    ListViewAdapter adapter;
    private FragmentDoctorStationarBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentDoctorStationarBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        arraylist = ((MainActivity) getActivity()).patients.stream()
                .flatMap(l -> l.getMedrecord().stream().filter(ItemListPatientExamination::getStationar))
                .collect(Collectors.toList());

        Spinner spinnerDepartment = binding.stationarSpinnerDepartment;
        ArrayAdapter<String> adapterDepartment = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, getDepartment());
        adapterDepartment.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDepartment.setAdapter(adapterDepartment);

        AdapterView.OnItemSelectedListener itemSelectedListenerDepartment = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                String item = (String) parent.getItemAtPosition(position);
                adapter.filterSpinnerDepartment(item);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        };
        spinnerDepartment.setOnItemSelectedListener(itemSelectedListenerDepartment);
        binding.stationarFilter.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup arg0, int id) {
                switch (id) {
                    case R.id.stationar_filter_all:
                        adapter.filterRadioGroup(false);
                        break;
                    case R.id.stationar_filter_my:
                        adapter.filterRadioGroup(true);
                        break;
                    default:
                        break;
                }
            }
        });

        lv = (ListView) binding.stationarListView;
        inputSearch = (EditText) binding.stationarInputSearch;


        // Adding items to listview

        adapter = new ListViewAdapter(this, getContext(), arraylist, ((MainActivity) getActivity()).doctor);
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

    private ArrayList<String> getDepartment() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("———");
        for (ItemListPatientExamination item : arraylist) {
            if (!arrayList.contains(item.getDepartment())) {
                String str[] =item.getDepartment().split("\\s");
                String string = str[0] + " " + str[1];
                arrayList.add(string);}
            }
        return arrayList;
    }
}