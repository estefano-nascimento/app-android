package br.com.xpinc.xmd.domain.usecase.detection;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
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
import br.com.xpinc.plugin.package_info.R;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.fasterxml.jackson.databind.jsontype.BasicPolymorphicTypeValidator;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import com.samsung.android.sdk.samsungpay.v2.payment.MstManager;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import io.ktor.util.date.GMTDateParser;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;
import kotlin.Metadata;
import kotlin.io.encoding.Base64;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanion;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\b"}, d2 = {"Lbr/com/xpinc/xmd/domain/usecase/detection/DetectionDominator;", "Lbr/com/xpinc/xmd/domain/usecase/detection/Detection;", "<init>", "()V", "", "p0", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "IsEnabledMessage", "ColorUtils", "FlutterError"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class DetectionDominator implements Detection {
    private static final byte[] $$c = {88, -38, Base64.padSymbol, 112};
    private static final int $$f = 86;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$d = {51, 59, 75, -124, -20, SignedBytes.MAX_POWER_OF_TWO, -57, -16, -2, 59, -78, 4, 62, -58, -25, 7, 9, -16, 0, 2, 49, -70, -6, 9, -18, 10, -13, -10, Ascii.SI, -23, 7, -10, -3, 60, -55, -7, -1, -19, -8, Ascii.VT, ByteSourceJsonBootstrapper.UTF8_BOM_1, SignedBytes.MAX_POWER_OF_TWO, -72, 9, -13, 6, -5, ByteSourceJsonBootstrapper.UTF8_BOM_1, 9, ByteSourceJsonBootstrapper.UTF8_BOM_1, -5, 65, -27, -55, 4, Ascii.VT, ByteSourceJsonBootstrapper.UTF8_BOM_1, 6, -1, -5, -14, 3, Ascii.VT, -23, 0, -22, 33, -23, -13, 6, -5, ByteSourceJsonBootstrapper.UTF8_BOM_1, 9, ByteSourceJsonBootstrapper.UTF8_BOM_1, -46, 42, -45, 9, -5, -14, 3, -3, 19, -28, -18, -4, Ascii.SO, -10, -2, Ascii.RS, -48, -2, -7, Ascii.VT, ByteSourceJsonBootstrapper.UTF8_BOM_1, 1, -10, -3, -20, SignedBytes.MAX_POWER_OF_TWO, -57, -16, -2, 59, -78, 4, 3, -9, 7, 49, -60, -7, -9, 9, ByteSourceJsonBootstrapper.UTF8_BOM_1, 7, -6, 51, -58, -9, -2, -6, -15, Ascii.SI, -15, 7, -6, -4, -16, -10, 3, -10, 66, -56, -11, -10, -2, 4, -19, -2, -11, 71, -70, -6, 9, -18, 10, -13, -10, Ascii.SI, -23, 7, -10, -3, 60, -24, -43, -10, -2, 4, -19, -2, -11, 35, -23, -6, -6, -14, -5, -2, Ascii.CR, -23, 7, -10, -3, 33, -41, 7, -6, -13, -10, 7, ByteSourceJsonBootstrapper.UTF8_BOM_1, Ascii.CR, Ascii.VT, -23, 0, -22, 38, -38, 7, -5, -11, 68, -78, -5, -3, 40, -46, -7, 8, -12, -2, -9, 3, Ascii.RS, -49, -4, -1, -7, 40, -42, -7, -12, 79, ByteSourceJsonBootstrapper.UTF8_BOM_1};
    private static final int $$e = 5;
    private static final byte[] $$a = {110, -60, -37, -73, 39, 10, 0, 1, -14, Ascii.SO, -44, 46, 1, -2, 4, 45, -2, 4, 4, -28, 32, -10, 4, 8, 43, -45, 42, -12, 2, Ascii.VT, -6, 0, -22, Ascii.EM, Ascii.SI, 1, ByteSourceJsonBootstrapper.UTF8_BOM_1, 7, -1, -33, 45, -1, 4, -14, Ascii.SO, -4, 7, 0, 43, -45, 42, -12, 2, Ascii.VT, -6, 0, -22, Ascii.EM, Ascii.SI, 1, ByteSourceJsonBootstrapper.UTF8_BOM_1, 7, -1, 45, -2, 4, 4, -28, 32, -10, 4, 8, -47, 45, -1, 4, -14, Ascii.SO, -4, 7, 0};
    private static final int $$b = 120;
    private static int IsEnabledMessage = 0;
    private static int FlutterError = 1;
    private static long ColorUtilsCompanion = 5187330990160817049L;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(short r5, short r6, int r7) {
        /*
            byte[] r0 = br.com.xpinc.xmd.domain.usecase.detection.DetectionDominator.$$c
            int r7 = r7 * 2
            int r7 = r7 + 97
            int r5 = r5 * 3
            int r1 = 1 - r5
            int r6 = r6 * 3
            int r6 = 4 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            int r5 = 0 - r5
            if (r0 != 0) goto L19
            r3 = r7
            r4 = r2
            r7 = r5
            goto L29
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L27
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L27:
            r3 = r0[r6]
        L29:
            int r7 = r7 + r3
            int r6 = r6 + 1
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.xmd.domain.usecase.detection.DetectionDominator.$$g(short, short, int):java.lang.String");
    }

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i;
        int i9 = ~i2;
        int i10 = (~(i7 | i9)) | i8;
        int i11 = ~(i9 | i8 | i7);
        int i12 = i + i5 + i6 + ((-112346298) * i4) + (505796074 * i3);
        int i13 = i12 * i12;
        int i14 = ((1543607772 * i) - 1525940224) + (1734765094 * i5) + (i7 * 95578661) + ((-95578661) * i10) + (95578661 * i11) + (1639186432 * i6) + (859308032 * i4) + (310902784 * i3) + (417529856 * i13);
        int i15 = (i * (-1233303660)) + 1670658458 + (i5 * (-1233302158)) + (i7 * 751) + (i10 * (-751)) + (i11 * 751) + (i6 * (-1233302909)) + (i4 * 1075253458) + (i3 * 745806526) + (i13 * 1512636416);
        return i14 + ((i15 * i15) * (-1737162752)) != 1 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r6, int r7, byte r8, java.lang.Object[] r9) {
        /*
            int r0 = r7 + 10
            int r8 = r8 * 3
            int r8 = r8 + 67
            int r6 = 63 - r6
            byte[] r1 = br.com.xpinc.xmd.domain.usecase.detection.DetectionDominator.$$a
            byte[] r0 = new byte[r0]
            int r7 = r7 + 9
            r2 = 0
            if (r1 != 0) goto L15
            r8 = r6
            r3 = r7
            r4 = r2
            goto L2c
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r0[r3] = r4
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L23:
            r4 = r1[r6]
            int r3 = r3 + 1
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r3 = r3 + r6
            int r6 = r8 + 1
            int r8 = r3 + (-1)
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.xmd.domain.usecase.detection.DetectionDominator.a(int, int, byte, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002c -> B:11:0x0031). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void c(int r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = br.com.xpinc.xmd.domain.usecase.detection.DetectionDominator.$$d
            int r7 = r7 * 2
            int r7 = r7 + 4
            int r6 = r6 * 25
            int r6 = 98 - r6
            int r8 = r8 * 2
            int r1 = r8 + 25
            byte[] r1 = new byte[r1]
            int r8 = r8 + 24
            r2 = 0
            if (r0 != 0) goto L19
            r6 = r7
            r3 = r8
            r4 = r2
            goto L31
        L19:
            r3 = r2
        L1a:
            r5 = r7
            r7 = r6
            r6 = r5
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L2c
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L2c:
            r3 = r0[r6]
            r5 = r7
            r7 = r6
            r6 = r5
        L31:
            int r7 = r7 + 1
            int r3 = -r3
            int r6 = r6 + r3
            int r6 = r6 + (-4)
            r3 = r4
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.xmd.domain.usecase.detection.DetectionDominator.c(int, short, byte, java.lang.Object[]):void");
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanion wakelockPlusApiCompanion = new WakelockPlusApiCompanion();
        char[] cArrIsEnabledMessage = WakelockPlusApiCompanion.IsEnabledMessage(ColorUtilsCompanion ^ (-1117065236237390306L), cArr, i);
        wakelockPlusApiCompanion.IsEnabledMessageCompanion = 4;
        int i3 = $11 + 5;
        $10 = i3 % 128;
        int i4 = i3 % 2;
        while (wakelockPlusApiCompanion.IsEnabledMessageCompanion < cArrIsEnabledMessage.length) {
            int i5 = $11 + 55;
            $10 = i5 % 128;
            int i6 = i5 % 2;
            wakelockPlusApiCompanion.FlutterError = wakelockPlusApiCompanion.IsEnabledMessageCompanion - 4;
            int i7 = wakelockPlusApiCompanion.IsEnabledMessageCompanion;
            try {
                Object[] objArr2 = {Long.valueOf(cArrIsEnabledMessage[wakelockPlusApiCompanion.IsEnabledMessageCompanion] ^ cArrIsEnabledMessage[wakelockPlusApiCompanion.IsEnabledMessageCompanion % 4]), Long.valueOf(wakelockPlusApiCompanion.FlutterError), Long.valueOf(ColorUtilsCompanion)};
                Object objColorUtils = ICustomTabsService.ColorUtils(557098457);
                if (objColorUtils == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (54901 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), TextUtils.getTrimmedLength("") + 603, 36 - KeyEvent.getDeadChar(0, 0), -628672483, false, $$g(b, b2, (byte) (b2 + 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE});
                }
                cArrIsEnabledMessage[i7] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                try {
                    Object[] objArr3 = {wakelockPlusApiCompanion, wakelockPlusApiCompanion};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(1617390644);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (TextUtils.getTrimmedLength("") + 38272), (ViewConfiguration.getFadingEdgeLength() >> 16) + 2762, Process.getGidForName("") + 42, -1680543248, false, $$g(b3, b4, b4), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objColorUtils2).invoke(null, objArr3);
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
        }
        objArr[0] = new String(cArrIsEnabledMessage, 4, cArrIsEnabledMessage.length - 4);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) throws Throwable {
        long j;
        int gidForName;
        Object[] objArrIsEnabledMessage$4d75375;
        int i;
        int i2;
        int i3;
        int i4;
        String[] strArr;
        Object[] objArr2;
        int i5;
        DetectionDominator detectionDominator = (DetectionDominator) objArr[0];
        String str = (String) objArr[1];
        int i6 = 2 % 2;
        int i7 = IsEnabledMessage + 19;
        FlutterError = i7 % 128;
        if (i7 % 2 == 0) {
            Object objColorUtils = ICustomTabsService.ColorUtils(1527995426);
            if (objColorUtils == null) {
                char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 1719);
                int iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 1587;
                int iCombineMeasuredStates = 20 - View.combineMeasuredStates(0, 0);
                byte[] bArr = $$a;
                Object[] objArr3 = new Object[1];
                a((byte) 59, bArr[28], bArr[7], objArr3);
                objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, iKeyCodeFromString, iCombineMeasuredStates, -1600077338, false, (String) objArr3[0], null);
            }
            j = ((Field) objColorUtils).getLong(null);
            gidForName = Process.getGidForName("");
            int i8 = 34 / 0;
        } else {
            Object objColorUtils2 = ICustomTabsService.ColorUtils(1527995426);
            if (objColorUtils2 == null) {
                char packedPositionGroup = (char) (ExpandableListView.getPackedPositionGroup(0L) + 1718);
                int i9 = 1587 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                int iNormalizeMetaState = 20 - KeyEvent.normalizeMetaState(0);
                byte[] bArr2 = $$a;
                Object[] objArr4 = new Object[1];
                a((byte) 59, bArr2[28], bArr2[7], objArr4);
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, i9, iNormalizeMetaState, -1600077338, false, (String) objArr4[0], null);
            }
            j = ((Field) objColorUtils2).getLong(null);
            gidForName = Process.getGidForName("");
        }
        Object[] objArr5 = new Object[1];
        b(-gidForName, new char[]{23578, 33979, 52606, 23675, 16722, 17940, 9077, 29586, 19049, 24433, 27696, 5389, 28749, 30071, 31254, 3852, 7735, 33555, GMTDateParser.HOURS, 57630, 1031, 39183, 11884, 56056, 13045, 45251}, objArr5);
        Class<?> cls = Class.forName((String) objArr5[0]);
        int size = View.MeasureSpec.getSize(0);
        int i10 = IsEnabledMessage;
        int i11 = (i10 ^ 121) + ((i10 & 121) << 1);
        FlutterError = i11 % 128;
        int i12 = i11 % 2;
        int i13 = -(-size);
        Object[] objArr6 = new Object[1];
        b((1 ^ i13) + ((i13 & 1) << 1), new char[]{35720, 30424, 42749, 35821, 45875, 11666, 41149, 61528, 40423, 44318, 1971, 38587, 42965, 34566, 4567, 36065, 51637, 29038, 27642}, objArr6);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr6[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils3 = ICustomTabsService.ColorUtils(-1037911562);
        if (objColorUtils3 == null) {
            char cLastIndexOf2 = (char) (1717 - TextUtils.lastIndexOf("", '0', 0));
            int bitsPerPixel = ImageFormat.getBitsPerPixel(0) + 1588;
            int i14 = 20 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
            byte b = $$a[6];
            byte b2 = b;
            Object[] objArr7 = new Object[1];
            a(b2, (byte) (b2 | 9), b, objArr7);
            objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf2, bitsPerPixel, i14, 965813298, false, (String) objArr7[0], null);
        }
        long j2 = (jLongValue - ((((Field) objColorUtils3).getLong(null) << 53) >>> 53)) >> 11;
        int i15 = IsEnabledMessage + 59;
        FlutterError = i15 % 128;
        int i16 = i15 % 2;
        if (j == j2) {
            Object objColorUtils4 = ICustomTabsService.ColorUtils(1355640484);
            if (objColorUtils4 == null) {
                char fadingEdgeLength = (char) (1718 - (ViewConfiguration.getFadingEdgeLength() >> 16));
                int maximumDrawingCacheSize = (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1587;
                int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 20;
                byte b3 = (byte) ($$b & 180);
                byte b4 = $$a[6];
                Object[] objArr8 = new Object[1];
                a(b3, b4, b4, objArr8);
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(fadingEdgeLength, maximumDrawingCacheSize, minimumFlingVelocity, -1417743520, false, (String) objArr8[0], null);
            }
            Object[] objArr9 = (Object[]) ((Field) objColorUtils4).get(null);
            objArrIsEnabledMessage$4d75375 = new Object[4];
            objArrIsEnabledMessage$4d75375[1] = new int[1];
            objArrIsEnabledMessage$4d75375[2] = new int[1];
            objArrIsEnabledMessage$4d75375[3] = new int[1];
            BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
            BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
            int i17 = ((int[]) objArr9[3])[0];
            int i18 = ((int[]) objArr9[2])[0];
            String[] strArr2 = (String[]) objArr9[0];
            int iIdentityHashCode = System.identityHashCode(detectionDominator);
            int i19 = ~iIdentityHashCode;
            int i20 = (i19 & 1737735315) | (1737735315 ^ i19);
            int i21 = 656529645 - (~(-(-((~((i20 & 1527647727) | (i20 ^ 1527647727))) * 433))));
            int i22 = ~(((-1527647728) & iIdentityHashCode) | ((-1527647728) ^ iIdentityHashCode));
            int i23 = ((i22 & 1737735315) | (1737735315 ^ i22)) * (-433);
            int i24 = ((((i21 | i23) << 1) - (i23 ^ i21)) - (~(-(-(((~((iIdentityHashCode & 1737735315) | (1737735315 ^ iIdentityHashCode))) | 613527568) * 433))))) - 1;
            int i25 = ~System.identityHashCode(detectionDominator);
            int i26 = ((~((840844031 & i25) | (840844031 ^ i25))) | (-539860021)) * (-983);
            int i27 = ((1356317189 | i26) << 1) - (i26 ^ 1356317189);
            int i28 = ~((i25 & (-539860021)) | ((-539860021) ^ i25));
            int i29 = ((i28 & 537657396) | (i28 ^ 537657396)) * 983;
            if (i24 <= (i27 & i29) + (i29 | i27)) {
                ((int[]) objArrIsEnabledMessage$4d75375[4])[0] = i17;
                ((int[]) objArrIsEnabledMessage$4d75375[3])[1] = i18;
                objArrIsEnabledMessage$4d75375[0] = strArr2;
                int iNextInt = new Random().nextInt();
                int i30 = ~iNextInt;
                i5 = 16058322 + ((iNextInt | 516830297) * (-859)) + (((~(iNextInt | (-42603530))) | (~(516830297 | i30))) * 859) + (((~(493153142 | i30)) | (-535756672)) * 859);
            } else {
                ((int[]) objArrIsEnabledMessage$4d75375[3])[0] = i17;
                ((int[]) objArrIsEnabledMessage$4d75375[2])[0] = i18;
                objArrIsEnabledMessage$4d75375[0] = strArr2;
                int i31 = (int) Runtime.getRuntime().totalMemory();
                int i32 = ~i31;
                i5 = 1363617442 + (((~(i32 | 235435959)) | (~(211758804 | i32)) | (-245334008)) * 464) + (((-33575204) | i31) * (-464)) + (((~(i31 | 235435959)) | (-245334008)) * 464);
            }
            int i33 = IsEnabledMessage;
            int i34 = (i33 & 113) + (i33 | 113);
            FlutterError = i34 % 128;
            int i35 = i34 % 2;
            int iIdentityHashCode2 = System.identityHashCode(detectionDominator);
            int i36 = ~i5;
            int i37 = ~((i36 & iIdentityHashCode2) | (i36 ^ iIdentityHashCode2));
            int i38 = ~iIdentityHashCode2;
            int i39 = ~((i38 ^ i5) | (i38 & i5));
            int i40 = (-(-(i5 * (-885)))) + (((i37 & i39) | (i37 ^ i39)) * 886);
            int i41 = ~iIdentityHashCode2;
            int i42 = IsEnabledMessage + 13;
            FlutterError = i42 % 128;
            int i43 = i42 % 2;
            int i44 = (-1772) * (~((i41 & i5) | (i41 ^ i5)));
            int i45 = (i40 & i44) + (i40 | i44);
            int i46 = -(-((~i38) * 886));
            int i47 = (i45 ^ i46) + ((i45 & i46) << 1);
            int iIdentityHashCode3 = System.identityHashCode(detectionDominator);
            int i48 = FlutterError;
            int i49 = (i48 & 15) + (i48 | 15);
            IsEnabledMessage = i49 % 128;
            int i50 = i49 % 2;
            int i51 = (i47 * (-159)) - 848313653;
            int i52 = ~i47;
            int i53 = ((i52 & (-778023509)) | ((-778023509) ^ i52)) * 160;
            int i54 = (i51 & i53) + (i51 | i53);
            int i55 = ~iIdentityHashCode3;
            int i56 = ~((i55 & i47) | (i55 ^ i47));
            int i57 = ~((i47 ^ (-778023509)) | ((-778023509) & i47));
            int i58 = i54 + (((i56 & i57) | (i56 ^ i57)) * (-160));
            int i59 = ~iIdentityHashCode3;
            int i60 = ~((i59 & 778023508) | (778023508 ^ i59));
            int i61 = ((i60 & i47) | (i47 ^ i60)) * 160;
            int i62 = (i58 ^ i61) + ((i61 & i58) << 1);
            int i63 = i62 << 13;
            int i64 = (i63 | i62) & (~(i62 & i63));
            int i65 = i64 >>> 17;
            int i66 = ((~i64) & i65) | ((~i65) & i64);
            int i67 = i66 << 5;
            ((int[]) objArrIsEnabledMessage$4d75375[1])[0] = ((~i66) & i67) | ((~i67) & i66);
        } else {
            int length = str != null ? str.length() : 0;
            try {
                Object[] objArr10 = {-460269223};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1830341669);
                if (objColorUtils5 == null) {
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion((char) ((Process.myTid() >> 22) + 10648), 1551 - Color.argb(0, 0, 0, 0), (-16777180) - Color.rgb(0, 0, 0), 1767157279, false, null, new Class[]{Integer.TYPE});
                }
                objArrIsEnabledMessage$4d75375 = R.string.IsEnabledMessage$4d75375(length, ((Constructor) objColorUtils5).newInstance(objArr10));
                int i68 = FlutterError + 43;
                IsEnabledMessage = i68 % 128;
                int i69 = i68 % 2;
                Object objColorUtils6 = ICustomTabsService.ColorUtils(1355640484);
                if (objColorUtils6 == null) {
                    char cIndexOf = (char) (1718 - TextUtils.indexOf("", ""));
                    int iLastIndexOf = 1586 - TextUtils.lastIndexOf("", '0', 0, 0);
                    int i70 = 20 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    byte b5 = (byte) ($$b & 180);
                    byte b6 = $$a[6];
                    Object[] objArr11 = new Object[1];
                    a(b5, b6, b6, objArr11);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iLastIndexOf, i70, -1417743520, false, (String) objArr11[0], null);
                }
                ((Field) objColorUtils6).set(null, objArrIsEnabledMessage$4d75375);
                try {
                    int trimmedLength = 1 - TextUtils.getTrimmedLength("");
                    char[] cArr = {23578, 33979, 52606, 23675, 16722, 17940, 9077, 29586, 19049, 24433, 27696, 5389, 28749, 30071, 31254, 3852, 7735, 33555, GMTDateParser.HOURS, 57630, 1031, 39183, 11884, 56056, 13045, 45251};
                    int i71 = FlutterError;
                    int i72 = (i71 & 87) + (i71 | 87);
                    IsEnabledMessage = i72 % 128;
                    int i73 = i72 % 2;
                    Object[] objArr12 = new Object[1];
                    b(trimmedLength, cArr, objArr12);
                    Class<?> cls2 = Class.forName((String) objArr12[0]);
                    Object[] objArr13 = new Object[1];
                    b((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), new char[]{35720, 30424, 42749, 35821, 45875, 11666, 41149, 61528, 40423, 44318, 1971, 38587, 42965, 34566, 4567, 36065, 51637, 29038, 27642}, objArr13);
                    long jLongValue2 = ((Long) cls2.getDeclaredMethod((String) objArr13[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(-1037911562);
                    if (objColorUtils7 == null) {
                        char c = (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 1718);
                        int i74 = (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1587;
                        int iGreen = Color.green(0) + 20;
                        byte b7 = $$a[6];
                        byte b8 = b7;
                        Object[] objArr14 = new Object[1];
                        a(b8, (byte) (b8 | 9), b7, objArr14);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(c, i74, iGreen, 965813298, false, (String) objArr14[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(1527995426);
                    if (objColorUtils8 == null) {
                        char cIndexOf2 = (char) (1718 - TextUtils.indexOf("", "", 0));
                        int deadChar = KeyEvent.getDeadChar(0, 0) + 1587;
                        int iAlpha = 20 - Color.alpha(0);
                        byte[] bArr3 = $$a;
                        Object[] objArr15 = new Object[1];
                        a((byte) 59, bArr3[28], bArr3[7], objArr15);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, deadChar, iAlpha, -1600077338, false, (String) objArr15[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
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
        int i75 = ((int[]) objArrIsEnabledMessage$4d75375[2])[0];
        int[] iArr = (int[]) objArrIsEnabledMessage$4d75375[3];
        int i76 = IsEnabledMessage;
        int i77 = (i76 & 45) + (i76 | 45);
        FlutterError = i77 % 128;
        int i78 = i77 % 2;
        int i79 = iArr[0];
        if (i79 == i75) {
            objArr2 = new Object[]{strArr, new int[1], new int[]{i}, new int[]{i}};
            int i80 = ((int[]) objArrIsEnabledMessage$4d75375[1])[0];
            int i81 = ((int[]) objArrIsEnabledMessage$4d75375[3])[0];
            int i82 = ((int[]) objArrIsEnabledMessage$4d75375[2])[0];
            String[] strArr3 = (String[]) objArrIsEnabledMessage$4d75375[0];
            int iMyUid = Process.myUid();
            int i83 = 661833246 + ((~((~iMyUid) | (-908148753))) * 433) + (((~(909900176 | iMyUid)) | (-933577332)) * (-433)) + (((~(iMyUid | (-933577332))) | 1751424) * 433);
            int i84 = (i80 ^ i83) + ((i80 & i83) << 1);
            int i85 = i84 << 13;
            int i86 = (i84 | i85) & (~(i84 & i85));
            int i87 = i86 >>> 17;
            int i88 = (i86 | i87) & (~(i86 & i87));
            ((int[]) objArr2[1])[0] = i88 ^ (i88 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr4 = (String[]) objArrIsEnabledMessage$4d75375[0];
            if (strArr4 != null) {
                for (int i89 = 0; i89 < strArr4.length; i89 = ((i89 & 1) << 1) + (i89 ^ 1)) {
                    arrayList.add(strArr4[i89]);
                }
            }
            Toast.makeText((Context) null, i79 / ((((i79 ^ (-1)) + (i79 << 1)) * i79) % 2), 0).show();
            Object[] objArr16 = new Object[4];
            objArr16[1] = new int[1];
            int[] iArr2 = new int[1];
            objArr16[2] = iArr2;
            int[] iArr3 = new int[1];
            objArr16[3] = iArr3;
            int i90 = IsEnabledMessage;
            int i91 = i90 + 109;
            FlutterError = i91 % 128;
            if (i91 % 2 == 0) {
                i = ((int[]) objArrIsEnabledMessage$4d75375[1])[1];
                i2 = ((int[]) objArrIsEnabledMessage$4d75375[4])[1];
                int i92 = ((int[]) objArrIsEnabledMessage$4d75375[5])[1];
                strArr = (String[]) objArrIsEnabledMessage$4d75375[0];
                i4 = i92;
                i3 = 2;
            } else {
                i = ((int[]) objArrIsEnabledMessage$4d75375[1])[0];
                i2 = ((int[]) objArrIsEnabledMessage$4d75375[3])[0];
                i3 = 2;
                i4 = ((int[]) objArrIsEnabledMessage$4d75375[2])[0];
                strArr = (String[]) objArrIsEnabledMessage$4d75375[0];
            }
            int i93 = i90 + 117;
            FlutterError = i93 % 128;
            int i94 = i93 % i3;
            iArr3[0] = i2;
            iArr2[0] = i4;
            objArr16[0] = strArr;
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i95 = (-288998158) + ((32983267 | elapsedCpuTime) * 376) + (((~((~elapsedCpuTime) | 129563887)) | 4653056) * (-376)) + (((~(elapsedCpuTime | (-129563888))) | (-105886733)) * 376);
            int iIdentityHashCode4 = System.identityHashCode(detectionDominator);
            int i96 = FlutterError + 63;
            int i97 = i96 % 128;
            IsEnabledMessage = i97;
            int i98 = i96 % 2;
            int i99 = -(-(i95 * 421));
            int i100 = (i99 << 1) - i99;
            int i101 = -(-((~(i95 | iIdentityHashCode4)) * 420));
            int i102 = (((i100 | i101) << 1) - (i101 ^ i100)) + 420;
            int i103 = ~i95;
            int i104 = ~(i103 | ((-1) ^ i103));
            int i105 = ((i97 | 121) << 1) - (i97 ^ 121);
            FlutterError = i105 % 128;
            int i106 = i105 % 2;
            int i107 = ~((~iIdentityHashCode4) | i95);
            int i108 = -(-(420 * ((i107 & i104) | (i104 ^ i107))));
            int i109 = (i102 & i108) + (i108 | i102);
            int iIdentityHashCode5 = System.identityHashCode(detectionDominator);
            int i110 = i109 * 714;
            int i111 = -(-(i * (-712)));
            int i112 = (i110 & i111) + (i110 | i111);
            int i113 = ~i109;
            int i114 = FlutterError;
            int i115 = (i114 & 31) + (i114 | 31);
            IsEnabledMessage = i115 % 128;
            int i116 = i115 % 2;
            int i117 = ~iIdentityHashCode5;
            int i118 = ~(i113 | i117);
            int i119 = ~i109;
            int i120 = i118 | (~((i119 & i) | (i119 ^ i)));
            int i121 = ~i;
            int i122 = (i121 ^ i109) | (i121 & i109);
            int i123 = ~((i122 & iIdentityHashCode5) | (i122 ^ iIdentityHashCode5));
            int i124 = (i112 - (~((-713) * ((i120 & i123) | (i120 ^ i123))))) - 1;
            int i125 = i109 | i121;
            int i126 = -(-((~((iIdentityHashCode5 & i125) | (i125 ^ iIdentityHashCode5))) * 1426));
            int i127 = (i124 ^ i126) + ((i126 & i124) << 1);
            int i128 = ~i;
            int i129 = i127 + ((~((i128 & i117) | (i128 ^ i117))) * 713);
            int i130 = i129 << 13;
            int i131 = (i130 | i129) & (~(i129 & i130));
            int i132 = i131 >>> 17;
            int i133 = ((~i131) & i132) | ((~i132) & i131);
            int i134 = i133 << 5;
            ((int[]) objArr16[1])[0] = ((~i133) & i134) | ((~i134) & i133);
            objArr2 = objArr16;
        }
        int i135 = ((int[]) objArr2[1])[0];
        int i136 = i135 * i135;
        int i137 = -(596620300 * i135);
        int i138 = i136 & i137;
        int i139 = ((i136 ^ i137) | i138) << 1;
        int i140 = -((i136 | i137) & (~i138));
        int iIdentityHashCode6 = System.identityHashCode(detectionDominator);
        int i141 = i140 * 659;
        int i142 = -(-(i139 * (-657)));
        int i143 = ((i141 | i142) << 1) - (i141 ^ i142);
        int i144 = ~((~i140) | i139);
        int i145 = ~i139;
        int i146 = ~(i145 | i140);
        int i147 = (i144 & i146) | (i144 ^ i146);
        int i148 = (iIdentityHashCode6 & i140) | (i140 ^ iIdentityHashCode6);
        int i149 = ~i148;
        int i150 = i143 + (((i147 & i149) | (i147 ^ i149)) * (-658)) + ((~((~i139) | i140)) * 658);
        int i151 = ~((i140 & i145) | (i145 ^ i140));
        int i152 = ~i148;
        int i153 = i150 + (((i151 & i152) | (i151 ^ i152)) * 658);
        int i154 = -(~(-(i135 * 943443790)));
        int iIdentityHashCode7 = System.identityHashCode(detectionDominator);
        int i155 = (i154 * (-209)) + (i153 * (-209));
        int i156 = ~i154;
        int i157 = ~i153;
        int i158 = -(-((~((i156 & i157) | (i156 ^ i157))) * 210));
        int i159 = (i155 & i158) + (i155 | i158);
        int i160 = ~iIdentityHashCode7;
        int i161 = ~((i157 ^ i160) | (i157 & i160));
        int i162 = ~i154;
        int i163 = ~((i162 ^ iIdentityHashCode7) | (i162 & iIdentityHashCode7));
        int i164 = -(-(((i161 & i163) | (i161 ^ i163)) * 210));
        int i165 = ((i159 | i164) << 1) - (i164 ^ i159);
        int i166 = IsEnabledMessage;
        int i167 = (i166 ^ 31) + ((i166 & 31) << 1);
        FlutterError = i167 % 128;
        int i168 = i167 % 2;
        int i169 = (i160 & i162) | (i162 ^ i160);
        int i170 = ~((i169 & i153) | (i169 ^ i153));
        int i171 = ~i153;
        int i172 = (i154 & i171) | (i171 ^ i154);
        int i173 = ~((i172 & iIdentityHashCode7) | (i172 ^ iIdentityHashCode7));
        int i174 = 210 * ((i173 & i170) | (i170 ^ i173));
        int i175 = (-2) - (((i165 & i174) + (i174 | i165)) ^ (-1));
        int i176 = i175 & (-469217559);
        int i177 = i175 | (-469217559);
        int iFlutterError = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        int i178 = i177 * 714;
        int i179 = -(-(i176 * (-712)));
        int i180 = ((i178 | i179) << 1) - (i178 ^ i179);
        int i181 = ~i177;
        int i182 = (~(i181 | i176)) | (~((~iFlutterError) | i181));
        int i183 = ~i176;
        int i184 = (i183 & i177) | (i183 ^ i177);
        int i185 = ~((i184 & iFlutterError) | (i184 ^ iFlutterError));
        int i186 = ((i182 & i185) | (i182 ^ i185)) * (-713);
        int i187 = ~i176;
        int i188 = (i177 & i187) | (i187 ^ i177);
        int i189 = ((((i180 | i186) << 1) - (i186 ^ i180)) - (~((~((i188 & iFlutterError) | (i188 ^ iFlutterError))) * 1426))) - 1;
        int i190 = ~iFlutterError;
        int i191 = -(-((~((i190 & i187) | (i187 ^ i190))) * 713));
        int i192 = (i189 ^ i191) + ((i191 & i189) << 1);
        int i193 = i192 >> 15;
        int i194 = ((((-262143) & i193) - (~(-(-(i193 | (-262143)))))) - 1) / 131072;
        int i195 = ((i194 ^ 1) | (i194 & 1)) << 1;
        int i196 = -(((~i194) & 1) | (i194 & (-2)));
        int i197 = (i195 ^ i196) + ((i195 & i196) << 1);
        int i198 = i192 & i197;
        int i199 = (i192 ^ i197) | i198;
        int iIdentityHashCode8 = System.identityHashCode(detectionDominator);
        int i200 = i199 * 50;
        int i201 = -(-(i198 * (-97)));
        int i202 = (i200 ^ i201) + ((i200 & i201) << 1);
        int i203 = ~i198;
        int i204 = ~iIdentityHashCode8;
        int i205 = -(-(((~((i203 ^ i204) | (i203 & i204))) | (~((i203 ^ i199) | (i203 & i199)))) * 98));
        int i206 = ((i202 | i205) << 1) - (i202 ^ i205);
        int i207 = ~i199;
        int i208 = ~((i204 & i207) | (i207 ^ i204));
        int i209 = (i203 & i208) | (i203 ^ i208);
        int i210 = ~(i199 | iIdentityHashCode8);
        int i211 = i206 + (((i209 & i210) | (i209 ^ i210)) * (-49));
        int i212 = ~i198;
        int i213 = ~((iIdentityHashCode8 & i212) | (i212 ^ iIdentityHashCode8));
        int i214 = ~((i198 & i199) | (i199 ^ i198));
        int i215 = (i211 - (~(((i214 & i213) | (i213 ^ i214)) * 49))) - 1;
        int i216 = i192 >> 19;
        int i217 = i216 & (-16383);
        int i218 = ((((i216 | (-16383)) & (~i217)) - (~(-(-(i217 << 1))))) - 1) / 8192;
        int i219 = i218 & 1;
        int i220 = ((i218 ^ 1) | i219) << 1;
        int i221 = -((i218 | 1) & (~i219));
        int i222 = -(i215 ^ ((i220 ^ i221) + ((i221 & i220) << 1)));
        int i223 = i222 & 2;
        int i224 = ((i222 ^ 2) | i223) << 1;
        int i225 = -((i222 | 2) & (~i223));
        int iFlutterError2 = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        int i226 = i225 * 70;
        int i227 = -(-(i224 * (-68)));
        int i228 = (i226 ^ i227) + ((i226 & i227) << 1);
        int i229 = ~i225;
        int i230 = ~i224;
        int i231 = i229 | i230;
        int i232 = ~((i231 & iFlutterError2) | (i231 ^ iFlutterError2));
        int i233 = (i225 ^ i224) | (i225 & i224);
        int i234 = ~((i233 & iFlutterError2) | (i233 ^ iFlutterError2));
        int i235 = -(-(((i232 & i234) | (i232 ^ i234)) * 69));
        int i236 = (i228 & i235) + (i235 | i228);
        int i237 = ~i225;
        int i238 = ~(i237 | i224);
        int i239 = ~(i237 | iFlutterError2);
        int i240 = (i239 & i238) | (i238 ^ i239);
        int i241 = ~((i224 & iFlutterError2) | (i224 ^ iFlutterError2));
        int i242 = ((i236 + (((i241 & i240) | (i240 ^ i241)) * (-69))) - (~(-(-((~(i225 | i230)) * 69))))) - 1;
        int i243 = i242 >> 26;
        int i244 = ((((i243 ^ (-127)) | (i243 & (-127))) << 1) - (((~i243) & (-127)) | (i243 & 126))) / 64;
        int i245 = i244 & 1;
        int i246 = (i244 ^ 1) | i245;
        int i247 = FlutterError;
        int i248 = (i247 & 103) + (i247 | 103);
        IsEnabledMessage = i248 % 128;
        int i249 = i248 % 2;
        int iFlutterError3 = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        int i250 = i246 * 50;
        int i251 = i245 * (-97);
        int i252 = (i250 & i251) + (i250 | i251);
        int i253 = ~i245;
        int i254 = ~iFlutterError3;
        int i255 = ~((i254 & i253) | (i253 ^ i254));
        int i256 = ~i245;
        int i257 = ~((i256 & i246) | (i256 ^ i246));
        int i258 = ((i255 & i257) | (i255 ^ i257)) * 98;
        int i259 = (i252 ^ i258) + ((i258 & i252) << 1);
        int i260 = ~((~i246) | (~iFlutterError3));
        int i261 = (i260 & i253) | (i253 ^ i260);
        int i262 = ~(i246 | iFlutterError3);
        int i263 = ((i261 & i262) | (i261 ^ i262)) * (-49);
        int i264 = ~(iFlutterError3 | i253);
        int i265 = ~((i245 & i246) | (i246 ^ i245));
        int i266 = (((i259 | i263) << 1) - (i263 ^ i259)) + (((i265 & i264) | (i264 ^ i265)) * 49);
        int i267 = i266 ^ 1;
        int i268 = ((i266 & 1) | i267) << 1;
        int i269 = -i267;
        int iIdentityHashCode9 = System.identityHashCode(detectionDominator);
        int i270 = i269 * 934;
        int i271 = -(-(i268 * (-932)));
        int i272 = ((i270 | i271) << 1) - (i270 ^ i271);
        int i273 = ~i268;
        int i274 = ~i269;
        int i275 = ~iIdentityHashCode9;
        int i276 = ~((i274 & i275) | (i274 ^ i275));
        int i277 = -(-(((i276 & i273) | (i273 ^ i276)) * (-933)));
        int i278 = (i272 ^ i277) + ((i277 & i272) << 1);
        int i279 = ~((i275 & i273) | (i273 ^ i275));
        int i280 = ~i268;
        int i281 = -(-((i279 | (~((i280 & i269) | (i280 ^ i269)))) * 933));
        int i282 = (i278 ^ i281) + ((i281 & i278) << 1);
        int i283 = (~(i269 | i268)) * 933;
        Intrinsics.checkNotNullParameter(str, "4\\0\\2\\25\\param".substring(17622 / (((-((i282 ^ i283) + ((i283 & i282) << 1))) & i242) * 979)));
        return null;
    }

    @Override // br.com.xpinc.xmd.domain.usecase.detection.Detection
    public final void IsEnabledMessage(String p0) throws Throwable {
        Object[] objArr;
        Object[] objArr2;
        int i;
        int i2;
        int i3;
        String[] strArr;
        int[] iArr;
        char c;
        Object[] objArr3;
        int length;
        Object obj;
        int i4 = 2 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char c2 = (char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
            int offsetBefore = 872 - TextUtils.getOffsetBefore("", 0);
            int offsetBefore2 = TextUtils.getOffsetBefore("", 0) + 35;
            byte[] bArr = $$a;
            Object[] objArr4 = new Object[1];
            a(bArr[4], bArr[34], bArr[28], objArr4);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c2, offsetBefore, offsetBefore2, 573025130, false, (String) objArr4[0], null);
        }
        Object obj2 = null;
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr5 = new Object[1];
        b(Color.green(0) + 1, new char[]{23578, 33979, 52606, 23675, 16722, 17940, 9077, 29586, 19049, 24433, 27696, 5389, 28749, 30071, 31254, 3852, 7735, 33555, GMTDateParser.HOURS, 57630, 1031, 39183, 11884, 56056, 13045, 45251}, objArr5);
        Class<?> cls = Class.forName((String) objArr5[0]);
        int i5 = -ExpandableListView.getPackedPositionGroup(0L);
        int iIdentityHashCode = System.identityHashCode(this);
        int i6 = IsEnabledMessage;
        int i7 = (i6 & 105) + (i6 | 105);
        int i8 = i7 % 128;
        FlutterError = i8;
        int i9 = i7 % 2 == 0 ? 302 / i5 : (i5 * 302) + 603;
        int i10 = ~i5;
        int i11 = ~iIdentityHashCode;
        int i12 = ~((i11 & i10) | (i10 ^ i11));
        int i13 = -(-(MstManager.ERROR_SPAY_MST_NOT_PREPARED * ((i12 & 1) | (i12 ^ 1))));
        int i14 = ((i9 | i13) << 1) - (i13 ^ i9);
        int i15 = ~i5;
        int i16 = ~((i15 ^ (-2)) | (i15 & (-2)));
        int i17 = ~((i15 & iIdentityHashCode) | (i15 ^ iIdentityHashCode));
        int i18 = (i17 & i16) | (i16 ^ i17);
        int i19 = ~iIdentityHashCode;
        int i20 = (i5 & i19) | (i19 ^ i5);
        int i21 = ~((i20 & 1) | (i20 ^ 1));
        int i22 = -(-(((i18 & i21) | (i18 ^ i21)) * (-301)));
        int i23 = (i14 ^ i22) + ((i22 & i14) << 1);
        int i24 = i8 + 121;
        IsEnabledMessage = i24 % 128;
        int i25 = i24 % 2;
        Object[] objArr6 = new Object[1];
        b((i23 - (~(-(-(301 * (~((i19 ^ 1) | (i19 & 1)))))))) - 1, new char[]{35720, 30424, 42749, 35821, 45875, 11666, 41149, 61528, 40423, 44318, 1971, 38587, 42965, 34566, 4567, 36065, 51637, 29038, 27642}, objArr6);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr6[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char c3 = (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
            int iRgb = (-16776344) - Color.rgb(0, 0, 0);
            int jumpTapTimeout = 35 - (ViewConfiguration.getJumpTapTimeout() >> 16);
            byte b = (byte) ($$b & 180);
            byte b2 = $$a[6];
            Object[] objArr7 = new Object[1];
            a(b, b2, b2, objArr7);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(c3, iRgb, jumpTapTimeout, -1719256914, false, (String) objArr7[0], null);
        }
        long j2 = (((Field) objColorUtils2).getLong(null) << 53) >>> 53;
        int i26 = FlutterError + 53;
        int i27 = i26 % 128;
        IsEnabledMessage = i27;
        if (i26 % 2 == 0 ? j != ((jLongValue - j2) >> 11) : j != ((jLongValue % j2) >> 43)) {
            if (p0 != null) {
                int i28 = (i27 ^ 119) + ((i27 & 119) << 1);
                FlutterError = i28 % 128;
                int i29 = i28 % 2;
                length = p0.length();
            } else {
                length = 0;
            }
            try {
                Object[] objArr8 = {1774092992};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getTapTimeout() >> 16), Color.blue(0) + 1188, 32 - TextUtils.lastIndexOf("", '0', 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr9 = {Integer.valueOf(length), 0, 1472909621, ((Constructor) objColorUtils3).newInstance(objArr8), false};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils4 == null) {
                    char cAxisFromString = (char) ((-1) - MotionEvent.axisFromString(""));
                    int i30 = (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 873;
                    int offsetAfter = 35 - TextUtils.getOffsetAfter("", 0);
                    byte[] bArr2 = $$a;
                    Object[] objArr10 = new Object[1];
                    a((byte) 59, bArr2[28], bArr2[7], objArr10);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(cAxisFromString, i30, offsetAfter, -905420359, false, (String) objArr10[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getScrollBarSize() >> 8), Color.alpha(0) + 1090, 52 - TextUtils.getOffsetAfter("", 0)), Boolean.TYPE});
                }
                objArr2 = (Object[]) ((Method) objColorUtils4).invoke(null, objArr9);
                Object objColorUtils5 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils5 == null) {
                    char cCombineMeasuredStates = (char) View.combineMeasuredStates(0, 0);
                    int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 872;
                    int size = View.MeasureSpec.getSize(0) + 35;
                    byte[] bArr3 = $$a;
                    Object[] objArr11 = new Object[1];
                    a((byte) 59, bArr3[28], bArr3[7], objArr11);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(cCombineMeasuredStates, longPressTimeout, size, 1224434860, false, (String) objArr11[0], null);
                }
                ((Field) objColorUtils5).set(null, objArr2);
                try {
                    int i31 = -View.MeasureSpec.makeMeasureSpec(0, 0);
                    int iFlutterError = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
                    int i32 = ~((~i31) | 1);
                    int i33 = (-2) | i31;
                    int i34 = FlutterError + 89;
                    int i35 = i34 % 128;
                    IsEnabledMessage = i35;
                    int i36 = i34 % 2;
                    int i37 = (iFlutterError & i31) | (i31 ^ iFlutterError);
                    int i38 = ((i31 * 659) - 657) + ((-658) * (i32 | (~i33) | (~i37)));
                    int i39 = (~((i31 & (-2)) | ((-2) ^ i31))) * 658;
                    int i40 = ((i38 | i39) << 1) - (i39 ^ i38);
                    int i41 = (i35 ^ 27) + ((i35 & 27) << 1);
                    FlutterError = i41 % 128;
                    int i42 = i41 % 2;
                    int i43 = ~i33;
                    int i44 = ~i37;
                    int i45 = 658 * ((i43 & i44) | (i43 ^ i44));
                    Object[] objArr12 = new Object[1];
                    b((i40 & i45) + (i45 | i40), new char[]{23578, 33979, 52606, 23675, 16722, 17940, 9077, 29586, 19049, 24433, 27696, 5389, 28749, 30071, 31254, 3852, 7735, 33555, GMTDateParser.HOURS, 57630, 1031, 39183, 11884, 56056, 13045, 45251}, objArr12);
                    Class<?> cls2 = Class.forName((String) objArr12[0]);
                    int scrollDefaultDelay = ViewConfiguration.getScrollDefaultDelay() >> 16;
                    int i46 = IsEnabledMessage + 121;
                    FlutterError = i46 % 128;
                    int i47 = i46 % 2;
                    int iIdentityHashCode2 = System.identityHashCode(this);
                    int i48 = scrollDefaultDelay * 370;
                    int i49 = ((i48 | 370) << 1) - (i48 ^ 370);
                    int i50 = (scrollDefaultDelay ^ 1) | (scrollDefaultDelay & 1);
                    int i51 = IsEnabledMessage + 41;
                    int i52 = i51 % 128;
                    FlutterError = i52;
                    int i53 = i51 % 2;
                    int i54 = ~iIdentityHashCode2;
                    int i55 = (-369) * ((i50 ^ i54) | (i50 & i54));
                    int i56 = ((i49 | i55) << 1) - (i49 ^ i55);
                    int i57 = ~scrollDefaultDelay;
                    int i58 = (i57 ^ i54) | (i54 & i57);
                    int i59 = i56 + (((~i58) | 1) * (-369));
                    int i60 = ((-2) & scrollDefaultDelay) | ((-2) ^ scrollDefaultDelay);
                    int i61 = i52 + 95;
                    IsEnabledMessage = i61 % 128;
                    if (i61 % 2 != 0) {
                        int i62 = ~i60;
                        int i63 = ~(scrollDefaultDelay | iIdentityHashCode2);
                        int i64 = (i63 & i62) | (i62 ^ i63);
                        int i65 = ~(i58 | 1);
                        int i66 = (i64 & i65) | (i64 ^ i65);
                        int i67 = -(-((i66 & 369) + (i66 | 369)));
                        Object[] objArr13 = new Object[1];
                        b((i59 & i67) + (i67 | i59), new char[]{35720, 30424, 42749, 35821, 45875, 11666, 41149, 61528, 40423, 44318, 1971, 38587, 42965, 34566, 4567, 36065, 51637, 29038, 27642}, objArr13);
                        obj = objArr13[0];
                    } else {
                        int i68 = ~i60;
                        int i69 = ~((scrollDefaultDelay & iIdentityHashCode2) | (scrollDefaultDelay ^ iIdentityHashCode2));
                        int i70 = (i69 & i68) | (i68 ^ i69);
                        int i71 = (~iIdentityHashCode2) | i57;
                        int i72 = ~((i71 & 1) | (i71 ^ 1));
                        int i73 = i70 ^ i72;
                        Object[] objArr14 = new Object[1];
                        b(i59 + (((i70 & i72) | i73) * 369), new char[]{35720, 30424, 42749, 35821, 45875, 11666, 41149, 61528, 40423, 44318, 1971, 38587, 42965, 34566, 4567, 36065, 51637, 29038, 27642}, objArr14);
                        obj = objArr14[0];
                    }
                    long jLongValue2 = ((Long) cls2.getDeclaredMethod((String) obj, new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils6 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils6 == null) {
                        char c4 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                        int mode = 872 - View.MeasureSpec.getMode(0);
                        int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 35;
                        byte b3 = (byte) ($$b & 180);
                        byte b4 = $$a[6];
                        Object[] objArr15 = new Object[1];
                        a(b3, b4, b4, objArr15);
                        objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c4, mode, windowTouchSlop, -1719256914, false, (String) objArr15[0], null);
                    }
                    ((Field) objColorUtils6).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils7 == null) {
                        char jumpTapTimeout2 = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                        int iIndexOf = 872 - TextUtils.indexOf("", "", 0);
                        int iRgb2 = Color.rgb(0, 0, 0) + 16777251;
                        byte[] bArr4 = $$a;
                        Object[] objArr16 = new Object[1];
                        a(bArr4[4], bArr4[34], bArr4[28], objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(jumpTapTimeout2, iIndexOf, iRgb2, 573025130, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf2);
                    int i74 = IsEnabledMessage + 31;
                    FlutterError = i74 % 128;
                    int i75 = i74 % 2;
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
        } else {
            int i76 = (i27 ^ 95) + ((i27 & 95) << 1);
            FlutterError = i76 % 128;
            if (i76 % 2 == 0) {
                Object objColorUtils8 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils8 == null) {
                    char maxKeyCode = (char) (KeyEvent.getMaxKeyCode() >> 16);
                    int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0) + 872;
                    int iRgb3 = (-16777181) - Color.rgb(0, 0, 0);
                    byte[] bArr5 = $$a;
                    Object[] objArr17 = new Object[1];
                    a((byte) 59, bArr5[28], bArr5[7], objArr17);
                    objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(maxKeyCode, iResolveSizeAndState, iRgb3, 1224434860, false, (String) objArr17[0], null);
                }
                objArr = (Object[]) ((Field) objColorUtils8).get(null);
                objArr2 = new Object[3];
                objArr2[1] = new int[0];
                objArr2[3] = new int[0];
                objArr2[5] = new int[0];
                i = 1;
            } else {
                Object objColorUtils9 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils9 == null) {
                    char edgeSlop = (char) (ViewConfiguration.getEdgeSlop() >> 16);
                    int iGreen = 872 - Color.green(0);
                    int iKeyCodeFromString = 35 - KeyEvent.keyCodeFromString("");
                    byte[] bArr6 = $$a;
                    Object[] objArr18 = new Object[1];
                    a((byte) 59, bArr6[28], bArr6[7], objArr18);
                    objColorUtils9 = ICustomTabsService.IsEnabledMessageCompanion(edgeSlop, iGreen, iKeyCodeFromString, 1224434860, false, (String) objArr18[0], null);
                }
                objArr = (Object[]) ((Field) objColorUtils9).get(null);
                Object[] objArr19 = new Object[4];
                objArr19[0] = new int[1];
                objArr19[2] = new int[1];
                objArr19[3] = new int[1];
                objArr2 = objArr19;
                i = 0;
            }
            int i77 = FlutterError;
            int i78 = (i77 & 103) + (i77 | 103);
            int i79 = i78 % 128;
            IsEnabledMessage = i79;
            if (i78 % 2 != 0) {
                i2 = ((int[]) objArr[4])[0];
                i3 = ((int[]) objArr[5])[1];
                strArr = (String[]) objArr[1];
            } else {
                i2 = ((int[]) objArr[2])[0];
                i3 = ((int[]) objArr[3])[0];
                strArr = (String[]) objArr[1];
            }
            int i80 = i79 + 117;
            FlutterError = i80 % 128;
            if (i80 % 2 == 0) {
                Object obj3 = objArr2[3];
                ((int[]) obj3)[1] = i2;
                iArr = (int[]) obj3;
            } else {
                ((int[]) objArr2[2])[0] = i2;
                iArr = (int[]) objArr2[3];
            }
            iArr[0] = i3;
            objArr2[1] = strArr;
            int iIdentityHashCode3 = System.identityHashCode(this);
            int i81 = (-265095740) + (((~((-751121941) | iIdentityHashCode3)) | 134296080) * 1504) + ((~(iIdentityHashCode3 | (-616825861))) * (-1504)) + 1302844864 + i;
            int iIdentityHashCode4 = System.identityHashCode(this);
            int i82 = i81 * 141;
            int i83 = (i82 ^ 1423992889) + ((i82 & 1423992889) << 1);
            int i84 = ~i81;
            int i85 = ~((i84 ^ 1472909621) | (i84 & 1472909621));
            int i86 = ~((i84 ^ iIdentityHashCode4) | (i84 & iIdentityHashCode4));
            int i87 = i83 + (((i85 & i86) | (i85 ^ i86)) * (-280));
            int i88 = ~i81;
            int i89 = ~((i88 & iIdentityHashCode4) | (i88 ^ iIdentityHashCode4));
            int i90 = ~(((-1472909622) & iIdentityHashCode4) | ((-1472909622) ^ iIdentityHashCode4));
            int i91 = (i87 - (~(-(-(((i89 & i90) | (i89 ^ i90)) * 140))))) - 1;
            int i92 = ((-1472909622) & i84) | (i84 ^ (-1472909622));
            int i93 = ~((i92 & iIdentityHashCode4) | (i92 ^ iIdentityHashCode4));
            int i94 = ~iIdentityHashCode4;
            int i95 = (~((i84 & i94) | (i84 ^ i94) | 1472909621)) | i93;
            int i96 = ~iIdentityHashCode4;
            int i97 = ~((i96 & (-1472909622)) | ((-1472909622) ^ i96) | i81);
            int i98 = i91 + (((i97 & i95) | (i95 ^ i97)) * 140);
            int i99 = i98 << 13;
            int i100 = (i99 & (~i98)) | ((~i99) & i98);
            int i101 = i100 >>> 17;
            int i102 = (i100 | i101) & (~(i100 & i101));
            int i103 = i102 << 5;
            ((int[]) objArr2[0])[0] = (i102 | i103) & (~(i102 & i103));
            c = 3;
        }
        int i104 = ((int[]) objArr2[c])[0];
        int i105 = ((int[]) objArr2[2])[0];
        int i106 = IsEnabledMessage + 25;
        int i107 = i106 % 128;
        FlutterError = i107;
        if (i106 % 2 == 0) {
            obj2.hashCode();
            throw null;
        }
        if (i105 == i104) {
            objArr3 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i108 = (i107 & 97) + (i107 | 97);
            IsEnabledMessage = i108 % 128;
            int i109 = i108 % 2;
            int i110 = ((int[]) objArr2[0])[0];
            int i111 = ((int[]) objArr2[2])[0];
            int i112 = ((int[]) objArr2[3])[0];
            String[] strArr2 = (String[]) objArr2[1];
            int i113 = (i107 & 113) + (i107 | 113);
            IsEnabledMessage = i113 % 128;
            int i114 = i113 % 2;
            int iIdentityHashCode5 = System.identityHashCode(this);
            int i115 = ~iIdentityHashCode5;
            int i116 = i110 + (-705481228) + ((iIdentityHashCode5 | 133975152) * 140) + (((~(133975152 | i115)) | 939561220) * (-280)) + (((~(iIdentityHashCode5 | (-939561221))) | (~(1021615380 | i115)) | 51920992) * 140);
            int i117 = i116 << 13;
            int i118 = (i117 | i116) & (~(i116 & i117));
            int i119 = i118 >>> 17;
            int i120 = (i118 | i119) & (~(i118 & i119));
            ((int[]) objArr3[0])[0] = i120 ^ (i120 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            int i121 = FlutterError;
            int i122 = i121 + 1;
            IsEnabledMessage = i122 % 128;
            int i123 = i122 % 2;
            String[] strArr3 = (String[]) objArr2[1];
            if (strArr3 != null) {
                int i124 = i121 + 49;
                IsEnabledMessage = i124 % 128;
                int i125 = i124 % 2;
                int i126 = (i121 & 109) + (i121 | 109);
                IsEnabledMessage = i126 % 128;
                int i127 = i126 % 2;
                int i128 = 0;
                while (i128 < strArr3.length) {
                    int i129 = IsEnabledMessage;
                    int i130 = (i129 ^ 73) + ((i129 & 73) << 1);
                    FlutterError = i130 % 128;
                    if (i130 % 2 == 0) {
                        arrayList.add(strArr3[i128]);
                        i128 = ((i128 | 21) << 1) - (i128 ^ 21);
                    } else {
                        arrayList.add(strArr3[i128]);
                        int i131 = ((i128 | 55) << 1) - (i128 ^ 55);
                        i128 = (i131 & (-54)) + (i131 | (-54));
                    }
                }
            }
            Toast.makeText((Context) null, i105 / (((i105 - 1) * i105) % 2), 0).show();
            objArr3 = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i132 = ((int[]) objArr2[0])[0];
            int i133 = ((int[]) objArr2[2])[0];
            int i134 = ((int[]) objArr2[3])[0];
            String[] strArr4 = (String[]) objArr2[1];
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int i135 = 1623819396 + (((~((-86115339) | (~elapsedCpuTime))) | (~(1069475194 | elapsedCpuTime))) * (-272)) + (((~((-1068155931) | elapsedCpuTime)) | 982040592) * (-272)) + (((~(elapsedCpuTime | 1068155930)) | 87434602) * 272);
            int iIdentityHashCode6 = System.identityHashCode(this);
            int i136 = i135 * 829;
            int i137 = ~i135;
            int i138 = ~(i137 | ((-1) ^ i137));
            int i139 = ~iIdentityHashCode6;
            int i140 = ~((i139 & i135) | (i139 ^ i135));
            int i141 = ((i138 & i140) | (i138 ^ i140)) * (-828);
            int i142 = ~iIdentityHashCode6;
            int i143 = (((((i136 ^ i141) + ((i136 & i141) << 1)) - (~(((i142 & i135) | (i135 ^ i142)) * (-828)))) - 1) - (~((~i135) * 828))) - 1;
            int i144 = ((i132 | i143) << 1) - (i132 ^ i143);
            int i145 = i144 << 13;
            int i146 = ((~i144) & i145) | ((~i145) & i144);
            int i147 = i146 >>> 17;
            int i148 = (i146 | i147) & (~(i146 & i147));
            ((int[]) objArr3[0])[0] = i148 ^ (i148 << 5);
        }
        int i149 = ((int[]) objArr3[0])[0];
        int i150 = i149 * i149;
        int i151 = -(~(-(748078537 * i149)));
        int iIdentityHashCode7 = System.identityHashCode(this);
        int i152 = ((i151 * 375) - (~(i150 * (-747)))) - 1;
        int i153 = ~i151;
        int i154 = ~((i153 ^ i150) | (i153 & i150));
        int i155 = ~iIdentityHashCode7;
        int i156 = (i152 - (~((i154 | (~((i155 & i151) | (i155 ^ i151)))) * (-374)))) - 1;
        int i157 = ~i150;
        int i158 = (~((i157 & i151) | (i157 ^ i151))) * 748;
        int i159 = (i156 ^ i158) + ((i156 & i158) << 1);
        int i160 = ~i150;
        int i161 = ~((i160 & i153) | (i153 ^ i160));
        int i162 = IsEnabledMessage + 17;
        FlutterError = i162 % 128;
        int i163 = i162 % 2;
        int i164 = (i159 - (~(-(-(374 * (i161 | (~(i151 | (~iIdentityHashCode7))))))))) - 2;
        int i165 = -(i149 * (-346382935));
        int i166 = i164 ^ i165;
        int i167 = -(-((i165 & i164) << 1));
        int i168 = ((i166 | i167) << 1) - (i167 ^ i166);
        int i169 = i168 & (-1211017295);
        int i170 = -(-(((-1211017295) ^ i168) | i169));
        int i171 = ((i169 | i170) << 1) - (i170 ^ i169);
        int i172 = i171 >> 29;
        int i173 = i172 & (-15);
        int i174 = ((i172 ^ (-15)) | i173) << 1;
        int i175 = -((i172 | (-15)) & (~i173));
        int iIdentityHashCode8 = System.identityHashCode(this);
        int i176 = i175 * (-1529);
        int i177 = i174 * (-764);
        int i178 = ((i176 | i177) << 1) - (i176 ^ i177);
        int i179 = ~i175;
        int i180 = ~i174;
        int i181 = ~iIdentityHashCode8;
        int i182 = ~((i179 ^ i180) | (i179 & i180) | i181);
        int i183 = ~i175;
        int i184 = (i183 ^ i174) | (i183 & i174);
        int i185 = ~((i184 & iIdentityHashCode8) | (i184 ^ iIdentityHashCode8));
        int i186 = (i182 & i185) | (i182 ^ i185);
        int i187 = IsEnabledMessage;
        int i188 = ((i187 | 71) << 1) - (i187 ^ 71);
        FlutterError = i188 % 128;
        int i189 = i188 % 2;
        int i190 = (i180 ^ i175) | (i180 & i175);
        int i191 = ~((i190 & iIdentityHashCode8) | (i190 ^ iIdentityHashCode8));
        int i192 = 765 * ((i186 & i191) | (i186 ^ i191));
        int i193 = ((i178 | i192) << 1) - (i178 ^ i192);
        int i194 = ~i174;
        int i195 = ~((i194 & i179) | (i179 ^ i194));
        int i196 = ~iIdentityHashCode8;
        int i197 = ~((i196 & i183) | (i183 ^ i196));
        int i198 = (i193 - (~(((i195 & i197) | (i195 ^ i197)) * 1530))) - 1;
        int i199 = ~((i179 ^ iIdentityHashCode8) | (iIdentityHashCode8 & i179));
        int i200 = (i180 ^ i181) | (i180 & i181);
        int i201 = ~((i175 & i200) | (i200 ^ i175));
        int i202 = ((i198 - (~(((i201 & i199) | (i199 ^ i201)) * 765))) - 1) / 8;
        int iFlutterError2 = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        int i203 = 742 + (i202 * 371);
        int i204 = ~i202;
        int i205 = ~iFlutterError2;
        int i206 = ~(i204 | i205);
        int i207 = ~(((-3) & iFlutterError2) | ((-3) ^ iFlutterError2));
        int i208 = ((i206 & i207) | (i206 ^ i207)) * (-370);
        int i209 = (i203 & i208) + (i208 | i203);
        int i210 = (~(iFlutterError2 | (~i202))) | (~(((-3) & i205) | ((-3) ^ i205)));
        int i211 = (2 ^ i202) | (2 & i202);
        int i212 = ~i211;
        int i213 = (i209 - (~(((i210 & i212) | (i210 ^ i212)) * (-370)))) - 1;
        int i214 = (~i211) * 370;
        int i215 = ((i213 & i214) + (i214 | i213)) - 1;
        int i216 = ((~i215) & i171) | ((~i171) & i215);
        int i217 = (i215 & i171) << 1;
        int iIdentityHashCode9 = System.identityHashCode(this);
        int i218 = i217 * 50;
        int i219 = -(-(i216 * (-97)));
        int i220 = ((i218 | i219) << 1) - (i218 ^ i219);
        int i221 = ~i216;
        int i222 = ~iIdentityHashCode9;
        int i223 = FlutterError + 59;
        IsEnabledMessage = i223 % 128;
        int i224 = i223 % 2;
        int i225 = ((i221 ^ i222) | (i221 & i222)) ^ (-1);
        int i226 = ~((i221 ^ i217) | (i221 & i217));
        int i227 = 98 * ((i225 & i226) | (i225 ^ i226));
        int i228 = (i220 ^ i227) + ((i220 & i227) << 1);
        int i229 = ~i217;
        int i230 = ~((i222 & i229) | (i229 ^ i222));
        int i231 = (i221 & i230) | (i221 ^ i230);
        int i232 = ~((i217 ^ iIdentityHashCode9) | (i217 & iIdentityHashCode9));
        int i233 = (i228 - (~(-(-(((i231 & i232) | (i231 ^ i232)) * (-49)))))) - 1;
        int i234 = ~(iIdentityHashCode9 | (~i216));
        int i235 = ~((i216 & i217) | (i217 ^ i216));
        int i236 = -(-(((i235 & i234) | (i234 ^ i235)) * 49));
        int i237 = (i233 ^ i236) + ((i236 & i233) << 1);
        int i238 = i171 >> 22;
        int i239 = i238 & (-2047);
        int i240 = (i238 | (-2047)) & (~i239);
        int i241 = i239 << 1;
        int iIdentityHashCode10 = System.identityHashCode(this);
        int i242 = (i241 * PaymentManager.ERROR_TRANSACTION_CLOSED) + (i240 * PaymentManager.ERROR_TRANSACTION_CLOSED);
        int i243 = IsEnabledMessage;
        int i244 = (i243 & 77) + (i243 | 77);
        FlutterError = i244 % 128;
        int i245 = i244 % 2;
        int i246 = ~i240;
        int i247 = ~iIdentityHashCode10;
        int i248 = ~((i246 ^ i247) | (i246 & i247));
        int i249 = 226 * ((i248 & i241) | (i241 ^ i248));
        int i250 = ((i242 | i249) << 1) - (i242 ^ i249);
        int i251 = ~i241;
        int i252 = ~((i251 & i240) | (i251 ^ i240));
        int i253 = ~i241;
        int i254 = i252 | (~((i253 & iIdentityHashCode10) | (i253 ^ iIdentityHashCode10)));
        int i255 = (~i240) | i247;
        int i256 = ~((i255 & i241) | (i255 ^ i241));
        int i257 = -(-(((i256 & i254) | (i254 ^ i256)) * PaymentManager.ERROR_ADDRESS_UPDATED_TIME_OUT));
        int i258 = ((i250 | i257) << 1) - (i257 ^ i250);
        int i259 = -(-((~(i246 | iIdentityHashCode10)) * 113));
        int i260 = ((i258 ^ i259) + ((i259 & i258) << 1)) / 1024;
        int i261 = i260 & 1;
        int i262 = ((~i261) & (i260 | 1)) + (i261 << 1);
        int i263 = -((~(i237 & i262)) & (i237 | i262));
        int i264 = i263 & 3;
        int i265 = i264 + ((i263 ^ 3) | i264);
        int i266 = i265 >> 17;
        int i267 = (-65535) & i266;
        int i268 = ((i267 - (~(-(-((i266 ^ (-65535)) | i267))))) - 1) / 32768;
        int i269 = i268 ^ 1;
        int i270 = i243 + 1;
        FlutterError = i270 % 128;
        int i271 = i270 % 2;
        int i272 = (i268 & 1) << 1;
        int iFlutterError3 = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        int i273 = i272 * 399;
        int i274 = i269 * 399;
        int i275 = (i273 ^ i274) + ((i273 & i274) << 1);
        int i276 = ~i272;
        int i277 = ~((i276 & i269) | (i276 ^ i269));
        int i278 = ~i269;
        int i279 = ~((i278 ^ i272) | (i278 & i272));
        int i280 = (i277 & i279) | (i277 ^ i279);
        int i281 = ~i269;
        int i282 = ~((i281 ^ iFlutterError3) | (i281 & iFlutterError3));
        int i283 = ((i275 + (((i280 & i282) | (i280 ^ i282)) * 398)) - (~(-(-(((i272 ^ i269) | (i272 & i269)) * (-1194)))))) - 1;
        int i284 = ~iFlutterError3;
        int i285 = ~((i284 & i278) | (i278 ^ i284));
        int i286 = ~i272;
        int i287 = ~((i269 & i286) | (i286 ^ i269));
        int i288 = (i287 & i285) | (i285 ^ i287);
        int i289 = ~((i272 & i281) | (i281 ^ i272));
        int i290 = -(-(((i289 & i288) | (i288 ^ i289)) * 398));
        int i291 = (i283 & i290) + (i290 | i283);
        int i292 = i291 & 1;
        int i293 = (i291 ^ 1) | i292;
        int iFlutterError4 = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        int i294 = (i293 * SpaySdk.ERROR_SDK_NOT_SUPPORTED_FOR_THIS_REGION) + (i292 * 302);
        int i295 = (~((i293 ^ i292) | (i293 & i292) | iFlutterError4)) * (-301);
        int i296 = (i294 & i295) + (i294 | i295);
        int i297 = ~i292;
        int i298 = ~((i297 ^ iFlutterError4) | (i297 & iFlutterError4));
        int i299 = ~iFlutterError4;
        int i300 = ~((i299 & i293) | (i299 ^ i293));
        int i301 = (i296 - (~(-(-(((i298 & i300) | (i298 ^ i300)) * (-301)))))) - 1;
        int i302 = ~i293;
        int i303 = ~((i302 & iFlutterError4) | (i302 ^ iFlutterError4));
        Intrinsics.checkNotNullParameter(p0, "1\\0\\param".substring(6504 / (((-(i301 + (((i297 & i303) | (i297 ^ i303)) * 301))) & i265) * 542)));
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) throws Throwable {
        int length;
        Object[] objArr2;
        int i;
        int i2;
        int i3;
        int i4;
        Object[] objArr3;
        int i5;
        String[] strArr;
        Object obj;
        DetectionDominator detectionDominator = (DetectionDominator) objArr[0];
        String str = (String) objArr[1];
        int i6 = 2 % 2;
        int i7 = FlutterError + 69;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        Object objColorUtils = ICustomTabsService.ColorUtils(-679443867);
        if (objColorUtils == null) {
            char c = (char) (54900 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
            int touchSlop = (ViewConfiguration.getTouchSlop() >> 8) + 603;
            int tapTimeout = 36 - (ViewConfiguration.getTapTimeout() >> 16);
            Object[] objArr4 = new Object[1];
            a(r5[34], (byte) (-$$a[30]), r5[28], objArr4);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(c, touchSlop, tapTimeout, 741547937, false, (String) objArr4[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        int i9 = (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
        int iIdentityHashCode = System.identityHashCode(detectionDominator);
        int i10 = i9 * 868;
        int i11 = (i10 & 868) + (i10 | 868);
        int i12 = ~i9;
        int i13 = ~iIdentityHashCode;
        int i14 = ~((i13 & i12) | (i12 ^ i13));
        int i15 = ~iIdentityHashCode;
        int i16 = ~(((-2) ^ i15) | ((-2) & i15));
        int i17 = ((i16 & i14) | (i14 ^ i16)) * (-867);
        int i18 = ((i11 | i17) << 1) - (i17 ^ i11);
        int i19 = ~i9;
        int i20 = ~((i19 ^ (-2)) | (i19 & (-2)));
        int i21 = ~((i19 & iIdentityHashCode) | (i19 ^ iIdentityHashCode));
        int i22 = (i21 & i20) | (i20 ^ i21);
        int i23 = ~(((-2) ^ iIdentityHashCode) | ((-2) & iIdentityHashCode));
        int i24 = ((i22 & i23) | (i22 ^ i23)) * (-1734);
        int i25 = ((i18 | i24) << 1) - (i24 ^ i18);
        int i26 = i12 | (-2);
        int i27 = ~((i26 & i15) | (i26 ^ i15));
        int i28 = (i12 ^ 1) | (i12 & 1);
        int i29 = ~((i28 & iIdentityHashCode) | (i28 ^ iIdentityHashCode));
        int i30 = (i27 & i29) | (i27 ^ i29);
        int i31 = ~(((-2) & i9) | ((-2) ^ i9) | iIdentityHashCode);
        Object[] objArr5 = new Object[1];
        b(i25 + (((i31 & i30) | (i30 ^ i31)) * 867), new char[]{23578, 33979, 52606, 23675, 16722, 17940, 9077, 29586, 19049, 24433, 27696, 5389, 28749, 30071, 31254, 3852, 7735, 33555, GMTDateParser.HOURS, 57630, 1031, 39183, 11884, 56056, 13045, 45251}, objArr5);
        Class<?> cls = Class.forName((String) objArr5[0]);
        int i32 = -(CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
        int iFlutterError = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        int i33 = (i32 * 758) - 756;
        int i34 = ~iFlutterError;
        int i35 = -(-((i32 | i34) * (-757)));
        int i36 = (i33 ^ i35) + ((i33 & i35) << 1);
        int i37 = ((-2) ^ i32) | ((-2) & i32);
        int i38 = -(-((~((i37 & iFlutterError) | (i37 ^ iFlutterError))) * 1514));
        int i39 = (i36 ^ i38) + ((i38 & i36) << 1);
        int i40 = ~((~i32) | (-2));
        int i41 = ~((-2) | i34);
        int i42 = (i32 & 1) | (i32 ^ 1);
        int i43 = ((~((i42 & iFlutterError) | (i42 ^ iFlutterError))) | (i40 & i41) | (i40 ^ i41)) * 757;
        Object[] objArr6 = new Object[1];
        b(((i39 | i43) << 1) - (i43 ^ i39), new char[]{35720, 30424, 42749, 35821, 45875, 11666, 41149, 61528, 40423, 44318, 1971, 38587, 42965, 34566, 4567, 36065, 51637, 29038, 27642}, objArr6);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr6[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(321074083);
        if (objColorUtils2 == null) {
            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 54902);
            int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 603;
            int doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 36;
            byte b = (byte) ($$b & 180);
            byte b2 = $$a[6];
            Object[] objArr7 = new Object[1];
            a(b, b2, b2, objArr7);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cLastIndexOf, maxKeyCode, doubleTapTimeout, -393171353, false, (String) objArr7[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i44 = FlutterError + 119;
            IsEnabledMessage = i44 % 128;
            if (i44 % 2 != 0) {
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1597055959);
                if (objColorUtils3 == null) {
                    char trimmedLength = (char) (TextUtils.getTrimmedLength("") + 54901);
                    int i45 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 603;
                    int iMakeMeasureSpec = 36 - View.MeasureSpec.makeMeasureSpec(0, 0);
                    byte b3 = $$a[6];
                    byte b4 = b3;
                    Object[] objArr8 = new Object[1];
                    a(b4, (byte) (b4 | 9), b3, objArr8);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength, i45, iMakeMeasureSpec, -1534935533, false, (String) objArr8[0], null);
                }
                objArr3 = (Object[]) ((Field) objColorUtils3).get(null);
                objArr2 = new Object[2];
                objArr2[0] = new int[1];
                objArr2[1] = new int[0];
                objArr2[4] = new int[1];
                i5 = 2;
            } else {
                Object objColorUtils4 = ICustomTabsService.ColorUtils(1597055959);
                if (objColorUtils4 == null) {
                    char trimmedLength2 = (char) (TextUtils.getTrimmedLength("") + 54901);
                    int iAlpha = Color.alpha(0) + 603;
                    int i46 = 37 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1));
                    byte b5 = $$a[6];
                    byte b6 = b5;
                    Object[] objArr9 = new Object[1];
                    a(b6, (byte) (b6 | 9), b5, objArr9);
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion(trimmedLength2, iAlpha, i46, -1534935533, false, (String) objArr9[0], null);
                }
                objArr3 = (Object[]) ((Field) objColorUtils4).get(null);
                objArr2 = new Object[4];
                objArr2[0] = new int[1];
                objArr2[1] = new int[1];
                i5 = 2;
                objArr2[2] = new int[1];
            }
            int i47 = ((int[]) objArr3[0])[0];
            int i48 = ((int[]) objArr3[i5])[0];
            int i49 = IsEnabledMessage + 97;
            FlutterError = i49 % 128;
            if (i49 % i5 == 0) {
                strArr = (String[]) objArr3[5];
                obj = objArr2[0];
            } else {
                strArr = (String[]) objArr3[3];
                obj = objArr2[0];
            }
            ((int[]) obj)[0] = i47;
            ((int[]) objArr2[2])[0] = i48;
            int iNextInt = new Random().nextInt();
            int i50 = (-101181748) + (((~((-441508900) | iNextInt)) | 406873090 | (~(574003517 | iNextInt))) * (-754));
            int i51 = ~((-406873091) | iNextInt);
            int i52 = ~iNextInt;
            int i53 = i50 + ((i51 | (~(980876607 | i52))) * (-754)) + ((i52 | (-441508900)) * 754);
            int iIdentityHashCode2 = System.identityHashCode(detectionDominator);
            int i54 = i53 * (-743);
            int i55 = (i54 ^ 1697427444) + ((i54 & 1697427444) << 1);
            int i56 = (i53 ^ (-840467948)) | (i53 & (-840467948));
            int i57 = (~((i53 ^ iIdentityHashCode2) | (i53 & iIdentityHashCode2))) | (~i56);
            int i58 = ~((-840467948) | iIdentityHashCode2);
            int i59 = -(-(((i57 & i58) | (i57 ^ i58)) * (-744)));
            int i60 = (i55 ^ i59) + ((i59 & i55) << 1);
            int i61 = ~iIdentityHashCode2;
            int i62 = ~i53;
            int i63 = ~((i62 & 840467947) | (i62 ^ 840467947));
            int i64 = -(-(((i61 & i63) | (i61 ^ i63)) * 744));
            int i65 = ((((i60 | i64) << 1) - (i64 ^ i60)) - (~(((iIdentityHashCode2 & i56) | (i56 ^ iIdentityHashCode2)) * 744))) - 1;
            int i66 = (i65 << 13) ^ i65;
            int i67 = IsEnabledMessage + 75;
            FlutterError = i67 % 128;
            if (i67 % 2 == 0) {
                int i68 = i66 >> 67;
                int i69 = (i66 | i68) & (~(i66 & i68));
                int i70 = i69 / 5;
                ((int[]) objArr2[1])[0] = ((~i69) & i70) | ((~i70) & i69);
                objArr2[4] = strArr;
            } else {
                int i71 = i66 >>> 17;
                int i72 = ((~i66) & i71) | ((~i71) & i66);
                int i73 = i72 << 5;
                ((int[]) objArr2[1])[0] = ((~i72) & i73) | ((~i73) & i72);
                objArr2[3] = strArr;
            }
        } else {
            int i74 = -(AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
            int iIdentityHashCode3 = System.identityHashCode(detectionDominator);
            int i75 = i74 * (-375);
            int i76 = (i75 ^ (-375)) + ((i75 & (-375)) << 1);
            int i77 = ~i74;
            int i78 = ~((i77 & (-2)) | (i77 ^ (-2)));
            int i79 = i76 + (((i78 & iIdentityHashCode3) | (iIdentityHashCode3 ^ i78) | (~((i74 ^ 1) | (i74 & 1)))) * 376);
            int i80 = ~((~iIdentityHashCode3) | i74);
            int i81 = ~(i74 | 1);
            int i82 = (i79 - (~(-(-(((i80 & i81) | (i80 ^ i81)) * (-376)))))) - 1;
            int i83 = ~i74;
            int i84 = ~((i83 & iIdentityHashCode3) | (i83 ^ iIdentityHashCode3));
            Object[] objArr10 = new Object[1];
            b((i82 - (~(((i84 & 1) | (i84 ^ 1)) * 376))) - 1, new char[]{58451, 31581, 47396, 58418, 48820, 12878, 40240, 52695, 61984, 41111, 6250, 43848, 51210, 35474, 3602, 45364, 42566, 31973, 29746, 24407, 48213, 26307, 23086, 25771, 35467, 20262, 16588, 29331, 24730, 12566}, objArr10);
            Class<?> cls2 = Class.forName((String) objArr10[0]);
            Object[] objArr11 = new Object[1];
            b(Color.red(0) + 1, new char[]{24515, 21577, 23341, 24480, 37307, 53329, 44204, 64587, 18874, 36740, 64115, 39611, 29579, 42374, 60423, 33007, 7668, 21491, 38459, 28363, 2012, 18896}, objArr11);
            Context applicationContext = (Context) cls2.getMethod((String) objArr11[0], new Class[0]).invoke(null, null);
            if (applicationContext != null) {
                int i85 = FlutterError + 19;
                IsEnabledMessage = i85 % 128;
                int i86 = i85 % 2;
                applicationContext = ((applicationContext instanceof ContextWrapper) && ((ContextWrapper) applicationContext).getBaseContext() == null) ? null : applicationContext.getApplicationContext();
            }
            if (str != null) {
                int i87 = IsEnabledMessage + 99;
                FlutterError = i87 % 128;
                int i88 = i87 % 2;
                length = str.length();
                int i89 = FlutterError + 107;
                IsEnabledMessage = i89 % 128;
                int i90 = i89 % 2;
            } else {
                length = 0;
            }
            int i91 = IsEnabledMessage + 99;
            FlutterError = i91 % 128;
            int i92 = i91 % 2;
            Object[] objArr12 = new Object[1];
            b((-16777215) - Color.rgb(0, 0, 0), new char[]{41947, 1331, 15298, 41913, 49360, 45310, 4794, 16922, 46498, 56999, 39633, 9422, 36818, 62703, 36019, 16101, 57834, 732, 63128, 53447, 64458, 6390, 55517, 60281, 52531, 12611, 49726, 64780, 10002, 20344, 13335, 38724, 14634, 25929, 7798, 43298, 4952, 29536, 24, 17162, 25925, 35283, 27049, 21948, 32507, 42952, 21456, 28628, 20622, 48571, 17844, 484, 43709, 52182, 44975, 7115, 48341, 57843, 37262, 12841, 38455, 65029, 64309, 50229, 59463, 5167, 60741, 56858}, objArr12);
            Object[] objArr13 = new Object[1];
            b(-ExpandableListView.getPackedPositionChild(0L), new char[]{34959, 26649, 12165, 34998, 44462, 42168, 19935, 7539, 40688, 45965, 36511, 31739, 42193, 39317, 39155, 25050, 51902, 28580, 58070, 36863, 53446, 30167, 52376, 46159, 58931, 23662, 54908, 41524, 3092, 8705, 8277, 51321, 4655, 2148, 2663, 63001, 14422, 7704, 5128, 7267, 20033, 58616, 32183, 2688, 21925, 51891, 18320, 12526, 31626, 53395, 20990, 24283, 33212, 42744, 48111, 17568, 38866, 36059, 34249, 27971, 48433, 37667, 61219, 39691, 49938, 30979, 63825, 33070}, objArr13);
            int i93 = IsEnabledMessage + 39;
            FlutterError = i93 % 128;
            int i94 = i93 % 2;
            int i95 = -(ViewConfiguration.getTouchSlop() >> 8);
            int iFlutterError2 = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
            BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
            System.identityHashCode(detectionDominator);
            int i96 = (50 * i95) - 97;
            int i97 = ~iFlutterError2;
            int i98 = FlutterError;
            int i99 = (i98 & 73) + (i98 | 73);
            int i100 = i99 % 128;
            IsEnabledMessage = i100;
            int i101 = i99 % 2;
            int i102 = ~(((-2) ^ i97) | ((-2) & i97));
            int i103 = ~(((-2) ^ i95) | ((-2) & i95));
            int i104 = -(-(98 * ((i102 ^ i103) | (i102 & i103))));
            int i105 = (i96 & i104) + (i104 | i96);
            int i106 = ~i95;
            int i107 = ~((i106 & i97) | (i106 ^ i97));
            int i108 = ((-2) & i107) | ((-2) ^ i107);
            int i109 = ~((i95 ^ iFlutterError2) | (i95 & iFlutterError2));
            int i110 = ((i108 & i109) | (i108 ^ i109)) * (-49);
            int i111 = (i105 & i110) + (i110 | i105);
            int i112 = ~((-2) | iFlutterError2);
            int i113 = ~((i95 ^ 1) | (i95 & 1));
            int i114 = i100 + 121;
            FlutterError = i114 % 128;
            int i115 = i114 % 2;
            Object[] objArr14 = new Object[1];
            b((i111 - (~(((i112 & i113) | (i112 ^ i113)) * 49))) - 1, new char[]{49182, 32514, 38059, 49195, 47843, 8086, 10718, 31099, 54835, 42131, 13749, 8184, 60446, 36489, 9173, 1488, 33320, 30955, 23038, 60331, 38922, 25232, 30640, 53322, 44705, 19317, 27905, 50797, 17538, 13640, 39721, 44159, 23277, 8063, 45377, 37392, 28873, 2305, 44836, 30774, 1746, 62436, 50882, 28382, 7520, 56830, 64745, 21685, 13084, 51167, 60124, 14976, 51575, 45537, 198, 8445, 57162, 39881, 16103, 2378, 62965, 33845, 21514, 65284, 35806, 28188, 16937, 58739}, objArr14);
            String[] strArr2 = {(String) objArr12[0], (String) objArr13[0], (String) objArr14[0]};
            int i116 = IsEnabledMessage;
            int i117 = (i116 & 89) + (i116 | 89);
            FlutterError = i117 % 128;
            int i118 = i117 % 2;
            try {
                Object[] objArr15 = {applicationContext, strArr2, Integer.valueOf(length), 17, -840467948};
                byte b7 = $$d[18];
                byte b8 = (byte) (b7 | 47);
                Object[] objArr16 = new Object[1];
                c(b7, b8, b8, objArr16);
                Class<?> cls3 = Class.forName((String) objArr16[0]);
                Object[] objArr17 = new Object[1];
                c(r7[95], r7[163], r7[18], objArr17);
                objArr2 = (Object[]) cls3.getMethod((String) objArr17[0], Context.class, String[].class, Integer.TYPE, Integer.TYPE, Integer.TYPE).invoke(null, objArr15);
                int i119 = ((int[]) objArr2[2])[0];
                int i120 = ((int[]) objArr2[0])[0];
                if (applicationContext != null) {
                    Object objColorUtils5 = ICustomTabsService.ColorUtils(1597055959);
                    if (objColorUtils5 == null) {
                        char scrollDefaultDelay = (char) (54901 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                        int keyRepeatTimeout = (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 603;
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0) + 36;
                        byte b9 = $$a[6];
                        byte b10 = b9;
                        Object[] objArr18 = new Object[1];
                        a(b10, (byte) (b10 | 9), b9, objArr18);
                        objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, keyRepeatTimeout, iMakeMeasureSpec2, -1534935533, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils5).set(null, objArr2);
                    try {
                        int i121 = -View.resolveSizeAndState(0, 0, 0);
                        int iIdentityHashCode4 = System.identityHashCode(detectionDominator);
                        int i122 = i121 * 319;
                        int i123 = IsEnabledMessage;
                        int i124 = (i123 & 109) + (i123 | 109);
                        FlutterError = i124 % 128;
                        int i125 = i124 % 2;
                        int i126 = (i122 & (-317)) + (i122 | (-317));
                        int i127 = ~i121;
                        int i128 = ~((i127 & iIdentityHashCode4) | (i127 ^ iIdentityHashCode4));
                        int i129 = (((-2) & i128) | ((-2) ^ i128)) * (-318);
                        int i130 = ((i126 | i129) << 1) - (i129 ^ i126);
                        int i131 = ~(((-2) ^ iIdentityHashCode4) | ((-2) & iIdentityHashCode4));
                        int i132 = ~iIdentityHashCode4;
                        int i133 = i132 | i121;
                        int iIdentityHashCode5 = System.identityHashCode(detectionDominator);
                        int i134 = ~((-310903137) | iIdentityHashCode5);
                        int i135 = (-1356897714) - (~(((i134 & 74827795) | (74827795 ^ i134)) * (-476)));
                        int i136 = (~(((-310903137) & iIdentityHashCode5) | ((-310903137) ^ iIdentityHashCode5))) * 952;
                        int i137 = (i135 & i136) + (i136 | i135);
                        int i138 = ~iIdentityHashCode5;
                        int i139 = (i138 & 209054875) | (209054875 ^ i138);
                        int i140 = -(-((~((i139 & (-445130217)) | (i139 ^ (-445130217)))) * 476));
                        int i141 = ((i137 | i140) << 1) - (i140 ^ i137);
                        int iFlutterError3 = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
                        int i142 = ~iFlutterError3;
                        int i143 = ~((625968922 ^ i142) | (i142 & 625968922));
                        int i144 = (-1832564996) + (((399392845 ^ i143) | (i143 & 399392845)) * (-90));
                        int i145 = ~((625968922 ^ iFlutterError3) | (625968922 & iFlutterError3));
                        int i146 = -(-(((i145 ^ 536971026) | (i145 & 536971026)) * (-45)));
                        int i147 = ((i144 | i146) << 1) - (i144 ^ i146);
                        int i148 = ~(((-399392846) ^ iFlutterError3) | ((-399392846) & iFlutterError3));
                        int i149 = (625968922 ^ i148) | (625968922 & i148);
                        int i150 = ~iFlutterError3;
                        int i151 = ~((i150 ^ 399392845) | (i150 & 399392845));
                        if (i141 > i147 + (((i151 & i149) | (i149 ^ i151)) * 45)) {
                            int i152 = ~(i133 | 1);
                            int i153 = i130 << (318 % ((i131 & i152) | (i131 ^ i152)));
                            int i154 = ~iIdentityHashCode4;
                            int i155 = ((-2) & i154) | ((-2) ^ i154);
                            int i156 = ~((i155 & i121) | (i155 ^ i121));
                            int i157 = i121 | 1;
                            i = i153 >>> (318 - ((~((i157 & iIdentityHashCode4) | (i157 ^ iIdentityHashCode4))) | i156));
                            i2 = 26;
                        } else {
                            int i158 = -(-((i131 | (~(i133 | 1))) * 318));
                            int i159 = (i130 & i158) + (i158 | i130);
                            int i160 = (-2) | i132;
                            int i161 = ~((i160 & i121) | (i160 ^ i121));
                            int i162 = (i121 & 1) | (i121 ^ 1);
                            int i163 = ~((i162 & iIdentityHashCode4) | (i162 ^ iIdentityHashCode4));
                            int i164 = ((i163 & i161) | (i161 ^ i163)) * 318;
                            i = ((i159 | i164) << 1) - (i164 ^ i159);
                            i2 = 26;
                        }
                        char[] cArr = new char[i2];
                        // fill-array-data instruction
                        cArr[0] = 23578;
                        cArr[1] = 33979;
                        cArr[2] = 52606;
                        cArr[3] = 23675;
                        cArr[4] = 16722;
                        cArr[5] = 17940;
                        cArr[6] = 9077;
                        cArr[7] = 29586;
                        cArr[8] = 19049;
                        cArr[9] = 24433;
                        cArr[10] = 27696;
                        cArr[11] = 5389;
                        cArr[12] = 28749;
                        cArr[13] = 30071;
                        cArr[14] = 31254;
                        cArr[15] = 3852;
                        cArr[16] = 7735;
                        cArr[17] = 33555;
                        cArr[18] = 'h';
                        cArr[19] = 57630;
                        cArr[20] = 1031;
                        cArr[21] = 39183;
                        cArr[22] = 11884;
                        cArr[23] = 56056;
                        cArr[24] = 13045;
                        cArr[25] = 45251;
                        Object[] objArr19 = new Object[1];
                        b(i, cArr, objArr19);
                        Class<?> cls4 = Class.forName((String) objArr19[0]);
                        int i165 = -(ViewConfiguration.getScrollBarSize() >> 8);
                        int iIdentityHashCode6 = System.identityHashCode(detectionDominator);
                        int i166 = i165 * 868;
                        int i167 = (i166 ^ 868) + ((i166 & 868) << 1);
                        int i168 = ~i165;
                        int i169 = ~iIdentityHashCode6;
                        int i170 = ~((i168 ^ i169) | (i168 & i169));
                        int i171 = ~((-2) | (~iIdentityHashCode6));
                        int i172 = -(-(((i170 & i171) | (i170 ^ i171)) * (-867)));
                        int i173 = (i167 & i172) + (i167 | i172);
                        int i174 = ~i165;
                        int i175 = FlutterError;
                        int i176 = (i175 & 113) + (i175 | 113);
                        IsEnabledMessage = i176 % 128;
                        if (i176 % 2 != 0) {
                            int i177 = (~((i174 ^ (-2)) | (i174 & (-2)))) | (~(i168 | iIdentityHashCode6));
                            int i178 = ~(((-2) ^ iIdentityHashCode6) | ((-2) & iIdentityHashCode6));
                            i4 = i173 << ((-1735) - (~(-(-((i177 & i178) | (i177 ^ i178))))));
                            i3 = (i168 & (-2)) | (i168 ^ (-2));
                        } else {
                            i3 = (i174 ^ (-2)) | (i174 & (-2));
                            int i179 = ~i3;
                            int i180 = ~((i174 ^ iIdentityHashCode6) | (i174 & iIdentityHashCode6));
                            int i181 = (i179 & i180) | (i179 ^ i180);
                            int i182 = ~(((-2) ^ iIdentityHashCode6) | ((-2) & iIdentityHashCode6));
                            int i183 = -(-(((i181 & i182) | (i181 ^ i182)) * (-1734)));
                            i4 = (i183 | i173) + (i173 & i183);
                        }
                        int i184 = (~(i3 | i169)) | (~(i174 | 1 | iIdentityHashCode6));
                        int i185 = (-2) | i165;
                        int i186 = ~((i185 & iIdentityHashCode6) | (i185 ^ iIdentityHashCode6));
                        int i187 = -(-(867 * ((i186 & i184) | (i184 ^ i186))));
                        Object[] objArr20 = new Object[1];
                        b((i4 ^ i187) + ((i187 & i4) << 1), new char[]{35720, 30424, 42749, 35821, 45875, 11666, 41149, 61528, 40423, 44318, 1971, 38587, 42965, 34566, 4567, 36065, 51637, 29038, 27642}, objArr20);
                        long jLongValue2 = ((Long) cls4.getDeclaredMethod((String) objArr20[0], new Class[0]).invoke(null, new Object[0])).longValue();
                        Long lValueOf = Long.valueOf(jLongValue2);
                        Object objColorUtils6 = ICustomTabsService.ColorUtils(321074083);
                        if (objColorUtils6 == null) {
                            char c2 = (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 54900);
                            int iArgb = 603 - Color.argb(0, 0, 0, 0);
                            int iIndexOf = TextUtils.indexOf("", "", 0) + 36;
                            byte b11 = (byte) ($$b & 180);
                            byte b12 = $$a[6];
                            Object[] objArr21 = new Object[1];
                            a(b11, b12, b12, objArr21);
                            objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(c2, iArgb, iIndexOf, -393171353, false, (String) objArr21[0], null);
                        }
                        ((Field) objColorUtils6).set(null, lValueOf);
                        Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                        Object objColorUtils7 = ICustomTabsService.ColorUtils(-679443867);
                        if (objColorUtils7 == null) {
                            char mirror = (char) (AndroidCharacter.getMirror('0') + 54853);
                            int iLastIndexOf = 602 - TextUtils.lastIndexOf("", '0');
                            int i188 = 36 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                            Object[] objArr22 = new Object[1];
                            a(r7[34], (byte) (-$$a[30]), r7[28], objArr22);
                            objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(mirror, iLastIndexOf, i188, 741547937, false, (String) objArr22[0], null);
                        }
                        ((Field) objColorUtils7).set(null, lValueOf2);
                    } catch (Exception unused) {
                        throw new RuntimeException();
                    }
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        int i189 = ((int[]) objArr2[2])[0];
        int i190 = ((int[]) objArr2[0])[0];
        if (i190 != i189) {
            ArrayList arrayList = new ArrayList();
            int i191 = FlutterError;
            int i192 = (i191 ^ 89) + ((i191 & 89) << 1);
            int i193 = i192 % 128;
            IsEnabledMessage = i193;
            int i194 = i192 % 2;
            String[] strArr3 = (String[]) objArr2[3];
            if (strArr3 != null) {
                int i195 = ((i193 | 97) << 1) - (i193 ^ 97);
                FlutterError = i195 % 128;
                int i196 = i195 % 2;
                for (int i197 = 0; i197 < strArr3.length; i197 = (i197 & (-28)) + (i197 | (-28)) + 29) {
                    arrayList.add(strArr3[i197]);
                    int i198 = IsEnabledMessage;
                    int i199 = (i198 & 7) + (i198 | 7);
                    FlutterError = i199 % 128;
                    int i200 = i199 % 2;
                }
            }
            throw new RuntimeException(String.valueOf(i190));
        }
        int i201 = ((int[]) objArr2[1])[0];
        int i202 = ((int[]) objArr2[0])[0];
        int[] iArr = (int[]) objArr2[2];
        int i203 = FlutterError;
        int i204 = ((i203 | 53) << 1) - (i203 ^ 53);
        IsEnabledMessage = i204 % 128;
        int i205 = i204 % 2;
        int i206 = iArr[0];
        String[] strArr4 = (String[]) objArr2[3];
        int[] iArr2 = {i202};
        int[] iArr3 = {i206};
        int iNextInt2 = new Random().nextInt(2021121816);
        int i207 = ((~((-1468557) | iNextInt2)) * 521) + 811851730 + (((~((~iNextInt2) | (-1468557))) | 56628242) * 521);
        int iFlutterError4 = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        int i208 = (i207 * 934) + (i201 * (-932));
        int i209 = ~i201;
        int i210 = ~((~i207) | (~iFlutterError4));
        int i211 = ((i209 & i210) | (i209 ^ i210)) * (-933);
        int i212 = ((i208 | i211) << 1) - (i208 ^ i211);
        int i213 = ~i201;
        int i214 = ~iFlutterError4;
        int i215 = ~((i214 & i213) | (i213 ^ i214));
        int i216 = ~((i213 & i207) | (i213 ^ i207));
        int i217 = -(-(((i215 & i216) | (i215 ^ i216)) * 933));
        int i218 = (i212 ^ i217) + ((i217 & i212) << 1);
        int i219 = (~((i207 ^ i201) | (i207 & i201))) * 933;
        int i220 = (i218 & i219) + (i219 | i218);
        int i221 = (i220 << 13) ^ i220;
        int i222 = i221 >>> 17;
        int i223 = (i221 | i222) & (~(i221 & i222));
        int i224 = i223 << 5;
        ((int[]) objArr[1])[0] = ((~i223) & i224) | ((~i224) & i223);
        Object[] objArr23 = {iArr2, new int[1], iArr3, strArr4};
        Intrinsics.checkNotNullParameter(str, "");
        int i225 = ((int[]) objArr23[1])[0];
        int i226 = (i225 * i225) - (~(-(1505990429 * i225)));
        int iFlutterError5 = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        int i227 = -(-(i226 * 242));
        int i228 = ((-483) ^ i227) + ((i227 & (-483)) << 1);
        int i229 = ~(~i226);
        int i230 = ~(~iFlutterError5);
        int i231 = -(-(((i229 & i230) | (i229 ^ i230)) * (-241)));
        int i232 = (i228 ^ i231) + ((i231 & i228) << 1);
        int i233 = -(-((((-1) ^ i226) | i226) * (-482)));
        int i234 = ((i232 | i233) << 1) - (i233 ^ i232);
        int i235 = ~i226;
        int i236 = ~(i235 | (i235 ^ (-1)));
        int i237 = ~iFlutterError5;
        int i238 = -(-(((~((i226 & i237) | (i237 ^ i226))) | i236) * 241));
        int i239 = (i234 ^ i238) + ((i238 & i234) << 1);
        int i240 = -(i225 * (-329417501));
        int i241 = ((((i239 ^ i240) | (i239 & i240)) << 1) - ((i240 & (~i239)) | ((~i240) & i239))) - 1973157887;
        int iFlutterError6 = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        int i242 = FlutterError + 121;
        int i243 = i242 % 128;
        IsEnabledMessage = i243;
        int i244 = i242 % 2;
        int i245 = i241 * (-107);
        int i246 = ((-55) ^ i245) + ((i245 & (-55)) << 1);
        int i247 = ~i241;
        int i248 = ~iFlutterError6;
        int i249 = ~((i248 ^ i241) | (i248 & i241));
        int i250 = (i246 - (~(-(-(((i247 & i249) | (i247 ^ i249)) * PaymentManager.ERROR_NOT_READY_PAYMENT))))) - 1;
        int i251 = ~iFlutterError6;
        int i252 = ~i241;
        int i253 = ~((i252 ^ (-1)) | i252);
        int i254 = (i251 & i253) | (i251 ^ i253);
        int i255 = ~(i248 | (i248 ^ (-1)));
        int i256 = ((i254 & i255) | (i254 ^ i255)) * 54;
        int i257 = i243 + 93;
        FlutterError = i257 % 128;
        int i258 = i257 % 2;
        int i259 = (((i250 | i256) << 1) - (i256 ^ i250)) + (54 * (iFlutterError6 | (~(i252 | (i252 ^ (-1))))));
        int i260 = i259 >> 26;
        int i261 = i260 ^ (-127);
        int i262 = (((((i260 & (-127)) | i261) << 1) - (~(-i261))) - 1) / 64;
        int i263 = i262 ^ 1;
        int i264 = (i262 & 1) << 1;
        int i265 = (i263 & i264) + (i264 | i263);
        int i266 = i259 & i265;
        int i267 = (i259 ^ i265) | i266;
        int iFlutterError7 = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        int i268 = i267 * (-1975);
        int i269 = i266 * 989;
        int i270 = (i268 & i269) + (i268 | i269);
        int i271 = ~i267;
        int i272 = (i271 & i266) | (i271 ^ i266);
        int i273 = ~i272;
        int i274 = -(-(((i273 & iFlutterError7) | (iFlutterError7 ^ i273)) * 988));
        int i275 = (i270 & i274) + (i274 | i270);
        int i276 = ~i266;
        int i277 = ~((i276 & i267) | (i276 ^ i267));
        int i278 = ~(i267 | (~iFlutterError7));
        int i279 = i275 + (((i278 & i277) | (i277 ^ i278)) * (-1976));
        int i280 = ~i272;
        int i281 = ~i266;
        int i282 = ~((i281 & iFlutterError7) | (i281 ^ iFlutterError7));
        int i283 = (i280 & i282) | (i280 ^ i282);
        int i284 = ~iFlutterError7;
        int i285 = ~((i266 & i284) | (i284 ^ i266));
        int i286 = i279 + (((i285 & i283) | (i283 ^ i285)) * 988);
        int i287 = i259 >> 20;
        int i288 = i287 & (-8191);
        int i289 = i287 | (-8191);
        int i290 = ((i288 ^ i289) + ((i289 & i288) << 1)) / 4096;
        int i291 = (((i290 & (-2)) | ((~i290) & 1)) - (~(-(-((i290 & 1) << 1))))) - 1;
        int i292 = -((i291 & (~i286)) | ((~i291) & i286));
        int i293 = (i292 & (-2)) | ((~i292) & 1);
        int i294 = -(-((i292 & 1) << 1));
        int i295 = ((i293 | i294) << 1) - (i294 ^ i293);
        int i296 = i295 >> 28;
        int i297 = i296 & (-31);
        int i298 = (i296 ^ (-31)) | i297;
        int iIdentityHashCode7 = System.identityHashCode(detectionDominator);
        int i299 = i298 * 491;
        int i300 = i297 * (-489);
        int i301 = ((i299 | i300) << 1) - (i299 ^ i300);
        int i302 = ~i298;
        int i303 = ~i297;
        int i304 = (i302 & i303) | (i302 ^ i303);
        int i305 = ~iIdentityHashCode7;
        int i306 = -(-(((i304 & i305) | (i304 ^ i305)) * (-490)));
        int i307 = (i301 & i306) + (i306 | i301);
        int i308 = ~i297;
        int i309 = ~((i308 & i298) | (i308 ^ i298));
        int i310 = ~((iIdentityHashCode7 & i303) | (i303 ^ iIdentityHashCode7));
        int i311 = ((i310 & i309) | (i309 ^ i310)) * 490;
        int i312 = (i307 ^ i311) + ((i311 & i307) << 1);
        int i313 = -(-((~i298) * 490));
        int i314 = (((i312 | i313) << 1) - (i313 ^ i312)) / 16;
        int i315 = ((i314 & 1) - (~(-(-(i314 | 1))))) - 1;
        int i316 = i315 ^ 1;
        int i317 = ((i315 & 1) | i316) << 1;
        int i318 = -i316;
        int iFlutterError8 = BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError();
        int i319 = FlutterError + 37;
        IsEnabledMessage = i319 % 128;
        int i320 = i319 % 2;
        int i321 = (-55) * i318;
        int i322 = -(-(i317 * (-55)));
        int i323 = (i321 & i322) + (i321 | i322);
        int i324 = ~((i318 ^ iFlutterError8) | (i318 & iFlutterError8));
        int i325 = (i323 - (~(((i324 & i317) | (i317 ^ i324)) * 56))) - 1;
        int i326 = -(-((~((i318 ^ i317) | (i318 & i317))) * (-56)));
        int i327 = ~(i317 | (~iFlutterError8));
        int i328 = 25005 / (((-((((i325 ^ i326) + ((i326 & i325) << 1)) - (~(-(-(((i327 & i318) | (i318 ^ i327)) * 56))))) - 1)) & i295) * 1667);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0459  */
    @Override // br.com.xpinc.xmd.domain.usecase.detection.Detection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(java.lang.String r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 3251
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.xmd.domain.usecase.detection.DetectionDominator.FlutterError(java.lang.String):void");
    }

    @Override // br.com.xpinc.xmd.domain.usecase.detection.Detection
    public final void ColorUtils(String p0) {
        ColorUtils(-1625553498, new Object[]{this, p0}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 1625553498, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
    }

    @Override // br.com.xpinc.xmd.domain.usecase.detection.Detection
    public final void ColorUtilsCompanion(String p0) {
        ColorUtils(-2124437167, new Object[]{this, p0}, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError(), 2124437168, BasicPolymorphicTypeValidator.Builder.AnonymousClass5.FlutterError());
    }
}
