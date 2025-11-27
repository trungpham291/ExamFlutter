package com.example.travelbackend.controller;

import com.example.travelbackend.model.Place;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@CrossOrigin(origins = "*") // ✅ DÒNG QUAN TRỌNG
@RestController
public class PlaceController {

    @GetMapping("/api/places")
    public List<Place> getAllPlace() {
        return Arrays.asList(
                new Place(
                        1L,
                        "Ha Long Bay",
                        "Vietnam",
                        "https://picsum.photos/id/1018/400/300",
                        "Emerald waters and limestone islands."
                ),
                new Place(
                        2L,
                        "Hoi An Ancient Town",
                        "Vietnam",
                        "https://picsum.photos/id/1015/400/300",
                        "Colorful lanterns and old riverside houses."
                ),
                new Place(
                        3L,
                        "Da Nang",
                        "Vietnam",
                        "https://picsum.photos/id/1016/400/300",
                        "Beautiful beaches and Dragon Bridge."
                )
        );
    }
}
