package br.com.xpinc.pix.pix_service.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\f"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixTransactionDetailResponse;", "", "", "Lbr/com/xpinc/pix/pix_service/model/PixKeyValueResponse;", "data", "", "canReturn", "<init>", "(Ljava/util/List;Z)V", "component1", "()Ljava/util/List;", "component2", "()Z", "copy", "(Ljava/util/List;Z)Lbr/com/xpinc/pix/pix_service/model/PixTransactionDetailResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getData", "Z", "getCanReturn"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixTransactionDetailResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final boolean canReturn;
    private final List<PixKeyValueResponse> data;

    public PixTransactionDetailResponse(List<PixKeyValueResponse> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "");
        this.data = list;
        this.canReturn = z;
    }

    public final String toString() {
        int i = 2 % 2;
        List<PixKeyValueResponse> list = this.data;
        boolean z = this.canReturn;
        StringBuilder sb = new StringBuilder("PixTransactionDetailResponse(data=");
        sb.append(list);
        sb.append(", canReturn=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.data.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.canReturn);
        int i4 = ColorUtils + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<PixKeyValueResponse> getData() {
        List<PixKeyValueResponse> list;
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            list = this.data;
            int i4 = 95 / 0;
        } else {
            list = this.data;
        }
        int i5 = i3 + 19;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean getCanReturn() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        boolean z = this.canReturn;
        int i4 = i2 + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixTransactionDetailResponse)) {
            int i5 = i2 + 13;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        PixTransactionDetailResponse pixTransactionDetailResponse = (PixTransactionDetailResponse) other;
        if (!Intrinsics.areEqual(this.data, pixTransactionDetailResponse.data)) {
            return false;
        }
        if (this.canReturn == pixTransactionDetailResponse.canReturn) {
            return true;
        }
        int i7 = ColorUtils + 15;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final PixTransactionDetailResponse copy(List<PixKeyValueResponse> data, boolean canReturn) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(data, "");
        PixTransactionDetailResponse pixTransactionDetailResponse = new PixTransactionDetailResponse(data, canReturn);
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pixTransactionDetailResponse;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.canReturn;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<PixKeyValueResponse> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<PixKeyValueResponse> list = this.data;
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PixTransactionDetailResponse copy$default(PixTransactionDetailResponse pixTransactionDetailResponse, List list, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 111;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            list = pixTransactionDetailResponse.data;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 45;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            z = pixTransactionDetailResponse.canReturn;
            int i7 = i4 + 27;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        }
        return pixTransactionDetailResponse.copy(list, z);
    }
}
