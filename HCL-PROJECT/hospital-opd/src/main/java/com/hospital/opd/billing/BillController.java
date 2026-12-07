
package com.hospital.opd.billing;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bills")
public class BillController {

    private final BillService billService;

    public BillController(BillService billService) {
        this.billService = billService;
    }

    @PostMapping
    public Bill createBill(@RequestBody Bill bill) {
        return billService.createBill(bill);
    }

    @GetMapping
    public List<Bill> getAllBills() {
        return billService.getAllBills();
    }

    @GetMapping("/{id}")
    public Bill getBillById(@PathVariable Long id) {
        return billService.getBillById(id);
    }

    @GetMapping("/appointment/{appointmentId}")
    public Bill getBillByAppointmentId(
            @PathVariable Long appointmentId) {

        return billService.getBillByAppointmentId(appointmentId);
    }

    @PatchMapping("/{id}/payment")
    public Bill updatePaymentStatus(
            @PathVariable Long id,
            @RequestParam PaymentStatus paymentStatus,
            @RequestParam(required = false) String paymentMethod) {

        return billService.updatePaymentStatus(
                id, paymentStatus, paymentMethod);
    }
}
