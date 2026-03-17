package br.com.xp.productoperations.common.model;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J<\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\fJ\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u0005\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001e\u0010\u0010"}, d2 = {"Lbr/com/xp/productoperations/common/model/CheckoutProductAvailability;", "", "", "id", "", "isEnabled", "", "deeplink", "featureFlagKey", "<init>", "(IZLjava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "()Z", "component3", "()Ljava/lang/String;", "component4", "copy", "(IZLjava/lang/String;Ljava/lang/String;)Lbr/com/xp/productoperations/common/model/CheckoutProductAvailability;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Z", "Ljava/lang/String;", "getDeeplink", "getFeatureFlagKey"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CheckoutProductAvailability {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String deeplink;
    private final String featureFlagKey;
    private final int id;
    private final boolean isEnabled;

    public CheckoutProductAvailability(int i, boolean z, String str, String str2) {
        this.id = i;
        this.isEnabled = z;
        this.deeplink = str;
        this.featureFlagKey = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CheckoutProductAvailability(int i, boolean z, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = FlutterError + 117;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 2 % 2;
            }
            z = false;
        }
        if ((i2 & 4) != 0) {
            int i5 = ColorUtils + 61;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 33 / 0;
            }
            int i7 = 2 % 2;
            str = null;
        }
        if ((i2 & 8) != 0) {
            int i8 = FlutterError + 121;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            str2 = null;
        }
        this(i, z, str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        boolean z = this.isEnabled;
        String str = this.deeplink;
        String str2 = this.featureFlagKey;
        StringBuilder sb = new StringBuilder("CheckoutProductAvailability(id=");
        sb.append(i2);
        sb.append(", isEnabled=");
        sb.append(z);
        sb.append(", deeplink=");
        sb.append(str);
        sb.append(", featureFlagKey=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final boolean isEnabled() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.isEnabled;
        int i4 = i3 + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final int hashCode() {
        int i;
        int iM;
        String str;
        int iHashCode;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 33;
        FlutterError = i3 % 128;
        int iHashCode2 = 0;
        if (i3 % 2 == 0) {
            i = this.id;
            iM = ResponseStatus$$ExternalSyntheticBackport0.m(this.isEnabled);
            str = this.deeplink;
            iHashCode = 1;
            if (str != null) {
                iHashCode2 = 1;
                iHashCode = iHashCode2;
                iHashCode2 = str.hashCode();
            }
        } else {
            i = this.id;
            iM = ResponseStatus$$ExternalSyntheticBackport0.m(this.isEnabled);
            str = this.deeplink;
            if (str == null) {
                iHashCode = 0;
            } else {
                iHashCode = iHashCode2;
                iHashCode2 = str.hashCode();
            }
        }
        String str2 = this.featureFlagKey;
        if (str2 != null) {
            iHashCode = str2.hashCode();
            int i4 = FlutterError + 93;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = (((((i * 31) + iM) * 31) + iHashCode2) * 31) + iHashCode;
        int i7 = FlutterError + 67;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return i6;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.id;
        int i6 = i3 + 113;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final String getFeatureFlagKey() {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.featureFlagKey;
        int i5 = i3 + 1;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getDeeplink() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.deeplink;
        int i5 = i2 + 89;
        ColorUtils = i5 % 128;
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
            return true;
        }
        if (!(other instanceof CheckoutProductAvailability)) {
            return false;
        }
        CheckoutProductAvailability checkoutProductAvailability = (CheckoutProductAvailability) other;
        if (this.id != checkoutProductAvailability.id) {
            return false;
        }
        if (this.isEnabled == checkoutProductAvailability.isEnabled) {
            if (Intrinsics.areEqual(this.deeplink, checkoutProductAvailability.deeplink)) {
                return Intrinsics.areEqual(this.featureFlagKey, checkoutProductAvailability.featureFlagKey);
            }
            int i2 = ColorUtils + 51;
            FlutterError = i2 % 128;
            return i2 % 2 == 0;
        }
        int i3 = FlutterError;
        int i4 = i3 + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 57;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 76 / 0;
        }
        return false;
    }

    public final CheckoutProductAvailability copy(int id, boolean isEnabled, String deeplink, String featureFlagKey) {
        int i = 2 % 2;
        CheckoutProductAvailability checkoutProductAvailability = new CheckoutProductAvailability(id, isEnabled, deeplink, featureFlagKey);
        int i2 = ColorUtils + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return checkoutProductAvailability;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.featureFlagKey;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.deeplink;
        int i4 = i2 + 45;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isEnabled;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int component1() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.id;
            int i5 = 65 / 0;
        } else {
            i = this.id;
        }
        int i6 = i3 + 121;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 33 / 0;
        }
        return i;
    }

    public static /* synthetic */ CheckoutProductAvailability copy$default(CheckoutProductAvailability checkoutProductAvailability, int i, boolean z, String str, String str2, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            i = checkoutProductAvailability.id;
        }
        if ((i2 & 2) != 0) {
            int i4 = FlutterError;
            int i5 = i4 + 125;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            boolean z2 = checkoutProductAvailability.isEnabled;
            int i7 = i4 + 97;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            z = z2;
        }
        if ((i2 & 4) != 0) {
            str = checkoutProductAvailability.deeplink;
        }
        if ((i2 & 8) != 0) {
            int i9 = FlutterError + 17;
            ColorUtils = i9 % 128;
            if (i9 % 2 != 0) {
                String str3 = checkoutProductAvailability.featureFlagKey;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = checkoutProductAvailability.featureFlagKey;
        }
        return checkoutProductAvailability.copy(i, z, str, str2);
    }
}
