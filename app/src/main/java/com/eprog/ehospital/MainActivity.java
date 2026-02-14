package com.eprog.ehospital;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.eprog.ehospital.databinding.ActivityMainBinding;
import com.eprog.ehospital.ui.admin.analitycs.AnalitycsFragment;
import com.eprog.ehospital.ui.admin.personal.ItemListDoctor;
import com.eprog.ehospital.ui.admin.personal.PersonalFragment;
import com.eprog.ehospital.ui.admin.timetable.TimetableFragment;
import com.eprog.ehospital.ui.chat.ChatFragment;
import com.eprog.ehospital.ui.doctor.calendar.CalendarFragment;
import com.eprog.ehospital.ui.doctor.operations.OperationsFragment;
import com.eprog.ehospital.ui.doctor.patients.ItemListPatient;
import com.eprog.ehospital.ui.doctor.patients.PatientsFragment;
import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientExamination;
import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientPrescription;
import com.eprog.ehospital.ui.doctor.patients.patient.PatientFragment;
import com.eprog.ehospital.ui.doctor.patients.patient.medcard.MedrecordFragment;
import com.eprog.ehospital.ui.doctor.stationar.StationarFragment;
import com.eprog.ehospital.ui.home.HomeFragment;
import com.eprog.ehospital.ui.patient.doctors.DoctorsFragment;
import com.eprog.ehospital.ui.patient.doctors.doctor.DoctorFragment;
import com.eprog.ehospital.ui.patient.medcard.MedcardFragment;
import com.google.android.material.navigation.NavigationView;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

public class MainActivity extends AppCompatActivity {

    public ActivityMainBinding binding;
    public ItemListPatient patient;
    public ItemListPatientExamination medrecord;
    public ArrayList<ItemListPatient> patients = new ArrayList<>();
    public ArrayList<ItemListDoctor> doctors = new ArrayList<>();
    public ItemListDoctor doctor;
    public String userName;
    public String userSurname;
    public String userMidname;
    public String help = "file:///android_asset/index.htm";
    public String textt;
    String user;
    private AppBarConfiguration mAppBarConfiguration;
    private final String tt =
            "Ласкаво просимо до програми керування лікарнею!\n" +
                    "\n" +
                    "Наша програма розроблена з метою полегшити роботу медичного персоналу та забезпечити максимальний комфорт для пацієнтів. З її допомогою ви зможете ефективно керувати роботою лікарні, зменшити час, що витрачається на паперову роботу, та зосередитися на наданні кваліфікованої медичної допомоги.\n" +
                    "\n" +
                    "Наша програма надає можливість створювати електронні медичні записи пацієнтів, вести їх моніторинг та аналізувати результати лікування. Також вона дозволяє планувати роботу медичного персоналу.\n" +
                    "\n" +
                    "Ми впевнені, що наша програма стане незамінним інструментом для лікарень та медичних центрів, що прагнуть покращити якість надання медичних послуг та оптимізувати свою роботу.\n" +
                    "\n" +
                    "З повагою,\n" +
                    "Команда додатку eHospital.";
    private final String t = "Ласкаво просимо до програми керування лікарнею!\n" +
            "\n" +
            "Наша програма розроблена з метою забезпечити максимальний комфорт та якість обслуговування для пацієнтів. З її допомогою ви зможете легко та швидко записатися на прийом до лікаря, перевірити результати своїх аналізів та моніторингу здоров'я.\n" +
            "\n" +
            "Наша програма також дозволяє отримати доступ до медичної інформації про ваше лікування та призначення, яку можна переглянути в будь-який зручний для вас момент.\n" +
            "\n" +
            "Ми впевнені, що наша програма стане незамінним інструментом для тих, хто прагне зберігати своє здоров'я та контролювати лікування. Завдяки нашій програмі ви зможете отримувати якісну та своєчасну медичну допомогу без зайвих зусиль та витрат часу.\n" +
            "\n" +
            "З повагою,\n" +
            "Команда додатку eHospital.";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getIntent().getExtras();
        user = arguments.get("user").toString();

