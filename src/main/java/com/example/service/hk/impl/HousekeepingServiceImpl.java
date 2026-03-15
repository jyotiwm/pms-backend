package com.example.service.hk.impl;

import com.example.dto.hk.request.*;
import com.example.dto.hk.response.*;
import com.example.exception.ResourceNotFoundException;
import com.example.mapper.HousekeepingMapper;
import com.example.model.hk.*;
import com.example.model.maint.*;
import com.example.repository.hk.*;
import com.example.repository.maint.*;
import com.example.service.hk.HousekeepingService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HousekeepingServiceImpl implements HousekeepingService {

    private final HkStaffRepository staffRepository;
    private final HkZoneRepository zoneRepository;
    private final HkStaffZoneRepository staffZoneRepository;
    private final HkStaffShiftRepository shiftRepository;
    private final HkStaffSkillRepository skillRepository;
    private final HkStaffProductivityRepository productivityRepository;
    private final HkStaffDeviceRepository deviceRepository;
    private final HkStaffDocumentRepository documentRepository;
    private final HousekeepingMapper mapper;

    public HousekeepingServiceImpl(
            HkStaffRepository staffRepository,
            HkZoneRepository zoneRepository,
            HkStaffZoneRepository staffZoneRepository,
            HkStaffShiftRepository shiftRepository,
            HkStaffSkillRepository skillRepository,
            HkStaffProductivityRepository productivityRepository,
            HkStaffDeviceRepository deviceRepository,
            HkStaffDocumentRepository documentRepository,
            HousekeepingMapper mapper) {
        this.staffRepository = staffRepository;
        this.zoneRepository = zoneRepository;
        this.staffZoneRepository = staffZoneRepository;
        this.shiftRepository = shiftRepository;
        this.skillRepository = skillRepository;
        this.productivityRepository = productivityRepository;
        this.deviceRepository = deviceRepository;
        this.documentRepository = documentRepository;
        this.mapper = mapper;
    }

    // ── Staff ──────────────────────────────────────────────────────────────────

    @Override
    @Transactional(readOnly = true)
    public List<StaffResponse> getAllStaff() {
        return staffRepository.findAll().stream()
                .map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public StaffResponse getStaffById(Long id) {
        return staffRepository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Staff", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<StaffResponse> getStaffByHotel(Long hotelId) {
        return staffRepository.findByHotelId(hotelId).stream()
                .map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StaffResponse> getStaffByStatus(String status) {
        return staffRepository.findByStatus(status).stream()
                .map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public StaffResponse createStaff(StaffRequest request) {
        HkStaff staff = mapper.toEntity(request);
        return mapper.toResponse(staffRepository.save(staff));
    }

    @Override
    @Transactional
    public StaffResponse updateStaff(Long id, StaffRequest request) {
        // Load existing entity to preserve createdAt and any un-sent fields
        HkStaff staff = staffRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff", id));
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
        if (request.getStatus() != null) {
            staff.setStatus(request.getStatus());
        }
        return mapper.toResponse(staffRepository.save(staff));
    }

    @Override
    @Transactional
    public void deleteStaff(Long id) {
        if (!staffRepository.existsById(id)) {
            throw new ResourceNotFoundException("Staff", id);
        }
        staffRepository.deleteById(id);
    }

    // ── Zones ──────────────────────────────────────────────────────────────────

    @Override
    @Transactional(readOnly = true)
    public List<ZoneResponse> getAllZones() {
        return zoneRepository.findAll().stream()
                .map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ZoneResponse getZoneById(Long id) {
        return zoneRepository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Zone", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ZoneResponse> getZonesByHotel(Long hotelId) {
        return zoneRepository.findByHotelId(hotelId).stream()
                .map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ZoneResponse createZone(ZoneRequest request) {
        HkZone zone = mapper.toEntity(request);
        return mapper.toResponse(zoneRepository.save(zone));
    }

    @Override
    @Transactional
    public ZoneResponse updateZone(Long id, ZoneRequest request) {
        // Load existing entity to preserve createdAt
        HkZone zone = zoneRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Zone", id));
        zone.setHotelId(request.getHotelId());
        zone.setZoneName(request.getZoneName());
        zone.setDescription(request.getDescription());
        if (request.getActive() != null) {
            zone.setActive(request.getActive());
        }
        return mapper.toResponse(zoneRepository.save(zone));
    }

    @Override
    @Transactional
    public void deleteZone(Long id) {
        if (!zoneRepository.existsById(id)) {
            throw new ResourceNotFoundException("Zone", id);
        }
        zoneRepository.deleteById(id);
    }

    // ── Staff Zones ────────────────────────────────────────────────────────────

    @Override
    @Transactional(readOnly = true)
    public StaffZoneResponse getStaffZoneById(Long id) {
        return staffZoneRepository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("StaffZone", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<StaffZoneResponse> getAllStaffZones() {
        return staffZoneRepository.findAll().stream()
                .map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StaffZoneResponse> getStaffZonesByStaff(Long staffId) {
        return staffZoneRepository.findByStaffId(staffId).stream()
                .map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<StaffZoneResponse> getStaffZonesByZone(Long zoneId) {
        return staffZoneRepository.findByZoneId(zoneId).stream()
                .map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public StaffZoneResponse createStaffZone(StaffZoneRequest request) {
        HkStaffZone staffZone = mapper.toEntity(request);
        return mapper.toResponse(staffZoneRepository.save(staffZone));
    }

    @Override
    @Transactional
    public StaffZoneResponse updateStaffZone(Long id, StaffZoneRequest request) {
        HkStaffZone e = staffZoneRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("StaffZone", id));
        e.setStaffId(request.getStaffId());
        e.setZoneId(request.getZoneId());
        e.setFloorId(request.getFloorId());
        e.setEffectiveDate(request.getEffectiveDate());
        if (request.getActive() != null) e.setActive(request.getActive());
        return mapper.toResponse(staffZoneRepository.save(e));
    }

    @Override
    @Transactional
    public void deleteStaffZone(Long id) {
        if (!staffZoneRepository.existsById(id)) {
            throw new ResourceNotFoundException("StaffZone", id);
        }
        staffZoneRepository.deleteById(id);
    }

    // ── Shifts ─────────────────────────────────────────────────────────────────

    @Override
    @Transactional(readOnly = true)
    public ShiftResponse getShiftById(Long id) {
        return shiftRepository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Shift", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ShiftResponse> getAllShifts() {
        return shiftRepository.findAll().stream()
                .map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ShiftResponse> getShiftsByStaff(Long staffId) {
        return shiftRepository.findByStaffId(staffId).stream()
                .map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ShiftResponse createShift(ShiftRequest request) {
        HkStaffShift shift = mapper.toEntity(request);
        return mapper.toResponse(shiftRepository.save(shift));
    }

    @Override
    @Transactional
    public ShiftResponse updateShift(Long id, ShiftRequest request) {
        HkStaffShift e = shiftRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Shift", id));
        e.setStaffId(request.getStaffId());
        e.setShiftName(request.getShiftName());
        e.setStartTime(request.getStartTime());
        e.setEndTime(request.getEndTime());
        e.setWorkingMinutes(request.getWorkingMinutes());
        return mapper.toResponse(shiftRepository.save(e));
    }

    @Override
    @Transactional
    public void deleteShift(Long id) {
        if (!shiftRepository.existsById(id)) {
            throw new ResourceNotFoundException("Shift", id);
        }
        shiftRepository.deleteById(id);
    }

    // ── Skills ─────────────────────────────────────────────────────────────────

    @Override
    @Transactional(readOnly = true)
    public SkillResponse getSkillById(Long id) {
        return skillRepository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Skill", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<SkillResponse> getAllSkills() {
        return skillRepository.findAll().stream()
                .map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<SkillResponse> getSkillsByStaff(Long staffId) {
        return skillRepository.findByStaffId(staffId).stream()
                .map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public SkillResponse createSkill(SkillRequest request) {
        HkStaffSkill skill = mapper.toEntity(request);
        return mapper.toResponse(skillRepository.save(skill));
    }

    @Override
    @Transactional
    public SkillResponse updateSkill(Long id, SkillRequest request) {
        HkStaffSkill e = skillRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Skill", id));
        e.setStaffId(request.getStaffId());
        e.setSkillType(request.getSkillType());
        if (request.getCertified() != null) e.setCertified(request.getCertified());
        return mapper.toResponse(skillRepository.save(e));
    }

    @Override
    @Transactional
    public void deleteSkill(Long id) {
        if (!skillRepository.existsById(id)) {
            throw new ResourceNotFoundException("Skill", id);
        }
        skillRepository.deleteById(id);
    }

    // ── Productivity ───────────────────────────────────────────────────────────

    @Override
    @Transactional(readOnly = true)
    public ProductivityResponse getProductivityById(Long id) {
        return productivityRepository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Productivity", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductivityResponse> getAllProductivity() {
        return productivityRepository.findAll().stream()
                .map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductivityResponse> getProductivityByStaff(Long staffId) {
        return productivityRepository.findByStaffId(staffId).stream()
                .map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public ProductivityResponse createProductivity(ProductivityRequest request) {
        HkStaffProductivity productivity = mapper.toEntity(request);
        return mapper.toResponse(productivityRepository.save(productivity));
    }

    @Override
    @Transactional
    public ProductivityResponse updateProductivity(Long id, ProductivityRequest request) {
        HkStaffProductivity e = productivityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Productivity", id));
        e.setStaffId(request.getStaffId());
        e.setRoomsPerShift(request.getRoomsPerShift());
        e.setMinutesPerShift(request.getMinutesPerShift());
        e.setMaxWorkloadMinutes(request.getMaxWorkloadMinutes());
        e.setExperienceLevel(request.getExperienceLevel());
        return mapper.toResponse(productivityRepository.save(e));
    }

    @Override
    @Transactional
    public void deleteProductivity(Long id) {
        if (!productivityRepository.existsById(id)) {
            throw new ResourceNotFoundException("Productivity record", id);
        }
        productivityRepository.deleteById(id);
    }

    // ── Devices ────────────────────────────────────────────────────────────────

    @Override
    @Transactional(readOnly = true)
    public DeviceResponse getDeviceById(Long id) {
        return deviceRepository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Device", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeviceResponse> getAllDevices() {
        return deviceRepository.findAll().stream()
                .map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DeviceResponse> getDevicesByStaff(Long staffId) {
        return deviceRepository.findByStaffId(staffId).stream()
                .map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public DeviceResponse createDevice(DeviceRequest request) {
        HkStaffDevice device = mapper.toEntity(request);
        return mapper.toResponse(deviceRepository.save(device));
    }

    @Override
    @Transactional
    public DeviceResponse updateDevice(Long id, DeviceRequest request) {
        HkStaffDevice e = deviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Device", id));
        e.setStaffId(request.getStaffId());
        e.setDeviceType(request.getDeviceType());
        e.setDeviceUuid(request.getDeviceUuid());
        return mapper.toResponse(deviceRepository.save(e));
    }

    @Override
    @Transactional
    public void deleteDevice(Long id) {
        if (!deviceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Device", id);
        }
        deviceRepository.deleteById(id);
    }

    // ── Documents ──────────────────────────────────────────────────────────────

    @Override
    @Transactional(readOnly = true)
    public DocumentResponse getDocumentById(Long id) {
        return documentRepository.findById(id)
                .map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Document", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<DocumentResponse> getAllDocuments() {
        return documentRepository.findAll().stream()
                .map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<DocumentResponse> getDocumentsByStaff(Long staffId) {
        return documentRepository.findByStaffId(staffId).stream()
                .map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public DocumentResponse createDocument(DocumentRequest request) {
        HkStaffDocument document = mapper.toEntity(request);
        return mapper.toResponse(documentRepository.save(document));
    }

    @Override
    @Transactional
    public DocumentResponse updateDocument(Long id, DocumentRequest request) {
        HkStaffDocument e = documentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Document", id));
        e.setStaffId(request.getStaffId());
        e.setDocumentType(request.getDocumentType());
        e.setFileUrl(request.getFileUrl());
        e.setExpiryDate(request.getExpiryDate());
        return mapper.toResponse(documentRepository.save(e));
    }

    @Override
    @Transactional
    public void deleteDocument(Long id) {
        if (!documentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Document", id);
        }
        documentRepository.deleteById(id);
    }
}
