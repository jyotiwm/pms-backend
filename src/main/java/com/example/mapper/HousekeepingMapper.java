package com.example.mapper;

import com.example.dto.hk.request.*;
import com.example.dto.hk.response.*;
import com.example.model.hk.*;
import com.example.model.maint.*;
import org.springframework.stereotype.Component;

@Component
public class HousekeepingMapper {
    
    // Staff mappings
    public HkStaff toEntity(StaffRequest request) {
        HkStaff staff = new HkStaff();
        staff.setHotelId(request.getHotelId());
        staff.setEmployeeCode(request.getEmployeeCode());
        staff.setFirstName(request.getFirstName());
        staff.setLastName(request.getLastName());
        staff.setGender(request.getGender());
        staff.setPhone(request.getPhone());
        staff.setEmail(request.getEmail());
        staff.setRole(request.getRole());
        staff.setEmploymentType(request.getEmploymentType());
        staff.setHireDate(request.getHireDate());
        staff.setStatus(request.getStatus());
        return staff;
    }
    
    public StaffResponse toResponse(HkStaff staff) {
        StaffResponse response = new StaffResponse();
        response.setStaffId(staff.getStaffId());
        response.setHotelId(staff.getHotelId());
        response.setEmployeeCode(staff.getEmployeeCode());
        response.setFirstName(staff.getFirstName());
        response.setLastName(staff.getLastName());
        response.setGender(staff.getGender());
        response.setPhone(staff.getPhone());
        response.setEmail(staff.getEmail());
        response.setRole(staff.getRole());
        response.setEmploymentType(staff.getEmploymentType());
        response.setHireDate(staff.getHireDate());
        response.setStatus(staff.getStatus());
        response.setCreatedAt(staff.getCreatedAt());
        response.setUpdatedAt(staff.getUpdatedAt());
        return response;
    }
    
    // Zone mappings
    public HkZone toEntity(ZoneRequest request) {
        HkZone zone = new HkZone();
        zone.setHotelId(request.getHotelId());
        zone.setZoneName(request.getZoneName());
        zone.setDescription(request.getDescription());
        zone.setActive(request.getActive());
        return zone;
    }
    
    public ZoneResponse toResponse(HkZone zone) {
        ZoneResponse response = new ZoneResponse();
        response.setZoneId(zone.getZoneId());
        response.setHotelId(zone.getHotelId());
        response.setZoneName(zone.getZoneName());
        response.setDescription(zone.getDescription());
        response.setActive(zone.getActive());
        response.setCreatedAt(zone.getCreatedAt());
        return response;
    }
    
    // Staff Zone mappings
    public HkStaffZone toEntity(StaffZoneRequest request) {
        HkStaffZone staffZone = new HkStaffZone();
        staffZone.setStaffId(request.getStaffId());
        staffZone.setZoneId(request.getZoneId());
        staffZone.setFloorId(request.getFloorId());
        staffZone.setEffectiveDate(request.getEffectiveDate());
        staffZone.setActive(request.getActive());
        return staffZone;
    }
    
    public StaffZoneResponse toResponse(HkStaffZone staffZone) {
        StaffZoneResponse response = new StaffZoneResponse();
        response.setZoneAssignmentId(staffZone.getZoneAssignmentId());
        response.setStaffId(staffZone.getStaffId());
        response.setZoneId(staffZone.getZoneId());
        response.setFloorId(staffZone.getFloorId());
        response.setEffectiveDate(staffZone.getEffectiveDate());
        response.setActive(staffZone.getActive());
        return response;
    }
    
    // Shift mappings
    public HkStaffShift toEntity(ShiftRequest request) {
        HkStaffShift shift = new HkStaffShift();
        shift.setStaffId(request.getStaffId());
        shift.setShiftName(request.getShiftName());
        shift.setStartTime(request.getStartTime());
        shift.setEndTime(request.getEndTime());
        shift.setWorkingMinutes(request.getWorkingMinutes());
        return shift;
    }
    
