package com.tencent.could.huiyansdk.entity;

import android.content.Context;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.tencent.could.aicamare.enums.CameraZoom;
import com.tencent.could.huiyansdk.enums.FaceOcclusionLevel;
import com.tencent.could.huiyansdk.enums.HuiYanAction;
import com.tencent.could.huiyansdk.enums.HuiYanEncryptMode;
import com.tencent.could.huiyansdk.enums.HuiYanLiveMode;
import com.tencent.could.huiyansdk.enums.PackageTest;
import com.tencent.could.huiyansdk.enums.PageColorStyle;
import com.tencent.could.huiyansdk.overseas.HuiYanOsConfig;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public class HuiYanSdkConfig {
    public HuiYanAction[] actions;
    public WeakReference<Context> contextWeakReference;
    public int changePointNum = 2;
    public boolean isDeleteVideoCache = true;
    public String authLicense = "";
    public String authLicenseStr = "";
    public String useCustomerModelPath = "";
    public PageColorStyle pageColorStyle = PageColorStyle.Light;
    public long prepareFaceTimeOutMs = HuiYanOsConfig.LONG_CHECK_OVERSEAS_DEFAULT_TIME_OUT;
    public long authTimeOutMs = HuiYanOsConfig.LONG_CHECK_OVERSEAS_DEFAULT_TIME_OUT;
    public long longCheckTimeOutMs = HuiYanOsConfig.LONG_CHECK_OVERSEAS_DEFAULT_TIME_OUT;
    public boolean isCloseEncrypt = false;
    public LanguageStyle languageStyle = LanguageStyle.AUTO;
    public String languageCode = "";
    public boolean isRecordVideo = true;
    public boolean isCutRecordVideo = true;
    public long cutVideoDuration = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
    public PackageTest packageTest = PackageTest.MEDIUM;
    public boolean isBackgroundStopAuth = true;
    public boolean waitingUserCompare = false;
    public boolean disableSystemRecordScreen = false;
    public boolean isUseBackCamera = false;
    public float bestImageRoll = 30.0f;
    public float bestImageYaw = 30.0f;
    public float bestImagePitch = 40.0f;
    public float longCheckFaceMaxHeightThreshold = 0.8f;
    public float longCheckFaceMinHeightThreshold = 0.6f;
    public float longCheckCloseMouthThreshold = 0.25f;
    public float longCheckCloseEyeRightThreshold = 0.25f;
    public float longCheckCloseEyeLeftThreshold = 0.25f;
    public float longCheckFaceRealMinHeightThreshold = 0.4f;
    public boolean isNeedCropBestImageMode = true;
    public int longCheckNeedBestOriginalSize = 0;
    public int longCheckBestImageQuality = 90;
    public float bigFaceRatioThreshold = 0.8f;
    public int bestImageContinuousFrameNum = 1;
    public HuiYanLiveMode huiYanLiveMode = HuiYanLiveMode.ACTION_REFLECT_MODE;
    public HuiYanEncryptMode encryptMode = HuiYanEncryptMode.AES;
    public boolean isOpenLog = true;
    public CameraZoom zoomLevel = CameraZoom.ZOOM_1X;
    public boolean mustDiffMinAndMaxFps = false;
    public boolean isOpenAngleDetect = false;
    public boolean isAutoScreenBrightness = true;
    public boolean isOpenLongCheck = false;
    public boolean isUseBestFaceImage = false;
    public boolean isLandMode = false;
    public float landCloseRatio = 0.35f;
    public float portraitCloseRatio = 0.5f;
    public boolean isShowPrepareTimeout = true;
    public boolean isShowLongCheckTimeout = true;
    public boolean isShowActionTimeout = true;
    public boolean longCheckUseLocalCloseMouthThreshold = false;
    public boolean longCheckUseBlurMode = false;
    public boolean openFullLog = false;
    public boolean showDebugView = false;
    public boolean justCheckRawCamera = false;
    public boolean isOpenLightReflectAnim = false;
    public boolean useTransition = false;
    public long transitionTime = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
    public long checkEnvRiskTimeout = C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
    public boolean openCheckRiskMode = false;
    public boolean showPrivacyPolicyDialog = false;
    public int policyDialogResId = -1;
    public boolean isRelaxed = false;
    public boolean isOtherActionCheckMouthOpen = false;
    public int delayTimeMsOfLoadFragment = 1;
    public FaceOcclusionLevel faceOcclusionLevel = FaceOcclusionLevel.STRICT;

    public void setChangePointNum(Integer num) {
        if (num.intValue() < 2) {
            this.changePointNum = 2;
        } else if (num.intValue() > 8) {
            this.changePointNum = 8;
        } else {
            this.changePointNum = num.intValue();
        }
    }

    public void setStartActivityContext(Context context) {
        this.contextWeakReference = new WeakReference<>(context);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("HuiYanSdkConfig{ changePointNum='");
        sb.append(this.changePointNum);
        sb.append(", isDeleteVideoCache=");
        sb.append(this.isDeleteVideoCache);
        sb.append(", authLicense='");
        sb.append(this.authLicense);
        sb.append("', useCustomerModelPath='");
        sb.append(this.useCustomerModelPath);
        sb.append("', pageColorStyle=");
        sb.append(this.pageColorStyle);
        sb.append(", prepareFaceTimeOutMs=");
        sb.append(this.prepareFaceTimeOutMs);
        sb.append(", authTimeOutMs=");
        sb.append(this.authTimeOutMs);
        sb.append(", isCloseEncrypt=");
        sb.append(this.isCloseEncrypt);
        sb.append(", languageStyle=");
        sb.append(this.languageStyle);
        sb.append(", languageCode='");
        sb.append(this.languageCode);
        sb.append("', isRecordVideo=");
        sb.append(this.isRecordVideo);
        sb.append(", isCutRecordVideo=");
        sb.append(this.isCutRecordVideo);
        sb.append(", packageTest=");
        sb.append(this.packageTest);
        sb.append(", isBackgroundStopAuth=");
        sb.append(this.isBackgroundStopAuth);
        sb.append(", waitingUserCompare=");
        sb.append(this.waitingUserCompare);
        sb.append(", disableSystemRecordScreen=");
        sb.append(this.disableSystemRecordScreen);
        sb.append(", isUseBackCamera=");
        sb.append(this.isUseBackCamera);
        sb.append(", bestImageRoll=");
        sb.append(this.bestImageRoll);
        sb.append(", bestImageYaw=");
        sb.append(this.bestImageYaw);
        sb.append(", bestImagePitch=");
        sb.append(this.bestImagePitch);
        sb.append(", bestImageContinuousFrameNum=");
        sb.append(this.bestImageContinuousFrameNum);
        sb.append(", huiYanLiveMode=");
        sb.append(this.huiYanLiveMode);
        sb.append(", encryptMode=");
        sb.append(this.encryptMode);
        sb.append(", isOpenAngleDetect=");
        sb.append(this.isOpenAngleDetect);
        sb.append(", isAutoScreenBrightness=");
        sb.append(this.isAutoScreenBrightness);
        sb.append(", isOpenLongCheck=");
        sb.append(this.isOpenLongCheck);
        sb.append(", longCheckTimeOutMs=");
        sb.append(this.longCheckTimeOutMs);
        sb.append(", longCheckFaceMaxHeightThreshold=");
        sb.append(this.longCheckFaceMaxHeightThreshold);
        sb.append(", longCheckFaceMinHeightThreshold=");
        sb.append(this.longCheckFaceMinHeightThreshold);
        sb.append(", longCheckCloseMouthThreshold=");
        sb.append(this.longCheckCloseMouthThreshold);
        sb.append(", longCheckCloseEyeRightThreshold=");
        sb.append(this.longCheckCloseEyeRightThreshold);
        sb.append(", longCheckCloseEyeLeftThreshold=");
        sb.append(this.longCheckCloseEyeLeftThreshold);
        sb.append(", bigFaceRatioThreshold=");
        sb.append(this.bigFaceRatioThreshold);
        sb.append(", actions=");
        sb.append(Arrays.toString(this.actions));
        sb.append('}');
        return sb.toString();
    }

    public void setSmallFaceRatioThreshold(float f) {
        if (this.isLandMode) {
            setLandCloseRatio(f);
        } else {
            setPortraitCloseRatio(f);
        }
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

    public void setWaitingUserCompare(boolean z) {
        this.waitingUserCompare = z;
    }

    public void setUseTransition(boolean z) {
        this.useTransition = z;
    }

    public void setUseCustomerModelPath(String str) {
        this.useCustomerModelPath = str;
    }

    public void setUseBestFaceImage(boolean z) {
        this.isUseBestFaceImage = z;
    }

    public void setUseBackCamera(boolean z) {
        this.isUseBackCamera = z;
    }

    public void setTransitionTime(long j) {
        this.transitionTime = j;
    }

    public void setShowPrivacyPolicyDialog(boolean z) {
        this.showPrivacyPolicyDialog = z;
    }

    public void setShowPrepareTimeout(boolean z) {
        this.isShowPrepareTimeout = z;
    }

    public void setShowLongCheckTimeout(boolean z) {
        this.isShowLongCheckTimeout = z;
    }

    public void setShowDebugView(boolean z) {
        this.showDebugView = z;
    }

    public void setShowActionTimeout(boolean z) {
        this.isShowActionTimeout = z;
    }

    public void setRelaxed(boolean z) {
        this.isRelaxed = z;
    }

    public void setRecordVideo(boolean z) {
        this.isRecordVideo = z;
    }

    public void setPrepareFaceTimeOutMs(long j) {
        this.prepareFaceTimeOutMs = j;
    }

    public void setPortraitCloseRatio(float f) {
        this.portraitCloseRatio = f;
    }

    public void setPolicyDialogResId(int i) {
        this.policyDialogResId = i;
    }

    public void setPageColorStyle(PageColorStyle pageColorStyle) {
        this.pageColorStyle = pageColorStyle;
    }

    public void setPackageTest(PackageTest packageTest) {
        this.packageTest = packageTest;
    }

    public void setOtherActionCheckMouthOpen(boolean z) {
        this.isOtherActionCheckMouthOpen = z;
    }

    public void setOpenLongCheck(boolean z) {
        this.isOpenLongCheck = z;
    }

    public void setOpenLog(boolean z) {
        this.isOpenLog = z;
    }

    public void setOpenLightReflectAnim(boolean z) {
        this.isOpenLightReflectAnim = z;
    }

    public void setOpenFullLog(boolean z) {
        this.openFullLog = z;
    }

    public void setOpenCheckRiskMode(boolean z) {
        this.openCheckRiskMode = z;
    }

    public void setOpenAngleDetect(boolean z) {
        this.isOpenAngleDetect = z;
    }

    public void setNeedCropBestImageMode(boolean z) {
        this.isNeedCropBestImageMode = z;
    }

    public void setMustDiffMinAndMaxFps(boolean z) {
        this.mustDiffMinAndMaxFps = z;
    }

    public void setLongCheckUseLocalCloseMouthThreshold(boolean z) {
        this.longCheckUseLocalCloseMouthThreshold = z;
    }

    public void setLongCheckUseBlurMode(boolean z) {
        this.longCheckUseBlurMode = z;
    }

    public void setLongCheckTimeOutMs(long j) {
        this.longCheckTimeOutMs = j;
    }

    public void setLongCheckNeedBestOriginalSize(int i) {
        this.longCheckNeedBestOriginalSize = i;
    }

    public void setLongCheckFaceRealMinHeightThreshold(float f) {
        if (f < 0.0f) {
            this.longCheckFaceRealMinHeightThreshold = 0.0f;
        } else if (f > 1.0f) {
            this.longCheckFaceRealMinHeightThreshold = 1.0f;
        } else {
            this.longCheckFaceRealMinHeightThreshold = f;
        }
    }

    public void setLongCheckFaceMinHeightThreshold(float f) {
        if (f < 0.0f) {
            this.longCheckFaceMinHeightThreshold = 0.0f;
        } else if (f > 1.0f) {
            this.longCheckFaceMinHeightThreshold = 1.0f;
        } else {
            this.longCheckFaceMinHeightThreshold = f;
        }
    }

    public void setLongCheckFaceMaxHeightThreshold(float f) {
        if (f < 0.0f) {
            this.longCheckFaceMaxHeightThreshold = 0.0f;
        } else if (f > 1.0f) {
            this.longCheckFaceMaxHeightThreshold = 1.0f;
        } else {
            this.longCheckFaceMaxHeightThreshold = f;
        }
    }

    public void setLongCheckCloseMouthThreshold(float f) {
        if (f < 0.0f) {
            this.longCheckCloseMouthThreshold = 0.0f;
        } else if (f > 1.0f) {
            this.longCheckCloseMouthThreshold = 1.0f;
        } else {
            this.longCheckCloseMouthThreshold = f;
        }
    }

    public void setLongCheckCloseEyeRightThreshold(float f) {
        if (f < 0.0f) {
            this.longCheckCloseEyeRightThreshold = 0.0f;
        } else if (f > 1.0f) {
            this.longCheckCloseEyeRightThreshold = 1.0f;
        } else {
            this.longCheckCloseEyeRightThreshold = f;
        }
    }

    public void setLongCheckCloseEyeLeftThreshold(float f) {
        if (f < 0.0f) {
            this.longCheckCloseEyeLeftThreshold = 0.0f;
        } else if (f > 1.0f) {
            this.longCheckCloseEyeLeftThreshold = 1.0f;
        } else {
            this.longCheckCloseEyeLeftThreshold = f;
        }
    }

    public void setLongCheckBestImageQuality(int i) {
        if (i < 0) {
            this.longCheckBestImageQuality = 0;
        } else if (i > 100) {
            this.longCheckBestImageQuality = 100;
        } else {
            this.longCheckBestImageQuality = i;
        }
    }

    public void setLanguageStyle(LanguageStyle languageStyle) {
        this.languageStyle = languageStyle;
    }

    public void setLanguageCode(String str) {
        this.languageCode = str;
    }

    public void setLandMode(boolean z) {
        this.isLandMode = z;
    }

    public void setLandCloseRatio(float f) {
        this.landCloseRatio = f;
    }

    public void setJustCheckRawCamera(boolean z) {
        this.justCheckRawCamera = z;
    }

    public void setHuiYanLiveMode(HuiYanLiveMode huiYanLiveMode) {
        this.huiYanLiveMode = huiYanLiveMode;
    }

    public void setFaceOcclusionLevel(FaceOcclusionLevel faceOcclusionLevel) {
        this.faceOcclusionLevel = faceOcclusionLevel;
    }

    public void setEncryptMode(HuiYanEncryptMode huiYanEncryptMode) {
        this.encryptMode = huiYanEncryptMode;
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

    public void setCutVideoDuration(long j) {
        if (j < ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
            this.cutVideoDuration = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
        } else if (j > 6000) {
            this.cutVideoDuration = 6000L;
        } else {
            this.cutVideoDuration = j;
        }
    }

    public void setCutRecordVideo(boolean z) {
        this.isCutRecordVideo = z;
    }

    public void setCloseEncrypt(boolean z) {
        this.isCloseEncrypt = z;
    }

    public void setCheckEnvRiskTimeout(long j) {
        this.checkEnvRiskTimeout = j;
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

    public void setBestImageYaw(float f) {
        if (f < 2.0f) {
            this.bestImageYaw = 2.0f;
        } else if (f > 30.0f) {
            this.bestImageYaw = 30.0f;
        } else {
            this.bestImageYaw = f;
        }
    }

    public void setBestImageRoll(float f) {
        if (f < 2.0f) {
            this.bestImageRoll = 2.0f;
        } else if (f > 30.0f) {
            this.bestImageRoll = 30.0f;
        } else {
            this.bestImageRoll = f;
        }
    }

    public void setBestImagePitch(float f) {
        if (f < 2.0f) {
            this.bestImagePitch = 2.0f;
        } else if (f > 40.0f) {
            this.bestImagePitch = 40.0f;
        } else {
            this.bestImagePitch = f;
        }
    }

    public void setBestImageContinuousFrameNum(int i) {
        if (i <= 0) {
            this.bestImageContinuousFrameNum = 1;
        } else if (i > 30) {
            this.bestImageContinuousFrameNum = 30;
        } else {
            this.bestImageContinuousFrameNum = i;
        }
    }

    public void setBackgroundStopAuth(boolean z) {
        this.isBackgroundStopAuth = z;
    }

    public void setAutoScreenBrightness(boolean z) {
        this.isAutoScreenBrightness = z;
    }

    public void setAuthTimeOutMs(long j) {
        this.authTimeOutMs = j;
    }

    public void setAuthLicenseStr(String str) {
        this.authLicenseStr = str;
    }

    public void setAuthLicense(String str) {
        this.authLicense = str;
    }

    public void setActions(HuiYanAction[] huiYanActionArr) {
        this.actions = huiYanActionArr;
    }

    public boolean isWaitingUserCompare() {
        return this.waitingUserCompare;
    }

    public boolean isUseTransition() {
        return this.useTransition;
    }

    public boolean isUseBestFaceImage() {
        return this.isUseBestFaceImage;
    }

    public boolean isUseBackCamera() {
        return this.isUseBackCamera;
    }

    public boolean isShowPrivacyPolicyDialog() {
        return this.showPrivacyPolicyDialog;
    }

    public boolean isShowPrepareTimeout() {
        return this.isShowPrepareTimeout;
    }

    public boolean isShowLongCheckTimeout() {
        return this.isShowLongCheckTimeout;
    }

    public boolean isShowDebugView() {
        return this.showDebugView;
    }

    public boolean isShowActionTimeout() {
        return this.isShowActionTimeout;
    }

    public boolean isRelaxed() {
        return this.isRelaxed;
    }

    public boolean isRecordVideo() {
        return this.isRecordVideo;
    }

    public boolean isOtherActionCheckMouthOpen() {
        return this.isOtherActionCheckMouthOpen;
    }

    public boolean isOpenLongCheck() {
        return this.isOpenLongCheck;
    }

    public boolean isOpenLog() {
        return this.isOpenLog;
    }

    public boolean isOpenLightReflectAnim() {
        return this.isOpenLightReflectAnim;
    }

    public boolean isOpenFullLog() {
        return this.openFullLog;
    }

    public boolean isOpenCheckRiskMode() {
        return this.openCheckRiskMode;
    }

    public boolean isOpenAngleDetect() {
        return this.isOpenAngleDetect;
    }

    public boolean isNeedCropBestImageMode() {
        return this.isNeedCropBestImageMode;
    }

    public boolean isMustDiffMinAndMaxFps() {
        return this.mustDiffMinAndMaxFps;
    }

    public boolean isLongCheckUseLocalCloseMouthThreshold() {
        return this.longCheckUseLocalCloseMouthThreshold;
    }

    public boolean isLongCheckUseBlurMode() {
        return this.longCheckUseBlurMode;
    }

    public boolean isLandMode() {
        return this.isLandMode;
    }

    public boolean isJustCheckRawCamera() {
        return this.justCheckRawCamera;
    }

    public boolean isDisableSystemRecordScreen() {
        return this.disableSystemRecordScreen;
    }

    public boolean isDeleteVideoCache() {
        return this.isDeleteVideoCache;
    }

    public boolean isCutRecordVideo() {
        return this.isCutRecordVideo;
    }

    public boolean isCloseEncrypt() {
        return this.isCloseEncrypt;
    }

    public boolean isBackgroundStopAuth() {
        return this.isBackgroundStopAuth;
    }

    public boolean isAutoScreenBrightness() {
        return this.isAutoScreenBrightness;
    }

    public CameraZoom getZoomLevel() {
        return this.zoomLevel;
    }

    public String getUseCustomerModelPath() {
        return this.useCustomerModelPath;
    }

    public long getTransitionTime() {
        return this.transitionTime;
    }

    public long getPrepareFaceTimeOutMs() {
        return this.prepareFaceTimeOutMs;
    }

    public float getPortraitCloseRatio() {
        return this.portraitCloseRatio;
    }

    public int getPolicyDialogResId() {
        return this.policyDialogResId;
    }

    public PageColorStyle getPageColorStyle() {
        return this.pageColorStyle;
    }

    public PackageTest getPackageTest() {
        return this.packageTest;
    }

    public long getLongCheckTimeOutMs() {
        return this.longCheckTimeOutMs;
    }

    public int getLongCheckNeedBestOriginalSize() {
        return this.longCheckNeedBestOriginalSize;
    }

    public float getLongCheckFaceRealMinHeightThreshold() {
        return this.longCheckFaceRealMinHeightThreshold;
    }

    public float getLongCheckFaceMinHeightThreshold() {
        return this.longCheckFaceMinHeightThreshold;
    }

    public float getLongCheckFaceMaxHeightThreshold() {
        return this.longCheckFaceMaxHeightThreshold;
    }

    public float getLongCheckCloseMouthThreshold() {
        return this.longCheckCloseMouthThreshold;
    }

    public float getLongCheckCloseEyeRightThreshold() {
        return this.longCheckCloseEyeRightThreshold;
    }

    public float getLongCheckCloseEyeLeftThreshold() {
        return this.longCheckCloseEyeLeftThreshold;
    }

    public int getLongCheckBestImageQuality() {
        return this.longCheckBestImageQuality;
    }

    public LanguageStyle getLanguageStyle() {
        return this.languageStyle;
    }

    public String getLanguageCode() {
        return this.languageCode;
    }

    public float getLandCloseRatio() {
        return this.landCloseRatio;
    }

    public HuiYanLiveMode getHuiYanLiveMode() {
        return this.huiYanLiveMode;
    }

    public FaceOcclusionLevel getFaceOcclusionLevel() {
        return this.faceOcclusionLevel;
    }

    public HuiYanEncryptMode getEncryptMode() {
        return this.encryptMode;
    }

    public int getDelayTimeMsOfLoadFragment() {
        return this.delayTimeMsOfLoadFragment;
    }

    public long getCutVideoDuration() {
        return this.cutVideoDuration;
    }

    public long getCheckEnvRiskTimeout() {
        return this.checkEnvRiskTimeout;
    }

    public int getChangePointNum() {
        return this.changePointNum;
    }

    public float getBigFaceRatioThreshold() {
        return this.bigFaceRatioThreshold;
    }

    public float getBestImageYaw() {
        return this.bestImageYaw;
    }

    public float getBestImageRoll() {
        return this.bestImageRoll;
    }

    public float getBestImagePitch() {
        return this.bestImagePitch;
    }

    public int getBestImageContinuousFrameNum() {
        return this.bestImageContinuousFrameNum;
    }

    public long getAuthTimeOutMs() {
        return this.authTimeOutMs;
    }

    public String getAuthLicenseStr() {
        return this.authLicenseStr;
    }

    public String getAuthLicense() {
        return this.authLicense;
    }

    public HuiYanAction[] getActions() {
        return this.actions;
    }
}
