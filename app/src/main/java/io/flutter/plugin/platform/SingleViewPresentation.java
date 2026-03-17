package io.flutter.plugin.platform;

import android.app.AlertDialog;
import android.app.Presentation;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.MutableContextWrapper;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Display;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.Toast;
import br.com.rico.mobile.R;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.flutter.Log;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import o.ICustomTabsService;
import o.ToggleMessage;

/* JADX INFO: loaded from: classes5.dex */
class SingleViewPresentation extends Presentation {
    private static final String TAG = "PlatformViewsController";
    private final AccessibilityEventsDelegate accessibilityEventsDelegate;
    private FrameLayout container;
    private final View.OnFocusChangeListener focusChangeListener;
    private final Context outerContext;
    private AccessibilityDelegatingFrameLayout rootView;
    private boolean startFocused;
    private final PresentationState state;
    private int viewId;

    static class PresentationState {
        private SingleViewFakeWindowViewGroup fakeWindowViewGroup;
        private PlatformView platformView;
        private WindowManagerHandler windowManagerHandler;

        PresentationState() {
        }
    }

    static class ImmContext extends ContextWrapper {
        private final InputMethodManager inputMethodManager;
        private static final byte[] $$c = {Ascii.CAN, -89, -40, -119};
        private static final int $$d = 29;
        private static int $10 = 0;
        private static int $11 = 1;
        private static final byte[] $$a = {19, -119, -37, -89, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
        private static final int $$b = 136;
        private static int IsEnabledMessage = 0;
        private static int ColorUtilsCompanion = 1;
        private static long FlutterError = 8251954803670081447L;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0029). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$e(byte r6, short r7, short r8) {
            /*
                int r7 = r7 + 4
                int r6 = r6 * 4
                int r6 = r6 + 109
                byte[] r0 = io.flutter.plugin.platform.SingleViewPresentation.ImmContext.$$c
                int r8 = r8 * 2
                int r1 = r8 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L14
                r3 = r7
                r4 = r2
                goto L29
            L14:
                r3 = r2
            L15:
                int r7 = r7 + 1
                byte r4 = (byte) r6
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r8) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L24:
                r3 = r0[r7]
                r5 = r3
                r3 = r7
                r7 = r5
            L29:
                int r7 = -r7
                int r6 = r6 + r7
                r7 = r3
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugin.platform.SingleViewPresentation.ImmContext.$$e(byte, short, short):java.lang.String");
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void a(int r6, byte r7, int r8, java.lang.Object[] r9) {
            /*
                byte[] r0 = io.flutter.plugin.platform.SingleViewPresentation.ImmContext.$$a
                int r7 = r7 * 3
                int r7 = r7 + 67
                int r8 = 25 - r8
                int r6 = r6 * 3
                int r6 = 36 - r6
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L15
                r7 = r6
                r4 = r8
                r3 = r2
                goto L2c
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r7
                r1[r3] = r4
                int r6 = r6 + 1
                int r3 = r3 + 1
                if (r3 != r8) goto L27
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L27:
                r4 = r0[r6]
                r5 = r7
                r7 = r6
                r6 = r5
            L2c:
                int r4 = -r4
                int r6 = r6 + r4
                r5 = r7
                r7 = r6
                r6 = r5
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugin.platform.SingleViewPresentation.ImmContext.a(int, byte, int, java.lang.Object[]):void");
        }

        private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
            int i2 = 2 % 2;
            ToggleMessage toggleMessage = new ToggleMessage();
            toggleMessage.IsEnabledMessage = i;
            int length = cArr.length;
            long[] jArr = new long[length];
            toggleMessage.IsEnabledMessageCompanion = 0;
            int i3 = $11 + 93;
            $10 = i3 % 128;
            int i4 = i3 % 2;
            while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
                int i5 = $11 + 109;
                $10 = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = toggleMessage.IsEnabledMessageCompanion;
                    try {
                        Object[] objArr2 = {Integer.valueOf(cArr[toggleMessage.IsEnabledMessageCompanion]), toggleMessage, toggleMessage};
                        Object objColorUtils = ICustomTabsService.ColorUtils(1141310207);
                        if (objColorUtils == null) {
                            byte b = (byte) 0;
                            byte b2 = (byte) (b - 1);
                            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (56295 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1))), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1480, 36 - Drawable.resolveOpacity(0, 0), -1078681797, false, $$e(b, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                        }
                        jArr[i6] = ((Long) ((Method) objColorUtils).invoke(null, objArr2)).longValue() ^ (FlutterError | (-6171705376137800136L));
                        Object[] objArr3 = {toggleMessage, toggleMessage};
                        Object objColorUtils2 = ICustomTabsService.ColorUtils(-77753429);
                        if (objColorUtils2 == null) {
                            char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0'));
                            int iGreen = 703 - Color.green(0);
                            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0') + 36;
                            byte b3 = (byte) ($$d & 3);
                            byte b4 = (byte) (-b3);
                            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iGreen, iIndexOf, 15601263, false, $$e(b3, b4, (byte) (b4 + 1)), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objColorUtils2).invoke(null, objArr3);
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    int i7 = toggleMessage.IsEnabledMessageCompanion;
                    Object[] objArr4 = {Integer.valueOf(cArr[toggleMessage.IsEnabledMessageCompanion]), toggleMessage, toggleMessage};
                    Object objColorUtils3 = ICustomTabsService.ColorUtils(1141310207);
                    if (objColorUtils3 == null) {
                        byte b5 = (byte) 0;
                        byte b6 = (byte) (b5 - 1);
                        objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (56295 - KeyEvent.keyCodeFromString("")), 1480 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), (Process.myTid() >> 22) + 36, -1078681797, false, $$e(b5, b6, (byte) (b6 + 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                    }
                    jArr[i7] = ((Long) ((Method) objColorUtils3).invoke(null, objArr4)).longValue() ^ (FlutterError ^ (-6171705376137800136L));
                    Object[] objArr5 = {toggleMessage, toggleMessage};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(-77753429);
                    if (objColorUtils4 == null) {
                        char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                        int defaultSize = View.getDefaultSize(0, 0) + 703;
                        int iGreen2 = Color.green(0) + 35;
                        byte b7 = (byte) ($$d & 3);
                        byte b8 = (byte) (-b7);
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, defaultSize, iGreen2, 15601263, false, $$e(b7, b8, (byte) (b8 + 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils4).invoke(null, objArr5);
                }
            }
            char[] cArr2 = new char[length];
            toggleMessage.IsEnabledMessageCompanion = 0;
            while (toggleMessage.IsEnabledMessageCompanion < cArr.length) {
                cArr2[toggleMessage.IsEnabledMessageCompanion] = (char) jArr[toggleMessage.IsEnabledMessageCompanion];
                Object[] objArr6 = {toggleMessage, toggleMessage};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-77753429);
                if (objColorUtils5 == null) {
                    char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                    int packedPositionGroup = 703 - ExpandableListView.getPackedPositionGroup(0L);
                    int iAxisFromString = MotionEvent.axisFromString("") + 36;
                    byte b9 = (byte) ($$d & 3);
                    byte b10 = (byte) (-b9);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarSize, packedPositionGroup, iAxisFromString, 15601263, false, $$e(b9, b10, (byte) (b10 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils5).invoke(null, objArr6);
            }
            objArr[0] = new String(cArr2);
        }

        ImmContext(Context context) {
            this(context, null);
        }

        private ImmContext(Context context, InputMethodManager inputMethodManager) {
            super(context);
            this.inputMethodManager = inputMethodManager == null ? (InputMethodManager) context.getSystemService("input_method") : inputMethodManager;
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public Object getSystemService(String str) {
            return "input_method".equals(str) ? this.inputMethodManager : super.getSystemService(str);
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public Context createDisplayContext(Display display) {
            return new ImmContext(super.createDisplayContext(display), this.inputMethodManager);
        }

        @Override // android.content.ContextWrapper
        public void attachBaseContext(Context context) throws Throwable {
            Object[] objArr;
            int i = 2 % 2;
            super.attachBaseContext(context);
            Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
            if (objColorUtils == null) {
                char c = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                int iAxisFromString = 871 - MotionEvent.axisFromString("");
                int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 35;
                byte[] bArr = $$a;
                Object[] objArr2 = new Object[1];
                a(bArr[34], bArr[18], bArr[15], objArr2);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, iAxisFromString, fadingEdgeLength, 573025130, false, (String) objArr2[0], null);
            }
            long j = ((Field) objColorUtils).getLong(null);
            Object[] objArr3 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(10) + 8980, new char[]{18942, 27250, 3837, 9060, 51196, 63609, 40169, 45348, 21992, 30327, 10927, 53101, 58306, 33867, 47297, 23895, 29122, 4719, 14021, 60233, 36800, 41035}, objArr3);
            Class<?> cls = Class.forName((String) objArr3[0]);
            Object[] objArr4 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(2) + 46543, new char[]{18938, 64526, 8708, 26648, 40472, 50187, 2581, 45094, 58898, 11291, 21009, 38964, 52778, 29739, 47660}, objArr4);
            long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
            Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
            if (objColorUtils2 == null) {
                char c2 = (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
                int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 872;
                int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0) + 36;
                byte[] bArr2 = $$a;
                Object[] objArr5 = new Object[1];
                a(bArr2[29], bArr2[15], bArr2[23], objArr5);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c2, maximumDrawingCacheSize, iIndexOf, -1719256914, false, (String) objArr5[0], null);
            }
            if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
                int i2 = IsEnabledMessage + 9;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils3 == null) {
                    char c3 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    int packedPositionGroup = 872 - ExpandableListView.getPackedPositionGroup(0L);
                    int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 35;
                    byte[] bArr3 = $$a;
                    byte b = bArr3[15];
                    byte b2 = bArr3[11];
                    byte b3 = bArr3[7];
                    Object[] objArr6 = new Object[1];
                    a(b, b2, b3, objArr6);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c3, packedPositionGroup, absoluteGravity, 1224434860, false, (String) objArr6[0], null);
                }
                Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
                objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                int i4 = ((int[]) objArr7[2])[0];
                int i5 = ((int[]) objArr7[3])[0];
                String[] strArr = (String[]) objArr7[1];
                int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(13) + 1321884642;
                int i6 = ~iCodePointAt;
                int i7 = (((-772642228) + (((~((-703584788) | i6)) | (~((-452005746) | iCodePointAt))) * (-370))) + ((((~(iCodePointAt | (-703584788))) | (~(i6 | (-452005746)))) | (-1006624628)) * (-370))) - 1962066004;
                int i8 = (i7 << 13) ^ i7;
                int i9 = i8 ^ (i8 >>> 17);
                ((int[]) objArr[0])[0] = i9 ^ (i9 << 5);
            } else {
                Object[] objArr8 = new Object[1];
                b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.abc_menu_meta_shortcut_label).substring(0, 5).length() + 43536, new char[]{18933, 58347, 7619, 47041, 57829, 7066, 46464, 61282, 6480, 45836, 60702, 1793, 45328, 60154, 1244, 48841}, objArr8);
                Class<?> cls2 = Class.forName((String) objArr8[0]);
                Object[] objArr9 = new Object[1];
                b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(10) + 48020, new char[]{18934, 62968, 12796, 32248, 47591, 58873, 8697, 28147, 43471, 54757, 4594, 24022, 39416, 50647, 465, 19927}, objArr9);
                int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
                try {
                    Object[] objArr10 = {800010991};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                    if (objColorUtils4 == null) {
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 1188 - View.MeasureSpec.makeMeasureSpec(0, 0), 33 - (Process.myTid() >> 22), 1316315053, false, null, new Class[]{Integer.TYPE});
                    }
                    Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 1121858900, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                    Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                    if (objColorUtils5 == null) {
                        char cRed = (char) Color.red(0);
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 873;
                        int size = View.MeasureSpec.getSize(0) + 35;
                        byte[] bArr4 = $$a;
                        Object[] objArr12 = new Object[1];
                        a(bArr4[15], bArr4[11], bArr4[7], objArr12);
                        objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cRed, packedPositionChild, size, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 1091 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 52 - View.resolveSize(0, 0)), Boolean.TYPE});
                    }
                    objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                    if (objColorUtils6 == null) {
                        char cRgb = (char) (Color.rgb(0, 0, 0) + 16777216);
                        int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 872;
                        int iRgb = (-16777181) - Color.rgb(0, 0, 0);
                        byte[] bArr5 = $$a;
                        Object[] objArr13 = new Object[1];
                        a(bArr5[15], bArr5[11], bArr5[7], objArr13);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cRgb, iResolveSizeAndState, iRgb, 1224434860, false, (String) objArr13[0], null);
                    }
                    ((Field) objColorUtils6).set(null, objArr);
                    try {
                        Object[] objArr14 = new Object[1];
                        b((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 9091, new char[]{18942, 27250, 3837, 9060, 51196, 63609, 40169, 45348, 21992, 30327, 10927, 53101, 58306, 33867, 47297, 23895, 29122, 4719, 14021, 60233, 36800, 41035}, objArr14);
                        Class<?> cls3 = Class.forName((String) objArr14[0]);
                        Object[] objArr15 = new Object[1];
                        b((ViewConfiguration.getScrollBarSize() >> 8) + 46589, new char[]{18938, 64526, 8708, 26648, 40472, 50187, 2581, 45094, 58898, 11291, 21009, 38964, 52778, 29739, 47660}, objArr15);
                        long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                        Long lValueOf = Long.valueOf(jLongValue2);
                        Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                        if (objColorUtils7 == null) {
                            char doubleTapTimeout = (char) (ViewConfiguration.getDoubleTapTimeout() >> 16);
                            int absoluteGravity2 = 872 - Gravity.getAbsoluteGravity(0, 0);
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0) + 35;
                            byte[] bArr6 = $$a;
                            Object[] objArr16 = new Object[1];
                            a(bArr6[29], bArr6[15], bArr6[23], objArr16);
                            objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, absoluteGravity2, iMakeMeasureSpec, -1719256914, false, (String) objArr16[0], null);
                        }
                        ((Field) objColorUtils7).set(null, lValueOf);
                        Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                        Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                        if (objColorUtils8 == null) {
                            char packedPositionChild2 = (char) (ExpandableListView.getPackedPositionChild(0L) + 1);
                            int maximumDrawingCacheSize2 = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 872;
                            int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 35;
                            byte[] bArr7 = $$a;
                            Object[] objArr17 = new Object[1];
                            a(bArr7[34], bArr7[18], bArr7[15], objArr17);
                            objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionChild2, maximumDrawingCacheSize2, threadPriority, 573025130, false, (String) objArr17[0], null);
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
            if (i11 == i10) {
                Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
                int i12 = ((int[]) objArr[0])[0];
                int i13 = ((int[]) objArr[2])[0];
                int i14 = ((int[]) objArr[3])[0];
                String[] strArr2 = (String[]) objArr[1];
                int i15 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getDisplayMetrics().widthPixels;
                int i16 = 1737346580 + (((~((-34189831) | i15)) | 557056 | (~(1121400702 | i15))) * (-754));
                int i17 = ~((-557057) | i15);
                int i18 = ~i15;
                int i19 = i12 + i16 + ((i17 | (~(1121957758 | i18))) * (-754)) + ((i18 | (-34189831)) * 754);
                int i20 = (i19 << 13) ^ i19;
                int i21 = i20 ^ (i20 >>> 17);
                ((int[]) objArr18[0])[0] = i21 ^ (i21 << 5);
                return;
            }
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr[1];
            if (strArr3 != null) {
                int i22 = ColorUtilsCompanion + 93;
                IsEnabledMessage = i22 % 128;
                int i23 = i22 % 2;
                for (String str : strArr3) {
                    arrayList.add(str);
                }
            }
            int[] iArr = new int[i11];
            int i24 = i11 - 1;
            iArr[i24] = 1;
            Toast.makeText((Context) null, iArr[((i11 * i24) % 2) - 1], 1).show();
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i25 = ((int[]) objArr[0])[0];
            int i26 = ((int[]) objArr[2])[0];
            int i27 = ((int[]) objArr[3])[0];
            String[] strArr4 = (String[]) objArr[1];
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i28 = i25 + ((((-265095740) + (((~((-247768479) | iUptimeMillis)) | 100925830) * 1504)) + ((~(iUptimeMillis | (-146842649))) * (-1504))) - 47906688);
            int i29 = (i28 << 13) ^ i28;
            int i30 = i29 ^ (i29 >>> 17);
            ((int[]) objArr19[0])[0] = i30 ^ (i30 << 5);
            int i31 = ColorUtilsCompanion + 45;
            IsEnabledMessage = i31 % 128;
            if (i31 % 2 != 0) {
                int i32 = 2 / 0;
            }
        }
    }

    public SingleViewPresentation(Context context, Display display, PlatformView platformView, AccessibilityEventsDelegate accessibilityEventsDelegate, int i, View.OnFocusChangeListener onFocusChangeListener) {
        super(new ImmContext(context), display);
        this.startFocused = false;
        this.accessibilityEventsDelegate = accessibilityEventsDelegate;
        this.viewId = i;
        this.focusChangeListener = onFocusChangeListener;
        this.outerContext = context;
        PresentationState presentationState = new PresentationState();
        this.state = presentationState;
        presentationState.platformView = platformView;
        getWindow().setFlags(8, 8);
        getWindow().setType(2030);
    }

    static class PresentationContext extends ContextWrapper {
        private final Context flutterAppWindowContext;
        private WindowManager windowManager;
        private final WindowManagerHandler windowManagerHandler;
        private static final byte[] $$c = {81, -48, -90, 59};
        private static final int $$d = 205;
        private static int $10 = 0;
        private static int $11 = 1;
        private static final byte[] $$a = {101, 111, 86, -102, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
        private static final int $$b = 95;
        private static int IsEnabledMessage = 0;
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion = -1358414375;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$e(int r6, byte r7, byte r8) {
            /*
                int r7 = r7 * 2
                int r7 = 4 - r7
                int r8 = r8 * 2
                int r8 = 1 - r8
                int r6 = r6 * 3
                int r6 = r6 + 70
                byte[] r0 = io.flutter.plugin.platform.SingleViewPresentation.PresentationContext.$$c
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L16
                r3 = r8
                r5 = r2
                goto L26
            L16:
                r3 = r2
            L17:
                byte r4 = (byte) r6
                int r5 = r3 + 1
                r1[r3] = r4
                if (r5 != r8) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L24:
                r3 = r0[r7]
            L26:
                int r7 = r7 + 1
                int r6 = r6 + r3
                r3 = r5
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugin.platform.SingleViewPresentation.PresentationContext.$$e(int, byte, byte):java.lang.String");
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002e). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void a(byte r6, byte r7, int r8, java.lang.Object[] r9) {
            /*
                int r7 = r7 * 3
                int r7 = 36 - r7
                int r0 = 25 - r8
                int r6 = r6 * 3
                int r6 = 73 - r6
                byte[] r1 = io.flutter.plugin.platform.SingleViewPresentation.PresentationContext.$$a
                byte[] r0 = new byte[r0]
                int r8 = 24 - r8
                r2 = 0
                if (r1 != 0) goto L16
                r3 = r7
                r4 = r2
                goto L2e
            L16:
                r3 = r2
            L17:
                int r7 = r7 + 1
                byte r4 = (byte) r6
                r0[r3] = r4
                int r4 = r3 + 1
                if (r3 != r8) goto L28
                java.lang.String r6 = new java.lang.String
                r6.<init>(r0, r2)
                r9[r2] = r6
                return
            L28:
                r3 = r1[r7]
                r5 = r7
                r7 = r6
                r6 = r3
                r3 = r5
            L2e:
                int r6 = r6 + r7
                r7 = r3
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugin.platform.SingleViewPresentation.PresentationContext.a(byte, byte, int, java.lang.Object[]):void");
        }

        private WindowManager getWindowManager() {
            if (this.windowManager == null) {
                this.windowManager = this.windowManagerHandler;
            }
            return this.windowManager;
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0171  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0172  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void b(int r23, boolean r24, int r25, int r26, char[] r27, java.lang.Object[] r28) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 380
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugin.platform.SingleViewPresentation.PresentationContext.b(int, boolean, int, int, char[], java.lang.Object[]):void");
        }

        PresentationContext(Context context, WindowManagerHandler windowManagerHandler, Context context2) {
            super(context);
            this.windowManagerHandler = windowManagerHandler;
            this.flutterAppWindowContext = context2;
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public Object getSystemService(String str) {
            if ("window".equals(str)) {
                if (isCalledFromAlertDialog()) {
                    return this.flutterAppWindowContext.getSystemService(str);
                }
                return getWindowManager();
            }
            return super.getSystemService(str);
        }

        private boolean isCalledFromAlertDialog() {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            for (int i = 0; i < stackTrace.length && i < 11; i++) {
                if (stackTrace[i].getClassName().equals(AlertDialog.class.getCanonicalName()) && stackTrace[i].getMethodName().equals("<init>")) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.content.ContextWrapper
        public void attachBaseContext(Context context) throws Throwable {
            Object[] objArr;
            int i = 2 % 2;
            super.attachBaseContext(context);
            Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
            if (objColorUtils == null) {
                char gidForName = (char) ((-1) - Process.getGidForName(""));
                int iLastIndexOf = TextUtils.lastIndexOf("", '0') + 873;
                int modifierMetaStateMask = 34 - ((byte) KeyEvent.getModifierMetaStateMask());
                byte[] bArr = $$a;
                byte b = bArr[15];
                Object[] objArr2 = new Object[1];
                a(b, (byte) (-bArr[34]), b, objArr2);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(gidForName, iLastIndexOf, modifierMetaStateMask, 573025130, false, (String) objArr2[0], null);
            }
            long j = ((Field) objColorUtils).getLong(null);
            Object[] objArr3 = new Object[1];
            b(21 - MotionEvent.axisFromString(""), false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(16) - 100, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 249, new char[]{17, 2, '\n', 65504, '\t', '\f', 0, '\b', 65534, 11, 1, 15, '\f', 6, 1, 65483, '\f', 16, 65483, 65520, 22, 16}, objArr3);
            Class<?> cls = Class.forName((String) objArr3[0]);
            Object[] objArr4 = new Object[1];
            b(15 - TextUtils.getTrimmedLength(""), false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 30, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 217, new char[]{5, '\r', 2, 6, 65534, 65534, 5, 65530, '\t', '\f', 65534, 65533, 65515, 65534, 65530}, objArr4);
            long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
            Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
            if (objColorUtils2 == null) {
                char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                int bitsPerPixel = 871 - ImageFormat.getBitsPerPixel(0);
                int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0) + 36;
                byte[] bArr2 = $$a;
                Object[] objArr5 = new Object[1];
                a((byte) (-bArr2[18]), bArr2[22], (byte) (-bArr2[23]), objArr5);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, bitsPerPixel, iIndexOf, -1719256914, false, (String) objArr5[0], null);
            }
            if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils3 == null) {
                    char c = (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
                    int doubleTapTimeout = 872 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    int windowTouchSlop = 35 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                    byte[] bArr3 = $$a;
                    Object[] objArr6 = new Object[1];
                    a(bArr3[8], bArr3[15], bArr3[24], objArr6);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(c, doubleTapTimeout, windowTouchSlop, 1224434860, false, (String) objArr6[0], null);
                }
                Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
                objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
                int i2 = ((int[]) objArr7[2])[0];
                int i3 = ((int[]) objArr7[3])[0];
                String[] strArr = (String[]) objArr7[1];
                int iIdentityHashCode = System.identityHashCode(this);
                int i4 = ~iIdentityHashCode;
                int i5 = (((1617556920 + (((~((-482917996) | i4)) | 672672537) * (-90))) + (((~((-482917996) | iIdentityHashCode)) | (-1020837756)) * (-45))) + ((((~(iIdentityHashCode | (-672672538))) | (-482917996)) | (~(i4 | 672672537))) * 45)) - 851438859;
                int i6 = (i5 << 13) ^ i5;
                int i7 = i6 ^ (i6 >>> 17);
                ((int[]) objArr[0])[0] = i7 ^ (i7 << 5);
            } else {
                Object[] objArr8 = new Object[1];
                b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 2, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.use_biometric_label).substring(0, 2).codePointAt(0) - 73, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.biometric_prompt_message).substring(0, 4).codePointAt(1) + 132, new char[]{65484, '\n', 65535, '\f', 5, 65484, 65521, 23, 17, 18, 3, 11, '\b', 65535, 20, 65535}, objArr8);
                Class<?> cls2 = Class.forName((String) objArr8[0]);
                Object[] objArr9 = new Object[1];
                b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_range_picker_scroll_to_next_month).substring(6, 8).codePointAt(1) - 100, true, TextUtils.getCapsMode("", 0, 0) + 2, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_date_input_invalid_year_range).substring(11, 12).length() + 250, new char[]{65534, 3, 65535, 65534, '\t', 65501, 2, '\r', 65531, 65506, 19, 14, 3, 14, '\b', 65535}, objArr9);
                int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
                try {
                    Object[] objArr10 = {-1095105198};
                    Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                    if (objColorUtils4 == null) {
                        objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) Gravity.getAbsoluteGravity(0, 0), 1187 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 33 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 1316315053, false, null, new Class[]{Integer.TYPE});
                    }
                    Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -851438859, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                    Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                    if (objColorUtils5 == null) {
                        char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
                        int doubleTapTimeout2 = 872 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                        int iMakeMeasureSpec = 35 - View.MeasureSpec.makeMeasureSpec(0, 0);
                        byte[] bArr4 = $$a;
                        Object[] objArr12 = new Object[1];
                        a(bArr4[8], bArr4[15], bArr4[24], objArr12);
                        objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(capsMode, doubleTapTimeout2, iMakeMeasureSpec, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 1090 - ExpandableListView.getPackedPositionType(0L), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 52), Boolean.TYPE});
                    }
                    Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                    if (objColorUtils6 == null) {
                        char c2 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int mirror = AndroidCharacter.getMirror('0') + 824;
                        int threadPriority = 35 - ((Process.getThreadPriority(0) + 20) >> 6);
                        byte[] bArr5 = $$a;
                        Object[] objArr14 = new Object[1];
                        a(bArr5[8], bArr5[15], bArr5[24], objArr14);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c2, mirror, threadPriority, 1224434860, false, (String) objArr14[0], null);
                    }
                    ((Field) objColorUtils6).set(null, objArr13);
                    try {
                        Object[] objArr15 = new Object[1];
                        b((ViewConfiguration.getLongPressTimeout() >> 16) + 22, false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(R.string.m3c_search_bar_search).substring(1, 2).codePointAt(0) - 93, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 213, new char[]{17, 2, '\n', 65504, '\t', '\f', 0, '\b', 65534, 11, 1, 15, '\f', 6, 1, 65483, '\f', 16, 65483, 65520, 22, 16}, objArr15);
                        Class<?> cls3 = Class.forName((String) objArr15[0]);
                        Object[] objArr16 = new Object[1];
                        b(16 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), false, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length() - 13, 252 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), new char[]{5, '\r', 2, 6, 65534, 65534, 5, 65530, '\t', '\f', 65534, 65533, 65515, 65534, 65530}, objArr16);
                        long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                        Long lValueOf = Long.valueOf(jLongValue2);
                        Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                        if (objColorUtils7 == null) {
                            char scrollBarFadeDuration = (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16);
                            int windowTouchSlop2 = (ViewConfiguration.getWindowTouchSlop() >> 8) + 872;
                            int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 35;
                            byte[] bArr6 = $$a;
                            Object[] objArr17 = new Object[1];
                            a((byte) (-bArr6[18]), bArr6[22], (byte) (-bArr6[23]), objArr17);
                            objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(scrollBarFadeDuration, windowTouchSlop2, minimumFlingVelocity, -1719256914, false, (String) objArr17[0], null);
                        }
                        ((Field) objColorUtils7).set(null, lValueOf);
                        Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                        Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                        if (objColorUtils8 == null) {
                            char c3 = (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
                            int deadChar = KeyEvent.getDeadChar(0, 0) + 872;
                            int iRgb = (-16777181) - Color.rgb(0, 0, 0);
                            byte[] bArr7 = $$a;
                            byte b2 = bArr7[15];
                            Object[] objArr18 = new Object[1];
                            a(b2, (byte) (-bArr7[34]), b2, objArr18);
                            objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(c3, deadChar, iRgb, 573025130, false, (String) objArr18[0], null);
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
            int i8 = ((int[]) objArr[3])[0];
            int i9 = ((int[]) objArr[2])[0];
            if (i9 == i8) {
                Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
                int i10 = ((int[]) objArr[0])[0];
                int i11 = ((int[]) objArr[2])[0];
                int i12 = ((int[]) objArr[3])[0];
                String[] strArr2 = (String[]) objArr[1];
                int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
                int i13 = i10 + (((((~((-449236185) | r2)) | (~((-706354349) | iMaxMemory))) | (~(r2 | 706354348))) * 959) - 952894517) + (((~(iMaxMemory | 706354348)) | (~((~iMaxMemory) | (-706354349))) | (~((-449236185) | iMaxMemory))) * 959);
                int i14 = (i13 << 13) ^ i13;
                int i15 = i14 ^ (i14 >>> 17);
                ((int[]) objArr19[0])[0] = i15 ^ (i15 << 5);
                return;
            }
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr[1];
            if (strArr3 != null) {
                int i16 = IsEnabledMessage + 1;
                ColorUtils = i16 % 128;
                for (int i17 = i16 % 2 == 0 ? 1 : 0; i17 < strArr3.length; i17++) {
                    arrayList.add(strArr3[i17]);
                }
            }
            Toast.makeText((Context) null, i9 / (((i9 - 1) * i9) % 2), 0).show();
            Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i18 = ((int[]) objArr[0])[0];
            int i19 = ((int[]) objArr[2])[0];
            int i20 = ((int[]) objArr[3])[0];
            String[] strArr4 = (String[]) objArr[1];
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            int i21 = i18 + (-1717340310) + (((~((~iFreeMemory) | 708314016)) | (-985196517)) * 529) + (((~(iFreeMemory | 708314016)) | (-447276517)) * 529);
            int i22 = (i21 << 13) ^ i21;
            int i23 = i22 ^ (i22 >>> 17);
            ((int[]) objArr20[0])[0] = i23 ^ (i23 << 5);
            int i24 = ColorUtils + 55;
            IsEnabledMessage = i24 % 128;
            int i25 = i24 % 2;
        }
    }

    public SingleViewPresentation(Context context, Display display, AccessibilityEventsDelegate accessibilityEventsDelegate, PresentationState presentationState, View.OnFocusChangeListener onFocusChangeListener, boolean z) {
        super(new ImmContext(context), display);
        this.startFocused = false;
        this.accessibilityEventsDelegate = accessibilityEventsDelegate;
        this.state = presentationState;
        this.focusChangeListener = onFocusChangeListener;
        this.outerContext = context;
        getWindow().setFlags(8, 8);
        this.startFocused = z;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        if (this.state.fakeWindowViewGroup == null) {
            this.state.fakeWindowViewGroup = new SingleViewFakeWindowViewGroup(getContext());
        }
        if (this.state.windowManagerHandler == null) {
            WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
            PresentationState presentationState = this.state;
            presentationState.windowManagerHandler = new WindowManagerHandler(windowManager, presentationState.fakeWindowViewGroup);
        }
        this.container = new FrameLayout(getContext());
        PresentationContext presentationContext = new PresentationContext(getContext(), this.state.windowManagerHandler, this.outerContext);
        View view = this.state.platformView.getView();
        if (view.getContext() instanceof MutableContextWrapper) {
            ((MutableContextWrapper) view.getContext()).setBaseContext(presentationContext);
        } else {
            Log.w(TAG, "Unexpected platform view context for view ID " + this.viewId + "; some functionality may not work correctly. When constructing a platform view in the factory, ensure that the view returned from PlatformViewFactory#create returns the provided context from getContext(). If you are unable to associate the view with that context, consider using Hybrid Composition instead.");
        }
        this.container.addView(view);
        AccessibilityDelegatingFrameLayout accessibilityDelegatingFrameLayout = new AccessibilityDelegatingFrameLayout(getContext(), this.accessibilityEventsDelegate, view);
        this.rootView = accessibilityDelegatingFrameLayout;
        accessibilityDelegatingFrameLayout.addView(this.container);
        this.rootView.addView(this.state.fakeWindowViewGroup);
        view.setOnFocusChangeListener(this.focusChangeListener);
        this.rootView.setFocusableInTouchMode(true);
        if (this.startFocused) {
            view.requestFocus();
        } else {
            this.rootView.requestFocus();
        }
        setContentView(this.rootView);
    }

    public PresentationState detachState() {
        FrameLayout frameLayout = this.container;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        AccessibilityDelegatingFrameLayout accessibilityDelegatingFrameLayout = this.rootView;
        if (accessibilityDelegatingFrameLayout != null) {
            accessibilityDelegatingFrameLayout.removeAllViews();
        }
        return this.state;
    }

    public PlatformView getView() {
        return this.state.platformView;
    }

    static class AccessibilityDelegatingFrameLayout extends FrameLayout {
        private final AccessibilityEventsDelegate accessibilityEventsDelegate;
        private final View embeddedView;

        public AccessibilityDelegatingFrameLayout(Context context, AccessibilityEventsDelegate accessibilityEventsDelegate, View view) {
            super(context);
            this.accessibilityEventsDelegate = accessibilityEventsDelegate;
            this.embeddedView = view;
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.accessibilityEventsDelegate.requestSendAccessibilityEvent(this.embeddedView, view, accessibilityEvent);
        }
    }
}
