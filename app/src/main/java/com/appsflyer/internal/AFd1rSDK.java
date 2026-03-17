package com.appsflyer.internal;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.appsflyer.AFLogger;
import io.ktor.util.date.GMTDateParser;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class AFd1rSDK extends HashMap<String, Object> {
    private static int $10 = 0;
    private static int $11 = 1;
    private static char[] AFInAppEventParameterName = null;
    private static int AFInAppEventType = 0;
    private static char[] AFLogger = null;
    private static int d = 1;
    private static int e;
    private static long registerClient;
    private static boolean unregisterClient;
    private static boolean values;
    private final Map<String, Object> AFKeystoreWrapper;
    private final Context valueOf;

    public AFd1rSDK(Map<String, Object> map, Context context) {
        this.AFKeystoreWrapper = map;
        this.valueOf = context;
        put(valueOf(), AFInAppEventType());
    }

    private static StringBuilder AFInAppEventParameterName(String... strArr) throws Exception {
        int i;
        ArrayList arrayList = new ArrayList();
        int length = strArr.length;
        for (int i2 = 0; i2 < 3; i2++) {
            arrayList.add(Integer.valueOf(strArr[i2].length()));
        }
        Collections.sort(arrayList);
        int iIntValue = ((Integer) arrayList.get(0)).intValue();
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        while (i3 < iIntValue) {
            int i4 = e + 51;
            d = i4 % 128;
            Integer numValueOf = null;
            if (i4 % 2 == 0) {
                int length2 = strArr.length;
                i = 1;
            } else {
                int length3 = strArr.length;
                i = 0;
            }
            while (i < 3) {
                int iCharAt = strArr[i].charAt(i3);
                if (numValueOf != null) {
                    iCharAt ^= numValueOf.intValue();
                } else {
                    e = (d + 15) % 128;
                }
                numValueOf = Integer.valueOf(iCharAt);
                i++;
            }
            sb.append(Integer.toHexString(numValueOf.intValue()));
            i3++;
            e = (d + 45) % 128;
        }
        return sb;
    }

    private String valueOf() throws UnsupportedEncodingException {
        d = (e + 109) % 128;
        try {
            String string = Integer.toString(Build.VERSION.SDK_INT);
            Map<String, Object> map = this.AFKeystoreWrapper;
            Object[] objArr = new Object[1];
            a(null, null, "\u0089\u0086\u0081\u0084\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0081", 126 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), objArr);
            String string2 = map.get(((String) objArr[0]).intern()).toString();
            Map<String, Object> map2 = this.AFKeystoreWrapper;
            Object[] objArr2 = new Object[1];
            a(null, null, "\u008d\u008c\u0081\u008b\u008a", 127 - Color.green(0), objArr2);
            String string3 = map2.get(((String) objArr2[0]).intern()).toString();
            if (string3 == null) {
                Object[] objArr3 = new Object[1];
                b(Color.rgb(0, 0, 0) + 16777216, (char) (((Process.getThreadPriority(0) + 20) >> 6) + 52199), 9 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr3);
                string3 = ((String) objArr3[0]).intern();
            }
            StringBuilder sb = new StringBuilder(string2);
            sb.reverse();
            StringBuilder sbAFInAppEventParameterName = AFInAppEventParameterName(string, string3, sb.toString());
            int length = sbAFInAppEventParameterName.length();
            if (length > 4) {
                sbAFInAppEventParameterName.delete(4, length);
                d = (e + 19) % 128;
            } else {
                while (length < 4) {
                    int i = d + 75;
                    e = i % 128;
                    if (i % 2 != 0) {
                        length += 103;
                        sbAFInAppEventParameterName.append(GMTDateParser.MONTH);
                    } else {
                        length++;
                        sbAFInAppEventParameterName.append('1');
                    }
                }
            }
            Object[] objArr4 = new Object[1];
            a(null, null, "\u0082\u0087\u008e", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 127, objArr4);
            sbAFInAppEventParameterName.insert(0, ((String) objArr4[0]).intern());
            String string4 = sbAFInAppEventParameterName.toString();
            int i2 = e + 87;
            d = i2 % 128;
            if (i2 % 2 != 0) {
                return string4;
            }
            throw new ArithmeticException();
        } catch (Exception e2) {
            Object[] objArr5 = new Object[1];
            a(null, null, "\u0097\u0084\u0085\u0096\u008f\u0094\u0087\u008e\u008f\u0082\u0087\u008e\u008f\u0090\u008c\u0085\u0084\u0081\u008b\u0087\u008c\u0087\u0090\u008f\u008d\u0087\u0095\u0085\u0081\u0082\u008f\u0094\u0087\u0093\u0092\u0091\u0084\u0087\u0090\u008f", 127 - (Process.myPid() >> 22), objArr5);
            AFLogger.afErrorLogForExcManagerOnly(((String) objArr5[0]).intern(), e2);
            StringBuilder sb2 = new StringBuilder();
            Object[] objArr6 = new Object[1];
            b(View.MeasureSpec.makeMeasureSpec(0, 0) + 8, (char) (48454 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), 42 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr6);
            sb2.append(((String) objArr6[0]).intern());
            sb2.append(e2);
            AFLogger.afRDLog(sb2.toString());
            Object[] objArr7 = new Object[1];
            b(51 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 35189), 7 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr7);
            return ((String) objArr7[0]).intern();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String AFInAppEventType() throws java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instruction units count: 845
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1rSDK.AFInAppEventType():java.lang.String");
    }

    public static final class AFa1uSDK {
        static byte[] AFInAppEventParameterName(String str) throws Exception {
            return str.getBytes(Charset.defaultCharset());
        }

        static byte[] AFKeystoreWrapper(byte[] bArr) throws Exception {
            for (int i = 0; i < bArr.length; i++) {
                bArr[i] = (byte) (bArr[i] ^ ((i % 2) + 42));
            }
            return bArr;
        }
    }

    private static void a(String str, int[] iArr, String str2, int i, Object[] objArr) throws UnsupportedEncodingException {
        Object obj = str2;
        if (str2 != null) {
            byte[] bytes = str2.getBytes("ISO-8859-1");
            $10 = ($11 + 49) % 128;
            obj = bytes;
        }
        byte[] bArr = (byte[]) obj;
        Object charArray = str;
        if (str != null) {
            $10 = ($11 + 125) % 128;
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        AFj1tSDK aFj1tSDK = new AFj1tSDK();
        char[] cArr2 = AFInAppEventParameterName;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            for (int i2 = 0; i2 < length; i2++) {
                cArr3[i2] = (char) (((long) cArr2[i2]) ^ 3877031323849928349L);
            }
            cArr2 = cArr3;
        }
        int i3 = (int) (3877031323849928349L ^ ((long) AFInAppEventType));
        if (unregisterClient) {
            aFj1tSDK.AFInAppEventParameterName = bArr.length;
            char[] cArr4 = new char[aFj1tSDK.AFInAppEventParameterName];
            aFj1tSDK.values = 0;
            while (aFj1tSDK.values < aFj1tSDK.AFInAppEventParameterName) {
                $11 = ($10 + 67) % 128;
                cArr4[aFj1tSDK.values] = (char) (cArr2[bArr[(aFj1tSDK.AFInAppEventParameterName - 1) - aFj1tSDK.values] + i] - i3);
                aFj1tSDK.values++;
            }
            objArr[0] = new String(cArr4);
            return;
        }
        if (values) {
            aFj1tSDK.AFInAppEventParameterName = cArr.length;
            char[] cArr5 = new char[aFj1tSDK.AFInAppEventParameterName];
            aFj1tSDK.values = 0;
            while (aFj1tSDK.values < aFj1tSDK.AFInAppEventParameterName) {
                cArr5[aFj1tSDK.values] = (char) (cArr2[cArr[(aFj1tSDK.AFInAppEventParameterName - 1) - aFj1tSDK.values] - i] - i3);
                aFj1tSDK.values++;
            }
            objArr[0] = new String(cArr5);
            return;
        }
        aFj1tSDK.AFInAppEventParameterName = iArr.length;
        char[] cArr6 = new char[aFj1tSDK.AFInAppEventParameterName];
        aFj1tSDK.values = 0;
        while (aFj1tSDK.values < aFj1tSDK.AFInAppEventParameterName) {
            cArr6[aFj1tSDK.values] = (char) (cArr2[iArr[(aFj1tSDK.AFInAppEventParameterName - 1) - aFj1tSDK.values] - i] - i3);
            aFj1tSDK.values++;
        }
        objArr[0] = new String(cArr6);
    }

    private static void b(int i, char c, int i2, Object[] objArr) {
        int i3;
        AFj1ySDK aFj1ySDK = new AFj1ySDK();
        long[] jArr = new long[i2];
        aFj1ySDK.AFInAppEventType = 0;
        while (aFj1ySDK.AFInAppEventType < i2) {
            $10 = ($11 + 87) % 128;
            jArr[aFj1ySDK.AFInAppEventType] = (((long) ((char) (((long) AFLogger[aFj1ySDK.AFInAppEventType + i]) ^ (-9134379774296601976L)))) ^ (((long) aFj1ySDK.AFInAppEventType) * ((-9134379774296601976L) ^ registerClient))) ^ ((long) c);
            aFj1ySDK.AFInAppEventType++;
        }
        char[] cArr = new char[i2];
        aFj1ySDK.AFInAppEventType = 0;
        while (aFj1ySDK.AFInAppEventType < i2) {
            int i4 = $10 + 29;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                cArr[aFj1ySDK.AFInAppEventType] = (char) jArr[aFj1ySDK.AFInAppEventType];
                i3 = aFj1ySDK.AFInAppEventType >> 1;
            } else {
                cArr[aFj1ySDK.AFInAppEventType] = (char) jArr[aFj1ySDK.AFInAppEventType];
                i3 = aFj1ySDK.AFInAppEventType + 1;
            }
            aFj1ySDK.AFInAppEventType = i3;
        }
        objArr[0] = new String(cArr);
    }

    static void AFKeystoreWrapper() {
        values = true;
        unregisterClient = true;
        AFInAppEventType = -1725747629;
        AFInAppEventParameterName = new char[]{12210, 12201, 12208, 12255, 12202, 12198, 12206, 12252, 12195, 12205, 12253, 12193, 12207, 12196, 11891, 12200, 12217, 12189, 12164, 12250, 12199, 12248, 12203, 11878, 12204, 11873, 11877, 11875, 12190, 12191, 12186, 11874, 12187, 12192, 12173, 12178, 12223, 12174, 12221, 12218, 12172, 12171, 12161, 12168, 12175, 12254, 12251, 12185, 11881};
        AFLogger = new char[]{289, 59843, 53494, 48004, 41649, 36161, 29811, 24350, 30632, 40780, 42593, 52491, 54311, 64453, 700, 10652, 12467, 22619, 28533, 30333, 40203, 42045, 52173, 53997, 63897, 253, 10323, 16242, 17940, 28017, 29735, 39886, 41727, 51653, 53431, 63574, 3950, 5649, 15732, 17622, 27606, 29422, 39309, 41143, 51286, 57192, 58899, 3381, 5260, 15285, 17303, 43898, 37468, 63852, 57417, 53162, 13975, 51950, 8706, 6972, 28754, 26992, 18091, 49083, 38088, 36350, 58640, 53822, 51981, 8269, 6523, 30343, 14480, 53355, 59729, 33341, 39684, 46335, 52269, 9420, 7672, 30389, 28660, 16499, 47481, 37395, 35623, 58324, 54452, 52717, 9871, 8100, 28748, 26978, 16926, 47993, 37851, 34038, 64920, 54960, 53178, 8270, 6518, 29192, 27434, 17372, 46270, 44438, 34485, 65361, 53258, 51583, 8717, 6959, 29651, 25824, 51950, 8714, 6951, 28749, 26977, 18051, 49146, 38106, 36341, 58653, 53811, 52027, 8269, 6523, 30347, 28587, 17631, 48571, 38165, 33332, 64338, 53303, 51580, 9868, 8108, 29910, 28131, 17753, 45611, 43862, 32870, 63901, 54984, 53166, 9430, 7650, 29953, 25143, 23374, 45172, 43423, 34493, 65420, 54409, 62653, 51950, 8795, 6975, 28689, 26997, 18134, 49066, 38028, 36320, 58689, 53860, 52010, 8260, 6523, 30339, 28584};
        registerClient = -765665765713567125L;
    }

    static {
        AFKeystoreWrapper();
        AudioTrack.getMinVolume();
        TypedValue.complexToFraction(0, 0.0f, 0.0f);
        TextUtils.getCapsMode("", 0, 0);
        Process.getGidForName("");
        ExpandableListView.getPackedPositionForGroup(0);
        KeyEvent.getDeadChar(0, 0);
        TextUtils.indexOf((CharSequence) "", '0');
        ExpandableListView.getPackedPositionChild(0L);
        TypedValue.complexToFloat(0);
        Gravity.getAbsoluteGravity(0, 0);
        ImageFormat.getBitsPerPixel(0);
        Color.argb(0, 0, 0, 0);
        ViewConfiguration.getPressedStateDuration();
        d = (e + 97) % 128;
    }
}
