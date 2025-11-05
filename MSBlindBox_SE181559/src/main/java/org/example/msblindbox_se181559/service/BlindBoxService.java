package org.example.msblindbox_se181559.service;

import org.example.msblindbox_se181559.dto.BlindBoxRequest;
import org.example.msblindbox_se181559.dto.BlindBoxResponse;
import org.example.msblindbox_se181559.model.BlindBoxCategories;

import java.util.List;

public interface BlindBoxService {
    BlindBoxResponse create(BlindBoxRequest request);
    BlindBoxResponse getById(Integer id);
    List<BlindBoxResponse> getAll();
    void deleteById(Integer id);
    BlindBoxResponse update(Integer id, BlindBoxRequest request);
    List<BlindBoxCategories> getAllCategory();
}
