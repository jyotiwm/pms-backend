#!/usr/bin/env bash
# =============================================================================
# test_api.sh – CRUD Integration Test for PMS Housekeeping REST API
# Usage:  chmod +x test_api.sh && ./test_api.sh
# Make sure the Spring Boot app is already running on port 8080.
# =============================================================================

BASE_URL="http://localhost:8080/hk/api"
PASS=0
FAIL=0

# Colours
GREEN='\033[0;32m'; RED='\033[0;31m'; YELLOW='\033[1;33m'; NC='\033[0m'

# ── Helper: wait for app to be ready ─────────────────────────────────────────
wait_for_app() {
  echo -e "${YELLOW}⏳  Waiting for the app to be available at $BASE_URL/staff ...${NC}"
  for i in $(seq 1 30); do
    if curl -s -o /dev/null -w "%{http_code}" "$BASE_URL/staff" | grep -q "E"; then
      # If we get 200 or 500 etc, the app is "running". We check for 200 specifically.
      HTTP_CODE=$(curl -s -o /dev/null -w "%{http_code}" "$BASE_URL/staff")
      if [ "$HTTP_CODE" -eq 200 ]; then
        echo -e "${GREEN}✅  App is ready.${NC}\n"
        return 0
      fi
    fi
    sleep 2
  done
  echo -e "${RED}❌  App did not become ready in 60 s. Aborting.${NC}"
  exit 1
}

# ── Helper: assert HTTP status ────────────────────────────────────────────────
assert() {
  local label="$1"
  local expected="$2"
  local actual="$3"
  local body="$4"

  if [ "$actual" -eq "$expected" ]; then
    echo -e "  ${GREEN}PASS${NC}  [$label]  HTTP $actual"
    PASS=$((PASS+1))
  else
    echo -e "  ${RED}FAIL${NC}  [$label]  Expected HTTP $expected – got $actual"
    echo -e "       Body: $body"
    FAIL=$((FAIL+1))
  fi
}

# ── Helper: extract id from JSON ─────────────────────────────────────────────
extract_id() {
  local json="$1"
  local key="$2"
  echo "$json" | grep -o "\"$key\":[0-9]*" | head -1 | grep -o '[0-9]*'
}

wait_for_app

# =============================================================================
# PRE-TEST SETUP: Create Staff and Zone to use in relationship tests
# =============================================================================
echo -e "${YELLOW}PRE-TEST: Creating base Staff and Zone${NC}"

# 1. Create Staff
BODY=$(curl -s -o /tmp/body.json -w "%{http_code}" -X POST "$BASE_URL/staff" \
  -H "Content-Type: application/json" \
  -d '{
    "hotelId": 1,
    "employeeCode": "EMP_BASE_01",
    "firstName": "Base",
    "lastName":  "Staff",
    "role":      "Housekeeper",
    "status":    "ACTIVE"
  }')
STAFF_ID=$(extract_id "$(cat /tmp/body.json)" "staffId")
echo "Created Base Staff ID: $STAFF_ID"

# 2. Create Zone
BODY=$(curl -s -o /tmp/body.json -w "%{http_code}" -X POST "$BASE_URL/zones" \
  -H "Content-Type: application/json" \
  -d '{"hotelId": 1, "zoneName": "Base Zone", "active": true}')
ZONE_ID=$(extract_id "$(cat /tmp/body.json)" "zoneId")
echo "Created Base Zone ID: $ZONE_ID"
echo ""

# =============================================================================
# 1. STAFF  – Secondary CRUD
# =============================================================================
echo -e "${YELLOW}═══════════════════════════════════════════════════════${NC}"
echo -e "${YELLOW}  1. STAFF CRUD (on second staff)${NC}"
echo -e "${YELLOW}═══════════════════════════════════════════════════════${NC}"

# CREATE second staff
BODY=$(curl -s -o /tmp/body.json -w "%{http_code}" -X POST "$BASE_URL/staff" \
  -H "Content-Type: application/json" \
  -d '{
    "hotelId": 1,
    "employeeCode": "EMP_TEST_02",
    "firstName": "Test",
    "lastName":  "User",
    "role":      "Housekeeper",
    "status":    "ACTIVE"
  }')
S2_STATUS=$BODY
assert "POST /staff (create)" 201 "$S2_STATUS" "$(cat /tmp/body.json)"
S2_ID=$(extract_id "$(cat /tmp/body.json)" "staffId")

# GET by ID
STATUS=$(curl -s -o /tmp/body.json -w "%{http_code}" "$BASE_URL/staff/$S2_ID")
assert "GET /staff/$S2_ID" 200 "$STATUS" "$(cat /tmp/body.json)"

# DELETE second staff
STATUS=$(curl -s -o /tmp/body.json -w "%{http_code}" -X DELETE "$BASE_URL/staff/$S2_ID")
assert "DELETE /staff/$S2_ID" 204 "$STATUS" "$(cat /tmp/body.json)"

