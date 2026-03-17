package br.com.xpinc.treasury.checkout.domain;

import br.com.xpinc.acquisition.components.adapter.AcquisitionInputValueValidator;
import br.com.xpinc.acquisition.components.adapter.ValueStateMessage;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputFeedbackVO;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueRulesVO;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.utils.DoubleExtentionKt;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u000b\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u000fJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0011"}, d2 = {"Lbr/com/xpinc/treasury/checkout/domain/TreasuryCheckoutValidator;", "Lbr/com/xpinc/acquisition/components/adapter/AcquisitionInputValueValidator;", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;", "p0", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;", "p1", "", "p2", "Lbr/com/xpinc/acquisition/components/adapter/ValueStateMessage;", "FlutterError", "(Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;D)Lbr/com/xpinc/acquisition/components/adapter/ValueStateMessage;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;D)Z", "IsEnabledMessage", "(DD)Ljava/lang/Double;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryCheckoutValidator implements AcquisitionInputValueValidator {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    @Override // br.com.xpinc.acquisition.components.adapter.AcquisitionInputValueValidator
    public final ValueStateMessage FlutterError(AcquisitionInputValueRulesVO p0, AcquisitionInputFeedbackVO p1, double p2) {
        String str;
        int i = 2 % 2;
        str = "";
        if (p2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return new ValueStateMessage(false, "");
        }
        if (!(!FlutterError(p0, p2))) {
            overBalance = p1 != null ? p1.getOverBalance() : null;
            return new ValueStateMessage(true, overBalance != null ? overBalance : "");
        }
        if (!IsEnabledMessage(p0, p2)) {
            if (!IsEnabledMessageCompanion(p0, p2)) {
                return new ValueStateMessage(false, "");
            }
            if (p1 != null) {
                int i2 = ColorUtils + 93;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    p1.getMinimum();
                    overBalance.hashCode();
                    throw null;
                }
                overBalance = p1.getMinimum();
            }
            return new ValueStateMessage(true, overBalance != null ? overBalance : "");
        }
        if (p1 != null) {
            int i3 = ColorUtils + 63;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            overBalance = p1.getMaximum();
        }
        if (overBalance != null) {
            int i5 = FlutterError + 29;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str = overBalance;
        }
        ValueStateMessage valueStateMessage = new ValueStateMessage(true, str);
        int i7 = FlutterError + 103;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return valueStateMessage;
    }

    private static boolean IsEnabledMessageCompanion(AcquisitionInputValueRulesVO p0, double p1) {
        int i = 2 % 2;
        boolean z = false;
        if (p0 != null) {
            double minimumValue = p0.getMinimumValue();
            if (p1 < minimumValue && DoubleExtentionKt.FlutterError(Double.valueOf(minimumValue))) {
                int i2 = ColorUtils + 103;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    z = true;
                }
            }
        }
        int i3 = ColorUtils + 73;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return z;
    }

    private static boolean IsEnabledMessage(AcquisitionInputValueRulesVO p0, double p1) {
        double maximumValue;
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (p0 == null) {
            return false;
        }
        int i5 = i3 + 73;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            maximumValue = p0.getMaximumValue();
            if (p1 > maximumValue) {
            }
            return true;
        }
        maximumValue = p0.getMaximumValue();
        if (p1 <= maximumValue) {
            return false;
        }
        if (!DoubleExtentionKt.FlutterError(Double.valueOf(maximumValue))) {
            return false;
        }
        return true;
    }

    private static boolean FlutterError(AcquisitionInputValueRulesVO p0, double p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (p0 == null) {
            return false;
        }
        int i5 = i3 + 91;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        Double balance = p0.getBalance();
        if (balance == null) {
            return false;
        }
        int i7 = ColorUtils + 51;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        if (p1 <= balance.doubleValue()) {
            return false;
        }
        int i9 = FlutterError + 95;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
        return true;
    }

    @Override // br.com.xpinc.acquisition.components.adapter.AcquisitionInputValueValidator
    public final Double FlutterError(double p0, double p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(p0);
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "");
        BigDecimal bigDecimalValueOf2 = BigDecimal.valueOf(p1);
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf2, "");
        BigDecimal bigDecimalMultiply = bigDecimalValueOf.multiply(bigDecimalValueOf2);
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "");
        Double dValueOf = Double.valueOf(bigDecimalMultiply.setScale(2, RoundingMode.DOWN).doubleValue());
        int i4 = ColorUtils + 107;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return dValueOf;
    }
}
