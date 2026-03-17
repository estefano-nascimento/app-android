package br.com.xpinc.finance.service.core.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u0006\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/service/core/model/PaginationResponse;", "", "", "currentPage", "totalPage", "", "isLastPage", "<init>", "(IIZ)V", "component1", "()I", "component2", "component3", "()Z", "copy", "(IIZ)Lbr/com/xpinc/finance/service/core/model/PaginationResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getCurrentPage", "getTotalPage", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PaginationResponse {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final int currentPage;
    private final boolean isLastPage;
    private final int totalPage;

    public PaginationResponse(int i, int i2, boolean z) {
        this.currentPage = i;
        this.totalPage = i2;
        this.isLastPage = z;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.currentPage;
        int i3 = this.totalPage;
        boolean z = this.isLastPage;
        StringBuilder sb = new StringBuilder("PaginationResponse(currentPage=");
        sb.append(i2);
        sb.append(", totalPage=");
        sb.append(i3);
        sb.append(", isLastPage=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i4 = ColorUtilsCompanion + 111;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final boolean isLastPage() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isLastPage;
        if (i3 != 0) {
            int i4 = 58 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((this.currentPage * 31) + this.totalPage) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isLastPage);
        int i4 = FlutterError + 37;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 82 / 0;
        }
        return iM;
    }

    public final int getTotalPage() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.totalPage;
        int i6 = i3 + 99;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getCurrentPage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.currentPage;
        int i5 = i2 + 9;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 54 / 0;
        }
        return i4;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 15;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PaginationResponse)) {
            int i4 = FlutterError + 73;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        PaginationResponse paginationResponse = (PaginationResponse) other;
        if (this.currentPage != paginationResponse.currentPage || this.totalPage != paginationResponse.totalPage) {
            return false;
        }
        if (this.isLastPage == paginationResponse.isLastPage) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 57;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final PaginationResponse copy(int currentPage, int totalPage, boolean isLastPage) {
        int i = 2 % 2;
        PaginationResponse paginationResponse = new PaginationResponse(currentPage, totalPage, isLastPage);
        int i2 = ColorUtilsCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return paginationResponse;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isLastPage;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        return z;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.totalPage;
        if (i3 != 0) {
            int i5 = 94 / 0;
        }
        return i4;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.currentPage;
        int i6 = i2 + 89;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static /* synthetic */ PaginationResponse copy$default(PaginationResponse paginationResponse, int i, int i2, boolean z, int i3, Object obj) {
        int i4 = 2 % 2;
        Object obj2 = null;
        if ((i3 & 1) != 0) {
            int i5 = FlutterError + 101;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = paginationResponse.currentPage;
                obj2.hashCode();
                throw null;
            }
            i = paginationResponse.currentPage;
        }
        if ((i3 & 2) != 0) {
            i2 = paginationResponse.totalPage;
        }
        if ((i3 & 4) != 0) {
            int i7 = ColorUtilsCompanion + 23;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                boolean z2 = paginationResponse.isLastPage;
                throw null;
            }
            z = paginationResponse.isLastPage;
        }
        return paginationResponse.copy(i, i2, z);
    }
}
