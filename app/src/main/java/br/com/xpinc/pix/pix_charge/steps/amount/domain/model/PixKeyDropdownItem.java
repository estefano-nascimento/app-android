package br.com.xpinc.pix.pix_charge.steps.amount.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\bJ$\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/steps/amount/domain/model/PixKeyDropdownItem;", "", "", "value", "realValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_charge/steps/amount/domain/model/PixKeyDropdownItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/lang/String;", "getValue", "getRealValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixKeyDropdownItem {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String realValue;
    private final String value;

    public PixKeyDropdownItem(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.value = str;
        this.realValue = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (this.value.hashCode() % 93) % this.realValue.hashCode() : (this.value.hashCode() * 31) + this.realValue.hashCode();
        int i3 = IsEnabledMessageCompanion + 49;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.value;
        int i4 = i3 + 63;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getRealValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.realValue;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i2 + 65;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (other instanceof PixKeyDropdownItem) {
            PixKeyDropdownItem pixKeyDropdownItem = (PixKeyDropdownItem) other;
            if ((!Intrinsics.areEqual(this.value, pixKeyDropdownItem.value)) || !Intrinsics.areEqual(this.realValue, pixKeyDropdownItem.realValue)) {
                return false;
            }
            int i8 = ColorUtils + 103;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return true;
        }
        int i10 = i4 + 105;
        int i11 = i10 % 128;
        IsEnabledMessageCompanion = i11;
        boolean z = i10 % 2 == 0;
        int i12 = i11 + 75;
        ColorUtils = i12 % 128;
        if (i12 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final PixKeyDropdownItem copy(String value, String realValue) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(value, "");
        Intrinsics.checkNotNullParameter(realValue, "");
        PixKeyDropdownItem pixKeyDropdownItem = new PixKeyDropdownItem(value, realValue);
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixKeyDropdownItem;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.realValue;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 1;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ PixKeyDropdownItem copy$default(PixKeyDropdownItem pixKeyDropdownItem, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 111;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            int i5 = i3 + 75;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                String str3 = pixKeyDropdownItem.value;
                throw null;
            }
            str = pixKeyDropdownItem.value;
        }
        if ((i & 2) != 0) {
            int i6 = IsEnabledMessageCompanion + 47;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                str2 = pixKeyDropdownItem.realValue;
                int i7 = 87 / 0;
            } else {
                str2 = pixKeyDropdownItem.realValue;
            }
        }
        return pixKeyDropdownItem.copy(str, str2);
    }
}
