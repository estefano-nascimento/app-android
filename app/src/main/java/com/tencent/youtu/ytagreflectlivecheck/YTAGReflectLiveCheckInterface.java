package com.tencent.youtu.ytagreflectlivecheck;

import android.content.Context;
import android.graphics.ColorMatrixColorFilter;
import android.hardware.Camera;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.youtu.sdkkitframework.liveness.ReflectLivenessState;
import com.tencent.youtu.ytagreflectlivecheck.jni.JNIUtils;
import com.tencent.youtu.ytagreflectlivecheck.jni.YTAGReflectLiveCheckJNIInterface;
import com.tencent.youtu.ytagreflectlivecheck.jni.cppDefine.CAPTCHA;
import com.tencent.youtu.ytagreflectlivecheck.jni.cppDefine.DataPack;
import com.tencent.youtu.ytagreflectlivecheck.jni.cppDefine.FullPack;
import com.tencent.youtu.ytagreflectlivecheck.jni.cppDefine.RawImgData;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes10.dex */
public class YTAGReflectLiveCheckInterface {
    public static int ERRCODE_GET_ACTREFLECTDATA_FAILED = 4;
    public static int ERRCODE_JNI_DETECT_FAILED = 3;
    public static int ERRCODE_JSON_DECODE_FAILED = 2;
    public static int ERRCODE_NET_RETURN_PARSE_NULL = 0;
    public static int ERRCODE_UPLOAD_VIDEO_FAILED = 1;
    public static final String TAG = "YoutuLightLiveCheck";
    public static final String VERSION = "3.6.9.2";
    public static String mAppId = "";
    public static Camera mCamera;
    public static int mCameraRotatedTag;
    public static LightLiveCheckResult mCheckResult;
    public static String mColorSeq;
    public static int mOnGetValueCount;
    public static IYTReflectListener mReflectListener;
    public static com.tencent.youtu.ytagreflectlivecheck.notice.a mReflectNotice;
    public static int mState;
    public static YTAGReflectSettings mAGSettings = new YTAGReflectSettings();
    public static int mInitModel = 0;
    public static Lock initLock = new ReentrantLock();
    public static int mOverlayAlpha = 0;

    public interface IYTReflectListener {
        float onGetAppBrightness();

        void onReflectEvent(ColorMatrixColorFilter colorMatrixColorFilter, float f);

        void onReflectStart(long j);
    }

    public interface LightLiveCheckResult {
        public static final int AUTH_FAILED = 1;
        public static final int COLOR_DATA_ERROR = 500;
        public static final int FINISH_ERRORBASE = 300;
        public static final int INIT_ERROR = 400;
        public static final int INIT_ERRORBASE = 100;
        public static final int NOT_INIT_MODEL = 2;
        public static final int NOT_SET_RGBREQUEST = 4;
        public static final int NOT_SET_UPLOADREQUEST = 5;
        public static final int REFLECT_ERRORBASE = 200;
        public static final int SUCCESS = 0;
        public static final int USER_CANCEL = 3;

        void onFailed(int i, String str, String str2);

        void onReflectLiveImgData(RawImgData rawImgData);

        void onSuccess(a aVar);
    }

    public interface LightLiveProcessState {
        public static final int GET_RGBCONFIG = 1;
        public static final int HANGUP = 0;
        public static final int REFLECTING = 2;
        public static final int UPLOAD = 3;
    }

    public interface YTSAFETYLEVEL {
        public static final int SAFETY_HIGH = 2;
        public static final int SAFETY_LOW = 1;
        public static final int SAFETY_RECOMMEND = 0;
    }

