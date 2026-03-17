package br.com.xpinc.finance.navigations.model.payment.vehiculardebits;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0005\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/payment/vehiculardebits/RegisterVehicleSuccessNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "", "vehicleId", "", "isVehiclesListEmpty", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lbr/com/xpinc/finance/navigations/model/payment/vehiculardebits/RegisterVehicleSuccessNavDirection;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getVehicleId", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RegisterVehicleSuccessNavDirection implements NavDirection {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final boolean isVehiclesListEmpty;
    private final String vehicleId;

    public RegisterVehicleSuccessNavDirection(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.vehicleId = str;
        this.isVehiclesListEmpty = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.vehicleId;
        boolean z = this.isVehiclesListEmpty;
        StringBuilder sb = new StringBuilder("RegisterVehicleSuccessNavDirection(vehicleId=");
        sb.append(str);
        sb.append(", isVehiclesListEmpty=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final boolean isVehiclesListEmpty() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isVehiclesListEmpty;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.vehicleId.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.isVehiclesListEmpty);
        int i4 = FlutterError + 75;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getVehicleId() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.vehicleId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 51;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof RegisterVehicleSuccessNavDirection)) {
            int i3 = FlutterError + 117;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        RegisterVehicleSuccessNavDirection registerVehicleSuccessNavDirection = (RegisterVehicleSuccessNavDirection) other;
        if (!Intrinsics.areEqual(this.vehicleId, registerVehicleSuccessNavDirection.vehicleId)) {
            return false;
        }
        if (this.isVehiclesListEmpty == registerVehicleSuccessNavDirection.isVehiclesListEmpty) {
            return true;
        }
        int i5 = IsEnabledMessageCompanion + 63;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final RegisterVehicleSuccessNavDirection copy(String vehicleId, boolean isVehiclesListEmpty) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(vehicleId, "");
        RegisterVehicleSuccessNavDirection registerVehicleSuccessNavDirection = new RegisterVehicleSuccessNavDirection(vehicleId, isVehiclesListEmpty);
        int i2 = IsEnabledMessageCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return registerVehicleSuccessNavDirection;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isVehiclesListEmpty;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.vehicleId;
        int i5 = i3 + 11;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ RegisterVehicleSuccessNavDirection copy$default(RegisterVehicleSuccessNavDirection registerVehicleSuccessNavDirection, String str, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 29;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                String str2 = registerVehicleSuccessNavDirection.vehicleId;
                throw null;
            }
            str = registerVehicleSuccessNavDirection.vehicleId;
        }
        if ((i & 2) != 0) {
            z = registerVehicleSuccessNavDirection.isVehiclesListEmpty;
            int i4 = IsEnabledMessageCompanion + 25;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        RegisterVehicleSuccessNavDirection registerVehicleSuccessNavDirectionCopy = registerVehicleSuccessNavDirection.copy(str, z);
        int i6 = FlutterError + 5;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return registerVehicleSuccessNavDirectionCopy;
    }
}
