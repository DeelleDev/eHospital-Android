package com.eprog.ehospital.ui.patient.medcard;

import static com.eprog.ehospital.ui.doctor.patients.patient.medcard.MedrecordFragment.setListViewHeightBasedOnChildren;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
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

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.R;
import com.eprog.ehospital.databinding.FragmentDoctorPatientsPatientBinding;
import com.eprog.ehospital.ui.doctor.patients.ItemListPatient;
import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientExamination;
import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientPrescription;
import com.eprog.ehospital.ui.doctor.patients.patient.ListViewAdapter;
import com.eprog.ehospital.ui.doctor.patients.patient.ListViewAdapterAnalysis;
import com.eprog.ehospital.ui.doctor.patients.patient.ListViewAdapterPrescription;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class MedcardFragment extends Fragment {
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
        binding.editTextTextMultiLinePatient.setVisibility(View.GONE);
        binding.editTextTextMultiLinePatientComment.setVisibility(View.GONE);

        lv = (ListView) binding.doctorPatientListView;
        lvp = (ListView) binding.doctorPatientPrescriptions;
        lva = (ListView) binding.doctorPatientAnalyzes;

        // Adding items to listview


        adapter = new ListViewAdapter(this, getContext(),  patient.getMedrecord(), false);
        lv.setAdapter(adapter);
        setListViewHeightBasedOnChildren(lv);

        binding.medcardsButton.setVisibility(View.GONE);
        binding.editTextTextMultiLinePatient.setEnabled(false);

        lvp = (ListView) binding.doctorPatientPrescriptions;
        // Adding items to listview


        adapterp = new ListViewAdapterPrescription(this, getContext(),  patient.getPrescriptions());
        lvp.setAdapter(adapterp);
        setListViewHeightBasedOnChildren(lvp);

        binding.medcardsButtonPrescriptions.setVisibility(View.GONE);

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