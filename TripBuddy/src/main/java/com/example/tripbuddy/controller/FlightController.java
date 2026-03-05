package com.example.tripbuddy.controller;
import com.example.tripbuddy.entity.Flight;
import com.example.tripbuddy.model.CreateFlightRequest;
import com.example.tripbuddy.model.SearchFlightRequest;
import com.example.tripbuddy.model.SearchFlightResponse;
import com.example.tripbuddy.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/")
public class FlightController {

    @Autowired
    FlightService flightService;

    @PostMapping("/add-flight")
    public Flight createFlight(@RequestBody CreateFlightRequest createFlightRequest){
        return flightService.createFlight(createFlightRequest);
    }

    @PostMapping("/search-flight")
    public List<SearchFlightResponse> getAllFlight(@RequestBody SearchFlightRequest searchFlightRequest){
        return flightService.getAllFlight(searchFlightRequest);
    }


}
