package com.eprog.ehospital.ui.patient.doctors;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.databinding.FragmentAdminPersonalBinding;
import com.eprog.ehospital.ui.admin.personal.ItemListDoctor;

import java.util.ArrayList;
import java.util.Locale;

public class DoctorsFragment extends Fragment {

    // List view
    private ListView lv;

    // Listview Adapter
    //ArrayAdapter<String> adapter;

    // Search EditText
    EditText inputSearch;

    ArrayList<ItemListDoctor> arraylist = new ArrayList<>();
    ListViewAdapter adapter;
    private FragmentAdminPersonalBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentAdminPersonalBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        arraylist = ((MainActivity) getActivity()).doctors;

        Spinner spinnerSpecialty = binding.spinnerSpecialty;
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

        binding.spinnerDepartment.setVisibility(View.GONE);
        binding.personalDepartment.setVisibility(View.GONE);
        binding.fab.setVisibility(View.GONE);
        lv = (ListView) binding.listView;
        inputSearch = (EditText) binding.inputSearch;


        // Adding items to listview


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
        for (ItemListDoctor item: arraylist) {
            if(!arrayList.contains(item.getSpecialty()) && item.getSpec() == 0 && item.getColorImage()) arrayList.add(item.getSpecialty());
        }
        return arrayList;
    }
}