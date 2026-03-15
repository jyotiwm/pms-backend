package com.example.service.hk;

import com.example.dto.hk.request.*;
import com.example.dto.hk.response.*;
import java.util.List;

public interface HousekeepingService {
    
    // Staff operations
    List<StaffResponse> getAllStaff();
    StaffResponse getStaffById(Long id);
    List<StaffResponse> getStaffByHotel(Long hotelId);
    List<StaffResponse> getStaffByStatus(String status);
    StaffResponse createStaff(StaffRequest request);
    StaffResponse updateStaff(Long id, StaffRequest request);
    void deleteStaff(Long id);
    
    // Zone operations
    List<ZoneResponse> getAllZones();
    ZoneResponse getZoneById(Long id);
    List<ZoneResponse> getZonesByHotel(Long hotelId);
    ZoneResponse createZone(ZoneRequest request);
    ZoneResponse updateZone(Long id, ZoneRequest request);
    void deleteZone(Long id);
    
    // Staff Zone operations
    List<StaffZoneResponse> getAllStaffZones();
    StaffZoneResponse getStaffZoneById(Long id);
    List<StaffZoneResponse> getStaffZonesByStaff(Long staffId);
    List<StaffZoneResponse> getStaffZonesByZone(Long zoneId);
    StaffZoneResponse createStaffZone(StaffZoneRequest request);
    StaffZoneResponse updateStaffZone(Long id, StaffZoneRequest request);
    void deleteStaffZone(Long id);

    // Staff Shift operations
    List<ShiftResponse> getAllShifts();
    ShiftResponse getShiftById(Long id);
    List<ShiftResponse> getShiftsByStaff(Long staffId);
    ShiftResponse createShift(ShiftRequest request);
    ShiftResponse updateShift(Long id, ShiftRequest request);
    void deleteShift(Long id);

    // Staff Skill operations
    List<SkillResponse> getAllSkills();
    SkillResponse getSkillById(Long id);
    List<SkillResponse> getSkillsByStaff(Long staffId);
    SkillResponse createSkill(SkillRequest request);
    SkillResponse updateSkill(Long id, SkillRequest request);
    void deleteSkill(Long id);

    // Staff Productivity operations
    List<ProductivityResponse> getAllProductivity();
    ProductivityResponse getProductivityById(Long id);
    List<ProductivityResponse> getProductivityByStaff(Long staffId);
    ProductivityResponse createProductivity(ProductivityRequest request);
    ProductivityResponse updateProductivity(Long id, ProductivityRequest request);
    void deleteProductivity(Long id);

    // Staff Device operations
    List<DeviceResponse> getAllDevices();
    DeviceResponse getDeviceById(Long id);
    List<DeviceResponse> getDevicesByStaff(Long staffId);
    DeviceResponse createDevice(DeviceRequest request);
    DeviceResponse updateDevice(Long id, DeviceRequest request);
    void deleteDevice(Long id);

    // Staff Document operations
    List<DocumentResponse> getAllDocuments();
    DocumentResponse getDocumentById(Long id);
    List<DocumentResponse> getDocumentsByStaff(Long staffId);
    DocumentResponse createDocument(DocumentRequest request);
    DocumentResponse updateDocument(Long id, DocumentRequest request);
    void deleteDocument(Long id);
}
