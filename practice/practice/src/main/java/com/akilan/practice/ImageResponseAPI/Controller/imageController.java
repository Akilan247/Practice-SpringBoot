package com.akilan.practice.ImageResponseAPI.Controller;

import be.tarsos.dsp.AudioDispatcher;
import com.akilan.practice.ImageResponseAPI.Exception.ImageNotFoundException;
import com.akilan.practice.ImageResponseAPI.Service.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.awt.image.BufferedImage;
import java.io.*;
import be.tarsos.dsp.AudioEvent;
import be.tarsos.dsp.AudioProcessor;
import be.tarsos.dsp.io.jvm.AudioDispatcherFactory;
import ru.yandex.qatools.ashot.comparison.ImageDiff;
import ru.yandex.qatools.ashot.comparison.ImageDiffer;

import javax.imageio.ImageIO;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Base64;

@RestController
public class imageController {

    @Autowired
    public ImageService imageService;

    @GetMapping("/img/{id}")
    public ResponseEntity<InputStreamResource> getImageBYId(@PathVariable int id) throws IOException, ImageNotFoundException {

//        File file = new File("C:\\Users\\aximsoft\\Downloads\\practice\\" +
//                "practice\\src\\main\\resources\\static\\img2.png");

        FileSystemResource img = new FileSystemResource(imageService.getImage(id));

         String mediaType = Files.probeContentType(imageService.getImage(id));

        System.out.println(mediaType);

        return ResponseEntity
                .ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(new InputStreamResource(img.getInputStream()));
    }

    @GetMapping("/img")
    public ResponseEntity<byte[]> getImgByByte() throws IOException, ImageNotFoundException {
        byte[] bytes = Files.readAllBytes(Paths.get("C:\\Users\\aximsoft\\Downloads\\practice" +
                "\\practice\\src\\main\\resources\\static\\img2.png"));


        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_PNG)
                .body(bytes);
    }
}
