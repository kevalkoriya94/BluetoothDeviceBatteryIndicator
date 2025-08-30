package com.bluetooth.device.battery.indicator.widget.activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import com.appizona.yehiahd.fastsave.FastSave;
import com.bluetooth.device.battery.indicator.widget.R;
import com.bluetooth.device.battery.indicator.widget.adapter.IntroViewPagerAdapter;
import com.bluetooth.device.battery.indicator.widget.ads.AdmobAdsHelper;
import com.bluetooth.device.battery.indicator.widget.model.ScreenItem;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;

public class IntroAppActivity extends AppCompatActivity {
    IntroViewPagerAdapter introViewPagerAdapter;
    TabLayout tabIndicator;
    Button btnSkip;
    ImageView btnGetStarted;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

//        if (restorePrefData()) {
//            Intent mainActivity = new Intent(getApplicationContext(), StartPolicyActivity.class);
//            startActivity(mainActivity);
//            finish();
//        }

        setContentView(R.layout.activity_intro);
        //Views
        btnSkip = findViewById(R.id.btn_skip);
        btnGetStarted = findViewById(R.id.btn_get_started);

        tabIndicator = findViewById(R.id.tab_indicator);

        //fill data description
        final List<ScreenItem> mList = new ArrayList<>();
        mList.add(new ScreenItem("Manage All Paired Devices", "", R.drawable.img1));
        mList.add(new ScreenItem("Check Bluetooth Battery Levels", "", R.drawable.img2));
        mList.add(new ScreenItem("Bluetooth Battery Level Widget", "", R.drawable.img3));

        //Setup ViewPager
        ViewPager screenPager = findViewById(R.id.screen_viewpager);
        introViewPagerAdapter = new IntroViewPagerAdapter(this, mList);
        screenPager.setAdapter(introViewPagerAdapter);

        //setup tab layout with viewpager
        tabIndicator.setupWithViewPager(screenPager);


        //skip button
        btnSkip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                gotNext();
            }
        });

        tabIndicator.addOnTabSelectedListener(new TabLayout.BaseOnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getPosition() == mList.size() - 1) {
                    loadLastScreen();
                } else {
                    btnSkip.setVisibility(View.VISIBLE);
                    tabIndicator.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });

        AdmobAdsHelper.smallnativeAds(this,findViewById(R.id.ad_view_container)
                ,findViewById(R.id.adspace)
                ,findViewById(R.id.native_banner_ad_container));

        //get started button
        btnGetStarted.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Log.e("TAG", "onClick: "+tabIndicator.getSelectedTabPosition());
                if(tabIndicator.getSelectedTabPosition()<(mList.size() - 1)){
                    screenPager.setCurrentItem(tabIndicator.getSelectedTabPosition()+1);
                }else{
                    gotNext();
                }
            }
        });
    }

    public void gotNext(){
        Intent mainActivity = new Intent(getApplicationContext(), StartPolicyActivity.class);
        startActivity(mainActivity);
        savePrefsData();
        finish();
    }

    private boolean restorePrefData() {
        return FastSave.getInstance().getBoolean("STARTED",false);
    }

    private void savePrefsData() {
        FastSave.getInstance().saveBoolean("STARTED",true);
    }

    private void loadLastScreen() {
        btnSkip.setVisibility(View.INVISIBLE);
        btnGetStarted.setVisibility(View.VISIBLE);
        tabIndicator.setVisibility(View.INVISIBLE);
    }
}
