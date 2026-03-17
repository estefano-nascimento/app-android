package br.com.xpinc.finance.navigations.deeplinks.payments;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/payments/ToRegisterNewVehicleNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Z", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToRegisterNewVehicleNavDirection implements NavDirection {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("ToRegisterNewVehicleNavDirection(IsEnabledMessage=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
            obj.hashCode();
            throw null;
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        int i3 = FlutterError + 15;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return iM;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 51;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if (this == p0) {
            int i6 = i4 + 33;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (p0 instanceof ToRegisterNewVehicleNavDirection) {
            return this.IsEnabledMessage == ((ToRegisterNewVehicleNavDirection) p0).IsEnabledMessage;
        }
        int i8 = i2 + 15;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        int i10 = i2 + 85;
        FlutterError = i10 % 128;
        if (i10 % 2 == 0) {
            int i11 = 37 / 0;
        }
        return false;
    }
}
