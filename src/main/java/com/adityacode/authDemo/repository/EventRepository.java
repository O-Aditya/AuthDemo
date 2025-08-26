package com.adityacode.authDemo.repository;

import com.adityacode.authDemo.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event,Long> {
}