        switch (user) {
            case "admin":
            case "doctor": {
                textt = tt;
                break;
            }
            case "patient": {
                textt = t;
                break;
            }
        }
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setSupportActionBar(binding.appBarMain.toolbar);
        DrawerLayout drawer = binding.drawerLayout;
        NavigationView navigationView = binding.navView;
        String date = new SimpleDateFormat("dd.MM.yyyy").format(new Date());

        ItemListPatient wp = new ItemListPatient(patients.size() + 1, "Мельниченко", "Руслан", "Петрович", LocalDate.of(1993, 2, 1), "+380938182558", "patient@mail.com", 0);
        wp.addPrescription(new ItemListPatientPrescription("Направлення до лікаря Кардіолог", "2023.04.15", "Крамарчук Ярослав Ілліч"));
        ItemListPatientExamination rec = new ItemListPatientExamination(wp, "Біль у грудях", "25.04.2023", "Крамарчук Ярослав Ілліч");
        rec.addSymptom("Дискомфорт за грудиною, відчуття серцебиття", "25.04.2023", "Крамарчук Ярослав Ілліч");
        rec.addDiagnose("Тахікардія", "25.04.2023", "Крамарчук Ярослав Ілліч");
        rec.addLiki("Аритміл - 1 таблетка 3 рази на добу 2 місяці", "25.04.2023", "Крамарчук Ярослав Ілліч");
        wp.addMedrecord(rec);
        patients.add(wp);
        wp = new ItemListPatient(patients.size() + 1, "Дмитренко", "Марина", "Тарасівна", LocalDate.of(2000, 2, 14), "+380938182558", "patient@mail.com", 1);
        ItemListPatientExamination record = new ItemListPatientExamination(wp, "Госпіталізація", date, "Крамарчук Ярослав Ілліч");
        record.activeStationar("Кардіологічне відділення (25)", 1);
        wp.addMedrecord(record);
        patients.add(wp);
        wp = new ItemListPatient(patients.size() + 1, "Антоненко", "Денис", "Євгенійович", LocalDate.of(1995, 7, 23), "+380938182558", "patient@mail.com", 0);
        record = new ItemListPatientExamination(wp, "Госпіталізація", date, "Таращук Надія Яківна");
        record.activeStationar("Відділення хірургії (16)", 1);
        wp.addMedrecord(record);
        patients.add(wp);

        ItemListDoctor wpd = new ItemListDoctor(0, "Крамарчук", "Ярослав", "Ілліч", "Кардіолог", "Відділення кардіології", "+380938182558", "doctor@mail.com", "Лікар першої категорії", 0);
        doctors.add(wpd);
        wpd = new ItemListDoctor(0, "Таращук", "Надія", "Яківна", "Хірург", "Відділення хірургії", "+380938182558", "doctor@mail.com", "Лікар вищої категорії", 1);
        doctors.add(wpd);
        wpd = new ItemListDoctor(1, "Антоненко", "Данил", "Васильович", "Середній медичний персонал", "Відділення кардіології", "+380938182558", "nurse@mail.com", "Медбрат вищої категорії", 0);
        doctors.add(wpd);
        wpd = new ItemListDoctor(1, "Васильчук", "Валерія", "Назарівна", "Середній медичний персонал", "Відділення хірургії", "+380938182558", "nurse@mail.com", "Медсестра другої категорії", 1);
        doctors.add(wpd);


