package br.com.xpinc.plugin.tencent;

import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodChannel;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o.ICustomTabsService;
import o.WakelockPlusApiCompanioncodec2;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/plugin/tencent/TencentPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/plugin/common/MethodChannel$MethodCallHandler;", "<init>", "()V", "Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;", "p0", "", "onAttachedToEngine", "(Lio/flutter/embedding/engine/plugins/FlutterPlugin$FlutterPluginBinding;)V", "onDetachedFromEngine", "Lio/flutter/plugin/common/MethodCall;", "Lio/flutter/plugin/common/MethodChannel$Result;", "p1", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "Lio/flutter/plugin/common/MethodChannel;", "ColorUtils", "Lio/flutter/plugin/common/MethodChannel;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TencentPlugin implements FlutterPlugin, MethodChannel.MethodCallHandler {
    private MethodChannel ColorUtils;
    private static final byte[] $$c = {Ascii.GS, 121, 75, Ascii.SUB};
    private static final int $$f = 75;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$d = {36, 90, -97, -112, Ascii.DC2, -66, 55, Ascii.SO, 0, -61, 76, -6, -5, 7, -9, -51, 71, 3, -3, -10, 10, -59, 72, 0, -15, 5, 7, 7, -5, -55, 67, 5, -12, 3, Ascii.SI, -66, 68, 4, -11, 16, -12, Ascii.VT, 8, ByteSourceJsonBootstrapper.UTF8_BOM_1, Ascii.NAK, -9, 8, 1, -62, 65, 4, -9, 3, 9, -60, 65, -10, 17, 2, -9, Ascii.SI, -66, 39, 35, -3, -10, 10, -21, 32, -15, 5, 7, 7, -5, -21, 39, 0, -9, -19, 35, ByteSourceJsonBootstrapper.UTF8_BOM_1, Ascii.NAK, 3, 0, -46, 46, -1, 5, 5, -76, 33, 46, 0, 5, -13, Ascii.SI, -3, 8, 1, 46, -1, 5, 5, -27, 33, -9, 5, 9};
    private static final int $$e = 84;
    private static final byte[] $$a = {Ascii.CR, 46, 70, -7, 44, -44, 43, -11, 3, Ascii.FF, -5, 1, -21, Ascii.SUB, 16, 2, -16, 8, 0, 44, -44, 43, -11, 3, Ascii.FF, -5, 1, -21, Ascii.SUB, 16, 2, -16, 8, 0, -32, 46, 0, 5, -13, Ascii.SI, -3, 8, 1, 46, -1, 5, 5, -27, 33, -9, 5, 9, -46, 46, 0, 5, -13, Ascii.SI, -3, 8, 1};
    private static final int $$b = 49;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;
    private static char[] ColorUtilsCompanion = {36955, 36950, 36956, 36970, 36969, 36947, 37014, 36973, 36941, 36963, 36972, 36959, 36951, 37053, 36948, 36957, 36949, 36968, 36938, 37051, 36974, 36940, 36944, 36975, 36946, 36945, 37040};
    private static int IsEnabledMessage = -1799253768;
    private static boolean FlutterError = true;
    private static boolean IsEnabledMessageCompanion = true;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(int r6, short r7, int r8) {
        /*
            byte[] r0 = br.com.xpinc.plugin.tencent.TencentPlugin.$$c
            int r6 = r6 * 3
            int r1 = r6 + 1
            int r8 = r8 * 4
            int r8 = 3 - r8
            int r7 = r7 * 4
            int r7 = r7 + 117
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L17
            r7 = r6
            r3 = r8
            r4 = r2
            goto L2d
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r6) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            int r8 = r8 + 1
            int r3 = r3 + 1
            r4 = r0[r8]
            r5 = r3
            r3 = r8
            r8 = r4
            r4 = r5
        L2d:
            int r8 = -r8
            int r7 = r7 + r8
            r8 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.tencent.TencentPlugin.$$g(int, short, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r5, byte r6, byte r7, java.lang.Object[] r8) {
        /*
            int r6 = r6 * 3
            int r6 = r6 + 4
            int r7 = r7 * 6
            int r7 = 73 - r7
            int r5 = r5 * 3
            int r0 = 25 - r5
            byte[] r1 = br.com.xpinc.plugin.tencent.TencentPlugin.$$a
            byte[] r0 = new byte[r0]
            int r5 = 24 - r5
            r2 = 0
            if (r1 != 0) goto L19
            r4 = r7
            r3 = r2
            r7 = r5
            goto L2b
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r7
            r0[r3] = r4
            if (r3 != r5) goto L27
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L27:
            int r3 = r3 + 1
            r4 = r1[r6]
        L2b:
            int r6 = r6 + 1
            int r7 = r7 + r4
            int r7 = r7 + (-2)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.tencent.TencentPlugin.a(byte, byte, byte, java.lang.Object[]):void");
    }

    private static void c(byte b, int i, short s, Object[] objArr) {
        int i2 = s * 86;
        int i3 = 98 - (b * 31);
        int i4 = 98 - (i * 95);
        byte[] bArr = $$d;
        byte[] bArr2 = new byte[96 - i2];
        int i5 = 95 - i2;
        int i6 = -1;
        if (bArr == null) {
            i3 = (i3 + i4) - 2;
            i4 = i4;
            i6 = -1;
        }
        while (true) {
            int i7 = i6 + 1;
            bArr2[i7] = (byte) i3;
            if (i7 == i5) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            int i8 = i4 + 1;
            i3 = (i3 + bArr[i8]) - 2;
            i4 = i8;
            i6 = i7;
        }
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = new MethodChannel(p0.getBinaryMessenger(), "tencent");
        this.ColorUtils = methodChannel;
        methodChannel.setMethodCallHandler(this);
        int i2 = Messages_gKt + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private static void b(int[] iArr, int i, byte[] bArr, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanioncodec2 wakelockPlusApiCompanioncodec2 = new WakelockPlusApiCompanioncodec2();
        char[] cArr2 = ColorUtilsCompanion;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            for (int i3 = 0; i3 < length; i3++) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i3])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(1327456273);
                    if (objColorUtils == null) {
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 37382), View.resolveSize(0, 0) + 2474, TextUtils.getTrimmedLength("") + 42, -1263731243, false, TtmlNode.TAG_P, new Class[]{Integer.TYPE});
                    }
                    cArr3[i3] = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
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
        Object[] objArr3 = {Integer.valueOf(IsEnabledMessage)};
        Object objColorUtils2 = ICustomTabsService.ColorUtils(-753343651);
        if (objColorUtils2 == null) {
            byte b = (byte) 0;
            byte b2 = b;
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) (1429 - TextUtils.getOffsetAfter("", 0)), Drawable.resolveOpacity(0, 0) + 574, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 29, 682327705, false, $$g(b, b2, b2), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
        if (IsEnabledMessageCompanion) {
            int i4 = $10 + 15;
            $11 = i4 % 128;
            int i5 = i4 % 2;
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = bArr.length;
            char[] cArr4 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                cArr4[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[bArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] + i] - iIntValue);
                Object[] objArr4 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(278207165);
                if (objColorUtils3 == null) {
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (46848 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1))), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 73, 29 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), -349796487, false, "y", new Class[]{Object.class, Object.class});
                }
                ((Method) objColorUtils3).invoke(null, objArr4);
            }
            objArr[0] = new String(cArr4);
            return;
        }
        if (!FlutterError) {
            wakelockPlusApiCompanioncodec2.IsEnabledMessage = iArr.length;
            char[] cArr5 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
            wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
            while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
                int i6 = $10 + 109;
                $11 = i6 % 128;
                int i7 = i6 % 2;
                cArr5[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[iArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
                wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion++;
            }
            objArr[0] = new String(cArr5);
            return;
        }
        int i8 = $10 + 93;
        $11 = i8 % 128;
        int i9 = i8 % 2;
        wakelockPlusApiCompanioncodec2.IsEnabledMessage = cArr.length;
        char[] cArr6 = new char[wakelockPlusApiCompanioncodec2.IsEnabledMessage];
        wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion = 0;
        while (wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion < wakelockPlusApiCompanioncodec2.IsEnabledMessage) {
            cArr6[wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] = (char) (cArr2[cArr[(wakelockPlusApiCompanioncodec2.IsEnabledMessage - 1) - wakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion] - i] - iIntValue);
            Object[] objArr5 = {wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec2};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(278207165);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (46848 - View.resolveSize(0, 0)), 75 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), TextUtils.indexOf("", "", 0) + 30, -349796487, false, "y", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr6);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x03dd  */
    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onMethodCall(io.flutter.plugin.common.MethodCall r22, io.flutter.plugin.common.MethodChannel.Result r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1604
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.plugin.tencent.TencentPlugin.onMethodCall(io.flutter.plugin.common.MethodCall, io.flutter.plugin.common.MethodChannel$Result):void");
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public final void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        MethodChannel methodChannel = this.ColorUtils;
        if (methodChannel == null) {
            int i2 = WakelockPlusApi + 105;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i3 != 0) {
                throw null;
            }
            methodChannel = null;
        }
        methodChannel.setMethodCallHandler(null);
        int i4 = WakelockPlusApi + 109;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }
}
