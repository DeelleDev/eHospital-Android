package com.eprog.ehospital.ui.patient.doctors.doctor;

import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.R;
import com.eprog.ehospital.databinding.FragmentPatientDoctorBinding;
import com.eprog.ehospital.ui.admin.personal.ItemListDoctor;
import com.eprog.ehospital.ui.doctor.patients.ItemListPatient;
import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientPrescription;
import com.guojunustb.library.WeekDayView;
import com.guojunustb.library.WeekHeaderView;
import com.guojunustb.library.WeekViewEvent;
import com.wefika.calendar.CollapseCalendarView;
import com.wefika.calendar.manager.CalendarManager;

import org.joda.time.LocalDate;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class DoctorFragment extends Fragment {
    ViewGroup container;
    List<WeekViewEvent> mNewEvent = new ArrayList<WeekViewEvent>();
    private ListView lv;
    private ListView lvp;
    private ListView lva;
    private ItemListDoctor doctor;
    private ItemListPatient patient;
    private final Fragment fragment = this;
    private WeekDayView mWeekView;
    private WeekHeaderView mWeekHeaderView;
    private TextView mTv_date;
    private TableLayout table;

    private FragmentPatientDoctorBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentPatientDoctorBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        this.doctor = ((MainActivity) getActivity()).doctor;
        this.patient = ((MainActivity) getActivity()).patient;


        binding.doctorPatientName.setText(doctor.getSurname() + " " + doctor.getName() + " " + doctor.getMidname());
        binding.patientAccredit.setText(doctor.getAccreditation());
        binding.patientDoctorPatientDepartment.setText(doctor.getDepartment());
        binding.patientDoctorPatientSpec.setText(doctor.getSpecialty());
        table = binding.patientDoctorTable;

        addButtons(LocalDate.now());
        this.container = container;
        CalendarManager manager = new CalendarManager(LocalDate.now(), CalendarManager.State.WEEK, LocalDate.now(), LocalDate.now().plusWeeks(2));

        CollapseCalendarView calendarView = binding.calendar;
        calendarView.init(manager);
        calendarView.setListener(new CollapseCalendarView.OnDateSelect() {
            @Override
            public void onDateSelected(LocalDate date) {
                table.removeAllViews();
                addButtons(date);
            }
        });
        return root;
    }

    private void addButtons(LocalDate date) {
        List<ItemEvent> events = doctor.getListEvents(date);
        int margin10inDp = (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP, 20, getResources().getDisplayMetrics());
        if (events.size() == 1) {
            TableRow row = new TableRow(getContext());
            TextView textView = new TextView(getContext());
            textView.setText("На обраний день немає доступних слотів для запису");
            row.addView(textView);
            table.addView(row);

        } else {

            TableRow.LayoutParams layoutParams = new TableRow.LayoutParams
                    (TableRow.LayoutParams.WRAP_CONTENT, TableRow.LayoutParams.WRAP_CONTENT);
            layoutParams.setMargins(margin10inDp, 0, margin10inDp, 0);
            TableRow row = new TableRow(getContext());
            for (int i = 0; i < events.size(); i++) {
                if (i % 3 == 0 && i != 0 || events.size()-1 == i) {
                    table.addView(row);
                    row = new TableRow(getContext());
                }
                Button button = new Button(getContext());
                button.setText(events.get(i).getEventTitle());
                if (events.get(i).getStatus().equals("Вільний"))
                    button.setBackgroundTintList(ColorStateList.valueOf((Color.parseColor("#59dbe0"))));
                else {
                    button.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#787F80")));
                    button.setActivated(false);
                }
                button.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        Button button = (Button) view;
                        ItemEvent event = events.stream()
                                .filter(ev -> button.getText().toString().equals(ev.getEventTitle()))
                                .findAny()
                                .orElse(null);
                        if (!event.getStatus().equals("Вільний"))
                            Toast.makeText(getActivity(), "Обраний час недоступний!", Toast.LENGTH_LONG).show();
                        else {

                            AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                            builder.setTitle("Запис на прийом");
                            View viewInflated = LayoutInflater.from(getContext()).inflate(R.layout.fragment_patient_doctor_dialog, container, false);
                            TextView name = viewInflated.findViewById(R.id.patient_doctor_pib);
                            TextView datet = viewInflated.findViewById(R.id.patient_doctor_date);
                            TextView doctort = viewInflated.findViewById(R.id.patient_doctor_doctor);
                            TextView spec = viewInflated.findViewById(R.id.patient_doctor_spec);
                            name.setText(patient.getSurname() + " " + patient.getName() + " " + patient.getMidname());
                            datet.setText(event.getEvent().getStartTime().get(Calendar.DAY_OF_MONTH) + "." + event.getEvent().getStartTime().get(Calendar.MONTH) + " " + event.getEventTitle());
                            doctort.setText(doctor.getSurname() + " " + doctor.getName() + " " + doctor.getMidname());
                            spec.setText(doctor.getSpecialty());
                            builder.setView(viewInflated);
                            builder.setPositiveButton("Записатися", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    ItemListPatientPrescription pre = patient.activePrescription("Направлення до лікаря " + event.getDoctor().getSpecialty());
                                    if (pre == null)
                                        Toast.makeText(getActivity(), "У вас не має активних направлень до лікаря цієї спеціальності!", Toast.LENGTH_LONG).show();
                                    else {
                                        pre.setStatus("Використаний");
                                        event.setPrescription(pre);
                                        patient.addEvent(event);
                                        event.setPatient(patient);
                                        table.removeAllViews();
                                        addButtons(date);
                                        dialog.dismiss();
                                    }
                                }
                            });
                            builder.setNegativeButton("Скасувати", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    table.removeAllViews();
                                    addButtons(date);
                                    dialog.dismiss();
                                }
                            });
                            builder.show();
                        }
                    }
                });
                button.setLayoutParams(layoutParams);
                row.addView(button);

            }
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}