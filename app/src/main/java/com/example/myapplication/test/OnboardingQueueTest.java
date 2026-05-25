package com.example.myapplication.test;

import com.example.myapplication.data.OnboardingData;
import com.example.myapplication.models.OnboardingItem;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class OnboardingQueueTest {

    private OnboardingData onboardingData;

    @Before
    public void setUp() {
        onboardingData = new OnboardingData();
    }

    @Test
    public void testImageAndTextExtractedCorrectly_Red() {
        OnboardingItem firstItem = onboardingData.getNextItem();

        assertNotNull(firstItem);
        assertNotEquals(0, firstItem.getImageResId());
        assertNotNull(firstItem.getTitle());
        assertNotNull(firstItem.getDescription());
    }

    @Test
    public void testQueueDecreasesOnExtraction_Red() {
        int initialCount = onboardingData.getRemainingItemsCount();
        onboardingData.getNextItem();
        int afterFirstExtraction = onboardingData.getRemainingItemsCount();

        assertEquals(initialCount - 1, afterFirstExtraction);

        onboardingData.getNextItem();
        int afterSecondExtraction = onboardingData.getRemainingItemsCount();
        assertEquals(initialCount - 2, afterSecondExtraction);
    }

    @Test
    public void testNavigationDotsSetCorrectly_Red() {
        int totalItems = onboardingData.getTotalItems();

        assertTrue(totalItems > 1);
        assertEquals(3, totalItems);

        assertTrue(onboardingData.hasNext());
    }
}