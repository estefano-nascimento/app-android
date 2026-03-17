package br.com.xpinc.xmd.domain.usecase.detection;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import com.google.android.gms.wallet.WalletConstants;
import com.google.common.base.Ascii;
import com.jakewharton.rxbinding2.widget.RxToolbar$$ExternalSyntheticLambda1;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import io.grpc.internal.ManagedChannelImpl;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanioncodec2;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0000\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/xmd/domain/usecase/detection/DetectionPreDominator;", "Lbr/com/xpinc/xmd/domain/usecase/detection/Detection;"}, k = 1, mv = {1, 7, 1})
public final class DetectionPreDominator implements Detection {
    public final DetectionDominator IsEnabledMessageCompanion;
    private static final byte[] $$c = {Ascii.US, 107, -109, -41};
    private static final int $$d = TsExtractor.TS_STREAM_TYPE_E_AC3;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {53, -18, 68, -110, -43, 45, -42, Ascii.FF, -2, -11, 6, 0, Ascii.SYN, -25, -15, -1, 17, -7, 1, 33, -45, 1, -4, Ascii.SO, -14, 4, -7, 0, -45, 2, -4, -4, Ascii.FS, -32, 10, -4, -8, -39, -10, 0, -1, Ascii.SO, -14, 44, -46, -1, 2, -4, -45, 2, -4, -4, Ascii.FS, -32, 10, -4, -8, 47, -45, 1, -4, Ascii.SO, -14, 4, -7, 0};
    private static final int $$b = 218;
    private static int WakelockPlusApiCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    private static char[] ColorUtilsCompanion = {37312, 37343, 37317, 37331, 37342, 37336, 36895, 37330, 36914, 37352, 37333, 37316, 37340, 36898, 37341, 37314, 37338, 37329, 36915};
    private static int IsEnabledMessage = -1799253919;
    private static boolean ColorUtils = true;
    private static boolean FlutterError = true;

