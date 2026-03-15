package com.example.service.maint;

import com.example.dto.maint.request.*;
import com.example.dto.maint.response.*;
import java.util.List;

public interface MaintenanceService {

    // Technician
    List<TechnicianResponse> getAllTechnicians();
    TechnicianResponse getTechnicianById(Long id);
    List<TechnicianResponse> getTechniciansByHotel(Long hotelId);
    List<TechnicianResponse> getTechniciansByStatus(String status);
    List<TechnicianResponse> getTechniciansByTrade(String trade);
    TechnicianResponse createTechnician(TechnicianRequest request);
    TechnicianResponse updateTechnician(Long id, TechnicianRequest request);
    void deleteTechnician(Long id);

    // Technician Skills
    List<TechnicianSkillResponse> getAllSkills();
    TechnicianSkillResponse getSkillById(Long id);
    List<TechnicianSkillResponse> getSkillsByTechnician(Long technicianId);
    TechnicianSkillResponse createSkill(TechnicianSkillRequest request);
    TechnicianSkillResponse updateSkill(Long id, TechnicianSkillRequest request);
    void deleteSkill(Long id);

    // Technician Capacity
    List<TechnicianCapacityResponse> getAllCapacity();
    TechnicianCapacityResponse getCapacityById(Long id);
    List<TechnicianCapacityResponse> getCapacityByTechnician(Long technicianId);
    TechnicianCapacityResponse createCapacity(TechnicianCapacityRequest request);
    TechnicianCapacityResponse updateCapacity(Long id, TechnicianCapacityRequest request);
    void deleteCapacity(Long id);

    // Technician Schedule
    List<TechnicianScheduleResponse> getAllSchedules();
    TechnicianScheduleResponse getScheduleById(Long id);
    List<TechnicianScheduleResponse> getScheduleByTechnician(Long technicianId);
    TechnicianScheduleResponse createSchedule(TechnicianScheduleRequest request);
    TechnicianScheduleResponse updateSchedule(Long id, TechnicianScheduleRequest request);
    void deleteSchedule(Long id);

    // Onboarding Steps
    List<OnboardingStepResponse> getAllOnboardingSteps();
    OnboardingStepResponse getOnboardingStepById(Long id);
    List<OnboardingStepResponse> getOnboardingStepsByHotel(Long hotelId);
    OnboardingStepResponse createOnboardingStep(OnboardingStepRequest request);
    OnboardingStepResponse updateOnboardingStep(Long id, OnboardingStepRequest request);
    void deleteOnboardingStep(Long id);

    // Onboarding Progress
    List<OnboardingProgressResponse> getAllProgress();
    OnboardingProgressResponse getProgressById(Long id);
    List<OnboardingProgressResponse> getProgressByTechnician(Long technicianId);
    OnboardingProgressResponse createProgress(OnboardingProgressRequest request);
    OnboardingProgressResponse updateProgress(Long id, OnboardingProgressRequest request);
    void deleteProgress(Long id);

    // Assets
    List<AssetResponse> getAllAssets();
    AssetResponse getAssetById(Long id);
    List<AssetResponse> getAssetsByHotel(Long hotelId);
    List<AssetResponse> getAssetsByStatus(String status);
    AssetResponse createAsset(AssetRequest request);
    AssetResponse updateAsset(Long id, AssetRequest request);
    void deleteAsset(Long id);

    // Work Orders
    List<WorkOrderResponse> getAllWorkOrders();
    WorkOrderResponse getWorkOrderById(Long id);
    List<WorkOrderResponse> getWorkOrdersByHotel(Long hotelId);
    List<WorkOrderResponse> getWorkOrdersByStatus(String status);
    List<WorkOrderResponse> getWorkOrdersByTechnician(Long technicianId);
    WorkOrderResponse createWorkOrder(WorkOrderRequest request);
    WorkOrderResponse updateWorkOrder(Long id, WorkOrderRequest request);
    void deleteWorkOrder(Long id);

