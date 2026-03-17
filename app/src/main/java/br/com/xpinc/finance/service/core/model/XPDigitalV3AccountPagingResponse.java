package br.com.xpinc.finance.service.core.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B=\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JV\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010 R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0007¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b\u0007\u0010\u0011R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b$\u0010\u000fR\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010\u0014R\u001c\u0010\u000b\u001a\u0004\u0018\u00018\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b(\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/service/core/model/XPDigitalV3AccountPagingResponse;", "T", "", "", "", "errorMessages", "", "isValid", "messages", "Lbr/com/xpinc/finance/service/core/model/PaginationResponse;", "pagination", "transactions", "<init>", "(Ljava/util/List;ZLjava/util/List;Lbr/com/xpinc/finance/service/core/model/PaginationResponse;Ljava/lang/Object;)V", "component1", "()Ljava/util/List;", "component2", "()Z", "component3", "component4", "()Lbr/com/xpinc/finance/service/core/model/PaginationResponse;", "component5", "()Ljava/lang/Object;", "copy", "(Ljava/util/List;ZLjava/util/List;Lbr/com/xpinc/finance/service/core/model/PaginationResponse;Ljava/lang/Object;)Lbr/com/xpinc/finance/service/core/model/XPDigitalV3AccountPagingResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getErrorMessages", "Z", "getMessages", "Lbr/com/xpinc/finance/service/core/model/PaginationResponse;", "getPagination", "Ljava/lang/Object;", "getTransactions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPDigitalV3AccountPagingResponse<T> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final List<String> errorMessages;
    private final boolean isValid;
    private final List<String> messages;
    private final PaginationResponse pagination;
    private final T transactions;

    public XPDigitalV3AccountPagingResponse(List<String> list, boolean z, List<String> list2, PaginationResponse paginationResponse, T t) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(paginationResponse, "");
        this.errorMessages = list;
        this.isValid = z;
        this.messages = list2;
        this.pagination = paginationResponse;
        this.transactions = t;
    }

    public final String toString() {
        int i = 2 % 2;
        List<String> list = this.errorMessages;
        boolean z = this.isValid;
        List<String> list2 = this.messages;
        PaginationResponse paginationResponse = this.pagination;
        T t = this.transactions;
        StringBuilder sb = new StringBuilder("XPDigitalV3AccountPagingResponse(errorMessages=");
        sb.append(list);
        sb.append(", isValid=");
        sb.append(z);
        sb.append(", messages=");
        sb.append(list2);
        sb.append(", pagination=");
        sb.append(paginationResponse);
        sb.append(", transactions=");
        sb.append(t);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final boolean isValid() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isValid;
        if (i3 == 0) {
            int i4 = 66 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.errorMessages.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isValid);
        int iHashCode3 = this.messages.hashCode();
        int iHashCode4 = this.pagination.hashCode();
        T t = this.transactions;
        if (t == null) {
            int i4 = FlutterError;
            int i5 = i4 + 45;
            ColorUtils = i5 % 128;
            iHashCode = i5 % 2 != 0 ? 1 : 0;
            int i6 = i4 + 9;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        } else {
            iHashCode = t.hashCode();
        }
        return (((((((iHashCode2 * 31) + iM) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode;
    }

    public final T getTransactions() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        T t = this.transactions;
        int i5 = i2 + 119;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 0 / 0;
        }
        return t;
    }

    public final PaginationResponse getPagination() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        PaginationResponse paginationResponse = this.pagination;
        int i5 = i3 + 57;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 31 / 0;
        }
        return paginationResponse;
    }

    public final List<String> getMessages() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<String> list = this.messages;
        int i4 = i2 + 63;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final List<String> getErrorMessages() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 11;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.errorMessages;
        int i5 = i2 + 87;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof XPDigitalV3AccountPagingResponse)) {
            return false;
        }
        XPDigitalV3AccountPagingResponse xPDigitalV3AccountPagingResponse = (XPDigitalV3AccountPagingResponse) other;
        if (!Intrinsics.areEqual(this.errorMessages, xPDigitalV3AccountPagingResponse.errorMessages)) {
            int i3 = FlutterError + 85;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (this.isValid != xPDigitalV3AccountPagingResponse.isValid) {
            int i5 = FlutterError + 37;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.messages, xPDigitalV3AccountPagingResponse.messages)) {
            int i7 = ColorUtils;
            int i8 = i7 + 55;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            int i10 = i7 + 119;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.pagination, xPDigitalV3AccountPagingResponse.pagination)) {
            int i12 = FlutterError + 57;
            ColorUtils = i12 % 128;
            if (i12 % 2 == 0) {
                return false;
            }
            throw null;
        }
        if (Intrinsics.areEqual(this.transactions, xPDigitalV3AccountPagingResponse.transactions)) {
            return true;
        }
        int i13 = FlutterError + 83;
        ColorUtils = i13 % 128;
        if (i13 % 2 == 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }

    public final XPDigitalV3AccountPagingResponse<T> copy(List<String> errorMessages, boolean isValid, List<String> messages, PaginationResponse pagination, T transactions) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(errorMessages, "");
        Intrinsics.checkNotNullParameter(messages, "");
        Intrinsics.checkNotNullParameter(pagination, "");
        XPDigitalV3AccountPagingResponse<T> xPDigitalV3AccountPagingResponse = new XPDigitalV3AccountPagingResponse<>(errorMessages, isValid, messages, pagination, transactions);
        int i2 = ColorUtils + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return xPDigitalV3AccountPagingResponse;
        }
        throw null;
    }

    public final T component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        T t = this.transactions;
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return t;
    }

    public final PaginationResponse component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        PaginationResponse paginationResponse = this.pagination;
        int i4 = i3 + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return paginationResponse;
        }
        throw null;
    }

    public final List<String> component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 115;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        List<String> list = this.messages;
        int i4 = i2 + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.isValid;
        int i5 = i3 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final List<String> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 17;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.errorMessages;
        int i5 = i2 + 31;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XPDigitalV3AccountPagingResponse copy$default(XPDigitalV3AccountPagingResponse xPDigitalV3AccountPagingResponse, List list, boolean z, List list2, PaginationResponse paginationResponse, Object obj, int i, Object obj2) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            list = xPDigitalV3AccountPagingResponse.errorMessages;
        }
        List list3 = list;
        if ((i & 2) != 0) {
            z = xPDigitalV3AccountPagingResponse.isValid;
        }
        boolean z2 = z;
        if ((i & 4) != 0) {
            int i5 = i3 + 39;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            list2 = xPDigitalV3AccountPagingResponse.messages;
        }
        List list4 = list2;
        Object obj3 = null;
        if ((i & 8) != 0) {
            int i7 = i3 + 45;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                PaginationResponse paginationResponse2 = xPDigitalV3AccountPagingResponse.pagination;
                throw null;
            }
            paginationResponse = xPDigitalV3AccountPagingResponse.pagination;
        }
        PaginationResponse paginationResponse3 = paginationResponse;
        if ((i & 16) != 0) {
            int i8 = i3 + 87;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                T t = xPDigitalV3AccountPagingResponse.transactions;
                obj3.hashCode();
                throw null;
            }
            obj = xPDigitalV3AccountPagingResponse.transactions;
        }
        XPDigitalV3AccountPagingResponse xPDigitalV3AccountPagingResponseCopy = xPDigitalV3AccountPagingResponse.copy(list3, z2, list4, paginationResponse3, obj);
        int i9 = ColorUtils + 47;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return xPDigitalV3AccountPagingResponseCopy;
    }
}
