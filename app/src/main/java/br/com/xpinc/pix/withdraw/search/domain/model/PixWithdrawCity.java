package br.com.xpinc.pix.withdraw.search.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pix/withdraw/search/domain/model/PixWithdrawCity;", "", "", "id", "", "name", "<init>", "(ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lbr/com/xpinc/pix/withdraw/search/domain/model/PixWithdrawCity;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixWithdrawCity {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final int id;
    private final String name;

    public PixWithdrawCity(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.id = i;
        this.name = str;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.name;
        StringBuilder sb = new StringBuilder("PixWithdrawCity(id=");
        sb.append(i2);
        sb.append(", name=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 57;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.id / 87) << this.name.hashCode() : (this.id * 31) + this.name.hashCode();
        int i3 = FlutterError + 47;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 53;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 21 / 0;
        }
        return str;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.id;
        if (i3 == 0) {
            int i5 = 91 / 0;
        }
        return i4;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixWithdrawCity)) {
            return false;
        }
        PixWithdrawCity pixWithdrawCity = (PixWithdrawCity) other;
        if (this.id == pixWithdrawCity.id) {
            if (Intrinsics.areEqual(this.name, pixWithdrawCity.name)) {
                return true;
            }
            int i5 = FlutterError + 31;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        int i7 = i3 + 123;
        int i8 = i7 % 128;
        IsEnabledMessage = i8;
        int i9 = i7 % 2;
        int i10 = i8 + 91;
        FlutterError = i10 % 128;
        if (i10 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final PixWithdrawCity copy(int id, String name) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        PixWithdrawCity pixWithdrawCity = new PixWithdrawCity(id, name);
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return pixWithdrawCity;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.name;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.id;
        int i6 = i2 + 61;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static /* synthetic */ PixWithdrawCity copy$default(PixWithdrawCity pixWithdrawCity, int i, String str, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = FlutterError + 55;
        int i5 = i4 % 128;
        IsEnabledMessage = i5;
        if (i4 % 2 == 0 && (i2 & 1) != 0) {
            int i6 = i5 + 35;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            i = pixWithdrawCity.id;
        }
        if ((i2 & 2) != 0) {
            int i8 = i5 + 117;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str = pixWithdrawCity.name;
        }
        return pixWithdrawCity.copy(i, str);
    }
}
