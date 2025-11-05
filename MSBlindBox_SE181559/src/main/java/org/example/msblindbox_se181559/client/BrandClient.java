package org.example.msblindbox_se181559.client;


import org.example.msblindbox_se181559.dto.BlindBoxRequest;
import org.example.msblindbox_se181559.util.ApiResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "msbrand", url = "${BRAND_SERVICE_URL:http://localhost:8082/api/brands}")
public interface BrandClient {
    @GetMapping("/name")
    ApiResponse<String> getBrandName(@RequestParam("id") Integer id);
    @PostMapping("/create")
    ApiResponse<?> create(@RequestBody BlindBoxRequest request);
    @DeleteMapping("/delete/{id}")
    ApiResponse<?> delete(@PathVariable("id") Integer id);
    @PutMapping("/update/{id}")
    ApiResponse<?> update(@PathVariable("id") Integer id, @RequestBody BlindBoxRequest request);
}
