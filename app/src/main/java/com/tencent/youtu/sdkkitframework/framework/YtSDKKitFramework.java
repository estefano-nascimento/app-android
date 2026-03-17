package com.tencent.youtu.sdkkitframework.framework;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Rect;
import android.hardware.Camera;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.RelativeLayout;
import com.google.common.base.Ascii;
import com.tencent.could.huiyansdk.overseas.HuiYanResultSender;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import com.tencent.youtu.sdkkitframework.common.OperateInfoManager;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.common.YtSDKStats;
import com.tencent.youtu.sdkkitframework.common.YtSdkConfig;
import com.tencent.youtu.sdkkitframework.net.a;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class YtSDKKitFramework {
    private static final byte[] $$a = {Ascii.GS, -114, -8, -79, Ascii.VT, Ascii.SO, -23, -7, Ascii.ETB, -3, Ascii.SI, -8, 6};
    private static final int $$b = 98;
    public static final String TAG = "YtSDKKitFramework";
    public static YtSDKKitFramework instance;
    public IYtSDKKitFrameworkEventListener eventListener;
    public Rect previewRect = new Rect(0, 0, 0, 0);
    public Rect detectRect = new Rect(0, 0, 0, 0);
    public Rect detectRectInset = new Rect(10, 110, 10, 110);
    public int networkRequestTimeoutMS = HuiYanResultSender.TIMEOUT_MS;
    public long defaultUpdateTimeoutMS = 8000;
    public AtomicBoolean sdkKitFrameworkStarted = new AtomicBoolean(false);

    public interface IYTBaseFunctionListener {
        String base64Encode(byte[] bArr, int i);

        void detectActionDone(int i);

        HashMap<String, Integer> getFrameResult(Object obj);

        byte[] getVoiceData();
    }

    public interface IYTReflectListener {
        float onGetAppBrightness();

        void onReflectEvent(ColorMatrixColorFilter colorMatrixColorFilter, float f);

        void onReflectStart(long j);
    }

    public interface IYtSDKKitFrameworkEventListener {
        void onFrameworkEvent(HashMap<String, Object> map);

        void onNetworkRequestEvent(String str, String str2, HashMap<String, String> map, IYtSDKKitNetResponseParser iYtSDKKitNetResponseParser);
    }

    public interface IYtSDKKitNetResponseParser {
        void onNetworkResponseEvent(HashMap<String, String> map, Exception exc);
    }

    public enum YtFrameworkFireEventType {
        YT_EVENT_TRIGGER_BEGIN_LIVENESS,
        YT_EVENT_TRIGGER_CANCEL_LIVENESS
    }

    public enum YtSDKKitFrameworkWorkMode {
        YT_FW_UNKNOWN(0),
        YT_FW_OCR_TYPE(1),
        YT_FW_SILENT_TYPE(2),
        YT_FW_ACTION_TYPE(3),
        YT_FW_REFLECT_TYPE(4),
        YT_FW_ACTREFLECT_TYPE(5),
        YT_FW_DETECTONLY_TYPE(6),
        YT_FW_OCR_VIID_TYPE(7);

        public static HashMap<Integer, YtSDKKitFrameworkWorkMode> map = new HashMap<>();
        public int value;

        static {
            for (YtSDKKitFrameworkWorkMode ytSDKKitFrameworkWorkMode : values()) {
                map.put(Integer.valueOf(ytSDKKitFrameworkWorkMode.value), ytSDKKitFrameworkWorkMode);
            }
        }

        YtSDKKitFrameworkWorkMode(int i) {
            this.value = i;
        }

        public static YtSDKKitFrameworkWorkMode valueOf(int i) {
            return map.get(Integer.valueOf(i)) == null ? YT_FW_UNKNOWN : map.get(Integer.valueOf(i));
        }

        public final int getValue() {
            return this.value;
        }
    }

    public static class YtSDKPlatformContext {
        public IYTBaseFunctionListener baseFunctionListener;
        public Context currentAppContext;
        public Camera currentCamera;
        public int currentCameraId;
        public int currentRotateState;
        public int imageToComapreType = 0;
        public Bitmap imageToCompare;
        public RelativeLayout reflectLayout;
        public IYTReflectListener reflectListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r7, short r8, int r9, java.lang.Object[] r10) {
        /*
            int r8 = r8 * 3
            int r8 = 89 - r8
            int r7 = r7 * 2
            int r7 = 10 - r7
            byte[] r0 = com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.$$a
            int r9 = r9 * 2
            int r9 = 4 - r9
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L17
            r8 = r7
            r3 = r9
            r5 = r2
            goto L2c
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L27
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L27:
            r3 = r0[r9]
            r6 = r3
            r3 = r9
            r9 = r6
        L2c:
            int r9 = -r9
            int r3 = r3 + 1
            int r8 = r8 + r9
            int r8 = r8 + 6
            r9 = r3
            r3 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.a(byte, short, int, java.lang.Object[]):void");
    }

    public static void clearInstance() {
        synchronized (YtSDKKitFramework.class) {
            instance = null;
        }
    }

    private YtFSMBaseState parseStateFrom(String str, JSONObject jSONObject, YtSdkConfig ytSdkConfig) {
        YtFSMBaseState ytFSMBaseState;
        try {
            ytFSMBaseState = (YtFSMBaseState) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Throwable th) {
            th = th;
            ytFSMBaseState = null;
        }
        try {
            ytFSMBaseState.loadStateWith(str, jSONObject, ytSdkConfig);
        } catch (Throwable th2) {
            th = th2;
            String str2 = TAG;
            StringBuilder sb = new StringBuilder("Parse state ");
            sb.append(str);
            sb.append("failed:");
            YtLogger.e(str2, sb.toString(), th);
            OperateInfoManager.getInstance().setCatchErrorData(Log.getStackTraceString(th));
        }
        return ytFSMBaseState;
    }

    public int deInit() {
        if (!this.sdkKitFrameworkStarted.get()) {
            YtLogger.e(TAG, "YouTu SDK Kit framework is not started!!!", null);
            return -2048;
        }
        this.sdkKitFrameworkStarted.set(false);
        YtLogger.o(TAG, "sdk framework  deInit");
        synchronized (a.class) {
            a aVar = a.b;
            if (aVar != null) {
                Iterator<Map.Entry<Integer, Thread>> it = aVar.a.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<Integer, Thread> next = it.next();
                    if (next.getValue() == null) {
                        aVar.a.remove(next.getKey());
                        StringBuilder sb = new StringBuilder();
                        sb.append("network remove ");
                        sb.append(next.getKey());
                        YtLogger.d("a", sb.toString());
                        break;
                    }
                }
            }
            a.b = null;
        }
        YtFSM.getInstance().stop();
        YtFSM.clearInstance();
        YtSDKStats.getInstance().exitState();
        YtSDKStats.clearInstance();
        OperateInfoManager.getInstance().clear();
        return 0;
    }

    public void doPause() {
        YtLogger.o(TAG, "sdk framework  doPause");
        YtFSM.getInstance().handlePauseEvent();
    }

    public void doResume() {
        YtLogger.o(TAG, "sdk framework  doResume");
        YtFSM.getInstance().handleResumeEvent();
    }

    public void fireEvent(YtFrameworkFireEventType ytFrameworkFireEventType, Object obj) {
        YtFSM.getInstance().handleEvent(ytFrameworkFireEventType, obj);
    }

    public YtSDKPlatformContext getPlatformContext() {
        return YtFSM.getInstance().getContext();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int init(com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.YtSDKPlatformContext r18, org.json.JSONObject r19, com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.YtSDKKitFrameworkWorkMode r20, java.util.ArrayList<java.lang.String> r21, com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.IYtSDKKitFrameworkEventListener r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 465
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.init(com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework$YtSDKPlatformContext, org.json.JSONObject, com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework$YtSDKKitFrameworkWorkMode, java.util.ArrayList, com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework$IYtSDKKitFrameworkEventListener):int");
    }

    public void reset() {
        YtLogger.o(TAG, "sdk framework  reset");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework.2
            @Override // java.lang.Runnable
            public void run() {
                YtSDKStats.getInstance().reset();
                YtFSM.getInstance().reset();
            }
        });
    }

    public void setDetectRect(Rect rect) {
        if (rect == null) {
            throw new IllegalArgumentException("detectRect is null");
        }
        String str = TAG;
        StringBuilder sb = new StringBuilder("sdk framework detectRect：");
        sb.append(rect.toString());
        YtLogger.o(str, sb.toString());
        this.detectRect = rect;
    }

    public void setPreviewRect(Rect rect) {
        if (rect == null) {
            throw new IllegalArgumentException("previewRect is null");
        }
        String str = TAG;
        StringBuilder sb = new StringBuilder("sdk framework previewRect：");
        sb.append(rect.toString());
        YtLogger.o(str, sb.toString());
        this.previewRect = rect;
        int i = rect.left;
        Rect rect2 = this.detectRectInset;
        this.detectRect = new Rect(i + rect2.left, rect.top + rect2.top, rect.right - rect2.right, rect.bottom - rect2.bottom);
    }

    public void updateSDKSetting(JSONObject jSONObject) {
        YtFSM.getInstance().updateSDKSetting(jSONObject);
    }

    public int updateWithFrameData(byte[] bArr, int i, int i2, int i3) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis <= 946684800000L) {
            return ErrorCode.YT_SDK_TIMETICK_ERROR;
        }
        YtFSM.getInstance().update(bArr, i, i2, jCurrentTimeMillis);
        return 0;
    }

    public String version() {
        try {
            return YtSDKKitFrameworkTool.getFrameworkVersion();
        } catch (Exception e) {
            YtLogger.e(TAG, "so not load", e);
            OperateInfoManager.getInstance().setCatchErrorData(Log.getStackTraceString(e));
            return "";
        }
    }

    public static YtSDKKitFramework getInstance() {
        YtSDKKitFramework ytSDKKitFramework;
        synchronized (YtSDKKitFramework.class) {
            if (instance == null) {
                instance = new YtSDKKitFramework();
            }
            ytSDKKitFramework = instance;
        }
        return ytSDKKitFramework;
    }

    public void setNetworkRequestTimeoutMS(int i) {
        if (i < 0) {
            i = 0;
        }
        this.networkRequestTimeoutMS = i;
    }

    public Rect getPreviewRect() {
        return this.previewRect;
    }

    public int getNetworkRequestTimeoutMS() {
        return this.networkRequestTimeoutMS;
    }

    public Rect getDetectRect() {
        return this.detectRect;
    }
}
