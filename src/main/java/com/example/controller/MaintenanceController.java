package com.example.controller;

import com.example.dto.maint.request.*;
import com.example.dto.maint.response.*;
import com.example.service.maint.MaintenanceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/maint/api")
@CrossOrigin(origins = "*")
public class MaintenanceController {

    private final MaintenanceService service;

    public MaintenanceController(MaintenanceService service) {
        this.service = service;
    }

    // ── Technicians ────────────────────────────────────────────────────────────

    @GetMapping("/technicians")
    public ResponseEntity<List<TechnicianResponse>> getAllTechnicians() {
        return ResponseEntity.ok(service.getAllTechnicians());
    }

    @GetMapping("/technicians/{id}")
    public ResponseEntity<TechnicianResponse> getTechnicianById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getTechnicianById(id));
    }

    @GetMapping("/technicians/hotel/{hotelId}")
    public ResponseEntity<List<TechnicianResponse>> getTechniciansByHotel(@PathVariable Long hotelId) {
        return ResponseEntity.ok(service.getTechniciansByHotel(hotelId));
    }

    @GetMapping("/technicians/status/{status}")
    public ResponseEntity<List<TechnicianResponse>> getTechniciansByStatus(@PathVariable String status) {
        return ResponseEntity.ok(service.getTechniciansByStatus(status));
    }

    @GetMapping("/technicians/trade/{trade}")
    public ResponseEntity<List<TechnicianResponse>> getTechniciansByTrade(@PathVariable String trade) {
        return ResponseEntity.ok(service.getTechniciansByTrade(trade));
    }

    @PostMapping("/technicians")
    public ResponseEntity<TechnicianResponse> createTechnician(@Valid @RequestBody TechnicianRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createTechnician(request));
    }

    @PutMapping("/technicians/{id}")
    public ResponseEntity<TechnicianResponse> updateTechnician(
            @PathVariable Long id, @Valid @RequestBody TechnicianRequest request) {
        return ResponseEntity.ok(service.updateTechnician(id, request));
    }

    @DeleteMapping("/technicians/{id}")
    public ResponseEntity<Void> deleteTechnician(@PathVariable Long id) {
        service.deleteTechnician(id);
        return ResponseEntity.noContent().build();
    }

    // ── Technician Skills ──────────────────────────────────────────────────────

    @GetMapping("/technician-skills")
    public ResponseEntity<List<TechnicianSkillResponse>> getAllSkills() {
        return ResponseEntity.ok(service.getAllSkills());
    }

    @GetMapping("/technician-skills/{id}")
    public ResponseEntity<TechnicianSkillResponse> getSkillById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getSkillById(id));
    }

    @GetMapping("/technician-skills/technician/{technicianId}")
    public ResponseEntity<List<TechnicianSkillResponse>> getSkillsByTechnician(@PathVariable Long technicianId) {
        return ResponseEntity.ok(service.getSkillsByTechnician(technicianId));
    }

    @PostMapping("/technician-skills")
    public ResponseEntity<TechnicianSkillResponse> createSkill(@Valid @RequestBody TechnicianSkillRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createSkill(request));
    }

    @PutMapping("/technician-skills/{id}")
    public ResponseEntity<TechnicianSkillResponse> updateSkill(
            @PathVariable Long id, @Valid @RequestBody TechnicianSkillRequest request) {
        return ResponseEntity.ok(service.updateSkill(id, request));
    }

    @DeleteMapping("/technician-skills/{id}")
    public ResponseEntity<Void> deleteSkill(@PathVariable Long id) {
        service.deleteSkill(id);
        return ResponseEntity.noContent().build();
    }

    // ── Technician Capacity ────────────────────────────────────────────────────

    @GetMapping("/technician-capacity")
    public ResponseEntity<List<TechnicianCapacityResponse>> getAllCapacity() {
        return ResponseEntity.ok(service.getAllCapacity());
    }

    @GetMapping("/technician-capacity/{id}")
    public ResponseEntity<TechnicianCapacityResponse> getCapacityById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getCapacityById(id));
    }

    @GetMapping("/technician-capacity/technician/{technicianId}")
    public ResponseEntity<List<TechnicianCapacityResponse>> getCapacityByTechnician(@PathVariable Long technicianId) {
        return ResponseEntity.ok(service.getCapacityByTechnician(technicianId));
    }

    @PostMapping("/technician-capacity")
    public ResponseEntity<TechnicianCapacityResponse> createCapacity(@Valid @RequestBody TechnicianCapacityRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createCapacity(request));
    }

    @PutMapping("/technician-capacity/{id}")
    public ResponseEntity<TechnicianCapacityResponse> updateCapacity(
            @PathVariable Long id, @Valid @RequestBody TechnicianCapacityRequest request) {
        return ResponseEntity.ok(service.updateCapacity(id, request));
    }

    @DeleteMapping("/technician-capacity/{id}")
    public ResponseEntity<Void> deleteCapacity(@PathVariable Long id) {
        service.deleteCapacity(id);
        return ResponseEntity.noContent().build();
    }

    // ── Technician Schedule ────────────────────────────────────────────────────

    @GetMapping("/technician-schedules")
    public ResponseEntity<List<TechnicianScheduleResponse>> getAllSchedules() {
        return ResponseEntity.ok(service.getAllSchedules());
    }

    @GetMapping("/technician-schedules/{id}")
    public ResponseEntity<TechnicianScheduleResponse> getScheduleById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getScheduleById(id));
    }

    @GetMapping("/technician-schedules/technician/{technicianId}")
    public ResponseEntity<List<TechnicianScheduleResponse>> getScheduleByTechnician(@PathVariable Long technicianId) {
        return ResponseEntity.ok(service.getScheduleByTechnician(technicianId));
    }

    @PostMapping("/technician-schedules")
    public ResponseEntity<TechnicianScheduleResponse> createSchedule(@Valid @RequestBody TechnicianScheduleRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createSchedule(request));
    }

    @PutMapping("/technician-schedules/{id}")
    public ResponseEntity<TechnicianScheduleResponse> updateSchedule(
            @PathVariable Long id, @Valid @RequestBody TechnicianScheduleRequest request) {
        return ResponseEntity.ok(service.updateSchedule(id, request));
    }

    @DeleteMapping("/technician-schedules/{id}")
    public ResponseEntity<Void> deleteSchedule(@PathVariable Long id) {
        service.deleteSchedule(id);
        return ResponseEntity.noContent().build();
    }

    // ── Onboarding Steps ───────────────────────────────────────────────────────

    @GetMapping("/onboarding-steps")
    public ResponseEntity<List<OnboardingStepResponse>> getAllOnboardingSteps() {
        return ResponseEntity.ok(service.getAllOnboardingSteps());
    }

    @GetMapping("/onboarding-steps/{id}")
    public ResponseEntity<OnboardingStepResponse> getOnboardingStepById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getOnboardingStepById(id));
    }

    @GetMapping("/onboarding-steps/hotel/{hotelId}")
    public ResponseEntity<List<OnboardingStepResponse>> getOnboardingStepsByHotel(@PathVariable Long hotelId) {
        return ResponseEntity.ok(service.getOnboardingStepsByHotel(hotelId));
    }

    @PostMapping("/onboarding-steps")
    public ResponseEntity<OnboardingStepResponse> createOnboardingStep(@Valid @RequestBody OnboardingStepRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createOnboardingStep(request));
    }

    @PutMapping("/onboarding-steps/{id}")
    public ResponseEntity<OnboardingStepResponse> updateOnboardingStep(
            @PathVariable Long id, @Valid @RequestBody OnboardingStepRequest request) {
        return ResponseEntity.ok(service.updateOnboardingStep(id, request));
    }

    @DeleteMapping("/onboarding-steps/{id}")
    public ResponseEntity<Void> deleteOnboardingStep(@PathVariable Long id) {
        service.deleteOnboardingStep(id);
        return ResponseEntity.noContent().build();
    }

    // ── Onboarding Progress ────────────────────────────────────────────────────

    @GetMapping("/onboarding-progress")
    public ResponseEntity<List<OnboardingProgressResponse>> getAllProgress() {
        return ResponseEntity.ok(service.getAllProgress());
    }

    @GetMapping("/onboarding-progress/{id}")
    public ResponseEntity<OnboardingProgressResponse> getProgressById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getProgressById(id));
    }

    @GetMapping("/onboarding-progress/technician/{technicianId}")
    public ResponseEntity<List<OnboardingProgressResponse>> getProgressByTechnician(@PathVariable Long technicianId) {
        return ResponseEntity.ok(service.getProgressByTechnician(technicianId));
    }

    @PostMapping("/onboarding-progress")
    public ResponseEntity<OnboardingProgressResponse> createProgress(@Valid @RequestBody OnboardingProgressRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createProgress(request));
    }

    @PutMapping("/onboarding-progress/{id}")
    public ResponseEntity<OnboardingProgressResponse> updateProgress(
            @PathVariable Long id, @Valid @RequestBody OnboardingProgressRequest request) {
        return ResponseEntity.ok(service.updateProgress(id, request));
    }

    @DeleteMapping("/onboarding-progress/{id}")
    public ResponseEntity<Void> deleteProgress(@PathVariable Long id) {
        service.deleteProgress(id);
        return ResponseEntity.noContent().build();
    }

    // ── Assets ─────────────────────────────────────────────────────────────────

    @GetMapping("/assets")
    public ResponseEntity<List<AssetResponse>> getAllAssets() {
        return ResponseEntity.ok(service.getAllAssets());
    }

    @GetMapping("/assets/{id}")
    public ResponseEntity<AssetResponse> getAssetById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getAssetById(id));
    }

    @GetMapping("/assets/hotel/{hotelId}")
    public ResponseEntity<List<AssetResponse>> getAssetsByHotel(@PathVariable Long hotelId) {
        return ResponseEntity.ok(service.getAssetsByHotel(hotelId));
    }

    @GetMapping("/assets/status/{status}")
    public ResponseEntity<List<AssetResponse>> getAssetsByStatus(@PathVariable String status) {
        return ResponseEntity.ok(service.getAssetsByStatus(status));
    }

    @PostMapping("/assets")
    public ResponseEntity<AssetResponse> createAsset(@Valid @RequestBody AssetRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createAsset(request));
    }

    @PutMapping("/assets/{id}")
    public ResponseEntity<AssetResponse> updateAsset(
            @PathVariable Long id, @Valid @RequestBody AssetRequest request) {
        return ResponseEntity.ok(service.updateAsset(id, request));
    }

    @DeleteMapping("/assets/{id}")
    public ResponseEntity<Void> deleteAsset(@PathVariable Long id) {
        service.deleteAsset(id);
        return ResponseEntity.noContent().build();
    }

    // ── Work Orders ────────────────────────────────────────────────────────────

    @GetMapping("/work-orders")
    public ResponseEntity<List<WorkOrderResponse>> getAllWorkOrders() {
        return ResponseEntity.ok(service.getAllWorkOrders());
    }

    @GetMapping("/work-orders/{id}")
    public ResponseEntity<WorkOrderResponse> getWorkOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getWorkOrderById(id));
    }

    @GetMapping("/work-orders/hotel/{hotelId}")
    public ResponseEntity<List<WorkOrderResponse>> getWorkOrdersByHotel(@PathVariable Long hotelId) {
        return ResponseEntity.ok(service.getWorkOrdersByHotel(hotelId));
    }

    @GetMapping("/work-orders/status/{status}")
    public ResponseEntity<List<WorkOrderResponse>> getWorkOrdersByStatus(@PathVariable String status) {
        return ResponseEntity.ok(service.getWorkOrdersByStatus(status));
    }

    @GetMapping("/work-orders/technician/{technicianId}")
    public ResponseEntity<List<WorkOrderResponse>> getWorkOrdersByTechnician(@PathVariable Long technicianId) {
        return ResponseEntity.ok(service.getWorkOrdersByTechnician(technicianId));
    }

    @PostMapping("/work-orders")
    public ResponseEntity<WorkOrderResponse> createWorkOrder(@Valid @RequestBody WorkOrderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createWorkOrder(request));
    }

    @PutMapping("/work-orders/{id}")
    public ResponseEntity<WorkOrderResponse> updateWorkOrder(
            @PathVariable Long id, @Valid @RequestBody WorkOrderRequest request) {
        return ResponseEntity.ok(service.updateWorkOrder(id, request));
    }

    @DeleteMapping("/work-orders/{id}")
    public ResponseEntity<Void> deleteWorkOrder(@PathVariable Long id) {
        service.deleteWorkOrder(id);
        return ResponseEntity.noContent().build();
    }

    // ── Work Order Skill Requirements ──────────────────────────────────────────

    @GetMapping("/work-order-skills")
    public ResponseEntity<List<WorkOrderSkillReqResponse>> getAllSkillReqs() {
        return ResponseEntity.ok(service.getAllSkillReqs());
    }

    @GetMapping("/work-order-skills/{id}")
    public ResponseEntity<WorkOrderSkillReqResponse> getSkillReqById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getSkillReqById(id));
    }

    @GetMapping("/work-order-skills/work-order/{workOrderId}")
    public ResponseEntity<List<WorkOrderSkillReqResponse>> getSkillReqsByWorkOrder(@PathVariable Long workOrderId) {
        return ResponseEntity.ok(service.getSkillReqsByWorkOrder(workOrderId));
    }

    @PostMapping("/work-order-skills")
    public ResponseEntity<WorkOrderSkillReqResponse> createSkillReq(@Valid @RequestBody WorkOrderSkillReqRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createSkillReq(request));
    }

    @PutMapping("/work-order-skills/{id}")
    public ResponseEntity<WorkOrderSkillReqResponse> updateSkillReq(
            @PathVariable Long id, @Valid @RequestBody WorkOrderSkillReqRequest request) {
        return ResponseEntity.ok(service.updateSkillReq(id, request));
    }

    @DeleteMapping("/work-order-skills/{id}")
    public ResponseEntity<Void> deleteSkillReq(@PathVariable Long id) {
        service.deleteSkillReq(id);
        return ResponseEntity.noContent().build();
    }

    // ── PM Schedules ───────────────────────────────────────────────────────────

    @GetMapping("/pm-schedules")
    public ResponseEntity<List<PmScheduleResponse>> getAllPmSchedules() {
        return ResponseEntity.ok(service.getAllPmSchedules());
    }

    @GetMapping("/pm-schedules/{id}")
    public ResponseEntity<PmScheduleResponse> getPmScheduleById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getPmScheduleById(id));
    }

    @GetMapping("/pm-schedules/hotel/{hotelId}")
    public ResponseEntity<List<PmScheduleResponse>> getPmSchedulesByHotel(@PathVariable Long hotelId) {
        return ResponseEntity.ok(service.getPmSchedulesByHotel(hotelId));
    }

    @PostMapping("/pm-schedules")
    public ResponseEntity<PmScheduleResponse> createPmSchedule(@Valid @RequestBody PmScheduleRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createPmSchedule(request));
    }

    @PutMapping("/pm-schedules/{id}")
    public ResponseEntity<PmScheduleResponse> updatePmSchedule(
            @PathVariable Long id, @Valid @RequestBody PmScheduleRequest request) {
        return ResponseEntity.ok(service.updatePmSchedule(id, request));
    }

    @DeleteMapping("/pm-schedules/{id}")
    public ResponseEntity<Void> deletePmSchedule(@PathVariable Long id) {
        service.deletePmSchedule(id);
        return ResponseEntity.noContent().build();
    }

    // ── PM Checklist Items ─────────────────────────────────────────────────────

    @GetMapping("/pm-checklist-items")
    public ResponseEntity<List<PmChecklistItemResponse>> getAllChecklistItems() {
        return ResponseEntity.ok(service.getAllChecklistItems());
    }

    @GetMapping("/pm-checklist-items/{id}")
    public ResponseEntity<PmChecklistItemResponse> getChecklistItemById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getChecklistItemById(id));
    }

    @GetMapping("/pm-checklist-items/schedule/{scheduleId}")
    public ResponseEntity<List<PmChecklistItemResponse>> getChecklistItemsBySchedule(@PathVariable Long scheduleId) {
        return ResponseEntity.ok(service.getChecklistItemsBySchedule(scheduleId));
    }

    @PostMapping("/pm-checklist-items")
    public ResponseEntity<PmChecklistItemResponse> createChecklistItem(@Valid @RequestBody PmChecklistItemRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createChecklistItem(request));
    }

    @PutMapping("/pm-checklist-items/{id}")
    public ResponseEntity<PmChecklistItemResponse> updateChecklistItem(
            @PathVariable Long id, @Valid @RequestBody PmChecklistItemRequest request) {
        return ResponseEntity.ok(service.updateChecklistItem(id, request));
    }

    @DeleteMapping("/pm-checklist-items/{id}")
    public ResponseEntity<Void> deleteChecklistItem(@PathVariable Long id) {
        service.deleteChecklistItem(id);
        return ResponseEntity.noContent().build();
    }

    // ── PM Executions ──────────────────────────────────────────────────────────

    @GetMapping("/pm-executions")
    public ResponseEntity<List<PmExecutionResponse>> getAllPmExecutions() {
        return ResponseEntity.ok(service.getAllPmExecutions());
    }

    @GetMapping("/pm-executions/{id}")
    public ResponseEntity<PmExecutionResponse> getPmExecutionById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getPmExecutionById(id));
    }

    @GetMapping("/pm-executions/schedule/{scheduleId}")
    public ResponseEntity<List<PmExecutionResponse>> getPmExecutionsBySchedule(@PathVariable Long scheduleId) {
        return ResponseEntity.ok(service.getPmExecutionsBySchedule(scheduleId));
    }

    @GetMapping("/pm-executions/status/{status}")
    public ResponseEntity<List<PmExecutionResponse>> getPmExecutionsByStatus(@PathVariable String status) {
        return ResponseEntity.ok(service.getPmExecutionsByStatus(status));
    }

    @PostMapping("/pm-executions")
    public ResponseEntity<PmExecutionResponse> createPmExecution(@Valid @RequestBody PmExecutionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createPmExecution(request));
    }

    @PutMapping("/pm-executions/{id}")
    public ResponseEntity<PmExecutionResponse> updatePmExecution(
            @PathVariable Long id, @Valid @RequestBody PmExecutionRequest request) {
        return ResponseEntity.ok(service.updatePmExecution(id, request));
    }

    @DeleteMapping("/pm-executions/{id}")
    public ResponseEntity<Void> deletePmExecution(@PathVariable Long id) {
        service.deletePmExecution(id);
        return ResponseEntity.noContent().build();
    }

    // ── PM Checklist Results ───────────────────────────────────────────────────

    @GetMapping("/pm-checklist-results")
    public ResponseEntity<List<PmChecklistResultResponse>> getAllChecklistResults() {
        return ResponseEntity.ok(service.getAllChecklistResults());
    }

    @GetMapping("/pm-checklist-results/{id}")
    public ResponseEntity<PmChecklistResultResponse> getChecklistResultById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getChecklistResultById(id));
    }

    @GetMapping("/pm-checklist-results/execution/{executionId}")
    public ResponseEntity<List<PmChecklistResultResponse>> getResultsByExecution(@PathVariable Long executionId) {
        return ResponseEntity.ok(service.getResultsByExecution(executionId));
    }

    @PostMapping("/pm-checklist-results")
    public ResponseEntity<PmChecklistResultResponse> createChecklistResult(@Valid @RequestBody PmChecklistResultRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createChecklistResult(request));
    }

    @PutMapping("/pm-checklist-results/{id}")
    public ResponseEntity<PmChecklistResultResponse> updateChecklistResult(
            @PathVariable Long id, @Valid @RequestBody PmChecklistResultRequest request) {
        return ResponseEntity.ok(service.updateChecklistResult(id, request));
    }

    @DeleteMapping("/pm-checklist-results/{id}")
    public ResponseEntity<Void> deleteChecklistResult(@PathVariable Long id) {
        service.deleteChecklistResult(id);
        return ResponseEntity.noContent().build();
    }

    // ── Calendar Blocks ────────────────────────────────────────────────────────

    @GetMapping("/calendar-blocks")
    public ResponseEntity<List<CalendarBlockResponse>> getAllCalendarBlocks() {
        return ResponseEntity.ok(service.getAllCalendarBlocks());
    }

    @GetMapping("/calendar-blocks/{id}")
    public ResponseEntity<CalendarBlockResponse> getCalendarBlockById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getCalendarBlockById(id));
    }

    @GetMapping("/calendar-blocks/hotel/{hotelId}")
    public ResponseEntity<List<CalendarBlockResponse>> getCalendarBlocksByHotel(@PathVariable Long hotelId) {
        return ResponseEntity.ok(service.getCalendarBlocksByHotel(hotelId));
    }

    @GetMapping("/calendar-blocks/room/{roomNumber}")
    public ResponseEntity<List<CalendarBlockResponse>> getCalendarBlocksByRoom(@PathVariable String roomNumber) {
        return ResponseEntity.ok(service.getCalendarBlocksByRoom(roomNumber));
    }

    @GetMapping("/calendar-blocks/active/{hotelId}")
    public ResponseEntity<List<CalendarBlockResponse>> getActiveCalendarBlocks(@PathVariable Long hotelId) {
        return ResponseEntity.ok(service.getActiveCalendarBlocks(hotelId));
    }

    @PostMapping("/calendar-blocks")
    public ResponseEntity<CalendarBlockResponse> createCalendarBlock(@Valid @RequestBody CalendarBlockRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createCalendarBlock(request));
    }

    @PutMapping("/calendar-blocks/{id}")
    public ResponseEntity<CalendarBlockResponse> updateCalendarBlock(
            @PathVariable Long id, @Valid @RequestBody CalendarBlockRequest request) {
        return ResponseEntity.ok(service.updateCalendarBlock(id, request));
    }

    @DeleteMapping("/calendar-blocks/{id}")
    public ResponseEntity<Void> deleteCalendarBlock(@PathVariable Long id) {
        service.deleteCalendarBlock(id);
        return ResponseEntity.noContent().build();
    }

    // ── Parts Requests ─────────────────────────────────────────────────────────

    @GetMapping("/parts-requests")
    public ResponseEntity<List<PartsItemResponse>> getAllPartsRequests() {
        return ResponseEntity.ok(service.getAllPartsRequests());
    }

    @GetMapping("/parts-requests/{id}")
    public ResponseEntity<PartsItemResponse> getPartsRequestById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getPartsRequestById(id));
    }

    @GetMapping("/parts-requests/work-order/{workOrderId}")
    public ResponseEntity<List<PartsItemResponse>> getPartsByWorkOrder(@PathVariable Long workOrderId) {
        return ResponseEntity.ok(service.getPartsByWorkOrder(workOrderId));
    }

    @GetMapping("/parts-requests/execution/{pmExecutionId}")
    public ResponseEntity<List<PartsItemResponse>> getPartsByExecution(@PathVariable Long pmExecutionId) {
        return ResponseEntity.ok(service.getPartsByExecution(pmExecutionId));
    }

    @PostMapping("/parts-requests")
    public ResponseEntity<PartsItemResponse> createPartsRequest(@Valid @RequestBody PartsItemRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createPartsRequest(request));
    }

    @PutMapping("/parts-requests/{id}")
    public ResponseEntity<PartsItemResponse> updatePartsRequest(
            @PathVariable Long id, @Valid @RequestBody PartsItemRequest request) {
        return ResponseEntity.ok(service.updatePartsRequest(id, request));
    }

    @DeleteMapping("/parts-requests/{id}")
    public ResponseEntity<Void> deletePartsRequest(@PathVariable Long id) {
        service.deletePartsRequest(id);
        return ResponseEntity.noContent().build();
    }

    // ── SLA Rules ──────────────────────────────────────────────────────────────

    @GetMapping("/sla-rules")
    public ResponseEntity<List<SlaRuleResponse>> getAllSlaRules() {
        return ResponseEntity.ok(service.getAllSlaRules());
    }

    @GetMapping("/sla-rules/{id}")
    public ResponseEntity<SlaRuleResponse> getSlaRuleById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getSlaRuleById(id));
    }

    @GetMapping("/sla-rules/hotel/{hotelId}")
    public ResponseEntity<List<SlaRuleResponse>> getSlaRulesByHotel(@PathVariable Long hotelId) {
        return ResponseEntity.ok(service.getSlaRulesByHotel(hotelId));
    }

    @PostMapping("/sla-rules")
    public ResponseEntity<SlaRuleResponse> createSlaRule(@Valid @RequestBody SlaRuleRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createSlaRule(request));
    }

    @PutMapping("/sla-rules/{id}")
    public ResponseEntity<SlaRuleResponse> updateSlaRule(
            @PathVariable Long id, @Valid @RequestBody SlaRuleRequest request) {
        return ResponseEntity.ok(service.updateSlaRule(id, request));
    }

    @DeleteMapping("/sla-rules/{id}")
    public ResponseEntity<Void> deleteSlaRule(@PathVariable Long id) {
        service.deleteSlaRule(id);
        return ResponseEntity.noContent().build();
    }
}
