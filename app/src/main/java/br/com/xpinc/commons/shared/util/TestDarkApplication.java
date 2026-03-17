package br.com.xpinc.commons.shared.util;

import android.app.Application;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.rico.mobile.R;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.io.encoding.Base64;
import o.ArtificialStackFrames;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003"}, d2 = {"Lbr/com/xpinc/commons/shared/util/TestDarkApplication;", "Landroid/app/Application;", "<init>", "()V", "", "onCreate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TestDarkApplication extends Application {
    private static final byte[] $$c = {19, -119, -37, -89};
    private static final int $$d = 93;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {88, -38, Base64.padSymbol, 112, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 207;
    private static int IsEnabledMessageCompanion = 0;
    private static int FlutterError = 1;
    private static char[] ColorUtils = {63214, 15359, 27863, 37287, 49816, 63344, 14431, 28019, 40464, 49394, 62861, 9878, 27550, 40058, 49503, 61992, 9986, 26674, 39679, 53210, 61620, 9618, 13131, 65116, 43379, 21508, 1829, 13021, 65022, 43182, 23483, 1345, 12398, 58128, 44591, 22981, 1263, 32775, 19730, 6695, 59222, 46139, 33175, 20152, 7121, 59642, 46669, 33554, 20574, 7542, 60063, 47020, 33986, 20664, 40363, 51848, 14309, 25821, 20782, 40465, 52090, 14441, 26302, 21390, 33011, 52730, 14904, 26385, 21622};
    private static long IsEnabledMessage = -4182372202664493520L;

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r6, int r7, byte r8) {
        /*
            int r6 = r6 * 2
            int r6 = 3 - r6
            int r7 = r7 * 3
            int r0 = 1 - r7
            int r8 = r8 * 3
            int r8 = 101 - r8
            byte[] r1 = br.com.xpinc.commons.shared.util.TestDarkApplication.$$c
            byte[] r0 = new byte[r0]
            r2 = 0
            int r7 = 0 - r7
            if (r1 != 0) goto L19
            r8 = r6
            r4 = r7
            r3 = r2
            goto L2e
        L19:
            r3 = r2
            r5 = r8
            r8 = r6
            r6 = r5
        L1d:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r8 = r8 + 1
            if (r3 != r7) goto L2a
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L2a:
            int r3 = r3 + 1
            r4 = r1[r8]
        L2e:
            int r6 = r6 + r4
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.shared.util.TestDarkApplication.$$e(int, int, byte):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r5, short r6, short r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = br.com.xpinc.commons.shared.util.TestDarkApplication.$$a
            int r6 = r6 * 3
            int r6 = 37 - r6
            int r1 = r7 + 10
            int r5 = r5 * 3
            int r5 = 73 - r5
            byte[] r1 = new byte[r1]
            int r7 = r7 + 9
            r2 = 0
            if (r0 != 0) goto L16
            r4 = r6
            r3 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r7) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L24:
            r4 = r0[r6]
            int r3 = r3 + 1
        L28:
            int r6 = r6 + 1
            int r5 = r5 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.shared.util.TestDarkApplication.a(short, short, short, java.lang.Object[]):void");
    }

    private static void b(int i, int i2, char c, Object[] objArr) throws Throwable {
        int i3 = 2;
        int i4 = 2 % 2;
        ArtificialStackFrames artificialStackFrames = new ArtificialStackFrames();
        long[] jArr = new long[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i5 = $10 + 73;
            $11 = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = artificialStackFrames.IsEnabledMessage;
                try {
                    Object[] objArr2 = {Integer.valueOf(ColorUtils[i2 / i6])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(749395485);
                    if (objColorUtils == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (((Process.getThreadPriority(0) + 20) >> 6) + 46918), ExpandableListView.getPackedPositionType(0L) + 1682, 32 - TextUtils.indexOf((CharSequence) "", '0'), -686210087, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    long jLongValue = ((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue();
                    long j = i6;
                    long j2 = IsEnabledMessage;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(c);
                    objArr3[i3] = Long.valueOf(j2);
                    objArr3[1] = Long.valueOf(j);
                    objArr3[0] = Long.valueOf(jLongValue);
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(1912295340);
                    if (objColorUtils2 == null) {
                        char c2 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                        int iAxisFromString = 2637 - MotionEvent.axisFromString("");
                        int iIndexOf = TextUtils.indexOf("", "", 0) + 42;
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        String str$$e = $$e(b3, b4, (byte) (b4 + 1));
                        Class[] clsArr = new Class[4];
                        clsArr[0] = Long.TYPE;
                        clsArr[1] = Long.TYPE;
                        clsArr[i3] = Long.TYPE;
                        clsArr[3] = Integer.TYPE;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c2, iAxisFromString, iIndexOf, -1974939032, false, str$$e, clsArr);
                    }
                    jArr[i6] = ((Long) ((Method) objColorUtils2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = new Object[i3];
                    objArr4[0] = artificialStackFrames;
                    objArr4[1] = artificialStackFrames;
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1612511129);
                    if (objColorUtils3 == null) {
                        char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                        int iMyTid = 5125 - (Process.myTid() >> 22);
                        int iArgb = 79 - Color.argb(0, 0, 0, 0);
                        Class[] clsArr2 = new Class[i3];
                        clsArr2[0] = Object.class;
                        clsArr2[1] = Object.class;
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(maximumFlingVelocity, iMyTid, iArgb, -1683002787, false, "d", clsArr2);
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
                int i7 = artificialStackFrames.IsEnabledMessage;
                Object[] objArr5 = {Integer.valueOf(ColorUtils[i2 + i7])};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(749395485);
                if (objColorUtils4 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getTapTimeout() >> 16) + 46918), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1683, 34 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), -686210087, false, $$e(b5, b6, b6), new Class[]{Integer.TYPE});
                }
                Object[] objArr6 = {Long.valueOf(((Long) ((Method) objColorUtils4).invoke(null, objArr5)).longValue()), Long.valueOf(i7), Long.valueOf(IsEnabledMessage), Integer.valueOf(c)};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(1912295340);
                if (objColorUtils5 == null) {
                    byte b7 = (byte) 0;
                    byte b8 = b7;
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.argb(0, 0, 0, 0), 2638 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 41, -1974939032, false, $$e(b7, b8, (byte) (b8 + 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i7] = ((Long) ((Method) objColorUtils5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {artificialStackFrames, artificialStackFrames};
                Object objColorUtils6 = ICustomTabsService.ColorUtils(1612511129);
                if (objColorUtils6 == null) {
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1), ((Process.getThreadPriority(0) + 20) >> 6) + 5125, ExpandableListView.getPackedPositionType(0L) + 79, -1683002787, false, "d", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils6).invoke(null, objArr7);
                i3 = 2;
            }
        }
        char[] cArr = new char[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
            Object[] objArr8 = {artificialStackFrames, artificialStackFrames};
            Object objColorUtils7 = ICustomTabsService.ColorUtils(1612511129);
            if (objColorUtils7 == null) {
                objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) (KeyEvent.getMaxKeyCode() >> 16), 5126 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), Color.argb(0, 0, 0, 0) + 79, -1683002787, false, "d", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils7).invoke(null, objArr8);
            int i8 = $11 + 1;
            $10 = i8 % 128;
            int i9 = i8 % 2;
        }
        objArr[0] = new String(cArr);
    }

    @Override // android.app.Application
    public final void onCreate() throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        Callback.onCreate(this);
        super.onCreate();
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
            int iIndexOf = 872 - TextUtils.indexOf("", "");
            int packedPositionChild = 34 - ExpandableListView.getPackedPositionChild(0L);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[15], (byte) (-bArr[34]), (byte) (-bArr[23]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, iIndexOf, packedPositionChild, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.exo_download_completed).substring(0, 11).length() + 11, ImageFormat.getBitsPerPixel(0) + 1, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 50592), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(14 - ImageFormat.getBitsPerPixel(0), TextUtils.lastIndexOf("", '0') + 23, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1);
            int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 872;
            int iResolveSize = View.resolveSize(0, 0) + 35;
            Object[] objArr5 = new Object[1];
            a((byte) (-$$a[18]), r19[22], r19[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, touchSlop, iResolveSize, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                int iCombineMeasuredStates = View.combineMeasuredStates(0, 0) + 872;
                int i2 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 36;
                Object[] objArr6 = new Object[1];
                a(r0[8], r0[15], (byte) (-$$a[18]), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), iCombineMeasuredStates, i2, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i3 = ((int[]) objArr7[2])[0];
            int i4 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i5 = (((-1717340310) + (((~((~iMaxMemory) | 1000737856)) | (-1002364229)) * 529)) + (((~(iMaxMemory | 1000737856)) | (-154852677)) * 529)) - 1244312476;
            int i6 = (i5 << 13) ^ i5;
            int i7 = i6 ^ (i6 >>> 17);
            ((int[]) objArr[0])[0] = i7 ^ (i7 << 5);
            int i8 = FlutterError + 31;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_shareactionprovider_share_with).substring(7, 8).length() + 15, 38 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) (View.resolveSizeAndState(0, 0, 0) + 45891), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 2, 53 - View.MeasureSpec.makeMeasureSpec(0, 0), (char) (25599 - View.MeasureSpec.getMode(0)), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {1972684645};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) Drawable.resolveOpacity(0, 0), View.MeasureSpec.getSize(0) + 1188, (ViewConfiguration.getFadingEdgeLength() >> 16) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1244312476, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cIndexOf2 = (char) TextUtils.indexOf("", "");
                    int deadChar = 872 - KeyEvent.getDeadChar(0, 0);
                    int fadingEdgeLength = 35 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                    Object[] objArr12 = new Object[1];
                    a(r12[8], r12[15], (byte) (-$$a[18]), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, deadChar, fadingEdgeLength, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), 1089 - TextUtils.lastIndexOf("", '0'), 52 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1))), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                    int i10 = 873 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1));
                    int iRgb = (-16777181) - Color.rgb(0, 0, 0);
                    Object[] objArr14 = new Object[1];
                    a(r8[8], r8[15], (byte) (-$$a[18]), objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, i10, iRgb, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(15) - 83, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.biometric_or_screen_lock_prompt_message).substring(0, 4).codePointAt(2) - 101, (char) (50593 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(TextUtils.indexOf("", "") + 15, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18), objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                        int i11 = 872 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int maximumFlingVelocity = (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 35;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-$$a[18]), r11[22], r11[15], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(longPressTimeout, i11, maximumFlingVelocity, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        int touchSlop2 = 872 - (ViewConfiguration.getTouchSlop() >> 8);
                        int i12 = 34 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                        byte[] bArr2 = $$a;
                        Object[] objArr18 = new Object[1];
                        a(bArr2[15], (byte) (-bArr2[34]), (byte) (-bArr2[23]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, touchSlop2, i12, 573025130, false, (String) objArr18[0], null);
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
        int i13 = ((int[]) objArr[3])[0];
        int i14 = ((int[]) objArr[2])[0];
        if (i14 == i13) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i15 = ((int[]) objArr[0])[0];
            int i16 = ((int[]) objArr[2])[0];
            int i17 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iMyUid = Process.myUid();
            int i18 = i15 + ((((~((-1026924759) | r3)) | (~(iMyUid | 128665774))) * 959) - 1281314965) + (((~(iMyUid | (-1026924759))) | (~((~iMyUid) | 128665774))) * 959);
            int i19 = (i18 << 13) ^ i18;
            int i20 = i19 ^ (i19 >>> 17);
            ((int[]) objArr19[0])[0] = i20 ^ (i20 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr[1];
            if (strArr3 != null) {
                int i21 = FlutterError + 51;
                IsEnabledMessageCompanion = i21 % 128;
                int i22 = i21 % 2;
                for (String str : strArr3) {
                    arrayList.add(str);
                }
            }
            int[] iArr = new int[i14];
            int i23 = i14 - 1;
            iArr[i23] = 1;
            Toast.makeText((Context) null, iArr[((i14 * i23) % 2) - 1], 1).show();
            Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i24 = ((int[]) objArr[0])[0];
            int i25 = ((int[]) objArr[2])[0];
            int i26 = ((int[]) objArr[3])[0];
            String[] strArr4 = (String[]) objArr[1];
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i27 = ~iUptimeMillis;
            int i28 = (~((-278664325) | i27)) | 268702720;
            int i29 = ~(iUptimeMillis | 886887812);
            int i30 = i24 + (-1394597500) + ((i28 | i29) * AppToAppConstants.ERROR_INVALID_CARD) + ((i29 | (~(i27 | (-9961605)))) * 502);
            int i31 = (i30 << 13) ^ i30;
            int i32 = i31 ^ (i31 >>> 17);
            ((int[]) objArr20[0])[0] = i32 ^ (i32 << 5);
        }
        setTheme(br.com.xpinc.stock.shared.R.style.ColorUtilsCompanion);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cRgb = (char) ((-16777216) - Color.rgb(0, 0, 0));
            int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 872;
            int maximumFlingVelocity = 35 - (ViewConfiguration.getMaximumFlingVelocity() >> 16);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[15], (byte) (-bArr[34]), (byte) (-bArr[23]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cRgb, minimumFlingVelocity, maximumFlingVelocity, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.exo_download_paused_for_network).substring(0, 10).codePointAt(5) - 89, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18, (char) (ExpandableListView.getPackedPositionType(0L) + 50593), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 15, 22 - (ViewConfiguration.getTapTimeout() >> 16), (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 18), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c2 = (char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)));
            int i2 = (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 871;
            int i3 = (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 34;
            Object[] objArr5 = new Object[1];
            a((byte) (-$$a[18]), r18[22], r18[15], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c2, i2, i3, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                int trimmedLength = 872 - TextUtils.getTrimmedLength("");
                int pressedStateDuration = 35 - (ViewConfiguration.getPressedStateDuration() >> 16);
                Object[] objArr6 = new Object[1];
                a(r10[8], r10[15], (byte) (-$$a[18]), objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarSize, trimmedLength, pressedStateDuration, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i4 = ((int[]) objArr7[2])[0];
            int i5 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(2) - 1152977683;
            int i6 = ((1385849148 + (((~(1054861567 | iCodePointAt)) | 100728965) * (-756))) + (((~iCodePointAt) | 1054861567) * 756)) - 1113964588;
            int i7 = (i6 << 13) ^ i6;
            int i8 = i7 ^ (i7 >>> 17);
            ((int[]) objArr[0])[0] = i8 ^ (i8 << 5);
            int i9 = FlutterError + 123;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_switch_to_input_mode).substring(23, 25).codePointAt(0) - 63, (char) (View.getDefaultSize(0, 0) + 45891), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(5) - 93, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.call_notification_decline_action).substring(1, 3).length() + 51, (char) (TextUtils.indexOf((CharSequence) "", '0') + 25600), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {907466076};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - TextUtils.lastIndexOf("", '0', 0)), ((Process.getThreadPriority(0) + 20) >> 6) + 1188, 32 - TextUtils.indexOf((CharSequence) "", '0', 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1113964588, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cResolveSize = (char) View.resolveSize(0, 0);
                    int pressedStateDuration2 = (ViewConfiguration.getPressedStateDuration() >> 16) + 872;
                    int trimmedLength2 = 35 - TextUtils.getTrimmedLength("");
                    Object[] objArr12 = new Object[1];
                    a(r11[8], r11[15], (byte) (-$$a[18]), objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize, pressedStateDuration2, trimmedLength2, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (AndroidCharacter.getMirror('0') - '0'), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1089, ((byte) KeyEvent.getModifierMetaStateMask()) + 53), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int iIndexOf = 872 - TextUtils.indexOf("", "");
                    int iKeyCodeFromString = 35 - KeyEvent.keyCodeFromString("");
                    Object[] objArr13 = new Object[1];
                    a(r4[8], r4[15], (byte) (-$$a[18]), objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatTimeout, iIndexOf, iKeyCodeFromString, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b((ViewConfiguration.getJumpTapTimeout() >> 16) + 22, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 35, (char) (50593 - (ViewConfiguration.getWindowTouchSlop() >> 8)), objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.fingerprint_error_hw_not_available).substring(11, 12).length() - 1), objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char pressedStateDuration3 = (char) (ViewConfiguration.getPressedStateDuration() >> 16);
                        int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0') + 873;
                        int iKeyCodeFromString2 = KeyEvent.keyCodeFromString("") + 35;
                        Object[] objArr16 = new Object[1];
                        a((byte) (-$$a[18]), r15[22], r15[15], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(pressedStateDuration3, iIndexOf2, iKeyCodeFromString2, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0));
                        int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 872;
                        int iGreen = Color.green(0) + 35;
                        byte[] bArr2 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr2[15], (byte) (-bArr2[34]), (byte) (-bArr2[23]), objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, keyRepeatDelay, iGreen, 573025130, false, (String) objArr17[0], null);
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
        if (i12 != i11) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i13 = IsEnabledMessageCompanion + 5;
                FlutterError = i13 % 128;
                int i14 = i13 % 2;
                for (String str : strArr2) {
                    arrayList.add(str);
                }
            }
            int[] iArr = new int[i12];
            int i15 = i12 - 1;
            iArr[i15] = 1;
            Toast.makeText((Context) null, iArr[((i12 * i15) % 2) - 1], 1).show();
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i16 = ((int[]) objArr[0])[0];
            int i17 = ((int[]) objArr[2])[0];
            int i18 = ((int[]) objArr[3])[0];
            String[] strArr3 = (String[]) objArr[1];
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i19 = ~iElapsedRealtime;
            int i20 = i16 + 1617556920 + (((~((-416714411) | i19)) | 738876122) * (-90)) + (((~((-416714411) | iElapsedRealtime)) | (-1021239035)) * (-45)) + (((~(iElapsedRealtime | (-738876123))) | (-416714411) | (~(i19 | 738876122))) * 45);
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr18[0])[0] = i22 ^ (i22 << 5);
            return;
        }
        int i23 = FlutterError + 35;
        IsEnabledMessageCompanion = i23 % 128;
        int i24 = i23 % 2;
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i25 = ((int[]) objArr[0])[0];
        int i26 = ((int[]) objArr[2])[0];
        int i27 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int iCodePointAt2 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_video_backward_forward_info).substring(0, 7).codePointAt(2) - 458712805;
        int i28 = ~iCodePointAt2;
        int i29 = i25 + 1420167140 + (((~(iCodePointAt2 | 1049559478)) | (~((-100729223) | i28)) | (-1054861311)) * (-68)) + ((~((-5301833) | i28)) * (-68)) + (((~((-1049559479) | i28)) | (-106031055)) * 68);
        int i30 = (i29 << 13) ^ i29;
        int i31 = i30 ^ (i30 >>> 17);
        ((int[]) objArr19[0])[0] = i31 ^ (i31 << 5);
    }
}
