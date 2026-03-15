package com.example.mapper;

import com.example.dto.maint.request.*;
import com.example.dto.maint.response.*;
import com.example.model.hk.*;
import com.example.model.maint.*;
import org.springframework.stereotype.Component;

@Component
public class MaintenanceMapper {

    // ── Technician ─────────────────────────────────────────────────────────────

    public MaintTechnician toEntity(TechnicianRequest r) {
        MaintTechnician e = new MaintTechnician();
        e.setHotelId(r.getHotelId());
        e.setStaffId(r.getStaffId());
        e.setEmployeeCode(r.getEmployeeCode());
        e.setFirstName(r.getFirstName());
        e.setLastName(r.getLastName());
        e.setTrade(r.getTrade());
        e.setLicenseNumber(r.getLicenseNumber());
        e.setLicenseExpiry(r.getLicenseExpiry());
        e.setPhone(r.getPhone());
        e.setEmail(r.getEmail());
        if (r.getStatus() != null) e.setStatus(r.getStatus());
        e.setHireDate(r.getHireDate());
        if (r.getOnboardingStatus() != null) e.setOnboardingStatus(r.getOnboardingStatus());
        e.setNotes(r.getNotes());
        return e;
    }

    public TechnicianResponse toResponse(MaintTechnician e) {
        TechnicianResponse r = new TechnicianResponse();
        r.setTechnicianId(e.getTechnicianId());
        r.setHotelId(e.getHotelId());
        r.setStaffId(e.getStaffId());
        r.setEmployeeCode(e.getEmployeeCode());
        r.setFirstName(e.getFirstName());
        r.setLastName(e.getLastName());
        r.setTrade(e.getTrade());
        r.setLicenseNumber(e.getLicenseNumber());
        r.setLicenseExpiry(e.getLicenseExpiry());
        r.setPhone(e.getPhone());
        r.setEmail(e.getEmail());
        r.setStatus(e.getStatus());
        r.setHireDate(e.getHireDate());
        r.setOnboardingStatus(e.getOnboardingStatus());
        r.setOnboardingCompletedAt(e.getOnboardingCompletedAt());
        r.setNotes(e.getNotes());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        return r;
    }

    // ── Technician Skill ───────────────────────────────────────────────────────

    public MaintTechnicianSkill toEntity(TechnicianSkillRequest r) {
        MaintTechnicianSkill e = new MaintTechnicianSkill();
        e.setTechnicianId(r.getTechnicianId());
        e.setSkillCategory(r.getSkillCategory());
        e.setSkillName(r.getSkillName());
        e.setProficiencyLevel(r.getProficiencyLevel());
        e.setCertified(r.getCertified());
        e.setCertNumber(r.getCertNumber());
        e.setCertExpiry(r.getCertExpiry());
        return e;
    }

    public TechnicianSkillResponse toResponse(MaintTechnicianSkill e) {
        TechnicianSkillResponse r = new TechnicianSkillResponse();
        r.setSkillId(e.getSkillId());
        r.setTechnicianId(e.getTechnicianId());
        r.setSkillCategory(e.getSkillCategory());
        r.setSkillName(e.getSkillName());
        r.setProficiencyLevel(e.getProficiencyLevel());
        r.setCertified(e.getCertified());
        r.setCertNumber(e.getCertNumber());
        r.setCertExpiry(e.getCertExpiry());
        r.setCreatedAt(e.getCreatedAt());
        return r;
    }

    // ── Technician Capacity ────────────────────────────────────────────────────

    public MaintTechnicianCapacity toEntity(TechnicianCapacityRequest r) {
        MaintTechnicianCapacity e = new MaintTechnicianCapacity();
        e.setTechnicianId(r.getTechnicianId());
        if (r.getMaxHoursPerDay() != null) e.setMaxHoursPerDay(r.getMaxHoursPerDay());
        if (r.getMaxJobsPerDay() != null) e.setMaxJobsPerDay(r.getMaxJobsPerDay());
        if (r.getAvgTravelBufferMin() != null) e.setAvgTravelBufferMin(r.getAvgTravelBufferMin());
        e.setEffectiveFrom(r.getEffectiveFrom());
        e.setEffectiveTo(r.getEffectiveTo());
        return e;
    }

