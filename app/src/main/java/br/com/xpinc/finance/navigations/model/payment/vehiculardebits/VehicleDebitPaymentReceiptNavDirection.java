package br.com.xpinc.finance.navigations.model.payment.vehiculardebits;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/payment/vehiculardebits/VehicleDebitPaymentReceiptNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "", "vehicleId", "", "paymentIds", "Lbr/com/xpinc/finance/navigations/model/payment/vehiculardebits/VehicleDebitPaymentFlow;", "flow", "<init>", "(Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/finance/navigations/model/payment/vehiculardebits/VehicleDebitPaymentFlow;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "component3", "()Lbr/com/xpinc/finance/navigations/model/payment/vehiculardebits/VehicleDebitPaymentFlow;", "copy", "(Ljava/lang/String;Ljava/util/List;Lbr/com/xpinc/finance/navigations/model/payment/vehiculardebits/VehicleDebitPaymentFlow;)Lbr/com/xpinc/finance/navigations/model/payment/vehiculardebits/VehicleDebitPaymentReceiptNavDirection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getVehicleId", "Ljava/util/List;", "getPaymentIds", "Lbr/com/xpinc/finance/navigations/model/payment/vehiculardebits/VehicleDebitPaymentFlow;", "getFlow"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VehicleDebitPaymentReceiptNavDirection implements NavDirection {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final VehicleDebitPaymentFlow flow;
    private final List<String> paymentIds;
    private final String vehicleId;

    public VehicleDebitPaymentReceiptNavDirection(String str, List<String> list, VehicleDebitPaymentFlow vehicleDebitPaymentFlow) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(vehicleDebitPaymentFlow, "");
        this.vehicleId = str;
        this.paymentIds = list;
        this.flow = vehicleDebitPaymentFlow;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.vehicleId;
        List<String> list = this.paymentIds;
        VehicleDebitPaymentFlow vehicleDebitPaymentFlow = this.flow;
        StringBuilder sb = new StringBuilder("VehicleDebitPaymentReceiptNavDirection(vehicleId=");
        sb.append(str);
        sb.append(", paymentIds=");
        sb.append(list);
        sb.append(", flow=");
        sb.append(vehicleDebitPaymentFlow);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 38 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.vehicleId.hashCode() * 31) + this.paymentIds.hashCode()) * 31) + this.flow.hashCode();
        int i4 = ColorUtilsCompanion + 63;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 56 / 0;
        }
        return iHashCode;
    }

    public final String getVehicleId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.vehicleId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<String> getPaymentIds() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.paymentIds;
        }
        throw null;
    }

    public final VehicleDebitPaymentFlow getFlow() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        VehicleDebitPaymentFlow vehicleDebitPaymentFlow = this.flow;
        int i5 = i3 + 55;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return vehicleDebitPaymentFlow;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 57;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof VehicleDebitPaymentReceiptNavDirection)) {
            return false;
        }
        VehicleDebitPaymentReceiptNavDirection vehicleDebitPaymentReceiptNavDirection = (VehicleDebitPaymentReceiptNavDirection) other;
        if (!Intrinsics.areEqual(this.vehicleId, vehicleDebitPaymentReceiptNavDirection.vehicleId)) {
            int i6 = ColorUtils + 37;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.paymentIds, vehicleDebitPaymentReceiptNavDirection.paymentIds)) {
            return this.flow == vehicleDebitPaymentReceiptNavDirection.flow;
        }
        int i8 = ColorUtilsCompanion + 71;
        ColorUtils = i8 % 128;
        return i8 % 2 != 0;
    }

    public final VehicleDebitPaymentReceiptNavDirection copy(String vehicleId, List<String> paymentIds, VehicleDebitPaymentFlow flow) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(vehicleId, "");
        Intrinsics.checkNotNullParameter(paymentIds, "");
        Intrinsics.checkNotNullParameter(flow, "");
        VehicleDebitPaymentReceiptNavDirection vehicleDebitPaymentReceiptNavDirection = new VehicleDebitPaymentReceiptNavDirection(vehicleId, paymentIds, flow);
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return vehicleDebitPaymentReceiptNavDirection;
    }

    public final VehicleDebitPaymentFlow component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        VehicleDebitPaymentFlow vehicleDebitPaymentFlow = this.flow;
        int i5 = i2 + 23;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return vehicleDebitPaymentFlow;
        }
        throw null;
    }

    public final List<String> component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<String> list = this.paymentIds;
        int i4 = i2 + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.vehicleId;
        int i4 = i3 + 67;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VehicleDebitPaymentReceiptNavDirection copy$default(VehicleDebitPaymentReceiptNavDirection vehicleDebitPaymentReceiptNavDirection, String str, List list, VehicleDebitPaymentFlow vehicleDebitPaymentFlow, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 51;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            int i5 = i4 + 79;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str = vehicleDebitPaymentReceiptNavDirection.vehicleId;
        }
        if ((i & 2) != 0) {
            list = vehicleDebitPaymentReceiptNavDirection.paymentIds;
        }
        if ((i & 4) != 0) {
            vehicleDebitPaymentFlow = vehicleDebitPaymentReceiptNavDirection.flow;
        }
        return vehicleDebitPaymentReceiptNavDirection.copy(str, list, vehicleDebitPaymentFlow);
    }
}
