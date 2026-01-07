package com.example.comparepackages.repository;

import com.example.comparepackages.entity.HolidayPackage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HolidayPackageRepository extends JpaRepository<HolidayPackage, Long> {
}