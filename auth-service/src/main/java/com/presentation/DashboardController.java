//package com.presentation;
//
//import com.application.usecases.DashBoardService;
//import com.common_utils.APIResponse;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/api/v1/dashboard")
//public class DashboardController {
//
//    private final DashBoardService dashBoardService;
//
//    @GetMapping("/summary")
//    public ResponseEntity<APIResponse<?>> getBalanceAndStatistics(){
//        return dashBoardService.getBalanceAndStatics();
//    }
//
//    @GetMapping("/transaction")
//    public ResponseEntity<APIResponse<?>> getTransactions(){
//        return dashBoardService.getTransaction();
//    }
//
//    @GetMapping("/analytics")
//    public ResponseEntity<APIResponse<?>> getAnalytics(){
//        return dashBoardService.getAnalytics();
//    }
//}
