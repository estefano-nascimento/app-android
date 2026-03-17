package br.com.xpinc.finance.navigations.model.payment;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/payment/ToBarcodeTypingNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;", "paymentFlowType", "<init>", "(Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;", "copy", "(Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;)Lbr/com/xpinc/finance/navigations/model/payment/ToBarcodeTypingNavDirection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;", "getPaymentFlowType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToBarcodeTypingNavDirection implements NavDirection {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final PaymentFlowType paymentFlowType;

    public ToBarcodeTypingNavDirection(PaymentFlowType paymentFlowType) {
        Intrinsics.checkNotNullParameter(paymentFlowType, "");
        this.paymentFlowType = paymentFlowType;
    }

    public final String toString() {
        int i = 2 % 2;
        PaymentFlowType paymentFlowType = this.paymentFlowType;
        StringBuilder sb = new StringBuilder("ToBarcodeTypingNavDirection(paymentFlowType=");
        sb.append(paymentFlowType);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.paymentFlowType.hashCode();
        int i4 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final PaymentFlowType getPaymentFlowType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 95;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        PaymentFlowType paymentFlowType = this.paymentFlowType;
        int i4 = i2 + 11;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return paymentFlowType;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 43;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ToBarcodeTypingNavDirection)) {
            int i4 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.paymentFlowType != ((ToBarcodeTypingNavDirection) other).paymentFlowType) {
            return false;
        }
        int i6 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    public final ToBarcodeTypingNavDirection copy(PaymentFlowType paymentFlowType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(paymentFlowType, "");
        ToBarcodeTypingNavDirection toBarcodeTypingNavDirection = new ToBarcodeTypingNavDirection(paymentFlowType);
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return toBarcodeTypingNavDirection;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PaymentFlowType component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        PaymentFlowType paymentFlowType = this.paymentFlowType;
        int i5 = i2 + 111;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 28 / 0;
        }
        return paymentFlowType;
    }

    public static /* synthetic */ ToBarcodeTypingNavDirection copy$default(ToBarcodeTypingNavDirection toBarcodeTypingNavDirection, PaymentFlowType paymentFlowType, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 99;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i & 1;
        if (i3 % 2 != 0 ? i5 != 0 : i5 != 0) {
            int i6 = i4 + 89;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            paymentFlowType = toBarcodeTypingNavDirection.paymentFlowType;
        }
        ToBarcodeTypingNavDirection toBarcodeTypingNavDirectionCopy = toBarcodeTypingNavDirection.copy(paymentFlowType);
        int i8 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return toBarcodeTypingNavDirectionCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
