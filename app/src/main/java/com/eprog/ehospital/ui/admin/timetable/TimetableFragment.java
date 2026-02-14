package com.eprog.ehospital.ui.admin.timetable;

import static com.eprog.ehospital.ui.doctor.patients.patient.medcard.MedrecordFragment.setListViewHeightBasedOnChildren;

import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.R;
import com.eprog.ehospital.databinding.FragmentAdminTimetableBinding;
import com.eprog.ehospital.databinding.FragmentHomeBinding;
import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientExamination;
import com.eprog.ehospital.ui.doctor.patients.patient.ListViewAdapter;
import com.greasemonk.timetable.IGridItem;
import com.greasemonk.timetable.TimeTable;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class TimetableFragment extends Fragment {

    EditText inputSearch;
    ViewGroup container;
    private FragmentAdminTimetableBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        this.container = container;
       binding = FragmentAdminTimetableBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        inputSearch = (EditText) binding.inputSearch;
        TableRow.LayoutParams wrapWrapTableRowParams = new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT, TableRow.LayoutParams.WRAP_CONTENT);
        int fixedColumnWidths = 25;
        int scrollableColumnWidths = 25;
        int fixedRowHeight = 100;
        int fixedHeaderHeight = 150;
        TableLayout fixedColumn = (TableLayout) binding.fixedColumn;
        TableLayout scrollablePart = (TableLayout) binding.scrollablePart;

        TableRow row = new TableRow(getContext());
        //header (fixed vertically)
        TableLayout header = (TableLayout) binding.tableHeader;
        row.setLayoutParams(wrapWrapTableRowParams);
        row.setGravity(Gravity.CENTER);
        TextView fixedView = makeTableRowWithText("ПІБ", fixedColumnWidths, fixedHeaderHeight,false);
        fixedColumn.addView(fixedView);
        row = new TableRow(getContext());
        row.addView(makeTableRowWithText("Понеділок", fixedColumnWidths, fixedHeaderHeight,false));
        row.addView(makeTableRowWithText("Вівторок", fixedColumnWidths, fixedHeaderHeight,false));
        row.addView(makeTableRowWithText("Середа", fixedColumnWidths, fixedHeaderHeight,false));
        row.addView(makeTableRowWithText("Четверг", fixedColumnWidths, fixedHeaderHeight,false));
        row.addView(makeTableRowWithText("П'ятниця", fixedColumnWidths, fixedHeaderHeight,false));
        row.addView(makeTableRowWithText("Субота", fixedColumnWidths, fixedHeaderHeight,false));
        row.addView(makeTableRowWithText("Неділя", fixedColumnWidths, fixedHeaderHeight,false));

        scrollablePart.addView(row);
        addRow(fixedColumn, scrollablePart,"Крамарчук Ярослав Ілліч", "14-15", "---", "9-14", "---", "6-12", "---", "---");
        addRow(fixedColumn, scrollablePart,"Таращук Надія Яківна", "9-13", "12-16", "---", "8-13", "6-12", "---", "---");

        return root;
    }

   public void addRow(TableLayout fixedColumn, TableLayout scrollablePart,String c0, String c1, String c2, String c3, String c4, String c5, String c6, String c7) {
       int scrollableColumnWidths = 30;
       int fixedRowHeight = 200;
       TableRow.LayoutParams wrapWrapTableRowParams = new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT, TableRow.LayoutParams.WRAP_CONTENT);
       TextView fixedView = makeTableRowWithText(c0, scrollableColumnWidths, fixedRowHeight,true);
       fixedColumn.addView(fixedView);
       TableRow row = new TableRow(getContext());
       row.setLayoutParams(wrapWrapTableRowParams);
       row.setGravity(Gravity.CENTER);
       row.addView(makeTableRowWithText(c1, scrollableColumnWidths, fixedRowHeight,false));
       row.addView(makeTableRowWithText(c2, scrollableColumnWidths, fixedRowHeight,false));
       row.addView(makeTableRowWithText(c3, scrollableColumnWidths, fixedRowHeight,false));
       row.addView(makeTableRowWithText(c4, scrollableColumnWidths, fixedRowHeight,false));
       row.addView(makeTableRowWithText(c5, scrollableColumnWidths, fixedRowHeight,false));
       row.addView(makeTableRowWithText(c6, scrollableColumnWidths, fixedRowHeight,false));
       row.addView(makeTableRowWithText(c7, scrollableColumnWidths, fixedRowHeight,false));
       scrollablePart.addView(row);
   }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

private TextView recyclableTextView;

public TextView makeTableRowWithText(String text, int widthInPercentOfScreenWidth, int fixedHeightInPixels, boolean b) {
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        recyclableTextView = new TextView(getContext());
        recyclableTextView.setText(text);
        recyclableTextView.setTextColor(Color.BLACK);
    recyclableTextView.setTextSize(20);
        if(b) recyclableTextView.setTextSize(16);
    recyclableTextView.setBackgroundResource(R.drawable.design_black_border);
        recyclableTextView.setWidth(widthInPercentOfScreenWidth * screenWidth / 100);
    recyclableTextView.setHeight(fixedHeightInPixels);
    recyclableTextView.setGravity(Gravity.CENTER);
    recyclableTextView.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            TextView tt = (TextView)view;
            AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
            builder.setTitle("Редагування розкладу:");
            View viewInflated = LayoutInflater.from(getContext()).inflate(R.layout.fragment_doctor_patients_patient_medcard_dialog,container, false);
            TextView textView = viewInflated.findViewById(R.id.patient_medrecord_name_title);
            textView.setText("Змінити: ");
            final EditText title = (EditText) viewInflated.findViewById(R.id.patient_medrecord_title);
            title.setHint("");
            title.setText(tt.getText().toString());
            builder.setView(viewInflated);
            builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    tt.setText(title.getText().toString());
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
        return recyclableTextView;
        }}
