package com.example.lottery.model;

public record DrawResult(boolean success, String message, Prize prize, int remainingDraws) {
}
