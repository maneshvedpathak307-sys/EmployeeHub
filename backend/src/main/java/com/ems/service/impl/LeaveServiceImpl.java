package com.ems.service.impl;

import com.ems.entity.Employee;
import com.ems.entity.LeaveRequest;
import com.ems.entity.Notification;
import com.ems.repository.EmployeeRepository;
import com.ems.repository.LeaveRequestRepository;
import com.ems.repository.NotificationRepository;
import com.ems.service.LeaveService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveServiceImpl implements LeaveService {

    private final LeaveRequestRepository leaveRequestRepository;

    private final EmployeeRepository employeeRepository;

    private final NotificationRepository notificationRepository;


    // =====================================================
    // APPLY LEAVE
    // =====================================================

    @Override
    public LeaveRequest applyLeave(
            Long employeeId,
            LeaveRequest leaveRequest) {

        Employee employee =
                employeeRepository.findById(employeeId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Employee not found"
                                )
                        );

        leaveRequest.setEmployee(employee);

        leaveRequest.setStatus("PENDING");

        leaveRequest.setAppliedDate(
                LocalDate.now()
        );

        return leaveRequestRepository.save(
                leaveRequest
        );
    }


    // =====================================================
    // GET EMPLOYEE LEAVES
    // =====================================================

    @Override
    public List<LeaveRequest> getEmployeeLeaves(
            Long employeeId) {

        return leaveRequestRepository
                .findByEmployeeId(employeeId);
    }


    // =====================================================
    // GET ALL LEAVES - ADMIN
    // =====================================================

    @Override
    public List<LeaveRequest> getAllLeaves() {

        return leaveRequestRepository.findAll();
    }


    // =====================================================
    // APPROVE LEAVE
    // =====================================================

    @Override
    public LeaveRequest approveLeave(
            Long leaveId) {

        LeaveRequest leave =
                leaveRequestRepository.findById(leaveId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Leave Request not found"
                                )
                        );


        // ---------------------------------------------
        // UPDATE LEAVE STATUS
        // ---------------------------------------------

        leave.setStatus("APPROVED");

        leave.setApprovedDate(
                LocalDate.now()
        );

        // Temporary admin ID
        leave.setApprovedBy(1L);


        LeaveRequest savedLeave =
                leaveRequestRepository.save(leave);


        // ---------------------------------------------
        // CREATE NOTIFICATION
        // ---------------------------------------------

        Notification notification =
                new Notification();

        notification.setEmployee(
                leave.getEmployee()
        );

        notification.setTitle(
                "Leave Approved"
        );

        notification.setMessage(
                "Your leave request has been approved."
        );

        notification.setNotificationRead(
                false
        );


        notificationRepository.save(
                notification
        );


        return savedLeave;
    }


    // =====================================================
    // REJECT LEAVE
    // =====================================================

    @Override
    public LeaveRequest rejectLeave(
            Long leaveId) {

        LeaveRequest leave =
                leaveRequestRepository.findById(leaveId)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Leave Request not found"
                                )
                        );


        // ---------------------------------------------
        // UPDATE LEAVE STATUS
        // ---------------------------------------------

        leave.setStatus("REJECTED");

        leave.setApprovedDate(
                LocalDate.now()
        );

        // Temporary admin ID
        leave.setApprovedBy(1L);


        LeaveRequest savedLeave =
                leaveRequestRepository.save(leave);


        // ---------------------------------------------
        // CREATE NOTIFICATION
        // ---------------------------------------------

        Notification notification =
                new Notification();

        notification.setEmployee(
                leave.getEmployee()
        );

        notification.setTitle(
                "Leave Rejected"
        );

        notification.setMessage(
                "Your leave request has been rejected."
        );

        notification.setNotificationRead(
                false
        );


        notificationRepository.save(
                notification
        );


        return savedLeave;
    }
}