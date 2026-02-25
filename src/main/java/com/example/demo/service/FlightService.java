package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import com.example.demo.entity.Flight;

public interface FlightService {

	List<Flight> findByFlights(String from, String to, LocalDate travelDate, int passengers);

	

}
