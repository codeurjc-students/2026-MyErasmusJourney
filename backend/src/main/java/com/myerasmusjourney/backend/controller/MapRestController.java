package com.myerasmusjourney.backend.controller;

import com.myerasmusjourney.backend.dto.AddressDTO;
import com.myerasmusjourney.backend.service.MapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v2/locations")
public class MapRestController {

    @Autowired
    private MapService mapService;

    @GetMapping("/autocomplete")
    public List<AddressDTO> autocompleteLocation(@RequestParam String text) {
        return mapService.autofillAddress(text);
    }
}
