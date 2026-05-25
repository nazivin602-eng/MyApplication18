package com.example.myapplication.data;

import com.example.myapplication.models.OnboardingItem;
import java.util.LinkedList;
import java.util.Queue;

public class OnboardingData {
    private Queue<OnboardingItem> itemsQueue;
    private int totalItems;

    public OnboardingData() {
        itemsQueue = new LinkedList<>();
        initializeItems();
        totalItems = itemsQueue.size();
    }

    private void initializeItems() {
        itemsQueue.add(new OnboardingItem(R.drawable.onboarding1, "Добро пожаловать", "Откройте для себя новые возможности"));
        itemsQueue.add(new OnboardingItem(R.drawable.onboarding2, "Удобный интерфейс", "Интуитивно понятное управление"));
        itemsQueue.add(new OnboardingItem(R.drawable.onboarding3, "Будьте в курсе", "Все новости в одном месте"));
    }

    public OnboardingItem getNextItem() {
        return itemsQueue.poll();
    }

    public int getRemainingItemsCount() {
        return itemsQueue.size();
    }

    public int getTotalItems() {
        return totalItems;
    }

    public boolean hasNext() {
        return !itemsQueue.isEmpty();
    }
}