    // Work Order Skill Requirements
    List<WorkOrderSkillReqResponse> getAllSkillReqs();
    WorkOrderSkillReqResponse getSkillReqById(Long id);
    List<WorkOrderSkillReqResponse> getSkillReqsByWorkOrder(Long workOrderId);
    WorkOrderSkillReqResponse createSkillReq(WorkOrderSkillReqRequest request);
    WorkOrderSkillReqResponse updateSkillReq(Long id, WorkOrderSkillReqRequest request);
    void deleteSkillReq(Long id);

    // PM Schedules
    List<PmScheduleResponse> getAllPmSchedules();
    PmScheduleResponse getPmScheduleById(Long id);
    List<PmScheduleResponse> getPmSchedulesByHotel(Long hotelId);
    PmScheduleResponse createPmSchedule(PmScheduleRequest request);
    PmScheduleResponse updatePmSchedule(Long id, PmScheduleRequest request);
    void deletePmSchedule(Long id);

    // PM Checklist Items
    List<PmChecklistItemResponse> getAllChecklistItems();
    PmChecklistItemResponse getChecklistItemById(Long id);
    List<PmChecklistItemResponse> getChecklistItemsBySchedule(Long scheduleId);
    PmChecklistItemResponse createChecklistItem(PmChecklistItemRequest request);
    PmChecklistItemResponse updateChecklistItem(Long id, PmChecklistItemRequest request);
    void deleteChecklistItem(Long id);

    // PM Executions
    List<PmExecutionResponse> getAllPmExecutions();
    PmExecutionResponse getPmExecutionById(Long id);
    List<PmExecutionResponse> getPmExecutionsBySchedule(Long scheduleId);
    List<PmExecutionResponse> getPmExecutionsByStatus(String status);
    PmExecutionResponse createPmExecution(PmExecutionRequest request);
    PmExecutionResponse updatePmExecution(Long id, PmExecutionRequest request);
    void deletePmExecution(Long id);

    // PM Checklist Results
    List<PmChecklistResultResponse> getAllChecklistResults();
    PmChecklistResultResponse getChecklistResultById(Long id);
    List<PmChecklistResultResponse> getResultsByExecution(Long executionId);
    PmChecklistResultResponse createChecklistResult(PmChecklistResultRequest request);
    PmChecklistResultResponse updateChecklistResult(Long id, PmChecklistResultRequest request);
    void deleteChecklistResult(Long id);

    // Calendar Blocks
    List<CalendarBlockResponse> getAllCalendarBlocks();
    CalendarBlockResponse getCalendarBlockById(Long id);
    List<CalendarBlockResponse> getCalendarBlocksByHotel(Long hotelId);
    List<CalendarBlockResponse> getCalendarBlocksByRoom(String roomNumber);
    List<CalendarBlockResponse> getActiveCalendarBlocks(Long hotelId);
    CalendarBlockResponse createCalendarBlock(CalendarBlockRequest request);
    CalendarBlockResponse updateCalendarBlock(Long id, CalendarBlockRequest request);
    void deleteCalendarBlock(Long id);

    // Parts Requests
    List<PartsItemResponse> getAllPartsRequests();
    PartsItemResponse getPartsRequestById(Long id);
    List<PartsItemResponse> getPartsByWorkOrder(Long workOrderId);
    List<PartsItemResponse> getPartsByExecution(Long pmExecutionId);
    PartsItemResponse createPartsRequest(PartsItemRequest request);
    PartsItemResponse updatePartsRequest(Long id, PartsItemRequest request);
    void deletePartsRequest(Long id);

    // SLA Rules
    List<SlaRuleResponse> getAllSlaRules();
    SlaRuleResponse getSlaRuleById(Long id);
    List<SlaRuleResponse> getSlaRulesByHotel(Long hotelId);
    SlaRuleResponse createSlaRule(SlaRuleRequest request);
    SlaRuleResponse updateSlaRule(Long id, SlaRuleRequest request);
    void deleteSlaRule(Long id);
}
