package com.hostel.foodwaste.repository;

import com.hostel.foodwaste.model.Hostel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HostelRepository extends JpaRepository<Hostel, Long> {
}