        switch (user) {
            case "admin":
                mAppBarConfiguration = new AppBarConfiguration.Builder(R.id.nav_home,
                        R.id.nav_admin_personal, R.id.nav_admin_timetable, R.id.nav_admin_analitycs, R.id.nav_help)
                        .setOpenableLayout(drawer)
                        .build();
                TextView text = navigationView.getHeaderView(0).findViewById(R.id.user_name);
                text.setText("Адмін");
                text = navigationView.getHeaderView(0).findViewById(R.id.user_email);
                text.setText("admin@mail.com");
                MenuItem Item = navigationView.getMenu().findItem(R.id.nav_doctor_calendar);
                Item.setVisible(false);
                Item = navigationView.getMenu().findItem(R.id.nav_doctor_patients);
                Item.setVisible(false);
                Item = navigationView.getMenu().findItem(R.id.nav_doctor_stationar);
                Item.setVisible(false);
                Item = navigationView.getMenu().findItem(R.id.nav_patient_medcard);
                Item.setVisible(false);
                Item = navigationView.getMenu().findItem(R.id.nav_patient_doctors);
                Item.setVisible(false);
                Item = navigationView.getMenu().findItem(R.id.nav_patient_calendar);
                Item.setVisible(false);
                Item = navigationView.getMenu().findItem(R.id.nav_doctor_operations);
                Item.setVisible(false);
                Item = navigationView.getMenu().findItem(R.id.nav_chat);
                Item.setVisible(false);

                break;
            case "doctor":
                textt = tt;
                mAppBarConfiguration = new AppBarConfiguration.Builder(R.id.nav_home, R.id.nav_doctor_calendar, R.id.nav_doctor_patients, R.id.nav_doctor_stationar, R.id.nav_doctor_operations, R.id.nav_chat, R.id.nav_help)
                        .setOpenableLayout(drawer)
                        .build();
                Item = navigationView.getMenu().findItem(R.id.nav_admin_analitycs);
                Item.setVisible(false);
                Item = navigationView.getMenu().findItem(R.id.nav_admin_personal);
                Item.setVisible(false);
                Item = navigationView.getMenu().findItem(R.id.nav_admin_timetable);
                Item.setVisible(false);
                Item = navigationView.getMenu().findItem(R.id.nav_patient_medcard);
                Item.setVisible(false);
                Item = navigationView.getMenu().findItem(R.id.nav_patient_doctors);
                Item.setVisible(false);
                Item = navigationView.getMenu().findItem(R.id.nav_patient_calendar);
                Item.setVisible(false);
                doctor = doctors.get(0);
                text = navigationView.getHeaderView(0).findViewById(R.id.user_name);
                userName = doctor.getName();
                userSurname = doctor.getSurname();
                userMidname = doctor.getMidname();
                text.setText(userSurname + " " + userName + " " + userMidname);
                text = navigationView.getHeaderView(0).findViewById(R.id.user_email);
                text.setText("doctor@mail.com");

                break;
            case "patient":
                textt = t;
                mAppBarConfiguration = new AppBarConfiguration.Builder(R.id.nav_home, R.id.nav_patient_medcard, R.id.nav_patient_doctors, R.id.nav_patient_calendar, R.id.nav_chat, R.id.nav_help)
                        .setOpenableLayout(drawer)
                        .build();
                Item = navigationView.getMenu().findItem(R.id.nav_admin_analitycs);
                Item.setVisible(false);
                Item = navigationView.getMenu().findItem(R.id.nav_admin_personal);
                Item.setVisible(false);
                Item = navigationView.getMenu().findItem(R.id.nav_admin_timetable);
                Item.setVisible(false);
                Item = navigationView.getMenu().findItem(R.id.nav_doctor_calendar);
                Item.setVisible(false);
                Item = navigationView.getMenu().findItem(R.id.nav_doctor_patients);
                Item.setVisible(false);
                Item = navigationView.getMenu().findItem(R.id.nav_doctor_stationar);
                Item.setVisible(false);
                Item = navigationView.getMenu().findItem(R.id.nav_doctor_operations);
                Item.setVisible(false);
                patient = patients.get(0);
                text = navigationView.getHeaderView(0).findViewById(R.id.user_name);
                userName = patient.getName();
                userSurname = patient.getSurname();
                userMidname = patient.getMidname();
                text.setText(userSurname + " " + userName + " " + userMidname);
                text = navigationView.getHeaderView(0).findViewById(R.id.user_email);
                text.setText("patient@mail.com");
                break;
        }
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        NavigationUI.setupActionBarWithNavController(this, navController, mAppBarConfiguration);
        NavigationUI.setupWithNavController(navigationView, navController);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        return NavigationUI.navigateUp(navController, mAppBarConfiguration)
                || super.onSupportNavigateUp();
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.mybutton) {
            helpManager(user);
        }

        return super.onOptionsItemSelected(item);
    }

    public void replaceFragments() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        navController.navigate(R.id.nav_doctor_patient);
    }

    public void replaceFragmentsToMedrecord() {

        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        navController.navigate(R.id.nav_doctor_patient_medrecord);
    }

    public void replaceFragmentsToDoctor() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        navController.navigate(R.id.nav_patient_doctor);
    }

    public void helpManager(String user) {
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment_content_main);
        Fragment f = navHostFragment.getChildFragmentManager().getFragments().get(0);
        switch (user) {
            case "admin": {
                if (f instanceof PersonalFragment) {
                    help = "file:///android_asset/Administrator/Personal/personal.htm";
                } else if (f instanceof TimetableFragment) {
                    help = "file:///android_asset/Administrator/timetable.htm";
                } else if (f instanceof AnalitycsFragment) {
                    help = "file:///android_asset/Administrator/analitycs.htm";
                } else {
                    help = "file:///android_asset/Administrator/about.htm";
                }
                break;
            }
            case "doctor": {
                if (f instanceof CalendarFragment) {
                    help = "file:///android_asset/Doctor/Calendar/calendar.htm";
                } else if (f instanceof PatientsFragment) {
                    help = "file:///android_asset/Doctor/Patients.htm";
                } else if (f instanceof MedrecordFragment) {
                    help = "file:///android_asset/Doctor/MedRecord.htm";
                } else if (f instanceof OperationsFragment) {
                    help = "file:///android_asset/Doctor/Operations.htm";
                } else if (f instanceof ChatFragment) {
                    help = "file:///android_asset/Doctor/chat.htm";
                } else if (f instanceof StationarFragment) {
                    help = "file:///android_asset/Doctor/Stationar.htm";
                } else if (f instanceof PatientFragment) {
                    help = "file:///android_asset/Doctor/Patient/Patient.htm";
                } else {
                    help = "file:///android_asset/Doctor/About.htm";
                }
                break;
            }
            case "patient": {
                if (f instanceof com.eprog.ehospital.ui.patient.calendar.CalendarFragment) {
                    help = "file:///android_asset/Patient/personal.htm";
                } else if (f instanceof ChatFragment) {
                    help = "file:///android_asset/Patient/chat.htm";
                } else if (f instanceof DoctorFragment) {
                    help = "file:///android_asset/Patient/Doctor.htm";
                } else if (f instanceof DoctorsFragment) {
                    help = "file:///android_asset/Patient/Doctors.htm";
                } else if (f instanceof MedcardFragment) {
                    help = "file:///android_asset/Patient/MedCard.htm";
                } else if (f instanceof MedrecordFragment) {
                    help = "file:///android_asset/Patient/MedRecord.htm";
                } else if (f instanceof CalendarFragment) {
                    help = "file:///android_asset/Patient/MyTickets.htm";
                } else {
                    help = "file:///android_asset/Patient/About.htm";
                }
                break;
            }
            default:
                help = "file:///android_asset/index.htm";

        }
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        navController.navigate(R.id.nav_help_adaptive);
    }

    public void replaceFragmentToHelp() {
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_content_main);
        navController.navigate(R.id.nav_help_adaptive);
    }

    @Override
    public void onBackPressed() {
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment_content_main);
        Fragment f = navHostFragment.getChildFragmentManager().getFragments().get(0);
        if (f instanceof HomeFragment) {
            new AlertDialog.Builder(this)
                    .setTitle("Дійсно вийти?")
                    .setMessage("Ви впевнені що хочете вийти?")
                    .setNegativeButton(android.R.string.no, null)
                    .setPositiveButton(android.R.string.yes, new DialogInterface.OnClickListener() {

                        public void onClick(DialogInterface arg0, int arg1) {
                            finishAffinity();
                        }
                    }).create().show();
        } else super.onBackPressed();

    }

    enum User {

        ADMIN,
        DOCTOR,
        PATIENT
    }
}
