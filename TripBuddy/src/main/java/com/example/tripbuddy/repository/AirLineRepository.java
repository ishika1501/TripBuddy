package com.example.tripbuddy.repository;

import com.example.tripbuddy.entity.Airline;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AirLineRepository extends MongoRepository<Airline,String> {

    Airline findByAirLineName(String airLineName);

}
