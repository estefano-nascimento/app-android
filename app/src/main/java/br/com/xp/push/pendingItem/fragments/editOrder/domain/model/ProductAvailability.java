package br.com.xp.push.pendingItem.fragments.editOrder.domain.model;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J<\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\fJ\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u0005\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001e\u0010\u0010"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/model/ProductAvailability;", "", "", "id", "", "isEnabled", "", "deeplink", "featureFlagKey", "<init>", "(IZLjava/lang/String;Ljava/lang/String;)V", "component1", "()I", "component2", "()Z", "component3", "()Ljava/lang/String;", "component4", "copy", "(IZLjava/lang/String;Ljava/lang/String;)Lbr/com/xp/push/pendingItem/fragments/editOrder/domain/model/ProductAvailability;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Z", "Ljava/lang/String;", "getDeeplink", "getFeatureFlagKey"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ProductAvailability {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String deeplink;
    private final String featureFlagKey;
    private final int id;
    private final boolean isEnabled;

    public ProductAvailability(int i, boolean z, String str, String str2) {
        this.id = i;
        this.isEnabled = z;
        this.deeplink = str;
        this.featureFlagKey = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ProductAvailability(int i, boolean z, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtils + 9;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            z = false;
        }
        Object obj = null;
        if ((i2 & 4) != 0) {
            int i6 = 2 % 2;
            str = null;
        }
        if ((i2 & 8) != 0) {
            int i7 = IsEnabledMessageCompanion + 77;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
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
        StringBuilder sb = new StringBuilder("ProductAvailability(id=");
        sb.append(i2);
        sb.append(", isEnabled=");
        sb.append(z);
        sb.append(", deeplink=");
        sb.append(str);
        sb.append(", featureFlagKey=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 91;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final boolean isEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isEnabled;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = this.id;
        int iM = ResponseStatus$$ExternalSyntheticBackport0.m(this.isEnabled);
        String str = this.deeplink;
        int iHashCode2 = 0;
        if (str == null) {
            int i3 = ColorUtils + 13;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.featureFlagKey;
        if (str2 != null) {
            int i5 = ColorUtils + 27;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode2 = str2.hashCode();
        }
        return (((((i2 * 31) + iM) * 31) + iHashCode) * 31) + iHashCode2;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.id;
        int i6 = i2 + 69;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final String getFeatureFlagKey() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.featureFlagKey;
        int i4 = i3 + 97;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getDeeplink() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.deeplink;
        int i5 = i3 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 29;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ProductAvailability)) {
            int i4 = ColorUtils + 123;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        ProductAvailability productAvailability = (ProductAvailability) other;
        if (this.id != productAvailability.id) {
            int i6 = ColorUtils + 59;
            IsEnabledMessageCompanion = i6 % 128;
            return i6 % 2 != 0;
        }
        if (this.isEnabled != productAvailability.isEnabled) {
            int i7 = IsEnabledMessageCompanion + 45;
            ColorUtils = i7 % 128;
            return i7 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.deeplink, productAvailability.deeplink)) {
            int i8 = ColorUtils + 93;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.featureFlagKey, productAvailability.featureFlagKey)) {
            return true;
        }
        int i10 = ColorUtils + 27;
        IsEnabledMessageCompanion = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final ProductAvailability copy(int id, boolean isEnabled, String deeplink, String featureFlagKey) {
        int i = 2 % 2;
        ProductAvailability productAvailability = new ProductAvailability(id, isEnabled, deeplink, featureFlagKey);
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return productAvailability;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.featureFlagKey;
        int i4 = i2 + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.deeplink;
        int i4 = i3 + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isEnabled;
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        return z;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.id;
        int i5 = i3 + 57;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ProductAvailability copy$default(ProductAvailability productAvailability, int i, boolean z, String str, String str2, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessageCompanion;
        int i5 = i4 + 55;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        if ((i2 & 1) != 0) {
            int i7 = i4 + 107;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            i = productAvailability.id;
            if (i8 == 0) {
                int i9 = 39 / 0;
            }
        }
        if ((i2 & 2) != 0) {
            z = productAvailability.isEnabled;
        }
        if ((i2 & 4) != 0) {
            str = productAvailability.deeplink;
        }
        if ((i2 & 8) != 0) {
            str2 = productAvailability.featureFlagKey;
            int i10 = ColorUtils + 109;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 2 / 4;
            }
        }
        return productAvailability.copy(i, z, str, str2);
    }
}
