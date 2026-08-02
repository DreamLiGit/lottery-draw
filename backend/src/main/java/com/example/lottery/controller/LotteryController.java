package com.example.lottery.controller;

import com.example.lottery.model.DrawResult;
import com.example.lottery.model.Prize;
import com.example.lottery.service.LotteryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/lottery")
public class LotteryController {
    private final LotteryService lotteryService;

    public LotteryController(LotteryService lotteryService) {
        this.lotteryService = lotteryService;
    }

    @GetMapping("/activity")
    public Map<String, Object> activity() {
        List<Prize> prizes = lotteryService.getPrizes();
        return Map.of("title", "夏日幸运抽奖", "prizes", prizes,
                "remainingDraws", lotteryService.getRemainingDraws());
    }

    @PostMapping("/draw")
    public DrawResult draw() {
        return lotteryService.draw();
    }

    @PostMapping("/reset")
    public Map<String, Object> reset() {
        return Map.of("message", "已重置抽奖次数", "remainingDraws", lotteryService.reset());
    }
}