    public static void cancel() {
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "[YTAGReflectLiveCheckInterface.cancel] --- ");
        YTAGReflectLiveCheckJNIInterface.getInstance().FRRelease();
    }

    public static int initModel(String str, String str2) {
        int i;
        synchronized (YTAGReflectLiveCheckInterface.class) {
            try {
                try {
                    initLock.lock();
                    if (mInitModel > 0) {
                        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "initModel repeated calls.");
                    } else {
                        mAppId = str;
                        if (str == null) {
                            mAppId = "";
                        }
                    }
                    mInitModel++;
                    i = 0;
                } finally {
                    initLock.unlock();
                }
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder("initModel failed. message: ");
                sb.append(Log.getStackTraceString(e));
                YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, sb.toString());
                initLock.unlock();
                i = -1;
            }
            YTAGReflectLiveCheckJNIInterface.SetPipelineVersion(str2);
        }
        return i;
    }

    public static void onCameraChanged(int i) {
        try {
            Camera.Parameters parameters = mCamera.getParameters();
            parameters.setExposureCompensation(i);
            mCamera.setParameters(parameters);
        } catch (Exception unused) {
        }
    }

    public static int[] onFetchCameraInfo() {
        int exposureCompensation;
        int minExposureCompensation;
        int maxExposureCompensation = 0;
        try {
            Camera.Parameters parameters = mCamera.getParameters();
            exposureCompensation = parameters.getExposureCompensation();
            try {
                String str = parameters.get("iso");
                if (!TextUtils.isEmpty(str)) {
                    exposureCompensation = Integer.parseInt(str);
                }
            } catch (Exception unused) {
            }
            try {
                minExposureCompensation = parameters.getMinExposureCompensation();
                try {
                    maxExposureCompensation = parameters.getMaxExposureCompensation();
                } catch (Exception unused2) {
                }
            } catch (Exception unused3) {
                minExposureCompensation = 0;
            }
        } catch (Exception unused4) {
            exposureCompensation = 0;
            minExposureCompensation = 0;
        }
        return new int[]{exposureCompensation, minExposureCompensation, maxExposureCompensation};
    }

    public static void onFinish() {
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "on finished");
        int iFRDoDetectionYuvs = YTAGReflectLiveCheckJNIInterface.getInstance().FRDoDetectionYuvs(false, mCameraRotatedTag);
        StringBuilder sb = new StringBuilder("on finished ");
        sb.append(iFRDoDetectionYuvs);
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, sb.toString());
        if (iFRDoDetectionYuvs != 0) {
            LightLiveCheckResult lightLiveCheckResult = mCheckResult;
            StringBuilder sb2 = new StringBuilder("JNI return failed.[");
            sb2.append(iFRDoDetectionYuvs);
            sb2.append("]");
            String string = sb2.toString();
            StringBuilder sb3 = new StringBuilder("Please make sure you have called the YTAGReflectLiveCheckInterface.onPreviewFrame during the hole reflecting process. Check log for more information. code: ");
            sb3.append(iFRDoDetectionYuvs);
            lightLiveCheckResult.onFailed(-1, string, sb3.toString());
            return;
        }
        FullPack fullPackFRGetAGin = YTAGReflectLiveCheckJNIInterface.getInstance().FRGetAGin();
        a aVar = new a();
        DataPack dataPack = fullPackFRGetAGin.AGin;
        if (dataPack != null) {
            RawImgData[] rawImgDataArr = dataPack.videoData;
            long j = dataPack.beginTime;
            long j2 = dataPack.changePointTime;
            long[] jArr = dataPack.changePointTimeList;
            float f = dataPack.offsetSys;
            int i = dataPack.frameNum;
            int i2 = dataPack.landMarkNum;
            int i3 = dataPack.width;
            int i4 = dataPack.height;
            int i5 = dataPack.config_begin;
            byte[] bArr = dataPack.log;
            byte[] bArr2 = dataPack.seqID;
            aVar.a = rawImgDataArr;
            aVar.b = j;
            aVar.c = j2;
            aVar.d = jArr;
            aVar.e = f;
            aVar.f = i;
            aVar.g = i2;
            aVar.h = i3;
            aVar.i = i4;
            aVar.j = i5;
            aVar.k = bArr;
        }
        CAPTCHA captcha = fullPackFRGetAGin.CP;
        if (captcha != null) {
            int i6 = captcha.fixedInterval;
            int i7 = captcha.unit;
            int i8 = captcha.randShift;
            int i9 = captcha.randInv;
            int[] iArr = captcha.intervals;
            byte[] bArr3 = captcha.seqID;
        }
        mCheckResult.onSuccess(aVar);
    }

    public static void onReflectLiveImgData(RawImgData rawImgData) {
        mCheckResult.onReflectLiveImgData(rawImgData);
    }

    public static void releaseModel() {
        synchronized (YTAGReflectLiveCheckInterface.class) {
            try {
                initLock.lock();
                int i = mInitModel - 1;
                mInitModel = i;
                if (i <= 0) {
                    mInitModel = 0;
                    mReflectNotice = null;
                    mReflectListener = null;
                    mCamera = null;
                }
                initLock.unlock();
                YTAGReflectLiveCheckJNIInterface.clearInstance();
            } catch (Throwable th) {
                initLock.unlock();
                throw th;
            }
        }
    }

    public static void setSafetyLevel(int i) {
        StringBuilder sb = new StringBuilder("[YTAGReflectLiveCheckInterface.setSafetyLevel] --- level: ");
        sb.append(i);
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, sb.toString());
        mAGSettings.safetylevel = i;
    }

    public static void setupConfig(String str, String str2) {
        if (str == "overlay_alpha") {
            try {
                mOverlayAlpha = Integer.parseInt(str2);
            } catch (NumberFormatException unused) {
                mOverlayAlpha = 0;
            }
        }
    }

    public static void start(Context context, Camera camera, int i, String str, LightLiveCheckResult lightLiveCheckResult) {
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "[YTAGReflectLiveCheckInterface.start] ---");
        if (lightLiveCheckResult == null) {
            YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "On reflection start failed:checkResult is null");
            return;
        }
        mCheckResult = lightLiveCheckResult;
        if (mInitModel <= 0) {
            lightLiveCheckResult.onFailed(2, "Not init model.", "Call YTAGReflectLiveCheckInterface.initModel() before.");
            return;
        }
        mCameraRotatedTag = i;
        mColorSeq = str;
        mCamera = camera;
        long[] jArr = new long[2];
        if (mReflectListener == null) {
            YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "On reflection start failed:mReflectListener is null");
        }
        IYTReflectListener iYTReflectListener = mReflectListener;
        int iFRInit = YTAGReflectLiveCheckJNIInterface.getInstance().FRInit(false, str, mAGSettings.safetylevel, jArr, iYTReflectListener != null ? iYTReflectListener.onGetAppBrightness() : -1.0f);
        StringBuilder sb = new StringBuilder("output duration ms");
        sb.append(jArr[0]);
        sb.append(" ");
        sb.append(jArr[1]);
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, sb.toString());
        if (iFRInit == 0) {
            IYTReflectListener iYTReflectListener2 = mReflectListener;
            if (iYTReflectListener2 != null) {
                iYTReflectListener2.onReflectStart(jArr[0]);
                return;
            }
            return;
        }
        if (iFRInit == -1 || iFRInit == -2 || iFRInit == -3) {
            lightLiveCheckResult.onFailed(500, "Color Data Error", "Check Color Data Format");
        } else {
            lightLiveCheckResult.onFailed(400, "Reflection Init Error", "");
        }
    }

    public static void onStateChanged(int i) {
        mState = i;
        try {
            if (i == 0) {
                Camera.Parameters parameters = mCamera.getParameters();
                parameters.setAutoWhiteBalanceLock(true);
                mCamera.setParameters(parameters);
                return;
            }
            if (i == 1) {
                com.tencent.youtu.ytagreflectlivecheck.notice.a aVar = mReflectNotice;
                if (aVar != null) {
                    ReflectLivenessState.this.k = false;
                    return;
                }
                return;
            }
            if (i == 2) {
                try {
                    try {
                        Camera.Parameters parameters2 = mCamera.getParameters();
                        parameters2.setAutoWhiteBalanceLock(false);
                        mCamera.setParameters(parameters2);
                    } catch (Exception e) {
                        StringBuilder sb = new StringBuilder("on finish get param failed:");
                        sb.append(Log.getStackTraceString(e));
                        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, sb.toString());
                    }
                } finally {
                    onFinish();
                }
            }
        } catch (Exception e2) {
            StringBuilder sb2 = new StringBuilder("on state changed failed:");
            sb2.append(Log.getStackTraceString(e2));
            YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, sb2.toString());
        }
    }

    public static void pushImageData(byte[] bArr, int i, int i2, long j, int i3, float[] fArr, float f, float f2, float f3) {
        int i4 = mState;
        if (i4 != 0) {
            if (i4 == 1) {
                YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "[ReflectController.onPreviewFrameReceived] record ios");
                YTAGReflectLiveCheckJNIInterface.getInstance().FRPushISOImgYuv(bArr, i, i2);
                YTAGReflectLiveCheckJNIInterface.getInstance().FRPushISOCaptureTime(JNIUtils.getTimeval(j));
                return;
            }
            return;
        }
        int iFRGetConfigBegin = YTAGReflectLiveCheckJNIInterface.getInstance().FRGetConfigBegin() - 2;
        int iFRGetConfigEnd = YTAGReflectLiveCheckJNIInterface.getInstance().FRGetConfigEnd() + 4;
        int iFRGetTriggerTime = YTAGReflectLiveCheckJNIInterface.getInstance().FRGetTriggerTime();
        StringBuilder sb = new StringBuilder("onPreviewFrameReceived. beginFrame: ");
        sb.append(iFRGetConfigBegin);
        sb.append(" endFrame: ");
        sb.append(iFRGetConfigEnd);
        sb.append(" currentFrame: ");
        sb.append(iFRGetTriggerTime);
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, sb.toString());
        if (iFRGetTriggerTime <= iFRGetConfigBegin || iFRGetTriggerTime >= iFRGetConfigEnd) {
            return;
        }
        YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "onPreviewFrameReceived. insertYuv and time");
        YTAGReflectLiveCheckJNIInterface.getInstance().FRPushYuv(bArr, i, i2, JNIUtils.getTimeval(j), i3, fArr);
        YTAGReflectLiveCheckJNIInterface.getInstance().FRPushCaptureTime(JNIUtils.getTimeval(j));
    }

    public static void onScreenChanged(int i, int i2, int i3, int i4, float f) {
        float f2 = i2;
        float f3 = i3;
        float f4 = i4;
        float f5 = i;
        ColorMatrixColorFilter colorMatrixColorFilter = new ColorMatrixColorFilter(mOverlayAlpha != 0 ? new float[]{0.0f, 0.0f, 0.0f, 0.0f, f2, 0.0f, 0.0f, 0.0f, 0.0f, f3, 0.0f, 0.0f, 0.0f, 0.0f, f4, 0.0f, 0.0f, 0.0f, f5, 0.0f} : new float[]{0.0f, 0.0f, 0.0f, 0.0f, f2, 0.0f, 0.0f, 0.0f, 0.0f, f3, 0.0f, 0.0f, 0.0f, 0.0f, f4, 0.0f, 0.0f, 0.0f, 0.0f, f5});
        IYTReflectListener iYTReflectListener = mReflectListener;
        if (iYTReflectListener == null) {
            YTAGReflectLiveCheckJNIInterface.nativeLog(TAG, "On reflection screen change failed:mReflectListener is null");
        } else {
            iYTReflectListener.onReflectEvent(colorMatrixColorFilter, f);
        }
    }

    public static void setReflectNotice(com.tencent.youtu.ytagreflectlivecheck.notice.a aVar) {
        mReflectNotice = aVar;
    }

    public static void setReflectListener(IYTReflectListener iYTReflectListener) {
        mReflectListener = iYTReflectListener;
    }

    public static void setAGSettings(YTAGReflectSettings yTAGReflectSettings) {
        mAGSettings = yTAGReflectSettings;
    }

    public static IYTReflectListener getReflectListener() {
        return mReflectListener;
    }

    public static YTAGReflectSettings getAGSettings() {
        return mAGSettings;
    }
}
