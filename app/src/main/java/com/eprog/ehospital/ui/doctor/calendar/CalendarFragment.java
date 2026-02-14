package com.eprog.ehospital.ui.doctor.calendar;

import static com.eprog.ehospital.ui.doctor.patients.patient.medcard.MedrecordFragment.setListViewHeightBasedOnChildren;

import android.content.DialogInterface;
import android.graphics.RectF;
import android.icu.util.LocaleData;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.R;
import com.eprog.ehospital.databinding.FragmentDoctorCalendarBinding;
import com.eprog.ehospital.ui.admin.personal.ItemListDoctor;
import com.eprog.ehospital.ui.doctor.patients.ItemListPatient;
import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientExamination;
import com.eprog.ehospital.ui.patient.calendar.ListViewAdapter;
import com.eprog.ehospital.ui.patient.doctors.doctor.ItemEvent;
import com.guojunustb.library.DateTimeInterpreter;
import com.guojunustb.library.WeekDayView;
import com.guojunustb.library.WeekHeaderView;
import com.guojunustb.library.WeekView;
import com.guojunustb.library.WeekViewEvent;
import com.wefika.calendar.CollapseCalendarView;
import com.wefika.calendar.manager.CalendarManager;

import org.joda.time.LocalDate;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class CalendarFragment extends Fragment {

    private ListView lv;

    ViewGroup container;
ItemListDoctor doctor;
    List<ItemEvent> arraylist = new ArrayList<>();
    ListViewAdapterCalendar adapter;
Fragment fragment;
    private FragmentDoctorCalendarBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {


        binding = FragmentDoctorCalendarBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        this.container = container;
        this.doctor = ((MainActivity) getActivity()).doctor;
this.fragment = this;
        lv = (ListView) binding.doctorCalendarListView;


        adapter = new ListViewAdapterCalendar(this,getContext(), doctor.getListEvents(LocalDate.now()));
        lv.setAdapter(adapter);

        CalendarManager manager = new CalendarManager(LocalDate.now(), CalendarManager.State.WEEK, LocalDate.now().minusYears(1), LocalDate.now().plusYears(1));
        CollapseCalendarView calendarView = binding.doctorCalendar;
        calendarView.init(manager);
        calendarView.setListener(new CollapseCalendarView.OnDateSelect() {
            @Override
            public void onDateSelected(LocalDate date) {
                adapter = new ListViewAdapterCalendar(fragment, fragment.getContext(), doctor.getListEvents(date));
                lv.setAdapter(adapter);
            }
        });
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
    /*
    private void assignViews() {
        mWeekView = binding.weekdayview;
        mWeekHeaderView= binding.weekheaderview;
        mTv_date = binding.tvDate;
        //init WeekView
        mWeekView.setMonthChangeListener(this);
        mWeekView.setEventLongPressListener(this);
        mWeekView.setOnEventClickListener(this);
        mWeekView.setScrollListener(this);
        mWeekHeaderView.setDateSelectedChangeListener(new WeekHeaderView.DateSelectedChangeListener() {
            @Override
            public void onDateSelectedChange(Calendar oldSelectedDay, Calendar newSelectedDay) {
                mWeekView.goToDate(newSelectedDay);
            }
        });
        mWeekHeaderView.setScrollListener(new WeekHeaderView.ScrollListener() {
            @Override
            public void onFirstVisibleDayChanged(Calendar newFirstVisibleDay, Calendar oldFirstVisibleDay) {
                mWeekView.goToDate(mWeekHeaderView.getSelectedDay());
            }
        });
        setupDateTimeInterpreter(false);

    }

    private void setupDateTimeInterpreter(final boolean shortDate) {
        final String[] weekLabels={"НД","ПН","ВТ","СР","ЧТ","ПТ","СБ"};
        mWeekView.setDateTimeInterpreter(new DateTimeInterpreter() {
            @Override
            public String interpretDate(Calendar date) {
                SimpleDateFormat weekdayNameFormat = new SimpleDateFormat("EEE", Locale.getDefault());
                String weekday = weekdayNameFormat.format(date.getTime());
                SimpleDateFormat format = new SimpleDateFormat("d", Locale.getDefault());
                return format.format(date.getTime());
            }

            @Override
            public String interpretTime(int hour) {
                return String.format("%02d:00", hour);

            }

            @Override
            public String interpretWeek(int date) {
                if(date>7||date<1){
                    return null;
                }
                return weekLabels[date-1];
            }
        });
    }

    @Override
    public List<WeekViewEvent> onMonthChange(int newYear, int newMonth) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.YEAR,newYear);
        calendar.set(Calendar.MONTH, newMonth);
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        even =  doctor.getMonthEvents( LocalDate.fromCalendarFields(calendar));
        List<WeekViewEvent> events = new ArrayList<>();
        for (ItemEvent ev: even) {
            events.add(ev.getEvent());
        }
        events.addAll(mNewEvent);
        return events;
    }
    private String getEventTitle(Calendar time) {
        return String.format("%02d:%02d", time.get(Calendar.HOUR_OF_DAY), time.get(Calendar.MINUTE));
    }

    @Override
    public void onEventClick(WeekViewEvent event, RectF eventRect) {
        if (event.getColor() == getResources().getColor(R.color.event_color_01)) {
            AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
            builder.setTitle("Запис паціента на прийом");
            View viewInflated = LayoutInflater.from(getContext()).inflate(R.layout.fragment_doctor_calendar_dialog, container, false);
            TextView ID = (TextView) viewInflated.findViewById(R.id.doctor_calendar_dialog_id);
            TextView date = (TextView) viewInflated.findViewById(R.id.doctor_calendar_dialog_date);
            TextView IDText = (TextView) viewInflated.findViewById(R.id.doctor_calendar_dialog_id_text);
            TextView dateText = (TextView) viewInflated.findViewById(R.id.doctor_calendar_dialog_date_text);
            AutoCompleteTextView autoInput = (AutoCompleteTextView) viewInflated.findViewById(R.id.doctor_calendar_dialog_input);
            ID.setVisibility(View.GONE);
            date.setVisibility(View.GONE);
            IDText.setVisibility(View.GONE);
            dateText.setVisibility(View.GONE);
            List<String> autoTexts = ((MainActivity) getActivity()).patients.stream()
                    .map(p -> p.getSurname() + " " + p.getName() + " " + p.getMidname())
                    .collect(Collectors.toList());
            autoInput.setHint("Виберіть зі списку");
            final int[] index = {0};
            autoInput.setAdapter(new ArrayAdapter<>(getContext(), android.R.layout.simple_dropdown_item_1line, autoTexts));
            autoInput.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                    ItemListPatient patient = ((MainActivity) getActivity()).patients.get(i);
                    index[0] = i;
                    ID.setVisibility(View.VISIBLE);
                    date.setVisibility(View.VISIBLE);
                    IDText.setVisibility(View.VISIBLE);
                    dateText.setVisibility(View.VISIBLE);

                    ID.setText(patient.getID());
                    date.setText(patient.getDate());
                }
            });
            builder.setView(viewInflated);
            builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    ItemListPatient patient = ((MainActivity) getActivity()).patients.get(index[0]);
                    event.setName("Запис на прийом " + patient.getSurname() + " " + patient.getName() + " " + patient.getMidname() + " " + getEventTitle(event.getStartTime()));
                    event.setColor(getResources().getColor(R.color.event_color_04));
                    event.setId(index[0]);
                    dialog.dismiss();
                }
            });
            builder.setNegativeButton(android.R.string.cancel, new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                }
            });
            builder.show();
        }
        else {
            ((MainActivity) getActivity()).patient = ((MainActivity) getActivity()).patients.get((int)event.getId());
            ((MainActivity) getActivity()).replaceFragments();
        }
    }

    @Override
    public void onFirstVisibleDayChanged(Calendar newFirstVisibleDay, Calendar oldFirstVisibleDay) {

    }

    @Override
    public void onSelectedDaeChange(Calendar selectedDate) {
        mWeekHeaderView.setSelectedDay(selectedDate);
        mTv_date.setText((selectedDate.get(Calendar.YEAR)+1)+"/"+selectedDate.get(Calendar.MONTH));
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    @Override
    public void onEventLongPress(WeekViewEvent event, RectF eventRect) {
        ItemEvent e = null;
        for (ItemEvent ev: even) {
            if (ev.getEvent() == event)  e = ev;
        }    
        e.setStatus();
    }

    @Override
    public void onEmptyViewClicked(Calendar time) {

    }

    @Override
    public void onEmptyViewLongPress(Calendar time) {

    }

     */
}