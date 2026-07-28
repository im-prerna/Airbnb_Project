package com.prerna.airbnb.repository;


import com.prerna.airbnb.entity.Guest;
import com.prerna.airbnb.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GuestRepository extends JpaRepository<Guest, Long> {
    List<Guest> findByUser(User user);
}