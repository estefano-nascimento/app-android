package br.com.xpinc.xmd.domain.usecase.detection;

import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.jakewharton.rxbinding2.widget.RxToolbar$$ExternalSyntheticLambda1;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import io.reactivex.internal.operators.single.SingleDoOnDispose;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.io.encoding.Base64;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsCallback;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0000\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/xmd/domain/usecase/detection/DetectionImpl;", "Lbr/com/xpinc/xmd/domain/usecase/detection/Detection;"}, k = 1, mv = {1, 7, 1})
public final class DetectionImpl implements Detection {
    public final DetectionPreDominator ColorUtilsCompanion;
    private static final byte[] $$c = {93, -70, -47, -67};
    private static final int $$f = 79;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$d = {116, Ascii.SUB, 113, Ascii.FF, 10, -4, ByteSourceJsonBootstrapper.UTF8_BOM_3, 58, -11, 8, -8, 16, ByteSourceJsonBootstrapper.UTF8_BOM_1, -9, Ascii.SI, 0, -7, -3, -66, 66, 4, -24, 5, 3, -12, 3, 3, -9, -55, -6, 71, -16, -7, 1, -4, Ascii.CR, -72, 36, Ascii.SI, 17, -6, -32, 17, -6, 16, -56, 35, Ascii.FF, ByteSourceJsonBootstrapper.UTF8_BOM_1, Ascii.VT, -32, Ascii.SI, 17, -6, -51, 35, -9, Ascii.VT, -9, -4, -34, 47, -19, 7, 4, 42, -5, 1, 1, -31, Ascii.GS, -13, 1, 5, -50, 42, -4, 1, ByteSourceJsonBootstrapper.UTF8_BOM_1, Ascii.VT, -7, 4, -3, Ascii.SO, -70, 51, 10, -4, ByteSourceJsonBootstrapper.UTF8_BOM_3, 72, -10, -9, 3, -13, -55, 67, -1, -7, -14, 6, -63, 67, -16, Ascii.VT, 2, -15, -8, 0, Ascii.FF, -71, 51, -4, Ascii.VT, -13, 0, 5, -2, -13, 17, -13, 4, -3, -66, 52, 9, -4, -14, 6, 3, -66, Base64.padSymbol, 0, -13, -1, 5, -64, 19, Ascii.FS, Ascii.VT, -13, 0, 5, -2, -13, 17, -13, 4, -3, -46, Ascii.GS, Ascii.VT, -2, -11, Ascii.VT, -41, 39, 40, -48, 39, -15, -1, 8, -9, -3, -25, Ascii.SYN, Ascii.FF, -2, -20, 4, -4, -36, 42, -4, 1, ByteSourceJsonBootstrapper.UTF8_BOM_1, Ascii.VT, -7, 4, -3};
    private static final int $$e = 31;
    private static final byte[] $$a = {121, 103, 41, 88, -44, 44, -43, Ascii.VT, -3, -12, 5, -1, Ascii.NAK, -26, -16, -2, 16, -8, 0, -44, 44, -43, Ascii.VT, -3, -12, 5, -1, Ascii.NAK, -26, -16, -2, 16, -8, 0, 32, -46, 0, -5, Ascii.CR, -15, 3, -8, -1, -46, 1, -5, -5, Ascii.ESC, -33, 9, -5, -9, 46, -46, 0, -5, Ascii.CR, -15, 3, -8, -1, -46, 1, -5, -5, Ascii.ESC, -33, 9, -5, -9};
    private static final int $$b = 119;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int[] IsEnabledMessageCompanion = {-1466314517, 1220051286, 2071155143, 866988400, 1309616045, -912226594, 196816745, -45241330, -582364919, -1772955796, 459770118, -1735791795, -1883514937, 370384247, -983389883, -1454768940, 915971368, 612220201};

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(byte r6, short r7, short r8) {
        /*
            int r8 = r8 * 2
            int r8 = 4 - r8
            int r7 = r7 * 8
            int r7 = r7 + 103
            int r6 = r6 * 4
            int r0 = r6 + 1
            byte[] r1 = br.com.xpinc.xmd.domain.usecase.detection.DetectionImpl.$$c
            byte[] r0 = new byte[r0]
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r8
            r4 = r2
            r8 = r6
            goto L2c
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r6) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L23:
            int r3 = r3 + 1
            r4 = r1[r8]
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r7 = -r7
            int r7 = r7 + r8
            int r8 = r3 + 1
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.xmd.domain.usecase.detection.DetectionImpl.$$g(byte, short, short):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i;
        int i8 = (~(i7 | i5)) | i3;
        int i9 = (~(i7 | (~i5))) | (~((~i3) | i7)) | (~(i3 | i | i5));
        int i10 = ~(i5 | i3);
        int i11 = i3 + i + i4 + ((-813770285) * i6) + (135932771 * i2);
        int i12 = i11 * i11;
        int i13 = (526900465 * i3) + 74317824 + ((-1745228167) * i) + ((-249289968) * i8) + (2022838664 * i9) + ((-2022838664) * i10) + (277610496 * i4) + (1331953664 * i6) + ((-366739456) * i2) + ((-1308753920) * i12);
        int i14 = (i3 * 1149714451) + 247108311 + (i * 1149714091) + (i8 * (-720)) + (i9 * SpaySdk.ERROR_SPAY_APP_INTEGRITY_CHECK_FAIL) + (i10 * SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) + (i4 * 1149713731) + (i6 * 1918847289) + (i2 * (-2006650391)) + (i12 * 460980224);
        return i13 + ((i14 * i14) * (-1418592256)) != 1 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:11:0x0031). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r5, byte r6, byte r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 3
            int r7 = 61 - r7
            int r6 = r6 * 3
            int r0 = r6 + 10
            byte[] r1 = br.com.xpinc.xmd.domain.usecase.detection.DetectionImpl.$$a
            int r5 = r5 * 6
            int r5 = r5 + 67
            byte[] r0 = new byte[r0]
            int r6 = r6 + 9
            r2 = -1
            if (r1 != 0) goto L18
            r3 = r2
            r2 = r7
            goto L31
        L18:
            r4 = r7
            r7 = r5
            r5 = r4
        L1b:
            int r2 = r2 + 1
            byte r3 = (byte) r7
            r0[r2] = r3
            if (r2 != r6) goto L2b
            java.lang.String r5 = new java.lang.String
            r6 = 0
            r5.<init>(r0, r6)
            r8[r6] = r5
            return
        L2b:
            r3 = r1[r5]
            r4 = r2
            r2 = r5
            r5 = r3
            r3 = r4
        L31:
            int r5 = -r5
            int r7 = r7 + r5
            int r7 = r7 + (-2)
            int r5 = r2 + 1
            r2 = r3
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.xmd.domain.usecase.detection.DetectionImpl.a(byte, byte, byte, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0023). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(short r5, short r6, int r7, java.lang.Object[] r8) {
        /*
            int r5 = r5 + 67
            byte[] r0 = br.com.xpinc.xmd.domain.usecase.detection.DetectionImpl.$$d
            int r6 = r6 + 19
            int r7 = 156 - r7
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L11
            r4 = r6
            r5 = r7
            r3 = r2
            goto L23
        L11:
            r3 = r2
        L12:
            byte r4 = (byte) r5
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L21
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L21:
            r4 = r0[r7]
        L23:
            int r7 = r7 + 1
            int r5 = r5 + r4
            int r5 = r5 + 2
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.xmd.domain.usecase.detection.DetectionImpl.c(short, short, int, java.lang.Object[]):void");
    }

    private static void b(int i, int[] iArr, Object[] objArr) throws Throwable {
        int[] iArr2;
        int length;
        int[] iArr3;
        int i2 = 2 % 2;
        ICustomTabsCallback iCustomTabsCallback = new ICustomTabsCallback();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr4 = IsEnabledMessageCompanion;
        long j = 0;
        int i3 = 503835884;
        float f = 0.0f;
        int i4 = 1;
        int i5 = 0;
        if (iArr4 != null) {
            int i6 = $11 + 35;
            $10 = i6 % 128;
            if (i6 % 2 != 0) {
                length = iArr4.length;
                iArr3 = new int[length];
            } else {
                length = iArr4.length;
                iArr3 = new int[length];
            }
            int i7 = 0;
            while (i7 < length) {
                int i8 = $10 + 107;
                $11 = i8 % 128;
                int i9 = i8 % 2;
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr4[i7])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(i3);
                    if (objColorUtils == null) {
                        char cMyTid = (char) (Process.myTid() >> 22);
                        int i10 = 2885 - (TypedValue.complexToFloat(0) > f ? 1 : (TypedValue.complexToFloat(0) == f ? 0 : -1));
                        int i11 = 42 - (SystemClock.elapsedRealtime() > j ? 1 : (SystemClock.elapsedRealtime() == j ? 0 : -1));
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cMyTid, i10, i11, -441159384, false, $$g(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    iArr3[i7] = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                    i7++;
                    j = 0;
                    i3 = 503835884;
                    f = 0.0f;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            iArr4 = iArr3;
        }
        int length2 = iArr4.length;
        int[] iArr5 = new int[length2];
        int[] iArr6 = IsEnabledMessageCompanion;
        if (iArr6 != null) {
            int length3 = iArr6.length;
            int[] iArr7 = new int[length3];
            int i12 = 0;
            while (i12 < length3) {
                Object[] objArr3 = new Object[i4];
                objArr3[i5] = Integer.valueOf(iArr6[i12]);
                Object objColorUtils2 = ICustomTabsService.ColorUtils(503835884);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) i5;
                    byte b4 = b3;
                    iArr2 = iArr6;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (TypedValue.complexToFraction(i5, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i5, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 2885 - TextUtils.getOffsetAfter("", i5), 41 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), -441159384, false, $$g(b3, b4, b4), new Class[]{Integer.TYPE});
                } else {
                    iArr2 = iArr6;
                }
                iArr7[i12] = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                i12++;
                iArr6 = iArr2;
                i4 = 1;
                i5 = 0;
            }
            iArr6 = iArr7;
        }
        int i13 = i5;
        System.arraycopy(iArr6, i13, iArr5, i13, length2);
        iCustomTabsCallback.ColorUtilsCompanion = i13;
        int i14 = $11 + 83;
        $10 = i14 % 128;
        int i15 = i14 % 2;
        while (iCustomTabsCallback.ColorUtilsCompanion < iArr.length) {
            int i16 = $10 + 95;
            $11 = i16 % 128;
            int i17 = i16 % 2;
            cArr[0] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion] >> 16);
            cArr[1] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion];
            cArr[2] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion + 1] >> 16);
            cArr[3] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion + 1];
            iCustomTabsCallback.FlutterError = (cArr[0] << 16) + cArr[1];
            iCustomTabsCallback.IsEnabledMessageCompanion = (cArr[2] << 16) + cArr[3];
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            int i18 = 0;
            for (int i19 = 16; i18 < i19; i19 = 16) {
                iCustomTabsCallback.FlutterError ^= iArr5[i18];
                Object[] objArr4 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1963206936);
                if (objColorUtils3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = (byte) (b5 + 1);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), View.resolveSize(0, 0) + 3547, 22 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), -1900563236, false, $$g(b5, b6, (byte) (b6 - 1)), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
                iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue;
                i18++;
            }
            int i20 = iCustomTabsCallback.FlutterError;
            iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
            iCustomTabsCallback.IsEnabledMessageCompanion = i20;
            iCustomTabsCallback.IsEnabledMessageCompanion ^= iArr5[16];
            iCustomTabsCallback.FlutterError ^= iArr5[17];
            int i21 = iCustomTabsCallback.FlutterError;
            int i22 = iCustomTabsCallback.IsEnabledMessageCompanion;
            cArr[0] = (char) (iCustomTabsCallback.FlutterError >>> 16);
            cArr[1] = (char) iCustomTabsCallback.FlutterError;
            cArr[2] = (char) (iCustomTabsCallback.IsEnabledMessageCompanion >>> 16);
            cArr[3] = (char) iCustomTabsCallback.IsEnabledMessageCompanion;
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            cArr2[iCustomTabsCallback.ColorUtilsCompanion * 2] = cArr[0];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 1] = cArr[1];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 2] = cArr[2];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 3] = cArr[3];
            Object[] objArr5 = {iCustomTabsCallback, iCustomTabsCallback};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(-1478229478);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) View.resolveSizeAndState(0, 0, 0), 132 - (ViewConfiguration.getLongPressTimeout() >> 16), 24 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 1549246430, false, "n", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x04e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 3800
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.xmd.domain.usecase.detection.DetectionImpl.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x02be  */
    @Override // br.com.xpinc.xmd.domain.usecase.detection.Detection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(java.lang.String r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2820
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.xmd.domain.usecase.detection.DetectionImpl.FlutterError(java.lang.String):void");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        DetectionImpl detectionImpl = (DetectionImpl) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(str, "");
        if (i3 != 0) {
            detectionImpl.ColorUtilsCompanion.IsEnabledMessage(str);
            return null;
        }
        detectionImpl.ColorUtilsCompanion.IsEnabledMessage(str);
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.xmd.domain.usecase.detection.Detection
    public final void ColorUtils(String str) {
        int iColorUtils = SingleDoOnDispose.ColorUtils();
        ColorUtilsCompanion(-1928452474, SingleDoOnDispose.ColorUtils(), 1928452475, SingleDoOnDispose.ColorUtils(), iColorUtils, new Object[]{this, str}, SingleDoOnDispose.ColorUtils());
    }

    @Override // br.com.xpinc.xmd.domain.usecase.detection.Detection
    public final void IsEnabledMessage(String str) {
        int iColorUtils = SingleDoOnDispose.ColorUtils();
        ColorUtilsCompanion(-572241248, SingleDoOnDispose.ColorUtils(), 572241248, SingleDoOnDispose.ColorUtils(), iColorUtils, new Object[]{this, str}, SingleDoOnDispose.ColorUtils());
    }

    @Override // br.com.xpinc.xmd.domain.usecase.detection.Detection
    public final void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Object obj = null;
        DetectionPreDominator.IsEnabledMessage(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), -995925063, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 995925063, new Object[]{this.ColorUtilsCompanion, str}, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion());
        int i4 = FlutterError;
        int i5 = (i4 & 121) + (i4 | 121);
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public DetectionImpl(DetectionPreDominator detectionPreDominator) {
        Intrinsics.checkNotNullParameter(detectionPreDominator, "");
        this.ColorUtilsCompanion = detectionPreDominator;
    }
}
