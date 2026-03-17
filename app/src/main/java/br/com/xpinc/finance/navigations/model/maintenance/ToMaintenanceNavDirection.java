package br.com.xpinc.finance.navigations.model.maintenance;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000bJ\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/maintenance/ToMaintenanceNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "", "illustrationRes", "headingRes", "descriptionRes", "", "screenView", "<init>", "(IIILjava/lang/String;)V", "component1", "()I", "component2", "component3", "component4", "()Ljava/lang/String;", "copy", "(IIILjava/lang/String;)Lbr/com/xpinc/finance/navigations/model/maintenance/ToMaintenanceNavDirection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getIllustrationRes", "getHeadingRes", "getDescriptionRes", "Ljava/lang/String;", "getScreenView"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToMaintenanceNavDirection implements NavDirection {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final int descriptionRes;
    private final int headingRes;
    private final int illustrationRes;
    private final String screenView;

    public ToMaintenanceNavDirection(int i, int i2, int i3, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.illustrationRes = i;
        this.headingRes = i2;
        this.descriptionRes = i3;
        this.screenView = str;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.illustrationRes;
        int i3 = this.headingRes;
        int i4 = this.descriptionRes;
        String str = this.screenView;
        StringBuilder sb = new StringBuilder("ToMaintenanceNavDirection(illustrationRes=");
        sb.append(i2);
        sb.append(", headingRes=");
        sb.append(i3);
        sb.append(", descriptionRes=");
        sb.append(i4);
        sb.append(", screenView=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i5 = ColorUtilsCompanion + 11;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((((this.illustrationRes % 63) + this.headingRes) >>> 32) << this.descriptionRes) - 23) * this.screenView.hashCode() : (((((this.illustrationRes * 31) + this.headingRes) * 31) + this.descriptionRes) * 31) + this.screenView.hashCode();
        int i3 = ColorUtilsCompanion + 123;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getScreenView() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.screenView;
        int i4 = i3 + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final int getIllustrationRes() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.illustrationRes;
        int i6 = i3 + 113;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final int getHeadingRes() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.headingRes;
        int i6 = i3 + 81;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getDescriptionRes() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.descriptionRes;
        int i6 = i3 + 25;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (other instanceof ToMaintenanceNavDirection) {
            ToMaintenanceNavDirection toMaintenanceNavDirection = (ToMaintenanceNavDirection) other;
            return this.illustrationRes == toMaintenanceNavDirection.illustrationRes && this.headingRes == toMaintenanceNavDirection.headingRes && this.descriptionRes == toMaintenanceNavDirection.descriptionRes && !(Intrinsics.areEqual(this.screenView, toMaintenanceNavDirection.screenView) ^ true);
        }
        int i5 = i3 + 5;
        int i6 = i5 % 128;
        ColorUtilsCompanion = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 47;
        FlutterError = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 80 / 0;
        }
        return false;
    }

    public final ToMaintenanceNavDirection copy(int illustrationRes, int headingRes, int descriptionRes, String screenView) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(screenView, "");
        ToMaintenanceNavDirection toMaintenanceNavDirection = new ToMaintenanceNavDirection(illustrationRes, headingRes, descriptionRes, screenView);
        int i2 = FlutterError + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return toMaintenanceNavDirection;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.screenView;
        int i5 = i3 + 35;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 119;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.descriptionRes;
        int i5 = i2 + 27;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.headingRes;
        int i5 = i2 + 91;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 33;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.illustrationRes;
        int i6 = i2 + 9;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ToMaintenanceNavDirection copy$default(ToMaintenanceNavDirection toMaintenanceNavDirection, int i, int i2, int i3, String str, int i4, Object obj) {
        int i5 = 2 % 2;
        int i6 = ColorUtilsCompanion + 105;
        int i7 = i6 % 128;
        FlutterError = i7;
        int i8 = i6 % 2;
        if ((i4 & 1) != 0) {
            i = toMaintenanceNavDirection.illustrationRes;
        }
        if ((i4 & 2) != 0) {
            i2 = toMaintenanceNavDirection.headingRes;
        }
        if ((i4 & 4) != 0) {
            int i9 = i7 + 1;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = toMaintenanceNavDirection.descriptionRes;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            i3 = toMaintenanceNavDirection.descriptionRes;
        }
        if ((i4 & 8) != 0) {
            int i11 = ColorUtilsCompanion + 83;
            int i12 = i11 % 128;
            FlutterError = i12;
            int i13 = i11 % 2;
            str = toMaintenanceNavDirection.screenView;
            int i14 = i12 + 11;
            ColorUtilsCompanion = i14 % 128;
            int i15 = i14 % 2;
        }
        return toMaintenanceNavDirection.copy(i, i2, i3, str);
    }
}
