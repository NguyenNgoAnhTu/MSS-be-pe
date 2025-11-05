package org.example.msbrand_se181559.service;


import org.example.msbrand_se181559.dto.BlindBoxRequest;
import org.example.msbrand_se181559.dto.BlindBoxResponse;
import org.example.msbrand_se181559.model.Brand;

import java.util.List;

public interface BlindBoxService {
    void create(BlindBoxRequest request);
    void deleteById(Integer id);
    void update(Integer id, BlindBoxRequest request);
    String getBlindBoxNameById(Integer id);
    List<Brand> getAll();
}
