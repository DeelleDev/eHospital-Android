package com.eprog.ehospital.ui.doctor.patients.patient.medcard;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;

import com.eprog.ehospital.MainActivity;
import com.eprog.ehospital.R;
import com.eprog.ehospital.databinding.FragmentDoctorPatientsPatientBinding;
import com.eprog.ehospital.databinding.FragmentDoctorPatientsPatientMedcardRecordBinding;
import com.eprog.ehospital.ui.doctor.patients.ItemListPatient;
import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientExamination;
import com.eprog.ehospital.ui.doctor.patients.patient.ListViewAdapter;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class MedrecordFragment extends Fragment {
    private ListView lvs;
    private ListView lvd;
    private ListView lvl;
 int likiHeight;
    private ItemListPatientExamination record;
    private Fragment fragment = this;
    ListViewAdapterSymptom sadapter;
    ListViewAdapterDiagnose dadapter;
    ListViewAdapterLiki ladapter;
    private FragmentDoctorPatientsPatientMedcardRecordBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {

        binding = FragmentDoctorPatientsPatientMedcardRecordBinding.inflate(inflater, container, false);
        View root = binding.getRoot();
        this.record = ((MainActivity) getActivity()).medrecord;

        if(record.getStationar()){
            binding.doctorPatientMedcardRenameInfo.setVisibility(View.GONE);
            binding.doctorPatientMedcardAddSymptInfo.setVisibility(View.GONE);
            binding.doctorPatientMedcardAddDiagnoseInfo.setVisibility(View.GONE);
            binding.doctorPatientMedcardAddLikyInfo.setVisibility(View.GONE);
            binding.doctorPatientMedcardButtonInfo.setVisibility(View.GONE);

            binding.doctorPatientMedcardButton.setVisibility(View.GONE);
            binding.stationarlayoutInfo.setVisibility(View.VISIBLE);
            binding.doctorPatientStateChange.setVisibility(View.VISIBLE);
            binding.doctorPatientDepartmentChangeButton.setVisibility(View.VISIBLE);
            binding.doctorPatientDepartmentDischargeButton.setVisibility(View.VISIBLE);

            binding.stationarlayoutDate.setText(record.getParent().getDate());
            switch (record.getCondition()){
                case 0:{
                    binding.stationarlayoutCondition.setText("Задовільний");
                    binding.stationarlayoutConditionImage.setImageResource(R.drawable.image_circle_green);
                    break;
                }
                case 1:{
                    binding.stationarlayoutCondition.setText("Середньої важкості");
                    binding.stationarlayoutConditionImage.setImageResource(R.drawable.image_circle_orange);
                    break;
                }
                case 2:{
                    binding.stationarlayoutCondition.setText("Важкий");
                    binding.stationarlayoutConditionImage.setImageResource(R.drawable.image_circle_red);
                    break;
                }
            }
            binding.stationarlayoutDepartment.setText(record.getDepartment());
            binding.stationarlayoutDoctor.setText(record.getDoctor());
            binding.stationarlayoutData.setText(record.getStartDate() + " - " + record.getEndDate());
            binding.doctorPatientDepartmentChangeButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                    builder.setTitle("Перевод паціента у інше відділення:");
                    View viewInflated = LayoutInflater.from(getContext()).inflate(R.layout.fragment_doctor_stationar_dialog, container, false);
                    TextView title = (TextView) viewInflated.findViewById(R.id.doctor_stationar_dialog);
                    title.setText("Введіть відділення");
                    AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) viewInflated.findViewById(R.id.doctor_stationar_dialog_input);
                    Spinner spinner = viewInflated.findViewById(R.id.doctor_stationar_dialog_spinner);
                    spinner.setVisibility(View.GONE);
                    autoCompleteTextView.setVisibility(View.VISIBLE);
                    builder.setView(viewInflated);
                    autoCompleteTextView.setHint("Почніть вводити відділення...");
                    final int[] index = {0};
                    String[] autoTexts = { "Кардіологічне відділення", "Хірургічне відділення", "Неврологічне відділення", "Травматологічне відділення","Відділення анестезіології та інтенсивної терапії",};

                    autoCompleteTextView.setAdapter(new ArrayAdapter<>(getContext(), android.R.layout.simple_dropdown_item_1line, autoTexts));
                    autoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                        @Override
                        public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                            index[0] = i;
                        }
                    });
                    builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                           record.setDepartment(autoTexts[index[0]]);
                           record.setDoctor("Лікар з " + record.getDepartment());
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
            binding.doctorPatientDepartmentDischargeButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                    builder.setTitle("Увага!");
                    builder.setMessage("Ви збрираєтесь закрити період лікування. Після закриття редагування запису буде не можливим!");
                    builder.setPositiveButton("Так", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int id) {
                            ((MainActivity) getActivity()).medrecord.setStatus(false);
                            ((MainActivity) getActivity()).medrecord.setStationar(false);
                            ((MainActivity) getActivity()).replaceFragmentsToMedrecord();
                            String date = new SimpleDateFormat("dd.MM.yyyy").format(new Date());
                            ((MainActivity) getActivity()).medrecord.setEndDate(date);
                            dialog.cancel();
                        }});
                    builder.setNegativeButton("Ні", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int id) {
                            dialog.cancel();
                        }});

                    builder.show();

                }
            });
            binding.doctorPatientStateChange.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                    builder.setTitle("Змінна стану пацієнта:");
                    View viewInflated = LayoutInflater.from(getContext()).inflate(R.layout.fragment_doctor_stationar_dialog, container, false);
                    TextView title = (TextView) viewInflated.findViewById(R.id.doctor_stationar_dialog);
                    title.setText("Виберіть стан");
                    AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) viewInflated.findViewById(R.id.doctor_stationar_dialog_input);
                    Spinner spinner = viewInflated.findViewById(R.id.doctor_stationar_dialog_spinner);
                    spinner.setVisibility(View.VISIBLE);
                    autoCompleteTextView.setVisibility(View.GONE);
                    String[] autoTexts = { "Задовільний", "Середньої важкості", "Важкий"};
                    ArrayAdapter<String> adapter = new ArrayAdapter<String>(getContext(), android.R.layout.simple_spinner_item, autoTexts  );
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    spinner.setAdapter(adapter);
                    final int[] index = new int[1];
                    AdapterView.OnItemSelectedListener itemSelectedListener = new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                            index[0] = position;
                        }

                        @Override
                        public void onNothingSelected(AdapterView<?> parent) {                        }
                    };
                    spinner.setOnItemSelectedListener(itemSelectedListener);
                    builder.setView(viewInflated);

                    builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {
                            switch ( index[0]){
                                case 0:{
                                    record.setCondition(0);
                                    binding.stationarlayoutCondition.setText("Задовільний");
                                    binding.stationarlayoutConditionImage.setImageResource(R.drawable.image_circle_green);
                                    break;
                                }
                                case 1:{
                                    record.setCondition(1);
                                    binding.stationarlayoutCondition.setText("Середньої важкості");
                                    binding.stationarlayoutConditionImage.setImageResource(R.drawable.image_circle_orange);
                                    break;
                                }
                                case 2:{
                                    record.setCondition(2);
                                    binding.stationarlayoutCondition.setText("Важкий");
                                    binding.stationarlayoutConditionImage.setImageResource(R.drawable.image_circle_red);
                                    break;
                                }
                            }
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
        }else{

            binding.doctorPatientMedcardRenameInfo.setVisibility(View.VISIBLE);
            binding.doctorPatientMedcardAddSymptInfo.setVisibility(View.VISIBLE);
            binding.doctorPatientMedcardAddDiagnoseInfo.setVisibility(View.VISIBLE);
            binding.doctorPatientMedcardAddLikyInfo.setVisibility(View.VISIBLE);
            binding.doctorPatientMedcardButtonInfo.setVisibility(View.VISIBLE);

            binding.doctorPatientMedcardButton.setVisibility(View.VISIBLE);
            binding.stationarlayoutInfo.setVisibility(View.GONE);
            binding.doctorPatientStateChange.setVisibility(View.GONE);
            binding.doctorPatientDepartmentChangeButton.setVisibility(View.GONE);
            binding.doctorPatientDepartmentDischargeButton.setVisibility(View.GONE);
        }

        binding.doctorPatientMedcardRenameInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ((MainActivity) getActivity()).help = "file:///android_asset/Doctor/MedRecord.htm#rename";
                ((MainActivity) getActivity()).replaceFragmentToHelp();
            }
        });
        binding.doctorPatientMedcardAddSymptInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ((MainActivity) getActivity()).help = "file:///android_asset/Doctor/MedRecord.htm#symptom";
                ((MainActivity) getActivity()).replaceFragmentToHelp();
            }
        });
        binding.doctorPatientMedcardAddDiagnoseInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ((MainActivity) getActivity()).help = "file:///android_asset/Doctor/MedRecord.htm#symptom";
                ((MainActivity) getActivity()).replaceFragmentToHelp();
            }
        });
        binding.doctorPatientMedcardAddLikyInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ((MainActivity) getActivity()).help = "file:///android_asset/Doctor/MedRecord.htm#symptom";
                ((MainActivity) getActivity()).replaceFragmentToHelp();
            }
        });
        binding.doctorPatientMedcardButtonInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ((MainActivity) getActivity()).help = "file:///android_asset/Doctor/MedRecord.htm#close";
                ((MainActivity) getActivity()).replaceFragmentToHelp();
            }
        });

        binding.editTextTextMultiLineRecord.setText(record.getComment());

        binding.doctorPatientMedcardRecordTitle.setText(record.getTitle());

        lvs = (ListView) binding.doctorPatientMedcardSymptListView;
        lvd = (ListView) binding.doctorPatientMedcardDiagnoseListView;
        lvl = (ListView) binding.doctorPatientMedcardLikyListView;
        ViewCompat.setNestedScrollingEnabled(lvs, true);
        ViewCompat.setNestedScrollingEnabled(lvd, true);
        ViewCompat.setNestedScrollingEnabled(lvl, true);

        setListViewHeightBasedOnChildren(lvs);
        setListViewHeightBasedOnChildren(lvd);
        setListViewHeightBasedOnChildren(lvd);

        sadapter = new ListViewAdapterSymptom(this, lvs, getContext(),  record.getSymptoms());
        lvs.setAdapter(sadapter);
        dadapter = new ListViewAdapterDiagnose(this, lvd, getContext(),  record.getDiagnoses());
        lvd.setAdapter(dadapter);
        ladapter = new ListViewAdapterLiki(this, lvl, getContext(),  record.getLiki());
        lvl.setAdapter(ladapter);

        if (!((MainActivity) getActivity()).medrecord.getStatus()) binding.doctorPatientMedcardAddSympt.setVisibility(View.INVISIBLE);
        if (!((MainActivity) getActivity()).medrecord.getStatus()) binding.doctorPatientMedcardAddLiky.setVisibility(View.INVISIBLE);
        if (!((MainActivity) getActivity()).medrecord.getStatus()) binding.doctorPatientMedcardAddDiagnose.setVisibility(View.INVISIBLE);
        if (!((MainActivity) getActivity()).medrecord.getStatus()) binding.doctorPatientMedcardRename.setVisibility(View.INVISIBLE);
        if (!((MainActivity) getActivity()).medrecord.getStatus()) binding.doctorPatientMedcardButton.setVisibility(View.INVISIBLE);
        if (!((MainActivity) getActivity()).medrecord.getStatus()) binding.editTextTextMultiLineRecord.setEnabled(false);

        binding.doctorPatientMedcardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                builder.setTitle("Увага!");
                builder.setMessage("Ви збрираєтесь закрити період лікування. Після закриття редагування запису буде не можливим!");
                builder.setPositiveButton("Так", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                         ((MainActivity) getActivity()).medrecord.setStatus(false);
                        ((MainActivity) getActivity()).replaceFragmentsToMedrecord();
                        String date = new SimpleDateFormat("dd.MM.yyyy").format(new Date());
                        ((MainActivity) getActivity()).medrecord.setEndDate(date);
                        dialog.cancel();
                    }});
                builder.setNegativeButton("Ні", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialog.cancel();
                    }});

                builder.show();

            }
        });
        binding.doctorPatientMedcardRename.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                builder.setTitle("Змінна назви");
                View viewInflated = LayoutInflater.from(getContext()).inflate(R.layout.fragment_doctor_patients_patient_medcard_dialog, container, false);
                final TextView text = (TextView) viewInflated.findViewById(R.id.patient_medrecord_name_title);
                text.setText("Нова назва: ");
                final EditText title = (EditText) viewInflated.findViewById(R.id.patient_medrecord_title);
                title.setText(record.getTitle());
                builder.setView(viewInflated);
                builder.setPositiveButton("Змінити", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        record.setTitle(title.getText().toString());
                        ((MainActivity) getActivity()).replaceFragmentsToMedrecord();
                        dialog.dismiss();
                    }
                });
                builder.setNegativeButton("Відміна", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                    }
                });
                builder.show();
            }
        });
        binding.doctorPatientMedcardAddSympt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                builder.setTitle("Створення симптому:");
                View viewInflated = LayoutInflater.from(getContext()).inflate(R.layout.fragment_doctor_patients_patient_medcard_dialog, container, false);
                final TextView text = (TextView) viewInflated.findViewById(R.id.patient_medrecord_name_title);
