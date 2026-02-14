package com.eprog.ehospital.ui.admin.personal;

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
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.R;
import com.eprog.ehospital.databinding.FragmentAdminPersonalBinding;

import java.util.ArrayList;
import java.util.Locale;

public class PersonalFragment extends Fragment {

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

        Spinner spinnerDepartment = binding.spinnerDepartment;
        ArrayAdapter<String> adapterDepartment = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, getDepartment());
        adapterDepartment.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDepartment.setAdapter(adapterDepartment);

        AdapterView.OnItemSelectedListener itemSelectedListenerDepartment = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                String item = (String)parent.getItemAtPosition(position);
                adapter.filterSpinnerDepartment(item);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        };
        spinnerDepartment.setOnItemSelectedListener(itemSelectedListenerDepartment);

        LinearLayout.LayoutParams lpSpinnerSpecialty = (LinearLayout.LayoutParams) spinnerSpecialty.getLayoutParams();
        LinearLayout.LayoutParams lpSpinnerDepartment = (LinearLayout.LayoutParams) spinnerDepartment.getLayoutParams();

        if (lpSpinnerSpecialty.width < lpSpinnerDepartment.width){
            lpSpinnerSpecialty.width = lpSpinnerDepartment.width;
            spinnerSpecialty.setLayoutParams(lpSpinnerSpecialty);
        }
        if (lpSpinnerDepartment.width < lpSpinnerSpecialty.width){
            lpSpinnerDepartment.width = lpSpinnerSpecialty.width;
            spinnerDepartment.setLayoutParams(lpSpinnerDepartment);
        }


        binding.fab.setVisibility(View.VISIBLE);
        binding.fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                builder.setTitle("Створення користувача");

                View viewInflated = LayoutInflater.from(getContext()).inflate(R.layout.fragment_admin_personal_add_dialog, container, false);
                final EditText name = (EditText) viewInflated.findViewById(R.id.person_dialog_add_name);
                final EditText surname = (EditText) viewInflated.findViewById(R.id.person_dialog_add_surname);
                final EditText midname = (EditText) viewInflated.findViewById(R.id.person_dialog_add_midname);
                final RadioGroup gender = (RadioGroup) viewInflated.findViewById(R.id.person_dialog_add_gender);
                final EditText specialty = (EditText) viewInflated.findViewById(R.id.person_dialog_add_specialty);
                final EditText accreditation = (EditText) viewInflated.findViewById(R.id.person_dialog_add_accreditation);
                final EditText department = (EditText) viewInflated.findViewById(R.id.person_dialog_add_department);
                final EditText phone = (EditText) viewInflated.findViewById(R.id.person_dialog_add_phone);
                final EditText email = (EditText) viewInflated.findViewById(R.id.person_dialog_add_email);
                builder.setView(viewInflated);

                final int[] gen = {0};
                gender.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(RadioGroup arg0, int id) {
                        switch (id) {
                            case R.id.person_dialog_add_male:
                                gen[0] = 0;
                                break;
                            case R.id.person_dialog_add_female:
                                gen[0] = 1;
                                break;
                            default:
                                break;
                        }
                    }
                });

                builder.setOnCancelListener(new DialogInterface.OnCancelListener() {
                    @Override
                    public void onCancel(DialogInterface dialogInterface) {

                    }
                });
                builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {

                        if (!name.getText().toString().equals("") && !surname.getText().toString().equals("") && !midname.getText().toString().equals("") && !specialty.getText().toString().equals("") && !accreditation.getText().toString().equals("") && !department.getText().toString().equals("") && !phone.getText().toString().equals("") && !email.getText().toString().equals("")) {


                            int spec = 0;
                            if (specialty.getText().toString().equals("Середній медичний персонал"))
                                spec = 1;
                            arraylist.add(new ItemListDoctor(spec, surname.getText().toString(), name.getText().toString(), midname.getText().toString(), specialty.getText().toString(), department.getText().toString(), phone.getText().toString(), email.getText().toString(), accreditation.getText().toString(), gen[0]));
                            adapter = new ListViewAdapter(getContext(), arraylist);
                            lv.setAdapter(adapter);

                            ArrayAdapter<String> adapterSpecialty = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, getSpecialty());
                            spinnerSpecialty.setAdapter(adapterSpecialty);
                            ArrayAdapter<String> adapterDepartment = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, getSpecialty());
                            spinnerDepartment.setAdapter(adapterDepartment);

                        dialog.dismiss();
                        } else Toast.makeText(getContext(), "Помилка створення користувача", Toast.LENGTH_SHORT).show();

                    }
                });
                builder.setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        dialog.dismiss();
                    }
                });
                builder.show();
            }
        });

        lv = (ListView) binding.listView;
        inputSearch = (EditText) binding.inputSearch;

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
            if(!arrayList.contains(item.getSpecialty())) arrayList.add(item.getSpecialty());
        }
        return arrayList;
    }
    private ArrayList<String> getDepartment(){
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("———");
        for (ItemListDoctor item: arraylist) {
            if(!arrayList.contains(item.getDepartment())) arrayList.add(item.getDepartment());
        }
        return arrayList;
    }
}