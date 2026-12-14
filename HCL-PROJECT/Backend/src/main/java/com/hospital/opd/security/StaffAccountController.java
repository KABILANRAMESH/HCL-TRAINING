
package com.hospital.opd.security;

import com.hospital.opd.doctor.DoctorAccountLinkService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/staff")
public class StaffAccountController {

    private final StaffAccountService staffAccountService;
    private final DoctorAccountLinkService doctorAccountLinkService;

    public StaffAccountController(
            StaffAccountService staffAccountService,
            DoctorAccountLinkService doctorAccountLinkService) {

        this.staffAccountService = staffAccountService;
        this.doctorAccountLinkService = doctorAccountLinkService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public String createStaffAccount(
            @Valid @RequestBody StaffCreateRequest request) {

        AppUser user =
                staffAccountService.createStaffAccount(request);

        return "Staff account created successfully for "
                + user.getEmail()
                + " with role "
                + user.getRole();
    }

    @PostMapping("/link-doctor")
    public String linkDoctorAccount(
            @Valid @RequestBody DoctorAccountLinkRequest request) {

        return doctorAccountLinkService.linkDoctorAccount(request);
    }
}
