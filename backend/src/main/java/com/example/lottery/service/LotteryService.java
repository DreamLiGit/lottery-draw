package com.example.lottery.service;

import com.example.lottery.model.DrawResult;
import com.example.lottery.model.Prize;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class LotteryService {
    private static final int INITIAL_DRAWS = 3;
    private final List<Prize> prizes = List.of(
            new Prize(1L, "一等奖", "蓝牙耳机一副", "🎧", 5),
            new Prize(2L, "二等奖", "50 元购物券", "🎫", 15),
            new Prize(3L, "三等奖", "咖啡兑换券", "☕", 25),
            new Prize(4L, "幸运奖", "谢谢参与，再接再厉", "🍀", 55)
    );
    private int remainingDraws = INITIAL_DRAWS;

    public List<Prize> getPrizes() {
        return prizes;
    }

    public synchronized int getRemainingDraws() {
        return remainingDraws;
    }

    public synchronized DrawResult draw() {
        if (remainingDraws <= 0) {
            return new DrawResult(false, "今天的抽奖次数已经用完啦", null, 0);
        }
        remainingDraws--;
        Prize prize = pickPrize();
        return new DrawResult(true, "恭喜你抽中了" + prize.name() + "！", prize, remainingDraws);
    }

    public synchronized int reset() {
        remainingDraws = INITIAL_DRAWS;
        return remainingDraws;
    }

    private Prize pickPrize() {
        int random = ThreadLocalRandom.current().nextInt(100) + 1;
        int total = 0;
        for (Prize prize : prizes) {
            total += prize.probability();
            if (random <= total) {
                return prize;
            }
        }
        return prizes.get(prizes.size() - 1);
    }
}
