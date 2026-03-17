package com.adobe.marketing.mobile.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adobe.marketing.mobile.Messaging;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import o.ArtificialStackFrames;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/NotificationInteractionReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class NotificationInteractionReceiver extends BroadcastReceiver {
    public static final int $stable = 0;
    private static long ColorUtils;
    private static int ColorUtilsCompanion;
    private static char[] IsEnabledMessage;
    private static final byte[] $$c = {98, -15, 80, 50};
    private static final int $$d = 5;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {SignedBytes.MAX_POWER_OF_TWO, -77, 93, -35, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 192;
    private static int FlutterError = 0;
    private static int ToggleMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, int r7, int r8) {
        /*
            int r8 = r8 * 4
            int r8 = 1 - r8
            byte[] r0 = com.adobe.marketing.mobile.messaging.NotificationInteractionReceiver.$$c
            int r7 = r7 * 3
            int r7 = 101 - r7
            int r6 = r6 * 4
            int r6 = r6 + 4
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r7
            r7 = r8
            r5 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r3 = r0[r6]
        L27:
            int r7 = r7 + r3
            int r6 = r6 + 1
            r3 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.messaging.NotificationInteractionReceiver.$$e(byte, int, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 3
            int r8 = 73 - r8
            int r0 = 25 - r6
            byte[] r1 = com.adobe.marketing.mobile.messaging.NotificationInteractionReceiver.$$a
            int r7 = r7 * 3
            int r7 = 36 - r7
            byte[] r0 = new byte[r0]
            int r6 = 24 - r6
            r2 = 0
            if (r1 != 0) goto L17
            r4 = r6
            r8 = r7
            r3 = r2
            goto L2e
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r8
            r0[r3] = r4
            int r7 = r7 + 1
            if (r3 != r6) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L27:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r8
            r8 = r7
            r7 = r5
        L2e:
            int r4 = -r4
            int r7 = r7 + r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.messaging.NotificationInteractionReceiver.a(byte, int, byte, java.lang.Object[]):void");
    }

    private static void b(int i, int i2, char c, Object[] objArr) throws Throwable {
        int i3 = 2 % 2;
        ArtificialStackFrames artificialStackFrames = new ArtificialStackFrames();
        long[] jArr = new long[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i4 = $10 + 37;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = artificialStackFrames.IsEnabledMessage;
                try {
                    Object[] objArr2 = {Integer.valueOf(IsEnabledMessage[i2 * i5])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(749395485);
                    if (objColorUtils == null) {
                        byte b = (byte) ($$d - 5);
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (Color.alpha(0) + 46918), 1682 - (ViewConfiguration.getTapTimeout() >> 16), 32 - ExpandableListView.getPackedPositionChild(0L), -686210087, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    Object[] objArr3 = {Long.valueOf(((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue()), Long.valueOf(i5), Long.valueOf(ColorUtils), Integer.valueOf(c)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(1912295340);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) ($$d - 5);
                        byte b4 = (byte) (b3 + 1);
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getTapTimeout() >> 16), 2639 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 42 - (ViewConfiguration.getScrollBarSize() >> 8), -1974939032, false, $$e(b3, b4, (byte) (b4 - 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                    }
                    jArr[i5] = ((Long) ((Method) objColorUtils2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {artificialStackFrames, artificialStackFrames};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1612511129);
                    if (objColorUtils3 == null) {
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), 5125 - View.MeasureSpec.getMode(0), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 79, -1683002787, false, "d", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils3).invoke(null, objArr4);
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            } else {
                int i6 = artificialStackFrames.IsEnabledMessage;
                Object[] objArr5 = {Integer.valueOf(IsEnabledMessage[i2 + i6])};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(749395485);
                if (objColorUtils4 == null) {
                    byte b5 = (byte) ($$d - 5);
                    byte b6 = b5;
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (46918 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), 1682 - (Process.myTid() >> 22), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 33, -686210087, false, $$e(b5, b6, b6), new Class[]{Integer.TYPE});
                }
                Object[] objArr6 = {Long.valueOf(((Long) ((Method) objColorUtils4).invoke(null, objArr5)).longValue()), Long.valueOf(i6), Long.valueOf(ColorUtils), Integer.valueOf(c)};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(1912295340);
                if (objColorUtils5 == null) {
                    byte b7 = (byte) ($$d - 5);
                    byte b8 = (byte) (b7 + 1);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) (Process.myPid() >> 22), Color.blue(0) + 2638, KeyEvent.normalizeMetaState(0) + 42, -1974939032, false, $$e(b7, b8, (byte) (b8 - 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i6] = ((Long) ((Method) objColorUtils5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils6 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils6 == null) {
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) View.MeasureSpec.getMode(0), 5125 - Gravity.getAbsoluteGravity(0, 0), TextUtils.lastIndexOf("", '0', 0, 0) + 80, -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils6).invoke(null, objArr7);
            }
        }
        char[] cArr = new char[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
            try {
                Object[] objArr8 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils7 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils7 == null) {
                    objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.green(0), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 5125, 80 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils7).invoke(null, objArr8);
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 == null) {
                    throw th2;
                }
                throw cause2;
            }
        }
        String str = new String(cArr);
        int i7 = $11 + 97;
        $10 = i7 % 128;
        int i8 = i7 % 2;
        objArr[0] = str;
    }

    /* JADX WARN: Type inference failed for: r8v3, types: [boolean, int] */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char gidForName = (char) ((-1) - Process.getGidForName(""));
            int doubleTapTimeout = 872 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
            int maximumDrawingCacheSize = 35 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
            byte b = $$a[15];
            Object[] objArr2 = new Object[1];
            a(b, r2[34], b, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(gidForName, doubleTapTimeout, maximumDrawingCacheSize, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(TextUtils.indexOf((CharSequence) "", '0') + 23, TextUtils.indexOf("", ""), (char) (47805 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 14, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 22, (char) (43529 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cArgb = (char) Color.argb(0, 0, 0, 0);
            int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 872;
            int i4 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 34;
            byte[] bArr = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr[23], bArr[29], bArr[18], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cArgb, keyRepeatTimeout, i4, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i5 = FlutterError + 57;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0));
                int keyRepeatTimeout2 = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 872;
                int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 35;
                byte[] bArr2 = $$a;
                byte b2 = bArr2[7];
                byte b3 = bArr2[15];
                byte b4 = bArr2[11];
                Object[] objArr6 = new Object[1];
                a(b2, b3, b4, objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, keyRepeatTimeout2, packedPositionGroup, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i7 = ((int[]) objArr7[2])[0];
            int i8 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i9 = ~iUptimeMillis;
            int i10 = ((((-1938954604) + ((iUptimeMillis | 463494874) * (-859))) + (((~(iUptimeMillis | (-150997643))) | (~(463494874 | i9))) * 859)) + (((~((-692095659) | i9)) | 541098016) * 859)) - 880049303;
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr[0])[0] = i12 ^ (i12 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(16 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), Drawable.resolveOpacity(0, 0) + 37, (char) (Process.getGidForName("") + 1), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(AndroidCharacter.getMirror('0') - ' ', (ViewConfiguration.getEdgeSlop() >> 16) + 53, (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-834871124};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - MotionEvent.axisFromString("")), 1187 - ExpandableListView.getPackedPositionChild(0L), Gravity.getAbsoluteGravity(0, 0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -880049303, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char c = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    int doubleTapTimeout2 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 872;
                    int iIndexOf = 35 - TextUtils.indexOf("", "", 0, 0);
                    byte[] bArr3 = $$a;
                    byte b5 = bArr3[7];
                    byte b6 = bArr3[15];
                    byte b7 = bArr3[11];
                    Object[] objArr12 = new Object[1];
                    a(b5, b6, b7, objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(c, doubleTapTimeout2, iIndexOf, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getWindowTouchSlop() >> 8), 1090 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 52 - Color.argb(0, 0, 0, 0)), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0));
                    int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0') + 873;
                    int mirror = 'S' - AndroidCharacter.getMirror('0');
                    byte[] bArr4 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(bArr4[7], bArr4[15], bArr4[11], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iIndexOf2, mirror, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(22 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), Process.myTid() >> 22, (char) (47803 - Process.getGidForName("")), objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(TextUtils.indexOf((CharSequence) "", '0') + 16, Color.red(0) + 22, (char) (43529 - TextUtils.indexOf("", "", 0, 0)), objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char fadingEdgeLength = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                        int i13 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 871;
                        int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 35;
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr5[23], bArr5[29], bArr5[18], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(fadingEdgeLength, i13, maxKeyCode, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cLastIndexOf2 = (char) (TextUtils.lastIndexOf("", '0', 0) + 1);
                        int iIndexOf3 = TextUtils.indexOf("", "", 0) + 872;
                        int iIndexOf4 = TextUtils.indexOf((CharSequence) "", '0', 0) + 36;
                        byte b8 = $$a[15];
                        Object[] objArr18 = new Object[1];
                        a(b8, r4[34], b8, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf2, iIndexOf3, iIndexOf4, 573025130, false, (String) objArr18[0], null);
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
        int i14 = ((int[]) objArr[3])[0];
        int i15 = ((int[]) objArr[2])[0];
        if (i15 != i14) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i16 = FlutterError + 1;
                ToggleMessage = i16 % 128;
                int i17 = i16 % 2;
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i15));
        }
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i18 = ((int[]) objArr[0])[0];
        int i19 = ((int[]) objArr[2])[0];
        int i20 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        int i21 = i18 + 658837036 + (((~elapsedCpuTime) | 107023365) * 1324) + (((~(elapsedCpuTime | 644422695)) | (~(511167837 | elapsedCpuTime))) * (-1324)) + 531739004;
        int i22 = (i21 << 13) ^ i21;
        int i23 = i22 ^ (i22 >>> 17);
        Object obj = objArr19[0];
        ((int[]) obj)[0] = i23 ^ (i23 << 5);
        if (intent != null) {
            int i24 = ((int[]) obj)[0];
            int i25 = i24 * i24;
            int i26 = -(1687746730 * i24);
            int i27 = ((i25 | i26) << 1) - (i25 ^ i26);
            int i28 = -(i24 * (-1642782036));
            int i29 = (i27 & i28) + (i28 | i27);
            int i30 = (i29 & (-1594568647)) + ((-1594568647) | i29);
            int i31 = i30 >> 18;
            int i32 = (((i31 | (-32767)) << 1) - (i31 ^ (-32767))) / 16384;
            int i33 = (i32 & 1) + (i32 | 1);
            int i34 = (i30 & i33) + (i33 | i30);
            int i35 = i30 >> 23;
            int i36 = ((i35 ^ (-1023)) + ((i35 & (-1023)) << 1)) / 512;
            int i37 = -((((i36 | 1) << 1) - (i36 ^ 1)) ^ i34);
            int i38 = ((i37 | 8) << 1) - (i37 ^ 8);
            int i39 = ((i38 >> 26) - 127) / 64;
            Messaging.handleNotificationResponse(intent, 0 / (((-(((i39 & 1) + (i39 | 1)) + 1)) & i38) * 1018), "Dismiss");
            int i40 = FlutterError + 85;
            ToggleMessage = i40 % 128;
            int i41 = i40 % 2;
        }
    }

    static void FlutterError() {
        IsEnabledMessage = new char[]{35315, 53113, 1276, 23151, 37865, 59746, 12008, 25631, 48597, 62284, 18574, 36470, 51159, 7456, 21152, 43068, 57775, 9988, 31908, 45602, 2965, 16656, 39234, 57294, 5196, 19160, 33600, 63963, 15965, 29910, 44394, 58347, 22649, 40676, 55154, 3467, 16900, 13124, 30154, 48722, 57536, 10516, 21467, 37969, 57059, 1889, 18861, 62031, 13536, 32097, 42907, 59405, 4744, 13127, 30159, 48705, 57551, 10574, 21470, 37956, 57076, 1870, 18914, 62063, 13553, 32081, 42880, 59404, 4736};
        ColorUtils = -5088784372108790357L;
    }

    static {
        ColorUtilsCompanion = 0;
        FlutterError();
        int i = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
