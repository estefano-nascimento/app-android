package br.com.xpinc.treasury.watchers;

import br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueRulesVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionQuantityRoundType;
import br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionCustomWatcherControl;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemDialogInfoUIModel;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.textfield.watcher.NumberFormatterWatcher;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0005\u0010\rJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u0010\u001a\u0006*\u00020\u001a0\u001a2\u0006\u0010\u000b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u0010\u0010\u001bJ\u001f\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0010\u0010\u0016R$\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u00148\u0002@CX\u0082\u000e¢\u0006\f\n\u0004\b\u0005\u0010\u001c\"\u0004\b\u0005\u0010\u001dR\u0016\u0010\u0012\u001a\u00020\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001c"}, d2 = {"Lbr/com/xpinc/treasury/watchers/TreasuryQuantityWatcherControl;", "Lbr/com/xpinc/acquisition/components/inputvalue/watchers/AcquisitionCustomWatcherControl;", "<init>", "()V", "", "IsEnabledMessageCompanion", "()J", "Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority$NORMAL;", "WakelockPlusApi", "()Lcom/xpinc/soma/textfield/watcher/WatcherHandler$Priority$NORMAL;", "Lcom/xpinc/soma/textfield/SomaCurrencyEditText;", "p0", "", "(Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "", "p1", "ColorUtils", "(Ljava/lang/String;Lcom/xpinc/soma/textfield/SomaCurrencyEditText;)V", "ColorUtilsCompanion", "FlutterError", "", "IsEnabledMessage", "(DD)V", "", "WakelockPlusApiCompanion", "()I", "Ljava/math/BigDecimal;", "(Ljava/math/BigDecimal;)Ljava/math/BigDecimal;", "D", "(D)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryQuantityWatcherControl extends AcquisitionCustomWatcherControl {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private double ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private double FlutterError;

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final /* synthetic */ WatcherHandler.Priority IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WatcherHandler.Priority.NORMAL normalWakelockPlusApi = WakelockPlusApi();
        if (i3 != 0) {
            return normalWakelockPlusApi;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(double r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.treasury.watchers.TreasuryQuantityWatcherControl.IsEnabledMessage
            int r2 = r1 + 51
            int r3 = r2 % 128
            br.com.xpinc.treasury.watchers.TreasuryQuantityWatcherControl.ColorUtils = r3
            int r2 = r2 % r0
            r2 = 0
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 == 0) goto L29
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xpinc.treasury.watchers.TreasuryQuantityWatcherControl.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L24
            double r1 = r4.ColorUtils()
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 == 0) goto L3b
            goto L29
        L24:
            r4.ColorUtils()
            r5 = 0
            throw r5
        L29:
            br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener r1 = r4.FlutterError()
            if (r1 == 0) goto L3b
            br.com.xpinc.acquisition.components.inputvalue.AcquisitionQuantityValuesListener.DefaultImpls.ColorUtils(r1, r5)
            int r1 = br.com.xpinc.treasury.watchers.TreasuryQuantityWatcherControl.IsEnabledMessage
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xpinc.treasury.watchers.TreasuryQuantityWatcherControl.ColorUtils = r2
            int r1 = r1 % r0
        L3b:
            r4.FlutterError = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.watchers.TreasuryQuantityWatcherControl.IsEnabledMessageCompanion(double):void");
    }

    private static WatcherHandler.Priority.NORMAL WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WatcherHandler.Priority.NORMAL normal = WatcherHandler.Priority.NORMAL.INSTANCE;
        int i4 = IsEnabledMessage + 39;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 32 / 0;
        }
        return normal;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void IsEnabledMessageCompanion(SomaCurrencyEditText p0) {
        double dColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            ToggleMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        AcquisitionInputValueRulesVO acquisitionInputValueRulesVOToggleMessage = ToggleMessage();
        if (acquisitionInputValueRulesVOToggleMessage != null) {
            double unitValue = acquisitionInputValueRulesVOToggleMessage.getUnitValue();
            NumberFormatterWatcher numberFormatterWatcher = p0.ColorUtilsCompanion;
            if (numberFormatterWatcher != null) {
                int i3 = IsEnabledMessage + 17;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                dColorUtils = numberFormatterWatcher.ColorUtils(String.valueOf(numberFormatterWatcher.ColorUtilsCompanion.getText()));
            } else {
                dColorUtils = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            }
            IsEnabledMessage(dColorUtils, unitValue);
        }
    }

    private final void IsEnabledMessage(double p0, double p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(p1);
        BigDecimal scale = BigDecimal.valueOf(p0).setScale(2, RoundingMode.DOWN);
        BigDecimal scale2 = scale.setScale(10);
        Intrinsics.checkNotNullExpressionValue(scale2, "");
        Intrinsics.checkNotNull(bigDecimalValueOf);
        BigDecimal bigDecimalDivide = scale2.divide(bigDecimalValueOf, RoundingMode.HALF_EVEN);
        Intrinsics.checkNotNullExpressionValue(bigDecimalDivide, "");
        BigDecimal scale3 = bigDecimalDivide.setScale(WakelockPlusApiCompanion(), RoundingMode.DOWN);
        BigDecimal scale4 = bigDecimalDivide.setScale(WakelockPlusApiCompanion(), RoundingMode.UP);
        Intrinsics.checkNotNull(scale3);
        BigDecimal bigDecimalMultiply = bigDecimalValueOf.multiply(scale3);
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "");
        if (!Intrinsics.areEqual(scale, bigDecimalMultiply.setScale(2, RoundingMode.DOWN))) {
            Intrinsics.checkNotNull(scale4);
            BigDecimal bigDecimalMultiply2 = bigDecimalValueOf.multiply(scale4);
            Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply2, "");
            if (Intrinsics.areEqual(scale, bigDecimalMultiply2.setScale(2, RoundingMode.DOWN))) {
                scale3 = scale4;
            } else {
                int i4 = ColorUtils + 71;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    ColorUtils(bigDecimalDivide);
                    throw null;
                }
                scale3 = ColorUtils(bigDecimalDivide);
                int i5 = IsEnabledMessage + 85;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        }
        IsEnabledMessageCompanion(scale3.doubleValue());
        ColorUtilsCompanion(new Object[]{this, Double.valueOf(p1), Double.valueOf(p0)}, -1692750715, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 1692750716, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
        int i7 = ColorUtils + 29;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 != 0) {
            throw null;
        }
    }

    private final int WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ToggleMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionInputValueRulesVO acquisitionInputValueRulesVOToggleMessage = ToggleMessage();
        if (acquisitionInputValueRulesVOToggleMessage == null) {
            return 2;
        }
        int iScale = BigDecimal.valueOf(acquisitionInputValueRulesVOToggleMessage.getStepQuantity()).scale();
        int i3 = IsEnabledMessage + 39;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iScale;
    }

    private final BigDecimal ColorUtils(BigDecimal p0) {
        BigDecimal scale;
        int i = 2 % 2;
        if (Messages_gKt() == AcquisitionQuantityRoundType.FLOOR) {
            int i2 = ColorUtils + 65;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                scale = p0.setScale(WakelockPlusApiCompanion(), RoundingMode.DOWN);
                int i3 = 98 / 0;
            } else {
                scale = p0.setScale(WakelockPlusApiCompanion(), RoundingMode.DOWN);
            }
        } else {
            scale = p0.setScale(WakelockPlusApiCompanion(), RoundingMode.UP);
        }
        int i4 = ColorUtils + 3;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 21 / 0;
        }
        return scale;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TreasuryQuantityWatcherControl treasuryQuantityWatcherControl = (TreasuryQuantityWatcherControl) objArr[0];
        double dDoubleValue = ((Number) objArr[1]).doubleValue();
        double dDoubleValue2 = ((Number) objArr[2]).doubleValue();
        int i = 2 % 2;
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(treasuryQuantityWatcherControl.FlutterError);
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "");
        BigDecimal bigDecimalValueOf2 = BigDecimal.valueOf(dDoubleValue);
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf2, "");
        BigDecimal bigDecimalMultiply = bigDecimalValueOf.multiply(bigDecimalValueOf2);
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "");
        double dDoubleValue3 = bigDecimalMultiply.setScale(2, RoundingMode.DOWN).doubleValue();
        AcquisitionQuantityValuesListener acquisitionQuantityValuesListenerFlutterError = treasuryQuantityWatcherControl.FlutterError();
        if (acquisitionQuantityValuesListenerFlutterError != null) {
            acquisitionQuantityValuesListenerFlutterError.IsEnabledMessageCompanion(dDoubleValue3);
        }
        if (dDoubleValue3 != dDoubleValue2) {
            int i2 = ColorUtils + 53;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionQuantityValuesListener acquisitionQuantityValuesListenerFlutterError2 = treasuryQuantityWatcherControl.FlutterError();
            if (acquisitionQuantityValuesListenerFlutterError2 != null) {
                int i4 = ColorUtils + 39;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                acquisitionQuantityValuesListenerFlutterError2.ColorUtilsCompanion(dDoubleValue3);
                int i6 = IsEnabledMessage + 91;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
        }
        treasuryQuantityWatcherControl.ColorUtilsCompanion = dDoubleValue3;
        return null;
    }

    public static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i4;
        int i9 = (~(i8 | i5)) | i7;
        int i10 = (~(i7 | (~i5) | i4)) | (~(i8 | i7 | i5));
        int i11 = (~(i5 | i4)) | (~(i | i4));
        int i12 = i + i4 + i6 + ((-1520811122) * i2) + (1880343047 * i3);
        int i13 = i12 * i12;
        int i14 = (((-88056299) * i) - 1254686720) + (875799021 * i4) + ((-481927660) * i9) + (i10 * 481927660) + (481927660 * i11) + (393871360 * i6) + ((-206831616) * i2) + (408289280 * i3) + ((-683737088) * i13);
        int i15 = ((i * (-660833811)) - 1995073173) + (i4 * (-660833531)) + (i9 * (-140)) + (i10 * 140) + (i11 * 140) + (i6 * (-660833671)) + (i2 * 644061726) + (i3 * (-2012083377)) + (i13 * (-1027145728));
        if (i14 + (i15 * i15 * 814809088) == 1) {
            return ColorUtils(objArr);
        }
        SomaCurrencyEditText somaCurrencyEditText = (SomaCurrencyEditText) objArr[1];
        int i16 = 2 % 2;
        int i17 = IsEnabledMessage + 91;
        ColorUtils = i17 % 128;
        int i18 = i17 % 2;
        Intrinsics.checkNotNullParameter(somaCurrencyEditText, "");
        int i19 = IsEnabledMessage + 115;
        ColorUtils = i19 % 128;
        int i20 = i19 % 2;
        return null;
    }

    @Override // br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionCustomWatcherControl, com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xpinc.acquisition.components.inputvalue.watchers.AcquisitionCustomWatcherControl, com.xpinc.soma.textfield.watcher.WatcherHandler
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final long getWakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void ColorUtils(String p0, SomaCurrencyEditText p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 63;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
    public final void FlutterError(SomaCurrencyEditText p0) {
        ColorUtilsCompanion(new Object[]{this, p0}, -1962397788, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 1962397788, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }

    private final void ColorUtils(double p0, double p1) {
        ColorUtilsCompanion(new Object[]{this, Double.valueOf(p0), Double.valueOf(p1)}, -1692750715, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 1692750716, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion());
    }
}
