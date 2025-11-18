package com.akilan.practice.ImageResponseAPI.Service;

import com.akilan.practice.ImageResponseAPI.Exception.ImageNotFoundException;
import org.springframework.stereotype.Service;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ImageService {

    Map<Integer, Path> map;

    public ImageService(){
        map = new HashMap<>();

        map.put(1, Paths.get("C:\\Users\\aximsoft\\Downloads\\practice\\practice" +
                "\\src\\main\\resources\\static\\img1.png"));
        map.put(2, Paths.get("C:\\Users\\aximsoft\\Downloads\\practice\\practice" +
                "\\src\\main\\resources\\static\\img2.png"));
        map.put(3, Paths.get("C:\\Users\\aximsoft\\Downloads\\practice\\practice" +
                "\\src\\main\\resources\\static\\img3.png"));
    }

    public Path getImage(int id) throws ImageNotFoundException {
        if (!map.containsKey(id)){
            throw new ImageNotFoundException("Image not found");
        }

        return map.get(id);
    }

    public List<Path> getAllPaths() {

        List<Path> paths = new ArrayList<>();
        for (Path path : map.values()){
            paths.add(path);
        }

        return paths;
    }
}
