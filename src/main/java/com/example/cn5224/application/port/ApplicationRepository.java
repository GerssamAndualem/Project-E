package com.example.cn5224.application.port;

import com.example.cn5224.domain.model.TradeApplication;
import java.util.List;

public interface ApplicationRepository {
    void save(TradeApplication app);
    List<TradeApplication> findAll();
    // This is the method the error is complaining about
    TradeApplication findById(Long id);
}