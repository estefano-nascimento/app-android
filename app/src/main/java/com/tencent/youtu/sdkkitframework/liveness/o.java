package com.tencent.youtu.sdkkitframework.liveness;

import android.graphics.Rect;
import android.util.Base64;
import com.dynatrace.android.agent.Global;
import com.tencent.youtu.liveness.YTFaceTracker;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class o {
    public static int a;
    public static int b;

    public static class a {
        public final float a;
        public final float b;
        public final float c;
        public final float d;
        public final float e;

        public a(int i) {
            if (i == 2) {
                this.a = 0.0f;
                this.b = 0.3f;
                this.c = 0.0f;
                this.d = 0.0f;
                this.e = 0.7f;
                return;
            }
            if (i == 3) {
                this.a = 0.0f;
                this.b = 0.0f;
                this.c = 0.0f;
                this.d = 0.0f;
                this.e = 0.7f;
                return;
            }
            if (i == 4) {
                this.a = 0.0f;
                this.b = 0.0f;
                this.c = 0.0f;
                this.d = 0.0f;
                this.e = 0.0f;
                return;
            }
            if (i != 10) {
                this.a = 0.95f;
                this.b = 0.8f;
                this.c = 0.95f;
                this.d = 0.8f;
                this.e = 0.9f;
                return;
            }
            this.a = 0.3f;
            this.b = 0.3f;
            this.c = 0.3f;
            this.d = 0.5f;
            this.e = 0.9f;
        }
    }

    public static YTFaceTracker.TrackedFace[] a(YTFaceTracker.TrackedFace[] trackedFaceArr) {
        for (int i = 0; i < trackedFaceArr.length; i++) {
            YTFaceTracker.TrackedFace trackedFace = trackedFaceArr[i];
            float[] fArr = trackedFace.faceShape;
            float[] fArr2 = new float[180];
            int[] iArr = {0, 4, 18, 19, 7, 8, 10, 11, 12, 14, 15, 21, 20};
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i2 < 32) {
                fArr2[i3] = fArr[i4];
                i2++;
                i4++;
                i3++;
            }
            int i5 = 0;
            while (i5 < 32) {
                fArr2[i3] = fArr[i4];
                i5++;
                i4++;
                i3++;
            }
            float[] fArr3 = new float[44];
            int i6 = 0;
            while (i6 < 44) {
                fArr3[i6] = fArr[i4];
                i6++;
                i4++;
            }
            fArr3[16] = (fArr3[16] + fArr3[18]) / 2.0f;
            float f = fArr3[19];
            fArr3[19] = (f + f) / 2.0f;
            fArr3[28] = (fArr3[28] + fArr3[26]) / 2.0f;
            fArr3[29] = (fArr3[29] + fArr3[27]) / 2.0f;
            int i7 = 0;
            while (i7 < 13) {
                int i8 = iArr[i7] * 2;
                fArr2[i3] = fArr3[i8];
                fArr2[i3 + 1] = fArr3[i8 + 1];
                i7++;
                i3 += 2;
            }
            int i9 = 0;
            while (i9 < 44) {
                fArr2[i3] = fArr[i4];
                i9++;
                i4++;
                i3++;
            }
            int i10 = 0;
            while (i10 < 82) {
                if ((i10 / 2) % 2 != 1) {
                    fArr2[i3] = fArr[i4];
                    i3++;
                }
                i10++;
                i4++;
            }
            int i11 = 0;
            while (i11 < 14) {
                i11++;
                i4++;
            }
            int i12 = 0;
            while (i12 < 4) {
                fArr2[i3] = fArr[i4];
                i12++;
                i4++;
                i3++;
            }
            trackedFace.faceShape = fArr2;
            YTFaceTracker.TrackedFace trackedFace2 = trackedFaceArr[i];
            float[] fArr4 = trackedFace2.faceVisible;
            float[] fArr5 = new float[90];
            int[] iArr2 = {0, 4, 18, 19, 7, 8, 10, 11, 12, 14, 15, 21, 20};
            int i13 = 0;
            int i14 = 0;
            int i15 = 0;
            while (i13 < 16) {
                fArr5[i14] = fArr4[i15];
                i13++;
                i15++;
                i14++;
            }
            int i16 = 0;
            while (i16 < 16) {
                fArr5[i14] = fArr4[i15];
                i16++;
                i15++;
                i14++;
            }
            float[] fArr6 = new float[22];
            int i17 = 0;
            while (i17 < 22) {
                fArr6[i17] = fArr4[i15];
                i17++;
                i15++;
            }
            fArr6[8] = (fArr6[8] + fArr6[9]) / 2.0f;
            fArr6[14] = (fArr6[14] + fArr6[13]) / 2.0f;
            int i18 = 0;
            while (i18 < 13) {
                fArr5[i14] = fArr6[iArr2[i18]];
                i18++;
                i14++;
            }
            int i19 = 0;
            while (i19 < 22) {
                fArr5[i14] = fArr4[i15];
                i19++;
                i15++;
                i14++;
            }
            int i20 = 0;
            while (i20 < 41) {
                if (i20 % 2 != 1) {
                    fArr5[i14] = fArr4[i15];
                    i14++;
                }
                i20++;
                i15++;
            }
            int i21 = 0;
            while (i21 < 7) {
                i21++;
                i15++;
            }
            int i22 = 0;
            while (i22 < 2) {
                fArr5[i14] = fArr4[i15];
                i22++;
                i15++;
                i14++;
            }
            trackedFace2.faceVisible = fArr5;
        }
        return trackedFaceArr;
    }

    public static Rect a(YTFaceTracker.TrackedFace trackedFace) {
        float[] fArr = trackedFace.faceShape;
        float f = fArr[0];
        float fMin = fArr[1];
        float fMin2 = f;
        float fMax = fMin2;
        float fMax2 = fMin;
        for (int i = 0; i < 180; i += 2) {
            fMin2 = Math.min(fMin2, trackedFace.faceShape[i]);
            fMax = Math.max(fMax, trackedFace.faceShape[i]);
            int i2 = i + 1;
            fMin = Math.min(fMin, trackedFace.faceShape[i2]);
            fMax2 = Math.max(fMax2, trackedFace.faceShape[i2]);
        }
        float f2 = a - 1;
        float f3 = f2 - fMin2;
        float f4 = f2 - fMax;
        float f5 = (float) (((double) f4) - ((((double) (f3 - f4)) * 0.1d) / 2.0d));
        float f6 = (float) (((double) f3) + ((((double) (f3 - f5)) * 0.1d) / 2.0d));
        float f7 = (float) (((double) fMin) - ((((double) (fMax2 - fMin)) * 0.1d) / 2.0d));
        float f8 = (float) (((double) fMax2) + ((((double) (fMax2 - f7)) * 0.1d) / 2.0d));
        if (f5 < 0.0f) {
            f5 = 0.0f;
        }
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        if (f5 > f2) {
            f5 = f2;
        }
        if (f6 <= f2) {
            f2 = f6;
        }
        if (f7 < 0.0f) {
            f7 = 0.0f;
        }
        if (f8 < 0.0f) {
            f8 = 0.0f;
        }
        float f9 = b - 1;
        if (f7 > f9) {
            f7 = f9;
        }
        if (f8 > f9) {
            f8 = f9;
        }
        Rect rect = new Rect();
        rect.left = (int) f5;
        rect.top = (int) f7;
        rect.right = (int) f2;
        rect.bottom = (int) f8;
        return rect;
    }

    public static Rect a(Rect rect, Rect rect2) {
        return new Rect(Math.max(rect.left, rect2.left), Math.max(rect.top, rect2.top), Math.min(rect.right, rect2.right), Math.min(rect.bottom, rect2.bottom));
    }

    public static int a(float[] fArr, a aVar) {
        if (fArr == null) {
            YtLogger.e("o", "[YTFaceTraceInterface.blockJudge] input pointsVis is null.", null);
            return -1;
        }
        if (fArr.length != 90) {
            StringBuilder sb = new StringBuilder("[YTFaceTraceInterface.blockJudge] input pointsVis.length != 90. current pointsVis.length: ");
            sb.append(fArr.length);
            YtLogger.e("o", sb.toString(), null);
            return -2;
        }
        a aVar2 = aVar == null ? new a(0) : aVar;
        int i = 0;
        for (int i2 = 33; i2 <= 45; i2++) {
            if (fArr[i2 - 1] < aVar2.b) {
                i++;
            }
        }
        if (i >= 4) {
            StringBuffer stringBuffer = new StringBuffer("[");
            for (int i3 = 33; i3 <= 45; i3++) {
                int i4 = i3 - 1;
                if (fArr[i4] < aVar2.b) {
                    stringBuffer.append(i4).append(Global.HYPHEN).append(fArr[i4]).append(",");
                }
            }
            stringBuffer.append("]");
            YtLogger.o("o", a("SHELTER_NOSE", stringBuffer.toString(), aVar2.b));
            return 5;
        }
        int i5 = 0;
        for (int i6 = 46; i6 <= 67; i6++) {
            if (fArr[i6 - 1] < aVar2.d) {
                i5++;
            }
        }
        if (i5 >= 4) {
            StringBuffer stringBuffer2 = new StringBuffer("[");
            for (int i7 = 46; i7 <= 67; i7++) {
                int i8 = i7 - 1;
                if (fArr[i8] < aVar2.d) {
                    stringBuffer2.append(i8).append(Global.HYPHEN).append(fArr[i8]).append(",");
                }
            }
            stringBuffer2.append("]");
            YtLogger.o("o", a("SHELTER_MOUTH", stringBuffer2.toString(), aVar2.d));
            return 3;
        }
        int i9 = 0;
        for (int i10 = 9; i10 <= 16; i10++) {
            if (fArr[i10 - 1] < aVar2.e) {
                i9++;
            }
        }
        for (int i11 = 25; i11 <= 32; i11++) {
            if (fArr[i11 - 1] < aVar2.e) {
                i9++;
            }
        }
        if (fArr[89] < aVar2.e) {
            i9++;
        }
        if (i9 >= 4) {
            return 6;
        }
        int i12 = 0;
        for (int i13 = 1; i13 <= 8; i13++) {
            if (fArr[i13 - 1] < aVar2.e) {
                i12++;
            }
        }
        for (int i14 = 17; i14 <= 24; i14++) {
            if (fArr[i14 - 1] < aVar2.e) {
                i12++;
            }
        }
        if (fArr[88] < aVar2.e) {
            i12++;
        }
        if (i12 >= 4) {
            return 7;
        }
        int i15 = 0;
        for (int i16 = 68; i16 <= 74; i16++) {
            if (fArr[i16 - 1] < aVar2.a) {
                i15++;
            }
        }
        if (i15 >= 3) {
            StringBuffer stringBuffer3 = new StringBuffer("[");
            for (int i17 = 68; i17 <= 74; i17++) {
                int i18 = i17 - 1;
                if (fArr[i18] < aVar2.a) {
                    stringBuffer3.append(i18).append(Global.HYPHEN).append(fArr[i18]).append(",");
                }
            }
            stringBuffer3.append("]");
            YtLogger.o("o", a("SHELTER_LEFT_FACE", stringBuffer3.toString(), aVar2.a));
            return 1;
        }
        int i19 = 0;
        for (int i20 = 82; i20 <= 88; i20++) {
            if (fArr[i20 - 1] < aVar2.a) {
                i19++;
            }
        }
        if (i19 >= 3) {
            StringBuffer stringBuffer4 = new StringBuffer("[");
            for (int i21 = 82; i21 <= 88; i21++) {
                int i22 = i21 - 1;
                if (fArr[i22] < aVar2.a) {
                    stringBuffer4.append(i22).append(Global.HYPHEN).append(fArr[i22]).append(",");
                }
            }
            stringBuffer4.append("]");
            YtLogger.o("o", a("SHELTER_RIGHT_FACE", stringBuffer4.toString(), aVar2.a));
            return 4;
        }
        int i23 = 0;
        for (int i24 = 75; i24 <= 81; i24++) {
            if (fArr[i24 - 1] < aVar2.c) {
                i23++;
            }
        }
        if (i23 < 3) {
            return 0;
        }
        StringBuffer stringBuffer5 = new StringBuffer("[");
        for (int i25 = 75; i25 <= 81; i25++) {
            int i26 = i25 - 1;
            if (fArr[i26] < aVar2.c) {
                stringBuffer5.append(i26).append(Global.HYPHEN).append(fArr[i26]).append(Global.SEMICOLON);
            }
        }
        stringBuffer5.append("]");
        YtLogger.o("o", a("SHELTER_CHIN", stringBuffer5.toString(), aVar2.c));
        return 2;
    }

    public static boolean a(YTFaceTracker.TrackedFace trackedFace, float f, float f2, float f3) {
        float fAbs = Math.abs(trackedFace.yaw);
        float fAbs2 = Math.abs(trackedFace.pitch);
        float fAbs3 = Math.abs(trackedFace.roll);
        boolean z = fAbs <= f && fAbs2 <= f2 && fAbs3 <= f3;
        if (!z) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("face_angle_force_check_result", false);
                jSONObject2.put("angle_yaw", fAbs);
                jSONObject2.put("angle_pitch", fAbs2);
                jSONObject2.put("angle_roll", fAbs3);
                jSONObject2.put("angle_yaw_thr", f);
                jSONObject2.put("angle_pitch_thr", f2);
                jSONObject2.put("angle_roll_thr", f3);
                jSONObject.put("TraceType", "FaceAngleForceCheck");
                jSONObject.put("TraceData", jSONObject2);
            } catch (JSONException e) {
                YtLogger.e("o", "make log json error", e);
            }
            YtLogger.o("o", jSONObject);
        }
        return z;
    }

    public static JSONArray a(Rect rect) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(rect.left);
        jSONArray.put(rect.top);
        jSONArray.put(rect.right);
        jSONArray.put(rect.bottom);
        return jSONArray;
    }

    public static JSONArray a(float[] fArr, boolean z) {
        JSONArray jSONArray = new JSONArray();
        for (float f : fArr) {
            if (z) {
                f *= 100.0f;
            }
            jSONArray.put(Math.round(f));
        }
        return jSONArray;
    }

    public static String a(YTFaceTracker.TrackedFace[] trackedFaceArr, int i, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("TraceType", "FaceTracker");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("detect_rect", a(YtSDKKitFramework.getInstance().getDetectRect()));
            jSONObject2.put("pose_state", i2);
            jSONObject2.put("shelter_state", i);
            JSONArray jSONArray = new JSONArray();
            jSONObject2.put("faces", jSONArray);
            if (trackedFaceArr != null) {
                for (YTFaceTracker.TrackedFace trackedFace : trackedFaceArr) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONArray.put(jSONObject3);
                    jSONObject3.put("frameId", trackedFace.frameId);
                    jSONObject3.put("traceId", trackedFace.traceId);
                    jSONObject3.put("rect", a(trackedFace.faceRect));
                    jSONObject3.put("points", a(trackedFace.faceShape, false));
                    jSONObject3.put("visible", a(trackedFace.faceVisible, true));
                    jSONObject3.put("angle_r", trackedFace.roll);
                    jSONObject3.put("angle_p", trackedFace.pitch);
                    jSONObject3.put("angle_y", trackedFace.yaw);
                }
            }
            jSONObject.put("TraceData", jSONObject2);
            StringBuilder sb = new StringBuilder();
            sb.append("TraceJson: ");
            sb.append(jSONObject);
            YtLogger.d("o", sb.toString());
            jSONObject.put("TraceData", Base64.encodeToString(a(jSONObject2.toString()), 2));
        } catch (JSONException e) {
            YtLogger.e("o", "make log info error", e);
        }
        return jSONObject.toString();
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0047: MOVE (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:27:0x0047 */
    public static byte[] a(String str) throws Throwable {
        OutputStream outputStream;
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        OutputStream outputStream2 = null;
        if (str != null) {
            try {
                if (str.length() != 0) {
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    } catch (IOException e) {
                        e = e;
                        gZIPOutputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        if (outputStream2 != null) {
                            try {
                                outputStream2.close();
                            } catch (IOException e2) {
                                YtLogger.e("o", " gzip.close(): ", e2);
                            }
                        }
                        throw th;
                    }
                    try {
                        gZIPOutputStream.write(str.getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        try {
                            gZIPOutputStream.close();
                        } catch (IOException e3) {
                            YtLogger.e("o", " gzip.close(): ", e3);
                        }
                        return byteArray;
                    } catch (IOException e4) {
                        e = e4;
                        YtLogger.e("o", "compress Exception e: ", e);
                        if (gZIPOutputStream != null) {
                            try {
                                gZIPOutputStream.close();
                            } catch (IOException e5) {
                                YtLogger.e("o", " gzip.close(): ", e5);
                            }
                        }
                        return null;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                outputStream2 = outputStream;
            }
        }
        return null;
    }

    public static String a(String str, String str2, float f) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("quality_type", str);
            jSONObject.put("quality_score", str2);
            jSONObject.put("quality_thr", f);
        } catch (JSONException e) {
            YtLogger.e("o", "make log json error", e);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("TraceType", "FaceQuality");
            jSONObject2.put("TraceData", jSONObject);
        } catch (JSONException e2) {
            YtLogger.e("o", "make log info error", e2);
        }
        return jSONObject2.toString();
    }

    public static String b(int i) {
        if (i == 1) {
            return StringCode.FL_NO_LEFT_FACE;
        }
        return i == 2 ? StringCode.FL_NO_CHIN : i == 3 ? StringCode.FL_NO_MOUTH : i == 4 ? StringCode.FL_NO_RIGHT_FACE : i == 5 ? StringCode.FL_NO_NOSE : i == 6 ? StringCode.FL_NO_RIGHT_EYE : i == 7 ? StringCode.FL_NO_LEFT_EYE : "";
    }

    public static String a(int i) {
        if (i != 4) {
            if (i == 2) {
                return StringCode.FL_POSE_CLOSER;
            }
            if (i == 3) {
                return StringCode.FL_POSE_FARER;
            }
            if (i == 5) {
                return StringCode.FL_POSE_INCORRECT;
            }
            if (i == 1) {
                return StringCode.FL_NO_FACE;
            }
            if (i == 6) {
                return StringCode.FL_POSE_OPEN_EYE;
            }
            if (i != 8) {
                return i == 7 ? StringCode.FL_TOO_MANY_FACES : StringCode.FL_POSE_KEEP;
            }
        }
        return StringCode.FL_INCOMPLETE_FACE;
    }
}
