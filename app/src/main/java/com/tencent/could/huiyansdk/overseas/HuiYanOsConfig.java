package com.tencent.could.huiyansdk.overseas;

import android.content.Context;
import com.tencent.could.aicamare.enums.CameraZoom;
import com.tencent.could.huiyansdk.entity.AuthUiConfig;
import com.tencent.could.huiyansdk.entity.LanguageStyle;
import com.tencent.could.huiyansdk.enums.FaceAngleValidation;
import com.tencent.could.huiyansdk.enums.FaceOcclusionLevel;
import com.tencent.could.huiyansdk.enums.PageColorStyle;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
public class HuiYanOsConfig {
    public static final long LONG_CHECK_OVERSEAS_DEFAULT_TIME_OUT = 30000;
    public static final String TAG = "HuiYanOsConfig";
    public AuthUiConfig authUiConfig;
    public WeakReference<Context> contextWeakReference;
    public boolean isDeleteVideoCache = true;
    public String authLicense = "";
    public String riskLicense = "turing.lic";
    public boolean openCheckRiskMode = false;
    public PageColorStyle pageColorStyle = PageColorStyle.Light;
    public long authTimeOutMs = LONG_CHECK_OVERSEAS_DEFAULT_TIME_OUT;
    public boolean isShowGuidePage = true;
    public LanguageStyle languageStyle = LanguageStyle.AUTO;
    public String languageCode = "";
    public boolean isOpenLog = true;
    public boolean isOpenFullLog = false;
    public String[] backUpIPs = {"101.91.40.22", "116.128.171.41", "112.65.195.52"};
    public String backUpHost = "";
    public boolean isUseBackCamera = false;
    public float smallFaceRatioThreshold = 0.5f;
    public float bigFaceRatioThreshold = 0.8f;
    public CameraZoom zoomLevel = CameraZoom.ZOOM_1X;
    public boolean isOpenBOTCheck = false;
    public long longCheckTimeOutMs = LONG_CHECK_OVERSEAS_DEFAULT_TIME_OUT;
    public boolean showPrivacyPolicyDialog = true;
    public boolean disableSystemRecordScreen = false;
    public boolean isOtherActionCheckMouthOpen = false;
    public FaceAngleValidation faceAngleValidation = FaceAngleValidation.LevelLoose;
    public FaceOcclusionLevel faceOcclusionLevel = FaceOcclusionLevel.STRICT;
    public int delayTimeMsOfLoadFragment = 1;

    public void setStartActivityContext(Context context) {
        this.contextWeakReference = new WeakReference<>(context);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("HuiYanOsConfig{isDeleteVideoCache=");
        sb.append(this.isDeleteVideoCache);
        sb.append(", authTimeOutMs=");
        sb.append(this.authTimeOutMs);
        sb.append(", isShowGuidePage=");
        sb.append(this.isShowGuidePage);
        sb.append(", isUseBackCamera=");
        sb.append(this.isUseBackCamera);
        sb.append(", smallFaceRatioThreshold=");
        sb.append(this.smallFaceRatioThreshold);
        sb.append(", bigFaceRatioThreshold=");
        sb.append(this.bigFaceRatioThreshold);
        sb.append(", isOpenBOTCheck=");
        sb.append(this.isOpenBOTCheck);
        sb.append(", longCheckTimeOutMs=");
        sb.append(this.longCheckTimeOutMs);
        sb.append(", showPrivacyPolicyDialog=");
        sb.append(this.showPrivacyPolicyDialog);
        sb.append(", disableSystemRecordScreen=");
        sb.append(this.disableSystemRecordScreen);
        sb.append(", isOtherActionCheckMouthOpen=");
        sb.append(this.isOtherActionCheckMouthOpen);
        sb.append(", faceAngleValidation=");
        sb.append(this.faceAngleValidation);
        sb.append(", faceOcclusionLevel=");
        sb.append(this.faceOcclusionLevel);
        sb.append('}');
        return sb.toString();
    }

