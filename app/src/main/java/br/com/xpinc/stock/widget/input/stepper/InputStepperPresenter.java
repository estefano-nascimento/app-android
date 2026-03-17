package br.com.xpinc.stock.widget.input.stepper;

import io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 '2\u00020\u0001:\u0001'B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\rJ.\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0017\u0010\u0010\u001a\u0013\u0012\t\u0012\u00070\t¢\u0006\u0002\b\u000f\u0012\u0004\u0012\u00020\u00060\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0013\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\f\u001a\u00020\t8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010 \u001a\u0004\b\u0013\u0010!\"\u0004\b\u0011\u0010\"R\"\u0010\u0011\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b#\u0010 \u001a\u0004\b\u0007\u0010!\"\u0004\b#\u0010\"R\"\u0010\u0013\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010 \u001a\u0004\b\f\u0010!\"\u0004\b\f\u0010\"R\"\u0010#\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010 \u001a\u0004\b$\u0010!\"\u0004\b\u001b\u0010\"R\"\u0010\u0007\u001a\u00020\u00178\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010%\u001a\u0004\b#\u0010\u001c\"\u0004\b\u0011\u0010&R\"\u0010\u0018\u001a\u00020\u00178\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010%\u001a\u0004\b\u0011\u0010\u001c\"\u0004\b\u0013\u0010&"}, d2 = {"Lbr/com/xpinc/stock/widget/input/stepper/InputStepperPresenter;", "", "<init>", "()V", "", "p0", "", "IsEnabledMessage", "(Ljava/lang/String;)V", "", "", "(D)Z", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Z", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "p1", "FlutterError", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "ColorUtilsCompanion", "(Ljava/lang/String;)D", "WakelockPlusApiCompanion", "(D)Ljava/lang/String;", "", "WakelockPlusApi", "(D)I", "(D)D", "ToggleMessageCompanion", "()I", "Ljava/math/RoundingMode;", "ToggleMessage", "()Ljava/math/RoundingMode;", "D", "()D", "(D)V", "ColorUtils", "Messages_gKt", "I", "(I)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputStepperPresenter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private double IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private double ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private double FlutterError = -1.0d;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private double ColorUtils = 1.0d;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int WakelockPlusApi = 14;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~((~i5) | i2 | i);
        int i8 = i5 | i2 | i;
        int i9 = (~((~i2) | (~i))) | i7;
        int i10 = i2 + i + i3 + (1512347918 * i4) + (2033855975 * i6);
        int i11 = i10 * i10;
        int i12 = ((i2 * 1295388527) - 26148864) + (1295388527 * i) + (2139102940 * i7) + (i8 * 1077932178) + (1077932178 * i9) + ((-1921646592) * i3) + (1114898432 * i4) + (1668939776 * i6) + (346619904 * i11);
        int i13 = ((i2 * 1848112433) - 751391395) + (i * 1848112433) + (i7 * (-92)) + (i8 * 46) + (i9 * 46) + (i3 * 1848112479) + (i4 * (-818859470)) + (i6 * (-357164103)) + (i11 * 1740046336);
        int i14 = i12 + (i13 * i13 * 1721171968);
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? IsEnabledMessage(objArr) : FlutterError(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    public final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (IsEnabledMessageCompanion(p0)) {
            int i2 = Messages_gKt + 25;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        double dDoubleValue = ((Double) ColorUtils(-2049302500, 2049302501, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{p0}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage())).doubleValue();
        double dIntValue = this.ColorUtilsCompanion;
        if (dDoubleValue >= dIntValue) {
            if (IsEnabledMessage(dDoubleValue)) {
                dIntValue = this.FlutterError;
            } else {
                dIntValue = this.ColorUtils * ((double) ((Integer) ColorUtils(2134355462, -2134355462, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{this, Double.valueOf(dDoubleValue / this.ColorUtils)}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage())).intValue());
                int i4 = WakelockPlusApiCompanion + 63;
                Messages_gKt = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        this.IsEnabledMessageCompanion = dIntValue;
    }

    private boolean IsEnabledMessageCompanion(String p0) {
        boolean z;
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0.length() == 0) {
            int i4 = WakelockPlusApiCompanion + 123;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            this.IsEnabledMessageCompanion = this.ColorUtils;
            z = true;
        } else {
            z = false;
        }
        int i6 = WakelockPlusApiCompanion + 65;
        Messages_gKt = i6 % 128;
        if (i6 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError(String p0, Function1<? super Double, Unit> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (IsEnabledMessageCompanion(p0)) {
            int i2 = Messages_gKt + 107;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            p1.invoke(Double.valueOf(this.IsEnabledMessageCompanion));
            int i4 = Messages_gKt + 7;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        String str = (String) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        double d = Double.parseDouble(StringsKt.replace$default(StringsKt.replace$default(str, ".", "", false, 4, (Object) null), ",", ".", false, 4, (Object) null));
        int i4 = WakelockPlusApiCompanion + 99;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return Double.valueOf(d);
        }
        int i5 = 82 / 0;
        return Double.valueOf(d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0021, code lost:
    
        if (r1.IsEnabledMessage == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0026, code lost:
    
        if (r1.IsEnabledMessage == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0028, code lost:
    
        r0 = java.lang.String.valueOf(((java.lang.Integer) ColorUtils(2134355462, -2134355462, io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new java.lang.Object[]{r1, java.lang.Double.valueOf(r3)}, io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage())).intValue());
        r1 = br.com.xpinc.stock.widget.input.stepper.InputStepperPresenter.Messages_gKt + 99;
        br.com.xpinc.stock.widget.input.stepper.InputStepperPresenter.WakelockPlusApiCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0060, code lost:
    
        r5 = java.text.NumberFormat.getNumberInstance(new java.util.Locale(com.google.firebase.dynamiclinks.DynamicLink.ItunesConnectAnalyticsParameters.KEY_ITUNES_CONNECT_PT, "BR"));
        r5.setMinimumFractionDigits(r1.ToggleMessageCompanion());
        r0 = r5.format(((java.lang.Double) ColorUtils(1112338822, -1112338820, io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new java.lang.Object[]{r1, java.lang.Double.valueOf(r3)}, io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage())).doubleValue());
        kotlin.jvm.internal.Intrinsics.checkNotNull(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a5, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object FlutterError(java.lang.Object[] r14) {
        /*
            r0 = 0
            r1 = r14[r0]
            br.com.xpinc.stock.widget.input.stepper.InputStepperPresenter r1 = (br.com.xpinc.stock.widget.input.stepper.InputStepperPresenter) r1
            r2 = 1
            r14 = r14[r2]
            java.lang.Number r14 = (java.lang.Number) r14
            double r3 = r14.doubleValue()
            r14 = 2
            int r5 = r14 % r14
            int r5 = br.com.xpinc.stock.widget.input.stepper.InputStepperPresenter.Messages_gKt
            int r5 = r5 + 39
            int r6 = r5 % 128
            br.com.xpinc.stock.widget.input.stepper.InputStepperPresenter.WakelockPlusApiCompanion = r6
            int r5 = r5 % r14
            if (r5 != 0) goto L24
            int r5 = r1.IsEnabledMessage
            r6 = 90
            int r6 = r6 / r0
            if (r5 != 0) goto L60
            goto L28
        L24:
            int r5 = r1.IsEnabledMessage
            if (r5 != 0) goto L60
        L28:
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            java.lang.Object[] r9 = new java.lang.Object[r14]
            r9[r0] = r1
            r9[r2] = r3
            int r8 = io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage()
            int r6 = io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage()
            int r7 = io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage()
            int r10 = io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage()
            r5 = -2134355462(0xffffffff80c851fa, float:-1.8396507E-38)
            r4 = 2134355462(0x7f37ae06, float:2.441523E38)
            java.lang.Object r0 = ColorUtils(r4, r5, r6, r7, r8, r9, r10)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            int r1 = br.com.xpinc.stock.widget.input.stepper.InputStepperPresenter.Messages_gKt
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.input.stepper.InputStepperPresenter.WakelockPlusApiCompanion = r2
            int r1 = r1 % r14
            goto La5
        L60:
            java.util.Locale r5 = new java.util.Locale
            java.lang.String r6 = "pt"
            java.lang.String r7 = "BR"
            r5.<init>(r6, r7)
            java.text.NumberFormat r5 = java.text.NumberFormat.getNumberInstance(r5)
            int r6 = r1.ToggleMessageCompanion()
            r5.setMinimumFractionDigits(r6)
            java.lang.Object[] r12 = new java.lang.Object[r14]
            r12[r0] = r1
            java.lang.Double r14 = java.lang.Double.valueOf(r3)
            r12[r2] = r14
            int r11 = io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage()
            int r9 = io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage()
            int r10 = io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage()
            int r13 = io.ktor.client.request.BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage()
            r8 = -1112338820(0xffffffffbdb30e7c, float:-0.08742997)
            r7 = 1112338822(0x424cf186, float:51.235863)
            java.lang.Object r14 = ColorUtils(r7, r8, r9, r10, r11, r12, r13)
            java.lang.Double r14 = (java.lang.Double) r14
            double r0 = r14.doubleValue()
            java.lang.String r0 = r5.format(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
        La5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.input.stepper.InputStepperPresenter.FlutterError(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        InputStepperPresenter inputStepperPresenter = (InputStepperPresenter) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iIntValue = BigDecimal.valueOf(dDoubleValue).setScale(0, inputStepperPresenter.ToggleMessage()).intValue();
        int i4 = WakelockPlusApiCompanion + 113;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return Integer.valueOf(iIntValue);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        InputStepperPresenter inputStepperPresenter = (InputStepperPresenter) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        double dDoubleValue2 = BigDecimal.valueOf(dDoubleValue).setScale(inputStepperPresenter.ToggleMessageCompanion(), inputStepperPresenter.ToggleMessage()).doubleValue();
        int i4 = Messages_gKt + 103;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return Double.valueOf(dDoubleValue2);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.math.RoundingMode ToggleMessage() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.input.stepper.InputStepperPresenter.Messages_gKt
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.input.stepper.InputStepperPresenter.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L18
            int r1 = r4.WakelockPlusApi
            r2 = 59
            int r2 = r2 / 0
            switch(r1) {
                case 10: goto L27;
                case 11: goto L24;
                case 12: goto L21;
                case 13: goto L1e;
                default: goto L17;
            }
        L17:
            goto L33
        L18:
            int r1 = r4.WakelockPlusApi
            switch(r1) {
                case 10: goto L27;
                case 11: goto L24;
                case 12: goto L21;
                case 13: goto L1e;
                default: goto L1d;
            }
        L1d:
            goto L33
        L1e:
            java.math.RoundingMode r1 = java.math.RoundingMode.HALF_DOWN
            goto L35
        L21:
            java.math.RoundingMode r1 = java.math.RoundingMode.HALF_UP
            goto L35
        L24:
            java.math.RoundingMode r1 = java.math.RoundingMode.DOWN
            goto L35
        L27:
            java.math.RoundingMode r1 = java.math.RoundingMode.UP
            int r2 = br.com.xpinc.stock.widget.input.stepper.InputStepperPresenter.Messages_gKt
            int r2 = r2 + 1
            int r3 = r2 % 128
            br.com.xpinc.stock.widget.input.stepper.InputStepperPresenter.WakelockPlusApiCompanion = r3
            int r2 = r2 % r0
            goto L35
        L33:
            java.math.RoundingMode r1 = java.math.RoundingMode.HALF_EVEN
        L35:
            int r2 = br.com.xpinc.stock.widget.input.stepper.InputStepperPresenter.WakelockPlusApiCompanion
            int r2 = r2 + 45
            int r3 = r2 % 128
            br.com.xpinc.stock.widget.input.stepper.InputStepperPresenter.Messages_gKt = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L41
            return r1
        L41:
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.input.stepper.InputStepperPresenter.ToggleMessage():java.math.RoundingMode");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/widget/input/stepper/InputStepperPresenter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String WakelockPlusApiCompanion(double p0) {
        return (String) ColorUtils(-1318203980, 1318203983, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{this, Double.valueOf(p0)}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage());
    }

    public final void ToggleMessageCompanion(double d) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 29;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.ColorUtils = d;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 27;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 78 / 0;
        }
    }

    public final void ColorUtilsCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 63;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        this.WakelockPlusApi = i;
        if (i4 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void IsEnabledMessageCompanion(double d) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 75;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.ColorUtilsCompanion = d;
        if (i4 == 0) {
            int i5 = 40 / 0;
        }
        int i6 = i2 + 3;
        WakelockPlusApiCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        this.FlutterError = d;
        int i5 = i3 + 53;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 47;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.IsEnabledMessage = i;
        if (i4 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError(double d) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 1;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.IsEnabledMessageCompanion = d;
        int i5 = i2 + 33;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 72 / 0;
        }
    }

    private int WakelockPlusApi(double p0) {
        return ((Integer) ColorUtils(2134355462, -2134355462, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{this, Double.valueOf(p0)}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage())).intValue();
    }

    public final double ColorUtilsCompanion(double p0) {
        return ((Double) ColorUtils(1112338822, -1112338820, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{this, Double.valueOf(p0)}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage())).doubleValue();
    }

    public final double Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 13;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        double d = this.ColorUtils;
        int i4 = i3 + 75;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final int FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApi;
        }
        throw null;
    }

    public final double IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 35;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion;
        }
        int i3 = 30 / 0;
        return this.ColorUtilsCompanion;
    }

    public final double IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        double d = this.FlutterError;
        int i5 = i3 + 123;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final int ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.IsEnabledMessage;
        int i5 = i3 + 115;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final double ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        double d = this.IsEnabledMessageCompanion;
        int i5 = i3 + 99;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public static double ColorUtilsCompanion(String p0) {
        return ((Double) ColorUtils(-2049302500, 2049302501, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage(), new Object[]{p0}, BuildersJvmKt$receive$$inlined$receive$2.IsEnabledMessage())).doubleValue();
    }

    public final boolean IsEnabledMessage(double p0) {
        int i = 2 % 2;
        double d = this.FlutterError;
        boolean z = false;
        if (d > -1.0d && p0 >= d) {
            int i2 = Messages_gKt + 63;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        }
        int i4 = WakelockPlusApiCompanion + 85;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    private final int ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = this.IsEnabledMessage;
        int i3 = 1;
        if (i2 != 1) {
            int i4 = WakelockPlusApiCompanion;
            int i5 = i4 + 3;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            if (i2 != 2) {
                int i7 = i4 + 39;
                Messages_gKt = i7 % 128;
                int i8 = i7 % 2;
                i3 = 3;
                if (i2 != 3) {
                    i3 = 4;
                    if (i2 != 4) {
                        i3 = 5;
                        if (i2 != 5) {
                            i3 = 0;
                        }
                    }
                }
            } else {
                i3 = 2;
            }
        }
        int i9 = WakelockPlusApiCompanion + 113;
        Messages_gKt = i9 % 128;
        if (i9 % 2 == 0) {
            return i3;
        }
        throw null;
    }

    static {
        int i = ToggleMessage + 47;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }
}