    public TechnicianCapacityResponse toResponse(MaintTechnicianCapacity e) {
        TechnicianCapacityResponse r = new TechnicianCapacityResponse();
        r.setCapacityId(e.getCapacityId());
        r.setTechnicianId(e.getTechnicianId());
        r.setMaxHoursPerDay(e.getMaxHoursPerDay());
        r.setMaxJobsPerDay(e.getMaxJobsPerDay());
        r.setAvgTravelBufferMin(e.getAvgTravelBufferMin());
        r.setEffectiveFrom(e.getEffectiveFrom());
        r.setEffectiveTo(e.getEffectiveTo());
        r.setCreatedAt(e.getCreatedAt());
        return r;
    }

    // ── Technician Schedule ────────────────────────────────────────────────────

    public MaintTechnicianSchedule toEntity(TechnicianScheduleRequest r) {
        MaintTechnicianSchedule e = new MaintTechnicianSchedule();
        e.setTechnicianId(r.getTechnicianId());
        e.setWorkDate(r.getWorkDate());
        e.setShiftStart(r.getShiftStart());
        e.setShiftEnd(r.getShiftEnd());
        e.setAvailableMinutes(r.getAvailableMinutes());
        if (r.getStatus() != null) e.setStatus(r.getStatus());
        e.setNotes(r.getNotes());
        return e;
    }

    public TechnicianScheduleResponse toResponse(MaintTechnicianSchedule e) {
        TechnicianScheduleResponse r = new TechnicianScheduleResponse();
        r.setScheduleId(e.getScheduleId());
        r.setTechnicianId(e.getTechnicianId());
        r.setWorkDate(e.getWorkDate());
        r.setShiftStart(e.getShiftStart());
        r.setShiftEnd(e.getShiftEnd());
        r.setAvailableMinutes(e.getAvailableMinutes());
        r.setStatus(e.getStatus());
        r.setNotes(e.getNotes());
        r.setCreatedAt(e.getCreatedAt());
        return r;
    }

    // ── Onboarding Step ────────────────────────────────────────────────────────

    public MaintOnboardingStep toEntity(OnboardingStepRequest r) {
        MaintOnboardingStep e = new MaintOnboardingStep();
        e.setHotelId(r.getHotelId());
        e.setStepName(r.getStepName());
        e.setStepDescription(r.getStepDescription());
        if (r.getRequired() != null) e.setRequired(r.getRequired());
        e.setStepOrder(r.getStepOrder());
        if (r.getActive() != null) e.setActive(r.getActive());
        return e;
    }

    public OnboardingStepResponse toResponse(MaintOnboardingStep e) {
        OnboardingStepResponse r = new OnboardingStepResponse();
        r.setStepId(e.getStepId());
        r.setHotelId(e.getHotelId());
        r.setStepName(e.getStepName());
        r.setStepDescription(e.getStepDescription());
        r.setRequired(e.getRequired());
        r.setStepOrder(e.getStepOrder());
        r.setActive(e.getActive());
        return r;
    }

    // ── Onboarding Progress ────────────────────────────────────────────────────

    public MaintOnboardingProgress toEntity(OnboardingProgressRequest r) {
        MaintOnboardingProgress e = new MaintOnboardingProgress();
        e.setTechnicianId(r.getTechnicianId());
        e.setStepId(r.getStepId());
        if (r.getStatus() != null) e.setStatus(r.getStatus());
        e.setCompletedAt(r.getCompletedAt());
        e.setCompletedBy(r.getCompletedBy());
        e.setNotes(r.getNotes());
        return e;
    }

    public OnboardingProgressResponse toResponse(MaintOnboardingProgress e) {
        OnboardingProgressResponse r = new OnboardingProgressResponse();
        r.setProgressId(e.getProgressId());
        r.setTechnicianId(e.getTechnicianId());
        r.setStepId(e.getStepId());
        r.setStatus(e.getStatus());
        r.setCompletedAt(e.getCompletedAt());
        r.setCompletedBy(e.getCompletedBy());
        r.setNotes(e.getNotes());
        return r;
    }

    // ── Asset ──────────────────────────────────────────────────────────────────