    private static String $$e(short s, short s2, int i) {
        int i2 = i + 4;
        int i3 = (s * 3) + 117;
        byte[] bArr = $$c;
        int i4 = s2 * 2;
        byte[] bArr2 = new byte[i4 + 1];
        int i5 = -1;
        if (bArr == null) {
            i3 += -i4;
        }
        while (true) {
            i5++;
            i2++;
            bArr2[i5] = (byte) i3;
            if (i5 == i4) {
                return new String(bArr2, 0);
            }
            i3 += -bArr[i2];
        }
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~(i2 | i5);
        int i8 = ~(i5 | i3);
        int i9 = i7 | i8;
        int i10 = ~i2;
        int i11 = ~i5;
        int i12 = (~(i10 | i3)) | (~(i10 | i11)) | (~(i11 | i3));
        int i13 = ~i3;
        int i14 = i12 | (~(i13 | i2 | i5));
        int i15 = (~(i13 | i11)) | i2 | i8;
        int i16 = i2 + i5 + i4 + (1962400304 * i6) + (1167700406 * i);
        int i17 = i16 * i16;
        int i18 = ((i2 * (-1019457937)) - 559939584) + ((-1019457937) * i5) + (2001489518 * i9) + (i14 * (-2001489518)) + ((-2001489518) * i15) + (1274019840 * i4) + ((-1660944384) * i6) + ((-325058560) * i) + (867827712 * i17);
        int i19 = ((i2 * (-1629562239)) - 1134582380) + (i5 * (-1629562239)) + (i9 * (-910)) + (i14 * 910) + (i15 * 910) + (i4 * (-1629561329)) + (i6 * (-1621399344)) + (i * (-873382486)) + (i17 * 1407582208);
        return i18 + ((i19 * i19) * (-1895432192)) != 1 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, byte r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 3
            int r6 = r6 + 67
            int r0 = r8 + 10
            byte[] r1 = br.com.xpinc.xmd.domain.usecase.detection.DetectionPreDominator.$$a
            int r7 = 48 - r7
            byte[] r0 = new byte[r0]
            int r8 = r8 + 9
            r2 = 0
            if (r1 != 0) goto L15
            r6 = r7
            r4 = r8
            r3 = r2
            goto L2a
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r8) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L23:
            int r3 = r3 + 1
            r4 = r1[r7]
            r5 = r7
            r7 = r6
            r6 = r5
        L2a:
            int r4 = -r4
            int r7 = r7 + r4
            int r7 = r7 + (-1)
            int r6 = r6 + 1
            r5 = r7
            r7 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.xmd.domain.usecase.detection.DetectionPreDominator.a(int, byte, byte, java.lang.Object[]):void");
    }

    private static void b(int[] iArr, int i, byte[] bArr, char[] cArr, Object[] objArr) throws Throwable {
        int length;
        char[] cArr2;
        int i2 = 2 % 2;
        WakelockPlusApiCompanioncodec2 wakelockPlusApiCompanioncodec2 = new WakelockPlusApiCompanioncodec2();
        char[] cArr3 = ColorUtilsCompanion;
        if (cArr3 != null) {
            int i3 = $10 + 75;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
                length = cArr3.length;
                cArr2 = new char[length];
            } else {
                length = cArr3.length;
                cArr2 = new char[length];
            }
            for (int i4 = 0; i4 < length; i4++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i4])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(1327456273);
                    if (objColorUtils == null) {
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (37382 - Gravity.getAbsoluteGravity(0, 0)), (KeyEvent.getMaxKeyCode() >> 16) + 2474, (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 42, -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                    }
                    cArr2[i4] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr2;
        }
        Object[] objArr3 = {Integer.valueOf(IsEnabledMessage)};
        Object objColorUtils2 = ICustomTabsService.ColorUtils(-753343651);
        if (objColorUtils2 == null) {
            byte b = (byte) 0;
            byte b2 = b;
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (1429 - (Process.myTid() >> 22)), 574 - (ViewConfiguration.getLongPressTimeout() >> 16), 29 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 682327705, false, $$e(b, b2, (byte) (b2 - 1)), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
        if (FlutterError) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
            char[] cArr4 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr4[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr3[bArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] + i] - iIntValue);
                Object[] objArr4 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (46849 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), KeyEvent.getDeadChar(0, 0) + 74, 30 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
            }
            String str = new String(cArr4);
            int i5 = $11 + 75;
            $10 = i5 % 128;
            if (i5 % 2 == 0) {
                objArr[0] = str;
                return;
            } else {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        if (!ColorUtils) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = iArr.length;
            char[] cArr5 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr3[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion++;
            }
            objArr[0] = new String(cArr5);
            return;
        }
        wakelockPlusApiCompanioncodec2.IsEnabledMessage = cArr.length;
        char[] cArr6 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
        wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
        int i6 = $11 + 65;
        $10 = i6 % 128;
        int i7 = i6 % 2;
        while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
            cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr3[cArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
            try {
                Object[] objArr5 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (46847 - ExpandableListView.getPackedPositionChild(0L)), 75 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (ViewConfiguration.getEdgeSlop() >> 16) + 30, -349796487, false, "y", new Class[]{Object.class, Object.class});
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
        objArr[0] = new String(cArr6);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) throws Throwable {
        long j;
        int iArgb;
        int i;
        long jLongValue;
        char c;
        long j2;
        int length;
        Object[] objArr2;
        String[] strArr;
        int i2;
        String[] strArr2;
        int i3;
        DetectionPreDominator detectionPreDominator = (DetectionPreDominator) objArr[0];
        String str = (String) objArr[1];
        int i4 = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        DetectionDominator detectionDominator = detectionPreDominator.IsEnabledMessageCompanion;
        int i5 = ToggleMessageCompanion;
        int i6 = (i5 ^ 15) + ((i5 & 15) << 1);
        WakelockPlusApiCompanion = i6 % 128;
        Object obj = null;
        if (i6 % 2 != 0) {
            Object objColorUtils = ICustomTabsService.ColorUtils(1527995426);
            if (objColorUtils == null) {
                char mirror = (char) (AndroidCharacter.getMirror('0') + 1670);
                int i7 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1586;
                int iMyPid = 20 - (Process.myPid() >> 22);
                Object[] objArr3 = new Object[1];
                a(r7[18], (byte) (-$$a[9]), r7[29], objArr3);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(mirror, i7, iMyPid, -1600077338, false, (String) objArr3[0], null);
            }
            j = ((Field) objColorUtils).getLong(null);
            iArgb = Color.argb(1, 0, 0, 0);
            i = 110;
        } else {
            Object objColorUtils2 = ICustomTabsService.ColorUtils(1527995426);
            if (objColorUtils2 == null) {
                char packedPositionGroup = (char) (1718 - ExpandableListView.getPackedPositionGroup(0L));
                int iAlpha = Color.alpha(0) + 1587;
                int scrollBarSize = 20 - (ViewConfiguration.getScrollBarSize() >> 8);
                Object[] objArr4 = new Object[1];
                a(r4[18], (byte) (-$$a[9]), r4[29], objArr4);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, iAlpha, scrollBarSize, -1600077338, false, (String) objArr4[0], null);
            }
            j = ((Field) objColorUtils2).getLong(null);
            iArgb = Color.argb(0, 0, 0, 0);
            i = 127;
        }
        Object[] objArr5 = new Object[1];
        b(null, i + iArgb, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr5);
        Class<?> cls = Class.forName((String) objArr5[0]);
        int i8 = ToggleMessageCompanion;
        int i9 = ((i8 | 97) << 1) - (i8 ^ 97);
        WakelockPlusApiCompanion = i9 % 128;
        int i10 = i9 % 2;
        Object[] objArr6 = new Object[1];
        b(null, 125 - (~(-TextUtils.indexOf((CharSequence) "", '0', 0))), new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr6);
        String str2 = (String) objArr6[0];
        int i11 = ToggleMessageCompanion;
        int i12 = ((i11 | 37) << 1) - (i11 ^ 37);
        WakelockPlusApiCompanion = i12 % 128;
        Object objInvoke = i12 % 2 != 0 ? cls.getDeclaredMethod(str2, new Class[0]).invoke(null, new Object[1]) : cls.getDeclaredMethod(str2, new Class[0]).invoke(null, new Object[0]);
        int i13 = WakelockPlusApiCompanion;
        int i14 = (i13 ^ 73) + ((i13 & 73) << 1);
        ToggleMessageCompanion = i14 % 128;
        if (i14 % 2 == 0) {
            jLongValue = ((Long) objInvoke).longValue();
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1037911562);
            if (objColorUtils3 == null) {
                char mode = (char) (View.MeasureSpec.getMode(0) + 1718);
                int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 1588;
                int iNormalizeMetaState = 20 - KeyEvent.normalizeMetaState(0);
                byte b = $$a[11];
                byte b2 = b;
                Object[] objArr7 = new Object[1];
                a(b, b2, (byte) (b2 | 9), objArr7);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(mode, bitsPerPixel, iNormalizeMetaState, 965813298, false, (String) objArr7[0], null);
            }
            j2 = ((Field) objColorUtils3).getLong(null) >> 108;
            c = 'K';
        } else {
            jLongValue = ((Long) objInvoke).longValue();
            Object objColorUtils4 = ICustomTabsService.ColorUtils(-1037911562);
            if (objColorUtils4 == null) {
                char doubleTapTimeout = (char) (1718 - (ViewConfiguration.getDoubleTapTimeout() >> 16));
                int i15 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 1586;
                int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 20;
                byte b3 = $$a[11];
                byte b4 = b3;
                Object[] objArr8 = new Object[1];
                a(b3, b4, (byte) (b4 | 9), objArr8);
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(doubleTapTimeout, i15, threadPriority, 965813298, false, (String) objArr8[0], null);
            }
            long j3 = ((Field) objColorUtils4).getLong(null);
            c = '5';
            j2 = j3 << 53;
        }
        if (j == ((jLongValue - (j2 >>> c)) >> 11)) {
            Object objColorUtils5 = ICustomTabsService.ColorUtils(1355640484);
            if (objColorUtils5 == null) {
                char defaultSize = (char) (1718 - View.getDefaultSize(0, 0));
                int i16 = 1587 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                int jumpTapTimeout = 20 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                byte b5 = $$a[11];
                byte b6 = b5;
                Object[] objArr9 = new Object[1];
                a(b6, (byte) (b6 | Ascii.DC4), b5, objArr9);
                objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(defaultSize, i16, jumpTapTimeout, -1417743520, false, (String) objArr9[0], null);
            }
            Object[] objArr10 = (Object[]) ((Field) objColorUtils5).get(null);
            objArr2 = new Object[]{strArr, new int[1], new int[]{i}, new int[]{i}};
            int i17 = ((int[]) objArr10[3])[0];
            int i18 = ((int[]) objArr10[2])[0];
            String[] strArr3 = (String[]) objArr10[0];
            int iMyTid = Process.myTid();
            int i19 = ~iMyTid;
            int i20 = 1643126048 + (((~(329727177 | i19)) | 353404332) * 226) + (((~(i19 | 397917677)) | (~((-353404333) | iMyTid)) | 285213832) * PaymentManager.ERROR_ADDRESS_UPDATED_TIME_OUT) + ((~(iMyTid | 329727177)) * 113);
            int iColorUtilsCompanion = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
            int i21 = -(-(i20 * (-489)));
            int i22 = (i21 << 1) - i21;
            int i23 = ~i20;
            int i24 = i23 | ((-1) ^ i23);
            int i25 = ~iColorUtilsCompanion;
            int i26 = ((i24 & i25) | (i24 ^ i25)) * (-490);
            int i27 = (i22 & i26) + (i26 | i22);
            int i28 = ~i20;
            int i29 = ~i28;
            int i30 = ~((iColorUtilsCompanion & i28) | (i28 ^ iColorUtilsCompanion));
            int i31 = i27 + (((i30 & i29) | (i29 ^ i30)) * 490);
            int i32 = (i31 & (-490)) + (i31 | (-490));
            int iColorUtilsCompanion2 = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
            int i33 = (1534110097 & i32) | (i32 ^ 1534110097);
            int i34 = (((i32 * SpaySdk.ERROR_SDK_NOT_SUPPORTED_FOR_THIS_REGION) - 555218674) - (~(-(-((~((i33 & iColorUtilsCompanion2) | (i33 ^ iColorUtilsCompanion2))) * (-301)))))) - 1;
            int i35 = ~(((-1534110098) ^ iColorUtilsCompanion2) | ((-1534110098) & iColorUtilsCompanion2));
            int i36 = ~iColorUtilsCompanion2;
            int i37 = ~((i36 & i32) | (i36 ^ i32));
            int i38 = i34 + (((i35 & i37) | (i35 ^ i37)) * (-301));
            int i39 = (~i32) | iColorUtilsCompanion2;
            int i40 = ToggleMessageCompanion;
            int i41 = (i40 & 47) + (i40 | 47);
            WakelockPlusApiCompanion = i41 % 128;
            if (i41 % 2 != 0) {
                int i42 = ~i39;
                int i43 = i38 << (((i42 & (-1534110098)) | ((-1534110098) ^ i42)) * 301);
                int i44 = i43 / 121;
                int i45 = ((~i43) & i44) | ((~i44) & i43);
                int i46 = i45 * 76;
                int i47 = (i45 | i46) & (~(i45 & i46));
                int i48 = i47 / 5;
                ((int[]) objArr2[1])[0] = ((~i47) & i48) | ((~i48) & i47);
            } else {
                int i49 = i38 + (((~i39) | (-1534110098)) * 301);
                int i50 = (i49 << 13) ^ i49;
                int i51 = i50 >>> 17;
                int i52 = (i50 | i51) & (~(i50 & i51));
                int i53 = i52 << 5;
                ((int[]) objArr2[1])[0] = ((~i52) & i53) | ((~i53) & i52);
            }
        } else {
            if (str != null) {
                int i54 = ToggleMessageCompanion + 119;
                WakelockPlusApiCompanion = i54 % 128;
                int i55 = i54 % 2;
                length = str.length();
                int i56 = ToggleMessageCompanion;
                int i57 = (i56 & 123) + (i56 | 123);
                WakelockPlusApiCompanion = i57 % 128;
                if (i57 % 2 != 0) {
                    int i58 = 2 / 3;
                }
            } else {
                length = 0;
            }
            try {
                Object[] objArr11 = {-1558298512};
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1830341669);
                if (objColorUtils6 == null) {
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion((char) (10649 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), 1551 - TextUtils.getTrimmedLength(""), 36 - (ViewConfiguration.getPressedStateDuration() >> 16), 1767157279, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArrIsEnabledMessage$4d75375 = ManagedChannelImpl.RealChannel.AnonymousClass1.IsEnabledMessage$4d75375(length, ((Constructor) objColorUtils6).newInstance(objArr11));
                Object objColorUtils7 = ICustomTabsService.ColorUtils(1355640484);
                if (objColorUtils7 == null) {
                    char touchSlop = (char) (1718 - (ViewConfiguration.getTouchSlop() >> 8));
                    int tapTimeout = 1587 - (ViewConfiguration.getTapTimeout() >> 16);
                    int iMyTid2 = (Process.myTid() >> 22) + 20;
                    byte b7 = $$a[11];
                    byte b8 = b7;
                    Object[] objArr12 = new Object[1];
                    a(b8, (byte) (b8 | Ascii.DC4), b7, objArr12);
                    objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(touchSlop, tapTimeout, iMyTid2, -1417743520, false, (String) objArr12[0], null);
                }
                ((Field) objColorUtils7).set(null, objArrIsEnabledMessage$4d75375);
                try {
                    Object[] objArr13 = new Object[1];
                    b(null, View.resolveSize(0, 0) + 127, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr13);
                    Class<?> cls2 = Class.forName((String) objArr13[0]);
                    int i59 = -(ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                    Object[] objArr14 = new Object[1];
                    b(null, (i59 ^ 127) + ((i59 & 127) << 1), new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr14);
                    long jLongValue2 = ((Long) cls2.getDeclaredMethod((String) objArr14[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-1037911562);
                    if (objColorUtils8 == null) {
                        char capsMode = (char) (1718 - TextUtils.getCapsMode("", 0, 0));
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 1588;
                        int doubleTapTimeout2 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 20;
                        byte b9 = $$a[11];
                        byte b10 = b9;
                        Object[] objArr15 = new Object[1];
                        a(b9, b10, (byte) (b10 | 9), objArr15);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(capsMode, packedPositionChild, doubleTapTimeout2, 965813298, false, (String) objArr15[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf);
                    int i60 = WakelockPlusApiCompanion + 91;
                    ToggleMessageCompanion = i60 % 128;
                    if (i60 % 2 == 0) {
                        Long lValueOf2 = Long.valueOf(jLongValue2 << 11);
                        Object objColorUtils9 = ICustomTabsService.ColorUtils(1527995426);
                        if (objColorUtils9 == null) {
                            char packedPositionGroup2 = (char) (1718 - ExpandableListView.getPackedPositionGroup(0L));
                            int mode2 = 1587 - View.MeasureSpec.getMode(0);
                            int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 20;
                            Object[] objArr16 = new Object[1];
                            a(r8[18], (byte) (-$$a[9]), r8[29], objArr16);
                            objColorUtils9 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup2, mode2, keyRepeatDelay, -1600077338, false, (String) objArr16[0], null);
                        }
                        ((Field) objColorUtils9).set(null, lValueOf2);
                    } else {
                        Long lValueOf3 = Long.valueOf(jLongValue2 >> 11);
                        Object objColorUtils10 = ICustomTabsService.ColorUtils(1527995426);
                        if (objColorUtils10 == null) {
                            char cAlpha = (char) (1718 - Color.alpha(0));
                            int iLastIndexOf = 1586 - TextUtils.lastIndexOf("", '0', 0, 0);
                            int jumpTapTimeout2 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 20;
                            Object[] objArr17 = new Object[1];
                            a(r8[18], (byte) (-$$a[9]), r8[29], objArr17);
                            objColorUtils10 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, iLastIndexOf, jumpTapTimeout2, -1600077338, false, (String) objArr17[0], null);
                        }
                        ((Field) objColorUtils10).set(null, lValueOf3);
                    }
                    objArr2 = objArrIsEnabledMessage$4d75375;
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
        int i61 = ((int[]) objArr2[2])[0];
        int i62 = ((int[]) objArr2[3])[0];
        int i63 = ToggleMessageCompanion;
        int i64 = i63 + 15;
        WakelockPlusApiCompanion = i64 % 128;
        if (i64 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (i62 != i61) {
            ArrayList arrayList = new ArrayList();
            int i65 = WakelockPlusApiCompanion;
            int i66 = (i65 & 75) + (i65 | 75);
            ToggleMessageCompanion = i66 % 128;
            if (i66 % 2 != 0 ? (strArr = (String[]) objArr2[0]) != null : (strArr = (String[]) objArr2[1]) != null) {
                for (String str3 : strArr) {
                    arrayList.add(str3);
                    int i67 = WakelockPlusApiCompanion + 101;
                    ToggleMessageCompanion = i67 % 128;
                    int i68 = i67 % 2;
                }
            }
            throw new RuntimeException(String.valueOf(i62));
        }
        Object[] objArr18 = new Object[4];
        objArr18[1] = new int[1];
        int[] iArr = new int[1];
        objArr18[2] = iArr;
        int[] iArr2 = new int[1];
        objArr18[3] = iArr2;
        Object obj2 = objArr2[1];
        int i69 = ((int[]) obj2)[0];
        int i70 = (i63 & 35) + (i63 | 35);
        int i71 = i70 % 128;
        WakelockPlusApiCompanion = i71;
        if (i70 % 2 != 0) {
            Object obj3 = objArr2[3];
            i2 = ((int[]) obj3)[0];
            i3 = ((int[]) obj3)[1];
            strArr2 = (String[]) obj2;
        } else {
            i2 = ((int[]) objArr2[3])[0];
            int i72 = ((int[]) objArr2[2])[0];
            strArr2 = (String[]) objArr2[0];
            i3 = i72;
        }
        iArr2[0] = i2;
        iArr[0] = i3;
        objArr18[0] = strArr2;
        int i73 = (i71 & 117) + (i71 | 117);
        ToggleMessageCompanion = i73 % 128;
        int i74 = i73 % 2;
        int iMyUid = Process.myUid();
        int i75 = ((1529270390 + (((~iMyUid) | 67768581) * 1324)) + (((~(iMyUid | (-199551531))) | (~(223228685 | iMyUid))) * (-1324))) - 1036881264;
        int iColorUtilsCompanion3 = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
        int i76 = i75 * (-932);
        int i77 = ~i75;
        int i78 = ~iColorUtilsCompanion3;
        int i79 = ~(((-1) ^ i78) | i78);
        int i80 = ((i79 & i77) | (i77 ^ i79)) * (-933);
        int i81 = (i76 & i80) + (i76 | i80);
        int i82 = ~((i78 & i77) | (i77 ^ i78));
        int i83 = ~i77;
        int i84 = (i82 & i83) | (i82 ^ i83);
        int i85 = ToggleMessageCompanion + 61;
        WakelockPlusApiCompanion = i85 % 128;
        int i86 = i85 % 2;
        int i87 = i81 + (933 * i84);
        int i88 = -(-((~i75) * 933));
        int i89 = (i87 & i88) + (i88 | i87);
        int iColorUtilsCompanion4 = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
        int i90 = i89 * SpaySdk.ERROR_SDK_NOT_SUPPORTED_FOR_THIS_REGION;
        int i91 = -(-(i69 * 302));
        int i92 = (i90 ^ i91) + ((i90 & i91) << 1);
        int i93 = ToggleMessageCompanion;
        int i94 = (i93 & 115) + (i93 | 115);
        int i95 = i94 % 128;
        WakelockPlusApiCompanion = i95;
        int i96 = i94 % 2;
        int i97 = (i89 ^ i69) | (i89 & i69);
        int i98 = (-301) * (~((i97 & iColorUtilsCompanion4) | (i97 ^ iColorUtilsCompanion4)));
        int i99 = (i92 & i98) + (i92 | i98);
        int i100 = ~((~i69) | iColorUtilsCompanion4);
        int i101 = ~iColorUtilsCompanion4;
        int i102 = ~((i101 & i89) | (i101 ^ i89));
        int i103 = i99 + (((i100 & i102) | (i100 ^ i102)) * (-301));
        int i104 = ~i69;
        int i105 = ~i89;
        int i106 = ~((iColorUtilsCompanion4 & i105) | (i105 ^ iColorUtilsCompanion4));
        int i107 = -(-(((i106 & i104) | (i104 ^ i106)) * 301));
        int i108 = ((i103 | i107) << 1) - (i107 ^ i103);
        int i109 = i108 << 13;
        int i110 = (i109 | i108) & (~(i108 & i109));
        int i111 = i110 >>> 17;
        int i112 = (i110 | i111) & (~(i110 & i111));
        int i113 = i112 << 5;
        ((int[]) objArr18[1])[0] = (i112 | i113) & (~(i112 & i113));
        int i114 = i95 + 43;
        ToggleMessageCompanion = i114 % 128;
        if (i114 % 2 != 0) {
            DetectionDominator.ColorUtils(-2124437167, new Object[]{detectionDominator, str}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 2124437168, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
            return null;
        }
        DetectionDominator.ColorUtils(-2124437167, new Object[]{detectionDominator, str}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 2124437168, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.xmd.domain.usecase.detection.Detection
    public final void IsEnabledMessage(String str) throws Throwable {
        long j;
        int i;
        int i2;
        int i3;
        byte[] bArr;
        Method declaredMethod;
        Object[] objArr;
        String[] strArr;
        Class<?> cls;
        int iGreen;
        int i4;
        int i5;
        int i6 = 2 % 2;
        int i7 = WakelockPlusApiCompanion + 95;
        ToggleMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        int i9 = WakelockPlusApiCompanion + 109;
        ToggleMessageCompanion = i9 % 128;
        Object obj = null;
        if (i9 % 2 == 0) {
            Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
            if (objColorUtils == null) {
                char capsMode = (char) TextUtils.getCapsMode("", 0, 0);
                int iResolveSize = View.resolveSize(0, 0) + 872;
                int gidForName = 34 - Process.getGidForName("");
                Object[] objArr2 = new Object[1];
                a(r3[29], r3[43], (byte) (-$$a[14]), objArr2);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(capsMode, iResolveSize, gidForName, 573025130, false, (String) objArr2[0], null);
            }
            j = ((Field) objColorUtils).getLong(null);
            i = 24;
            i2 = 1;
        } else {
            Object objColorUtils2 = ICustomTabsService.ColorUtils(-644598098);
            if (objColorUtils2 == null) {
                char bitsPerPixel = (char) ((-1) - ImageFormat.getBitsPerPixel(0));
                int scrollDefaultDelay = 872 - (ViewConfiguration.getScrollDefaultDelay() >> 16);
                int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L) + 35;
                Object[] objArr3 = new Object[1];
                a(r1[29], r1[43], (byte) (-$$a[14]), objArr3);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(bitsPerPixel, scrollDefaultDelay, packedPositionGroup, 573025130, false, (String) objArr3[0], null);
            }
            j = ((Field) objColorUtils2).getLong(null);
            i = 127;
            i2 = 0;
        }
        int iIndexOf = TextUtils.indexOf("", "", i2);
        Object[] objArr4 = new Object[1];
        b(null, ((i | iIndexOf) << 1) - (i ^ iIndexOf), new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr4);
        Class<?> cls2 = Class.forName((String) objArr4[0]);
        int i10 = ToggleMessageCompanion;
        int i11 = (i10 & 101) + (i10 | 101);
        WakelockPlusApiCompanion = i11 % 128;
        if (i11 % 2 != 0) {
            i3 = 77 - (~(-(ViewConfiguration.getScrollBarFadeDuration() / 66)));
            bArr = new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116};
        } else {
            int i12 = -(-(ViewConfiguration.getScrollBarFadeDuration() >> 16));
            i3 = ((i12 & 127) << 1) + (i12 ^ 127);
            bArr = new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116};
        }
        int i13 = WakelockPlusApiCompanion;
        int i14 = (i13 ^ 3) + ((i13 & 3) << 1);
        ToggleMessageCompanion = i14 % 128;
        if (i14 % 2 == 0) {
            Object[] objArr5 = new Object[1];
            b(null, i3, bArr, null, objArr5);
            declaredMethod = cls2.getDeclaredMethod((String) objArr5[0], new Class[1]);
        } else {
            Object[] objArr6 = new Object[1];
            b(null, i3, bArr, null, objArr6);
            declaredMethod = cls2.getDeclaredMethod((String) objArr6[0], new Class[0]);
        }
        long jLongValue = ((Long) declaredMethod.invoke(null, new Object[0])).longValue();
        Object objColorUtils3 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils3 == null) {
            char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(""));
            int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 872;
            int minimumFlingVelocity = 35 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
            byte b = $$a[11];
            byte b2 = b;
            Object[] objArr7 = new Object[1];
            a(b2, (byte) (b2 | Ascii.DC4), b, objArr7);
            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, iResolveOpacity, minimumFlingVelocity, -1719256914, false, (String) objArr7[0], null);
        }
        long j2 = jLongValue - ((((Field) objColorUtils3).getLong(null) << 53) >>> 53);
        int i15 = WakelockPlusApiCompanion;
        int i16 = (i15 & 107) + (i15 | 107);
        int i17 = i16 % 128;
        ToggleMessageCompanion = i17;
        if (i16 % 2 != 0 ? j != (j2 >> 11) : j != (j2 >> 11)) {
            int length = str != null ? str.length() : 0;
            try {
                Object[] objArr8 = {-35689523};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", "", 0, 0), 1189 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), Color.blue(0) + 33, 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr9 = {Integer.valueOf(length), 0, -2102554374, ((Constructor) objColorUtils4).newInstance(objArr8), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char keyRepeatDelay = (char) (ViewConfiguration.getKeyRepeatDelay() >> 16);
                    int packedPositionChild = 871 - ExpandableListView.getPackedPositionChild(0L);
                    int iRed = 35 - Color.red(0);
                    Object[] objArr10 = new Object[1];
                    a(r5[18], (byte) (-$$a[9]), r5[29], objArr10);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(keyRepeatDelay, packedPositionChild, iRed, -905420359, false, (String) objArr10[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), 1090 - View.MeasureSpec.getSize(0), View.combineMeasuredStates(0, 0) + 52), Boolean.TYPE});
                }
                Object[] objArr11 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr9);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char mirror = (char) ('0' - AndroidCharacter.getMirror('0'));
                    int fadingEdgeLength = 872 - (ViewConfiguration.getFadingEdgeLength() >> 16);
                    int packedPositionGroup2 = 35 - ExpandableListView.getPackedPositionGroup(0L);
                    Object[] objArr12 = new Object[1];
                    a(r5[18], (byte) (-$$a[9]), r5[29], objArr12);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(mirror, fadingEdgeLength, packedPositionGroup2, 1224434860, false, (String) objArr12[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr11);
                int i18 = WakelockPlusApiCompanion;
                int i19 = (i18 & 75) + (i18 | 75);
                ToggleMessageCompanion = i19 % 128;
                try {
                    if (i19 % 2 == 0) {
                        Object[] objArr13 = new Object[1];
                        b(null, TextUtils.indexOf("", "") * 127, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr13);
                        cls = Class.forName((String) objArr13[0]);
                        iGreen = Color.green(1);
                        i4 = 76;
                    } else {
                        Object[] objArr14 = new Object[1];
                        b(null, TextUtils.indexOf("", "") + 127, new byte[]{-111, -112, -123, -113, -114, -115, -116, -117, -120, -118, -119, -121, -120, -123, -121, -125, -122, -123, -124, -125, -126, -127}, null, objArr14);
                        cls = Class.forName((String) objArr14[0]);
                        iGreen = Color.green(0);
                        i4 = 127;
                    }
                    int i20 = -iGreen;
                    int iColorUtilsCompanion = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
                    int i21 = i20 * (-405);
                    int i22 = -(-(i4 * 407));
                    int i23 = (i21 ^ i22) + ((i21 & i22) << 1);
                    int i24 = ToggleMessageCompanion;
                    int i25 = (i24 ^ 115) + ((i24 & 115) << 1);
                    WakelockPlusApiCompanion = i25 % 128;
                    if (i25 % 2 != 0) {
                        try {
                            obj.hashCode();
                            throw null;
                        } catch (Exception unused) {
                            throw new RuntimeException();
                        }
                    }
                    int i26 = ~i4;
                    int i27 = ~((i26 & iColorUtilsCompanion) | (i26 ^ iColorUtilsCompanion));
                    int i28 = ~iColorUtilsCompanion;
                    int i29 = (i28 & i20) | (i28 ^ i20);
                    int i30 = (-406) * (i27 | (~((i29 & i4) | (i29 ^ i4))));
                    int i31 = (i23 & i30) + (i23 | i30);
                    int i32 = ~i4;
                    int i33 = ~iColorUtilsCompanion;
                    int i34 = (i32 & i33) | (i32 ^ i33);
                    int i35 = i31 + ((~((i34 & i20) | (i34 ^ i20))) * (-406));
                    int i36 = i24 + 107;
                    WakelockPlusApiCompanion = i36 % 128;
                    if (i36 % 2 != 0) {
                        int i37 = ~i20;
                        int i38 = ~((i37 & iColorUtilsCompanion) | (i37 ^ iColorUtilsCompanion));
                        int i39 = ~iColorUtilsCompanion;
                        i5 = i38 | (~((i4 & i39) | (i39 ^ i4)));
                    } else {
                        int i40 = ~((~i20) | iColorUtilsCompanion);
                        int i41 = ~iColorUtilsCompanion;
                        int i42 = ~((i4 & i41) | (i41 ^ i4));
                        i5 = (i40 & i42) | (i40 ^ i42);
                    }
                    int i43 = -(-(i5 * WalletConstants.ERROR_CODE_SPENDING_LIMIT_EXCEEDED));
                    Object[] objArr15 = new Object[1];
                    b(null, (i35 ^ i43) + ((i43 & i35) << 1), new byte[]{-116, -115, -122, -117, -113, -127, -116, -109, -125, -116, -120, -110, -127, -113, -116}, null, objArr15);
                    Long l = (Long) cls.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0]);
                    int i44 = WakelockPlusApiCompanion + 37;
                    ToggleMessageCompanion = i44 % 128;
                    if (i44 % 2 == 0) {
                        long jLongValue2 = l.longValue();
                        Long lValueOf = Long.valueOf(jLongValue2);
                        Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                        if (objColorUtils7 == null) {
                            char cAlpha = (char) Color.alpha(0);
                            int iResolveOpacity2 = 872 - Drawable.resolveOpacity(0, 0);
                            int size = View.MeasureSpec.getSize(0) + 35;
                            byte b3 = $$a[11];
                            byte b4 = b3;
                            Object[] objArr16 = new Object[1];
                            a(b4, (byte) (b4 | Ascii.DC4), b3, objArr16);
                            objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(cAlpha, iResolveOpacity2, size, -1719256914, false, (String) objArr16[0], null);
                        }
                        ((Field) objColorUtils7).set(null, lValueOf);
                        Long lValueOf2 = Long.valueOf(jLongValue2 >>> 14);
                        Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                        if (objColorUtils8 == null) {
                            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1);
                            int i45 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 873;
                            int defaultSize = View.getDefaultSize(0, 0) + 35;
                            Object[] objArr17 = new Object[1];
                            a(r5[29], r5[43], (byte) (-$$a[14]), objArr17);
                            objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, i45, defaultSize, 573025130, false, (String) objArr17[0], null);
                        }
                        ((Field) objColorUtils8).set(null, lValueOf2);
                    } else {
                        long jLongValue3 = l.longValue();
                        Long lValueOf3 = Long.valueOf(jLongValue3);
                        Object objColorUtils9 = ICustomTabsService.ColorUtils(1647682922);
                        if (objColorUtils9 == null) {
                            char c = (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
                            int modifierMetaStateMask = 871 - ((byte) KeyEvent.getModifierMetaStateMask());
                            int offsetAfter = TextUtils.getOffsetAfter("", 0) + 35;
                            byte b5 = $$a[11];
                            byte b6 = b5;
                            Object[] objArr18 = new Object[1];
                            a(b6, (byte) (b6 | Ascii.DC4), b5, objArr18);
                            objColorUtils9 = ICustomTabsService.IsEnabledMessageCompanion(c, modifierMetaStateMask, offsetAfter, -1719256914, false, (String) objArr18[0], null);
                        }
                        ((Field) objColorUtils9).set(null, lValueOf3);
                        Long lValueOf4 = Long.valueOf(jLongValue3 >> 11);
                        Object objColorUtils10 = ICustomTabsService.ColorUtils(-644598098);
                        if (objColorUtils10 == null) {
                            char cRed = (char) Color.red(0);
                            int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 872;
                            int i46 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 34;
                            Object[] objArr19 = new Object[1];
                            a(r5[29], r5[43], (byte) (-$$a[14]), objArr19);
                            objColorUtils10 = ICustomTabsService.IsEnabledMessageCompanion(cRed, scrollBarFadeDuration, i46, 573025130, false, (String) objArr19[0], null);
                        }
                        ((Field) objColorUtils10).set(null, lValueOf4);
                    }
                    objArr = objArr11;
                } catch (Exception unused2) {
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        } else {
            int i47 = i17 + 15;
            WakelockPlusApiCompanion = i47 % 128;
            int i48 = i47 % 2;
            Object objColorUtils11 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils11 == null) {
                char cKeyCodeFromString = (char) KeyEvent.keyCodeFromString("");
                int iResolveSize2 = 872 - View.resolveSize(0, 0);
                int iArgb = 35 - Color.argb(0, 0, 0, 0);
                Object[] objArr20 = new Object[1];
                a(r3[18], (byte) (-$$a[9]), r3[29], objArr20);
                objColorUtils11 = ICustomTabsService.IsEnabledMessageCompanion(cKeyCodeFromString, iResolveSize2, iArgb, 1224434860, false, (String) objArr20[0], null);
            }
            Object[] objArr21 = (Object[]) ((Field) objColorUtils11).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int[] iArr = (int[]) objArr21[2];
            int i49 = WakelockPlusApiCompanion;
            int i50 = (i49 ^ 99) + ((i49 & 99) << 1);
            ToggleMessageCompanion = i50 % 128;
            int i51 = i50 % 2;
            int i52 = iArr[0];
            int i53 = ((int[]) objArr21[3])[0];
            String[] strArr2 = (String[]) objArr21[1];
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i54 = ~elapsedCpuTime;
            int i55 = 1878318484 + (((~(elapsedCpuTime | 540900448)) | (~((-539061281) | i54)) | (-616529253)) * (-68)) + ((~((-75628805) | i54)) * (-68)) + (((~((-540900449) | i54)) | (-614690085)) * 68);
            int iColorUtilsCompanion2 = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
            int i56 = WakelockPlusApiCompanion;
            int i57 = ((i56 | 65) << 1) - (i56 ^ 65);
            int i58 = i57 % 128;
            ToggleMessageCompanion = i58;
            int i59 = i57 % 2;
            int i60 = ~i55;
            int i61 = ~iColorUtilsCompanion2;
            int i62 = ((-(-(i55 * 868))) - (~((~((i60 ^ i61) | (i60 & i61))) * (-867)))) - 1;
            int i63 = ~(((-1) ^ i60) | i60);
            int i64 = ~(((-1) ^ iColorUtilsCompanion2) | iColorUtilsCompanion2);
            int i65 = (i64 & i63) | (i63 ^ i64);
            int i66 = ~((i60 ^ iColorUtilsCompanion2) | (i60 & iColorUtilsCompanion2));
            int i67 = (i62 - (~(((i65 & i66) | (i65 ^ i66)) * (-1734)))) - 1;
            int i68 = ((-1) ^ i60) | i60;
            int i69 = ~((i61 & i68) | (i68 ^ i61));
            int i70 = i55 | ((-1) ^ i55);
            int i71 = ~((i70 & iColorUtilsCompanion2) | (i70 ^ iColorUtilsCompanion2));
            int i72 = i58 + 99;
            WakelockPlusApiCompanion = i72 % 128;
            int i73 = i72 % 2;
            int i74 = 867 * ((~(iColorUtilsCompanion2 | i60)) | i69 | i71);
            int i75 = (i67 & i74) + (i74 | i67);
            int iIdentityHashCode = System.identityHashCode(this);
            int i76 = i75 * 677;
            int i77 = ((i76 | 1884994770) << 1) - (i76 ^ 1884994770);
            int i78 = ToggleMessageCompanion + 43;
            WakelockPlusApiCompanion = i78 % 128;
            int i79 = i78 % 2;
            int i80 = (i75 ^ iIdentityHashCode) | (i75 & iIdentityHashCode);
            int i81 = -(-((-676) * ((i80 & 2102554373) | (i80 ^ 2102554373))));
            int i82 = ((i77 | i81) << 1) - (i81 ^ i77);
            int i83 = ~((2102554373 ^ i75) | (2102554373 & i75));
            int i84 = ~iIdentityHashCode;
            int i85 = -(-((i83 | (~(i84 | i75))) * 676));
            int i86 = (i82 & i85) + (i85 | i82);
            int i87 = ~i75;
            int i88 = (~((i87 & 2102554373) | (i87 ^ 2102554373))) | (~((i84 & 2102554373) | (2102554373 ^ i84)));
            int i89 = (i75 & (-2102554374)) | (i75 ^ (-2102554374));
            int i90 = ~((i89 & iIdentityHashCode) | (i89 ^ iIdentityHashCode));
            int i91 = ((i90 & i88) | (i88 ^ i90)) * 676;
            int i92 = (i86 ^ i91) + ((i91 & i86) << 1);
            int i93 = i92 << 13;
            int i94 = (i93 | i92) & (~(i92 & i93));
            int i95 = i94 >>> 17;
            int i96 = ((~i94) & i95) | ((~i95) & i94);
            ((int[]) objArr[0])[0] = i96 ^ (i96 << 5);
        }
        int i97 = ((int[]) objArr[3])[0];
        int i98 = ((int[]) objArr[2])[0];
        if (i98 != i97) {
            ArrayList arrayList = new ArrayList();
            int i99 = WakelockPlusApiCompanion;
            int i100 = ((i99 | 55) << 1) - (i99 ^ 55);
            ToggleMessageCompanion = i100 % 128;
            if (i100 % 2 != 0 ? (strArr = (String[]) objArr[1]) != null : (strArr = (String[]) objArr[1]) != null) {
                for (int i101 = 0; i101 < strArr.length; i101 = ((i101 & 67) + (i101 | 67)) - 66) {
                    arrayList.add(strArr[i101]);
                }
            }
            throw new RuntimeException(String.valueOf(i98));
        }
        Object[] objArr22 = {new int[1], strArr, new int[]{i}, new int[]{i}};
        int i102 = ((int[]) objArr[0])[0];
        int i103 = ((int[]) objArr[2])[0];
        int i104 = ((int[]) objArr[3])[0];
        String[] strArr3 = (String[]) objArr[1];
        int i105 = ~new Random().nextInt();
        int i106 = (-702229276) + (((-525363) | i105) * 184) + (((~(i105 | 980710217)) | (-806880627)) * 184);
        int i107 = (i102 & i106) + (i102 | i106);
        int i108 = i107 << 13;
        int i109 = (i107 | i108) & (~(i107 & i108));
        int i110 = i109 >>> 17;
        int i111 = (i109 | i110) & (~(i109 & i110));
        int i112 = i111 << 5;
        int i113 = (i111 | i112) & (~(i111 & i112));
        Object obj2 = objArr22[0];
        ((int[]) obj2)[0] = i113;
        int i114 = ((int[]) obj2)[0];
        int i115 = i114 * i114;
        int i116 = -(388267736 * i114);
        int i117 = i115 & i116;
        int i118 = -(-(i115 | i116));
        int i119 = ((i117 | i118) << 1) - (i118 ^ i117);
        int i120 = -(i114 * 629377382);
        int i121 = i119 & i120;
        int i122 = (i120 | i119) & (~i121);
        int i123 = -(-(i121 << 1));
        int i124 = (i122 ^ i123) + ((i122 & i123) << 1);
        int i125 = i124 ^ (-127337535);
        int i126 = ((-127337535) & i124) << 1;
        int i127 = (i125 ^ i126) + ((i126 & i125) << 1);
        int i128 = i127 >> 20;
        int i129 = i128 & (-8191);
        int i130 = (i128 ^ (-8191)) | i129;
        int iIdentityHashCode2 = System.identityHashCode(this);
        int i131 = ((i130 * 567) - (~(-(-(i129 * (-565)))))) - 1;
        int i132 = ~i130;
        int i133 = ~((i132 & i129) | (i132 ^ i129));
        int i134 = ~i130;
        int i135 = ~(i134 | iIdentityHashCode2);
        int i136 = -(-(((i133 & i135) | (i133 ^ i135)) * (-566)));
        int i137 = ((i131 | i136) << 1) - (i131 ^ i136);
        System.identityHashCode(this);
        RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
        int i138 = i129 ^ (-1);
        int i139 = 566 * (~((i130 & i138) | (i138 ^ i130)));
        int i140 = ~i129;
        int i141 = (i140 & i134) | (i134 ^ i140);
        int i142 = ((((i137 | i139) << 1) - (i139 ^ i137)) + ((~((i141 & iIdentityHashCode2) | (i141 ^ iIdentityHashCode2))) * 566)) / 4096;
        int iColorUtilsCompanion3 = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
        int i143 = ~i142;
        int i144 = ~((i143 ^ iColorUtilsCompanion3) | (i143 & iColorUtilsCompanion3));
        int i145 = ~iColorUtilsCompanion3;
        int i146 = i144 | (~((i145 & 2) | (i145 ^ 2)));
        int i147 = ~iColorUtilsCompanion3;
        int i148 = (i147 ^ i142) | (i147 & i142);
        int i149 = ~i148;
        int i150 = (((-1030) + (i142 * 517)) - (~(-(-(((i146 & i149) | (i146 ^ i149)) * AppToAppConstants.ERROR_WALLET_ID_MISMATCH))))) - 1;
        int i151 = (i143 & (-3)) | ((-3) ^ i143);
        int i152 = ~((iColorUtilsCompanion3 & i151) | (i151 ^ iColorUtilsCompanion3));
        int i153 = ((-3) ^ i147) | ((-3) & i147);
        int i154 = ~((i153 & i142) | (i153 ^ i142));
        int i155 = -(-(((i152 & i154) | (i152 ^ i154)) * 516));
        int i156 = ((i150 | i155) << 1) - (i155 ^ i150);
        int i157 = ~((i142 & (-3)) | ((-3) ^ i142));
        int i158 = ~i148;
        int i159 = ((i157 & i158) | (i157 ^ i158)) * 516;
        int i160 = ((i156 | i159) << 1) - (i159 ^ i156);
        int iIdentityHashCode3 = System.identityHashCode(this);
        int i161 = (-465) + (i160 * (-463));
        int i162 = ~i160;
        int i163 = ~((~iIdentityHashCode3) | i162);
        int i164 = ~i160;
        int i165 = ~(i164 | (i164 ^ (-1)));
        int i166 = ((i165 & i163) | (i163 ^ i165)) * 464;
        int i167 = ((i161 | i166) << 1) - (i166 ^ i161);
        int i168 = ((i162 & iIdentityHashCode3) | (iIdentityHashCode3 ^ i162)) * (-464);
        int i169 = (i167 ^ i168) + ((i168 & i167) << 1);
        int i170 = (~(iIdentityHashCode3 | ((-1) ^ iIdentityHashCode3))) * 464;
        int i171 = ToggleMessageCompanion + 101;
        WakelockPlusApiCompanion = i171 % 128;
        int i172 = i171 % 2;
        int i173 = -(~((i169 - (~(-(-i170)))) - 1));
        int i174 = ((i127 | i173) << 1) - (i173 ^ i127);
        int iColorUtilsCompanion4 = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
        int i175 = i174 * (-489);
        int i176 = (((-491) | i175) << 1) - (i175 ^ (-491));
        int i177 = ~i174;
        int i178 = ~iColorUtilsCompanion4;
        int i179 = (i176 - (~(((i177 & i178) | (i177 ^ i178)) * (-490)))) - 1;
        int i180 = ~i174;
        int i181 = i179 + ((~((iColorUtilsCompanion4 & i180) | (i180 ^ iColorUtilsCompanion4))) * 490);
        int i182 = (i181 << 1) - i181;
        int i183 = i127 >> 28;
        int i184 = (((i183 & 30) | ((~i183) & (-31))) + ((i183 & (-31)) << 1)) / 16;
        int i185 = i184 & 1;
        int i186 = i184 | 1;
        int iIdentityHashCode4 = System.identityHashCode(this);
        int i187 = i186 * 370;
        int i188 = -(-(i185 * 370));
        int i189 = ((i187 | i188) << 1) - (i187 ^ i188);
        int i190 = (i186 ^ i185) | (i186 & i185);
        int i191 = ~iIdentityHashCode4;
        int i192 = -(-(((i190 & i191) | (i190 ^ i191)) * (-369)));
        int i193 = (i189 & i192) + (i192 | i189);
        int i194 = ~i186;
        int i195 = ~iIdentityHashCode4;
        int i196 = ((~((i195 & i194) | (i194 ^ i195))) | i185) * (-369);
        int i197 = (i193 ^ i196) + ((i196 & i193) << 1);
        int i198 = ~((~i185) | i186);
        int i199 = ~((i186 & iIdentityHashCode4) | (i186 ^ iIdentityHashCode4));
        int i200 = (i199 & i198) | (i198 ^ i199);
        int i201 = ~(i185 | (i194 ^ i191) | (i194 & i191));
        int i202 = (i197 - (~(-(-(((i201 & i200) | (i200 ^ i201)) * 369))))) - 1;
        int i203 = -((i182 | i202) & (~(i182 & i202)));
        int iColorUtilsCompanion5 = RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion();
        int i204 = i203 * SpaySdk.ERROR_INITIATION_FAIL;
        int i205 = ((-515) & i204) + (i204 | AppToAppConstants.ERROR_MAX_PAN_PROVISION_NUM_REACHED);
        int i206 = ~i203;
        int i207 = ((~((i206 & iColorUtilsCompanion5) | (i206 ^ iColorUtilsCompanion5))) | (~((-6) | i206))) * 104;
        int i208 = WakelockPlusApiCompanion;
        int i209 = (i208 ^ 103) + ((i208 & 103) << 1);
        ToggleMessageCompanion = i209 % 128;
        int i210 = i209 % 2;
        int i211 = ((i205 | i207) << 1) - (i207 ^ i205);
        int i212 = (~(i203 | (~iColorUtilsCompanion5) | 5)) * SpaySdk.ERROR_REGISTRATION_FAIL;
        int i213 = (((i211 & i212) + (i212 | i211)) - (~(((5 ^ iColorUtilsCompanion5) | (iColorUtilsCompanion5 & 5)) * 104))) - 1;
        int iIdentityHashCode5 = System.identityHashCode(this);
        int i214 = (-375) + (i213 * (-747));
        int i215 = (~i213) * (-374);
        int i216 = (i214 ^ i215) + ((i215 & i214) << 1);
        int i217 = ~(~i213);
        int i218 = ~iIdentityHashCode5;
        int i219 = ~(i218 | (i218 ^ (-1)));
        int i220 = -(-(((i219 & i217) | (i217 ^ i219)) * 374));
        int i221 = (i216 ^ i220) + ((i220 & i216) << 1);
        int i222 = ToggleMessageCompanion;
        int i223 = ((i222 | 71) << 1) - (i222 ^ 71);
        WakelockPlusApiCompanion = i223 % 128;
        int i224 = i223 % 2;
        int i225 = i221 >> 24;
        int i226 = i225 ^ AppToAppConstants.ERROR_AUTHENTICATION_TIMED_OUT;
        int i227 = ((i225 & AppToAppConstants.ERROR_AUTHENTICATION_TIMED_OUT) | i226) << 1;
        int i228 = -i226;
        int iIdentityHashCode6 = System.identityHashCode(this);
        int i229 = i228 * (-159);
        int i230 = -(-(i227 * (-159)));
        int i231 = (i229 & i230) + (i229 | i230);
        int i232 = ~i228;
        int i233 = ((i232 & i227) | (i227 ^ i232)) * 160;
        int i234 = (i231 & i233) + (i233 | i231);
        int i235 = ~iIdentityHashCode6;
        int i236 = ~((i235 & i228) | (i235 ^ i228));
        int i237 = ~((i228 ^ i227) | (i228 & i227));
        int i238 = (i234 - (~(-(-(((i236 & i237) | (i236 ^ i237)) * (-160)))))) - 1;
        int i239 = -(-(((~((~i227) | (~iIdentityHashCode6))) | i228) * 160));
        int i240 = ((i238 & i239) + (i239 | i238)) / 256;
        int i241 = ((i240 ^ 1) - (~((i240 & 1) << 1))) - 1;
        int iIdentityHashCode7 = System.identityHashCode(this);
        int i242 = 1006 + (i241 * 503);
        int i243 = (2 ^ i241) | (2 & i241);
        int i244 = -(-(i243 * AppToAppConstants.ERROR_INVALID_CARD));
        int i245 = (i242 & i244) + (i242 | i244);
        int i246 = ~i241;
        int i247 = ~((i246 & (-3)) | ((-3) ^ i246));
        int i248 = ~iIdentityHashCode7;
        int i249 = ~((i248 & (-3)) | ((-3) ^ i248));
        int i250 = (i247 & i249) | (i247 ^ i249);
        int i251 = ~((i243 & iIdentityHashCode7) | (i243 ^ iIdentityHashCode7));
        int i252 = -(-(((i250 & i251) | (i250 ^ i251)) * AppToAppConstants.ERROR_INVALID_CARD));
        int i253 = (i245 ^ i252) + ((i252 & i245) << 1);
        int i254 = ~iIdentityHashCode7;
        int i255 = ((-3) & i254) | ((-3) ^ i254);
        int i256 = -(-(((~((i241 & i255) | (i255 ^ i241))) | i251) * 502));
        int i257 = 26088 / (((-(((i253 ^ i256) + ((i256 & i253) << 1)) - 1)) & i221) * 1087);
        this.IsEnabledMessageCompanion.IsEnabledMessage(str);
        int i258 = ToggleMessageCompanion + 55;
        WakelockPlusApiCompanion = i258 % 128;
        if (i258 % 2 != 0) {
            int i259 = 90 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) throws Throwable {
        DetectionPreDominator detectionPreDominator = (DetectionPreDominator) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        detectionPreDominator.IsEnabledMessageCompanion.FlutterError(str);
        int i4 = WakelockPlusApiCompanion;
        int i5 = ((i4 | 111) << 1) - (i4 ^ 111);
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    @Override // br.com.xpinc.xmd.domain.usecase.detection.Detection
    public final void FlutterError(String str) {
        IsEnabledMessage(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), -1575988579, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 1575988580, new Object[]{this, str}, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion());
    }

    @Override // br.com.xpinc.xmd.domain.usecase.detection.Detection
    public final void ColorUtils(String str) {
        DetectionDominator detectionDominator;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = (i2 ^ 107) + ((i2 & 107) << 1);
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        if (i4 == 0) {
            detectionDominator = this.IsEnabledMessageCompanion;
            int i5 = 70 / 0;
        } else {
            detectionDominator = this.IsEnabledMessageCompanion;
        }
        DetectionDominator.ColorUtils(-1625553498, new Object[]{detectionDominator, str}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1625553498, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
        int i6 = WakelockPlusApiCompanion;
        int i7 = ((i6 | 53) << 1) - (i6 ^ 53);
        ToggleMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
    }

    @Override // br.com.xpinc.xmd.domain.usecase.detection.Detection
    public final void ColorUtilsCompanion(String str) {
        IsEnabledMessage(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), -995925063, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 995925063, new Object[]{this, str}, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion());
    }

    public DetectionPreDominator(DetectionDominator detectionDominator) {
        Intrinsics.checkNotNullParameter(detectionDominator, "");
        this.IsEnabledMessageCompanion = detectionDominator;
    }
}
