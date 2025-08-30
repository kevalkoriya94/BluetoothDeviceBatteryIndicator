package com.bluetooth.device.battery.indicator.widget.activity;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.bluetooth.device.battery.indicator.widget.ads.AdmobAdsHelper;
import com.bluetooth.device.battery.indicator.widget.databinding.ActivityExitBinding;


public class ExitActivity extends AppCompatActivity {
    ActivityExitBinding binding;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityExitBinding inflate = ActivityExitBinding.inflate(getLayoutInflater());
        this.binding = inflate;
        setContentView(inflate.getRoot());
        AdmobAdsHelper.is_show_open_ad = true;
        this.binding.tvExit.setOnClickListener(new View.OnClickListener() { // from class: com.bluetooth.device.battery.indicator.widget.activity.ExitActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExitActivity.this.m59x2659f06c(view);
            }
        });
        this.binding.tvCancel.setOnClickListener(new View.OnClickListener() { // from class: com.bluetooth.device.battery.indicator.widget.activity.ExitActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExitActivity.this.m60x17ab7fed(view);
            }
        });
        AdmobAdsHelper.smallnativeAds(this, this.binding.adViewContainer, this.binding.adspace, this.binding.nativeBannerAdContainer);
    }

    /* renamed from: lambda$onCreate$0$com-bluetooth-device-battery-indicator-widget-activity-ExitActivity */
    void m59x2659f06c(View view) {
        finishAffinity();
    }

    /* renamed from: lambda$onCreate$1$com-bluetooth-device-battery-indicator-widget-activity-ExitActivity */
    void m60x17ab7fed(View view) {
        finish();
    }
}