    public Context getStartActivityContext() {
        WeakReference<Context> weakReference = this.contextWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void setZoomLevel(CameraZoom cameraZoom) {
        this.zoomLevel = cameraZoom;
    }

    public void setUseBackCamera(boolean z) {
        this.isUseBackCamera = z;
    }

    public void setSmallFaceRatioThreshold(float f) {
        if (f < 0.0f) {
            this.smallFaceRatioThreshold = 0.0f;
        } else if (f > 1.0f) {
            this.smallFaceRatioThreshold = 1.0f;
        } else {
            this.smallFaceRatioThreshold = f;
        }
    }

    public void setShowPrivacyPolicyDialog(boolean z) {
        this.showPrivacyPolicyDialog = z;
    }

    public void setShowGuidePage(boolean z) {
        this.isShowGuidePage = z;
    }

    public void setRiskLicense(String str) {
        this.riskLicense = str;
    }

    public void setPageColorStyle(PageColorStyle pageColorStyle) {
        this.pageColorStyle = pageColorStyle;
    }

    public void setOtherActionCheckMouthOpen(boolean z) {
        this.isOtherActionCheckMouthOpen = z;
    }

    public void setOpenLog(boolean z) {
        this.isOpenLog = z;
    }

    public void setOpenFullLog(boolean z) {
        this.isOpenFullLog = z;
    }

    public void setOpenCheckRiskMode(boolean z) {
        this.openCheckRiskMode = z;
    }

    public void setOpenBOTCheck(boolean z) {
        this.isOpenBOTCheck = z;
    }

    public void setLongCheckTimeOutMs(long j) {
        this.longCheckTimeOutMs = j;
    }

    public void setLanguageStyle(LanguageStyle languageStyle) {
        this.languageStyle = languageStyle;
    }

    public void setLanguageCode(String str) {
        this.languageCode = str;
    }

    public void setFaceOcclusionLevel(FaceOcclusionLevel faceOcclusionLevel) {
        this.faceOcclusionLevel = faceOcclusionLevel;
    }

    public void setFaceAngleValidation(FaceAngleValidation faceAngleValidation) {
        this.faceAngleValidation = faceAngleValidation;
    }

    public void setDisableSystemRecordScreen(boolean z) {
        this.disableSystemRecordScreen = z;
    }

    public void setDeleteVideoCache(boolean z) {
        this.isDeleteVideoCache = z;
    }

    public void setDelayTimeMsOfLoadFragment(int i) {
        this.delayTimeMsOfLoadFragment = i;
    }

    public void setBigFaceRatioThreshold(float f) {
        if (f < 0.0f) {
            this.bigFaceRatioThreshold = 0.0f;
        } else if (f > 1.0f) {
            this.bigFaceRatioThreshold = 1.0f;
        } else {
            this.bigFaceRatioThreshold = f;
        }
    }

    public void setBackUpIPs(String[] strArr) {
        this.backUpIPs = strArr;
    }

    public void setBackUpHost(String str) {
        this.backUpHost = str;
    }

    public void setAuthUiConfig(AuthUiConfig authUiConfig) {
        this.authUiConfig = authUiConfig;
    }

    public void setAuthTimeOutMs(long j) {
        this.authTimeOutMs = j;
    }

    public void setAuthLicense(String str) {
        this.authLicense = str;
    }

    public boolean isUseBackCamera() {
        return this.isUseBackCamera;
    }

    public boolean isShowPrivacyPolicyDialog() {
        return this.showPrivacyPolicyDialog;
    }

    public boolean isShowGuidePage() {
        return this.isShowGuidePage;
    }

    public boolean isOtherActionCheckMouthOpen() {
        return this.isOtherActionCheckMouthOpen;
    }

    public boolean isOpenLog() {
        return this.isOpenLog;
    }

    public boolean isOpenFullLog() {
        return this.isOpenFullLog;
    }

    public boolean isOpenCheckRiskMode() {
        return this.openCheckRiskMode;
    }

    public boolean isOpenBOTCheck() {
        return this.isOpenBOTCheck;
    }

    public boolean isDisableSystemRecordScreen() {
        return this.disableSystemRecordScreen;
    }

    public boolean isDeleteVideoCache() {
        return this.isDeleteVideoCache;
    }

    public CameraZoom getZoomLevel() {
        return this.zoomLevel;
    }

    public float getSmallFaceRatioThreshold() {
        return this.smallFaceRatioThreshold;
    }

    public String getRiskLicense() {
        return this.riskLicense;
    }

    public PageColorStyle getPageColorStyle() {
        return this.pageColorStyle;
    }

    public long getLongCheckTimeOutMs() {
        return this.longCheckTimeOutMs;
    }

    public LanguageStyle getLanguageStyle() {
        return this.languageStyle;
    }

    public String getLanguageCode() {
        return this.languageCode;
    }

    public FaceOcclusionLevel getFaceOcclusionLevel() {
        return this.faceOcclusionLevel;
    }

    public FaceAngleValidation getFaceAngleValidation() {
        return this.faceAngleValidation;
    }

    public int getDelayTimeMsOfLoadFragment() {
        return this.delayTimeMsOfLoadFragment;
    }

    public float getBigFaceRatioThreshold() {
        return this.bigFaceRatioThreshold;
    }

    public String[] getBackUpIPs() {
        return this.backUpIPs;
    }

    public String getBackUpHost() {
        return this.backUpHost;
    }

    public AuthUiConfig getAuthUiConfig() {
        return this.authUiConfig;
    }

    public long getAuthTimeOutMs() {
        return this.authTimeOutMs;
    }

    public String getAuthLicense() {
        return this.authLicense;
    }
}