    public MaintAsset toEntity(AssetRequest r) {
        MaintAsset e = new MaintAsset();
        e.setHotelId(r.getHotelId());
        e.setAssetCode(r.getAssetCode());
        e.setAssetName(r.getAssetName());
        e.setAssetType(r.getAssetType());
        e.setLocationType(r.getLocationType());
        e.setLocationRef(r.getLocationRef());
        e.setManufacturer(r.getManufacturer());
        e.setModelNumber(r.getModelNumber());
        e.setSerialNumber(r.getSerialNumber());
        e.setInstallDate(r.getInstallDate());
        e.setWarrantyExpiry(r.getWarrantyExpiry());
        e.setLastServicedAt(r.getLastServicedAt());
        e.setNextServiceDue(r.getNextServiceDue());
        if (r.getStatus() != null) e.setStatus(r.getStatus());
        e.setNotes(r.getNotes());
        return e;
    }

    public AssetResponse toResponse(MaintAsset e) {
        AssetResponse r = new AssetResponse();
        r.setAssetId(e.getAssetId());
        r.setHotelId(e.getHotelId());
        r.setAssetCode(e.getAssetCode());
        r.setAssetName(e.getAssetName());
        r.setAssetType(e.getAssetType());
        r.setLocationType(e.getLocationType());
        r.setLocationRef(e.getLocationRef());
        r.setManufacturer(e.getManufacturer());
        r.setModelNumber(e.getModelNumber());
        r.setSerialNumber(e.getSerialNumber());
        r.setInstallDate(e.getInstallDate());
        r.setWarrantyExpiry(e.getWarrantyExpiry());
        r.setLastServicedAt(e.getLastServicedAt());
        r.setNextServiceDue(e.getNextServiceDue());
        r.setStatus(e.getStatus());
        r.setNotes(e.getNotes());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        return r;
    }

    // ── Work Order ─────────────────────────────────────────────────────────────

    public MaintWorkOrder toEntity(WorkOrderRequest r) {
        MaintWorkOrder e = new MaintWorkOrder();
        e.setHotelId(r.getHotelId());
        e.setWoNumber(r.getWoNumber());
        e.setSource(r.getSource());
        e.setReportedBy(r.getReportedBy());
        e.setAssetId(r.getAssetId());
        e.setLocationType(r.getLocationType());
        e.setLocationRef(r.getLocationRef());
        e.setIssueCategory(r.getIssueCategory());
        e.setTitle(r.getTitle());
        e.setDescription(r.getDescription());
        if (r.getPriority() != null) e.setPriority(r.getPriority());
        if (r.getStatus() != null) e.setStatus(r.getStatus());
        e.setAssignedTo(r.getAssignedTo());
        e.setAssignedBy(r.getAssignedBy());
        if (r.getAssignedAt() != null) e.setAssignedAt(r.getAssignedAt());
        e.setScheduledDate(r.getScheduledDate());
        e.setScheduledStart(r.getScheduledStart());
        if (r.getStartedAt() != null) e.setStartedAt(r.getStartedAt());
        if (r.getCompletedAt() != null) e.setCompletedAt(r.getCompletedAt());
        if (r.getTimeSpentMinutes() != null) e.setTimeSpentMinutes(r.getTimeSpentMinutes());
        if (r.getResolutionNotes() != null) e.setResolutionNotes(r.getResolutionNotes());
        if (r.getVerifiedBy() != null) e.setVerifiedBy(r.getVerifiedBy());
        if (r.getVerifiedAt() != null) e.setVerifiedAt(r.getVerifiedAt());
        e.setSlaDueAt(r.getSlaDueAt());
        return e;
    }

