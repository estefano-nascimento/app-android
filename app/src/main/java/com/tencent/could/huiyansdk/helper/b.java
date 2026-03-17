package com.tencent.could.huiyansdk.helper;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PointF;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.common.base.Ascii;
import com.tencent.could.huiyansdk.base.HuiYanBaseApi;
import com.tencent.could.huiyansdk.base.HuiYanBaseCallBack;
import com.tencent.could.huiyansdk.common.a;
import com.tencent.could.huiyansdk.manager.e;
import com.tencent.could.huiyansdk.utils.j;
import com.tencent.youtu.liveness.YTCommonInterface;
import com.tencent.youtu.sdkkitframework.common.FileUtils;
import com.tencent.youtu.sdkkitframework.common.YtLogger;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitConfigHelper;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFrameworkTool;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ICustomTabsService;
import org.bouncycastle.math.Primes;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    public JSONObject a;
    public YtSDKKitFramework.IYtSDKKitNetResponseParser b;
    public boolean c = false;
    private static final byte[] $$d = {110, -60, -37, -73, 37, -10, -4, -4, -36, Ascii.CAN, -18, -4, 0};
    private static final int $$e = 27;
    private static final byte[] $$a = {91, -10, 103, -36, 0, Ascii.FF, -49, -3, -5, -7, -4, Ascii.GS, -34, -18, Ascii.FF, -14, 4, -19, -5, 4, -26, 16, 46, -67, 6, -18, 2, 52, -41, -40, 2, -11, 6, -9, 3, 4, -26, 16, 46, -67, 6, -18, 2, 52, -26, -46, 6, -23, -5, 34, -40, 9, -8, -6, -18, 4, -26, 16, 46, -67, 6, -18, 2, 52, -42, -38, -3, 4, -10, 2, -3, -20, Ascii.GS, -40, 2, -11, 6, -9, 3, 4, -26, 16, 46, -67, 6, -18, 2, 52, -26, -46, 6, -23, -5, -3, -20, 44, -46, 6, -23, -5, 34, -40, 9, -8, -6, -18, -8, 9, -8, 19, -34, 2, -21, Ascii.FF, -22, -12, -8, 9, -8, 19, -34, 2, -21, Ascii.FF, -22, -12, 68};
    private static final int $$b = 64;

    public static final class a {
        public static final b a = new b();
    }

    public b() throws Throwable {
        Object[] objArr = new Object[1];
        d((byte) (-$$a[8]), r2[4], r2[109], objArr);
        String str = (String) objArr[0];
        ClassLoader classLoader = b.class.getClassLoader();
        try {
            Object[] objArr2 = {-814379782};
            Object objColorUtils = ICustomTabsService.ColorUtils(1391704272);
            Object[] objArr3 = {str, classLoader, false, -527914575, ((Constructor) (objColorUtils == null ? ICustomTabsService.IsEnabledMessageCompanion((char) ExpandableListView.getPackedPositionGroup(0L), 1392 - (ViewConfiguration.getFadingEdgeLength() >> 16), 32 - TextUtils.lastIndexOf("", '0', 0), -1455413996, false, null, new Class[]{Integer.TYPE}) : objColorUtils)).newInstance(objArr2), -527914575};
            Object objColorUtils2 = ICustomTabsService.ColorUtils(145214446);
            if (objColorUtils2 == null) {
                char maximumDrawingCacheSize = (char) (49854 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24));
                int iAxisFromString = MotionEvent.axisFromString("") + 1254;
                int iRed = Color.red(0) + 38;
                byte b = $$d[12];
                byte b2 = b;
                Object[] objArr4 = new Object[1];
                e(b2, (byte) (b2 - 1), b, objArr4);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, iAxisFromString, iRed, -216771030, false, (String) objArr4[0], new Class[]{String.class, ClassLoader.class, Boolean.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 455, View.MeasureSpec.getMode(0) + 58), Integer.TYPE});
            }
            Object[] objArr5 = (Object[]) ((Method) objColorUtils2).invoke(null, objArr3);
            if (((int[]) objArr5[0])[0] != ((int[]) objArr5[1])[0]) {
                ArrayList arrayList = new ArrayList();
                String[] strArr = (String[]) objArr5[2];
                if (strArr != null) {
                    for (String str2 : strArr) {
                        arrayList.add(str2);
                    }
                }
            }
            try {
                byte[] bArr = $$a;
                byte b3 = bArr[16];
                Object[] objArr6 = new Object[1];
                d(b3, (byte) (b3 | Ascii.VT), bArr[26], objArr6);
                Class<?> cls = Class.forName((String) objArr6[0]);
                byte b4 = bArr[4];
                Object[] objArr7 = new Object[1];
                d(b4, (byte) (b4 | Ascii.US), bArr[26], objArr7);
                Class<?> cls2 = Class.forName((String) objArr7[0]);
                Object[] objArr8 = new Object[1];
                d((byte) (-bArr[8]), (byte) (bArr[27] - 1), bArr[26], objArr8);
                Class<?> cls3 = Class.forName((String) objArr8[0]);
                byte b5 = (byte) (-bArr[31]);
                int i = $$b;
                Object[] objArr9 = new Object[1];
                d(b5, (byte) (i + 2), (byte) (-bArr[8]), objArr9);
                Object objInvoke = cls.getMethod((String) objArr9[0], new Class[0]).invoke(null, new Object[0]);
                Object[] objArr10 = new Object[1];
                d(bArr[24], (byte) (i | 11), bArr[26], objArr10);
                Class<?> cls4 = Class.forName((String) objArr10[0]);
                Object[] objArr11 = new Object[1];
                d((byte) (-bArr[9]), (byte) (i | 25), (byte) (-bArr[8]), objArr11);
                Object objInvoke2 = cls4.getMethod((String) objArr11[0], new Class[0]).invoke(b.class, new Object[0]);
                if (Build.VERSION.SDK_INT <= 24) {
                    Object[] objArr12 = new Object[1];
                    d((byte) (-bArr[1]), (byte) (i | 38), bArr[4], objArr12);
                    Method declaredMethod = cls.getDeclaredMethod((String) objArr12[0], cls3, cls2);
                    declaredMethod.setAccessible(true);
                    declaredMethod.invoke(objInvoke, str, objInvoke2);
                    return;
                }
                Object[] objArr13 = new Object[1];
                d(bArr[51], (byte) (48 | i), bArr[4], objArr13);
                Method declaredMethod2 = cls.getDeclaredMethod((String) objArr13[0], cls2, cls3);
                declaredMethod2.setAccessible(true);
                declaredMethod2.invoke(objInvoke, objInvoke2, str);
            } catch (InvocationTargetException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    throw e;
                }
                throw cause;
            }
        } catch (Throwable th) {
            Throwable cause2 = th.getCause();
            if (cause2 == null) {
                throw th;
            }
            throw cause2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0020 -> B:23:0x0024). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void d(byte r5, int r6, short r7, java.lang.Object[] r8) {
        /*
            int r6 = r6 + 4
            int r0 = 21 - r5
            byte[] r1 = com.tencent.could.huiyansdk.helper.b.$$a
            int r7 = 108 - r7
            byte[] r0 = new byte[r0]
            int r5 = 20 - r5
            r2 = 0
            if (r1 != 0) goto L12
            r4 = r5
            r3 = r2
            goto L24
        L12:
            r3 = r2
        L13:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r5) goto L20
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L20:
            int r3 = r3 + 1
            r4 = r1[r6]
        L24:
            int r4 = -r4
            int r7 = r7 + r4
            int r6 = r6 + 1
            int r7 = r7 + (-5)
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.huiyansdk.helper.b.d(byte, int, short, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0027 -> B:23:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void e(int r6, byte r7, short r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.tencent.could.huiyansdk.helper.b.$$d
            int r7 = r7 + 4
            int r6 = r6 * 3
            int r6 = r6 + 10
            int r8 = r8 * 3
            int r8 = r8 + 67
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r8
            r3 = r2
            r8 = r7
            goto L2c
        L15:
            r3 = r2
        L16:
            int r7 = r7 + 1
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L27:
            r4 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r5
        L2c:
            int r7 = r7 + r4
            int r7 = r7 + 7
            r5 = r8
            r8 = r7
            r7 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.huiyansdk.helper.b.e(int, byte, short, java.lang.Object[]):void");
    }

    public final int a(YtSDKKitFramework.YtSDKPlatformContext ytSDKPlatformContext, YtSDKKitFramework.YtSDKKitFrameworkWorkMode ytSDKKitFrameworkWorkMode, YtSDKKitFramework.IYtSDKKitFrameworkEventListener iYtSDKKitFrameworkEventListener) {
        YtSDKKitFrameworkTool.setHuiYanVersion(a.C0257a.a.c);
        e eVar = e.a.a;
        StringBuilder sb = new StringBuilder("[huiyan version]: ");
        sb.append(a.C0257a.a.c);
        eVar.a(1, "YouTuSdkHelper", sb.toString());
        e eVar2 = e.a.a;
        StringBuilder sb2 = new StringBuilder("[yt version]: ");
        sb2.append(YtSDKKitFramework.getInstance().version());
        eVar2.a(1, "YouTuSdkHelper", sb2.toString());
        if (a.C0257a.a.f) {
            YtLogger.setLogLevel(-1000);
        } else if (this.c) {
            YtLogger.setLogLevel(4);
        } else {
            YtLogger.setLogLevel(0);
        }
        YtLogger.setLoggerListener(new YtLogger.IYtLoggerListener() { // from class: com.tencent.could.huiyansdk.helper.b$$ExternalSyntheticLambda1
            @Override // com.tencent.youtu.sdkkitframework.common.YtLogger.IYtLoggerListener
            public final void log(String str, String str2) {
                b.a(str, str2);
            }
        });
        try {
            return YtSDKKitFramework.getInstance().init(ytSDKPlatformContext, YtSDKKitConfigHelper.getSDKConfig(ytSDKKitFrameworkWorkMode, this.a), ytSDKKitFrameworkWorkMode, YtSDKKitConfigHelper.getPipleStateNames(ytSDKKitFrameworkWorkMode), iYtSDKKitFrameworkEventListener);
        } catch (Exception e) {
            e eVar3 = e.a.a;
            StringBuilder sb3 = new StringBuilder("startCheckAuth init error: ");
            sb3.append(e.getLocalizedMessage());
            eVar3.a(2, "YouTuSdkHelper", sb3.toString());
            return -1;
        }
    }

    public final void b(final Context context) {
        j.a.a.a(new Runnable() { // from class: com.tencent.could.huiyansdk.helper.b$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(context);
            }
        });
    }

    public final YtSDKKitFramework.YtSDKKitFrameworkWorkMode b() {
        int iOrdinal = HuiYanBaseApi.a.a.b().ordinal();
        if (iOrdinal == 0) {
            return YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_ACTION_TYPE;
        }
        if (iOrdinal != 1) {
            return YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_ACTREFLECT_TYPE;
        }
        return YtSDKKitFramework.YtSDKKitFrameworkWorkMode.YT_FW_SILENT_TYPE;
    }

    public void b(String str, boolean z) {
        if (this.a == null) {
            return;
        }
        String strA = a();
        if (this.a.has(strA)) {
            JSONObject jSONObject = this.a.getJSONObject(strA);
            jSONObject.put(str, z);
            this.a.put(strA, jSONObject);
        }
    }

    public void b(String str, String str2) throws JSONException {
        if (this.a == null) {
            return;
        }
        String strA = a();
        if (this.a.has(strA)) {
            JSONObject jSONObject = this.a.getJSONObject(strA);
            jSONObject.put(str, str2);
            this.a.put(strA, jSONObject);
        }
    }

    public final String a() {
        int iOrdinal = HuiYanBaseApi.a.a.b().ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? "action+reflect_settings" : "silent_settings" : "action_settings";
    }

    public int a(String str, boolean z) throws com.tencent.could.huiyansdk.exception.a {
        int iInitAuthByAssets;
        Context contextA = HuiYanBaseApi.a.a.a();
        if (contextA == null) {
            com.tencent.could.huiyansdk.exception.a aVar = new com.tencent.could.huiyansdk.exception.a("init youtu with null context");
            aVar.a = Primes.SMALL_FACTOR_LIMIT;
            throw aVar;
        }
        if (z) {
            iInitAuthByAssets = YTCommonInterface.initAuthByString(str, "");
        } else {
            iInitAuthByAssets = YTCommonInterface.initAuthByAssets(str, "");
        }
        if (iInitAuthByAssets == 0) {
            b(contextA);
            return iInitAuthByAssets;
        }
        StringBuilder sb = new StringBuilder("init youtu init auth return code : ");
        sb.append(iInitAuthByAssets);
        throw new com.tencent.could.huiyansdk.exception.a(Primes.SMALL_FACTOR_LIMIT, sb.toString());
    }

    public static void a(String str, String str2) {
        e eVar = e.a.a;
        StringBuilder sb = new StringBuilder("YT_TAG: ");
        sb.append(str);
        sb.append(", Msg: ");
        sb.append(str2);
        eVar.a(1, "YouTuSdkHelper", sb.toString());
    }

    public void a(Context context) {
        try {
            this.a = new JSONObject(FileUtils.readAssetFile(context, "configs/TxyHyYtSDKSettings.json").toString()).getJSONObject("sdk_settings");
            Context contextA = HuiYanBaseApi.a.a.a();
            if (contextA != null) {
                try {
                    String canonicalPath = contextA.getCacheDir().getCanonicalPath();
                    StringBuilder sb = new StringBuilder();
                    sb.append(canonicalPath);
                    sb.append(File.separator);
                    sb.append("temp.mp4");
                    b("video_path", sb.toString());
                } catch (IOException unused) {
                    e.a.a.a(2, "YouTuSdkHelper", "failed to get cache path.");
                }
            }
            HuiYanBaseCallBack huiYanBaseCallBack = HuiYanBaseApi.a.a.b;
            if (huiYanBaseCallBack != null) {
                huiYanBaseCallBack.b();
            }
        } catch (JSONException unused2) {
            e.a.a.a(2, "YouTuSdkHelper", "init youtu sdk config error!");
        }
    }

    public void a(String str, float f) throws JSONException {
        if (this.a == null) {
            return;
        }
        String strA = a();
        if (this.a.has(strA)) {
            JSONObject jSONObject = this.a.getJSONObject(strA);
            jSONObject.put(str, f);
            this.a.put(strA, jSONObject);
        }
    }

    public void a(String str, long j) throws JSONException {
        if (this.a == null) {
            return;
        }
        String strA = a();
        if (this.a.has(strA)) {
            JSONObject jSONObject = this.a.getJSONObject(strA);
            jSONObject.put(str, j);
            this.a.put(strA, jSONObject);
        }
    }

    public void a(String str, int[] iArr) throws JSONException {
        if (this.a == null) {
            return;
        }
        String strA = a();
        if (!this.a.has(strA) || iArr.length <= 0) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (int i : iArr) {
            jSONArray.put(i);
        }
        JSONObject jSONObject = this.a.getJSONObject(strA);
        jSONObject.put(str, jSONArray);
        this.a.put(strA, jSONObject);
    }

    public final void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.has("event_id") ? jSONObject.getString("event_id") : "";
            if ("".equals(string)) {
                e.a.a.a(2, "YouTuSdkHelper", "get a empty action");
                return;
            }
            HuiYanBaseApi.a.a.a(string, jSONObject.has("Done") ? jSONObject.getInt("Done") : 1, jSONObject.has("value") ? jSONObject.getLong("value") : 0L, jSONObject.has("info") ? jSONObject.getString("info") : "");
        } catch (NullPointerException | JSONException e) {
            e eVar = e.a.a;
            StringBuilder sb = new StringBuilder("decodeOperateInfo error: ");
            sb.append(e.getLocalizedMessage());
            eVar.a(2, "YouTuSdkHelper", sb.toString());
            e.printStackTrace();
        }
    }
}
