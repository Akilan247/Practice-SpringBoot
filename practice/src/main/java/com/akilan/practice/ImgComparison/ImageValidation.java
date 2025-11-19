package com.akilan.practice.ImgComparison;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.yandex.qatools.ashot.comparison.ImageDiff;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;

@RestController
public class ImageValidation {

    @GetMapping("/validate-image")
    public ResponseEntity<Boolean> isSameImage() throws IOException {

        BufferedImage expected = ImageIO.read(new FileInputStream("C:\\Users\\aximsoft\\Downloads\\practice" +
                "\\practice\\src\\main\\resources\\static\\imgaes\\black.png"));

        BufferedImage actual = ImageIO.read(new File("C:\\Users\\aximsoft\\Downloads\\" +
                "practice\\practice\\src\\main\\resources\\static\\imgaes\\black.png"));

        ImageDiff diff = new ImageDiffer().makeDiff(expected, actual);

        Boolean result = false;

        if (!diff.hasDiff()) {
            result = true;
            System.out.println("Images are the same");
        } else {
            System.out.println("Images are not the same");
        }

        return ResponseEntity.ok(result);
    }

    @GetMapping("/img/cmp")
    public ResponseEntity<Boolean> compareImg() throws IOException {

        byte[] img1Bute = Files.readAllBytes(Paths.get("C:\\Users\\aximsoft\\Downloads\\" +
                "practice\\practice\\src\\main\\resources\\static\\img.png"));

        byte[] img2Bute = Files.readAllBytes(Paths.get("C:\\Users\\aximsoft\\Downloads\\" +
                "practice\\practice\\src\\main\\resources\\static\\img.png"));

        String img1Encoded = Base64.getEncoder().encodeToString(img1Bute);
        String img2Encoded = Base64.getEncoder().encodeToString(img2Bute);

        return ResponseEntity.ok(img1Encoded.equals(img2Encoded));
    }
}