# =============================================================================
# 2. ZONES – Secondary CRUD
# =============================================================================
echo ""
echo -e "${YELLOW}═══════════════════════════════════════════════════════${NC}"
echo -e "${YELLOW}  2. ZONES CRUD (on second zone)${NC}"
echo -e "${YELLOW}═══════════════════════════════════════════════════════${NC}"

STATUS=$(curl -s -o /tmp/body.json -w "%{http_code}" -X POST "$BASE_URL/zones" \
  -H "Content-Type: application/json" \
  -d '{"hotelId": 1, "zoneName": "Temp Zone", "active": true}')
assert "POST /zones (create)" 201 "$STATUS" "$(cat /tmp/body.json)"
Z2_ID=$(extract_id "$(cat /tmp/body.json)" "zoneId")

STATUS=$(curl -s -o /tmp/body.json -w "%{http_code}" -X DELETE "$BASE_URL/zones/$Z2_ID")
assert "DELETE /zones/$Z2_ID" 204 "$STATUS" "$(cat /tmp/body.json)"

# =============================================================================
# 3. RELATIONSHIPS (Using STAFF_ID and ZONE_ID)
# =============================================================================

# STAFF ZONES
echo ""
echo -e "${YELLOW}  3. STAFF ZONES (using ID $STAFF_ID, $ZONE_ID)${NC}"
STATUS=$(curl -s -o /tmp/body.json -w "%{http_code}" -X POST "$BASE_URL/staff-zones" \
  -H "Content-Type: application/json" \
  -d "{\"staffId\": $STAFF_ID, \"zoneId\": $ZONE_ID, \"floorId\": 1, \"effectiveDate\": \"2024-01-01\", \"active\": true}")
assert "POST /staff-zones" 201 "$STATUS" "$(cat /tmp/body.json)"

# SHIFTS
echo ""
echo -e "${YELLOW}  4. SHIFTS (using ID $STAFF_ID)${NC}"
STATUS=$(curl -s -o /tmp/body.json -w "%{http_code}" -X POST "$BASE_URL/staff-shifts" \
  -H "Content-Type: application/json" \
  -d "{\"staffId\": $STAFF_ID, \"shiftName\": \"Morning\", \"startTime\": \"08:00\", \"endTime\": \"16:00\"}")
assert "POST /staff-shifts" 201 "$STATUS" "$(cat /tmp/body.json)"

# SKILLS
echo ""
echo -e "${YELLOW}  5. SKILLS (using ID $STAFF_ID)${NC}"
STATUS=$(curl -s -o /tmp/body.json -w "%{http_code}" -X POST "$BASE_URL/staff-skills" \
  -H "Content-Type: application/json" \
  -d "{\"staffId\": $STAFF_ID, \"skillType\": \"Cleaning\", \"certified\": true}")
assert "POST /staff-skills" 201 "$STATUS" "$(cat /tmp/body.json)"

# PRODUCTIVITY
echo ""
echo -e "${YELLOW}  6. PRODUCTIVITY (using ID $STAFF_ID)${NC}"
STATUS=$(curl -s -o /tmp/body.json -w "%{http_code}" -X POST "$BASE_URL/staff-productivity" \
  -H "Content-Type: application/json" \
  -d "{\"staffId\": $STAFF_ID, \"roomsPerShift\": 10, \"experienceLevel\": \"SENIOR\"}")
assert "POST /staff-productivity" 201 "$STATUS" "$(cat /tmp/body.json)"

# DEVICES
echo ""
echo -e "${YELLOW}  7. DEVICES (using ID $STAFF_ID)${NC}"
STATUS=$(curl -s -o /tmp/body.json -w "%{http_code}" -X POST "$BASE_URL/staff-devices" \
  -H "Content-Type: application/json" \
  -d "{\"staffId\": $STAFF_ID, \"deviceType\": \"PHONE\", \"deviceUuid\": \"UID-123\"}")
assert "POST /staff-devices" 201 "$STATUS" "$(cat /tmp/body.json)"

# DOCUMENTS
echo ""
echo -e "${YELLOW}  8. DOCUMENTS (using ID $STAFF_ID)${NC}"
STATUS=$(curl -s -o /tmp/body.json -w "%{http_code}" -X POST "$BASE_URL/staff-documents" \
  -H "Content-Type: application/json" \
  -d "{\"staffId\": $STAFF_ID, \"documentType\": \"ID\", \"fileUrl\": \"http://base.com/id.pdf\"}")
assert "POST /staff-documents" 201 "$STATUS" "$(cat /tmp/body.json)"

# =============================================================================
# SUMMARY
# =============================================================================
echo ""
echo -e "${YELLOW}═══════════════════════════════════════════════════════${NC}"
echo -e "  Results:  ${GREEN}$PASS PASSED${NC}  |  ${RED}$FAIL FAILED${NC}"
echo -e "${YELLOW}═══════════════════════════════════════════════════════${NC}"

if [ "$FAIL" -eq 0 ]; then
  echo -e "${GREEN}🎉  All tests passed!${NC}"
  exit 0
else
  echo -e "${RED}⚠️   $FAIL test(s) failed. Check the output above.${NC}"
  exit 1
fi
