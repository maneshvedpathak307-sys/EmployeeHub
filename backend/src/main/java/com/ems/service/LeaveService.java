package com.ems.service;

import com.ems.entity.LeaveRequest;

import java.util.List;

public interface LeaveService {

    LeaveRequest applyLeave(Long employeeId, LeaveRequest leaveRequest);

    List<LeaveRequest> getEmployeeLeaves(Long employeeId);

    List<LeaveRequest> getAllLeaves();

    LeaveRequest approveLeave(Long leaveId);

    LeaveRequest rejectLeave(Long leaveId);

}