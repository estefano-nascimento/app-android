package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixWithdrawCityResponse;", "", "", "id", "", "name", "<init>", "(ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/PixWithdrawCityResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixWithdrawCityResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final int id;
    private final String name;

    public PixWithdrawCityResponse(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.id = i;
        this.name = str;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.name;
        StringBuilder sb = new StringBuilder("PixWithdrawCityResponse(id=");
        sb.append(i2);
        sb.append(", name=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 21;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.id * 31) + this.name.hashCode();
        int i4 = IsEnabledMessage + 45;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 61;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getId() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 109;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.id;
            int i5 = 37 / 0;
        } else {
            i = this.id;
        }
        int i6 = i3 + 113;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixWithdrawCityResponse)) {
            return false;
        }
        PixWithdrawCityResponse pixWithdrawCityResponse = (PixWithdrawCityResponse) other;
        if (this.id != pixWithdrawCityResponse.id) {
            int i4 = i2 + 55;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.name, pixWithdrawCityResponse.name)) {
            return true;
        }
        int i6 = IsEnabledMessage + 41;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final PixWithdrawCityResponse copy(int id, String name) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        PixWithdrawCityResponse pixWithdrawCityResponse = new PixWithdrawCityResponse(id, name);
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawCityResponse;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.name;
        int i4 = i3 + 119;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.id;
        int i5 = i3 + 71;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public static /* synthetic */ PixWithdrawCityResponse copy$default(PixWithdrawCityResponse pixWithdrawCityResponse, int i, String str, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = ColorUtils + 119;
            int i5 = i4 % 128;
            IsEnabledMessage = i5;
            int i6 = i4 % 2;
            i = pixWithdrawCityResponse.id;
            int i7 = i5 + 27;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i2 & 2) != 0) {
            int i9 = ColorUtils + 51;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            str = pixWithdrawCityResponse.name;
        }
        return pixWithdrawCityResponse.copy(i, str);
    }
}
