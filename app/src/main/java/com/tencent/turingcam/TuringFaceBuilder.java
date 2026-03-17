package com.tencent.turingcam;

import android.content.Context;
import com.tencent.turingface.sdk.mfa_pri.ITuringDeviceInfoProvider;
import com.tencent.turingface.sdk.mfa_pri.ITuringNetwork;
import com.tencent.turingface.sdk.mfa_pri.ITuringPkgProvider;

/* JADX INFO: loaded from: classes10.dex */
public class TuringFaceBuilder {
    public int channel;
    public String hostUrl;
    public String licenseFile;
    public Context mContext;
    public boolean mIsHardwareAcceleration = true;
    public ITuringDeviceInfoProvider turingDeviceInfoProvider;
    public ITuringNetwork turingNetwork;
    public ITuringPkgProvider turingPkgProvider;

    public static TuringFaceBuilder build() {
        return new TuringFaceBuilder();
    }

    public TuringFaceBuilder setContext(Context context) {
        this.mContext = context.getApplicationContext();
        return this;
    }

    public TuringFaceBuilder setTuringPkgProvider(ITuringPkgProvider iTuringPkgProvider) {
        this.turingPkgProvider = iTuringPkgProvider;
        return this;
    }

    public TuringFaceBuilder setTuringNetwork(ITuringNetwork iTuringNetwork) {
        this.turingNetwork = iTuringNetwork;
        return this;
    }

    public TuringFaceBuilder setTuringDeviceInfoProvider(ITuringDeviceInfoProvider iTuringDeviceInfoProvider) {
        this.turingDeviceInfoProvider = iTuringDeviceInfoProvider;
        return this;
    }

    public TuringFaceBuilder setLicenseFile(String str) {
        this.licenseFile = str;
        return this;
    }

    public TuringFaceBuilder setIsHardwareAcceleration(boolean z) {
        this.mIsHardwareAcceleration = z;
        return this;
    }

    public TuringFaceBuilder setHostUrl(String str) {
        this.hostUrl = str;
        return this;
    }

    public TuringFaceBuilder setChannel(int i) {
        this.channel = i;
        return this;
    }

    public boolean isHardwareAcceleration() {
        return this.mIsHardwareAcceleration;
    }

    public ITuringPkgProvider getTuringPkgProvider() {
        return this.turingPkgProvider;
    }

    public ITuringNetwork getTuringNetwork() {
        return this.turingNetwork;
    }

    public ITuringDeviceInfoProvider getTuringDeviceInfoProvider() {
        return this.turingDeviceInfoProvider;
    }

    public String getLicenseFile() {
        return this.licenseFile;
    }

    public String getHostUrl() {
        return this.hostUrl;
    }

    public Context getContext() {
        return this.mContext;
    }

    public int getChannel() {
        return this.channel;
    }
}
