package com.dailyfoodserve.service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.common.BitMatrix;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

@Service
public class QRCodeService {

    public String generateQRCode(String text) {

        try {

            QRCodeWriter qrCodeWriter = new QRCodeWriter();

            BitMatrix bitMatrix =
                    qrCodeWriter.encode(
                            text,
                            BarcodeFormat.QR_CODE,
                            300,
                            300
                    );

            BufferedImage image =
                    new BufferedImage(
                            300,
                            300,
                            BufferedImage.TYPE_INT_RGB
                    );

            for (int x = 0; x < 300; x++) {
                for (int y = 0; y < 300; y++) {

                    image.setRGB(
                            x,
                            y,
                            bitMatrix.get(x, y)
                                    ? 0x000000
                                    : 0xFFFFFF
                    );
                }
            }

            String path = "qr_" + text + ".png";

            ImageIO.write(
                    image,
                    "PNG",
                    new File(path)
            );

            return "QR Generated: " + path;

        } catch (Exception e) {
            return e.getMessage();
        }
    }
}