text.setText("Назва симптому");
                final EditText title = (EditText) viewInflated.findViewById(R.id.patient_medrecord_title);
                builder.setView(viewInflated);
                builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String date = new SimpleDateFormat("dd.MM.yyyy").format(new Date());
                        record.addSymptom(title.getText().toString(), date, ((MainActivity) getActivity()).userSurname+" "+((MainActivity) getActivity()).userName +" "+((MainActivity) getActivity()).userMidname);
                        sadapter = new ListViewAdapterSymptom(fragment,lvs, getContext(), record.getSymptoms());
                        lvs.setAdapter(sadapter);
                        setListViewHeightBasedOnChildren(lvs);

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
        binding.doctorPatientMedcardAddDiagnose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                builder.setTitle("Створення діагнозу:");
                View viewInflated = LayoutInflater.from(getContext()).inflate(R.layout.fragment_doctor_patients_patient_medcard_dialog, container, false);
                final TextView text = (TextView) viewInflated.findViewById(R.id.patient_medrecord_name_title);
                text.setText("Назва діагнозу:");
                final EditText title = (EditText) viewInflated.findViewById(R.id.patient_medrecord_title);
                builder.setView(viewInflated);
                builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String date = new SimpleDateFormat("dd.MM.yyyy").format(new Date());
                        record.addDiagnose(title.getText().toString(), date, ((MainActivity) getActivity()).userSurname+" "+((MainActivity) getActivity()).userName +" "+((MainActivity) getActivity()).userMidname);
                        dadapter = new ListViewAdapterDiagnose(fragment, lvd, getContext(), record.getDiagnoses());
                        lvd.setAdapter(dadapter);
                        setListViewHeightBasedOnChildren(lvd);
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
        binding.doctorPatientMedcardAddLiky.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
                builder.setTitle("Створення схеми лікування:");
                View viewInflated = LayoutInflater.from(getContext()).inflate(R.layout.fragment_doctor_patients_patient_medcard_dialog, container, false);
                final TableRow row1 = (TableRow) viewInflated.findViewById(R.id.row_sympt);
                final TableRow row3 = (TableRow) viewInflated.findViewById(R.id.row_likitext);
                final EditText title = (EditText) viewInflated.findViewById(R.id.patient_medrecord_title_liki);

                row1.setVisibility(View.GONE);
                title.setVisibility(View.VISIBLE);
                row3.setVisibility(View.VISIBLE);

                final TextView text = (TextView) viewInflated.findViewById(R.id.patient_medrecord_name_title_liki);
                text.setText("Схема лікування: ");
                title.setInputType(InputType.TYPE_TEXT_FLAG_MULTI_LINE);
                title.setSingleLine(false);  //add this
                title.setLines(4);
                title.setHint("Розпишіть тут схему лікування...");
                title.setMaxLines(5);
                title.setGravity(Gravity.START | Gravity.TOP);
                title.setHorizontalScrollBarEnabled(false); //this
                builder.setView(viewInflated);
                builder.setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        String date = new SimpleDateFormat("dd.MM.yyyy").format(new Date());
                        record.addLiki(title.getText().toString(), date, ((MainActivity) getActivity()).userSurname+" "+((MainActivity) getActivity()).userName +" "+((MainActivity) getActivity()).userMidname);
                        ladapter = new ListViewAdapterLiki(fragment, lvl, getContext(), record.getLiki());
                        lvl.setAdapter(ladapter);
                        setListViewHeightBasedOnChildren(lvl);
                        row1.setVisibility(View.VISIBLE);
                        title.setVisibility(View.GONE);
                        row3.setVisibility(View.GONE);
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
        binding.editTextTextMultiLineRecord.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence cs, int arg1, int arg2, int arg3) {
                // When user changed the Text

                String text = binding.editTextTextMultiLineRecord.getText().toString();
record.setComment(text);
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }

        });
        return root;
    }



    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }


    public static void setListViewHeightBasedOnChildren(ListView listView) {
        ListAdapter listAdapter = listView.getAdapter();
        if (listAdapter == null)
            return;

        int desiredWidth = View.MeasureSpec.makeMeasureSpec(listView.getWidth(), View.MeasureSpec.UNSPECIFIED);
        int totalHeight = 0;
        View view = null;
        for (int i = 0; i < listAdapter.getCount() && i < 6; i++) {
            view = listAdapter.getView(i, view, listView);
            if (i == 0)
                view.setLayoutParams(new ViewGroup.LayoutParams(desiredWidth, ViewGroup.LayoutParams.WRAP_CONTENT));

            view.measure(desiredWidth, View.MeasureSpec.UNSPECIFIED);
            totalHeight += view.getMeasuredHeight();
        }
        ViewGroup.LayoutParams params = listView.getLayoutParams();
        params.height = totalHeight + (listView.getDividerHeight() * (listAdapter.getCount() - 1)+36);
        listView.setLayoutParams(params);
        listView.requestLayout();
    }
}