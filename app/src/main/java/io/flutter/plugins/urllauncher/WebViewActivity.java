package io.flutter.plugins.urllauncher;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Message;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import o.ICustomTabsCallback;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanioncodec2;

/* JADX INFO: loaded from: classes10.dex */
public class WebViewActivity extends Activity {
    public static final String ACTION_CLOSE = "close action";
    static final String ENABLE_DOM_EXTRA = "enableDomStorage";
    static final String ENABLE_JS_EXTRA = "enableJavaScript";
    static final String URL_EXTRA = "url";
    WebView webview;
    private static final byte[] $$c = {75, -15, 104, -30};
    private static final int $$d = 22;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {120, 34, 62, 126, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 99;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int[] ColorUtils = {989900640, -339071449, -1660169897, 1144686903, -1782389555, -747163152, 211081469, -1347518815, -889825290, 476725352, -284171484, 1881124113, 1895441455, -1113723655, -344862184, -1320782349, -501181459, -2039984231};
    private final BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: io.flutter.plugins.urllauncher.WebViewActivity.1
        private static final byte[] $$c = {Ascii.EM, -66, 52, -56};
        private static final int $$d = 206;
        private static int $10 = 0;
        private static int $11 = 1;
        private static final byte[] $$a = {38, 54, 127, 4, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
        private static final int $$b = 128;
        private static int IsEnabledMessageCompanion = 0;
        private static int ToggleMessageCompanion = 1;
        private static char[] ColorUtils = {36940, 36955, 36929, 36959, 36954, 36932, 37019, 36958, 37054, 36948, 36945, 36928, 36952, 37038, 36953, 36942, 36934, 36957, 37055, 36935, 36947, 36930, 37029, 36933};
        private static int IsEnabledMessage = -1799253779;
        private static boolean FlutterError = true;
        private static boolean ColorUtilsCompanion = true;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$e(byte r6, byte r7, byte r8) {
            /*
                byte[] r0 = io.flutter.plugins.urllauncher.WebViewActivity.AnonymousClass1.$$c
                int r6 = r6 * 2
                int r1 = 1 - r6
                int r8 = r8 * 2
                int r8 = r8 + 4
                int r7 = r7 * 4
                int r7 = r7 + 117
                byte[] r1 = new byte[r1]
                r2 = 0
                int r6 = 0 - r6
                if (r0 != 0) goto L19
                r4 = r6
                r7 = r8
                r3 = r2
                goto L2c
            L19:
                r3 = r2
                r5 = r8
                r8 = r7
                r7 = r5
            L1d:
                byte r4 = (byte) r8
                r1[r3] = r4
                if (r3 != r6) goto L28
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L28:
                int r3 = r3 + 1
                r4 = r0[r7]
            L2c:
                int r8 = r8 + r4
                int r7 = r7 + 1
                goto L1d
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.urllauncher.WebViewActivity.AnonymousClass1.$$e(byte, byte, byte):java.lang.String");
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void a(byte r7, byte r8, byte r9, java.lang.Object[] r10) {
            /*
                int r8 = 25 - r8
                int r9 = r9 * 3
                int r9 = r9 + 67
                byte[] r0 = io.flutter.plugins.urllauncher.WebViewActivity.AnonymousClass1.$$a
                int r7 = r7 * 3
                int r7 = r7 + 4
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L15
                r3 = r9
                r5 = r2
                r9 = r7
                goto L2b
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r9
                int r5 = r3 + 1
                r1[r3] = r4
                if (r5 != r8) goto L25
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                r10[r2] = r7
                return
            L25:
                r3 = r0[r7]
                r6 = r9
                r9 = r7
                r7 = r3
                r3 = r6
            L2b:
                int r7 = -r7
                int r7 = r7 + r3
                int r9 = r9 + 1
                r3 = r5
                r6 = r9
                r9 = r7
                r7 = r6
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.urllauncher.WebViewActivity.AnonymousClass1.a(byte, byte, byte, java.lang.Object[]):void");
        }

        private static void b(int[] iArr, int i, byte[] bArr, char[] cArr, Object[] objArr) throws Throwable {
            int i2 = 2 % 2;
            WakelockPlusApiCompanioncodec2 wakelockPlusApiCompanioncodec2 = new WakelockPlusApiCompanioncodec2();
            char[] cArr2 = ColorUtils;
            long j = 0;
            if (cArr2 != null) {
                int length = cArr2.length;
                char[] cArr3 = new char[length];
                int i3 = $11 + 77;
                $10 = i3 % 128;
                int i4 = i3 % 2;
                int i5 = 0;
                while (i5 < length) {
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr2[i5])};
                        Object objColorUtils = ICustomTabsService.ColorUtils(1327456273);
                        if (objColorUtils == null) {
                            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (37382 - ExpandableListView.getPackedPositionGroup(j)), 2473 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 42 - Gravity.getAbsoluteGravity(0, 0), -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                        }
                        cArr3[i5] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                        i5++;
                        j = 0;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                }
                cArr2 = cArr3;
            }
            Object[] objArr3 = {Integer.valueOf(IsEnabledMessage)};
            Object objColorUtils2 = ICustomTabsService.ColorUtils(-753343651);
            if (objColorUtils2 == null) {
                byte b = (byte) 0;
                byte b2 = b;
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 1429), 574 - TextUtils.getOffsetAfter("", 0), (ViewConfiguration.getTapTimeout() >> 16) + 29, 682327705, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
            }
            int iIntValue = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
            if (ColorUtilsCompanion) {
                wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
                char[] cArr4 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
                while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                    cArr4[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[bArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] + i] - iIntValue);
                    Object[] objArr4 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(278207165);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (((byte) KeyEvent.getModifierMetaStateMask()) + 46849), 73 - ExpandableListView.getPackedPositionChild(0L), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 29, -349796487, false, "y", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils3).invoke(null, objArr4);
                }
                objArr[0] = new String(cArr4);
                return;
            }
            if (!FlutterError) {
                wakelockPlusApiCompanioncodec2.IsEnabledMessage = iArr.length;
                char[] cArr5 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
                while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                    cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                    wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion++;
                }
                objArr[0] = new String(cArr5);
                return;
            }
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = cArr.length;
            char[] cArr6 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[cArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                try {
                    Object[] objArr5 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(278207165);
                    if (objColorUtils4 == null) {
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (46849 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), (Process.myTid() >> 22) + 74, 30 - TextUtils.indexOf("", "", 0), -349796487, false, "y", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils4).invoke(null, objArr5);
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            }
            String str = new String(cArr6);
            int i6 = $11 + 103;
            $10 = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
            objArr[0] = str;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) throws Throwable {
            Object[] objArr;
            int i;
            char c;
            int i2 = 2 % 2;
            int i3 = ToggleMessageCompanion + 95;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String action = intent.getAction();
            Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
            if (objColorUtils == null) {
                char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                int trimmedLength = TextUtils.getTrimmedLength("") + 872;
                int i5 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 35;
                byte b = $$a[15];
                Object[] objArr2 = new Object[1];
                a(b, b, r3[18], objArr2);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(maxKeyCode, trimmedLength, i5, 573025130, false, (String) objArr2[0], null);
            }
            long j = ((Field) objColorUtils).getLong(null);
            Object[] objArr3 = new Object[1];
            b(null, 127 - KeyEvent.normalizeMetaState(0), new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr3);
            Class<?> cls = Class.forName((String) objArr3[0]);
            Object[] objArr4 = new Object[1];
            b(null, 127 - ExpandableListView.getPackedPositionType(0L), new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr4);
            long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
            Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
            if (objColorUtils2 == null) {
                char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                int iIndexOf = 872 - TextUtils.indexOf("", "");
                int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 35;
                Object[] objArr5 = new Object[1];
                a((byte) ($$a[10] + 1), r16[23], r16[15], objArr5);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, iIndexOf, edgeSlop, -1719256914, false, (String) objArr5[0], null);
            }
            if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils3 == null) {
                    char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 1);
                    int iAxisFromString = MotionEvent.axisFromString("") + 873;
                    int capsMode = TextUtils.getCapsMode("", 0, 0) + 35;
                    byte[] bArr = $$a;
                    Object[] objArr6 = new Object[1];
                    a(bArr[34], bArr[7], bArr[11], objArr6);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iAxisFromString, capsMode, 1224434860, false, (String) objArr6[0], null);
                }
                Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
                objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                int i6 = ((int[]) objArr7[2])[0];
                int i7 = ((int[]) objArr7[3])[0];
                String[] strArr = (String[]) objArr7[1];
                int iNextInt = new Random().nextInt();
                int i8 = (-1213061052) + ((~(iNextInt | 65267526)) * 216);
                int i9 = ~iNextInt;
                int i10 = i8 + (((-1075576889) | i9) * (-216)) + (((~(i9 | 65267526)) | 1090323006) * 216) + 779000727;
                int i11 = (i10 << 13) ^ i10;
                int i12 = i11 ^ (i11 >>> 17);
                ((int[]) objArr[0])[0] = i12 ^ (i12 << 5);
                c = 3;
                i = 2;
            } else {
                Object[] objArr8 = new Object[1];
                b(null, 127 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), new byte[]{-115, -116, -117, -120, -118, -119, -121, -106, -126, -127, -113, -121, -127, -107, -127, -108}, null, objArr8);
                Class<?> cls2 = Class.forName((String) objArr8[0]);
                Object[] objArr9 = new Object[1];
                b(null, View.getDefaultSize(0, 0) + 127, new byte[]{-116, -125, -123, -114, -104, -120, -127, -105, -118, -117, -122, -117, -126, -116, -125, -122}, null, objArr9);
                int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
                try {
                    Object[] objArr10 = {-1280236890};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                    if (objColorUtils4 == null) {
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1188, (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                    }
                    Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 779000727, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                    Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                    if (objColorUtils5 == null) {
                        char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                        int iMyPid = (Process.myPid() >> 22) + 872;
                        int iBlue = Color.blue(0) + 35;
                        byte[] bArr2 = $$a;
                        Object[] objArr12 = new Object[1];
                        a(bArr2[34], bArr2[7], bArr2[11], objArr12);
                        objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(deadChar, iMyPid, iBlue, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), 1090 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), 53 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), Boolean.TYPE});
                    }
                    objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                    if (objColorUtils6 == null) {
                        int scrollDefaultDelay = 872 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        int iResolveSize = View.resolveSize(0, 0) + 35;
                        byte[] bArr3 = $$a;
                        Object[] objArr13 = new Object[1];
                        a(bArr3[34], bArr3[7], bArr3[11], objArr13);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), scrollDefaultDelay, iResolveSize, 1224434860, false, (String) objArr13[0], null);
                    }
                    ((Field) objColorUtils6).set(null, objArr);
                    try {
                        Object[] objArr14 = new Object[1];
                        b(null, 127 - (ViewConfiguration.getJumpTapTimeout() >> 16), new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr14);
                        Class<?> cls3 = Class.forName((String) objArr14[0]);
                        Object[] objArr15 = new Object[1];
                        b(null, View.getDefaultSize(0, 0) + 127, new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr15);
                        long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                        Long lValueOf = Long.valueOf(jLongValue2);
                        Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                        if (objColorUtils7 == null) {
                            char c2 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                            int i13 = 871 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                            int fadingEdgeLength = 35 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                            Object[] objArr16 = new Object[1];
                            a((byte) ($$a[10] + 1), r9[23], r9[15], objArr16);
                            objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c2, i13, fadingEdgeLength, -1719256914, false, (String) objArr16[0], null);
                        }
                        ((Field) objColorUtils7).set(null, lValueOf);
                        Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                        Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                        if (objColorUtils8 == null) {
                            char cResolveSize = (char) View.resolveSize(0, 0);
                            int absoluteGravity = 872 - Gravity.getAbsoluteGravity(0, 0);
                            int packedPositionType = 35 - ExpandableListView.getPackedPositionType(0L);
                            byte b2 = $$a[15];
                            Object[] objArr17 = new Object[1];
                            a(b2, b2, r3[18], objArr17);
                            objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize, absoluteGravity, packedPositionType, 573025130, false, (String) objArr17[0], null);
                        }
                        ((Field) objColorUtils8).set(null, lValueOf2);
                        int i14 = ToggleMessageCompanion + 117;
                        IsEnabledMessageCompanion = i14 % 128;
                        i = 2;
                        int i15 = i14 % 2;
                        c = 3;
                    } catch (Exception unused) {
                        throw new RuntimeException();
                    }
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            if (((int[]) objArr[i])[0] != ((int[]) objArr[c])[0]) {
                ArrayList arrayList = new ArrayList();
                String[] strArr2 = (String[]) objArr[1];
                if (strArr2 != null) {
                    int i16 = ToggleMessageCompanion + 79;
                    IsEnabledMessageCompanion = i16 % 128;
                    int i17 = i16 % 2;
                    for (String str : strArr2) {
                        arrayList.add(str);
                    }
                }
                throw null;
            }
            int i18 = ToggleMessageCompanion + 75;
            IsEnabledMessageCompanion = i18 % 128;
            int i19 = i18 % i;
            Object[] objArr18 = new Object[4];
            objArr18[0] = new int[1];
            objArr18[i] = new int[]{i};
            objArr18[3] = new int[]{i};
            int i20 = ((int[]) objArr[0])[0];
            int i21 = ((int[]) objArr[i])[0];
            int i22 = ((int[]) objArr[3])[0];
            objArr18[1] = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i23 = ~iIdentityHashCode;
            int i24 = i20 + 845525012 + (((-672033025) | iIdentityHashCode) * (-676)) + (((~(393314372 | i23)) | 672033024) * 676) + (((~(iIdentityHashCode | 1065347396)) | (~(i23 | (-762276161))) | 90243136) * 676);
            int i25 = (i24 << 13) ^ i24;
            int i26 = i25 ^ (i25 >>> 17);
            Object obj = objArr18[0];
            ((int[]) obj)[0] = i26 ^ (i26 << 5);
            int i27 = IsEnabledMessageCompanion + 109;
            ToggleMessageCompanion = i27 % 128;
            int i28 = i27 % 2;
            int i29 = ((int[]) obj)[0];
            int i30 = ((((i29 * i29) - (~(-(1800464073 * i29)))) - 1) - (~(-(i29 * (-1552330793))))) - 1;
            int i31 = ((i30 | (-267781888)) << 1) - ((-267781888) ^ i30);
            int i32 = i31 >> 28;
            int i33 = ((i32 & (-31)) + (i32 | (-31))) / 16;
            int i34 = (i33 ^ 1) + ((i33 & 1) << 1);
            int i35 = (i31 ^ i34) + ((i34 & i31) << 1);
            int i36 = i31 >> 18;
            int i37 = ((i36 & (-32767)) + (i36 | (-32767))) / 16384;
            int i38 = -((((i37 | 1) << 1) - (i37 ^ 1)) ^ i35);
            int i39 = (i38 ^ 4) + ((i38 & 4) << 1);
            int i40 = (((i39 >> 29) - 15) / 8) + 1;
            if ("21/10/23/18/7/close action".substring(4704 / (((-(((i40 | 1) << 1) - (i40 ^ 1))) & i39) * 84)).equals(action)) {
                WebViewActivity.this.finish();
            }
        }
    };
    private final WebViewClient webViewClient = new WebViewClient() { // from class: io.flutter.plugins.urllauncher.WebViewActivity.2
        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return super.shouldOverrideUrlLoading(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            webView.loadUrl(webResourceRequest.getUrl().toString());
            return false;
        }
    };
    private final IntentFilter closeIntentFilter = new IntentFilter(ACTION_CLOSE);

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r7, short r8, int r9) {
        /*
            int r9 = r9 * 2
            int r9 = 4 - r9
            int r8 = r8 * 8
            int r8 = 111 - r8
            byte[] r0 = io.flutter.plugins.urllauncher.WebViewActivity.$$c
            int r7 = r7 * 3
            int r7 = r7 + 1
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L17
            r8 = r7
            r3 = r9
            r5 = r2
            goto L2a
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r9]
            r6 = r3
            r3 = r9
            r9 = r6
        L2a:
            int r9 = -r9
            int r8 = r8 + r9
            int r9 = r3 + 1
            r3 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.urllauncher.WebViewActivity.$$e(int, short, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 3
            int r8 = 37 - r8
            int r7 = r7 * 3
            int r7 = r7 + 67
            byte[] r0 = io.flutter.plugins.urllauncher.WebViewActivity.$$a
            int r6 = 25 - r6
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r6) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            r3 = r0[r8]
        L26:
            int r8 = r8 + 1
            int r7 = r7 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.urllauncher.WebViewActivity.a(int, short, int, java.lang.Object[]):void");
    }

    class FlutterWebChromeClient extends WebChromeClient {
        FlutterWebChromeClient() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
            WebViewClient webViewClient = new WebViewClient() { // from class: io.flutter.plugins.urllauncher.WebViewActivity.FlutterWebChromeClient.1
                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView2, WebResourceRequest webResourceRequest) {
                    WebViewActivity.this.webview.loadUrl(webResourceRequest.getUrl().toString());
                    return true;
                }

                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView2, String str) {
                    WebViewActivity.this.webview.loadUrl(str);
                    return true;
                }
            };
            WebView webView2 = new WebView(WebViewActivity.this.webview.getContext());
            webView2.setWebViewClient(webViewClient);
            ((WebView.WebViewTransport) message.obj).setWebView(webView2);
            message.sendToTarget();
            return true;
        }
    }

    private static void b(int i, int[] iArr, Object[] objArr) throws Throwable {
        int[] iArr2;
        int i2 = 2;
        int i3 = 2 % 2;
        ICustomTabsCallback iCustomTabsCallback = new ICustomTabsCallback();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = ColorUtils;
        int i4 = 503835884;
        int i5 = 1;
        int i6 = 0;
        if (iArr3 != null) {
            int length = iArr3.length;
            int[] iArr4 = new int[length];
            int i7 = 0;
            while (i7 < length) {
                int i8 = $11 + 121;
                $10 = i8 % 128;
                int i9 = i8 % i2;
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i6] = Integer.valueOf(iArr3[i7]);
                    Object objColorUtils = ICustomTabsService.ColorUtils(i4);
                    if (objColorUtils == null) {
                        byte b = (byte) i6;
                        byte b2 = (byte) (b + 1);
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), TextUtils.getOffsetAfter("", i6) + 2885, TextUtils.indexOf("", "") + 41, -441159384, false, $$e(b, b2, (byte) (b2 - 1)), new Class[]{Integer.TYPE});
                    }
                    iArr4[i7] = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                    i7++;
                    i2 = 2;
                    i4 = 503835884;
                    i6 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            iArr3 = iArr4;
        }
        int length2 = iArr3.length;
        int[] iArr5 = new int[length2];
        int[] iArr6 = ColorUtils;
        char c = '0';
        if (iArr6 != null) {
            int i10 = $11 + 121;
            $10 = i10 % 128;
            int i11 = i10 % 2;
            int length3 = iArr6.length;
            int[] iArr7 = new int[length3];
            int i12 = 0;
            while (i12 < length3) {
                try {
                    Object[] objArr3 = new Object[i5];
                    objArr3[0] = Integer.valueOf(iArr6[i12]);
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(503835884);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = (byte) (b3 + 1);
                        iArr2 = iArr6;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", ""), TextUtils.lastIndexOf("", c) + 2886, 41 - (ViewConfiguration.getKeyRepeatDelay() >> 16), -441159384, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{Integer.TYPE});
                    } else {
                        iArr2 = iArr6;
                    }
                    iArr7[i12] = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                    i12++;
                    iArr6 = iArr2;
                    c = '0';
                    i5 = 1;
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 == null) {
                        throw th2;
                    }
                    throw cause2;
                }
            }
            iArr6 = iArr7;
        }
        System.arraycopy(iArr6, 0, iArr5, 0, length2);
        iCustomTabsCallback.ColorUtilsCompanion = 0;
        int i13 = $10 + 59;
        $11 = i13 % 128;
        int i14 = i13 % 2;
        while (iCustomTabsCallback.ColorUtilsCompanion < iArr.length) {
            int i15 = $10 + 9;
            $11 = i15 % 128;
            int i16 = i15 % 2;
            cArr[0] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion] >> 16);
            cArr[1] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion];
            cArr[2] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion + 1] >> 16);
            cArr[3] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion + 1];
            iCustomTabsCallback.FlutterError = (cArr[0] << 16) + cArr[1];
            iCustomTabsCallback.IsEnabledMessageCompanion = (cArr[2] << 16) + cArr[3];
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            int i17 = 0;
            for (int i18 = 16; i17 < i18; i18 = 16) {
                iCustomTabsCallback.FlutterError ^= iArr5[i17];
                Object[] objArr4 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1963206936);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getThreadPriority(0) + 20) >> 6), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 3546, 21 - View.MeasureSpec.getSize(0), -1900563236, false, $$e(b5, b6, b6), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
                iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue;
                i17++;
            }
            int i19 = iCustomTabsCallback.FlutterError;
            iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
            iCustomTabsCallback.IsEnabledMessageCompanion = i19;
            iCustomTabsCallback.IsEnabledMessageCompanion ^= iArr5[16];
            iCustomTabsCallback.FlutterError ^= iArr5[17];
            int i20 = iCustomTabsCallback.FlutterError;
            int i21 = iCustomTabsCallback.IsEnabledMessageCompanion;
            cArr[0] = (char) (iCustomTabsCallback.FlutterError >>> 16);
            cArr[1] = (char) iCustomTabsCallback.FlutterError;
            cArr[2] = (char) (iCustomTabsCallback.IsEnabledMessageCompanion >>> 16);
            cArr[3] = (char) iCustomTabsCallback.IsEnabledMessageCompanion;
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            cArr2[iCustomTabsCallback.ColorUtilsCompanion * 2] = cArr[0];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 1] = cArr[1];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 2] = cArr[2];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 3] = cArr[3];
            Object[] objArr5 = {iCustomTabsCallback, iCustomTabsCallback};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(-1478229478);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf((CharSequence) "", '0') + 1), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 131, 23 - TextUtils.indexOf((CharSequence) "", '0'), 1549246430, false, "n", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v32, types: [boolean, int] */
    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        Map<String, String> map;
        String str;
        boolean z;
        boolean z2;
        Object[] objArr;
        Object[] objArr2;
        int i = 2 % 2;
        super.onCreate(bundle);
        WebView webView = new WebView(this);
        this.webview = webView;
        setContentView(webView);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("url");
        boolean booleanExtra = intent.getBooleanExtra(ENABLE_JS_EXTRA, false);
        boolean booleanExtra2 = intent.getBooleanExtra(ENABLE_DOM_EXTRA, false);
        Map<String, String> mapExtractHeaders = extractHeaders(intent.getBundleExtra("com.android.browser.headers"));
        WebView webView2 = this.webview;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
            int absoluteGravity = 872 - Gravity.getAbsoluteGravity(0, 0);
            int i2 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 35;
            byte[] bArr = $$a;
            Object[] objArr3 = new Object[1];
            a(bArr[15], (byte) (-bArr[18]), (byte) (-bArr[34]), objArr3);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, absoluteGravity, i2, 573025130, false, (String) objArr3[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 4, new int[]{-1957558361, 220950811, -262119408, -415008503, -1831960781, 1044871430, -134988099, -73172924, -1632195519, -181771480, -167298009, 1391483178}, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        b(15 - KeyEvent.normalizeMetaState(0), new int[]{-348292324, 651821718, -481778255, 950945905, 1047266887, -1609228424, 1478147909, -1477948521}, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c2 = (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)));
            int iAxisFromString = MotionEvent.axisFromString("") + 873;
            int iRed = Color.red(0) + 35;
            z2 = booleanExtra2;
            z = booleanExtra;
            map = mapExtractHeaders;
            str = stringExtra;
            Object[] objArr6 = new Object[1];
            a((byte) (-$$a[23]), r21[15], r21[22], objArr6);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c2, iAxisFromString, iRed, -1719256914, false, (String) objArr6[0], null);
        } else {
            map = mapExtractHeaders;
            str = stringExtra;
            z = booleanExtra;
            z2 = booleanExtra2;
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i3 = FlutterError + 109;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
                int packedPositionChild = 871 - ExpandableListView.getPackedPositionChild(0L);
                int tapTimeout2 = 35 - (ViewConfiguration.getTapTimeout() >> 16);
                byte[] bArr2 = $$a;
                Object[] objArr7 = new Object[1];
                a(bArr2[24], bArr2[8], bArr2[15], objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(tapTimeout, packedPositionChild, tapTimeout2, 1224434860, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr8[2])[0];
            int i6 = ((int[]) objArr8[3])[0];
            String[] strArr = (String[]) objArr8[1];
            int i7 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getDisplayMetrics().widthPixels;
            int i8 = 600664812 + (((~((~i7) | (-680265841))) | (~(1052764540 | i7))) * (-302)) + ((~((-680265841) | i7)) * SpaySdk.ERROR_SPAY_FMM_LOCK) + (((~(i7 | 372498700)) | 269672708) * 302) + 1379243257;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
        } else {
            Object[] objArr9 = new Object[1];
            b(KeyEvent.normalizeMetaState(0) + 16, new int[]{737170734, -1197797748, -629414760, -618168166, -1666533873, -1232869128, 1614685885, 1074463366}, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b(TextUtils.getCapsMode("", 0, 0) + 16, new int[]{-1548606965, -561123445, 366080534, -612573214, 2012816427, -1646611661, -381564735, -868492946}, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr11 = {-385374021};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) KeyEvent.keyCodeFromString(""), 1188 - TextUtils.indexOf("", "", 0), Color.red(0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, 1379243257, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cRed = (char) Color.red(0);
                    int packedPositionType = 872 - ExpandableListView.getPackedPositionType(0L);
                    int iMyTid = 35 - (Process.myTid() >> 22);
                    byte[] bArr3 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr3[24], bArr3[8], bArr3[15], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cRed, packedPositionType, iMyTid, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1089, 52 - Color.alpha(0)), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char fadingEdgeLength = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                    int capsMode = TextUtils.getCapsMode("", 0, 0) + 872;
                    int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[24], bArr4[8], bArr4[15], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(fadingEdgeLength, capsMode, jumpTapTimeout, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr15 = new Object[1];
                    b((ViewConfiguration.getLongPressTimeout() >> 16) + 22, new int[]{-1957558361, 220950811, -262119408, -415008503, -1831960781, 1044871430, -134988099, -73172924, -1632195519, -181771480, -167298009, 1391483178}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(Drawable.resolveOpacity(0, 0) + 15, new int[]{-348292324, 651821718, -481778255, 950945905, 1047266887, -1609228424, 1478147909, -1477948521}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        int i11 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 872;
                        int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 35;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-$$a[23]), r11[15], r11[22], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), i11, longPressTimeout, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        int i12 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 872;
                        int i13 = 35 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        byte[] bArr5 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr5[15], (byte) (-bArr5[18]), (byte) (-bArr5[34]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), i12, i13, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        int i14 = ((int[]) objArr[3])[0];
        int i15 = ((int[]) objArr[2])[0];
        if (i15 == i14) {
            int i16 = IsEnabledMessage + 109;
            FlutterError = i16 % 128;
            int i17 = i16 % 2;
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i18 = ((int[]) objArr[0])[0];
            int i19 = ((int[]) objArr[2])[0];
            int i20 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i21 = ~((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().mcc;
            int i22 = i18 + (-1793919772) + (((-14156083) | i21) * 184) + (((~(i21 | 1057481801)) | (-987685235)) * 184);
            int i23 = (i22 << 13) ^ i22;
            int i24 = i23 ^ (i23 >>> 17);
            ((int[]) objArr2[0])[0] = i24 ^ (i24 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr[1];
            if (strArr3 != null) {
                for (String str2 : strArr3) {
                    int i25 = FlutterError + 125;
                    IsEnabledMessage = i25 % 128;
                    int i26 = i25 % 2;
                    arrayList.add(str2);
                }
            }
            Toast.makeText((Context) null, i15 / (((i15 - 1) * i15) % 2), 0).show();
            objArr2 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i27 = ((int[]) objArr[0])[0];
            int i28 = ((int[]) objArr[2])[0];
            int i29 = ((int[]) objArr[3])[0];
            String[] strArr4 = (String[]) objArr[1];
            int i30 = i27 + ((((~((-700523941) | r2)) | 853468740) * 262) - 308679532) + (((~((~System.identityHashCode(this)) | (-700523941))) | 853468740) * 262);
            int i31 = (i30 << 13) ^ i30;
            int i32 = i31 ^ (i31 >>> 17);
            ((int[]) objArr2[0])[0] = i32 ^ (i32 << 5);
        }
        webView2.loadUrl(str, map);
        this.webview.getSettings().setJavaScriptEnabled(z);
        this.webview.getSettings().setDomStorageEnabled(z2);
        this.webview.setWebViewClient(this.webViewClient);
        WebSettings settings = this.webview.getSettings();
        int i33 = ((int[]) objArr2[0])[0];
        int i34 = i33 * i33;
        int i35 = -(1320045982 * i33);
        int i36 = ((((i34 | i35) << 1) - (i34 ^ i35)) - (~(-(i33 * 2041818230)))) - 1378040733;
        int i37 = i36 >> 19;
        int i38 = i37 ^ (-16383);
        int i39 = (((i37 & (-16383)) << 1) + i38) / 8192;
        int i40 = (((i37 | (-16383)) << 1) - i38) / 8192;
        int i41 = -(((i36 - (~((i39 & 1) + (i39 | 1)))) - 1) ^ ((i40 ^ 1) + ((i40 & 1) << 1)));
        int i42 = ((i41 | 5) << 1) - (i41 ^ 5);
        int i43 = ((i42 >> 27) - 63) / 32;
        int i44 = ((i43 | 1) << 1) - (i43 ^ 1);
        settings.setSupportMultipleWindows(5525 / (((-((i44 ^ 1) + ((i44 & 1) << 1))) & i42) * 1105));
        this.webview.setWebChromeClient(new FlutterWebChromeClient());
        ContextCompat.registerReceiver(this, this.broadcastReceiver, this.closeIntentFilter, 2);
    }

    public static Map<String, String> extractHeaders(Bundle bundle) {
        int i = 2 % 2;
        if (bundle == null) {
            int i2 = FlutterError + 25;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return Collections.emptyMap();
        }
        HashMap map = new HashMap();
        Iterator<String> it = bundle.keySet().iterator();
        int i4 = FlutterError + 87;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        while (!(!it.hasNext())) {
            int i6 = IsEnabledMessage + 93;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            String next = it.next();
            map.put(next, bundle.getString(next));
        }
        int i8 = FlutterError + 21;
        IsEnabledMessage = i8 % 128;
        if (i8 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroy();
        unregisterReceiver(this.broadcastReceiver);
        int i4 = IsEnabledMessage + 121;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        int i2 = 2 % 2;
        if (i != 4 || !this.webview.canGoBack()) {
            return super.onKeyDown(i, keyEvent);
        }
        int i3 = FlutterError + 89;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.webview.goBack();
        int i5 = FlutterError + 95;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 72 / 0;
        }
        return true;
    }

    public static Intent createIntent(Context context, String str, boolean z, boolean z2, Bundle bundle) {
        int i = 2 % 2;
        Intent intentPutExtra = new Intent(context, (Class<?>) WebViewActivity.class).putExtra("url", str).putExtra(ENABLE_JS_EXTRA, z).putExtra(ENABLE_DOM_EXTRA, z2).putExtra("com.android.browser.headers", bundle);
        int i2 = FlutterError + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return intentPutExtra;
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
            int iIndexOf = 872 - TextUtils.indexOf("", "", 0);
            int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0) + 36;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[15], (byte) (-bArr[18]), (byte) (-bArr[34]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(absoluteGravity, iIndexOf, iLastIndexOf, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_range_input_invalid_range_input).substring(7, 8).length() + 21, new int[]{-1957558361, 220950811, -262119408, -415008503, -1831960781, 1044871430, -134988099, -73172924, -1632195519, -181771480, -167298009, 1391483178}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(15 - KeyEvent.normalizeMetaState(0), new int[]{-348292324, 651821718, -481778255, 950945905, 1047266887, -1609228424, 1478147909, -1477948521}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
            int minimumFlingVelocity = 872 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
            int longPressTimeout = 35 - (ViewConfiguration.getLongPressTimeout() >> 16);
            Object[] objArr5 = new Object[1];
            a((byte) (-$$a[23]), r16[15], r16[22], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(maxKeyCode, minimumFlingVelocity, longPressTimeout, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                int iMyTid = (Process.myTid() >> 22) + 872;
                int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[24], bArr2[8], bArr2[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(modifierMetaStateMask, iMyTid, scrollBarSize, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i6 = 1158288780 + (((~((~iIdentityHashCode) | (-384667823))) | 81858694) * 446) + (((~(iIdentityHashCode | (-302809129))) | 689064016) * 446) + 85361382;
            int i7 = (i6 << 13) ^ i6;
            int i8 = i7 ^ (i7 >>> 17);
            ((int[]) objArr[0])[0] = i8 ^ (i8 << 5);
            int i9 = IsEnabledMessage + 121;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_searchview_description_submit).substring(6, 7).length() + 15, new int[]{737170734, -1197797748, -629414760, -618168166, -1666533873, -1232869128, 1614685885, 1074463366}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(15) - 89, new int[]{-1548606965, -561123445, 366080534, -612573214, 2012816427, -1646611661, -381564735, -868492946}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1366557999};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (Process.myPid() >> 22), (KeyEvent.getMaxKeyCode() >> 16) + 1188, 32 - TextUtils.lastIndexOf("", '0', 0, 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -2063877774, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char pressedStateDuration = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                    int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 872;
                    int iIndexOf2 = 35 - TextUtils.indexOf("", "", 0, 0);
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[24], bArr3[8], bArr3[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration, doubleTapTimeout, iIndexOf2, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), 1089 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), Color.green(0) + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                    int iIndexOf3 = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 873;
                    int i11 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[24], bArr4[8], bArr4[15], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c, iIndexOf3, i11, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_shift_shortcut_label).substring(0, 6).length() + 16, new int[]{-1957558361, 220950811, -262119408, -415008503, -1831960781, 1044871430, -134988099, -73172924, -1632195519, -181771480, -167298009, 1391483178}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.generic_error_no_keyguard).substring(4, 6).length() + 13, new int[]{-348292324, 651821718, -481778255, 950945905, 1047266887, -1609228424, 1478147909, -1477948521}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char size = (char) View.MeasureSpec.getSize(0);
                        int iResolveOpacity = 872 - Drawable.resolveOpacity(0, 0);
                        int size2 = View.MeasureSpec.getSize(0) + 35;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-$$a[23]), r10[15], r10[22], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(size, iResolveOpacity, size2, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c2 = (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                        int iKeyCodeFromString = 872 - KeyEvent.keyCodeFromString("");
                        int offsetAfter = 35 - TextUtils.getOffsetAfter("", 0);
                        byte[] bArr5 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr5[15], (byte) (-bArr5[18]), (byte) (-bArr5[34]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c2, iKeyCodeFromString, offsetAfter, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        if (((int[]) objArr[2])[0] != ((int[]) objArr[3])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i12 = IsEnabledMessage + 109;
                FlutterError = i12 % 128;
                int i13 = i12 % 2;
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw null;
        }
        int i14 = FlutterError + 93;
        IsEnabledMessage = i14 % 128;
        int i15 = i14 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i16 = ((int[]) objArr[0])[0];
        int i17 = ((int[]) objArr[2])[0];
        int i18 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iIdentityHashCode2 = System.identityHashCode(this);
        int i19 = ~iIdentityHashCode2;
        int i20 = i16 + (-246424956) + (((~(iIdentityHashCode2 | 967071906)) | (~((-153358499) | i19)) | (-1002232035)) * (-68)) + ((~((-35160129) | i19)) * (-68)) + (((~((-967071907) | i19)) | (-188518627)) * 68);
        int i21 = (i20 << 13) ^ i20;
        int i22 = i21 ^ (i21 >>> 17);
        ((int[]) objArr19[0])[0] = i22 ^ (i22 << 5);
    }

    @Override // android.app.Activity
    protected void onPause() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 61;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity
    protected void onResume() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
