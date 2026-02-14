package com.eprog.ehospital.ui.doctor.patients.patient;

import static com.eprog.ehospital.ui.doctor.patients.patient.medcard.MedrecordFragment.setListViewHeightBasedOnChildren;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.R;
import com.eprog.ehospital.databinding.FragmentDoctorPatientsPatientBinding;
import com.eprog.ehospital.ui.doctor.patients.ItemListPatient;
import com.eprog.ehospital.ui.doctor.patients.patient.medcard.MedrecordFragment;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class PatientFragment extends Fragment {
    private ListView lv;
    private ListView lvp;
    private ListView lva;

    private ItemListPatient patient;
    private Fragment fragment = this;
    ArrayList<ItemListPatientExamination> arraylist = new ArrayList<>();
    ListViewAdapter adapter;
    ListViewAdapterPrescription adapterp;
    ListViewAdapterAnalysis adaptera;

    private FragmentDoctorPatientsPatientBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentDoctorPatientsPatientBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        this.patient = ((MainActivity) getActivity()).patient;


        binding.doctorPatientName.setText(patient.getSurname() + " " + patient.getMidname() + " " + patient.getName());
        binding.doctorPatientAge.setText(patient.getDate());
        if(patient.getGender().equals(0)) binding.doctorPatientGender.setText("Чоловік");
        else binding.doctorPatientGender.setText("Жінка");
        binding.doctorPatientEmail.setText(patient.getEmail());
        binding.doctorPatientPhone.setText(patient.getPhone());
        binding.editTextTextMultiLinePatient.setText(patient.getComment());

        binding.medcardsButton.setVisibility(View.VISIBLE);
        binding.editTextTextMultiLinePatient.setEnabled(true);
        binding.medcardsButtonPrescriptions.setVisibility(View.VISIBLE);

        lv = (ListView) binding.doctorPatientListView;
        lvp = (ListView) binding.doctorPatientPrescriptions;
        lva = (ListView) binding.doctorPatientAnalyzes;
        ViewCompat.setNestedScrollingEnabled(lv, true);
        ViewCompat.setNestedScrollingEnabled(lvp, true);
        ViewCompat.setNestedScrollingEnabled(lva, true);
        // Adding items to listview


        adapter = new ListViewAdapter(this, getContext(),  patient.getMedrecord(), true);
        lv.setAdapter(adapter);
        setListViewHeightBasedOnChildren(lv);

        binding.medcardsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                builder.setTitle("Створення запису у медичній картці:");
                View viewInflated = LayoutInflater.from(getContext()).inflate(R.layout.fragment_doctor_patients_patient_medcard_dialog, container, false);
                final EditText title = (EditText) viewInflated.findViewById(R.id.patient_medrecord_title);
                builder.setView(viewInflated);
                builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String date = new SimpleDateFormat("dd.MM.yyyy").format(new Date());
                        patient.addMedrecord(new ItemListPatientExamination(patient, title.getText().toString(), date, ((MainActivity) getActivity()).userSurname+" "+((MainActivity) getActivity()).userName +" "+((MainActivity) getActivity()).userMidname));
                        adapter = new ListViewAdapter(fragment, getContext(), patient.getMedrecord(), true);
                        lv.setAdapter(adapter);
                        setListViewHeightBasedOnChildren(lv);

                        dialog.dismiss();
                    }
                });
                builder.setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                    }
                });
                builder.show();
            }});

        binding.editTextTextMultiLinePatient.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence cs, int arg1, int arg2, int arg3) {
                // When user changed the Text

                String text = binding.editTextTextMultiLinePatient.getText().toString();
                patient.setComment(text);
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }

        });
        lvp = (ListView) binding.doctorPatientPrescriptions;
        // Adding items to listview


        adapterp = new ListViewAdapterPrescription(this, getContext(),  patient.getPrescriptions());
        lvp.setAdapter(adapterp);
        setListViewHeightBasedOnChildren(lvp);

        binding.medcardsButtonPrescriptions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                builder.setTitle("Створення направлення/рецепту:");
                View viewInflated = LayoutInflater.from(getContext()).inflate(R.layout.fragment_doctor_patients_patient_prescription_dialog, container, false);
                final Spinner spinner = (Spinner) viewInflated.findViewById(R.id.patient_prescription_spinner);
                TextView text1 = (TextView) viewInflated.findViewById(R.id.patient_prescription_text1);
                TextView text2 = (TextView) viewInflated.findViewById(R.id.patient_prescription_text2);
                TextView text3 = (TextView) viewInflated.findViewById(R.id.patient_prescription_text3);
                TextView text4 = (TextView) viewInflated.findViewById(R.id.patient_prescription_text4);
                TextView autoText = (TextView) viewInflated.findViewById(R.id.patient_prescription_autoCompleteTextView_title);
                TextView input1 = (TextView) viewInflated.findViewById(R.id.patient_prescription_input1);
                TextView input2 = (TextView) viewInflated.findViewById(R.id.patient_prescription_input2);
                TextView input3 = (TextView) viewInflated.findViewById(R.id.patient_prescription_input3);
                TextView input4 = (TextView) viewInflated.findViewById(R.id.patient_prescription_input4);
                AutoCompleteTextView autoInput = (AutoCompleteTextView) viewInflated.findViewById(R.id.patient_prescription_autoCompleteTextView);

                String[] spinText = { "Рецепт на ліки","Напралення на діагностіку/аналізи", "Напралення до лікаря", "Направлення на стаціонар"};
                String[] autoTexts1 = { "УЗД нирок", "Клінічний аналіз крові", "Біохімічний аналіз крові", "Рентген грудної клітки","УЗД печінки",};
                String[] autoTexts2 = { "Кардіолог", "Хірург", "Психіатр", "Ендокринолог","Дерматолог",};


                ArrayAdapter<String> adapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, spinText);
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinner.setAdapter(adapter);
                final String[] item = new String[1];
                AdapterView.OnItemSelectedListener itemSelectedListener = new AdapterView.OnItemSelectedListener() {
                    @Override
                    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                        text1.setVisibility(View.GONE);
                        text2.setVisibility(View.GONE);
                        text3.setVisibility(View.GONE);
                        autoText.setVisibility(View.GONE);
                        input1.setVisibility(View.GONE);
                        input2.setVisibility(View.GONE);
                        input3.setVisibility(View.GONE);
                        input4.setVisibility(View.GONE);
                        text4.setVisibility(View.GONE);
                        autoInput.setVisibility(View.GONE);
                        item[0] = (String)parent.getItemAtPosition(position);
                        switch (item[0]){
                            case "Рецепт на ліки":{


                                text1.setVisibility(View.VISIBLE);
                                text2.setVisibility(View.VISIBLE);
                                text3.setVisibility(View.VISIBLE);
                                input1.setVisibility(View.VISIBLE);
                                input2.setVisibility(View.VISIBLE);
                                input3.setVisibility(View.VISIBLE);
                                text1.setText("Назва препарату: ");
                                text2.setText("Дозування: ");
                                text3.setText("Кількість: ");
                                input1.setHint("Парацетамол");
                                input2.setHint("200 мг");
                                input3.setHint("10 таблеток");
                                break;
                            }
                            case "Напралення до лікаря":{
                                autoInput.setAdapter(new ArrayAdapter<>(getContext(), android.R.layout.simple_dropdown_item_1line, autoTexts2));
                                autoText.setVisibility(View.VISIBLE);
                                autoText.setText("Профіль лікаря: ");
                                autoInput.setVisibility(View.VISIBLE);
                                autoInput.setHint("Почніть вводити профіль лікаря...");
                                break;
                            }
                            case "Напралення на діагностіку/аналізи":{
                                autoInput.setAdapter(new ArrayAdapter<>(getContext(), android.R.layout.simple_dropdown_item_1line, autoTexts1));
                                autoText.setVisibility(View.VISIBLE);
                                autoText.setText("Вид діагностики: ");
                                autoInput.setVisibility(View.VISIBLE);
                                autoInput.setHint("Почніть вводити вид діагностики...");
                                break;
                            }
                            case "Направлення на стаціонар":{
                                text4.setVisibility(View.VISIBLE);
                                input4.setVisibility(View.VISIBLE);
                                text4.setText("Причина: ");
                                input4.setHint("Профілактичний огляд");
                                break;
                            }
                        }

                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                };
                spinner.setOnItemSelectedListener(itemSelectedListener);

                builder.setView(viewInflated);
                builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String date = new SimpleDateFormat("dd.MM.yyyy").format(new Date());
                        switch (item[0]){
                            case "Рецепт на ліки":{
                                patient.addPrescription(new ItemListPatientPrescription("Рецепт на " + input1.getText().toString() + " " + input2.getText().toString()  + " " + input3.getText().toString() , date, ((MainActivity) getActivity()).userSurname+" "+((MainActivity) getActivity()).userName +" "+((MainActivity) getActivity()).userMidname));
                            break;
                            }
                            case "Напралення до лікаря": {
                                patient.addPrescription(new ItemListPatientPrescription("Направлення до лікаря " + autoInput.getText().toString(), date, ((MainActivity) getActivity()).userSurname+" "+((MainActivity) getActivity()).userName +" "+((MainActivity) getActivity()).userMidname));
                                break;
                            }
                            case "Напралення на діагностіку/аналізи":{
                                patient.addPrescription(new ItemListPatientPrescription("Направлення на " + autoInput.getText().toString(), date, ((MainActivity) getActivity()).userSurname+" "+((MainActivity) getActivity()).userName +" "+((MainActivity) getActivity()).userMidname));
                                break;
                            }
                            case "Направлення на стаціонар":{
                                patient.addPrescription(new ItemListPatientPrescription("Направлення на стаціонар через " + input4.getText().toString() , date, ((MainActivity) getActivity()).userSurname+" "+((MainActivity) getActivity()).userName +" "+((MainActivity) getActivity()).userMidname));
                                break;
                            }
                            }
                            adapterp = new ListViewAdapterPrescription(fragment, getContext(), patient.getPrescriptions());
                        lvp.setAdapter(adapterp);
                        setListViewHeightBasedOnChildren(lvp);

                        dialog.dismiss();
                    }
                });
                builder.setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                    }
                });
                builder.show();
            }});

        adaptera = new ListViewAdapterAnalysis(this, getContext(),  patient.getAnalyzes());
        lva.setAdapter(adaptera);
        setListViewHeightBasedOnChildren(lva);

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}