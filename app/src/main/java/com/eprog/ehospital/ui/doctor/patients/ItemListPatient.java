package com.eprog.ehospital.ui.doctor.patients;

import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientExamination;
import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientPrescription;
import com.eprog.ehospital.ui.doctor.patients.patient.ItemListPatientAnalysis;
import com.eprog.ehospital.ui.patient.doctors.doctor.ItemEvent;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

public class ItemListPatient {


	private String name;
	private String midname;
	private String surname;
	private String department;
	private String phone;
	private String email;
	private Boolean stationary = false;
	private Integer gender;
	private String date;
	String ID;

	private String comment;
	private List<ItemListPatientExamination> Medcard = new ArrayList<>();
	private List<ItemListPatientPrescription> Prescriptions = new ArrayList<>();
	private List<ItemListPatientAnalysis> Analyzes = new ArrayList<>();
	private List<ItemEvent> events = new ArrayList<>();

	public ItemListPatient(Integer ID, String surname, String name, String midname, LocalDate date, String phone, String email, Integer gender) {
		this.name = name;
		this.surname = surname;
		this.midname = midname;
		this.phone = phone;
		this.email = email;
		this.gender = gender;
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy.MM.dd");
		this.date = date.format(formatter);
		Analyzes.add(new ItemListPatientAnalysis("УЗД печінки", "2023.04.11"));
		Analyzes.add(new ItemListPatientAnalysis("Кліничний аналіз крові", "2023.04.11"));
		this.ID="PID000"+ID;
	}

	public String getName() {
		return this.name;
	}
	public String getSurname() {
		return this.surname;
	}
	public String getMidname() {
		return this.midname;
	}
	public String getDepartment() {
		return this.department;
	}
	public String getPhone() {
		return this.phone;
	}
	public String getEmail() {
		return this.email;
	}
	public String getID() {
		return this.ID;
	}

	public Boolean getStationary() {
		return this.stationary;
	}
	public Integer getGender() {
		return this.gender;
	}
	public String getDate() {
		return this.date;
	}
	public void setStationary(Boolean stationary) {
		this.stationary = stationary;
	}
public void addMedrecord(ItemListPatientExamination record){
		Medcard.add(record);
}
	public List<ItemListPatientExamination> getMedrecord() {
		List<ItemListPatientExamination> reverse = new ArrayList<>(Medcard);
		Collections.reverse(reverse);
		return reverse;
	}
	public void setComment (String comment){
		this.comment = comment;
	}
	public String getComment(){
		return comment;
	}

	public List<ItemListPatientPrescription> getPrescriptions() {
		List<ItemListPatientPrescription> reverse = new ArrayList<>(Prescriptions);
		Collections.reverse(reverse);
		return reverse;
	}
	public void addPrescription(ItemListPatientPrescription record){
		Prescriptions.add(record);
	}
	public List<ItemListPatientAnalysis> getAnalyzes() {
		List<ItemListPatientAnalysis> reverse = new ArrayList<>(Analyzes);
		Collections.reverse(reverse);
		return reverse;
	}
	public void addAnalysis (ItemListPatientAnalysis record){
		Analyzes.add(record);
	}

    public void addEvent(ItemEvent event) {
		events.add(event);
    }
	public List<ItemEvent> getEvents() {
		return events;
	}
	public ItemListPatientPrescription activePrescription(String str){
		for (ItemListPatientPrescription pr: Prescriptions) {
			if(pr.getTitle().equals(str) && pr.getStatus().equals("Активний")){
				return pr;
			}
		}
		return null;
	}
	public ItemListPatientPrescription usedPrescription(String str){
		List<ItemListPatientPrescription> reverse = new ArrayList<>(Prescriptions);
		Collections.reverse(reverse);
		for (ItemListPatientPrescription pr: reverse) {
			if(pr.getTitle().equals(str) && pr.getStatus().equals("Використаний")){
				return pr;
			}
		}
		return null;
	}

    public List<ItemEvent> removeEvent(ItemEvent itemEvent) {
		List<ItemEvent> eve = new ArrayList<>();
		for (ItemEvent ev: events) {
			if(ev != itemEvent){
				eve.add(ev);
			}
		}
		events = eve;
		return eve;
    }
}
