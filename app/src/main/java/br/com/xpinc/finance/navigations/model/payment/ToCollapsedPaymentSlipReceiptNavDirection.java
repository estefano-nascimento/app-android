package br.com.xpinc.finance.navigations.model.payment;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/payment/ToCollapsedPaymentSlipReceiptNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "", "guid", "barcodeNumber", "Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;", "flow", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;)Lbr/com/xpinc/finance/navigations/model/payment/ToCollapsedPaymentSlipReceiptNavDirection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getGuid", "getBarcodeNumber", "Lbr/com/xpinc/finance/navigations/model/payment/PaymentFlowType;", "getFlow"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToCollapsedPaymentSlipReceiptNavDirection implements NavDirection {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String barcodeNumber;
    private final PaymentFlowType flow;
    private final String guid;

    public ToCollapsedPaymentSlipReceiptNavDirection(String str, String str2, PaymentFlowType paymentFlowType) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(paymentFlowType, "");
        this.guid = str;
        this.barcodeNumber = str2;
        this.flow = paymentFlowType;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.guid;
        String str2 = this.barcodeNumber;
        PaymentFlowType paymentFlowType = this.flow;
        StringBuilder sb = new StringBuilder("ToCollapsedPaymentSlipReceiptNavDirection(guid=");
        sb.append(str);
        sb.append(", barcodeNumber=");
        sb.append(str2);
        sb.append(", flow=");
        sb.append(paymentFlowType);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 95 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.guid.hashCode() * 31) + this.barcodeNumber.hashCode()) * 31) + this.flow.hashCode();
        int i4 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 79 / 0;
        }
        return iHashCode;
    }

    public final String getGuid() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.guid;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PaymentFlowType getFlow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        PaymentFlowType paymentFlowType = this.flow;
        int i5 = i3 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 53 / 0;
        }
        return paymentFlowType;
    }

    public final String getBarcodeNumber() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.barcodeNumber;
        int i5 = i3 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof ToCollapsedPaymentSlipReceiptNavDirection)) {
            int i3 = IsEnabledMessageCompanion + 125;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            boolean z = !(i3 % 2 != 0);
            int i5 = i4 + 33;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }
        ToCollapsedPaymentSlipReceiptNavDirection toCollapsedPaymentSlipReceiptNavDirection = (ToCollapsedPaymentSlipReceiptNavDirection) other;
        if (!Intrinsics.areEqual(this.guid, toCollapsedPaymentSlipReceiptNavDirection.guid)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.barcodeNumber, toCollapsedPaymentSlipReceiptNavDirection.barcodeNumber)) {
            int i7 = IsEnabledMessageCompanion + 113;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.flow == toCollapsedPaymentSlipReceiptNavDirection.flow) {
            return true;
        }
        int i9 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i9 % 128;
        if (i9 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ToCollapsedPaymentSlipReceiptNavDirection copy(String guid, String barcodeNumber, PaymentFlowType flow) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(guid, "");
        Intrinsics.checkNotNullParameter(barcodeNumber, "");
        Intrinsics.checkNotNullParameter(flow, "");
        ToCollapsedPaymentSlipReceiptNavDirection toCollapsedPaymentSlipReceiptNavDirection = new ToCollapsedPaymentSlipReceiptNavDirection(guid, barcodeNumber, flow);
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return toCollapsedPaymentSlipReceiptNavDirection;
    }

    public final PaymentFlowType component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        PaymentFlowType paymentFlowType = this.flow;
        int i4 = i2 + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return paymentFlowType;
        }
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.barcodeNumber;
            int i4 = 6 / 0;
        } else {
            str = this.barcodeNumber;
        }
        int i5 = i3 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.guid;
        if (i3 == 0) {
            int i4 = 49 / 0;
        }
        return str;
    }

    public static /* synthetic */ ToCollapsedPaymentSlipReceiptNavDirection copy$default(ToCollapsedPaymentSlipReceiptNavDirection toCollapsedPaymentSlipReceiptNavDirection, String str, String str2, PaymentFlowType paymentFlowType, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = toCollapsedPaymentSlipReceiptNavDirection.guid;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 47;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                String str3 = toCollapsedPaymentSlipReceiptNavDirection.barcodeNumber;
                throw null;
            }
            str2 = toCollapsedPaymentSlipReceiptNavDirection.barcodeNumber;
        }
        if ((i & 4) != 0) {
            paymentFlowType = toCollapsedPaymentSlipReceiptNavDirection.flow;
            int i4 = IsEnabledMessageCompanion + 55;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        return toCollapsedPaymentSlipReceiptNavDirection.copy(str, str2, paymentFlowType);
    }
}
