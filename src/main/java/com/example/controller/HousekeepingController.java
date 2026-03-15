package com.example.controller;

import com.example.dto.hk.request.*;
import com.example.dto.hk.response.*;
import com.example.service.hk.HousekeepingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hk/api")
@CrossOrigin(origins = "*")
public class HousekeepingController {

    private final HousekeepingService service;

    public HousekeepingController(HousekeepingService service) {
        this.service = service;
    }

    // ── Staff ─────────────────────────────────────────────────────────────────

    @GetMapping("/staff")
    public ResponseEntity<List<StaffResponse>> getAllStaff() {
        return ResponseEntity.ok(service.getAllStaff());
    }

    @GetMapping("/staff/{id}")
    public ResponseEntity<StaffResponse> getStaffById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getStaffById(id));
    }

    @GetMapping("/staff/hotel/{hotelId}")
    public ResponseEntity<List<StaffResponse>> getStaffByHotel(@PathVariable Long hotelId) {
        return ResponseEntity.ok(service.getStaffByHotel(hotelId));
    }

    @GetMapping("/staff/status/{status}")
    public ResponseEntity<List<StaffResponse>> getStaffByStatus(@PathVariable String status) {
        return ResponseEntity.ok(service.getStaffByStatus(status));
    }

    @PostMapping("/staff")
    public ResponseEntity<StaffResponse> createStaff(@Valid @RequestBody StaffRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createStaff(request));
    }

    @PutMapping("/staff/{id}")
    public ResponseEntity<StaffResponse> updateStaff(
            @PathVariable Long id,
            @Valid @RequestBody StaffRequest request) {
        return ResponseEntity.ok(service.updateStaff(id, request));
    }

    @DeleteMapping("/staff/{id}")
    public ResponseEntity<Void> deleteStaff(@PathVariable Long id) {
        service.deleteStaff(id);
        return ResponseEntity.noContent().build();
    }

    // ── Zones ─────────────────────────────────────────────────────────────────

    @GetMapping("/zones")
    public ResponseEntity<List<ZoneResponse>> getAllZones() {
        return ResponseEntity.ok(service.getAllZones());
    }

    @GetMapping("/zones/{id}")
    public ResponseEntity<ZoneResponse> getZoneById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getZoneById(id));
    }

    @GetMapping("/zones/hotel/{hotelId}")
    public ResponseEntity<List<ZoneResponse>> getZonesByHotel(@PathVariable Long hotelId) {
        return ResponseEntity.ok(service.getZonesByHotel(hotelId));
    }

    @PostMapping("/zones")
    public ResponseEntity<ZoneResponse> createZone(@Valid @RequestBody ZoneRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createZone(request));
    }

    @PutMapping("/zones/{id}")
    public ResponseEntity<ZoneResponse> updateZone(
            @PathVariable Long id,
            @Valid @RequestBody ZoneRequest request) {
        return ResponseEntity.ok(service.updateZone(id, request));
    }

    @DeleteMapping("/zones/{id}")
    public ResponseEntity<Void> deleteZone(@PathVariable Long id) {
        service.deleteZone(id);
        return ResponseEntity.noContent().build();
    }

    // ── Staff Zones ───────────────────────────────────────────────────────────

    @GetMapping("/staff-zones")
    public ResponseEntity<List<StaffZoneResponse>> getAllStaffZones() {
        return ResponseEntity.ok(service.getAllStaffZones());
    }

    @GetMapping("/staff-zones/{id}")
    public ResponseEntity<StaffZoneResponse> getStaffZoneById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getStaffZoneById(id));
    }

    @GetMapping("/staff-zones/staff/{staffId}")
    public ResponseEntity<List<StaffZoneResponse>> getStaffZonesByStaff(@PathVariable Long staffId) {
        return ResponseEntity.ok(service.getStaffZonesByStaff(staffId));
    }

    @GetMapping("/staff-zones/zone/{zoneId}")
    public ResponseEntity<List<StaffZoneResponse>> getStaffZonesByZone(@PathVariable Long zoneId) {
        return ResponseEntity.ok(service.getStaffZonesByZone(zoneId));
    }

    @PostMapping("/staff-zones")
    public ResponseEntity<StaffZoneResponse> createStaffZone(@Valid @RequestBody StaffZoneRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createStaffZone(request));
    }

    @PutMapping("/staff-zones/{id}")
    public ResponseEntity<StaffZoneResponse> updateStaffZone(
            @PathVariable Long id, @Valid @RequestBody StaffZoneRequest request) {
        return ResponseEntity.ok(service.updateStaffZone(id, request));
    }

    @DeleteMapping("/staff-zones/{id}")
    public ResponseEntity<Void> deleteStaffZone(@PathVariable Long id) {
        service.deleteStaffZone(id);
        return ResponseEntity.noContent().build();
    }

    // ── Staff Shifts ──────────────────────────────────────────────────────────

    @GetMapping("/staff-shifts")
    public ResponseEntity<List<ShiftResponse>> getAllShifts() {
        return ResponseEntity.ok(service.getAllShifts());
    }

    @GetMapping("/staff-shifts/{id}")
    public ResponseEntity<ShiftResponse> getShiftById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getShiftById(id));
    }

    @GetMapping("/staff-shifts/staff/{staffId}")
    public ResponseEntity<List<ShiftResponse>> getShiftsByStaff(@PathVariable Long staffId) {
        return ResponseEntity.ok(service.getShiftsByStaff(staffId));
    }

    @PostMapping("/staff-shifts")
    public ResponseEntity<ShiftResponse> createShift(@Valid @RequestBody ShiftRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createShift(request));
    }

    @PutMapping("/staff-shifts/{id}")
    public ResponseEntity<ShiftResponse> updateShift(
            @PathVariable Long id, @Valid @RequestBody ShiftRequest request) {
        return ResponseEntity.ok(service.updateShift(id, request));
    }

    @DeleteMapping("/staff-shifts/{id}")
    public ResponseEntity<Void> deleteShift(@PathVariable Long id) {
        service.deleteShift(id);
        return ResponseEntity.noContent().build();
    }

    // ── Staff Skills ──────────────────────────────────────────────────────────

    @GetMapping("/staff-skills")
    public ResponseEntity<List<SkillResponse>> getAllSkills() {
        return ResponseEntity.ok(service.getAllSkills());
    }

    @GetMapping("/staff-skills/{id}")
    public ResponseEntity<SkillResponse> getSkillById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getSkillById(id));
    }

    @GetMapping("/staff-skills/staff/{staffId}")
    public ResponseEntity<List<SkillResponse>> getSkillsByStaff(@PathVariable Long staffId) {
        return ResponseEntity.ok(service.getSkillsByStaff(staffId));
    }

    @PostMapping("/staff-skills")
    public ResponseEntity<SkillResponse> createSkill(@Valid @RequestBody SkillRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createSkill(request));
    }

    @PutMapping("/staff-skills/{id}")
    public ResponseEntity<SkillResponse> updateSkill(
            @PathVariable Long id, @Valid @RequestBody SkillRequest request) {
        return ResponseEntity.ok(service.updateSkill(id, request));
    }

    @DeleteMapping("/staff-skills/{id}")
    public ResponseEntity<Void> deleteSkill(@PathVariable Long id) {
        service.deleteSkill(id);
        return ResponseEntity.noContent().build();
    }

    // ── Staff Productivity ────────────────────────────────────────────────────

    @GetMapping("/staff-productivity")
    public ResponseEntity<List<ProductivityResponse>> getAllProductivity() {
        return ResponseEntity.ok(service.getAllProductivity());
    }

    @GetMapping("/staff-productivity/{id}")
    public ResponseEntity<ProductivityResponse> getProductivityById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getProductivityById(id));
    }

    @GetMapping("/staff-productivity/staff/{staffId}")
    public ResponseEntity<List<ProductivityResponse>> getProductivityByStaff(@PathVariable Long staffId) {
        return ResponseEntity.ok(service.getProductivityByStaff(staffId));
    }

    @PostMapping("/staff-productivity")
    public ResponseEntity<ProductivityResponse> createProductivity(
            @Valid @RequestBody ProductivityRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createProductivity(request));
    }

    @PutMapping("/staff-productivity/{id}")
    public ResponseEntity<ProductivityResponse> updateProductivity(
            @PathVariable Long id, @Valid @RequestBody ProductivityRequest request) {
        return ResponseEntity.ok(service.updateProductivity(id, request));
    }

    @DeleteMapping("/staff-productivity/{id}")
    public ResponseEntity<Void> deleteProductivity(@PathVariable Long id) {
        service.deleteProductivity(id);
        return ResponseEntity.noContent().build();
    }

    // ── Staff Devices ─────────────────────────────────────────────────────────

    @GetMapping("/staff-devices")
    public ResponseEntity<List<DeviceResponse>> getAllDevices() {
        return ResponseEntity.ok(service.getAllDevices());
    }

    @GetMapping("/staff-devices/{id}")
    public ResponseEntity<DeviceResponse> getDeviceById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getDeviceById(id));
    }

    @GetMapping("/staff-devices/staff/{staffId}")
    public ResponseEntity<List<DeviceResponse>> getDevicesByStaff(@PathVariable Long staffId) {
        return ResponseEntity.ok(service.getDevicesByStaff(staffId));
    }

    @PostMapping("/staff-devices")
    public ResponseEntity<DeviceResponse> createDevice(@Valid @RequestBody DeviceRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createDevice(request));
    }

    @PutMapping("/staff-devices/{id}")
    public ResponseEntity<DeviceResponse> updateDevice(
            @PathVariable Long id, @Valid @RequestBody DeviceRequest request) {
        return ResponseEntity.ok(service.updateDevice(id, request));
    }

    @DeleteMapping("/staff-devices/{id}")
    public ResponseEntity<Void> deleteDevice(@PathVariable Long id) {
        service.deleteDevice(id);
        return ResponseEntity.noContent().build();
    }

    // ── Staff Documents ───────────────────────────────────────────────────────

    @GetMapping("/staff-documents")
    public ResponseEntity<List<DocumentResponse>> getAllDocuments() {
        return ResponseEntity.ok(service.getAllDocuments());
    }

    @GetMapping("/staff-documents/{id}")
    public ResponseEntity<DocumentResponse> getDocumentById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getDocumentById(id));
    }

    @GetMapping("/staff-documents/staff/{staffId}")
    public ResponseEntity<List<DocumentResponse>> getDocumentsByStaff(@PathVariable Long staffId) {
        return ResponseEntity.ok(service.getDocumentsByStaff(staffId));
    }

    @PostMapping("/staff-documents")
    public ResponseEntity<DocumentResponse> createDocument(@Valid @RequestBody DocumentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createDocument(request));
    }

    @PutMapping("/staff-documents/{id}")
    public ResponseEntity<DocumentResponse> updateDocument(
            @PathVariable Long id, @Valid @RequestBody DocumentRequest request) {
        return ResponseEntity.ok(service.updateDocument(id, request));
    }

    @DeleteMapping("/staff-documents/{id}")
    public ResponseEntity<Void> deleteDocument(@PathVariable Long id) {
        service.deleteDocument(id);
        return ResponseEntity.noContent().build();
    }
}
