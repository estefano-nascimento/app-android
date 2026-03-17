package x;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import br.com.xpinc.xmd.XMD;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.google.common.base.Ascii;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda0;

/* JADX INFO: loaded from: classes6.dex */
public final class i4 {
    public final ConcurrentHashMap<String, Object> ColorUtils;
    public final Context FlutterError;
    public final Function0<String> IsEnabledMessage;
    public final XMD.Environment IsEnabledMessageCompanion;
    private static final byte[] $$a = {Ascii.US, Ascii.DC4, -29, 90};
    private static final int $$b = 198;
    private static int $10 = 0;
    private static int $11 = 1;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static char[] ColorUtilsCompanion = {25791, 20752, 20754, 20759, 20756, 20753, 20755, 20757, 25784, 20760, 20748, 25787, 20758, 25790, 20761, 25785};
    private static char WakelockPlusApiCompanion = 25790;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(byte r5, int r6, byte r7) {
        /*
            int r6 = r6 * 3
            int r0 = 1 - r6
            int r7 = r7 * 2
            int r7 = r7 + 4
            byte[] r1 = x.i4.$$a
            int r5 = r5 + 119
            byte[] r0 = new byte[r0]
            r2 = 0
            int r6 = 0 - r6
            if (r1 != 0) goto L16
            r3 = r6
            r4 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r5
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L24:
            r3 = r1[r7]
        L26:
            int r7 = r7 + 1
            int r5 = r5 + r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: x.i4.$$c(byte, int, byte):java.lang.String");
    }

    private static void a(byte b, char[] cArr, int i, Object[] objArr) throws Throwable {
        int i2;
        char c;
        Object obj;
        int i3 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda0 wakelockPlusApiCompanionExternalSyntheticLambda0 = new WakelockPlusApiCompanionExternalSyntheticLambda0();
        char[] cArr2 = ColorUtilsCompanion;
        int i4 = 115803413;
        Object obj2 = null;
        if (cArr2 != null) {
            int i5 = $11 + 3;
            $10 = i5 % 128;
            int i6 = i5 % 2;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i7 = 0;
            while (i7 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i7])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(i4);
                    if (objColorUtils == null) {
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 64822), 1221 - View.combineMeasuredStates(0, 0), Process.getGidForName("") + 27, -44787503, false, $$c(b2, b3, b3), new Class[]{Integer.TYPE});
                    }
                    cArr3[i7] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    i7++;
                    i4 = 115803413;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2 = cArr3;
        }
        try {
            Object[] objArr3 = {Integer.valueOf(WakelockPlusApiCompanion)};
            Object objColorUtils2 = ICustomTabsService.ColorUtils(115803413);
            if (objColorUtils2 == null) {
                byte b4 = (byte) 0;
                byte b5 = b4;
                objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (Color.blue(0) + 64823), 1220 - ImageFormat.getBitsPerPixel(0), 25 - TextUtils.lastIndexOf("", '0', 0, 0), -44787503, false, $$c(b4, b5, b5), new Class[]{Integer.TYPE});
            }
            char cCharValue = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
            char[] cArr4 = new char[i];
            char c2 = 5;
            if (i % 2 != 0) {
                int i8 = $11 + 5;
                $10 = i8 % 128;
                if (i8 % 2 != 0) {
                    i2 = i + 118;
                    cArr4[i2] = (char) (cArr[i2] << b);
                } else {
                    i2 = i - 1;
                    cArr4[i2] = (char) (cArr[i2] - b);
                }
            } else {
                i2 = i;
            }
            if (i2 > 1) {
                wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion = 0;
                while (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion < i2) {
                    int i9 = $10 + 55;
                    $11 = i9 % 128;
                    int i10 = i9 % 2;
                    wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError = cArr[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion];
                    wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage = cArr[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1];
                    if (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError == wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage) {
                        int i11 = $10 + 99;
                        $11 = i11 % 128;
                        int i12 = i11 % 2;
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError - b);
                        cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = (char) (wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage - b);
                        c = c2;
                        obj = obj2;
                    } else {
                        try {
                            Object[] objArr4 = new Object[13];
                            objArr4[12] = wakelockPlusApiCompanionExternalSyntheticLambda0;
                            objArr4[11] = Integer.valueOf(cCharValue);
                            objArr4[10] = wakelockPlusApiCompanionExternalSyntheticLambda0;
                            objArr4[9] = wakelockPlusApiCompanionExternalSyntheticLambda0;
                            objArr4[8] = Integer.valueOf(cCharValue);
                            objArr4[7] = wakelockPlusApiCompanionExternalSyntheticLambda0;
                            objArr4[6] = wakelockPlusApiCompanionExternalSyntheticLambda0;
                            objArr4[c2] = Integer.valueOf(cCharValue);
                            objArr4[4] = wakelockPlusApiCompanionExternalSyntheticLambda0;
                            objArr4[3] = wakelockPlusApiCompanionExternalSyntheticLambda0;
                            objArr4[2] = Integer.valueOf(cCharValue);
                            objArr4[1] = wakelockPlusApiCompanionExternalSyntheticLambda0;
                            objArr4[0] = wakelockPlusApiCompanionExternalSyntheticLambda0;
                            Object objColorUtils3 = ICustomTabsService.ColorUtils(870301042);
                            if (objColorUtils3 == null) {
                                char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                                int minimumFlingVelocity = 132 - (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                                int jumpTapTimeout = (ViewConfiguration.getJumpTapTimeout() >> 16) + 24;
                                Class[] clsArr = new Class[13];
                                clsArr[0] = Object.class;
                                clsArr[1] = Object.class;
                                clsArr[2] = Integer.TYPE;
                                clsArr[3] = Object.class;
                                clsArr[4] = Object.class;
                                clsArr[c2] = Integer.TYPE;
                                clsArr[6] = Object.class;
                                clsArr[7] = Object.class;
                                clsArr[8] = Integer.TYPE;
                                clsArr[9] = Object.class;
                                clsArr[10] = Object.class;
                                clsArr[11] = Integer.TYPE;
                                clsArr[12] = Object.class;
                                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, minimumFlingVelocity, jumpTapTimeout, -932437834, false, "v", clsArr);
                            }
                            if (((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue() == wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion) {
                                int i13 = $10 + 61;
                                $11 = i13 % 128;
                                int i14 = i13 % 2;
                                Object[] objArr5 = new Object[11];
                                objArr5[10] = wakelockPlusApiCompanionExternalSyntheticLambda0;
                                objArr5[9] = Integer.valueOf(cCharValue);
                                objArr5[8] = wakelockPlusApiCompanionExternalSyntheticLambda0;
                                objArr5[7] = Integer.valueOf(cCharValue);
                                objArr5[6] = Integer.valueOf(cCharValue);
                                objArr5[c2] = wakelockPlusApiCompanionExternalSyntheticLambda0;
                                objArr5[4] = wakelockPlusApiCompanionExternalSyntheticLambda0;
                                objArr5[3] = Integer.valueOf(cCharValue);
                                objArr5[2] = Integer.valueOf(cCharValue);
                                objArr5[1] = wakelockPlusApiCompanionExternalSyntheticLambda0;
                                objArr5[0] = wakelockPlusApiCompanionExternalSyntheticLambda0;
                                Object objColorUtils4 = ICustomTabsService.ColorUtils(-884257853);
                                if (objColorUtils4 == null) {
                                    byte b6 = (byte) 1;
                                    byte b7 = (byte) (b6 - 1);
                                    c = 5;
                                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (((Process.getThreadPriority(0) + 20) >> 6) + 19931), 399 - Process.getGidForName(""), 30 - (ViewConfiguration.getTouchSlop() >> 8), 821614087, false, $$c(b6, b7, b7), new Class[]{Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Integer.TYPE, Object.class});
                                } else {
                                    c = c2;
                                }
                                obj = null;
                                int iIntValue = ((Integer) ((Method) objColorUtils4).invoke(null, objArr5)).intValue();
                                int i15 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                                cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[iIntValue];
                                cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i15];
                            } else {
                                c = c2;
                                obj = null;
                                if (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion == wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                                    int i16 = $10 + 61;
                                    $11 = i16 % 128;
                                    int i17 = i16 % 2;
                                    wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion + cCharValue) - 1) % cCharValue;
                                    wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion = ((wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion + cCharValue) - 1) % cCharValue;
                                    int i18 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                                    int i19 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                                    cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[i18];
                                    cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i19];
                                } else {
                                    int i20 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanion;
                                    int i21 = (wakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils * cCharValue) + wakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessageCompanion;
                                    cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion] = cArr2[i20];
                                    cArr4[wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion + 1] = cArr2[i21];
                                }
                            }
                        } catch (Throwable th2) {
                            Throwable cause2 = th2.getCause();
                            if (cause2 == null) {
                                throw th2;
                            }
                            throw cause2;
                        }
                    }
                    wakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion += 2;
                    obj2 = obj;
                    c2 = c;
                }
            }
            for (int i22 = 0; i22 < i; i22++) {
                cArr4[i22] = (char) (cArr4[i22] ^ 13722);
            }
            objArr[0] = new String(cArr4);
        } catch (Throwable th3) {
            Throwable cause3 = th3.getCause();
            if (cause3 == null) {
                throw th3;
            }
            throw cause3;
        }
    }

    public final a ColorUtilsCompanion() throws Throwable {
        a aVar;
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this.IsEnabledMessageCompanion == XMD.Environment.IsEnabledMessage) {
            Object[] objArr = new Object[1];
            a((byte) (TextUtils.lastIndexOf("", '0', 0) + 104), new char[]{13842, 13842, 6, '\t', 13834, 13834, 14, '\n', 6, '\b', '\t', '\r', '\b', 6, 2, 11, 4, '\r', 14, 6, '\n', 11, 6, 5, 11, 2, 6, '\b', 13833, 13833, 14, '\n', 2, '\t', 7, 0, 14, 6, 6, 14, '\t', 5, 6, 14, 0, 3, '\t', 6, 13842, 13842, 11, '\n', 6, 11, 13842, 13842, 6, 14, 6, '\r', '\t', 6, 2, '\r', '\b', 14, '\b', 14, 6, '\t', 13834, 13834, 14, 2, '\b', 14, '\n', 11, 13842, 13842, 6, '\b', 0, 14, '\b', 14, 6, '\t', 1, 6, '\b', 14, 14, '\b', 6, 1, 6, '\t', 6, '\r', '\t', 6, 2, 3, 14, '\n', 14, 6, '\n', 14, '\b', 5, 11, 2, 2, 11, '\r', '\n', 11, '\n', 6, '\t', 6, 15, 11, 6, 6, '\t', 13843, 13843, 14, 6, 2, '\t', '\r', '\n'}, 136 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr);
            aVar = new a(((String) objArr[0]).intern(), "あ");
        } else {
            Object[] objArr2 = new Object[1];
            a((byte) (73 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), new char[]{15, '\r', '\t', 6, 3, 2, '\b', 6, 2, 11, 6, 2, '\t', 6, 2, 14, 6, 2, '\t', 6, 2, 11, 6, 1, 6, '\t', 14, 0, '\b', 14, 14, '\b', '\t', 5, 6, '\b', 4, 5, '\t', 6, 2, 14, 15, 4, '\t', 6, 6, 14, 13815, 13815, 14, '\n', '\n', 11, 4, 5, '\b', 6, 6, 14, '\n', 6, 14, '\n', '\n', 14, 15, 4, '\t', 6, 6, '\r', 11, 2, 6, '\b', '\t', 5, 6, '\b', '\n', 11, '\b', 0, '\t', 6, 2, '\t', 6, '\r', '\b', 14, '\n', 11, 0, 14, 11, 2, 2, '\t', '\n', 6, '\t', 6, 4, '\r', '\b', 6, 6, '\b', 0, 7, 14, 6, 14, '\b', 6, 1, 2, '\t', '\r', '\t', 11, 6, 14, '\b', 15, '\r', 11, 2, '\n', 14, 0, 3, '\t', 6, 5, '\t'}, View.getDefaultSize(0, 0) + TsExtractor.TS_STREAM_TYPE_DTS, objArr2);
            aVar = new a(((String) objArr2[0]).intern(), "ㅊ");
        }
        int i4 = ToggleMessageCompanion + 63;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return aVar;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final <T> T FlutterError(String str, Function0<? extends T> function0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConcurrentHashMap<String, Object> concurrentHashMap = this.ColorUtils;
        T t = (T) concurrentHashMap.get(str);
        if (t != null) {
            return t;
        }
        T tInvoke = function0.invoke();
        T t2 = (T) concurrentHashMap.putIfAbsent(str, tInvoke);
        if (t2 == null) {
            return tInvoke;
        }
        int i4 = Messages_gKt + 109;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return t2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public i4(Context context, XMD.Environment environment, Function0<String> function0) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(environment, "");
        this.FlutterError = context;
        this.IsEnabledMessageCompanion = environment;
        this.IsEnabledMessage = function0;
        this.ColorUtils = new ConcurrentHashMap<>();
    }
}
