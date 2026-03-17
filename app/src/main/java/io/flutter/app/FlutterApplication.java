package io.flutter.app;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Color;
import android.media.AudioManager;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.rico.mobile.R;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.FlutterInjector;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ArtificialStackFrames;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes10.dex */
public class FlutterApplication extends Application {
    private Activity mCurrentActivity = null;
    private static final byte[] $$c = {Ascii.SI, 92, -71, -85};
    private static final int $$d = 185;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {66, -19, -32, -78, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 3;
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private static char[] FlutterError = {13135, 4812, 28754, 22520, 46449, 38139, 64002, 55764, 16161, 7857, 31864, 17017, 41415, 34625, 59122, 50303, 11139, 2337, 26778, 20005, 44477, 62265, 32856, 41437, 49988, 58601, 1662, 10212, 18705, 27323, 35896, 44464, 53033, 61773, 4804, 13388, 22000, 1584, 10167, 17716, 25247, 32836, 41354, 53107, 60640, 2653, 11160, 18801, 30503, 38073, 45618, 54167, 61699, 52920, 61241, 36268, 43547, 18581, 26884, 2029, 9340, 49913, 58204, 33242, 49085, 23554, 31394, 6941, 14720};
    private static long IsEnabledMessageCompanion = 373296429832016546L;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r6, int r7, short r8) {
        /*
            int r6 = r6 * 2
            int r6 = r6 + 4
            int r8 = r8 * 3
            int r8 = r8 + 1
            byte[] r0 = io.flutter.app.FlutterApplication.$$c
            int r7 = r7 * 3
            int r7 = 101 - r7
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L17
            r7 = r6
            r4 = r8
            r3 = r2
            goto L2d
        L17:
            r3 = r2
        L18:
            r5 = r7
            r7 = r6
            r6 = r5
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L28:
            r4 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r5
        L2d:
            int r6 = r6 + 1
            int r7 = r7 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.app.FlutterApplication.$$e(int, int, short):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(short r6, byte r7, byte r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = io.flutter.app.FlutterApplication.$$a
            int r1 = 25 - r8
            int r7 = r7 * 3
            int r7 = r7 + 67
            int r6 = r6 * 3
            int r6 = 36 - r6
            byte[] r1 = new byte[r1]
            int r8 = 24 - r8
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r7
            r4 = r2
            r7 = r6
            goto L30
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L25:
            int r6 = r6 + 1
            int r3 = r3 + 1
            r4 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L30:
            int r6 = r6 + r3
            r3 = r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.app.FlutterApplication.a(short, byte, byte, java.lang.Object[]):void");
    }

    public Activity getCurrentActivity() {
        return this.mCurrentActivity;
    }

    public void setCurrentActivity(Activity activity) {
        this.mCurrentActivity = activity;
    }

    @Override // android.app.Application
    public void onCreate() {
        Callback.onCreate(this);
        super.onCreate();
        FlutterInjector.instance().flutterLoader().startInitialization(this);
    }

    private static void b(int i, int i2, char c, Object[] objArr) throws Throwable {
        int i3 = 2;
        int i4 = 2 % 2;
        ArtificialStackFrames artificialStackFrames = new ArtificialStackFrames();
        long[] jArr = new long[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i5 = $11 + 63;
            $10 = i5 % 128;
            if (i5 % i3 != 0) {
                int i6 = artificialStackFrames.IsEnabledMessage;
                try {
                    Object[] objArr2 = {Integer.valueOf(FlutterError[i2 << i6])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(749395485);
                    if (objColorUtils == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", '0') + 46919), ExpandableListView.getPackedPositionChild(0L) + 1683, 34 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), -686210087, false, $$e(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    long jLongValue = ((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue();
                    long j = i6;
                    long j2 = IsEnabledMessageCompanion;
                    try {
                        Object[] objArr3 = new Object[4];
                        objArr3[3] = Integer.valueOf(c);
                        objArr3[i3] = Long.valueOf(j2);
                        objArr3[1] = Long.valueOf(j);
                        objArr3[0] = Long.valueOf(jLongValue);
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(1912295340);
                        if (objColorUtils2 == null) {
                            char mode = (char) View.MeasureSpec.getMode(0);
                            int iGreen = Color.green(0) + 2638;
                            int iMyTid = (Process.myTid() >> 22) + 42;
                            byte b3 = (byte) 0;
                            byte b4 = (byte) (b3 + 1);
                            String str$$e = $$e(b3, b4, (byte) (b4 - 1));
                            Class[] clsArr = new Class[4];
                            clsArr[0] = Long.TYPE;
                            clsArr[1] = Long.TYPE;
                            clsArr[i3] = Long.TYPE;
                            clsArr[3] = Integer.TYPE;
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(mode, iGreen, iMyTid, -1974939032, false, str$$e, clsArr);
                        }
                        jArr[i6] = ((Long) ((Method) objColorUtils2).invoke(null, objArr3)).longValue();
                        try {
                            Object[] objArr4 = new Object[i3];
                            objArr4[0] = artificialStackFrames;
                            objArr4[1] = artificialStackFrames;
                            Object objColorUtils3 = ICustomTabsService.ColorUtils(1612511129);
                            if (objColorUtils3 == null) {
                                char fadingEdgeLength = (char) (ViewConfiguration.getFadingEdgeLength() >> 16);
                                int i7 = 5125 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                                int i8 = 80 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                                Class[] clsArr2 = new Class[i3];
                                clsArr2[0] = Object.class;
                                clsArr2[1] = Object.class;
                                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(fadingEdgeLength, i7, i8, -1683002787, false, "d", clsArr2);
                            }
                            ((Method) objColorUtils3).invoke(null, objArr4);
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause == null) {
                                throw th;
                            }
                            throw cause;
                        }
                    } catch (Throwable th2) {
                        Throwable cause2 = th2.getCause();
                        if (cause2 == null) {
                            throw th2;
                        }
                        throw cause2;
                    }
                } catch (Throwable th3) {
                    Throwable cause3 = th3.getCause();
                    if (cause3 == null) {
                        throw th3;
                    }
                    throw cause3;
                }
            } else {
                int i9 = artificialStackFrames.IsEnabledMessage;
                try {
                    Object[] objArr5 = {Integer.valueOf(FlutterError[i2 + i9])};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(749395485);
                    if (objColorUtils4 == null) {
                        byte b5 = (byte) 0;
                        byte b6 = b5;
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getScrollBarSize() >> 8) + 46918), 1682 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 33 - View.resolveSizeAndState(0, 0, 0), -686210087, false, $$e(b5, b6, b6), new Class[]{Integer.TYPE});
                    }
                    Object[] objArr6 = {Long.valueOf(((Long) ((Method) objColorUtils4).invoke(null, objArr5)).longValue()), Long.valueOf(i9), Long.valueOf(IsEnabledMessageCompanion), Integer.valueOf(c)};
                    Object objColorUtils5 = ICustomTabsService.ColorUtils(1912295340);
                    if (objColorUtils5 == null) {
                        byte b7 = (byte) 0;
                        byte b8 = (byte) (b7 + 1);
                        objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - MotionEvent.axisFromString("")), 2637 - TextUtils.lastIndexOf("", '0'), 42 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), -1974939032, false, $$e(b7, b8, (byte) (b8 - 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                    }
                    jArr[i9] = ((Long) ((Method) objColorUtils5).invoke(null, objArr6)).longValue();
                    Object[] objArr7 = {artificialStackFrames, artificialStackFrames};
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(1612511129);
                    if (objColorUtils6 == null) {
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), 5125 - (ViewConfiguration.getEdgeSlop() >> 16), 79 - KeyEvent.getDeadChar(0, 0), -1683002787, false, "d", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils6).invoke(null, objArr7);
                    i3 = 2;
                } catch (Throwable th4) {
                    Throwable cause4 = th4.getCause();
                    if (cause4 == null) {
                        throw th4;
                    }
                    throw cause4;
                }
            }
        }
        char[] cArr = new char[i];
        artificialStackFrames.IsEnabledMessage = 0;
        while (artificialStackFrames.IsEnabledMessage < i) {
            int i10 = $11 + 59;
            $10 = i10 % 128;
            int i11 = i10 % 2;
            cArr[artificialStackFrames.IsEnabledMessage] = (char) jArr[artificialStackFrames.IsEnabledMessage];
            Object[] objArr8 = {artificialStackFrames, artificialStackFrames};
            Object objColorUtils7 = ICustomTabsService.ColorUtils(1612511129);
            if (objColorUtils7 == null) {
                objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) View.combineMeasuredStates(0, 0), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 5125, Color.argb(0, 0, 0, 0) + 79, -1683002787, false, "d", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils7).invoke(null, objArr8);
        }
        objArr[0] = new String(cArr);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
            int trimmedLength = TextUtils.getTrimmedLength("") + 872;
            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0') + 36;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[34]), (byte) (-bArr[18]), bArr[15], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, trimmedLength, iIndexOf, 573025130, false, (String) objArr2[0], null);
        }
        Object obj = null;
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_shift_shortcut_label).substring(0, 6).codePointAt(3) - 80, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_desc_quiz_before).substring(0, 10).codePointAt(6) - 37, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.st_share_sheet_link_via).substring(7, 8).length() - 1), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 14, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, (char) (45843 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            int iMyPid = (Process.myPid() >> 22) + 872;
            int iResolveSize = View.resolveSize(0, 0) + 35;
            Object[] objArr5 = new Object[1];
            a((byte) $$b, r12[15], (byte) (-$$a[23]), objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), iMyPid, iResolveSize, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cMyTid = (char) (Process.myTid() >> 22);
                int deadChar = 872 - KeyEvent.getDeadChar(0, 0);
                int edgeSlop2 = 35 - (ViewConfiguration.getEdgeSlop() >> 16);
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[15], bArr2[8], bArr2[24], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cMyTid, deadChar, edgeSlop2, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i2 = ((int[]) objArr7[2])[0];
            int i3 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_bottom_sheet_expand_description).substring(16, 17).codePointAt(0) - 1570839669;
            int i4 = (((((~((-798609984) | iCodePointAt)) | 987678074) * 398) + 1888018022) + (((~((~iCodePointAt) | (-798609984))) | 987678074) * 398)) - 2094214565;
            int i5 = (i4 << 13) ^ i4;
            int i6 = i5 ^ (i5 >>> 17);
            ((int[]) objArr[0])[0] = i6 ^ (i6 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.generic_error_no_keyguard).substring(4, 6).length() + 14, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() + 19, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 13649), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 19, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 18, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_bottom_sheet_collapse_description).substring(4, 5).codePointAt(0) + 64926), objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-653952668};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1), Process.getGidForName("") + 1189, 32 - ExpandableListView.getPackedPositionChild(0L), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -2094214565, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char cNormalizeMetaState = (char) KeyEvent.normalizeMetaState(0);
                    int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0', 0);
                    int i7 = 35 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[15], bArr3[8], bArr3[24], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cNormalizeMetaState, iLastIndexOf, i7, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), TextUtils.indexOf("", "") + 1090, TextUtils.indexOf("", "") + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    int scrollBarSize = (ViewConfiguration.getScrollBarSize() >> 8) + 872;
                    int i8 = 36 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[15], bArr4[8], bArr4[24], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, scrollBarSize, i8, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.days_text).substring(0, 1).codePointAt(0) - 78, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.expand_button_title).substring(0, 1).codePointAt(0) - 65, (char) Color.argb(0, 0, 0, 0), objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 20, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_picker_no_selection_description).substring(0, 1).length() + 21, (char) (((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 45808), objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char c = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                        int iRgb = (-16776344) - Color.rgb(0, 0, 0);
                        int iLastIndexOf2 = 34 - TextUtils.lastIndexOf("", '0');
                        Object[] objArr16 = new Object[1];
                        a((byte) $$b, r12[15], (byte) (-$$a[23]), objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c, iRgb, iLastIndexOf2, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char packedPositionChild = (char) (ExpandableListView.getPackedPositionChild(0L) + 1);
                        int iLastIndexOf3 = 871 - TextUtils.lastIndexOf("", '0');
                        int capsMode = 35 - TextUtils.getCapsMode("", 0, 0);
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a((byte) (-bArr5[34]), (byte) (-bArr5[18]), bArr5[15], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild, iLastIndexOf3, capsMode, 573025130, false, (String) objArr17[0], null);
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
        int i9 = ((int[]) objArr[3])[0];
        int i10 = ((int[]) objArr[2])[0];
        if (i10 == i9) {
            int i11 = IsEnabledMessage + 85;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i13 = ((int[]) objArr[0])[0];
            int i14 = ((int[]) objArr[2])[0];
            int i15 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int i16 = ~((AudioManager) ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getStreamMaxVolume(3);
            int i17 = ~(529583952 | i16);
            int i18 = i13 + (-1024510492) + ((i17 | 626006580) * 764) + (((~(i16 | 626006580)) | 444646720) * (-1528)) + ((985716068 | i17) * 764);
            int i19 = (i18 << 13) ^ i18;
            int i20 = i19 ^ (i19 >>> 17);
            ((int[]) objArr18[0])[0] = i20 ^ (i20 << 5);
            int i21 = IsEnabledMessage + 1;
            ColorUtils = i21 % 128;
            if (i21 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            int i22 = IsEnabledMessage + 73;
            ColorUtils = i22 % 128;
            int i23 = i22 % 2;
            int i24 = 0;
            while (i24 < strArr3.length) {
                arrayList.add(strArr3[i24]);
                i24++;
                int i25 = IsEnabledMessage + 71;
                ColorUtils = i25 % 128;
                int i26 = i25 % 2;
            }
        }
        Toast.makeText((Context) null, i10 / (((i10 - 1) * i10) % 2), 0).show();
        Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i27 = ((int[]) objArr[0])[0];
        int i28 = ((int[]) objArr[2])[0];
        int i29 = ((int[]) objArr[3])[0];
        String[] strArr4 = (String[]) objArr[1];
        int streamMaxVolume = ((AudioManager) ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getStreamMaxVolume(3);
        int i30 = ~streamMaxVolume;
        int i31 = i27 + 1278692011 + (((~((-100391842) | i30)) | (~(streamMaxVolume | 1055198691))) * 333) + (((~(streamMaxVolume | (-100391842))) | (~(i30 | 1055198691))) * 333);
        int i32 = (i31 << 13) ^ i31;
        int i33 = i32 ^ (i32 >>> 17);
        ((int[]) objArr19[0])[0] = i33 ^ (i33 << 5);
    }
}