    public WorkOrderResponse toResponse(MaintWorkOrder e) {
        WorkOrderResponse r = new WorkOrderResponse();
        r.setWorkOrderId(e.getWorkOrderId());
        r.setHotelId(e.getHotelId());
        r.setWoNumber(e.getWoNumber());
        r.setSource(e.getSource());
        r.setReportedBy(e.getReportedBy());
        r.setAssetId(e.getAssetId());
        r.setLocationType(e.getLocationType());
        r.setLocationRef(e.getLocationRef());
        r.setIssueCategory(e.getIssueCategory());
        r.setTitle(e.getTitle());
        r.setDescription(e.getDescription());
        r.setPriority(e.getPriority());
        r.setStatus(e.getStatus());
        r.setAssignedTo(e.getAssignedTo());
        r.setAssignedAt(e.getAssignedAt());
        r.setAssignedBy(e.getAssignedBy());
        r.setScheduledDate(e.getScheduledDate());
        r.setScheduledStart(e.getScheduledStart());
        r.setStartedAt(e.getStartedAt());
        r.setCompletedAt(e.getCompletedAt());
        r.setTimeSpentMinutes(e.getTimeSpentMinutes());
        r.setResolutionNotes(e.getResolutionNotes());
        r.setVerifiedBy(e.getVerifiedBy());
        r.setVerifiedAt(e.getVerifiedAt());
        r.setSlaDueAt(e.getSlaDueAt());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        return r;
    }

    // ── Work Order Skill Req ───────────────────────────────────────────────────

    public MaintWorkOrderSkillReq toEntity(WorkOrderSkillReqRequest r) {
        MaintWorkOrderSkillReq e = new MaintWorkOrderSkillReq();
        e.setWorkOrderId(r.getWorkOrderId());
        e.setSkillCategory(r.getSkillCategory());
        e.setMinProficiency(r.getMinProficiency());
        if (r.getRequired() != null) e.setRequired(r.getRequired());
        return e;
    }

    public WorkOrderSkillReqResponse toResponse(MaintWorkOrderSkillReq e) {
        WorkOrderSkillReqResponse r = new WorkOrderSkillReqResponse();
        r.setReqId(e.getReqId());
        r.setWorkOrderId(e.getWorkOrderId());
        r.setSkillCategory(e.getSkillCategory());
        r.setMinProficiency(e.getMinProficiency());
        r.setRequired(e.getRequired());
        return r;
    }

    // ── PM Schedule ────────────────────────────────────────────────────────────

    public MaintPmSchedule toEntity(PmScheduleRequest r) {
        MaintPmSchedule e = new MaintPmSchedule();
        e.setHotelId(r.getHotelId());
        e.setAssetId(r.getAssetId());
        e.setAssetTypeTarget(r.getAssetTypeTarget());
        e.setScheduleName(r.getScheduleName());
        e.setDescription(r.getDescription());
        e.setRequiredSkill(r.getRequiredSkill());
        e.setFrequencyType(r.getFrequencyType());
        e.setFrequencyValue(r.getFrequencyValue());
        e.setDayOfWeek(r.getDayOfWeek());
        e.setDayOfMonth(r.getDayOfMonth());
        e.setEstimatedDurationMin(r.getEstimatedDurationMin());
        e.setPreferredTechnicianId(r.getPreferredTechnicianId());
        if (r.getRequiresBlockout() != null) e.setRequiresBlockout(r.getRequiresBlockout());
        if (r.getBlockoutHours() != null) e.setBlockoutHours(r.getBlockoutHours());
        if (r.getActive() != null) e.setActive(r.getActive());
        e.setNextDueDate(r.getNextDueDate());
        return e;
    }

    public PmScheduleResponse toResponse(MaintPmSchedule e) {
        PmScheduleResponse r = new PmScheduleResponse();
        r.setScheduleId(e.getScheduleId());
        r.setHotelId(e.getHotelId());
        r.setAssetId(e.getAssetId());
        r.setAssetTypeTarget(e.getAssetTypeTarget());
        r.setScheduleName(e.getScheduleName());
        r.setDescription(e.getDescription());
        r.setRequiredSkill(e.getRequiredSkill());
        r.setFrequencyType(e.getFrequencyType());
        r.setFrequencyValue(e.getFrequencyValue());
        r.setDayOfWeek(e.getDayOfWeek());
        r.setDayOfMonth(e.getDayOfMonth());
        r.setEstimatedDurationMin(e.getEstimatedDurationMin());
        r.setPreferredTechnicianId(e.getPreferredTechnicianId());
        r.setRequiresBlockout(e.getRequiresBlockout());
        r.setBlockoutHours(e.getBlockoutHours());
        r.setActive(e.getActive());
        r.setLastExecutedAt(e.getLastExecutedAt());
        r.setNextDueDate(e.getNextDueDate());
        r.setCreatedAt(e.getCreatedAt());
        return r;
    }

