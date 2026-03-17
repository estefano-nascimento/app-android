package br.com.xpinc.finance.navigations.model.payment.vehiculardebits;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/payment/vehiculardebits/VehicleRefusedNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "", "id", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/payment/vehiculardebits/VehicleRefusedNavDirection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VehicleRefusedNavDirection implements NavDirection {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String id;

    public VehicleRefusedNavDirection(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.id = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        StringBuilder sb = new StringBuilder("VehicleRefusedNavDirection(id=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 == 0) {
            return str.hashCode();
        }
        str.hashCode();
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 == 0) {
            int i4 = 87 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof VehicleRefusedNavDirection)) {
            int i5 = i2 + 53;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.id, ((VehicleRefusedNavDirection) other).id)) {
            int i7 = IsEnabledMessageCompanion + 57;
            int i8 = i7 % 128;
            ColorUtils = i8;
            z = i7 % 2 != 0;
            int i9 = i8 + 33;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
        }
        return z;
    }

    public final VehicleRefusedNavDirection copy(String id) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        VehicleRefusedNavDirection vehicleRefusedNavDirection = new VehicleRefusedNavDirection(id);
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return vehicleRefusedNavDirection;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ VehicleRefusedNavDirection copy$default(VehicleRefusedNavDirection vehicleRefusedNavDirection, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 9;
        ColorUtils = i3 % 128;
        int i4 = i & 1;
        if (i3 % 2 == 0 ? i4 != 0 : i4 != 0) {
            str = vehicleRefusedNavDirection.id;
        }
        VehicleRefusedNavDirection vehicleRefusedNavDirectionCopy = vehicleRefusedNavDirection.copy(str);
        int i5 = IsEnabledMessageCompanion + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return vehicleRefusedNavDirectionCopy;
        }
        throw null;
    }
}
