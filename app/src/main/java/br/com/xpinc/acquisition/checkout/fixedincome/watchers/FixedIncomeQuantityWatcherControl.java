package br.com.xpinc.acquisition.checkout.fixedincome.watchers;

import br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueRulesVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionQuantityRoundType;
import br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionCustomWatcherControl;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.qualtrics.digital.AbstractC0374c;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import com.xpinc.soma.utils.DoubleExtentionKt;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0005\u0010\rJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0015\u001a\u0006*\u00020\u00170\u00172\u0006\u0010\u000b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0015\u0010\u0018J\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0013\u0010\u0016J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u0012\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00148\u0002@CX\u0082\u000e¢\u0006\f\n\u0004\b\u0005\u0010\u001c\"\u0004\b\u0005\u0010\u001dR\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001c"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/watchers/FixedIncomeQuantityWatcherControl;", "Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionCustomWatcherControl;", "<init>", "()V", "", "IsEnabledMessageCompanion", "()J", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority$NORMAL;", "WakelockPlusApiCompanion", "()Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority$NORMAL;", "Lcom/xpinc/soma/textfield/SomaCurrencyEditText;", "p0", "", "(Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "", "p1", "ColorUtils", "(Ljava/lang/String;Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "ColorUtilsCompanion", "FlutterError", "", "IsEnabledMessage", "(DD)V", "Ljava/math/BigDecimal;", "(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;", "", "ToggleMessageCompanion", "()Z", "D", "(D)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeQuantityWatcherControl extends AcquisitionCustomWatcherControl {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private double IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private double ColorUtilsCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i;
        int i8 = ~i2;
        int i9 = (~(i7 | i8)) | (~(i8 | i5));
        int i10 = ~i5;
        int i11 = i9 | (~(i10 | i | i2));
        int i12 = i | i2;
        int i13 = i10 | i12;
        int i14 = (~(i5 | i)) | (~i12);
        int i15 = i + i2 + i4 + (1068639271 * i3) + ((-1919980423) * i6);
        int i16 = i15 * i15;
        int i17 = ((i * 1648758371) - 594280448) + (1648758371 * i2) + (i11 * (-226102882)) + ((-226102882) * i13) + (226102882 * i14) + (1422655488 * i4) + ((-1693188096) * i3) + (611057664 * i6) + ((-810221568) * i16);
        int i18 = (i * 982247175) + 1844138806 + (i2 * 982247175) + (i11 * (-762)) + (i13 * (-762)) + (i14 * 762) + (i4 * 982246413) + (i3 * 1533776379) + (i6 * 1016546853) + (i16 * (-1070530560));
        return i17 + ((i18 * i18) * 1708326912) != 1 ? ColorUtils(objArr) : FlutterError(objArr);
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final /* synthetic */ WatcherHandler.Priority IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WatcherHandler.Priority.NORMAL normalWakelockPlusApiCompanion = WakelockPlusApiCompanion();
        if (i3 != 0) {
            return normalWakelockPlusApiCompanion;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtils(java.lang.Object[] r8) {
        /*
            r0 = 0
            r1 = r8[r0]
            br.com.xpinc.acquisition.checkout.fixedincome.watchers.FixedIncomeQuantityWatcherControl r1 = (br.com.xpinc.acquisition.checkout.fixedincome.watchers.FixedIncomeQuantityWatcherControl) r1
            r2 = 1
            r8 = r8[r2]
            java.lang.Number r8 = (java.lang.Number) r8
            double r2 = r8.doubleValue()
            r8 = 2
            int r4 = r8 % r8
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r5 = 0
            if (r4 == 0) goto L33
            int r4 = br.com.xpinc.acquisition.checkout.fixedincome.watchers.FixedIncomeQuantityWatcherControl.ColorUtilsCompanion
            int r4 = r4 + 59
            int r6 = r4 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.watchers.FixedIncomeQuantityWatcherControl.FlutterError = r6
            int r4 = r4 % r8
            if (r4 != 0) goto L2c
            double r6 = r1.ColorUtils()
            int r4 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r4 == 0) goto L49
            goto L33
        L2c:
            r1.ColorUtils()
            r5.hashCode()
            throw r5
        L33:
            br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener r4 = r1.FlutterError()
            if (r4 == 0) goto L49
            int r6 = br.com.xpinc.acquisition.checkout.fixedincome.watchers.FixedIncomeQuantityWatcherControl.FlutterError
            int r6 = r6 + 35
            int r7 = r6 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.watchers.FixedIncomeQuantityWatcherControl.ColorUtilsCompanion = r7
            int r6 = r6 % r8
            br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener.DefaultImpls.ColorUtils(r4, r2)
            if (r6 != 0) goto L49
            r8 = 5
            int r8 = r8 / r0
        L49:
            r1.ColorUtilsCompanion = r2
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.checkout.fixedincome.watchers.FixedIncomeQuantityWatcherControl.ColorUtils(java.lang.Object[]):java.lang.Object");
    }

    private static WatcherHandler.Priority.NORMAL WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WatcherHandler.Priority.NORMAL normal = WatcherHandler.Priority.NORMAL.INSTANCE;
        int i4 = FlutterError + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 24 / 0;
        }
        return normal;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(com.xpinc.soma.textfield.SomaCurrencyEditText r14) {
        /*
            r13 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.watchers.FixedIncomeQuantityWatcherControl.FlutterError
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.watchers.FixedIncomeQuantityWatcherControl.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            java.lang.String r4 = ""
            r5 = 0
            if (r1 != 0) goto L21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r4)
            boolean r1 = r13.ToggleMessageCompanion()
            r4 = 11
            int r4 = r4 / r3
            r1 = r1 ^ r2
            if (r1 == 0) goto L2a
            goto L8c
        L21:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r4)
            boolean r1 = r13.ToggleMessageCompanion()
            if (r1 == 0) goto L8c
        L2a:
            br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueRulesVO r1 = r13.ToggleMessage()
            if (r1 == 0) goto L8c
            double r6 = r1.getUnitValue()
            com.xpinc.soma.textfield.watcher.NumberFormatterWatcher r14 = r14.ColorUtilsCompanion
            if (r14 == 0) goto L60
            int r1 = br.com.xpinc.acquisition.checkout.fixedincome.watchers.FixedIncomeQuantityWatcherControl.FlutterError
            int r1 = r1 + 81
            int r4 = r1 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.watchers.FixedIncomeQuantityWatcherControl.ColorUtilsCompanion = r4
            int r1 = r1 % r0
            if (r1 == 0) goto L52
            com.xpinc.soma.textfield.SomaCurrencyEditText r1 = r14.ColorUtilsCompanion
            android.text.Editable r1 = r1.getText()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            double r8 = r14.ColorUtils(r1)
            goto L62
        L52:
            com.xpinc.soma.textfield.SomaCurrencyEditText r0 = r14.ColorUtilsCompanion
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r14.ColorUtils(r0)
            throw r5
        L60:
            r8 = 0
        L62:
            java.lang.Double r14 = java.lang.Double.valueOf(r8)
            java.lang.Double r1 = java.lang.Double.valueOf(r6)
            r4 = 3
            java.lang.Object[] r11 = new java.lang.Object[r4]
            r11[r3] = r13
            r11[r2] = r14
            r11[r0] = r1
            int r10 = com.qualtrics.digital.AbstractC0374c.IsEnabledMessage()
            int r9 = com.qualtrics.digital.AbstractC0374c.IsEnabledMessage()
            int r8 = com.qualtrics.digital.AbstractC0374c.IsEnabledMessage()
            int r12 = com.qualtrics.digital.AbstractC0374c.IsEnabledMessage()
            r6 = -1891978949(0xffffffff8f3ab13b, float:-9.204641E-30)
            r7 = 1891978950(0x70c54ec6, float:4.8851023E29)
            IsEnabledMessageCompanion(r6, r7, r8, r9, r10, r11, r12)
        L8c:
            int r14 = br.com.xpinc.acquisition.checkout.fixedincome.watchers.FixedIncomeQuantityWatcherControl.FlutterError
            int r14 = r14 + 37
            int r1 = r14 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.watchers.FixedIncomeQuantityWatcherControl.ColorUtilsCompanion = r1
            int r14 = r14 % r0
            if (r14 == 0) goto L98
            return
        L98:
            r5.hashCode()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.checkout.fixedincome.watchers.FixedIncomeQuantityWatcherControl.IsEnabledMessageCompanion(com.xpinc.soma.textfield.SomaCurrencyEditText):void");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FixedIncomeQuantityWatcherControl fixedIncomeQuantityWatcherControl = (FixedIncomeQuantityWatcherControl) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        double dDoubleValue2 = ((Number) objArr[2]).doubleValue();
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(dDoubleValue2);
        BigDecimal scale = BigDecimal.valueOf(dDoubleValue).setScale(2, RoundingMode.DOWN);
        BigDecimal scale2 = scale.setScale(10);
        Intrinsics.checkNotNullExpressionValue(scale2, "");
        Intrinsics.checkNotNull(bigDecimalValueOf);
        BigDecimal bigDecimalDivide = scale2.divide(bigDecimalValueOf, RoundingMode.HALF_EVEN);
        Intrinsics.checkNotNullExpressionValue(bigDecimalDivide, "");
        BigDecimal scale3 = bigDecimalDivide.setScale(0, RoundingMode.DOWN);
        BigDecimal scale4 = bigDecimalDivide.setScale(0, RoundingMode.UP);
        Intrinsics.checkNotNull(scale3);
        BigDecimal bigDecimalMultiply = bigDecimalValueOf.multiply(scale3);
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "");
        if (!Intrinsics.areEqual(scale, bigDecimalMultiply.setScale(2, RoundingMode.DOWN))) {
            Intrinsics.checkNotNull(scale4);
            Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf.multiply(scale4), "");
            if (!(!Intrinsics.areEqual(scale, r8.setScale(2, RoundingMode.DOWN)))) {
                scale3 = scale4;
            } else {
                int i4 = ColorUtilsCompanion + 67;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    scale3 = fixedIncomeQuantityWatcherControl.IsEnabledMessage(bigDecimalDivide);
                } else {
                    fixedIncomeQuantityWatcherControl.IsEnabledMessage(bigDecimalDivide);
                    throw null;
                }
            }
        } else {
            int i5 = FlutterError + 69;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 77 / 0;
            }
        }
        IsEnabledMessageCompanion(-390419681, 390419681, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), new Object[]{fixedIncomeQuantityWatcherControl, Double.valueOf(scale3.doubleValue())}, AbstractC0374c.IsEnabledMessage());
        fixedIncomeQuantityWatcherControl.FlutterError(dDoubleValue2, dDoubleValue);
        return null;
    }

    private final BigDecimal IsEnabledMessage(BigDecimal p0) {
        BigDecimal scale;
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Messages_gKt();
            AcquisitionQuantityRoundType acquisitionQuantityRoundType = AcquisitionQuantityRoundType.FLOOR;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (Messages_gKt() == AcquisitionQuantityRoundType.FLOOR) {
            scale = p0.setScale(0, RoundingMode.DOWN);
        } else {
            scale = p0.setScale(0, RoundingMode.UP);
        }
        int i3 = FlutterError + 121;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 4 / 0;
        }
        return scale;
    }

    private final void FlutterError(double p0, double p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(this.ColorUtilsCompanion);
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "");
        BigDecimal bigDecimalValueOf2 = BigDecimal.valueOf(p0);
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf2, "");
        BigDecimal bigDecimalMultiply = bigDecimalValueOf.multiply(bigDecimalValueOf2);
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "");
        double dDoubleValue = bigDecimalMultiply.setScale(2, RoundingMode.DOWN).doubleValue();
        AcquisitionQuantityValuesListener acquisitionQuantityValuesListenerFlutterError = FlutterError();
        if (acquisitionQuantityValuesListenerFlutterError != null) {
            acquisitionQuantityValuesListenerFlutterError.IsEnabledMessageCompanion(dDoubleValue);
        }
        if (dDoubleValue != p1) {
            int i4 = ColorUtilsCompanion + 5;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            AcquisitionQuantityValuesListener acquisitionQuantityValuesListenerFlutterError2 = FlutterError();
            if (acquisitionQuantityValuesListenerFlutterError2 != null) {
                acquisitionQuantityValuesListenerFlutterError2.ColorUtilsCompanion(dDoubleValue);
                int i6 = ColorUtilsCompanion + 47;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
        }
        this.IsEnabledMessage = dDoubleValue;
    }

    private final boolean ToggleMessageCompanion() {
        boolean zFlutterError;
        int i = 2 % 2;
        AcquisitionInputValueRulesVO acquisitionInputValueRulesVOToggleMessage = ToggleMessage();
        Object obj = null;
        if (acquisitionInputValueRulesVOToggleMessage != null) {
            int i2 = ColorUtilsCompanion + 43;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                DoubleExtentionKt.FlutterError(Double.valueOf(acquisitionInputValueRulesVOToggleMessage.getUnitValue()));
                obj.hashCode();
                throw null;
            }
            zFlutterError = DoubleExtentionKt.FlutterError(Double.valueOf(acquisitionInputValueRulesVOToggleMessage.getUnitValue()));
        } else {
            zFlutterError = false;
        }
        int i3 = ColorUtilsCompanion + 107;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return zFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionCustomWatcherControl, com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 97 / 0;
        }
    }

    @Override // br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionCustomWatcherControl, com.xpinc.soma.textfield.watcher.WatcherHandler
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final long getWakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 91;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
        }
        throw null;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtils(String p0, SomaCurrencyEditText p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (i3 != 0) {
            throw null;
        }
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void FlutterError(SomaCurrencyEditText p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = FlutterError + 89;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(double d) {
        Object[] objArr = {this, Double.valueOf(d)};
        IsEnabledMessageCompanion(-390419681, 390419681, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), objArr, AbstractC0374c.IsEnabledMessage());
    }

    private final void IsEnabledMessage(double p0, double p1) {
        Object[] objArr = {this, Double.valueOf(p0), Double.valueOf(p1)};
        IsEnabledMessageCompanion(-1891978949, 1891978950, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), objArr, AbstractC0374c.IsEnabledMessage());
    }
}
