package com.bluetooth.device.battery.indicator.widget.audio;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;


public class AudioVolumeObserver {
    private final AudioManager mAudioManager;
    private AudioVolumeContentObserver mBtAudioVolumeContentObserver;
    private final Context mContext;

    public AudioVolumeObserver(Context context) {
        this.mContext = context;
        this.mAudioManager = (AudioManager) context.getSystemService("audio");
    }

    public void register(int i, OnAudioVolumeChangedListener onAudioVolumeChangedListener) {
        this.mBtAudioVolumeContentObserver = new AudioVolumeContentObserver(new Handler(), this.mAudioManager, i, onAudioVolumeChangedListener);
        this.mContext.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this.mBtAudioVolumeContentObserver);
    }

    public void unregister() {
        if (this.mBtAudioVolumeContentObserver != null) {
            this.mContext.getContentResolver().unregisterContentObserver(this.mBtAudioVolumeContentObserver);
            this.mBtAudioVolumeContentObserver = null;
        }
    }
}
