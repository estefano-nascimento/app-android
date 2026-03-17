package com.tencent.youtu.sdkkitframework.liveness;

import android.text.TextUtils;
import com.tencent.youtu.liveness.YTFaceTracker;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.common.YtSdkConfig;
import com.tencent.youtu.sdkkitframework.framework.YtFSM;
import com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitCommon;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class FaceQualityState extends YtFSMBaseState {
    public static int q = 10;
    public YtSDKKitCommon.StateNameHelper.StateClassName a;
    public boolean k;
    public boolean l;
    public int m;
    public float b = 25.0f;
    public float c = 25.0f;
    public float d = 25.0f;
    public float e = 0.6f;
    public float f = 0.1f;
    public float g = 0.95f;
    public float h = 0.25f;
    public float i = 0.25f;
    public float j = 0.25f;
    public int n = 99;

    /* JADX INFO: renamed from: o */
    public int f249o = 90;
    public boolean p = false;

    public class a extends HashMap<String, Object> {
        public a(FaceQualityState faceQualityState) {
            put(StateEvent.Name.FSM_STATE_PAUSE, YtSDKKitCommon.StateNameHelper.StateClassName.QUALITY_STATE);
            put(StateEvent.Name.UI_TIPS, StringCode.MSG_FSM_PAUSE);
        }
    }

    public static class b {
        public byte[] a;

        public b(byte[] bArr, int i, int i2) {
            this.a = bArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(com.tencent.youtu.liveness.YTFaceTracker.TrackedFace r11, float r12, float r13) {
        /*
            r10 = this;
            java.lang.String r0 = "FaceQualityState"
            android.graphics.Rect r1 = r11.faceRect
            int r1 = r1.height()
            android.graphics.Rect r2 = r11.faceRect
            int r2 = r2.width()
            float r3 = r10.e
            float r1 = (float) r1
            float r4 = r13 * r3
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            r5 = 1
            if (r4 >= 0) goto Lc1
            float r4 = r12 / r13
            float r6 = r1 / r13
            int r7 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r7 >= 0) goto L32
            float r7 = r10.f
            int r8 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r8 >= 0) goto L32
            float r6 = r6 - r7
            float r3 = r3 - r7
            float r6 = r6 / r3
            double r6 = (double) r6
            r8 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            double r6 = r6 * r8
            float r3 = (float) r6
            goto L35
        L32:
            r3 = 1008981770(0x3c23d70a, float:0.01)
        L35:
            r6 = 1058810102(0x3f1c28f6, float:0.61)
            float r3 = r3 + r6
            float r1 = r1 / r3
            float r4 = r4 * r1
            float r2 = (float) r2
            int r3 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r3 <= 0) goto L41
            r4 = r2
        L41:
            android.graphics.Rect r2 = r11.faceRect
            int r2 = r2.width()
            float r2 = (float) r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            android.graphics.Rect r6 = r11.faceRect
            int r7 = r6.left
            float r7 = (float) r7
            int r6 = r6.height()
            float r6 = (float) r6
            float r6 = r6 / r3
            android.graphics.Rect r11 = r11.faceRect
            int r11 = r11.top
            float r11 = (float) r11
            float r6 = r6 + r11
            float r11 = r1 / r3
            float r6 = r6 - r11
            float r2 = r2 + r7
            float r11 = r4 / r3
            float r2 = r2 - r11
            float r11 = r4 + r2
            int r11 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            if (r11 >= 0) goto L78
            float r11 = r1 + r6
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 >= 0) goto L78
            r11 = 0
            int r12 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r12 <= 0) goto L78
            int r11 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r11 > 0) goto L7a
        L78:
            r11 = 0
            r5 = r11
        L7a:
            if (r5 != 0) goto Lc1
            org.json.JSONObject r11 = new org.json.JSONObject
            r11.<init>()
            java.lang.String r12 = "quality_type"
            java.lang.String r13 = "face_not_center"
            r11.put(r12, r13)     // Catch: org.json.JSONException -> Lb4
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: org.json.JSONException -> Lb4
            java.lang.String r13 = "x:"
            r12.<init>(r13)     // Catch: org.json.JSONException -> Lb4
            r12.append(r2)     // Catch: org.json.JSONException -> Lb4
            java.lang.String r13 = ",y:"
            r12.append(r13)     // Catch: org.json.JSONException -> Lb4
            r12.append(r6)     // Catch: org.json.JSONException -> Lb4
            java.lang.String r13 = "height:"
            r12.append(r13)     // Catch: org.json.JSONException -> Lb4
            r12.append(r1)     // Catch: org.json.JSONException -> Lb4
            java.lang.String r13 = ",width:"
            r12.append(r13)     // Catch: org.json.JSONException -> Lb4
            r12.append(r4)     // Catch: org.json.JSONException -> Lb4
            java.lang.String r13 = "quality_score"
            java.lang.String r12 = r12.toString()     // Catch: org.json.JSONException -> Lb4
            r11.put(r13, r12)     // Catch: org.json.JSONException -> Lb4
            goto Lba
        Lb4:
            r12 = move-exception
            java.lang.String r13 = "make log json error"
            com.tencent.youtu.sdkkitframework.common.YtLogger.e(r0, r13, r12)
        Lba:
            java.lang.String r11 = r11.toString()
            com.tencent.youtu.sdkkitframework.common.YtLogger.o(r0, r11)
        Lc1:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.youtu.sdkkitframework.liveness.FaceQualityState.a(com.tencent.youtu.liveness.YTFaceTracker$TrackedFace, float, float):boolean");
    }

    public final boolean b(YTFaceTracker.TrackedFace trackedFace) {
        float[] fArr = trackedFace.faceShape;
        float fAbs = Math.abs(((fArr[129] + fArr[109]) / 2.0f) - ((fArr[119] + fArr[97]) / 2.0f)) / Math.abs(fArr[90] - fArr[102]);
        boolean z = fAbs < this.j;
        if (!z) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("quality_type", "mouth_cLose");
                jSONObject.put("quality_score", fAbs);
                jSONObject.put("quality_thr", this.j);
            } catch (JSONException e) {
                YtLogger.e("FaceQualityState", "make log json error", e);
            }
            YtLogger.o("FaceQualityState", jSONObject.toString());
        }
        return z;
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void enter() {
        super.enter();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void enterFirst() {
        YtLogger.o("FaceQualityState", makeStateInfo("FaceQualityState", 1));
        YtFSMBaseState stateByName = YtFSM.getInstance().getStateByName(YtSDKKitCommon.StateNameHelper.classNameOfState(YtSDKKitCommon.StateNameHelper.StateClassName.NET_FETCH_STATE));
        if (stateByName == null) {
            return;
        }
        String str = (String) stateByName.getStateDataBy("control_config");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        for (String str2 : str.split("&")) {
            String[] strArrSplit = str2.split("=");
            if (strArrSplit.length > 1 && strArrSplit[0].equals("quality_close_mouth_threshold")) {
                this.j = Float.parseFloat(strArrSplit[1]);
            }
            if (strArrSplit.length > 1 && strArrSplit[0].equals("compress_pose_image_score")) {
                int i = Integer.parseInt(strArrSplit[1]);
                this.n = i;
                if (i < 80) {
                    this.n = 80;
                } else if (i > 100) {
                    this.n = 99;
                }
            }
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void exit() {
        super.exit();
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void loadStateWith(String str, JSONObject jSONObject, YtSdkConfig ytSdkConfig) {
        super.loadStateWith(str, jSONObject, ytSdkConfig);
        this.a = YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE;
        this.m = 0;
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void moveToNextState() {
        super.moveToNextState();
        if (this.a != YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE) {
            YtFSM.getInstance().transitNow(YtSDKKitCommon.StateNameHelper.classNameOfState(this.a));
        } else if (YtFSM.getInstance().transitNextRound(YtSDKKitCommon.StateNameHelper.classNameOfState(this.a)) == -1) {
            sendFSMTransitError(YtSDKKitCommon.StateNameHelper.classNameOfState(this.a));
        }
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void reset() {
        super.reset();
        this.m = 0;
        this.a = YtSDKKitCommon.StateNameHelper.StateClassName.SILENT_STATE;
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0298  */
    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void update(com.tencent.youtu.sdkkitframework.common.YTImageData r17, long r18) {
        /*
            Method dump skipped, instruction units count: 675
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.youtu.sdkkitframework.liveness.FaceQualityState.update(com.tencent.youtu.sdkkitframework.common.YTImageData, long):void");
    }

    @Override // com.tencent.youtu.sdkkitframework.framework.YtFSMBaseState
    public void updateSDKSetting(JSONObject jSONObject) {
        String str;
        String str2;
        super.updateSDKSetting(jSONObject);
        try {
            if (jSONObject.has("quality_close_eye_left_threshold")) {
                str = "need_close_timeout";
                str2 = "quality_face_real_min_height_threshold";
                this.h = (float) jSONObject.getDouble("quality_close_eye_left_threshold");
            } else {
                str = "need_close_timeout";
                str2 = "quality_face_real_min_height_threshold";
            }
            if (jSONObject.has("quality_close_eye_right_threshold")) {
                this.i = (float) jSONObject.getDouble("quality_close_eye_right_threshold");
            }
            if (jSONObject.has("quality_close_mouth_threshold")) {
                this.j = (float) jSONObject.getDouble("quality_close_mouth_threshold");
            }
            if (jSONObject.has("quality_face_min_height_threshold")) {
                this.e = (float) jSONObject.getDouble("quality_face_min_height_threshold");
            }
            if (jSONObject.has("quality_face_max_height_threshold")) {
                this.g = (float) jSONObject.getDouble("quality_face_max_height_threshold");
            }
            if (jSONObject.has("secondary_yaw_threshold")) {
                this.b = (float) jSONObject.getDouble("secondary_yaw_threshold");
            }
            if (jSONObject.has("secondary_pitch_threshold")) {
                this.c = (float) jSONObject.getDouble("secondary_pitch_threshold");
            }
            if (jSONObject.has("secondary_roll_threshold")) {
                this.d = (float) jSONObject.getDouble("secondary_roll_threshold");
            }
            if (jSONObject.has("need_face_quality")) {
                this.k = jSONObject.getBoolean("need_face_quality");
            }
            if (jSONObject.has("need_local_face_best_image")) {
                this.l = jSONObject.getBoolean("need_local_face_best_image");
            }
            if (jSONObject.has("local_face_best_image_quality")) {
                this.f249o = jSONObject.getInt("local_face_best_image_quality");
            }
            if (jSONObject.has("continuous_quality_num_threshold")) {
                q = jSONObject.getInt("continuous_quality_num_threshold");
            }
            String str3 = str2;
            if (jSONObject.has(str3)) {
                this.f = (float) jSONObject.getDouble(str3);
            }
            String str4 = str;
            if (jSONObject.has(str4)) {
                this.p = jSONObject.getBoolean(str4);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public final boolean a(YTFaceTracker.TrackedFace trackedFace) {
        float[] fArr = trackedFace.faceShape;
        float f = fArr[32] - fArr[40];
        float f2 = fArr[33] - fArr[41];
        float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
        float f3 = fArr[36] - fArr[44];
        float f4 = fArr[37] - fArr[45];
        float fSqrt2 = ((float) Math.sqrt((f3 * f3) + (f4 * f4))) / fSqrt;
        float f5 = fArr[56] - fArr[48];
        float f6 = fArr[57] - fArr[49];
        float fSqrt3 = (float) Math.sqrt((f5 * f5) + (f6 * f6));
        float f7 = fArr[52] - fArr[60];
        float f8 = fArr[53] - fArr[61];
        float fSqrt4 = ((float) Math.sqrt((f7 * f7) + (f8 * f8))) / fSqrt3;
        boolean z = fSqrt2 > this.h && fSqrt4 > this.i;
        if (!z) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("quality_type", "eye_close");
                StringBuilder sb = new StringBuilder();
                sb.append(fSqrt2);
                sb.append(",");
                sb.append(fSqrt4);
                jSONObject.put("quality_score", sb.toString());
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.h);
                sb2.append(",");
                sb2.append(this.i);
                jSONObject.put("quality_thr", sb2.toString());
            } catch (JSONException e) {
                YtLogger.e("FaceQualityState", "make log json error", e);
            }
            YtLogger.o("FaceQualityState", jSONObject.toString());
        }
        return z;
    }

    public final void a(String str, String str2) {
        HashMap<String, Object> map = new HashMap<>();
        map.put(StateEvent.Name.UI_ACTION, str);
        map.put(StateEvent.Name.UI_TIPS, str2);
        YtFSM.getInstance().sendFSMEvent(map);
    }
}
