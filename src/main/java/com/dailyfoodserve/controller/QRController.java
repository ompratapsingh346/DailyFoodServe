package com.dailyfoodserve.controller;

import com.dailyfoodserve.service.QRCodeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/qr")
public class QRController {

    @Autowired
    private QRCodeService qrCodeService;

    @GetMapping("/{bookingId}")
    public String generateQR(
            @PathVariable Long bookingId
    ) {

        return qrCodeService.generateQRCode(
                "BOOKING-" + bookingId
        );
    }
}