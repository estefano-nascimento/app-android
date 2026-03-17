package com.adobe.marketing.mobile.messaging;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import com.adobe.marketing.mobile.Messaging;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.adobe.marketing.mobile.util.StringUtils;
import com.google.android.gms.wallet.WalletConstants;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ICustomTabsCallbackDefault;
import o.ICustomTabsService;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes4.dex */
public class MessagingPushTrackerActivity extends Activity {
    private static final String SELF_TAG = "MessagingPushTrackerActivity";
    private static final byte[] $$c = {108, PSSSigner.TRAILER_IMPLICIT, 74, -36};
    private static final int $$d = 93;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {75, -15, 104, -30, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 228;
    private static int IsEnabledMessageCompanion = 0;
    private static int ColorUtils = 1;
    private static long FlutterError = 4626249980785337113L;
    private static int IsEnabledMessage = 1294279926;
    private static char ColorUtilsCompanion = 8985;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r7, int r8, int r9) {
        /*
            int r8 = r8 + 65
            byte[] r0 = com.adobe.marketing.mobile.messaging.MessagingPushTrackerActivity.$$c
            int r9 = r9 + 4
            int r7 = r7 * 2
            int r7 = 1 - r7
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r7
            r8 = r9
            r4 = r2
            goto L28
        L13:
            r3 = r2
        L14:
            int r9 = r9 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r9]
            r6 = r9
            r9 = r8
            r8 = r6
        L28:
            int r9 = r9 + r3
            r3 = r4
            r6 = r9
            r9 = r8
            r8 = r6
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.messaging.MessagingPushTrackerActivity.$$e(short, int, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r6 = r6 + 67
            int r7 = r7 + 4
            int r0 = 25 - r8
            byte[] r1 = com.adobe.marketing.mobile.messaging.MessagingPushTrackerActivity.$$a
            byte[] r0 = new byte[r0]
            int r8 = 24 - r8
            r2 = 0
            if (r1 != 0) goto L15
            r3 = r7
            r7 = r8
            r4 = r2
            goto L2e
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r7 = r7 + 1
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L25:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r6 = -r6
            int r6 = r6 + r7
            r7 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.messaging.MessagingPushTrackerActivity.a(short, short, short, java.lang.Object[]):void");
    }

    private static void b(char c, char[] cArr, int i, char[] cArr2, char[] cArr3, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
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
        int i3 = $10 + 119;
        $11 = i3 % 128;
        int i4 = i3 % 2;
        while (iCustomTabsCallbackDefault.FlutterError < length3) {
            try {
                Object[] objArr2 = {iCustomTabsCallbackDefault};
                Object objColorUtils = ICustomTabsService.ColorUtils(977067508);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = (byte) (b + 2);
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getLongPressTimeout() >> 16), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 807, 35 - TextUtils.getOffsetBefore("", 0), -1047576528, false, $$e(b, b2, (byte) (b2 - 3)), new Class[]{Object.class});
                }
                int iIntValue = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {iCustomTabsCallbackDefault};
                Object objColorUtils2 = ICustomTabsService.ColorUtils(1440359986);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", '0') + 46054), 3120 - (ViewConfiguration.getJumpTapTimeout() >> 16), Process.getGidForName("") + 64, -1368802314, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                Object[] objArr4 = {iCustomTabsCallbackDefault, Integer.valueOf(cArr4[iCustomTabsCallbackDefault.FlutterError % 4] * 32718), Integer.valueOf(cArr5[iIntValue])};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-2132468917);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = (byte) (b5 + 3);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (27399 - View.getDefaultSize(0, 0)), (ViewConfiguration.getJumpTapTimeout() >> 16) + 1247, 6 - Color.argb(0, 0, 0, 0), 2069268111, false, $$e(b5, b6, (byte) (b6 - 4)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr4[iIntValue2] * 32718), Integer.valueOf(cArr5[iIntValue])};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1246256507);
                if (objColorUtils4 == null) {
                    byte b7 = (byte) 0;
                    byte b8 = (byte) (b7 + 1);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 64823), 1222 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 26 - View.MeasureSpec.getMode(0), -1308901185, false, $$e(b7, b8, (byte) (-b8)), new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr5[iIntValue2] = ((Character) ((Method) objColorUtils4).invoke(null, objArr5)).charValue();
                cArr4[iIntValue2] = iCustomTabsCallbackDefault.ColorUtils;
                cArr6[iCustomTabsCallbackDefault.FlutterError] = (char) (((((long) (cArr3[iCustomTabsCallbackDefault.FlutterError] ^ cArr4[iIntValue2])) ^ (FlutterError ^ 4626249980785337113L)) ^ ((long) ((int) (((long) IsEnabledMessage) ^ 4626249980785337113L)))) ^ ((long) ((char) (((long) ColorUtilsCompanion) ^ 4626249980785337113L))));
                iCustomTabsCallbackDefault.FlutterError++;
                int i5 = $10 + 105;
                $11 = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 3 % 4;
                }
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

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cMyTid = (char) (Process.myTid() >> 22);
            int iResolveSizeAndState = 872 - View.resolveSizeAndState(0, 0, 0);
            int jumpTapTimeout = 35 - (ViewConfiguration.getJumpTapTimeout() >> 16);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[18], bArr[8], bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cMyTid, iResolveSizeAndState, jumpTapTimeout, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, new char[]{58235, 60337, 23559, 8161}, new char[]{33797, 64131, 8622, 33196, 18014, 26363, 3126, 20816, 61119, 23624, 62545, 27580, 28209, 23671, 19544, 35888, 59498, 2512, 11986, 50632, 32585, 64791}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.use_biometric_label).substring(0, 2).codePointAt(0) + 10505), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(9) - 165439321, new char[]{2612, 9113, 24310, 17193}, new char[]{51086, 47336, 45700, 63302, 43918, 22977, 19175, 4987, 47905, 23289, 11589, 11497, 28748, 8034, 53151}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c2 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
            int iArgb = Color.argb(0, 0, 0, 0) + 872;
            int i2 = 35 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[15], bArr2[12], bArr2[23], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c2, iArgb, i2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                int packedPositionGroup = 872 - ExpandableListView.getPackedPositionGroup(0L);
                int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0');
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[11], (byte) ($$b & 56), bArr3[7], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatDelay, packedPositionGroup, iIndexOf, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i3 = ((int[]) objArr7[2])[0];
            int i4 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i5 = 2087001080 + ((983094882 | iIdentityHashCode) * 614);
            int i6 = ~iIdentityHashCode;
            int i7 = i5 + (((~((-120377266) | i6)) | 34129440 | (~(1035213267 | i6))) * (-1228)) + (((~(i6 | 1069342707)) | (~((-86247826) | i6))) * 614) + 981463848;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 34039), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18, new char[]{3736, 31881, 2309, 18565}, new char[]{34014, 34832, 173, 20596, 14486, 55943, 17221, 17336, 26867, 21904, 47864, 5228, 45257, 39238, 19383, 27880}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 7151), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18, new char[]{42008, 42882, 61295, 58907}, new char[]{26142, 2197, 37947, 29480, 36002, 9829, 65372, 55692, 11124, 44376, 6437, 22233, 25036, 41493, 40454, 17464}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {539282697};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) View.getDefaultSize(0, 0), AndroidCharacter.getMirror('0') + 1140, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 981463848, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char fadingEdgeLength = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                    int doubleTapTimeout = 872 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    int gidForName = 34 - Process.getGidForName("");
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[11], (byte) ($$b & 56), bArr4[7], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(fadingEdgeLength, doubleTapTimeout, gidForName, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (Process.myTid() >> 22), 1090 - KeyEvent.normalizeMetaState(0), 52 - View.combineMeasuredStates(0, 0)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cAxisFromString = (char) (MotionEvent.axisFromString("") + 1);
                    int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0', 0, 0);
                    int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 35;
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr5[11], (byte) ($$b & 56), bArr5[7], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, iLastIndexOf, scrollBarSize, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18, new char[]{58235, 60337, 23559, 8161}, new char[]{33797, 64131, 8622, 33196, 18014, 26363, 3126, 20816, 61119, 23624, 62545, 27580, 28209, 23671, 19544, 35888, 59498, 2512, 11986, 50632, 32585, 64791}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b((char) (10590 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.biometric_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) - 165439323, new char[]{2612, 9113, 24310, 17193}, new char[]{51086, 47336, 45700, 63302, 43918, 22977, 19175, 4987, 47905, 23289, 11589, 11497, 28748, 8034, 53151}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char tapTimeout = (char) (ViewConfiguration.getTapTimeout() >> 16);
                        int gidForName2 = Process.getGidForName("") + 873;
                        int i10 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 34;
                        byte[] bArr6 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr6[15], bArr6[12], bArr6[23], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(tapTimeout, gidForName2, i10, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                        int maximumFlingVelocity = 872 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                        int iResolveSize = View.resolveSize(0, 0) + 35;
                        byte[] bArr7 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr7[18], bArr7[8], bArr7[15], objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSizeAndState, maximumFlingVelocity, iResolveSize, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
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
        int i11 = ((int[]) objArr[c])[0];
        int i12 = ((int[]) objArr[2])[0];
        if (i12 != i11) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i13 = ColorUtils + 75;
                IsEnabledMessageCompanion = i13 % 128;
                int i14 = i13 % 2;
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i12));
        }
        int i15 = ColorUtils + 79;
        IsEnabledMessageCompanion = i15 % 128;
        int i16 = i15 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i17 = ((int[]) objArr[0])[0];
        int i18 = ((int[]) objArr[2])[0];
        int i19 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int i20 = ~((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().keyboard;
        int i21 = i17 + (-1119927389) + (((~((-458456255) | i20)) | (-697134279)) * (-983)) + (((~(i20 | (-697134279))) | 546046016) * 983);
        int i22 = (i21 << 13) ^ i21;
        int i23 = i22 ^ (i22 >>> 17);
        ((int[]) objArr19[0])[0] = i23 ^ (i23 << 5);
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            String strConcat = "20\\20\\14\\".concat(SELF_TAG);
            int i24 = ((int[]) objArr19[0])[0];
            int i25 = i24 * i24;
            int i26 = -(850481106 * i24);
            int i27 = (i25 & i26) + (i25 | i26);
            int i28 = -(i24 * 150073516);
            int i29 = (i27 & i28) + (i28 | i27);
            int i30 = (i29 & 1361891201) + (1361891201 | i29);
            int i31 = i30 >> 23;
            int i32 = ((i31 & (-1023)) + (i31 | (-1023))) / 512;
            int i33 = (i32 ^ 1) + ((i32 & 1) << 1);
            int i34 = (i30 ^ i33) + ((i33 & i30) << 1);
            int i35 = i30 >> 18;
            int i36 = -(i34 ^ ((((i35 ^ (-32767)) + ((i35 & (-32767)) << 1)) / 16384) + 1));
            int i37 = ((i36 | 2) << 1) - (i36 ^ 2);
            int i38 = i37 >> 25;
            int i39 = ((i38 ^ (-255)) + ((i38 & (-255)) << 1)) / 128;
            int i40 = (i39 & 1) + (i39 | 1);
            Log.warning(MessagingConstants.LOG_TAG, strConcat.substring(7380 / (((-(((i40 | 1) << 1) - (i40 ^ 1))) & i37) * WalletConstants.ERROR_CODE_INVALID_TRANSACTION)), "Intent is null. Ignoring to track or take action on push notification interaction.", new Object[0]);
            finish();
            return;
        }
        String action = intent.getAction();
        if (StringUtils.isNullOrEmpty(action)) {
            int i41 = ColorUtils + 39;
            IsEnabledMessageCompanion = i41 % 128;
            int i42 = i41 % 2;
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Intent action is null or empty. Ignoring to track or take action on push notification interaction.", new Object[0]);
            finish();
            int i43 = ColorUtils + 85;
            IsEnabledMessageCompanion = i43 % 128;
            int i44 = i43 % 2;
            return;
        }
        action.hashCode();
        if (action.equals("Notification Button Clicked")) {
            handlePushButtonClicked(intent);
        } else {
            int i45 = ColorUtils + 95;
            IsEnabledMessageCompanion = i45 % 128;
            int i46 = i45 % 2;
            if (action.equals("Notification Opened")) {
                handlePushOpen(intent);
            }
        }
        finish();
        int i47 = ColorUtils + 77;
        IsEnabledMessageCompanion = i47 % 128;
        int i48 = i47 % 2;
    }

    private void handlePushOpen(Intent intent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Messaging.handleNotificationResponse(intent, true, null);
        executePushAction(intent);
        int i4 = ColorUtils + 121;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037 A[PHI: r1
      0x0037: PHI (r1v6 java.lang.String) = (r1v5 java.lang.String), (r1v13 java.lang.String) binds: [B:8:0x0035, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void handlePushButtonClicked(android.content.Intent r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = com.adobe.marketing.mobile.messaging.MessagingPushTrackerActivity.ColorUtils
            int r1 = r1 + 21
            int r2 = r1 % 128
            com.adobe.marketing.mobile.messaging.MessagingPushTrackerActivity.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = "messageId"
            r4 = 0
            java.lang.String r5 = "actionId"
            if (r1 == 0) goto L26
            java.lang.String r1 = r7.getStringExtra(r5)
            com.adobe.marketing.mobile.Messaging.handleNotificationResponse(r7, r4, r1)
            java.lang.String r1 = r7.getStringExtra(r3)
            boolean r3 = com.adobe.marketing.mobile.util.StringUtils.isNullOrEmpty(r1)
            if (r3 != 0) goto L53
            goto L37
        L26:
            java.lang.String r1 = r7.getStringExtra(r5)
            com.adobe.marketing.mobile.Messaging.handleNotificationResponse(r7, r2, r1)
            java.lang.String r1 = r7.getStringExtra(r3)
            boolean r3 = com.adobe.marketing.mobile.util.StringUtils.isNullOrEmpty(r1)
            if (r3 != 0) goto L53
        L37:
            android.content.Context r3 = r6.getApplicationContext()
            java.lang.String r4 = "notification"
            java.lang.Object r3 = r3.getSystemService(r4)
            android.app.NotificationManager r3 = (android.app.NotificationManager) r3
            int r1 = r1.hashCode()
            r3.cancel(r1)
            int r1 = com.adobe.marketing.mobile.messaging.MessagingPushTrackerActivity.ColorUtils
            int r1 = r1 + r2
            int r2 = r1 % 128
            com.adobe.marketing.mobile.messaging.MessagingPushTrackerActivity.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            goto L5e
        L53:
            java.lang.Object[] r0 = new java.lang.Object[r4]
            java.lang.String r1 = "MessagingPushTrackerActivity"
            java.lang.String r2 = "Message ID is null or empty. Unable to dismiss the notification."
            java.lang.String r3 = "Messaging"
            com.adobe.marketing.mobile.services.Log.warning(r3, r1, r2, r0)
        L5e:
            r6.executePushAction(r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.messaging.MessagingPushTrackerActivity.handlePushButtonClicked(android.content.Intent):void");
    }

    private void executePushAction(Intent intent) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            String stringExtra = intent.getStringExtra("actionUri");
            if (!(!StringUtils.isNullOrEmpty(stringExtra))) {
                openApplication();
                int i3 = ColorUtils + 123;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                return;
            }
            openUri(stringExtra);
            return;
        }
        StringUtils.isNullOrEmpty(intent.getStringExtra("actionUri"));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void openApplication() {
        Intent launchIntentForPackage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Activity currentActivity = ServiceProvider.getInstance().getAppContextService().getCurrentActivity();
            if (currentActivity != null) {
                launchIntentForPackage = new Intent(currentActivity, currentActivity.getClass());
                int i3 = ColorUtils + 53;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 2 / 2;
                }
            } else {
                Log.debug(MessagingConstants.LOG_TAG, SELF_TAG, "There is no active activity. Starting the launcher Activity.", new Object[0]);
                launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
            }
            if (launchIntentForPackage != null) {
                launchIntentForPackage.setFlags(603979776);
                startActivity(launchIntentForPackage);
                return;
            } else {
                Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to create an intent to open the application from the notification interaction.", new Object[0]);
                return;
            }
        }
        ServiceProvider.getInstance().getAppContextService().getCurrentActivity();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void openUri(String str) {
        int i = 2 % 2;
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
            int i2 = IsEnabledMessageCompanion + 61;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 16 / 0;
            }
        } catch (ActivityNotFoundException unused) {
            Log.warning(MessagingConstants.LOG_TAG, SELF_TAG, "Unable to open the URI from the notification interaction. URI: %s", str);
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
            int iAxisFromString = MotionEvent.axisFromString("") + 873;
            int iGreen = 35 - Color.green(0);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[18], bArr[8], bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, iAxisFromString, iGreen, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(11) - 46), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_enter_shortcut_label).substring(0, 5).length() - 5, new char[]{58235, 60337, 23559, 8161}, new char[]{33797, 64131, 8622, 33196, 18014, 26363, 3126, 20816, 61119, 23624, 62545, 27580, 28209, 23671, 19544, 35888, 59498, 2512, 11986, 50632, 32585, 64791}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((char) (10590 - Color.blue(0)), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_quiz_after_poll).substring(0, 12).length() - 165439234, new char[]{2612, 9113, 24310, 17193}, new char[]{51086, 47336, 45700, 63302, 43918, 22977, 19175, 4987, 47905, 23289, 11589, 11497, 28748, 8034, 53151}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char maximumDrawingCacheSize = (char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
            int iAxisFromString2 = MotionEvent.axisFromString("") + 873;
            int minimumFlingVelocity2 = 35 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[15], bArr2[12], bArr2[23], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(maximumDrawingCacheSize, iAxisFromString2, minimumFlingVelocity2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char c2 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                int offsetBefore = 872 - TextUtils.getOffsetBefore("", 0);
                int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 36;
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr3[11], (byte) ($$b & 56), bArr3[7], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c2, offsetBefore, modifierMetaStateMask, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i6 = ~iIdentityHashCode;
            int i7 = 1356880995 + (((~((-229252438) | i6)) | (~(iIdentityHashCode | 926338095))) * 333) + (((~(iIdentityHashCode | (-229252438))) | (~(i6 | 926338095))) * 333) + 547307683;
            int i8 = (i7 << 13) ^ i7;
            int i9 = i8 ^ (i8 >>> 17);
            ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 34022), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, new char[]{3736, 31881, 2309, 18565}, new char[]{34014, 34832, 173, 20596, 14486, 55943, 17221, 17336, 26867, 21904, 47864, 5228, 45257, 39238, 19383, 27880}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 7133), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.exo_download_failed).substring(8, 9).codePointAt(0) - 32, new char[]{42008, 42882, 61295, 58907}, new char[]{26142, 2197, 37947, 29480, 36002, 9829, 65372, 55692, 11124, 44376, 6437, 22233, 25036, 41493, 40454, 17464}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-1321507960};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 1188, View.MeasureSpec.getSize(0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 547307683, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    int iRed = 872 - Color.red(0);
                    int iMakeMeasureSpec = 35 - View.MeasureSpec.makeMeasureSpec(0, 0);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr4[11], (byte) ($$b & 56), bArr4[7], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, iRed, iMakeMeasureSpec, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), AndroidCharacter.getMirror('0') + 1042, 51 - MotionEvent.axisFromString("")), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    int i10 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 872;
                    int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 35;
                    byte[] bArr5 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr5[11], (byte) ($$b & 56), bArr5[7], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, i10, scrollBarFadeDuration, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), new char[]{0, 0, 0, 0}, (-1) - ImageFormat.getBitsPerPixel(0), new char[]{58235, 60337, 23559, 8161}, new char[]{33797, 64131, 8622, 33196, 18014, 26363, 3126, 20816, 61119, 23624, 62545, 27580, 28209, 23671, 19544, 35888, 59498, 2512, 11986, 50632, 32585, 64791}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b((char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 10590), new char[]{0, 0, 0, 0}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_prepend_shortcut_label).substring(0, 5).codePointAt(0) - 165439299, new char[]{2612, 9113, 24310, 17193}, new char[]{51086, 47336, 45700, 63302, 43918, 22977, 19175, 4987, 47905, 23289, 11589, 11497, 28748, 8034, 53151}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char cMyTid = (char) (Process.myTid() >> 22);
                        int iArgb = Color.argb(0, 0, 0, 0) + 872;
                        int longPressTimeout = 35 - (ViewConfiguration.getLongPressTimeout() >> 16);
                        byte[] bArr6 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr6[15], bArr6[12], bArr6[23], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cMyTid, iArgb, longPressTimeout, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
                        int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0) + 873;
                        int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 35;
                        byte[] bArr7 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr7[18], bArr7[8], bArr7[15], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(capsMode, iIndexOf, keyRepeatDelay, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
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
        int i11 = ((int[]) objArr[c])[0];
        int i12 = ((int[]) objArr[2])[0];
        if (i12 == i11) {
            int i13 = ColorUtils + 39;
            IsEnabledMessageCompanion = i13 % 128;
            int i14 = i13 % 2;
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i15 = ((int[]) objArr[0])[0];
            int i16 = ((int[]) objArr[2])[0];
            int i17 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i18 = Settings.System.getInt(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getContentResolver(), "screen_brightness", -1);
            int i19 = ~i18;
            int i20 = i15 + (((~((-805749121) | i19)) | (~(1069541763 | i18))) * 988) + 672879896 + (((~(i18 | (-891797890))) | 86048769 | (~(i19 | 1069541763))) * 988);
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr18[0])[0] = i22 ^ (i22 << 5);
            int i23 = IsEnabledMessageCompanion + 45;
            ColorUtils = i23 % 128;
            if (i23 % 2 == 0) {
                int i24 = 76 / 0;
                return;
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i25 = ColorUtils + 1;
            IsEnabledMessageCompanion = i25 % 128;
            int i26 = 2;
            int i27 = i25 % 2;
            int i28 = 0;
            while (i28 < strArr3.length) {
                int i29 = IsEnabledMessageCompanion + 105;
                ColorUtils = i29 % 128;
                int i30 = i29 % i26;
                arrayList.add(strArr3[i28]);
                i28++;
                i26 = 2;
            }
        }
        Toast.makeText((Context) null, i12 / (((i12 - 1) * i12) % 2), 0).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i31 = ((int[]) objArr[0])[0];
        int i32 = ((int[]) objArr[2])[0];
        int i33 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(12) + 1755822085;
        int i34 = i31 + (-138618928) + (((-604128331) | iCodePointAt) * (-627)) + (((~((-410885046) | iCodePointAt)) | 744705487) * (-627)) + (((~(iCodePointAt | 744705487)) | (~((~iCodePointAt) | 410885045))) * 627);
        int i35 = (i34 << 13) ^ i34;
        int i36 = i35 ^ (i35 >>> 17);
        ((int[]) objArr19[0])[0] = i36 ^ (i36 << 5);
    }

    @Override // android.app.Activity
    protected void onPause() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.app.Activity
    protected void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 != 0) {
            int i4 = 81 / 0;
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = IsEnabledMessageCompanion + 125;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
