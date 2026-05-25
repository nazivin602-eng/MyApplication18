package com.example.myapplication.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.example.myapplication.R;
import com.example.myapplication.adapters.OnboardingPagerAdapter;
import com.example.myapplication.data.OnboardingData;
import com.example.myapplication.models.OnboardingItem;
import java.util.ArrayList;
import java.util.List;

public class OnboardingActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private Button actionButton;
    private LinearLayout dotsContainer;
    private OnboardingPagerAdapter adapter;
    private List<OnboardingItem> items = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        initViews();
        loadData();
        setupViewPager();
        setupDots();
        setupButton();
    }

    private void initViews() {
        viewPager = findViewById(R.id.view_pager);
        actionButton = findViewById(R.id.action_button);
        dotsContainer = findViewById(R.id.dots_container);
    }

    private void loadData() {
        OnboardingData data = new OnboardingData();
        // Для ViewPager2 нужно получить все элементы
        items.add(new OnboardingItem(R.drawable.onboarding1, "Добро пожаловать", "Откройте для себя новые возможности"));
        items.add(new OnboardingItem(R.drawable.onboarding2, "Удобный интерфейс", "Интуитивно понятное управление"));
        items.add(new OnboardingItem(R.drawable.onboarding3, "Будьте в курсе", "Все новости в одном месте"));
    }

    private void setupViewPager() {
        adapter = new OnboardingPagerAdapter(items);
        viewPager.setAdapter(adapter);

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                updateDots(position);
                updateButtonText(position);
            }
        });
    }

    private void setupDots() {
        for (int i = 0; i < items.size(); i++) {
            View dot = new View(this);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(8, 0, 8, 0);
            dot.setLayoutParams(params);
            dot.setBackgroundResource(R.drawable.dot_inactive);
            dotsContainer.addView(dot);
        }
        updateDots(0);
    }

    private void updateDots(int position) {
        for (int i = 0; i < dotsContainer.getChildCount(); i++) {
            View dot = dotsContainer.getChildAt(i);
            dot.setBackgroundResource(i == position ? R.drawable.dot_active : R.drawable.dot_inactive);
        }
    }

    private void updateButtonText(int position) {
        if (position == items.size() - 1) {
            actionButton.setText("Начать");
        } else {
            actionButton.setText("Пропустить");
        }
    }

    private void setupButton() {
        actionButton.setOnClickListener(v -> {
            if (viewPager.getCurrentItem() == items.size() - 1) {
                navigateToSignIn();
            } else {
                viewPager.setCurrentItem(items.size() - 1);
            }
        });
    }

    private void navigateToSignIn() {
        startActivity(new Intent(this, SignInActivity.class));
        finish();
    }
}
