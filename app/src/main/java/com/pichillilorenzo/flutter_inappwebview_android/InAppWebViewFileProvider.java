package com.pichillilorenzo.flutter_inappwebview_android;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.core.content.FileProvider;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import o.ICustomTabsCallbackDefault;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes10.dex */
public class InAppWebViewFileProvider extends FileProvider {
    public static final String fileProviderAuthorityExtension = "flutter_inappwebview_android.fileprovider";
    private static final byte[] $$c = {52, 62, 91, -7};
    private static final int $$d = 103;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {107, -28, -105, 108, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 237;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static long ColorUtils = 4626249980785337113L;
    private static int FlutterError = -663793523;
    private static char ColorUtilsCompanion = 8985;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r6, short r7, byte r8) {
        /*
            byte[] r0 = com.pichillilorenzo.flutter_inappwebview_android.InAppWebViewFileProvider.$$c
            int r6 = r6 * 2
            int r6 = 3 - r6
            int r8 = r8 + 65
            int r7 = r7 * 3
            int r1 = r7 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r8 = r6
            r3 = r7
            r4 = r2
            goto L2c
        L15:
            r3 = r2
        L16:
            int r6 = r6 + 1
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r4 = r0[r6]
            int r3 = r3 + 1
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r6 = r6 + r3
            r3 = r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.InAppWebViewFileProvider.$$e(int, short, byte):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, short r7, int r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r6 = r6 + 4
            int r7 = r7 * 3
            int r7 = r7 + 67
            byte[] r0 = com.pichillilorenzo.flutter_inappwebview_android.InAppWebViewFileProvider.$$a
            int r1 = r8 + 10
            byte[] r1 = new byte[r1]
            int r8 = r8 + 9
            r2 = 0
            if (r0 != 0) goto L17
            r7 = r6
            r3 = r8
            r4 = r2
            goto L2d
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L27:
            r3 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r3
            r3 = r5
        L2d:
            int r6 = -r6
            int r6 = r6 + r3
            int r7 = r7 + 1
            r3 = r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pichillilorenzo.flutter_inappwebview_android.InAppWebViewFileProvider.a(int, short, int, java.lang.Object[]):void");
    }

    private static void b(char c, char[] cArr, int i, char[] cArr2, char[] cArr3, Object[] objArr) throws Throwable {
        int i2 = 2;
        int i3 = 2 % 2;
        ICustomTabsCallbackDefault iCustomTabsCallbackDefault = new ICustomTabsCallbackDefault();
        int length = cArr2.length;
        char[] cArr4 = new char[length];
        int length2 = cArr.length;
        char[] cArr5 = new char[length2];
        System.arraycopy(cArr2, 0, cArr4, 0, length);
        System.arraycopy(cArr, 0, cArr5, 0, length2);
        cArr4[0] = (char) (cArr4[0] ^ c);
        cArr5[2] = (char) (cArr5[2] + ((char) i));
        int length3 = cArr3.length;
        char[] cArr6 = new char[length3];
        iCustomTabsCallbackDefault.FlutterError = 0;
        while (iCustomTabsCallbackDefault.FlutterError < length3) {
            int i4 = $10 + 43;
            $11 = i4 % 128;
            int i5 = i4 % i2;
            try {
                Object[] objArr2 = {iCustomTabsCallbackDefault};
                Object objColorUtils = ICustomTabsService.ColorUtils(977067508);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 806, 34 - TextUtils.lastIndexOf("", '0'), -1047576528, false, $$e(b, b2, (byte) (b2 + 2)), new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {iCustomTabsCallbackDefault};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1440359986);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (46054 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), 3120 - (Process.myTid() >> 22), 63 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), -1368802314, false, $$e(b3, b4, b4), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                Object[] objArr4 = {iCustomTabsCallbackDefault, Integer.valueOf(cArr4[iCustomTabsCallbackDefault.FlutterError % 4] * 32718), Integer.valueOf(cArr5[iIntValue])};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-2132468917);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 27400), TextUtils.getOffsetAfter("", 0) + 1247, (ViewConfiguration.getTapTimeout() >> 16) + 6, 2069268111, false, $$e(b5, b6, (byte) (b6 + 3)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr4[iIntValue2] * 32718), Integer.valueOf(cArr5[iIntValue])};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1246256507);
                if (objColorUtils4 == null) {
                    byte b7 = (byte) 0;
                    byte b8 = b7;
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 64823), ((Process.getThreadPriority(0) + 20) >> 6) + 1221, 26 - (ViewConfiguration.getTapTimeout() >> 16), -1308901185, false, $$e(b7, b8, (byte) (b8 + 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr5[iIntValue2] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                cArr4[iIntValue2] = iCustomTabsCallbackDefault.ColorUtils;
                cArr6[iCustomTabsCallbackDefault.FlutterError] = (char) (((((long) (cArr4[iIntValue2] ^ cArr3[iCustomTabsCallbackDefault.FlutterError])) ^ (ColorUtils ^ 4626249980785337113L)) ^ ((long) ((int) (((long) FlutterError) ^ 4626249980785337113L)))) ^ ((long) ((char) (((long) ColorUtilsCompanion) ^ 4626249980785337113L))));
                iCustomTabsCallbackDefault.FlutterError++;
                int i6 = $11 + 65;
                $10 = i6 % 128;
                int i7 = i6 % 2;
                i2 = 2;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr6);
    }

    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public boolean onCreate() throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
            int packedPositionType = ExpandableListView.getPackedPositionType(0L) + 872;
            int absoluteGravity = 35 - Gravity.getAbsoluteGravity(0, 0);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[15], bArr[18], bArr[23], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(mirror, packedPositionType, absoluteGravity, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((char) Color.green(0), new char[]{0, 0, 0, 0}, KeyEvent.normalizeMetaState(0), new char[]{63779, 5221, 19240, 19447}, new char[]{8318, 51098, 34790, 4440, 14121, 33977, 12749, 22670, 4749, 41061, 21350, 15209, 23592, 42480, 10245, 8246, 19796, 41256, 50223, 64666, 44716, 24811}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((char) ((Process.myPid() >> 22) + 11050), new char[]{0, 0, 0, 0}, MotionEvent.axisFromString("") + 1262589196, new char[]{2830, 16789, 10827, 43819}, new char[]{11774, 21728, 4470, 800, 62998, 53628, 13944, 47420, 14872, 41713, 25169, 11258, 35099, 18764, 11440}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cBlue = (char) Color.blue(0);
            int i2 = 872 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
            int maxKeyCode = 35 - (KeyEvent.getMaxKeyCode() >> 16);
            byte b = (byte) ($$b & 26);
            byte b2 = $$a[15];
            Object[] objArr5 = new Object[1];
            a(b, b2, b2, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cBlue, i2, maxKeyCode, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i3 = IsEnabledMessageCompanion + 85;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 872;
                int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 35;
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[34], bArr2[11], bArr2[18], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(threadPriority, fadingEdgeLength, longPressTimeout, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iNextInt = new Random().nextInt(1150564133);
            int i7 = (~((-821065031) | iNextInt)) | 284193798;
            int i8 = ((((-786662972) + (i7 * 992)) + ((i7 | (~((~iNextInt) | 871396734))) * (-496))) + ((iNextInt | 334525502) * 496)) - 1658431819;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b((char) (58417 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), new char[]{0, 0, 0, 0}, Color.alpha(0), new char[]{36503, 54346, 12665, 62948}, new char[]{4908, 7615, 22445, 49851, 46836, 55536, 40354, 39070, 13732, 48954, 41624, 12016, 39291, 21751, 38683, 30921}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((char) (Color.alpha(0) + 18096), new char[]{0, 0, 0, 0}, (-1) - TextUtils.indexOf((CharSequence) "", '0', 0), new char[]{49601, 57966, 45292, 62022}, new char[]{15473, 50035, 32299, 31888, 50493, 2545, 12029, 22758, 7572, 43496, 6562, 43142, 7008, 22873, 36690, 1638}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {303259673};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ExpandableListView.getPackedPositionGroup(0L), 1188 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 33 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1658431819, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
                    int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 872;
                    int i11 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 34;
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[34], bArr3[11], bArr3[18], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(capsMode, iNormalizeMetaState, i11, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) View.MeasureSpec.getMode(0), 1089 - Process.getGidForName(""), 52 - TextUtils.getCapsMode("", 0, 0)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char c = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 872;
                    int trimmedLength = TextUtils.getTrimmedLength("") + 35;
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[34], bArr4[11], bArr4[18], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c, iResolveOpacity, trimmedLength, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b((char) TextUtils.getTrimmedLength(""), new char[]{0, 0, 0, 0}, (-1) - Process.getGidForName(""), new char[]{63779, 5221, 19240, 19447}, new char[]{8318, 51098, 34790, 4440, 14121, 33977, 12749, 22670, 4749, 41061, 21350, 15209, 23592, 42480, 10245, 8246, 19796, 41256, 50223, 64666, 44716, 24811}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b((char) (11051 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), new char[]{0, 0, 0, 0}, 1262589195 - Color.blue(0), new char[]{2830, 16789, 10827, 43819}, new char[]{11774, 21728, 4470, 800, 62998, 53628, 13944, 47420, 14872, 41713, 25169, 11258, 35099, 18764, 11440}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char size = (char) View.MeasureSpec.getSize(0);
                        int trimmedLength2 = 872 - TextUtils.getTrimmedLength("");
                        int scrollBarFadeDuration = 35 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                        byte b3 = (byte) ($$b & 26);
                        byte b4 = $$a[15];
                        Object[] objArr17 = new Object[1];
                        a(b3, b4, b4, objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(size, trimmedLength2, scrollBarFadeDuration, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cAxisFromString = (char) (MotionEvent.axisFromString("") + 1);
                        int iGreen = 872 - Color.green(0);
                        int iIndexOf = TextUtils.indexOf("", "", 0) + 35;
                        byte[] bArr5 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr5[15], bArr5[18], bArr5[23], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, iGreen, iIndexOf, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        int i12 = ((int[]) objArr[3])[0];
        int i13 = ((int[]) objArr[2])[0];
        if (i13 != i12) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    int i14 = IsEnabledMessageCompanion + 121;
                    IsEnabledMessage = i14 % 128;
                    int i15 = i14 % 2;
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i13));
        }
        int i16 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i16 % 128;
        int i17 = i16 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i18 = ((int[]) objArr[0])[0];
        int i19 = ((int[]) objArr[2])[0];
        int i20 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int iIdentityHashCode = System.identityHashCode(this);
        int i21 = ~iIdentityHashCode;
        int i22 = i18 + 401016420 + (((~((-768368641) | i21)) | 84148224 | (~((-387221893) | i21))) * (-1136)) + (((~((-768368641) | iIdentityHashCode)) | (~((-387221893) | iIdentityHashCode)) | (~(1071442308 | i21))) * (-568)) + (((~(iIdentityHashCode | (-84148225))) | (~(i21 | 387221892)) | (~(768368640 | i21))) * 568);
        int i23 = (i22 << 13) ^ i22;
        int i24 = i23 ^ (i23 >>> 17);
        ((int[]) objArr19[0])[0] = i24 ^ (i24 << 5);
        return super.onCreate();
    }
}
