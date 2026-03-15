package com.example.service.maint.impl;

import com.example.dto.maint.request.*;
import com.example.dto.maint.response.*;
import com.example.exception.ResourceNotFoundException;
import com.example.mapper.MaintenanceMapper;
import com.example.model.hk.*;
import com.example.model.maint.*;
import com.example.repository.hk.*;
import com.example.repository.maint.*;
import com.example.service.maint.MaintenanceService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MaintenanceServiceImpl implements MaintenanceService {

    private final MaintTechnicianRepository technicianRepo;
    private final MaintTechnicianSkillRepository techSkillRepo;
    private final MaintTechnicianCapacityRepository techCapacityRepo;
    private final MaintTechnicianScheduleRepository techScheduleRepo;
    private final MaintOnboardingStepRepository onboardingStepRepo;
    private final MaintOnboardingProgressRepository onboardingProgressRepo;
    private final MaintAssetRepository assetRepo;
    private final MaintWorkOrderRepository workOrderRepo;
    private final MaintWorkOrderSkillReqRepository workOrderSkillReqRepo;
    private final MaintPmScheduleRepository pmScheduleRepo;
    private final MaintPmChecklistItemRepository pmChecklistItemRepo;
    private final MaintPmExecutionRepository pmExecutionRepo;
    private final MaintPmChecklistResultRepository pmChecklistResultRepo;
    private final MaintCalendarBlockRepository calendarBlockRepo;
    private final MaintPartsRequestRepository partsRequestRepo;
    private final MaintSlaRuleRepository slaRuleRepo;
    private final MaintenanceMapper mapper;

    public MaintenanceServiceImpl(
            MaintTechnicianRepository technicianRepo,
            MaintTechnicianSkillRepository techSkillRepo,
            MaintTechnicianCapacityRepository techCapacityRepo,
            MaintTechnicianScheduleRepository techScheduleRepo,
            MaintOnboardingStepRepository onboardingStepRepo,
            MaintOnboardingProgressRepository onboardingProgressRepo,
            MaintAssetRepository assetRepo,
            MaintWorkOrderRepository workOrderRepo,
            MaintWorkOrderSkillReqRepository workOrderSkillReqRepo,
            MaintPmScheduleRepository pmScheduleRepo,
            MaintPmChecklistItemRepository pmChecklistItemRepo,
            MaintPmExecutionRepository pmExecutionRepo,
            MaintPmChecklistResultRepository pmChecklistResultRepo,
            MaintCalendarBlockRepository calendarBlockRepo,
            MaintPartsRequestRepository partsRequestRepo,
            MaintSlaRuleRepository slaRuleRepo,
            MaintenanceMapper mapper) {
        this.technicianRepo = technicianRepo;
        this.techSkillRepo = techSkillRepo;
        this.techCapacityRepo = techCapacityRepo;
        this.techScheduleRepo = techScheduleRepo;
        this.onboardingStepRepo = onboardingStepRepo;
        this.onboardingProgressRepo = onboardingProgressRepo;
        this.assetRepo = assetRepo;
        this.workOrderRepo = workOrderRepo;
        this.workOrderSkillReqRepo = workOrderSkillReqRepo;
        this.pmScheduleRepo = pmScheduleRepo;
        this.pmChecklistItemRepo = pmChecklistItemRepo;
        this.pmExecutionRepo = pmExecutionRepo;
        this.pmChecklistResultRepo = pmChecklistResultRepo;
        this.calendarBlockRepo = calendarBlockRepo;
        this.partsRequestRepo = partsRequestRepo;
        this.slaRuleRepo = slaRuleRepo;
        this.mapper = mapper;
    }

    // ── Technician ─────────────────────────────────────────────────────────────

    @Override @Transactional(readOnly = true)
    public List<TechnicianResponse> getAllTechnicians() {
        return technicianRepo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public TechnicianResponse getTechnicianById(Long id) {
        return technicianRepo.findById(id).map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Technician", id));
    }

    @Override @Transactional(readOnly = true)
    public List<TechnicianResponse> getTechniciansByHotel(Long hotelId) {
        return technicianRepo.findByHotelId(hotelId).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public List<TechnicianResponse> getTechniciansByStatus(String status) {
        return technicianRepo.findByStatus(status).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public List<TechnicianResponse> getTechniciansByTrade(String trade) {
        return technicianRepo.findByTrade(trade).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional
    public TechnicianResponse createTechnician(TechnicianRequest request) {
        return mapper.toResponse(technicianRepo.save(mapper.toEntity(request)));
    }

    @Override @Transactional
    public TechnicianResponse updateTechnician(Long id, TechnicianRequest request) {
        MaintTechnician e = technicianRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Technician", id));
        e.setHotelId(request.getHotelId());
        e.setStaffId(request.getStaffId());
        e.setEmployeeCode(request.getEmployeeCode());
        e.setFirstName(request.getFirstName());
        e.setLastName(request.getLastName());
        e.setTrade(request.getTrade());
        e.setLicenseNumber(request.getLicenseNumber());
        e.setLicenseExpiry(request.getLicenseExpiry());
        e.setPhone(request.getPhone());
        e.setEmail(request.getEmail());
        if (request.getStatus() != null) e.setStatus(request.getStatus());
        e.setHireDate(request.getHireDate());
        if (request.getOnboardingStatus() != null) e.setOnboardingStatus(request.getOnboardingStatus());
        e.setNotes(request.getNotes());
        return mapper.toResponse(technicianRepo.save(e));
    }

    @Override @Transactional
    public void deleteTechnician(Long id) {
        if (!technicianRepo.existsById(id)) throw new ResourceNotFoundException("Technician", id);
        technicianRepo.deleteById(id);
    }

    // ── Technician Skills ──────────────────────────────────────────────────────

    @Override @Transactional(readOnly = true)
    public List<TechnicianSkillResponse> getAllSkills() {
        return techSkillRepo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public TechnicianSkillResponse getSkillById(Long id) {
        return techSkillRepo.findById(id).map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("TechnicianSkill", id));
    }

    @Override @Transactional(readOnly = true)
    public List<TechnicianSkillResponse> getSkillsByTechnician(Long technicianId) {
        return techSkillRepo.findByTechnicianId(technicianId).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional
    public TechnicianSkillResponse createSkill(TechnicianSkillRequest request) {
        return mapper.toResponse(techSkillRepo.save(mapper.toEntity(request)));
    }

    @Override @Transactional
    public TechnicianSkillResponse updateSkill(Long id, TechnicianSkillRequest request) {
        MaintTechnicianSkill e = techSkillRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TechnicianSkill", id));
        e.setTechnicianId(request.getTechnicianId());
        e.setSkillCategory(request.getSkillCategory());
        e.setSkillName(request.getSkillName());
        e.setProficiencyLevel(request.getProficiencyLevel());
        if (request.getCertified() != null) e.setCertified(request.getCertified());
        e.setCertNumber(request.getCertNumber());
        e.setCertExpiry(request.getCertExpiry());
        return mapper.toResponse(techSkillRepo.save(e));
    }

    @Override @Transactional
    public void deleteSkill(Long id) {
        if (!techSkillRepo.existsById(id)) throw new ResourceNotFoundException("TechnicianSkill", id);
        techSkillRepo.deleteById(id);
    }

    // ── Technician Capacity ────────────────────────────────────────────────────

    @Override @Transactional(readOnly = true)
    public List<TechnicianCapacityResponse> getAllCapacity() {
        return techCapacityRepo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public TechnicianCapacityResponse getCapacityById(Long id) {
        return techCapacityRepo.findById(id).map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("TechnicianCapacity", id));
    }

    @Override @Transactional(readOnly = true)
    public List<TechnicianCapacityResponse> getCapacityByTechnician(Long technicianId) {
        return techCapacityRepo.findByTechnicianId(technicianId).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional
    public TechnicianCapacityResponse createCapacity(TechnicianCapacityRequest request) {
        return mapper.toResponse(techCapacityRepo.save(mapper.toEntity(request)));
    }

    @Override @Transactional
    public TechnicianCapacityResponse updateCapacity(Long id, TechnicianCapacityRequest request) {
        MaintTechnicianCapacity e = techCapacityRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TechnicianCapacity", id));
        e.setTechnicianId(request.getTechnicianId());
        if (request.getMaxHoursPerDay() != null) e.setMaxHoursPerDay(request.getMaxHoursPerDay());
        if (request.getMaxJobsPerDay() != null) e.setMaxJobsPerDay(request.getMaxJobsPerDay());
        if (request.getAvgTravelBufferMin() != null) e.setAvgTravelBufferMin(request.getAvgTravelBufferMin());
        e.setEffectiveFrom(request.getEffectiveFrom());
        e.setEffectiveTo(request.getEffectiveTo());
        return mapper.toResponse(techCapacityRepo.save(e));
    }

    @Override @Transactional
    public void deleteCapacity(Long id) {
        if (!techCapacityRepo.existsById(id)) throw new ResourceNotFoundException("TechnicianCapacity", id);
        techCapacityRepo.deleteById(id);
    }

    // ── Technician Schedule ────────────────────────────────────────────────────

    @Override @Transactional(readOnly = true)
    public List<TechnicianScheduleResponse> getAllSchedules() {
        return techScheduleRepo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public TechnicianScheduleResponse getScheduleById(Long id) {
        return techScheduleRepo.findById(id).map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("TechnicianSchedule", id));
    }

    @Override @Transactional(readOnly = true)
    public List<TechnicianScheduleResponse> getScheduleByTechnician(Long technicianId) {
        return techScheduleRepo.findByTechnicianId(technicianId).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional
    public TechnicianScheduleResponse createSchedule(TechnicianScheduleRequest request) {
        return mapper.toResponse(techScheduleRepo.save(mapper.toEntity(request)));
    }

    @Override @Transactional
    public TechnicianScheduleResponse updateSchedule(Long id, TechnicianScheduleRequest request) {
        MaintTechnicianSchedule e = techScheduleRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("TechnicianSchedule", id));
        e.setTechnicianId(request.getTechnicianId());
        e.setWorkDate(request.getWorkDate());
        e.setShiftStart(request.getShiftStart());
        e.setShiftEnd(request.getShiftEnd());
        e.setAvailableMinutes(request.getAvailableMinutes());
        if (request.getStatus() != null) e.setStatus(request.getStatus());
        e.setNotes(request.getNotes());
        return mapper.toResponse(techScheduleRepo.save(e));
    }

    @Override @Transactional
    public void deleteSchedule(Long id) {
        if (!techScheduleRepo.existsById(id)) throw new ResourceNotFoundException("TechnicianSchedule", id);
        techScheduleRepo.deleteById(id);
    }

    // ── Onboarding Steps ───────────────────────────────────────────────────────

    @Override @Transactional(readOnly = true)
    public OnboardingStepResponse getOnboardingStepById(Long id) {
        return onboardingStepRepo.findById(id).map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("OnboardingStep", id));
    }

    @Override @Transactional(readOnly = true)
    public List<OnboardingStepResponse> getAllOnboardingSteps() {
        return onboardingStepRepo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public List<OnboardingStepResponse> getOnboardingStepsByHotel(Long hotelId) {
        return onboardingStepRepo.findByHotelId(hotelId).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional
    public OnboardingStepResponse createOnboardingStep(OnboardingStepRequest request) {
        return mapper.toResponse(onboardingStepRepo.save(mapper.toEntity(request)));
    }

    @Override @Transactional
    public OnboardingStepResponse updateOnboardingStep(Long id, OnboardingStepRequest request) {
        MaintOnboardingStep e = onboardingStepRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("OnboardingStep", id));
        e.setHotelId(request.getHotelId());
        e.setStepName(request.getStepName());
        e.setStepDescription(request.getStepDescription());
        if (request.getRequired() != null) e.setRequired(request.getRequired());
        e.setStepOrder(request.getStepOrder());
        if (request.getActive() != null) e.setActive(request.getActive());
        return mapper.toResponse(onboardingStepRepo.save(e));
    }

    @Override @Transactional
    public void deleteOnboardingStep(Long id) {
        if (!onboardingStepRepo.existsById(id)) throw new ResourceNotFoundException("OnboardingStep", id);
        onboardingStepRepo.deleteById(id);
    }

    // ── Onboarding Progress ────────────────────────────────────────────────────

    @Override @Transactional(readOnly = true)
    public List<OnboardingProgressResponse> getAllProgress() {
        return onboardingProgressRepo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public OnboardingProgressResponse getProgressById(Long id) {
        return onboardingProgressRepo.findById(id).map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("OnboardingProgress", id));
    }

    @Override @Transactional(readOnly = true)
    public List<OnboardingProgressResponse> getProgressByTechnician(Long technicianId) {
        return onboardingProgressRepo.findByTechnicianId(technicianId).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional
    public OnboardingProgressResponse createProgress(OnboardingProgressRequest request) {
        return mapper.toResponse(onboardingProgressRepo.save(mapper.toEntity(request)));
    }

    @Override @Transactional
    public OnboardingProgressResponse updateProgress(Long id, OnboardingProgressRequest request) {
        MaintOnboardingProgress e = onboardingProgressRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("OnboardingProgress", id));
        if (request.getStatus() != null) e.setStatus(request.getStatus());
        e.setCompletedAt(request.getCompletedAt());
        e.setCompletedBy(request.getCompletedBy());
        e.setNotes(request.getNotes());
        return mapper.toResponse(onboardingProgressRepo.save(e));
    }

    @Override @Transactional
    public void deleteProgress(Long id) {
        if (!onboardingProgressRepo.existsById(id)) throw new ResourceNotFoundException("OnboardingProgress", id);
        onboardingProgressRepo.deleteById(id);
    }

    // ── Assets ─────────────────────────────────────────────────────────────────

    @Override @Transactional(readOnly = true)
    public List<AssetResponse> getAllAssets() {
        return assetRepo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public AssetResponse getAssetById(Long id) {
        return assetRepo.findById(id).map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Asset", id));
    }

    @Override @Transactional(readOnly = true)
    public List<AssetResponse> getAssetsByHotel(Long hotelId) {
        return assetRepo.findByHotelId(hotelId).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public List<AssetResponse> getAssetsByStatus(String status) {
        return assetRepo.findByStatus(status).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional
    public AssetResponse createAsset(AssetRequest request) {
        return mapper.toResponse(assetRepo.save(mapper.toEntity(request)));
    }

    @Override @Transactional
    public AssetResponse updateAsset(Long id, AssetRequest request) {
        MaintAsset e = assetRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Asset", id));
        e.setHotelId(request.getHotelId());
        e.setAssetCode(request.getAssetCode());
        e.setAssetName(request.getAssetName());
        e.setAssetType(request.getAssetType());
        e.setLocationType(request.getLocationType());
        e.setLocationRef(request.getLocationRef());
        e.setManufacturer(request.getManufacturer());
        e.setModelNumber(request.getModelNumber());
        e.setSerialNumber(request.getSerialNumber());
        e.setInstallDate(request.getInstallDate());
        e.setWarrantyExpiry(request.getWarrantyExpiry());
        e.setLastServicedAt(request.getLastServicedAt());
        e.setNextServiceDue(request.getNextServiceDue());
        if (request.getStatus() != null) e.setStatus(request.getStatus());
        e.setNotes(request.getNotes());
        return mapper.toResponse(assetRepo.save(e));
    }

    @Override @Transactional
    public void deleteAsset(Long id) {
        if (!assetRepo.existsById(id)) throw new ResourceNotFoundException("Asset", id);
        assetRepo.deleteById(id);
    }

    // ── Work Orders ────────────────────────────────────────────────────────────

    @Override @Transactional(readOnly = true)
    public List<WorkOrderResponse> getAllWorkOrders() {
        return workOrderRepo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public WorkOrderResponse getWorkOrderById(Long id) {
        return workOrderRepo.findById(id).map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("WorkOrder", id));
    }

    @Override @Transactional(readOnly = true)
    public List<WorkOrderResponse> getWorkOrdersByHotel(Long hotelId) {
        return workOrderRepo.findByHotelId(hotelId).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public List<WorkOrderResponse> getWorkOrdersByStatus(String status) {
        return workOrderRepo.findByStatus(status).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public List<WorkOrderResponse> getWorkOrdersByTechnician(Long technicianId) {
        return workOrderRepo.findByAssignedTo(technicianId).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional
    public WorkOrderResponse createWorkOrder(WorkOrderRequest request) {
        return mapper.toResponse(workOrderRepo.save(mapper.toEntity(request)));
    }

    @Override @Transactional
    public WorkOrderResponse updateWorkOrder(Long id, WorkOrderRequest request) {
        MaintWorkOrder e = workOrderRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("WorkOrder", id));
        e.setHotelId(request.getHotelId());
        e.setWoNumber(request.getWoNumber());
        e.setSource(request.getSource());
        e.setReportedBy(request.getReportedBy());
        e.setAssetId(request.getAssetId());
        e.setLocationType(request.getLocationType());
        e.setLocationRef(request.getLocationRef());
        e.setIssueCategory(request.getIssueCategory());
        e.setTitle(request.getTitle());
        e.setDescription(request.getDescription());
        if (request.getPriority() != null) e.setPriority(request.getPriority());
        if (request.getStatus() != null) e.setStatus(request.getStatus());
        e.setAssignedTo(request.getAssignedTo());
        e.setAssignedBy(request.getAssignedBy());
        if (request.getAssignedAt() != null) e.setAssignedAt(request.getAssignedAt());
        e.setScheduledDate(request.getScheduledDate());
        e.setScheduledStart(request.getScheduledStart());
        if (request.getStartedAt() != null) e.setStartedAt(request.getStartedAt());
        if (request.getCompletedAt() != null) e.setCompletedAt(request.getCompletedAt());
        if (request.getTimeSpentMinutes() != null) e.setTimeSpentMinutes(request.getTimeSpentMinutes());
        if (request.getResolutionNotes() != null) e.setResolutionNotes(request.getResolutionNotes());
        if (request.getVerifiedBy() != null) e.setVerifiedBy(request.getVerifiedBy());
        if (request.getVerifiedAt() != null) e.setVerifiedAt(request.getVerifiedAt());
        e.setSlaDueAt(request.getSlaDueAt());
        return mapper.toResponse(workOrderRepo.save(e));
    }

    @Override @Transactional
    public void deleteWorkOrder(Long id) {
        if (!workOrderRepo.existsById(id)) throw new ResourceNotFoundException("WorkOrder", id);
        workOrderRepo.deleteById(id);
    }

    // ── Work Order Skill Requirements ──────────────────────────────────────────

    @Override @Transactional(readOnly = true)
    public List<WorkOrderSkillReqResponse> getAllSkillReqs() {
        return workOrderSkillReqRepo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public WorkOrderSkillReqResponse getSkillReqById(Long id) {
        return workOrderSkillReqRepo.findById(id).map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("WorkOrderSkillReq", id));
    }

    @Override @Transactional(readOnly = true)
    public List<WorkOrderSkillReqResponse> getSkillReqsByWorkOrder(Long workOrderId) {
        return workOrderSkillReqRepo.findByWorkOrderId(workOrderId).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional
    public WorkOrderSkillReqResponse createSkillReq(WorkOrderSkillReqRequest request) {
        return mapper.toResponse(workOrderSkillReqRepo.save(mapper.toEntity(request)));
    }

    @Override @Transactional
    public WorkOrderSkillReqResponse updateSkillReq(Long id, WorkOrderSkillReqRequest request) {
        MaintWorkOrderSkillReq e = workOrderSkillReqRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("WorkOrderSkillReq", id));
        e.setWorkOrderId(request.getWorkOrderId());
        e.setSkillCategory(request.getSkillCategory());
        e.setMinProficiency(request.getMinProficiency());
        if (request.getRequired() != null) e.setRequired(request.getRequired());
        return mapper.toResponse(workOrderSkillReqRepo.save(e));
    }

    @Override @Transactional
    public void deleteSkillReq(Long id) {
        if (!workOrderSkillReqRepo.existsById(id)) throw new ResourceNotFoundException("WorkOrderSkillReq", id);
        workOrderSkillReqRepo.deleteById(id);
    }

    // ── PM Schedules ───────────────────────────────────────────────────────────

    @Override @Transactional(readOnly = true)
    public List<PmScheduleResponse> getAllPmSchedules() {
        return pmScheduleRepo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public PmScheduleResponse getPmScheduleById(Long id) {
        return pmScheduleRepo.findById(id).map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("PmSchedule", id));
    }

    @Override @Transactional(readOnly = true)
    public List<PmScheduleResponse> getPmSchedulesByHotel(Long hotelId) {
        return pmScheduleRepo.findByHotelId(hotelId).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional
    public PmScheduleResponse createPmSchedule(PmScheduleRequest request) {
        return mapper.toResponse(pmScheduleRepo.save(mapper.toEntity(request)));
    }

    @Override @Transactional
    public PmScheduleResponse updatePmSchedule(Long id, PmScheduleRequest request) {
        MaintPmSchedule e = pmScheduleRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PmSchedule", id));
        e.setHotelId(request.getHotelId());
        e.setAssetId(request.getAssetId());
        e.setAssetTypeTarget(request.getAssetTypeTarget());
        e.setScheduleName(request.getScheduleName());
        e.setDescription(request.getDescription());
        e.setRequiredSkill(request.getRequiredSkill());
        e.setFrequencyType(request.getFrequencyType());
        e.setFrequencyValue(request.getFrequencyValue());
        e.setDayOfWeek(request.getDayOfWeek());
        e.setDayOfMonth(request.getDayOfMonth());
        e.setEstimatedDurationMin(request.getEstimatedDurationMin());
        e.setPreferredTechnicianId(request.getPreferredTechnicianId());
        if (request.getRequiresBlockout() != null) e.setRequiresBlockout(request.getRequiresBlockout());
        if (request.getBlockoutHours() != null) e.setBlockoutHours(request.getBlockoutHours());
        if (request.getActive() != null) e.setActive(request.getActive());
        e.setNextDueDate(request.getNextDueDate());
        return mapper.toResponse(pmScheduleRepo.save(e));
    }

    @Override @Transactional
    public void deletePmSchedule(Long id) {
        if (!pmScheduleRepo.existsById(id)) throw new ResourceNotFoundException("PmSchedule", id);
        pmScheduleRepo.deleteById(id);
    }

    // ── PM Checklist Items ─────────────────────────────────────────────────────

    @Override @Transactional(readOnly = true)
    public List<PmChecklistItemResponse> getAllChecklistItems() {
        return pmChecklistItemRepo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public PmChecklistItemResponse getChecklistItemById(Long id) {
        return pmChecklistItemRepo.findById(id).map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("PmChecklistItem", id));
    }

    @Override @Transactional(readOnly = true)
    public List<PmChecklistItemResponse> getChecklistItemsBySchedule(Long scheduleId) {
        return pmChecklistItemRepo.findByScheduleIdOrderByStepNumber(scheduleId).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional
    public PmChecklistItemResponse createChecklistItem(PmChecklistItemRequest request) {
        return mapper.toResponse(pmChecklistItemRepo.save(mapper.toEntity(request)));
    }

    @Override @Transactional
    public PmChecklistItemResponse updateChecklistItem(Long id, PmChecklistItemRequest request) {
        MaintPmChecklistItem e = pmChecklistItemRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PmChecklistItem", id));
        e.setScheduleId(request.getScheduleId());
        e.setStepNumber(request.getStepNumber());
        e.setInstruction(request.getInstruction());
        if (request.getRequired() != null) e.setRequired(request.getRequired());
        if (request.getActive() != null) e.setActive(request.getActive());
        return mapper.toResponse(pmChecklistItemRepo.save(e));
    }

    @Override @Transactional
    public void deleteChecklistItem(Long id) {
        if (!pmChecklistItemRepo.existsById(id)) throw new ResourceNotFoundException("PmChecklistItem", id);
        pmChecklistItemRepo.deleteById(id);
    }

    // ── PM Executions ──────────────────────────────────────────────────────────

    @Override @Transactional(readOnly = true)
    public List<PmExecutionResponse> getAllPmExecutions() {
        return pmExecutionRepo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public PmExecutionResponse getPmExecutionById(Long id) {
        return pmExecutionRepo.findById(id).map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("PmExecution", id));
    }

    @Override @Transactional(readOnly = true)
    public List<PmExecutionResponse> getPmExecutionsBySchedule(Long scheduleId) {
        return pmExecutionRepo.findByScheduleId(scheduleId).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public List<PmExecutionResponse> getPmExecutionsByStatus(String status) {
        return pmExecutionRepo.findByStatus(status).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional
    public PmExecutionResponse createPmExecution(PmExecutionRequest request) {
        return mapper.toResponse(pmExecutionRepo.save(mapper.toEntity(request)));
    }

    @Override @Transactional
    public PmExecutionResponse updatePmExecution(Long id, PmExecutionRequest request) {
        MaintPmExecution e = pmExecutionRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PmExecution", id));
        e.setAssignedTo(request.getAssignedTo());
        e.setPlannedDate(request.getPlannedDate());
        e.setActualStart(request.getActualStart());
        e.setActualEnd(request.getActualEnd());
        e.setTimeSpentMinutes(request.getTimeSpentMinutes());
        if (request.getStatus() != null) e.setStatus(request.getStatus());
        if (request.getChecklistCompleted() != null) e.setChecklistCompleted(request.getChecklistCompleted());
        e.setOverallResult(request.getOverallResult());
        e.setNotes(request.getNotes());
        e.setApprovedBy(request.getApprovedBy());
        e.setApprovedAt(request.getApprovedAt());
        return mapper.toResponse(pmExecutionRepo.save(e));
    }

    @Override @Transactional
    public void deletePmExecution(Long id) {
        if (!pmExecutionRepo.existsById(id)) throw new ResourceNotFoundException("PmExecution", id);
        pmExecutionRepo.deleteById(id);
    }

    // ── PM Checklist Results ───────────────────────────────────────────────────

    @Override @Transactional(readOnly = true)
    public List<PmChecklistResultResponse> getAllChecklistResults() {
        return pmChecklistResultRepo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public PmChecklistResultResponse getChecklistResultById(Long id) {
        return pmChecklistResultRepo.findById(id).map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("PmChecklistResult", id));
    }

    @Override @Transactional(readOnly = true)
    public List<PmChecklistResultResponse> getResultsByExecution(Long executionId) {
        return pmChecklistResultRepo.findByExecutionId(executionId).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional
    public PmChecklistResultResponse createChecklistResult(PmChecklistResultRequest request) {
        return mapper.toResponse(pmChecklistResultRepo.save(mapper.toEntity(request)));
    }

    @Override @Transactional
    public PmChecklistResultResponse updateChecklistResult(Long id, PmChecklistResultRequest request) {
        MaintPmChecklistResult e = pmChecklistResultRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PmChecklistResult", id));
        e.setExecutionId(request.getExecutionId());
        e.setItemId(request.getItemId());
        if (request.getCompleted() != null) e.setCompleted(request.getCompleted());
        e.setResultNotes(request.getResultNotes());
        e.setPhotoUrl(request.getPhotoUrl());
        return mapper.toResponse(pmChecklistResultRepo.save(e));
    }

    @Override @Transactional
    public void deleteChecklistResult(Long id) {
        if (!pmChecklistResultRepo.existsById(id)) throw new ResourceNotFoundException("PmChecklistResult", id);
        pmChecklistResultRepo.deleteById(id);
    }

    // ── Calendar Blocks ────────────────────────────────────────────────────────

    @Override @Transactional(readOnly = true)
    public List<CalendarBlockResponse> getAllCalendarBlocks() {
        return calendarBlockRepo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public CalendarBlockResponse getCalendarBlockById(Long id) {
        return calendarBlockRepo.findById(id).map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("CalendarBlock", id));
    }

    @Override @Transactional(readOnly = true)
    public List<CalendarBlockResponse> getCalendarBlocksByHotel(Long hotelId) {
        return calendarBlockRepo.findByHotelId(hotelId).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public List<CalendarBlockResponse> getCalendarBlocksByRoom(String roomNumber) {
        return calendarBlockRepo.findByRoomNumber(roomNumber).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public List<CalendarBlockResponse> getActiveCalendarBlocks(Long hotelId) {
        return calendarBlockRepo.findByHotelIdAndStatus(hotelId, "ACTIVE").stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional
    public CalendarBlockResponse createCalendarBlock(CalendarBlockRequest request) {
        return mapper.toResponse(calendarBlockRepo.save(mapper.toEntity(request)));
    }

    @Override @Transactional
    public CalendarBlockResponse updateCalendarBlock(Long id, CalendarBlockRequest request) {
        MaintCalendarBlock e = calendarBlockRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("CalendarBlock", id));
        e.setBlockType(request.getBlockType());
        e.setRoomNumber(request.getRoomNumber());
        e.setAssetId(request.getAssetId());
        e.setAreaRef(request.getAreaRef());
        e.setBlockedFrom(request.getBlockedFrom());
        e.setBlockedTo(request.getBlockedTo());
        e.setReason(request.getReason());
        e.setWorkOrderId(request.getWorkOrderId());
        e.setPmExecutionId(request.getPmExecutionId());
        if (request.getStatus() != null) e.setStatus(request.getStatus());
        e.setBlockedBy(request.getBlockedBy());
        return mapper.toResponse(calendarBlockRepo.save(e));
    }

    @Override @Transactional
    public void deleteCalendarBlock(Long id) {
        if (!calendarBlockRepo.existsById(id)) throw new ResourceNotFoundException("CalendarBlock", id);
        calendarBlockRepo.deleteById(id);
    }

    // ── Parts Requests ─────────────────────────────────────────────────────────

    @Override @Transactional(readOnly = true)
    public List<PartsItemResponse> getAllPartsRequests() {
        return partsRequestRepo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public PartsItemResponse getPartsRequestById(Long id) {
        return partsRequestRepo.findById(id).map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("PartsRequest", id));
    }

    @Override @Transactional(readOnly = true)
    public List<PartsItemResponse> getPartsByWorkOrder(Long workOrderId) {
        return partsRequestRepo.findByWorkOrderId(workOrderId).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public List<PartsItemResponse> getPartsByExecution(Long pmExecutionId) {
        return partsRequestRepo.findByPmExecutionId(pmExecutionId).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional
    public PartsItemResponse createPartsRequest(PartsItemRequest request) {
        return mapper.toResponse(partsRequestRepo.save(mapper.toEntity(request)));
    }

    @Override @Transactional
    public PartsItemResponse updatePartsRequest(Long id, PartsItemRequest request) {
        MaintPartsRequest e = partsRequestRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PartsRequest", id));
        e.setWorkOrderId(request.getWorkOrderId());
        e.setPmExecutionId(request.getPmExecutionId());
        e.setPartName(request.getPartName());
        e.setPartNumber(request.getPartNumber());
        e.setQuantityNeeded(request.getQuantityNeeded());
        e.setUnit(request.getUnit());
        e.setCostEstimate(request.getCostEstimate());
        if (request.getStatus() != null) e.setStatus(request.getStatus());
        e.setRequestedBy(request.getRequestedBy());
        e.setApprovedBy(request.getApprovedBy());
        return mapper.toResponse(partsRequestRepo.save(e));
    }

    @Override @Transactional
    public void deletePartsRequest(Long id) {
        if (!partsRequestRepo.existsById(id)) throw new ResourceNotFoundException("PartsRequest", id);
        partsRequestRepo.deleteById(id);
    }

    // ── SLA Rules ──────────────────────────────────────────────────────────────

    @Override @Transactional(readOnly = true)
    public SlaRuleResponse getSlaRuleById(Long id) {
        return slaRuleRepo.findById(id).map(mapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("SlaRule", id));
    }

    @Override @Transactional(readOnly = true)
    public List<SlaRuleResponse> getAllSlaRules() {
        return slaRuleRepo.findAll().stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional(readOnly = true)
    public List<SlaRuleResponse> getSlaRulesByHotel(Long hotelId) {
        return slaRuleRepo.findByHotelId(hotelId).stream().map(mapper::toResponse).collect(Collectors.toList());
    }

    @Override @Transactional
    public SlaRuleResponse createSlaRule(SlaRuleRequest request) {
        return mapper.toResponse(slaRuleRepo.save(mapper.toEntity(request)));
    }

    @Override @Transactional
    public SlaRuleResponse updateSlaRule(Long id, SlaRuleRequest request) {
        MaintSlaRule e = slaRuleRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SlaRule", id));
        e.setHotelId(request.getHotelId());
        e.setPriority(request.getPriority());
        e.setIssueCategory(request.getIssueCategory());
        e.setResponseMinutes(request.getResponseMinutes());
        e.setResolutionMinutes(request.getResolutionMinutes());
        e.setEscalateTo(request.getEscalateTo());
        if (request.getActive() != null) e.setActive(request.getActive());
        return mapper.toResponse(slaRuleRepo.save(e));
    }

    @Override @Transactional
    public void deleteSlaRule(Long id) {
        if (!slaRuleRepo.existsById(id)) throw new ResourceNotFoundException("SlaRule", id);
        slaRuleRepo.deleteById(id);
    }
}
