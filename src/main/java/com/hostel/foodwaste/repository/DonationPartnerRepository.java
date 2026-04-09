package com.hostel.foodwaste.repository;

import com.hostel.foodwaste.model.DonationPartner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DonationPartnerRepository extends JpaRepository<DonationPartner, Long> {
}