    public ShiftResponse toResponse(HkStaffShift shift) {
        ShiftResponse response = new ShiftResponse();
        response.setShiftId(shift.getShiftId());
        response.setStaffId(shift.getStaffId());
        response.setShiftName(shift.getShiftName());
        response.setStartTime(shift.getStartTime());
        response.setEndTime(shift.getEndTime());
        response.setWorkingMinutes(shift.getWorkingMinutes());
        response.setCreatedAt(shift.getCreatedAt());
        return response;
    }
    
    // Skill mappings
    public HkStaffSkill toEntity(SkillRequest request) {
        HkStaffSkill skill = new HkStaffSkill();
        skill.setStaffId(request.getStaffId());
        skill.setSkillType(request.getSkillType());
        skill.setCertified(request.getCertified());
        return skill;
    }
    
    public SkillResponse toResponse(HkStaffSkill skill) {
        SkillResponse response = new SkillResponse();
        response.setSkillId(skill.getSkillId());
        response.setStaffId(skill.getStaffId());
        response.setSkillType(skill.getSkillType());
        response.setCertified(skill.getCertified());
        response.setCreatedAt(skill.getCreatedAt());
        return response;
    }
    
    // Productivity mappings
    public HkStaffProductivity toEntity(ProductivityRequest request) {
        HkStaffProductivity productivity = new HkStaffProductivity();
        productivity.setStaffId(request.getStaffId());
        productivity.setRoomsPerShift(request.getRoomsPerShift());
        productivity.setMinutesPerShift(request.getMinutesPerShift());
        productivity.setMaxWorkloadMinutes(request.getMaxWorkloadMinutes());
        productivity.setExperienceLevel(request.getExperienceLevel());
        return productivity;
    }
    
    public ProductivityResponse toResponse(HkStaffProductivity productivity) {
        ProductivityResponse response = new ProductivityResponse();
        response.setProductivityId(productivity.getProductivityId());
        response.setStaffId(productivity.getStaffId());
        response.setRoomsPerShift(productivity.getRoomsPerShift());
        response.setMinutesPerShift(productivity.getMinutesPerShift());
        response.setMaxWorkloadMinutes(productivity.getMaxWorkloadMinutes());
        response.setExperienceLevel(productivity.getExperienceLevel());
        return response;
    }
    
    // Device mappings
    public HkStaffDevice toEntity(DeviceRequest request) {
        HkStaffDevice device = new HkStaffDevice();
        device.setStaffId(request.getStaffId());
        device.setDeviceType(request.getDeviceType());
        device.setDeviceUuid(request.getDeviceUuid());
        return device;
    }
    
    public DeviceResponse toResponse(HkStaffDevice device) {
        DeviceResponse response = new DeviceResponse();
        response.setDeviceId(device.getDeviceId());
        response.setStaffId(device.getStaffId());
        response.setDeviceType(device.getDeviceType());
        response.setDeviceUuid(device.getDeviceUuid());
        response.setLastLogin(device.getLastLogin());
        response.setRegisteredAt(device.getRegisteredAt());
        return response;
    }
    
    // Document mappings
    public HkStaffDocument toEntity(DocumentRequest request) {
        HkStaffDocument document = new HkStaffDocument();
        document.setStaffId(request.getStaffId());
        document.setDocumentType(request.getDocumentType());
        document.setFileUrl(request.getFileUrl());
        document.setExpiryDate(request.getExpiryDate());
        return document;
    }
    
    public DocumentResponse toResponse(HkStaffDocument document) {
        DocumentResponse response = new DocumentResponse();
        response.setDocumentId(document.getDocumentId());
        response.setStaffId(document.getStaffId());
        response.setDocumentType(document.getDocumentType());
        response.setFileUrl(document.getFileUrl());
        response.setExpiryDate(document.getExpiryDate());
        response.setUploadedAt(document.getUploadedAt());
        return response;
    }
}
