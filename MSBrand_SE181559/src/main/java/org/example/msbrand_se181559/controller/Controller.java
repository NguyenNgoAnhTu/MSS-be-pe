package org.example.msbrand_se181559.controller;

import org.example.msbrand_se181559.dto.BlindBoxRequest;
import org.example.msbrand_se181559.service.BlindBoxService;
import org.example.msbrand_se181559.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/brands")
@RequiredArgsConstructor
public class Controller {
    private final BlindBoxService blindBoxService;
    @GetMapping("/name")
    public ApiResponse<String> getBrandName(@RequestParam Integer id) {
        String name = blindBoxService.getBlindBoxNameById(id);
        return ApiResponse.ok(name);
    }
    @PostMapping("/create")
    public ApiResponse<?> create(@RequestBody BlindBoxRequest request){
        blindBoxService.create(request);
        return ApiResponse.ok("Blind box created successfully");
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse<?> delete(@PathVariable Integer id){
        blindBoxService.deleteById(id);
        return ApiResponse.ok("Blind box deleted successfully");
    }
    @PutMapping("/update/{id}")
    public ApiResponse<?> update(@PathVariable Integer id, @RequestBody BlindBoxRequest request){
        blindBoxService.update(id, request);
        return ApiResponse.ok("Blind box updated successfully");
    }
    @GetMapping("/all")
    public ApiResponse<?> getAll() {
        return ApiResponse.ok(blindBoxService.getAll());
    }
}
