package br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain;

import br.com.xpinc.acquisition.components.adapter.AcquisitionInputValueValidator;
import br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueRulesVO;
import com.xpinc.soma.utils.DoubleExtentionKt;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u000b\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0011"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/domain/FixedIncomeCheckoutValidator;", "Lbr/com/xpinc/acquisition/components/adapter/AcquisitionInputValueValidator;", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;", "p0", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;", "p1", "", "p2", "Lbr/com/xpinc/acquisition/components/adapter/ValueStateMessage;", "FlutterError", "(Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputFeedbackVO;D)Lbr/com/xpinc/acquisition/components/adapter/ValueStateMessage;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputValueRulesVO;D)Z", "IsEnabledMessage", "(DD)Ljava/lang/Double;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeCheckoutValidator implements AcquisitionInputValueValidator {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    @Override // br.com.xpinc.acquisition.components.adapter.AcquisitionInputValueValidator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.acquisition.components.adapter.ValueStateMessage FlutterError(br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueRulesVO r7, br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputFeedbackVO r8, double r9) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            r1 = 0
            int r1 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            r2 = 0
            java.lang.String r3 = ""
            if (r1 != 0) goto L13
            br.com.xpinc.acquisition.components.adapter.ValueStateMessage r7 = new br.com.xpinc.acquisition.components.adapter.ValueStateMessage
            r7.<init>(r2, r3)
            goto Lab
        L13:
            boolean r1 = IsEnabledMessage(r7, r9)
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L49
            int r7 = br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeCheckoutValidator.IsEnabledMessageCompanion
            int r7 = r7 + 65
            int r9 = r7 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeCheckoutValidator.ColorUtilsCompanion = r9
            int r7 = r7 % r0
            if (r7 != 0) goto L45
            if (r8 == 0) goto L2d
            java.lang.String r7 = r8.getOverBalance()
            goto L2e
        L2d:
            r7 = r5
        L2e:
            if (r7 == 0) goto L3e
            int r8 = br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeCheckoutValidator.ColorUtilsCompanion
            int r8 = r8 + 87
            int r9 = r8 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeCheckoutValidator.IsEnabledMessageCompanion = r9
            int r8 = r8 % r0
            if (r8 == 0) goto L3d
            r3 = r7
            goto L3e
        L3d:
            throw r5
        L3e:
            br.com.xpinc.acquisition.components.adapter.ValueStateMessage r7 = new br.com.xpinc.acquisition.components.adapter.ValueStateMessage
            r7.<init>(r4, r3)
            goto Lab
        L45:
            r5.hashCode()
            throw r5
        L49:
            boolean r1 = FlutterError(r7, r9)
            if (r1 == 0) goto L7f
            int r7 = br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeCheckoutValidator.ColorUtilsCompanion
            int r7 = r7 + 93
            int r9 = r7 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeCheckoutValidator.IsEnabledMessageCompanion = r9
            int r7 = r7 % r0
            if (r7 != 0) goto L60
            r7 = 30
            int r7 = r7 / r2
            if (r8 == 0) goto L66
            goto L62
        L60:
            if (r8 == 0) goto L66
        L62:
            java.lang.String r5 = r8.getMaximum()
        L66:
            if (r5 == 0) goto L79
            int r7 = br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeCheckoutValidator.IsEnabledMessageCompanion
            int r8 = r7 + 63
            int r9 = r8 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeCheckoutValidator.ColorUtilsCompanion = r9
            int r8 = r8 % r0
            int r7 = r7 + 53
            int r8 = r7 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeCheckoutValidator.ColorUtilsCompanion = r8
            int r7 = r7 % r0
            r3 = r5
        L79:
            br.com.xpinc.acquisition.components.adapter.ValueStateMessage r7 = new br.com.xpinc.acquisition.components.adapter.ValueStateMessage
            r7.<init>(r4, r3)
            goto Lab
        L7f:
            boolean r7 = IsEnabledMessageCompanion(r7, r9)
            if (r7 == r4) goto L8b
            br.com.xpinc.acquisition.components.adapter.ValueStateMessage r7 = new br.com.xpinc.acquisition.components.adapter.ValueStateMessage
            r7.<init>(r2, r3)
            goto Lab
        L8b:
            if (r8 == 0) goto L92
            java.lang.String r7 = r8.getMinimum()
            goto L93
        L92:
            r7 = r5
        L93:
            if (r7 == 0) goto La6
            int r8 = br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeCheckoutValidator.ColorUtilsCompanion
            int r8 = r8 + 15
            int r9 = r8 % 128
            br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeCheckoutValidator.IsEnabledMessageCompanion = r9
            int r8 = r8 % r0
            if (r8 == 0) goto La2
            r3 = r7
            goto La6
        La2:
            r5.hashCode()
            throw r5
        La6:
            br.com.xpinc.acquisition.components.adapter.ValueStateMessage r7 = new br.com.xpinc.acquisition.components.adapter.ValueStateMessage
            r7.<init>(r4, r3)
        Lab:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeCheckoutValidator.FlutterError(br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputValueRulesVO, br.com.xpinc.acquisition.components.inputvalue.model.AcquisitionInputFeedbackVO, double):br.com.xpinc.acquisition.components.adapter.ValueStateMessage");
    }

    private static boolean IsEnabledMessageCompanion(AcquisitionInputValueRulesVO p0, double p1) {
        int i = 2 % 2;
        boolean z = false;
        if (p0 != null) {
            int i2 = IsEnabledMessageCompanion + 85;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            double minimumValue = p0.getMinimumValue();
            if (p1 < minimumValue && DoubleExtentionKt.FlutterError(Double.valueOf(minimumValue))) {
                int i4 = ColorUtilsCompanion + 19;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                z = true;
            }
        }
        int i6 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return z;
    }

    private static boolean FlutterError(AcquisitionInputValueRulesVO p0, double p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (p0 == null) {
            return false;
        }
        double maximumValue = p0.getMaximumValue();
        if (p1 <= maximumValue || !DoubleExtentionKt.FlutterError(Double.valueOf(maximumValue))) {
            return false;
        }
        int i4 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    private static boolean IsEnabledMessage(AcquisitionInputValueRulesVO p0, double p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (p0 == null) {
            return false;
        }
        int i5 = i2 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        Double balance = p0.getBalance();
        if (balance == null) {
            return false;
        }
        int i7 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        double dDoubleValue = balance.doubleValue();
        if (i8 == 0) {
            if (p1 > dDoubleValue) {
            }
            return true;
        }
        if (p1 <= dDoubleValue) {
            return false;
        }
        int i9 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i9 % 128;
        if (i9 % 2 != 0) {
            return false;
        }
        return true;
    }

    @Override // br.com.xpinc.acquisition.components.adapter.AcquisitionInputValueValidator
    public final Double FlutterError(double p0, double p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(p0);
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf, "");
        BigDecimal bigDecimalValueOf2 = BigDecimal.valueOf(p1);
        Intrinsics.checkNotNullExpressionValue(bigDecimalValueOf2, "");
        BigDecimal bigDecimalMultiply = bigDecimalValueOf.multiply(bigDecimalValueOf2);
        Intrinsics.checkNotNullExpressionValue(bigDecimalMultiply, "");
        Double dValueOf = Double.valueOf(bigDecimalMultiply.setScale(2, RoundingMode.DOWN).doubleValue());
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return dValueOf;
    }
}