    // ── PM Checklist Item ──────────────────────────────────────────────────────

    public MaintPmChecklistItem toEntity(PmChecklistItemRequest r) {
        MaintPmChecklistItem e = new MaintPmChecklistItem();
        e.setScheduleId(r.getScheduleId());
        e.setStepNumber(r.getStepNumber());
        e.setInstruction(r.getInstruction());
        if (r.getRequired() != null) e.setRequired(r.getRequired());
        if (r.getActive() != null) e.setActive(r.getActive());
        return e;
    }

    public PmChecklistItemResponse toResponse(MaintPmChecklistItem e) {
        PmChecklistItemResponse r = new PmChecklistItemResponse();
        r.setItemId(e.getItemId());
        r.setScheduleId(e.getScheduleId());
        r.setStepNumber(e.getStepNumber());
        r.setInstruction(e.getInstruction());
        r.setRequired(e.getRequired());
        r.setActive(e.getActive());
        return r;
    }

    // ── PM Execution ───────────────────────────────────────────────────────────

    public MaintPmExecution toEntity(PmExecutionRequest r) {
        MaintPmExecution e = new MaintPmExecution();
        e.setScheduleId(r.getScheduleId());
        e.setHotelId(r.getHotelId());
        e.setAssignedTo(r.getAssignedTo());
        e.setPlannedDate(r.getPlannedDate());
        e.setActualStart(r.getActualStart());
        e.setActualEnd(r.getActualEnd());
        e.setTimeSpentMinutes(r.getTimeSpentMinutes());
        if (r.getStatus() != null) e.setStatus(r.getStatus());
        if (r.getChecklistCompleted() != null) e.setChecklistCompleted(r.getChecklistCompleted());
        e.setOverallResult(r.getOverallResult());
        e.setNotes(r.getNotes());
        e.setApprovedBy(r.getApprovedBy());
        e.setApprovedAt(r.getApprovedAt());
        return e;
    }

    public PmExecutionResponse toResponse(MaintPmExecution e) {
        PmExecutionResponse r = new PmExecutionResponse();
        r.setExecutionId(e.getExecutionId());
        r.setScheduleId(e.getScheduleId());
        r.setHotelId(e.getHotelId());
        r.setAssignedTo(e.getAssignedTo());
        r.setPlannedDate(e.getPlannedDate());
        r.setActualStart(e.getActualStart());
        r.setActualEnd(e.getActualEnd());
        r.setTimeSpentMinutes(e.getTimeSpentMinutes());
        r.setStatus(e.getStatus());
        r.setChecklistCompleted(e.getChecklistCompleted());
        r.setOverallResult(e.getOverallResult());
        r.setNotes(e.getNotes());
        r.setApprovedBy(e.getApprovedBy());
        r.setApprovedAt(e.getApprovedAt());
        r.setCreatedAt(e.getCreatedAt());
        return r;
    }

    // ── PM Checklist Result ────────────────────────────────────────────────────

    public MaintPmChecklistResult toEntity(PmChecklistResultRequest r) {
        MaintPmChecklistResult e = new MaintPmChecklistResult();
        e.setExecutionId(r.getExecutionId());
        e.setItemId(r.getItemId());
        if (r.getCompleted() != null) e.setCompleted(r.getCompleted());
        e.setResultNotes(r.getResultNotes());
        e.setPhotoUrl(r.getPhotoUrl());
        return e;
    }

    public PmChecklistResultResponse toResponse(MaintPmChecklistResult e) {
        PmChecklistResultResponse r = new PmChecklistResultResponse();
        r.setResultId(e.getResultId());
        r.setExecutionId(e.getExecutionId());
        r.setItemId(e.getItemId());
        r.setCompleted(e.getCompleted());
        r.setResultNotes(e.getResultNotes());
        r.setPhotoUrl(e.getPhotoUrl());
        return r;
    }

    // ── Calendar Block ─────────────────────────────────────────────────────────

