package com.adityacode.authDemo.service;


import com.adityacode.authDemo.dto.EventResponseDto;
import com.adityacode.authDemo.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }


}
