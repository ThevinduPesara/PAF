package com.smartcampus.controller;

import com.smartcampus.entity.Booking.BookingStatus;
import com.smartcampus.entity.Ticket.TicketStatus;
import com.smartcampus.entity.User;
import com.smartcampus.service.BookingService;
import com.smartcampus.service.ResourceService;
import com.smartcampus.service.TicketService;
import com.smartcampus.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final UserService userService;
    private final ResourceService resourceService;
    private final BookingService bookingService;
    private final TicketService ticketService;

    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboard() {
        return ResponseEntity.ok(Map.of(
                "totalResources", resourceService.count(),
                "pendingBookings", bookingService.countByStatus(BookingStatus.PENDING),
                "approvedBookings", bookingService.countByStatus(BookingStatus.APPROVED),
                "openTickets", ticketService.countByStatus(TicketStatus.OPEN),
                "inProgressTickets", ticketService.countByStatus(TicketStatus.IN_PROGRESS),
                "topResources", bookingService.getTopResources(5),
                "peakHours", bookingService.getPeakBookingHours()));
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PatchMapping("/users/{id}/role")
    public ResponseEntity<User> updateUserRole(@PathVariable Long id,
            @RequestBody Map<String, String> body) {
        User.Role role = User.Role.valueOf(body.get("role").toUpperCase());
        return ResponseEntity.ok(userService.updateUserRole(id, role));
    }
}
