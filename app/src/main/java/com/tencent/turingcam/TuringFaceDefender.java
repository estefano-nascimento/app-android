package com.tencent.turingcam;

import android.hardware.Camera;
import com.tencent.turingcam.OTVRM;
import com.tencent.turingcam.view.TuringPreviewDisplay;

/* JADX INFO: loaded from: classes10.dex */
public class TuringFaceDefender {
    public static long activeSign(String str) {
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.turingface.sdk.mfa_pri.RiskDetectResp getDeviceToken(android.content.Context r5, boolean r6) {
        /*
            com.tencent.turingcam.Gc2mM.a()
            int r0 = com.tencent.turingcam.ljcUp.a()
            if (r0 == 0) goto L10
            com.tencent.turingcam.HDnuc r5 = new com.tencent.turingcam.HDnuc
            r5.<init>(r0)
            goto La9
        L10:
            java.lang.String r0 = com.tencent.turingcam.OF1Jz.a
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r0 != r1) goto L25
            com.tencent.turingcam.HDnuc r5 = new com.tencent.turingcam.HDnuc
            r6 = -10008(0xffffffffffffd8e8, float:NaN)
            r5.<init>(r6)
            goto La9
        L25:
            com.tencent.turingcam.HDnuc r0 = com.tencent.turingcam.OF1Jz.a(r5)
            r1 = 1
            if (r0 == 0) goto L33
            int r2 = r0.e
            r2 = r2 & r1
            if (r2 == 0) goto L33
            r6 = r6 | 1
        L33:
            r2 = r6 & 2
            r3 = 0
            if (r2 != 0) goto L3a
            r2 = r1
            goto L3b
        L3a:
            r2 = r3
        L3b:
            r6 = r6 & r1
            r4 = 0
            if (r6 == 0) goto L61
            if (r0 == 0) goto L61
            boolean r5 = com.tencent.turingcam.ShGzN.c(r5)
            if (r5 == 0) goto La0
            long r5 = java.lang.System.currentTimeMillis()
            long r2 = r0.c
            long r5 = r5 - r2
            long r5 = java.lang.Math.abs(r5)
            long r2 = r0.d
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 < 0) goto La0
            com.tencent.turingcam.OF1Jz$spXPg r5 = new com.tencent.turingcam.OF1Jz$spXPg
            r5.<init>(r4, r1)
            r5.a()
            goto La0
        L61:
            boolean r5 = com.tencent.turingcam.ShGzN.c(r5)
            if (r5 != 0) goto L73
            if (r2 == 0) goto L6b
            if (r0 != 0) goto La0
        L6b:
            com.tencent.turingcam.HDnuc r5 = new com.tencent.turingcam.HDnuc
            r6 = -10012(0xffffffffffffd8e4, float:NaN)
            r5.<init>(r6)
            goto La9
        L73:
            com.tencent.turingcam.OF1Jz$spXPg r5 = new com.tencent.turingcam.OF1Jz$spXPg
            r5.<init>(r4, r3)
            java.util.concurrent.FutureTask r5 = r5.a()
            java.lang.Class<com.tencent.turingcam.k7FCJ> r6 = com.tencent.turingcam.k7FCJ.class
            monitor-enter(r6)     // Catch: java.lang.Exception -> L90 java.util.concurrent.TimeoutException -> L9c
            com.tencent.turingcam.k7FCJ r1 = com.tencent.turingcam.k7FCJ.z     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r6)
            long r3 = r1.u     // Catch: java.lang.Exception -> L90 java.util.concurrent.TimeoutException -> L9c
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.lang.Exception -> L90 java.util.concurrent.TimeoutException -> L9c
            java.lang.Object r5 = r5.get(r3, r6)     // Catch: java.lang.Exception -> L90 java.util.concurrent.TimeoutException -> L9c
            com.tencent.turingcam.HDnuc r5 = (com.tencent.turingcam.HDnuc) r5     // Catch: java.lang.Exception -> L90 java.util.concurrent.TimeoutException -> L9c
            goto La9
        L8d:
            r5 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Exception -> L90 java.util.concurrent.TimeoutException -> L9c
            throw r5     // Catch: java.lang.Exception -> L90 java.util.concurrent.TimeoutException -> L9c
        L90:
            if (r2 == 0) goto L94
            if (r0 != 0) goto La0
        L94:
            com.tencent.turingcam.HDnuc r5 = new com.tencent.turingcam.HDnuc
            r6 = -10015(0xffffffffffffd8e1, float:NaN)
            r5.<init>(r6)
            goto La9
        L9c:
            if (r2 == 0) goto La2
            if (r0 == 0) goto La2
        La0:
            r5 = r0
            goto La9
        La2:
            com.tencent.turingcam.HDnuc r5 = new com.tencent.turingcam.HDnuc
            r6 = -10004(0xffffffffffffd8ec, float:NaN)
            r5.<init>(r6)
        La9:
            com.tencent.turingcam.io3JD r6 = new com.tencent.turingcam.io3JD
            r6.<init>(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.turingcam.TuringFaceDefender.getDeviceToken(android.content.Context, boolean):com.tencent.turingface.sdk.mfa_pri.RiskDetectResp");
    }

    public static int init(TuringFaceBuilder turingFaceBuilder) {
        int i = OTVRM.w;
        return OTVRM.Bi3eT.a.a(turingFaceBuilder);
    }

    public static void processFrame(byte[] bArr) {
        int i = OTVRM.w;
        OTVRM.Bi3eT.a.a(bArr);
    }

    public static void setCallback(TuringCallback turingCallback) {
        if (turingCallback == null) {
            int i = OTVRM.w;
            OTVRM.Bi3eT.a.a((OTVRM.B9LVG) null);
        } else {
            int i2 = OTVRM.w;
            OTVRM.Bi3eT.a.a(new vqARY(turingCallback));
        }
    }

    public static void setPreviewDisplay(Camera camera, TuringPreviewDisplay turingPreviewDisplay) {
        int i = OTVRM.w;
        OTVRM.Bi3eT.a.a(camera, turingPreviewDisplay);
    }

    public static SignResult signData(String str) {
        return null;
    }

    public static void start(Camera camera, String str) {
        int i = OTVRM.w;
        OTVRM.Bi3eT.a.a(camera, str);
    }

    public static void startFrameCheck(String str) {
        int i = OTVRM.w;
        OTVRM.Bi3eT.a.a(str);
    }

    public static String getSDKVersion() {
        return "2.1.4";
    }
}
