package com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.encoding.Base64;
import kotlin.jvm.functions.Function0;
import o.ICustomTabsService;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000b8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\r"}, d2 = {"Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/player/utils/NetworkListener;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/content/Intent;", "p1", "", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lkotlin/Function0;", "FlutterError", "Lkotlin/jvm/functions/Function0;", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {2, 2, 0})
public final class NetworkListener extends BroadcastReceiver {
    private static short[] WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public Function0<Unit> FlutterError = new Function0<Unit>() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.NetworkListener$onNetworkUnavailable$1
        public final void IsEnabledMessageCompanion() {
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Unit invoke() {
            IsEnabledMessageCompanion();
            return Unit.INSTANCE;
        }
    };

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public Function0<Unit> IsEnabledMessage = new Function0<Unit>() { // from class: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.NetworkListener$onNetworkAvailable$1
        public final void ColorUtilsCompanion() {
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Unit invoke() {
            ColorUtilsCompanion();
            return Unit.INSTANCE;
        }
    };
    private static final byte[] $$c = {88, -38, Base64.padSymbol, 112};
    private static final int $$d = 59;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {71, 51, 44, -119, 42, -46, 41, -13, 1, 10, -7, -1, -23, Ascii.CAN, Ascii.SO, 0, -18, 6, -2, -34, 44, -2, 3, -15, Ascii.CR, -5, 6, -1, 44, -3, 3, 3, -29, Ascii.US, -11, 3, 7, 38, 9, -1, 0, -15, Ascii.CR, -45, 45, 0, -3, 3};
    private static final int $$b = 111;
    private static int WakelockPlusApi = 0;
    private static int ToggleMessage = 1;
    private static int ColorUtils = -320297835;
    private static int IsEnabledMessageCompanion = 486320590;
    private static int IsEnabledMessage = -2107398658;
    private static byte[] ToggleMessageCompanion = {1, -3, 10, 32, -33, 1, -8, 8, -13, 47, 44, -78, Ascii.CR, 72, -61, -14, -13, -12, 7, -1, 4, 127, 75, 122, 79, SignedBytes.MAX_POWER_OF_TWO, 115, 88, 101, 116, 121, 72, 68, 122, 76, 71, -112, SignedBytes.MAX_POWER_OF_TWO, -119, 101, 100, -122, -120, PSSSigner.TRAILER_IMPLICIT, -108, 77, -4, -102, -76, -106, -64, 116, Ascii.ESC, 10, 116, -47, -56, 126, -60, 58, 116, -59, 56, -64, 106, -72, -72, -72, -72};

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, byte r7, int r8) {
        /*
            int r7 = r7 + 114
            int r6 = r6 + 4
            byte[] r0 = com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.NetworkListener.$$c
            int r8 = r8 * 3
            int r1 = r8 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r7
            r4 = r2
            r7 = r6
            goto L29
        L13:
            r3 = r2
        L14:
            int r6 = r6 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r3 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r3
            r3 = r5
        L29:
            int r6 = r6 + r3
            r3 = r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.NetworkListener.$$e(byte, byte, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r5, byte r6, int r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 67
            int r0 = r5 + 10
            byte[] r1 = com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.NetworkListener.$$a
            int r6 = r6 * 3
            int r6 = 36 - r6
            byte[] r0 = new byte[r0]
            int r5 = r5 + 9
            r2 = 0
            if (r1 != 0) goto L16
            r4 = r5
            r3 = r2
            goto L2a
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r0[r3] = r4
            int r6 = r6 + 1
            if (r3 != r5) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L26:
            int r3 = r3 + 1
            r4 = r1[r6]
        L2a:
            int r7 = r7 + r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.NetworkListener.a(byte, byte, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0094 A[PHI: r5
      0x0094: PHI (r5v9 byte[] A[IMMUTABLE_TYPE]) = (r5v8 byte[]), (r5v20 byte[]) binds: [B:18:0x0092, B:15:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01c3 A[PHI: r1
      0x01c3: PHI (r1v39 int) = (r1v6 int), (r1v42 int) binds: [B:43:0x01c1, B:40:0x01af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01cd A[PHI: r1
      0x01cd: PHI (r1v7 int) = (r1v6 int), (r1v42 int) binds: [B:43:0x01c1, B:40:0x01af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0284  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(short r24, int r25, byte r26, int r27, int r28, java.lang.Object[] r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 761
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pierfrancescosoffritti.androidyoutubeplayer.core.player.utils.NetworkListener.b(short, int, byte, int, int, java.lang.Object[]):void");
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context p0, Intent p1) throws Throwable {
        Object[] objArr;
        int i = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
            int deadChar = KeyEvent.getDeadChar(0, 0) + 872;
            int iGreen = Color.green(0) + 35;
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a((byte) (-bArr[23]), (byte) (-bArr[34]), (byte) (-bArr[18]), objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(longPressTimeout, deadChar, iGreen, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((short) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1), 1633743899 - Gravity.getAbsoluteGravity(0, 0), (byte) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 80), (-96) - (ViewConfiguration.getEdgeSlop() >> 16), View.MeasureSpec.getSize(0) + 267121363, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((short) (Color.argb(0, 0, 0, 0) - 94), 1633743903 + (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (byte) ((-111) - (ViewConfiguration.getPressedStateDuration() >> 16)), (-103) - View.MeasureSpec.getMode(0), 267121384 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1);
            int packedPositionType = 872 - ExpandableListView.getPackedPositionType(0L);
            int i2 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 36;
            byte b = $$a[15];
            Object[] objArr5 = new Object[1];
            a(b, r19[22], b, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, packedPositionType, i2, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char trimmedLength = (char) TextUtils.getTrimmedLength("");
                int iRgb = Color.rgb(0, 0, 0) + 16778088;
                int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0, 0) + 36;
                Object[] objArr6 = new Object[1];
                a((byte) (-$$a[18]), r0[15], r0[8], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength, iRgb, iLastIndexOf, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i3 = ((int[]) objArr7[2])[0];
            int i4 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i5 = ~iMaxMemory;
            int i6 = ((((-1941003900) + (((~(849487170 | i5)) | 1884160) * 184)) + ((iMaxMemory | 545267968) * (-184))) + ((~((-306103363) | i5)) * 184)) - 2118456392;
            int i7 = (i6 << 13) ^ i6;
            int i8 = i7 ^ (i7 >>> 17);
            ((int[]) objArr[0])[0] = i8 ^ (i8 << 5);
            int i9 = ToggleMessage + 65;
            WakelockPlusApi = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 4 % 3;
            }
        } else {
            Object[] objArr8 = new Object[1];
            b((short) (TextUtils.indexOf((CharSequence) "", '0') - 22), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1633743907, (byte) ((-31) - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), (-102) - Color.green(0), 267121399 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b((short) ((-39) - TextUtils.indexOf("", "", 0)), ImageFormat.getBitsPerPixel(0) + 1633743908, (byte) (80 - Color.green(0)), TextUtils.indexOf("", "", 0) - 102, (Process.myPid() >> 22) + 267121413, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-462331089};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.getThreadPriority(0) + 20) >> 6), 1188 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 33 - ((Process.getThreadPriority(0) + 20) >> 6), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -2118456392, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
                    int iIndexOf = 872 - TextUtils.indexOf("", "", 0);
                    int iAxisFromString = 34 - MotionEvent.axisFromString("");
                    Object[] objArr12 = new Object[1];
                    a((byte) (-$$a[18]), r13[15], r13[8], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(capsMode, iIndexOf, iAxisFromString, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getTapTimeout() >> 16), 1090 - TextUtils.getOffsetAfter("", 0), (ViewConfiguration.getLongPressTimeout() >> 16) + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char size = (char) View.MeasureSpec.getSize(0);
                    int i11 = 873 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                    int iBlue = 35 - Color.blue(0);
                    byte[] bArr2 = $$a;
                    byte b2 = (byte) (-bArr2[18]);
                    byte b3 = bArr2[15];
                    byte b4 = bArr2[8];
                    Object[] objArr14 = new Object[1];
                    a(b2, b3, b4, objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(size, i11, iBlue, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b((short) View.MeasureSpec.getSize(0), 1633743899 + View.resolveSizeAndState(0, 0, 0), (byte) (Color.argb(0, 0, 0, 0) - 79), (-95) - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 267121363 + (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b((short) (View.MeasureSpec.getSize(0) - 94), 1633743904 + TextUtils.lastIndexOf("", '0', 0, 0), (byte) ((-111) - (Process.myPid() >> 22)), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + SpaySdk.ERROR_INITIATION_FAIL, Process.getGidForName("") + 267121385, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        int iResolveSizeAndState = 872 - View.resolveSizeAndState(0, 0, 0);
                        int edgeSlop = 35 - (ViewConfiguration.getEdgeSlop() >> 16);
                        byte b5 = $$a[15];
                        Object[] objArr17 = new Object[1];
                        a(b5, r12[22], b5, objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), iResolveSizeAndState, edgeSlop, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char size2 = (char) View.MeasureSpec.getSize(0);
                        int i12 = 873 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                        int i13 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 34;
                        byte[] bArr3 = $$a;
                        Object[] objArr18 = new Object[1];
                        a((byte) (-bArr3[23]), (byte) (-bArr3[34]), (byte) (-bArr3[18]), objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(size2, i12, i13, 573025130, false, (String) objArr18[0], null);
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
        if (i15 == i14) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i16 = ((int[]) objArr[0])[0];
            int i17 = ((int[]) objArr[2])[0];
            int i18 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i19 = ~iIdentityHashCode;
            int i20 = i16 + 194518346 + (((~(i19 | 981798248)) | (-987749757) | (~((-167840777) | iIdentityHashCode))) * 717) + (((~(iIdentityHashCode | 981798248)) | (~(i19 | (-167840777))) | (-987749757)) * 717);
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr19[0])[0] = i22 ^ (i22 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr3 = (String[]) objArr[1];
            if (strArr3 != null) {
                int i23 = 0;
                while (i23 < strArr3.length) {
                    int i24 = ToggleMessage + 111;
                    WakelockPlusApi = i24 % 128;
                    if (i24 % 2 != 0) {
                        arrayList.add(strArr3[i23]);
                        i23 += 123;
                    } else {
                        arrayList.add(strArr3[i23]);
                        i23++;
                    }
                }
            }
            int[] iArr = new int[i15];
            int i25 = i15 - 1;
            iArr[i25] = 1;
            Toast.makeText((Context) null, iArr[((i15 * i25) % 2) - 1], 1).show();
            Object[] objArr20 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i26 = ((int[]) objArr[0])[0];
            int i27 = ((int[]) objArr[2])[0];
            int i28 = ((int[]) objArr[3])[0];
            String[] strArr4 = (String[]) objArr[1];
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i29 = i26 + (-1781885596) + (((~((-831654321) | iIdentityHashCode2)) | 323936212) * (-366)) + (((~(iIdentityHashCode2 | (-546308129))) | 38590020) * 366);
            int i30 = (i29 << 13) ^ i29;
            int i31 = i30 ^ (i30 >>> 17);
            ((int[]) objArr20[0])[0] = i31 ^ (i31 << 5);
        }
        Utils utils = Utils.INSTANCE;
        if (Utils.ColorUtilsCompanion(p0)) {
            this.IsEnabledMessage.invoke();
        } else {
            this.FlutterError.invoke();
        }
    }
}
