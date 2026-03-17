package br.com.xpinc.finance.navigations.model.payment.vehiculardebits;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/payment/vehiculardebits/VehicleDebitsNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "", "vehicleId", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/payment/vehiculardebits/VehicleDebitsNavDirection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getVehicleId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VehicleDebitsNavDirection implements NavDirection {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String vehicleId;

    public VehicleDebitsNavDirection(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.vehicleId = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.vehicleId;
        StringBuilder sb = new StringBuilder("VehicleDebitsNavDirection(vehicleId=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.vehicleId.hashCode();
        if (i3 == 0) {
            int i4 = 32 / 0;
        }
        return iHashCode;
    }

    public final String getVehicleId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.vehicleId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleDebitsNavDirection)) {
            int i5 = i3 + 123;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.vehicleId, ((VehicleDebitsNavDirection) other).vehicleId)) {
            int i7 = ColorUtils + 39;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return true;
        }
        int i9 = IsEnabledMessageCompanion + 39;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final VehicleDebitsNavDirection copy(String vehicleId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(vehicleId, "");
        VehicleDebitsNavDirection vehicleDebitsNavDirection = new VehicleDebitsNavDirection(vehicleId);
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return vehicleDebitsNavDirection;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.vehicleId;
        int i5 = i3 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ VehicleDebitsNavDirection copy$default(VehicleDebitsNavDirection vehicleDebitsNavDirection, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 37;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            str = vehicleDebitsNavDirection.vehicleId;
            int i5 = i4 + 61;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        return vehicleDebitsNavDirection.copy(str);
    }
}
