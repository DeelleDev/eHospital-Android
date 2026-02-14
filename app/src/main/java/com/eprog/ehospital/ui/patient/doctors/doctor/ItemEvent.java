package com.eprog.ehospital.ui.patient.doctors.doctor;

import android.graphics.Color;

import com.eprog.ehospital.ui.admin.personal.ItemListDoctor;
import com.eprog.ehospital.ui.doctor.patients.ItemListPatient;
import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientPrescription;
import com.guojunustb.library.WeekViewEvent;

import org.joda.time.LocalDate;

import java.util.Calendar;

public class ItemEvent {
    private WeekViewEvent event;
    Calendar startTime;
    private ItemListPatient patient = null;
    private ItemListDoctor doctor;
    private ItemListPatientPrescription prescription;
    Integer status=-5;
    Calendar endTime;
    public ItemEvent (ItemListDoctor doctor, Integer ID, LocalDate date, Integer Hours, Integer Minute){
        startTime = Calendar.getInstance();
        startTime.set(Calendar.DAY_OF_MONTH, date.getDayOfMonth());
        startTime.set(Calendar.HOUR_OF_DAY, Hours);
        startTime.set(Calendar.MINUTE, Minute);
        startTime.set(Calendar.MONTH, date.getMonthOfYear());
        startTime.set(Calendar.YEAR, date.getYear());
        endTime = (Calendar) startTime.clone();
        endTime.add(Calendar.MINUTE, 30);
        event = new WeekViewEvent(ID,"Вільний час " + getTitle(), startTime, endTime);
        event.setColor(Color.parseColor("#59dbe0"));
        this.doctor = doctor;
        status = 0;
        updateStatus();
    }

    public ItemEvent (ItemListDoctor doctor,Integer ID, LocalDate date){
        startTime = Calendar.getInstance();
        startTime.set(Calendar.DAY_OF_MONTH, date.getDayOfMonth());
        startTime.set(Calendar.HOUR_OF_DAY, 0);
        startTime.set(Calendar.MINUTE, 0);
        startTime.set(Calendar.MONTH, date.getMonthOfYear());
        startTime.set(Calendar.YEAR, date.getYear());
        endTime = (Calendar) startTime.clone();
        endTime.add(Calendar.HOUR_OF_DAY, 24);
        event = new WeekViewEvent(ID,"Неприйомний день", startTime, endTime);
        event.setColor(Color.parseColor("#787F80"));
        this.doctor = doctor;
        status = -1;
    }
public WeekViewEvent getEvent(){
    updateStatus();
        return event;
    }
    public ItemListPatient getPatient(){         updateStatus(); return patient;}
    public ItemListDoctor getDoctor(){        updateStatus(); return doctor;}
    public void setPatient(ItemListPatient patient){
        this.patient = patient;
        updateStatus();
    }

    public String getEventTitle() {
    updateStatus();
        return String.format("%02d:%02d", startTime.get(Calendar.HOUR_OF_DAY), startTime.get(Calendar.MINUTE));
    }
    private String getTitle(){
        return String.format("%02d:%02d", startTime.get(Calendar.HOUR_OF_DAY), startTime.get(Calendar.MINUTE));
    }
    public void updateStatus() {
        Calendar time = Calendar.getInstance();
        time.add(Calendar.MONTH, 1);
        if (status == -1) return;
        if (patient == null && startTime.before(time)){
            status = -1;
            event.setName("Вільний час " + getTitle());
            event.setColor(Color.parseColor("#787F80"));
        }else if(patient == null){
            status = 0;
            event.setName("Вільний час " + getTitle());
            event.setColor(Color.parseColor("#59dbe0"));
        } else {
            if (endTime.before(time) && status != 2) {
                status = 3;
                event.setName("Запис на прийом " + patient.getSurname() + " " + patient.getName() + " " + patient.getMidname());
                event.setColor(Color.parseColor("#f57f68"));
            }
            if (status != 3 && status != 2) {
                event.setName("Запис на прийом " + patient.getSurname() + " " + patient.getName() + " " + patient.getMidname());
                status = 1;
                event.setColor(Color.parseColor("#f8b552"));
            }

        }

    }
    public String getStatus() {
switch (status) {
    default:
    case -1: return "Помилка";
    case 0: return "Вільний";
   case 1: return "Запланований";
    case 2: return "Завершений";
    case 3: return "Не відбувся";
    }
    }
    public void setStatus(){
        if (status != 2) {
            status = 2;
            event.setName("Запис на прийом " + patient.getSurname() + " " + patient.getName() + " " + patient.getMidname());
            event.setColor(Color.parseColor("#87d288"));
        } else {
            status = 3;
            event.setName("Запис на прийом " + patient.getSurname() + " " + patient.getName() + " " + patient.getMidname());
            event.setColor(Color.parseColor("#f57f68"));
        }
    }

    public void setPrescription(ItemListPatientPrescription prescription) {
        this.prescription = prescription;
        }
    public ItemListPatientPrescription getPrescription() {
        return prescription;
    }
}