    public MaintCalendarBlock toEntity(CalendarBlockRequest r) {
        MaintCalendarBlock e = new MaintCalendarBlock();
        e.setHotelId(r.getHotelId());
        e.setBlockType(r.getBlockType());
        e.setRoomNumber(r.getRoomNumber());
        e.setAssetId(r.getAssetId());
        e.setAreaRef(r.getAreaRef());
        e.setBlockedFrom(r.getBlockedFrom());
        e.setBlockedTo(r.getBlockedTo());
        e.setReason(r.getReason());
        e.setWorkOrderId(r.getWorkOrderId());
        e.setPmExecutionId(r.getPmExecutionId());
        if (r.getStatus() != null) e.setStatus(r.getStatus());
        e.setBlockedBy(r.getBlockedBy());
        return e;
    }

    public CalendarBlockResponse toResponse(MaintCalendarBlock e) {
        CalendarBlockResponse r = new CalendarBlockResponse();
        r.setBlockId(e.getBlockId());
        r.setHotelId(e.getHotelId());
        r.setBlockType(e.getBlockType());
        r.setRoomNumber(e.getRoomNumber());
        r.setAssetId(e.getAssetId());
        r.setAreaRef(e.getAreaRef());
        r.setBlockedFrom(e.getBlockedFrom());
        r.setBlockedTo(e.getBlockedTo());
        r.setReason(e.getReason());
        r.setWorkOrderId(e.getWorkOrderId());
        r.setPmExecutionId(e.getPmExecutionId());
        r.setStatus(e.getStatus());
        r.setBlockedBy(e.getBlockedBy());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        return r;
    }

    // ── Parts Request ──────────────────────────────────────────────────────────

    public MaintPartsRequest toEntity(PartsItemRequest r) {
        MaintPartsRequest e = new MaintPartsRequest();
        e.setWorkOrderId(r.getWorkOrderId());
        e.setPmExecutionId(r.getPmExecutionId());
        e.setPartName(r.getPartName());
        e.setPartNumber(r.getPartNumber());
        e.setQuantityNeeded(r.getQuantityNeeded());
        e.setUnit(r.getUnit());
        e.setCostEstimate(r.getCostEstimate());
        if (r.getStatus() != null) e.setStatus(r.getStatus());
        e.setRequestedBy(r.getRequestedBy());
        e.setApprovedBy(r.getApprovedBy());
        return e;
    }

    public PartsItemResponse toResponse(MaintPartsRequest e) {
        PartsItemResponse r = new PartsItemResponse();
        r.setRequestId(e.getRequestId());
        r.setWorkOrderId(e.getWorkOrderId());
        r.setPmExecutionId(e.getPmExecutionId());
        r.setPartName(e.getPartName());
        r.setPartNumber(e.getPartNumber());
        r.setQuantityNeeded(e.getQuantityNeeded());
        r.setUnit(e.getUnit());
        r.setCostEstimate(e.getCostEstimate());
        r.setStatus(e.getStatus());
        r.setRequestedBy(e.getRequestedBy());
        r.setApprovedBy(e.getApprovedBy());
        r.setCreatedAt(e.getCreatedAt());
        return r;
    }

    // ── SLA Rule ───────────────────────────────────────────────────────────────

    public MaintSlaRule toEntity(SlaRuleRequest r) {
        MaintSlaRule e = new MaintSlaRule();
        e.setHotelId(r.getHotelId());
        e.setPriority(r.getPriority());
        e.setIssueCategory(r.getIssueCategory());
        e.setResponseMinutes(r.getResponseMinutes());
        e.setResolutionMinutes(r.getResolutionMinutes());
        e.setEscalateTo(r.getEscalateTo());
        if (r.getActive() != null) e.setActive(r.getActive());
        return e;
    }

    public SlaRuleResponse toResponse(MaintSlaRule e) {
        SlaRuleResponse r = new SlaRuleResponse();
        r.setRuleId(e.getRuleId());
        r.setHotelId(e.getHotelId());
        r.setPriority(e.getPriority());
        r.setIssueCategory(e.getIssueCategory());
        r.setResponseMinutes(e.getResponseMinutes());
        r.setResolutionMinutes(e.getResolutionMinutes());
        r.setEscalateTo(e.getEscalateTo());
        r.setActive(e.getActive());
        return r;
    }
}
