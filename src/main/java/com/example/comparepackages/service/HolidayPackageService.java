package com.example.comparepackages.service;
import java.util.*;

import com.example.comparepackages.entity.HolidayPackage;
import com.example.comparepackages.exception.ResourceNotFoundException;
import com.example.comparepackages.repository.HolidayPackageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class HolidayPackageService {

    @Autowired
    private HolidayPackageRepository repository;

    // Add a package
    public HolidayPackage addPackage(HolidayPackage holidayPackage) {
        return repository.save(holidayPackage);
    }

    // Compare two packages
    public Map<String, Map<String, Object>> comparePackages(Long id1, Long id2) {
        HolidayPackage pkg1 = repository.findById(id1)
                .orElseThrow(() -> new ResourceNotFoundException("Package not found with id " + id1));
        HolidayPackage pkg2 = repository.findById(id2)
                .orElseThrow(() -> new ResourceNotFoundException("Package not found with id " + id2));

        Map<String, Map<String, Object>> comparison = new HashMap<>();

        // Price comparison (lower price wins)
        Map<String, Object> priceMap = new HashMap<>();
        priceMap.put("package1Name", pkg1.getPackageName());
        priceMap.put("package1Value", pkg1.getPrice());
        priceMap.put("package2Name", pkg2.getPackageName());
        priceMap.put("package2Value", pkg2.getPrice());
        priceMap.put("Result", pkg1.getPrice() < pkg2.getPrice() ? pkg1.getPackageName() : pkg2.getPackageName());
        comparison.put("Price", priceMap);

        // Duration comparison (longer duration wins)
        Map<String, Object> durationMap = new HashMap<>();
        durationMap.put("package1Name", pkg1.getPackageName());
        durationMap.put("package1Value", pkg1.getDuration());
        durationMap.put("package2Name", pkg2.getPackageName());
        durationMap.put("package2Value", pkg2.getDuration());
        durationMap.put("Result", pkg1.getDuration() > pkg2.getDuration() ? pkg1.getPackageName() : pkg2.getPackageName());
        comparison.put("Duration", durationMap);

        // Rating comparison (higher rating wins)
        Map<String, Object> ratingMap = new HashMap<>();
        ratingMap.put("package1Name", pkg1.getPackageName());
        ratingMap.put("package1Value", pkg1.getRating());
        ratingMap.put("package2Name", pkg2.getPackageName());
        ratingMap.put("package2Value", pkg2.getRating());
        ratingMap.put("Result", pkg1.getRating() > pkg2.getRating() ? pkg1.getPackageName() : pkg2.getPackageName());
        comparison.put("Rating", ratingMap);

        return comparison;
    }

	public  List<HolidayPackage> getAllPackages() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}
}