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

@RestController("/image")
public class ImageValidation {

    @GetMapping("/validate-image")
    public static void compareTwoImg() throws IOException {

        BufferedImage expected = ImageIO.read(new FileInputStream("C:\\Users\\aximsoft\\IdeaProjects\\qa-automation-practice\\" +
                "Automation-testing\\src\\main\\java\\org\\example\\ImgComparison\\img_2.png"));

        BufferedImage actual = ImageIO.read(new File("C:\\Users\\aximsoft\\IdeaProjects\\qa-automation-practice\\" +
                "Automation-testing\\src\\main\\java\\org\\example\\ImgComparison\\img_1.png"));

        ImageDiff diff = new ImageDiffer().makeDiff(expected, actual);

        double n = Math.random();

        if (diff.hasDiff()) {

//            ImageIO.write(diff.getMarkedImage(), "PNG", new File("C:\\Users\\aximsoft\\IdeaProjects\\qa-automation-practice" +
//                    "\\Automation-testing\\src\\main\\java\\org\\example\\ImgComparison\\diff "+n+".png"));

            System.out.println("Images are NOT the same");
        } else {
            System.out.println("Images are the same");
        }
    }

    @GetMapping("/img/cmp")
    public ResponseEntity<Boolean> compareImg() throws IOException {

        byte[] img1Bute = Files.readAllBytes(Paths.get("C:\\Users\\aximsoft\\Downloads\\" +
                "practice\\practice\\src\\main\\resources\\static\\img_1.png"));

        byte[] img2Bute = Files.readAllBytes(Paths.get("C:\\Users\\aximsoft\\Downloads\\" +
                "practice\\practice\\src\\main\\resources\\static\\img.png"));

        String img1Encoded = Base64.getEncoder().encodeToString(img1Bute);
        String img2Encoded = Base64.getEncoder().encodeToString(img2Bute);

        return ResponseEntity.ok(img1Encoded.equals(img2Encoded));
    }
}
