package com.example.comparepackages.controller;

import com.example.comparepackages.entity.HolidayPackage;
import com.example.comparepackages.service.HolidayPackageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/packages")
public class PackageCompareController {

    @Autowired
    private HolidayPackageService service;

    // Add a package
    @PostMapping("/add")
    public ResponseEntity<HolidayPackage> addPackage(@RequestBody HolidayPackage holidayPackage) {
        return ResponseEntity.ok(service.addPackage(holidayPackage));
    }

    // Compare two packages
    @GetMapping("/compare")
    public ResponseEntity<Map<String, Map<String, Object>>> comparePackages(
            @RequestParam Long id1,
            @RequestParam Long id2) {
        return ResponseEntity.ok(service.comparePackages(id1, id2));
    }
    
//    @GetMapping("/all")
//    public List<HolidayPackage> getAllPackages()
//    {
//    	return HolidayPackageService.getAllPackages();
//    }
}




