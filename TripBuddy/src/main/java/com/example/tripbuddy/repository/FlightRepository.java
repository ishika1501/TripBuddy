package com.example.tripbuddy.repository;


import com.example.tripbuddy.entity.Flight;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FlightRepository extends MongoRepository<Flight , Integer> {
    List<Flight> findByFlightIdIn(List<String> flightIds);
    Flight findByFlightId(String flightId);
}
