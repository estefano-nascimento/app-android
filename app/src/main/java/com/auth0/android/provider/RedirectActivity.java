package com.auth0.android.provider;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import br.com.rico.mobile.R;
import com.google.common.base.Ascii;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import kotlin.Metadata;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda1;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/auth0/android/provider/RedirectActivity;", "Landroid/app/Activity;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class RedirectActivity extends Activity {
    private static final byte[] $$c = {90, -72, 38, -96};
    private static final int $$d = 221;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {48, 116, 125, 49, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 110;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private static char ColorUtils = 41626;
    private static char FlutterError = 48553;
    private static char ColorUtilsCompanion = 56865;
    private static char IsEnabledMessage = 6291;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r5, byte r6, short r7) {
        /*
            int r6 = r6 * 3
            int r6 = r6 + 107
            int r5 = r5 * 4
            int r0 = 1 - r5
            byte[] r1 = com.auth0.android.provider.RedirectActivity.$$c
            int r7 = r7 * 4
            int r7 = 4 - r7
            byte[] r0 = new byte[r0]
            r2 = 0
            int r5 = 0 - r5
            if (r1 != 0) goto L18
            r3 = r7
            r4 = r2
            goto L28
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L26:
            r3 = r1[r7]
        L28:
            int r7 = r7 + 1
            int r3 = -r3
            int r6 = r6 + r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.auth0.android.provider.RedirectActivity.$$e(byte, byte, short):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r6 = 73 - r6
            int r8 = r8 * 3
            int r8 = 37 - r8
            int r7 = 25 - r7
            byte[] r0 = com.auth0.android.provider.RedirectActivity.$$a
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r7
            r6 = r8
            r3 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L25:
            r4 = r0[r8]
            r5 = r8
            r8 = r6
            r6 = r5
        L2a:
            int r4 = -r4
            int r8 = r8 + r4
            int r6 = r6 + 1
            r5 = r8
            r8 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.auth0.android.provider.RedirectActivity.a(byte, int, byte, java.lang.Object[]):void");
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2;
        int i3 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1 wakelockPlusApiCompanionExternalSyntheticLambda1 = new WakelockPlusApiCompanionExternalSyntheticLambda1();
        char[] cArr2 = new char[cArr.length];
        int i4 = 0;
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = 0;
        char[] cArr3 = new char[2];
        while (wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion < cArr.length) {
            cArr3[i4] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
            cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1];
            int i5 = 58224;
            int i6 = i4;
            while (i6 < 16) {
                int i7 = $10 + 109;
                $11 = i7 % 128;
                int i8 = i7 % i2;
                char c = cArr3[1];
                char c2 = cArr3[i4];
                int i9 = (c2 + i5) ^ ((c2 << 4) + ((char) (((long) ColorUtilsCompanion) ^ 4302155562274205189L)));
                int i10 = c2 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(IsEnabledMessage);
                    objArr2[i2] = Integer.valueOf(i10);
                    objArr2[1] = Integer.valueOf(i9);
                    objArr2[i4] = Integer.valueOf(c);
                    Object objColorUtils = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils == null) {
                        char cAxisFromString = (char) (MotionEvent.axisFromString("") + 1);
                        int longPressTimeout = 907 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        int mirror = AndroidCharacter.getMirror('0') - 11;
                        byte b = (byte) i4;
                        byte b2 = b;
                        String str$$e = $$e(b, b2, b2);
                        Class[] clsArr = new Class[4];
                        clsArr[i4] = Integer.TYPE;
                        clsArr[1] = Integer.TYPE;
                        clsArr[2] = Integer.TYPE;
                        clsArr[3] = Integer.TYPE;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, longPressTimeout, mirror, 418503545, false, str$$e, clsArr);
                    }
                    char cCharValue = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    cArr3[1] = cCharValue;
                    char[] cArr4 = cArr3;
                    Object[] objArr3 = {Integer.valueOf(cArr3[i4]), Integer.valueOf((cCharValue + i5) ^ ((cCharValue << 4) + ((char) (((long) ColorUtils) ^ 4302155562274205189L)))), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(FlutterError)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (Color.rgb(0, 0, 0) + 16777216), 906 - MotionEvent.axisFromString(""), TextUtils.lastIndexOf("", '0', 0, 0) + 38, 418503545, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[0] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i5 -= 40503;
                    i6++;
                    cArr3 = cArr4;
                    i2 = 2;
                    i4 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            char[] cArr5 = cArr3;
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion] = cArr5[0];
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1] = cArr5[1];
            Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda1, wakelockPlusApiCompanionExternalSyntheticLambda1};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(2009783849);
            if (objColorUtils3 == null) {
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ('0' - AndroidCharacter.getMirror('0')), View.getDefaultSize(0, 0) + 47, 27 - View.getDefaultSize(0, 0), -1938209811, false, "l", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
            cArr3 = cArr5;
            i2 = 2;
            i4 = 0;
        }
        String str = new String(cArr2, 0, i);
        int i11 = $10 + 101;
        $11 = i11 % 128;
        int i12 = i11 % 2;
        objArr[0] = str;
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle p0) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.onCreate(p0);
        Intent intent = new Intent(this, (Class<?>) AuthenticationActivity.class);
        intent.addFlags(603979776);
        if (getIntent() != null) {
            intent.setData(getIntent().getData());
        }
        startActivity(intent);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
            int iAlpha = Color.alpha(0) + 872;
            int iAxisFromString = 34 - MotionEvent.axisFromString("");
            byte b = $$a[15];
            Object[] objArr2 = new Object[1];
            a(b, b, r2[34], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, iAlpha, iAxisFromString, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 21, new char[]{64603, 31351, 33660, 21069, 33220, 19524, 35034, 29748, 10738, 20606, 14685, 7789, 55562, 1457, 44686, 14758, 63915, 44763, 56985, 4886, 46145, 40192}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.reminder_on_text).substring(1, 3).codePointAt(0) - 86, new char[]{59222, 43811, 707, 18113, 18671, 53987, 27280, 47095, 26369, 9528, 15447, 36353, 57481, 23414, 43396, 43054}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
            int scrollBarFadeDuration = 872 - (ViewConfiguration.getScrollBarFadeDuration() >> 16);
            int maxKeyCode = 35 - (KeyEvent.getMaxKeyCode() >> 16);
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr[18], bArr[23], bArr[29], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, scrollBarFadeDuration, maxKeyCode, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i2 = IsEnabledMessageCompanion + 25;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cIndexOf = (char) TextUtils.indexOf("", "");
                int scrollBarSize = 872 - (ViewConfiguration.getScrollBarSize() >> 8);
                int jumpTapTimeout = 35 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[11], bArr2[7], bArr2[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, scrollBarSize, jumpTapTimeout, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iNextInt = new Random().nextInt(131435451);
            int i6 = ~iNextInt;
            int i7 = (-350497548) + (((~(1066880260 | i6)) | 88710272) * (-328)) + ((iNextInt | 88710272) * 164) + (((~(iNextInt | (-1066880261))) | 83954688 | (~(i6 | 1071635844))) * 164) + 1530098952;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 2, new char[]{31079, 41050, 64389, 14840, 63083, 42686, 64603, 31351, 54737, 40978, 6686, 27918, 23059, 48572, 57986, 49802}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(16) - 92, new char[]{2616, 26105, 27665, 13286, 36520, 55140, 54547, 13748, 42730, 54034, 11421, 20111, 26276, 1040, 53626, 32558}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {679849036};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.getOffsetBefore("", 0), 1188 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 33 - Color.argb(0, 0, 0, 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1530098952, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char packedPositionGroup2 = (char) ExpandableListView.getPackedPositionGroup(0L);
                    int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 872;
                    int maximumDrawingCacheSize = 35 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[11], bArr3[7], bArr3[15], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup2, tapTimeout, maximumDrawingCacheSize, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), Color.alpha(0) + 1090, 52 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cRgb = (char) (Color.rgb(0, 0, 0) + 16777216);
                    int iMyPid = (Process.myPid() >> 22) + 872;
                    int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 36;
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[11], bArr4[7], bArr4[15], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cRgb, iMyPid, bitsPerPixel, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, new char[]{64603, 31351, 33660, 21069, 33220, 19524, 35034, 29748, 10738, 20606, 14685, 7789, 55562, 1457, 44686, 14758, 63915, 44763, 56985, 4886, 46145, 40192}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((ViewConfiguration.getEdgeSlop() >> 16) + 15, new char[]{59222, 43811, 707, 18113, 18671, 53987, 27280, 47095, 26369, 9528, 15447, 36353, 57481, 23414, 43396, 43054}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cAlpha = (char) Color.alpha(0);
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 873;
                        int iLastIndexOf = 34 - TextUtils.lastIndexOf("", '0', 0);
                        byte[] bArr5 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr5[18], bArr5[23], bArr5[29], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, packedPositionChild, iLastIndexOf, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char c = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int deadChar = 872 - KeyEvent.getDeadChar(0, 0);
                        int iIndexOf = 35 - TextUtils.indexOf("", "");
                        byte b2 = $$a[15];
                        Object[] objArr17 = new Object[1];
                        a(b2, b2, r5[34], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c, deadChar, iIndexOf, 573025130, false, (String) objArr17[0], null);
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
        int i10 = ((int[]) objArr[3])[0];
        int i11 = ((int[]) objArr[2])[0];
        if (i11 != i10) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i11));
        }
        int i12 = IsEnabledMessageCompanion + 109;
        ToggleMessage = i12 % 128;
        int i13 = i12 % 2;
        Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i14 = ((int[]) objArr[0])[0];
        int i15 = ((int[]) objArr[2])[0];
        int i16 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int i17 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1798103355;
        int i18 = ~i17;
        int i19 = i14 + 985448300 + (((~((-524338100) | i18)) | (-631252434) | (~(524338099 | i17))) * (-564)) + ((~(i17 | (-547365953))) * 1128) + (((~((-631252434) | i18)) | (-1071704052)) * 564);
        int i20 = (i19 << 13) ^ i19;
        int i21 = i20 ^ (i20 >>> 17);
        ((int[]) objArr18[0])[0] = i21 ^ (i21 << 5);
        int i22 = ToggleMessage + 27;
        IsEnabledMessageCompanion = i22 % 128;
        int i23 = i22 % 2;
        finish();
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cArgb = (char) Color.argb(0, 0, 0, 0);
            int iIndexOf = 872 - TextUtils.indexOf("", "", 0, 0);
            int fadingEdgeLength = 35 - (ViewConfiguration.getFadingEdgeLength() >> 16);
            byte b = $$a[15];
            Object[] objArr2 = new Object[1];
            a(b, b, r1[34], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cArgb, iIndexOf, fadingEdgeLength, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_input_invalid_year_range).substring(11, 12).length() + 21, new char[]{64603, 31351, 33660, 21069, 33220, 19524, 35034, 29748, 10738, 20606, 14685, 7789, 55562, 1457, 44686, 14758, 63915, 44763, 56985, 4886, 46145, 40192}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, new char[]{59222, 43811, 707, 18113, 18671, 53987, 27280, 47095, 26369, 9528, 15447, 36353, 57481, 23414, 43396, 43054}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            int i2 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 872;
            int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 35;
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr[18], bArr[23], bArr[29], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), i2, tapTimeout, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i3 = IsEnabledMessageCompanion + 31;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cAlpha = (char) Color.alpha(0);
                int i5 = 873 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                int doubleTapTimeout = 35 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[11], bArr2[7], bArr2[15], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, i5, doubleTapTimeout, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            Object[] objArr8 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i8 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 1861353594;
            int i9 = (((-1717340310) + (((~((~i8) | 62838910)) | (-1136580991)) * 529)) + (((~(i8 | 62838910)) | (-1092751623)) * 529)) - 299687130;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr8[0])[0] = i11 ^ (i11 << 5);
            objArr = objArr8;
            c = 2;
        } else {
            Object[] objArr9 = new Object[1];
            b((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 15, new char[]{31079, 41050, 64389, 14840, 63083, 42686, 64603, 31351, 54737, 40978, 6686, 27918, 23059, 48572, 57986, 49802}, objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, new char[]{2616, 26105, 27665, 13286, 36520, 55140, 54547, 13748, 42730, 54034, 11421, 20111, 26276, 1040, 53626, 32558}, objArr10);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr11 = {-481473662};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), (Process.myPid() >> 22) + 1188, TextUtils.indexOf("", "", 0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr12 = {Integer.valueOf(iIntValue), 0, -299687130, ((Constructor) objColorUtils4).newInstance(objArr11), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char tapTimeout2 = (char) (ViewConfiguration.getTapTimeout() >> 16);
                    int iResolveSizeAndState = 872 - View.resolveSizeAndState(0, 0, 0);
                    int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr3[11], bArr3[7], bArr3[15], objArr13);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(tapTimeout2, iResolveSizeAndState, iKeyCodeFromString, -905420359, false, (String) objArr13[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getTapTimeout() >> 16), Color.rgb(0, 0, 0) + 16778306, 51 - ((byte) KeyEvent.getModifierMetaStateMask())), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr12);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                    int iAlpha = Color.alpha(0) + 872;
                    int gidForName = 34 - Process.getGidForName("");
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[11], bArr4[7], bArr4[15], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, iAlpha, gidForName, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr15 = new Object[1];
                    b(22 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), new char[]{64603, 31351, 33660, 21069, 33220, 19524, 35034, 29748, 10738, 20606, 14685, 7789, 55562, 1457, 44686, 14758, 63915, 44763, 56985, 4886, 46145, 40192}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, new char[]{59222, 43811, 707, 18113, 18671, 53987, 27280, 47095, 26369, 9528, 15447, 36353, 57481, 23414, 43396, 43054}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cIndexOf = (char) TextUtils.indexOf("", "", 0, 0);
                        int iNormalizeMetaState = KeyEvent.normalizeMetaState(0) + 872;
                        int mirror = AndroidCharacter.getMirror('0') - '\r';
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr5[18], bArr5[23], bArr5[29], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iNormalizeMetaState, mirror, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cIndexOf2 = (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1);
                        int packedPositionChild = 871 - ExpandableListView.getPackedPositionChild(0L);
                        int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 36;
                        byte b2 = $$a[15];
                        Object[] objArr18 = new Object[1];
                        a(b2, b2, r4[34], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, packedPositionChild, iLastIndexOf, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i12 = ToggleMessage + 67;
                    IsEnabledMessageCompanion = i12 % 128;
                    c = 2;
                    int i13 = i12 % 2;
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
        if (((int[]) objArr[c])[0] != ((int[]) objArr[3])[0]) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 == null) {
                throw null;
            }
            int i14 = IsEnabledMessageCompanion + 101;
            ToggleMessage = i14 % 128;
            for (int i15 = i14 % 2 != 0 ? 0 : 1; i15 < strArr2.length; i15++) {
                arrayList.add(strArr2[i15]);
            }
            throw null;
        }
        Object[] objArr19 = new Object[4];
        objArr19[0] = new int[1];
        objArr19[c] = new int[]{i};
        objArr19[3] = new int[]{i};
        int i16 = ((int[]) objArr[0])[0];
        int i17 = ((int[]) objArr[c])[0];
        int i18 = ((int[]) objArr[3])[0];
        objArr19[1] = (String[]) objArr[1];
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        int i19 = ~iFreeMemory;
        int i20 = (-2033728364) + (((~((-131602) | i19)) | (~(1074431539 | iFreeMemory))) * 520);
        int i21 = ~((-1074431540) | i19);
        int i22 = ~(iFreeMemory | 81158993);
        int i23 = i16 + i20 + ((i21 | i22) * (-1040)) + ((i22 | (~(i19 | (-81158994))) | 1074299938) * 520);
        int i24 = (i23 << 13) ^ i23;
        int i25 = i24 ^ (i24 >>> 17);
        ((int[]) objArr19[0])[0] = i25 ^ (i25 << 5);
    }

    @Override // android.app.Activity
    protected final void onPause() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        int i4 = ToggleMessage + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.app.Activity
    protected final void onResume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        int i4 = ToggleMessage + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.app.Activity
    public final void onStart() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ToggleMessage + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
