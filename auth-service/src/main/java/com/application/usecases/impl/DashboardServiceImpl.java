package com.application.usecases.impl;

import com.application.usecases.DashBoardService;
import com.common_utils.APIResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashBoardService {


    @Override
    public ResponseEntity<APIResponse<?>> getBalanceAndStatics() {
        return null;
    }

    @Override
    public ResponseEntity<APIResponse<?>> getTransaction() {
        return null;
    }

    @Override
    public ResponseEntity<APIResponse<?>> getAnalytics() {
        return null;
    }
}
