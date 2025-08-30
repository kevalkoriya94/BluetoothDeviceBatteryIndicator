package com.bluetooth.device.battery.indicator.widget.activity;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.webkit.internal.AssetHelper;

import com.bluetooth.device.battery.indicator.widget.R;
import com.bluetooth.device.battery.indicator.widget.ads.AdmobAdsHelper;
import com.bluetooth.device.battery.indicator.widget.audio.AudioVolumeObserver;
import com.bluetooth.device.battery.indicator.widget.audio.OnAudioVolumeChangedListener;
import com.bluetooth.device.battery.indicator.widget.connections.ConnectDisconnect;
import com.bluetooth.device.battery.indicator.widget.notification.NotificationHelper;
import com.bluetooth.device.battery.indicator.widget.reciever.AlarmReceiver;
import com.bluetooth.device.battery.indicator.widget.service.BluetoothService;
import com.bluetooth.device.battery.indicator.widget.util.SharedPrefsUtils;
import com.facebook.ads.NativeAdLayout;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;


public class SettingActivity extends AppCompatActivity {
    public static final String ACTION_CLOSE = "ACTION_CLOSE";
    public static NotificationHelper btMyNotification;
    AudioManager audioManager;
    BluetoothAdapter bluetoothAdapter;
    BroadcastReceiver broadcastReceiver;
    AudioVolumeObserver btAudioVolumeObserver;
    AudioVolumeObserver btAudioVolumeObserver2;
    RelativeLayout btnWidgetSetting;
    BluetoothDevice device;
    Boolean hsp;
    ImageView imgA2dp;
    RelativeLayout imgBt;
    ImageView imgHsp;
    boolean isService;
    RelativeLayout linBlueInfo;
    BluetoothAdapter mBluetoothAdapter;
    SeekBar seekBarBt;
    SeekBar seekBarVolume;
    Toolbar toolbar;
    TextView txtConnectA2dp;
    TextView txtConnectHsp;
    TextView txtDisconnectA2dp;
    TextView txtDisconnectHsp;
    TextView txtName;
    TextView txtStatus;
    List<BluetoothDevice> connected = new ArrayList();
    Boolean isPause = false;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_setting);
        AdmobAdsHelper.is_show_open_ad = true;
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.toolbar = toolbar;
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(false);
        this.toolbar.setOverflowIcon(getDrawable(R.drawable.ic_baseline_settings_24));
        if (!checkPermission()) {
            requestPermission();
        }
        IntentFilter intentFilter = new IntentFilter("ACTION_CLOSE");
        FirstReceiver firstReceiver = new FirstReceiver();
        if (Build.VERSION.SDK_INT >= 26) {
            registerReceiver(firstReceiver, intentFilter, 4);
        } else {
            registerReceiver(firstReceiver, intentFilter);
        }
        this.audioManager = (AudioManager) getSystemService("audio");
        this.btnWidgetSetting = (RelativeLayout) findViewById(R.id.btnWidgetSetting);
        this.imgBt = (RelativeLayout) findViewById(R.id.imgBt);
        this.linBlueInfo = (RelativeLayout) findViewById(R.id.linBlueInfo);
        this.imgBt.setOnClickListener(new View.OnClickListener() { // from class: com.bluetooth.device.battery.indicator.widget.activity.SettingActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingActivity.this.m66x87cb8f00(view);
            }
        });
        this.linBlueInfo.setOnClickListener(new View.OnClickListener() { // from class: com.bluetooth.device.battery.indicator.widget.activity.SettingActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingActivity.this.m67xa1643df(view);
            }
        });
        initView();
        this.bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        this.hsp = Boolean.valueOf(SharedPrefsUtils.getBooleanPreference(getApplicationContext(), "hsp", false));
        setSeekBars();
        if (this.hsp.booleanValue()) {
            this.imgHsp.setImageTintList(ColorStateList.valueOf(Color.parseColor("#666AFF")));
            this.imgA2dp.setImageTintList(ColorStateList.valueOf(Color.parseColor("#000000")));
            this.txtConnectHsp.setEnabled(false);
            this.txtConnectA2dp.setEnabled(true);
            this.txtDisconnectHsp.setEnabled(true);
            this.txtDisconnectA2dp.setEnabled(false);
            this.txtConnectHsp.setText("Connected");
            this.txtConnectA2dp.setText("Connect");
        } else {
            this.imgA2dp.setImageTintList(ColorStateList.valueOf(Color.parseColor("#666AFF")));
            this.imgHsp.setImageTintList(ColorStateList.valueOf(Color.parseColor("#000000")));
            this.txtConnectHsp.setEnabled(true);
            this.txtConnectA2dp.setEnabled(false);
            this.txtDisconnectHsp.setEnabled(false);
            this.txtDisconnectA2dp.setEnabled(true);
            this.txtConnectHsp.setText("Connect");
            this.txtConnectA2dp.setText("Connected");
        }
        getConnectedDevices();
        if (this.connected.size() > 0) {
            BluetoothDevice bluetoothDevice = this.connected.get(0);
            this.device = bluetoothDevice;
            this.txtName.setText(bluetoothDevice.getName());
            this.txtStatus.setText("Bluetooth device connected");
            if (!isConnected(this.device)) {
                this.imgHsp.setImageTintList(ColorStateList.valueOf(Color.parseColor("#000000")));
                this.imgA2dp.setImageTintList(ColorStateList.valueOf(Color.parseColor("#000000")));
                this.txtConnectHsp.setEnabled(true);
                this.txtConnectA2dp.setEnabled(true);
                this.txtDisconnectHsp.setEnabled(false);
                this.txtDisconnectA2dp.setEnabled(false);
                this.txtConnectHsp.setText("Connect");
                this.txtConnectA2dp.setText("Connect");
            }
        } else {
            this.imgHsp.setImageTintList(ColorStateList.valueOf(Color.parseColor("#000000")));
            this.imgA2dp.setImageTintList(ColorStateList.valueOf(Color.parseColor("#000000")));
            this.txtConnectHsp.setEnabled(true);
            this.txtConnectA2dp.setEnabled(true);
            this.txtDisconnectHsp.setEnabled(false);
            this.txtDisconnectA2dp.setEnabled(false);
            this.txtName.setText("");
            this.txtStatus.setText("No device connected");
            this.txtConnectHsp.setText("Connect");
            this.txtConnectA2dp.setText("Connect");
        }
        this.txtConnectHsp.setOnClickListener(new View.OnClickListener() { // from class: com.bluetooth.device.battery.indicator.widget.activity.SettingActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingActivity.this.m68x8c60f8be(view);
            }
        });
        this.txtConnectA2dp.setOnClickListener(new View.OnClickListener() { // from class: com.bluetooth.device.battery.indicator.widget.activity.SettingActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingActivity.this.m69xeabad9d(view);
            }
        });
        this.txtDisconnectA2dp.setOnClickListener(new View.OnClickListener() { // from class: com.bluetooth.device.battery.indicator.widget.activity.SettingActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingActivity.this.m70x90f6627c(view);
            }
        });
        this.txtDisconnectHsp.setOnClickListener(new View.OnClickListener() { // from class: com.bluetooth.device.battery.indicator.widget.activity.SettingActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingActivity.this.m71x1341175b(view);
            }
        });
        this.btnWidgetSetting.setOnClickListener(new View.OnClickListener() { // from class: com.bluetooth.device.battery.indicator.widget.activity.SettingActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingActivity.this.m72x958bcc3a(view);
            }
        });
        boolean booleanPreference = SharedPrefsUtils.getBooleanPreference(getApplicationContext(), NotificationCompat.CATEGORY_SERVICE, false);
        this.isService = booleanPreference;
        if (booleanPreference) {
            if (!this.bluetoothAdapter.isEnabled()) {
                startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 0);
            } else {
                btMyNotification = new NotificationHelper(this);
                prepareForService();
                sendBroadcast(new Intent(getApplicationContext(), (Class<?>) AlarmReceiver.class).setAction("update"));
                SharedPrefsUtils.setBooleanPreference(getApplicationContext(), NotificationCompat.CATEGORY_SERVICE, true);
            }
        }
        initReceiver();
        this.mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
    }

    /* renamed from: lambda$onCreate$0$com-bluetooth-device-battery-indicator-widget-activity-SettingActivity */
    void m66x87cb8f00(View view) {
        AdmobAdsHelper.showAdsNumberCount++;
        startActivity(new Intent("android.settings.BLUETOOTH_SETTINGS"));
    }

    /* renamed from: lambda$onCreate$1$com-bluetooth-device-battery-indicator-widget-activity-SettingActivity */
    void m67xa1643df(View view) {
        Intent intent = new Intent(this, (Class<?>) BluetoothInfoActivity.class);
        intent.addFlags(67108864);
        startActivity(intent);
        AdmobAdsHelper.ShowFullAds(this);
    }

    /* renamed from: lambda$onCreate$2$com-bluetooth-device-battery-indicator-widget-activity-SettingActivity */
    void m68x8c60f8be(View view) {
        connectHsp();
    }

    /* renamed from: lambda$onCreate$3$com-bluetooth-device-battery-indicator-widget-activity-SettingActivity */
    void m69xeabad9d(View view) {
        connectA2dp();
    }

    /* renamed from: lambda$onCreate$4$com-bluetooth-device-battery-indicator-widget-activity-SettingActivity */
    void m70x90f6627c(View view) {
        AdmobAdsHelper.showAdsNumberCount++;
        disconnectDevice();
        this.hsp = Boolean.valueOf(SharedPrefsUtils.getBooleanPreference(getApplicationContext(), "hsp", false));
        this.imgHsp.setImageTintList(ColorStateList.valueOf(Color.parseColor("#000000")));
        this.imgA2dp.setImageTintList(ColorStateList.valueOf(Color.parseColor("#000000")));
        this.txtConnectHsp.setText("Connect");
        this.txtConnectA2dp.setText("Connect");
    }

    /* renamed from: lambda$onCreate$5$com-bluetooth-device-battery-indicator-widget-activity-SettingActivity */
    void m71x1341175b(View view) {
        AdmobAdsHelper.showAdsNumberCount++;
        disconnectDevice();
        this.hsp = Boolean.valueOf(SharedPrefsUtils.getBooleanPreference(getApplicationContext(), "hsp", false));
        this.txtConnectHsp.setText("Connect");
        this.txtConnectA2dp.setText("Connect");
    }

    /* renamed from: lambda$onCreate$6$com-bluetooth-device-battery-indicator-widget-activity-SettingActivity */
    void m72x958bcc3a(View view) {
        startActivity(new Intent(getApplicationContext(), (Class<?>) CreateWidgetActivity.class));
        AdmobAdsHelper.ShowFullAds(this);
    }

    public void getConnectedDevices() {
        this.connected = ((BluetoothManager) getSystemService("bluetooth")).getConnectedDevices(7);
        Set<BluetoothDevice> bondedDevices = BluetoothAdapter.getDefaultAdapter().getBondedDevices();
        new ArrayList();
        for (BluetoothDevice bluetoothDevice : bondedDevices) {
            if (isConnected(bluetoothDevice)) {
                this.connected.add(bluetoothDevice);
            }
        }
        if (this.connected.size() > 0) {
            this.device = this.connected.get(0);
        }
    }

    public void disconnectDevice() {
        getConnectedDevices();
        if (this.connected.size() > 0) {
            ConnectDisconnect connectDisconnect = new ConnectDisconnect(this);
            connectDisconnect.manageConnection(2, this.device.getAddress());
            connectDisconnect.manageConnection(1, this.device.getAddress());
        }
    }

    public void connectA2dp() {
        AdmobAdsHelper.showAdsNumberCount++;
        if (this.device != null) {
            this.hsp = Boolean.valueOf(SharedPrefsUtils.getBooleanPreference(getApplicationContext(), "hsp", false));
            if (isConnected(this.device)) {
                Toast makeText = Toast.makeText(getApplicationContext(), "Please disconnect HSP first and try again", 0);
                makeText.setGravity(17, 0, 0);
                makeText.show();
                return;
            } else {
                initReceiver();
                SharedPrefsUtils.setBooleanPreference(getApplicationContext(), "hsp", false);
                ConnectDisconnect connectDisconnect = new ConnectDisconnect(this);
                connectDisconnect.manageConnection(1, this.device.getAddress());
                connectDisconnect.method3(1, this.device.getAddress());
                return;
            }
        }
        Toast makeText2 = Toast.makeText(getApplicationContext(), "Please connect to any device", 0);
        makeText2.setGravity(17, 0, 0);
        makeText2.show();
    }

    public void connectHsp() {
        AdmobAdsHelper.showAdsNumberCount++;
        if (this.device != null) {
            this.hsp = Boolean.valueOf(SharedPrefsUtils.getBooleanPreference(getApplicationContext(), "hsp", false));
            if (isConnected(this.device)) {
                Toast makeText = Toast.makeText(getApplicationContext(), "Please disconnect A2DP first and try again", 0);
                makeText.setGravity(17, 0, 0);
                makeText.show();
                return;
            } else {
                initReceiver();
                SharedPrefsUtils.setBooleanPreference(getApplicationContext(), "hsp", true);
                ConnectDisconnect connectDisconnect = new ConnectDisconnect(this);
                connectDisconnect.manageConnection(1, this.device.getAddress());
                connectDisconnect.method3(1, this.device.getAddress());
                return;
            }
        }
        Toast makeText2 = Toast.makeText(getApplicationContext(), "Please connect to any device", 0);
        makeText2.setGravity(17, 0, 0);
        makeText2.show();
    }

    private void initReceiver() {
        BroadcastReceiver broadcastReceiver = this.broadcastReceiver;
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (Exception unused) {
            }
            this.broadcastReceiver = null;
        }
        this.broadcastReceiver = new BroadcastReceiver() { // from class: com.bluetooth.device.battery.indicator.widget.activity.SettingActivity.1
            @Override
            public void onReceive(Context context, Intent intent) {
                AudioManager audioManager = (AudioManager) SettingActivity.this.getSystemService("audio");
                if (intent.getAction().equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                    int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    if (intExtra == -1 || intExtra == 0) {
                        SettingActivity.this.imgHsp.setImageTintList(ColorStateList.valueOf(Color.parseColor("#000000")));
                        SettingActivity.this.imgA2dp.setImageTintList(ColorStateList.valueOf(Color.parseColor("#000000")));
                        SettingActivity.this.txtConnectHsp.setEnabled(true);
                        SettingActivity.this.txtConnectA2dp.setEnabled(true);
                        SettingActivity.this.txtDisconnectHsp.setEnabled(false);
                        SettingActivity.this.txtDisconnectA2dp.setEnabled(false);
                        SettingActivity.this.txtName.setText(bluetoothDevice.getName());
                        SettingActivity.this.txtStatus.setText("Disconnected");
                        if (Build.VERSION.SDK_INT >= 26) {
                            SharedPrefsUtils.setBooleanPreference(context, "hsp", false);
                        }
                        SettingActivity.this.txtConnectHsp.setText("Connect");
                        SettingActivity.this.txtConnectA2dp.setText("Connect");
                        return;
                    }
                    if (SettingActivity.this.device == null || !SettingActivity.isConnected(SettingActivity.this.device)) {
                        SettingActivity.this.device = bluetoothDevice;
                    }
                    SettingActivity.this.txtName.setText(bluetoothDevice.getName());
                    SettingActivity.this.txtStatus.setText("Bluetooth device connected");
                    SettingActivity settingActivity = SettingActivity.this;
                    settingActivity.hsp = Boolean.valueOf(SharedPrefsUtils.getBooleanPreference(settingActivity.getApplicationContext(), "hsp", false));
                    try {
                        if (SettingActivity.this.hsp.booleanValue()) {
                            audioManager.setMode(3);
                            SettingActivity.this.resetSco(audioManager);
                            audioManager.setBluetoothA2dpOn(false);
                            audioManager.setBluetoothScoOn(true);
                            try {
                                Thread.sleep(500L);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            audioManager.startBluetoothSco();
                            if (intExtra == 2 && SettingActivity.this.hsp.booleanValue() && Build.VERSION.SDK_INT >= 26) {
                                audioManager.setStreamVolume(6, 15, 5);
                                audioManager.adjustStreamVolume(6, 0, 1);
                            }
                            SettingActivity.this.imgHsp.setImageTintList(ColorStateList.valueOf(Color.parseColor("#666AFF")));
                            SettingActivity.this.imgA2dp.setImageTintList(ColorStateList.valueOf(Color.parseColor("#000000")));
                            SettingActivity.this.txtConnectHsp.setEnabled(false);
                            SettingActivity.this.txtConnectA2dp.setEnabled(true);
                            SettingActivity.this.txtDisconnectHsp.setEnabled(true);
                            SettingActivity.this.txtDisconnectA2dp.setEnabled(false);
                            SettingActivity.this.txtConnectHsp.setText("Connected");
                            SettingActivity.this.txtConnectA2dp.setText("Connect");
                            SettingActivity.this.mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
                            SettingActivity.this.mBluetoothAdapter.getRemoteDevice(SettingActivity.this.device.getAddress());
                        } else {
                            if (audioManager.isBluetoothA2dpOn()) {
                                audioManager.stopBluetoothSco();
                                audioManager.setBluetoothScoOn(false);
                            }
                            audioManager.setMode(0);
                            audioManager.setBluetoothA2dpOn(true);
                            if (intExtra == 2 && !SettingActivity.this.hsp.booleanValue() && Build.VERSION.SDK_INT >= 26) {
                                audioManager.setStreamVolume(3, 8, 5);
                                audioManager.adjustStreamVolume(3, 0, 1);
                            }
                            SettingActivity.this.imgA2dp.setImageTintList(ColorStateList.valueOf(Color.parseColor("#666AFF")));
                            SettingActivity.this.imgHsp.setImageTintList(ColorStateList.valueOf(Color.parseColor("#000000")));
                            SettingActivity.this.txtConnectHsp.setEnabled(true);
                            SettingActivity.this.txtConnectA2dp.setEnabled(false);
                            SettingActivity.this.txtDisconnectHsp.setEnabled(false);
                            SettingActivity.this.txtDisconnectA2dp.setEnabled(true);
                            SettingActivity.this.txtConnectHsp.setText("Connect");
                            SettingActivity.this.txtConnectA2dp.setText("Connected");
                            SettingActivity.this.mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        if (Build.VERSION.SDK_INT >= 26) {
            registerReceiver(this.broadcastReceiver, intentFilter, 4);
        } else {
            registerReceiver(this.broadcastReceiver, intentFilter);
        }
    }

    private boolean checkPermission() {
        return ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_COARSE_LOCATION") == 0 && ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION") == 0 && ContextCompat.checkSelfPermission(this, "android.permission.BLUETOOTH") == 0 && ContextCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_ADMIN") == 0 && ContextCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_CONNECT") == 0 && ContextCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_ADVERTISE") == 0 && ContextCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_SCAN") == 0;
    }

    private void requestPermission() {
        ActivityCompat.requestPermissions(this, new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.BLUETOOTH", "android.permission.BLUETOOTH_ADMIN", "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_ADVERTISE", "android.permission.BLUETOOTH_SCAN"}, 101);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 101) {
            int length = iArr.length;
        }
    }

    public void resetSco(AudioManager audioManager) {
        audioManager.setMode(3);
        audioManager.stopBluetoothSco();
        audioManager.setBluetoothScoOn(false);
        audioManager.setSpeakerphoneOn(false);
        audioManager.setWiredHeadsetOn(false);
    }

    public static boolean isConnected(BluetoothDevice bluetoothDevice) {
        try {
            return ((Boolean) bluetoothDevice.getClass().getMethod("isConnected", null).invoke(bluetoothDevice, null)).booleanValue();
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    private void initView() {
        this.imgA2dp = (ImageView) findViewById(R.id.imgA2dp);
        this.imgHsp = (ImageView) findViewById(R.id.imgHsp);
        this.seekBarVolume = (SeekBar) findViewById(R.id.seekBarVolume);
        this.seekBarBt = (SeekBar) findViewById(R.id.seekBarBT);
        this.txtConnectHsp = (TextView) findViewById(R.id.txtConnectHsp);
        this.txtDisconnectHsp = (TextView) findViewById(R.id.txtDisconnectHSp);
        this.txtConnectA2dp = (TextView) findViewById(R.id.txtConnectA2dp);
        this.txtDisconnectA2dp = (TextView) findViewById(R.id.txtDisconnectA2dp);
        this.txtName = (TextView) findViewById(R.id.txtName);
        this.txtStatus = (TextView) findViewById(R.id.txtStatus);
        AdmobAdsHelper.smallnativeAds(this, (ViewGroup) findViewById(R.id.adViewContainer), (TextView) findViewById(R.id.adspace), (NativeAdLayout) findViewById(R.id.native_banner_ad_container));
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 0) {
            btMyNotification = new NotificationHelper(this);
            prepareForService();
            sendBroadcast(new Intent(getApplicationContext(), (Class<?>) AlarmReceiver.class).setAction("update"));
            SharedPrefsUtils.setBooleanPreference(getApplicationContext(), NotificationCompat.CATEGORY_SERVICE, true);
            return;
        }
        if (i == 1 && i2 == -1) {
            this.txtName.setText(this.device.getName());
        }
    }

    private void setSeekBars() {
        AudioVolumeObserver audioVolumeObserver = new AudioVolumeObserver(this);
        this.btAudioVolumeObserver = audioVolumeObserver;
        audioVolumeObserver.register(6, new OnAudioVolumeChangedListener() { // from class: com.bluetooth.device.battery.indicator.widget.activity.SettingActivity$$ExternalSyntheticLambda0
            @Override // com.bluetooth.device.battery.indicator.widget.audio.OnAudioVolumeChangedListener
            public final void onAudioVolumeChanged(int i, int i2) {
                SettingActivity.this.m73x70cb034(i, i2);
            }
        });
        AudioVolumeObserver audioVolumeObserver2 = new AudioVolumeObserver(this);
        this.btAudioVolumeObserver2 = audioVolumeObserver2;
        audioVolumeObserver2.register(3, new OnAudioVolumeChangedListener() { // from class: com.bluetooth.device.battery.indicator.widget.activity.SettingActivity$$ExternalSyntheticLambda1
            @Override // com.bluetooth.device.battery.indicator.widget.audio.OnAudioVolumeChangedListener
            public final void onAudioVolumeChanged(int i, int i2) {
                SettingActivity.this.m74x89576513(i, i2);
            }
        });
        this.seekBarBt.setProgress(this.audioManager.getStreamVolume(6));
        this.seekBarVolume.setProgress(this.audioManager.getStreamVolume(3));
        this.seekBarBt.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.bluetooth.device.battery.indicator.widget.activity.SettingActivity.2
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                try {
                    SettingActivity.this.audioManager.setStreamVolume(6, i, 5);
                    SettingActivity.this.audioManager.adjustStreamVolume(6, 0, 1);
                } catch (Exception unused) {
                }
            }
        });
        this.seekBarVolume.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.bluetooth.device.battery.indicator.widget.activity.SettingActivity.3
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                AudioManager audioManager = (AudioManager) SettingActivity.this.getSystemService("audio");
                audioManager.setStreamVolume(3, i, 5);
                audioManager.adjustStreamVolume(3, 0, 1);
            }
        });
    }

    /* renamed from: lambda$setSeekBars$7$com-bluetooth-device-battery-indicator-widget-activity-SettingActivity */
    void m73x70cb034(int i, int i2) {
        this.seekBarBt.setProgress(i);
    }

    /* renamed from: lambda$setSeekBars$8$com-bluetooth-device-battery-indicator-widget-activity-SettingActivity */
    void m74x89576513(int i, int i2) {
        this.seekBarVolume.setProgress(i);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            unregisterReceiver(this.broadcastReceiver);
            AudioVolumeObserver audioVolumeObserver = this.btAudioVolumeObserver;
            if (audioVolumeObserver != null) {
                audioVolumeObserver.unregister();
            }
            AudioVolumeObserver audioVolumeObserver2 = this.btAudioVolumeObserver2;
            if (audioVolumeObserver2 != null) {
                audioVolumeObserver2.unregister();
            }
        } catch (Exception unused) {
        }
    }

    public void prepareForService() {
        Intent intent = new Intent(this, (Class<?>) BluetoothService.class);
        if (isMyServiceRunning()) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            ContextCompat.startForegroundService(this, intent);
        } else {
            startService(intent);
        }
        if (SharedPrefsUtils.getBooleanPreference(getApplicationContext(), "widgetUpdate", false)) {
            return;
        }
        ((AlarmManager) getSystemService(NotificationCompat.CATEGORY_ALARM)).setInexactRepeating(0, System.currentTimeMillis(), 120000L, PendingIntent.getBroadcast(this, 5, new Intent(this, (Class<?>) AlarmReceiver.class).setAction("update"), Build.VERSION.SDK_INT >= 31 ? 33554432 : 1073741824));
    }

    private boolean isMyServiceRunning() {
        Iterator<ActivityManager.RunningServiceInfo> it = ((ActivityManager) getSystemService("activity")).getRunningServices(Integer.MAX_VALUE).iterator();
        while (it.hasNext()) {
            if (BluetoothService.class.getName().equals(it.next().service.getClassName())) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AdmobAdsHelper.ShowFullAds(this);
        finish();
    }

    public static ColorStateList getPressedState(int i) {
        return new ColorStateList(new int[][]{new int[0]}, new int[]{i});
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.isPause = true;
    }

    class FirstReceiver extends BroadcastReceiver {
        FirstReceiver() {
        }

        @Override
        public void onReceive(Context context, Intent intent) {
            Log.e("FirstReceiver", "FirstReceiver");
            if (intent.getAction().equals("ACTION_CLOSE")) {
                SettingActivity.this.finish();
            }
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            onBackPressed();
            return true;
        }
        if (itemId == R.id.contact) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("message/rfc822");
            intent.putExtra("android.intent.extra.EMAIL", new String[]{"maulikhack9@gmail.com"});
            intent.putExtra("android.intent.extra.SUBJECT", "");
            intent.putExtra("android.intent.extra.TEXT", "");
            try {
                startActivity(Intent.createChooser(intent, "Send mail..."));
            } catch (ActivityNotFoundException unused) {
            }
            return true;
        }
        if (itemId == R.id.privacy) {
            Intent intent2 = new Intent(getApplicationContext(), (Class<?>) PrivacyActivity.class);
            intent2.addFlags(67108864);
            startActivity(intent2);
            return true;
        }
        if (itemId == R.id.rate) {
            if (isOnline()) {
                Intent intent3 = new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=" + getApplicationContext().getPackageName()));
                intent3.addFlags(67108864);
                intent3.addFlags(268435456);
                startActivity(intent3);
            } else {
                Toast makeText = Toast.makeText(getApplicationContext(), "No Internet Connection..", 0);
                makeText.setGravity(17, 0, 0);
                makeText.show();
            }
            return true;
        }
        if (itemId == R.id.share) {
            if (isOnline()) {
                Intent intent4 = new Intent("android.intent.action.SEND");
                intent4.setType(AssetHelper.DEFAULT_MIME_TYPE);
                intent4.putExtra("android.intent.extra.TEXT", "Hi! I'm using a WPS WiFi Connect : WPA WiFi Tester Application. Check it out:http://play.google.com/store/apps/details?id=" + getApplicationContext().getPackageName());
                intent4.addFlags(67108864);
                startActivity(Intent.createChooser(intent4, "Share with Friends"));
            } else {
                Toast makeText2 = Toast.makeText(getApplicationContext(), "No Internet Connection..", 0);
                makeText2.setGravity(17, 0, 0);
                makeText2.show();
            }
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    public boolean isOnline() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.isPause = false;
    }
}
