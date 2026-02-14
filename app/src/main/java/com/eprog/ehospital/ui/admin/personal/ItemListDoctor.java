package com.eprog.ehospital.ui.admin.personal;

import android.graphics.Color;

import androidx.core.content.ContextCompat;

import com.eprog.ehospital.R;
import com.eprog.ehospital.ui.patient.doctors.doctor.ItemEvent;
import com.guojunustb.library.WeekViewEvent;

import org.joda.time.LocalDate;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ItemListDoctor {
	private Integer spec;
	private String name;
	private String midname;
	private String surname;
	private String specialty;
	private String department;
	private String phone;
	private String email;
	private String accreditation;
	private Integer gender;
	private Integer eventsSize=0;
private Map<LocalDate, List<ItemEvent>> events = new HashMap<>();
	private boolean color = true;
	public ItemListDoctor(Integer spec, String surname, String name, String midname, String specialty, String department, String phone, String email, String accreditation, Integer gender) {
		this.spec = spec;
		this.name = name;
		this.surname = surname;
		this.midname = midname;
		this.specialty = specialty;
		this.department = department;
		this.phone = phone;
		this.email = email;
		this.accreditation = accreditation;
		this.gender = gender;
	}

	public Integer getSpec() {
		return this.spec;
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
	public String getSpecialty() {
		return this.specialty;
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
	public String getAccreditation() {
		return this.accreditation;
	}
	public Integer getGender() {
		return this.gender;
	}

	public Boolean getColorImage() {
		return this.color;
	}
	public void setColorImage(boolean color) {
		this.color = color;
	}

	/*public List<ItemEvent> getMonthEvents(LocalDate date) {
		List<ItemEvent> event = new ArrayList<>();

		for (int i =0; i < 30; i++) {
			if (!events.containsKey(date)) events.put(date, getWeekEvent(date));
			event.addAll(events.get(date));
			date = date.plusDays(1);

		}
		return event;
	}*/
	public List<ItemEvent> getListEvents(LocalDate date) {
		if(!events.containsKey(date)) events.put(date, getWeekEvent(date));
		return events.get(date);
	}

	private  List<ItemEvent> getWeekEvent(LocalDate date){
		List<ItemEvent> events = new ArrayList<>();
				Calendar startTime;
				Calendar endTime;
				WeekViewEvent event;

					switch (date.getDayOfWeek()){
						case 1:{
							for(int i = 9; i < 14; i++){
								events.add(new ItemEvent(this,events.size(),date, i, 0));
								events.add(new ItemEvent(this,events.size(),date, i, 30));
							}
							break;
						}
						case 2:
						case 4:
						case 6:
						case 7:
						{
								events.add(new ItemEvent(this,events.size(),date));
							break;
						}
						case 3:{
							for(int i = 10; i < 13; i++){
								events.add(new ItemEvent(this,events.size(),date, i, 0));
								events.add(new ItemEvent(this,events.size(),date, i, 30));
							}
							break;
						}
						case 5:{
							for(int i = 10; i < 15; i++){
								events.add(new ItemEvent(this,events.size(),date, i, 0));
								events.add(new ItemEvent(this,events.size(),date, i, 30));
							}
							break;
						}
					}
		return  events;
	}
}
