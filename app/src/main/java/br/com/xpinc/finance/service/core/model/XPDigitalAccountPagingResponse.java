package br.com.xpinc.finance.service.core.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B=\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JV\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00018\u0000HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010 R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0007¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b\u0007\u0010\u0011R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b$\u0010\u000fR\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010\u0014R\u001c\u0010\u000b\u001a\u0004\u0018\u00018\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b(\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountPagingResponse;", "T", "", "", "", "errorMessages", "", "isValid", "messages", "Lbr/com/xpinc/finance/service/core/model/PaginationResponse;", "pagination", "result", "<init>", "(Ljava/util/List;ZLjava/util/List;Lbr/com/xpinc/finance/service/core/model/PaginationResponse;Ljava/lang/Object;)V", "component1", "()Ljava/util/List;", "component2", "()Z", "component3", "component4", "()Lbr/com/xpinc/finance/service/core/model/PaginationResponse;", "component5", "()Ljava/lang/Object;", "copy", "(Ljava/util/List;ZLjava/util/List;Lbr/com/xpinc/finance/service/core/model/PaginationResponse;Ljava/lang/Object;)Lbr/com/xpinc/finance/service/core/model/XPDigitalAccountPagingResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getErrorMessages", "Z", "getMessages", "Lbr/com/xpinc/finance/service/core/model/PaginationResponse;", "getPagination", "Ljava/lang/Object;", "getResult"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPDigitalAccountPagingResponse<T> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final List<String> errorMessages;
    private final boolean isValid;
    private final List<String> messages;
    private final PaginationResponse pagination;
    private final T result;

    public XPDigitalAccountPagingResponse(List<String> list, boolean z, List<String> list2, PaginationResponse paginationResponse, T t) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(paginationResponse, "");
        this.errorMessages = list;
        this.isValid = z;
        this.messages = list2;
        this.pagination = paginationResponse;
        this.result = t;
    }

    public final String toString() {
        int i = 2 % 2;
        List<String> list = this.errorMessages;
        boolean z = this.isValid;
        List<String> list2 = this.messages;
        PaginationResponse paginationResponse = this.pagination;
        T t = this.result;
        StringBuilder sb = new StringBuilder("XPDigitalAccountPagingResponse(errorMessages=");
        sb.append(list);
        sb.append(", isValid=");
        sb.append(z);
        sb.append(", messages=");
        sb.append(list2);
        sb.append(", pagination=");
        sb.append(paginationResponse);
        sb.append(", result=");
        sb.append(t);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isValid() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isValid;
        int i5 = i2 + 19;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.errorMessages.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isValid);
        int iHashCode3 = this.messages.hashCode();
        int iHashCode4 = this.pagination.hashCode();
        T t = this.result;
        if (t == null) {
            int i2 = ColorUtils;
            int i3 = i2 + 51;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 5;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 3 % 3;
            }
            iHashCode = 0;
        } else {
            iHashCode = t.hashCode();
        }
        return (((((((iHashCode2 * 31) + iM) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode;
    }

    public final T getResult() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        T t = this.result;
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
        return t;
    }

    public final PaginationResponse getPagination() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.pagination;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<String> getMessages() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.messages;
        }
        throw null;
    }

    public final List<String> getErrorMessages() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.errorMessages;
        int i5 = i2 + 53;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 43 / 0;
        }
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof XPDigitalAccountPagingResponse)) {
            int i2 = IsEnabledMessage + 3;
            ColorUtils = i2 % 128;
            return i2 % 2 != 0;
        }
        XPDigitalAccountPagingResponse xPDigitalAccountPagingResponse = (XPDigitalAccountPagingResponse) other;
        if (!Intrinsics.areEqual(this.errorMessages, xPDigitalAccountPagingResponse.errorMessages)) {
            return false;
        }
        if (this.isValid == xPDigitalAccountPagingResponse.isValid) {
            if (Intrinsics.areEqual(this.messages, xPDigitalAccountPagingResponse.messages)) {
                return Intrinsics.areEqual(this.pagination, xPDigitalAccountPagingResponse.pagination) && Intrinsics.areEqual(this.result, xPDigitalAccountPagingResponse.result);
            }
            int i3 = IsEnabledMessage + 73;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        int i5 = ColorUtils;
        int i6 = i5 + 45;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        int i8 = i5 + 47;
        IsEnabledMessage = i8 % 128;
        if (i8 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final XPDigitalAccountPagingResponse<T> copy(List<String> errorMessages, boolean isValid, List<String> messages, PaginationResponse pagination, T result) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(errorMessages, "");
        Intrinsics.checkNotNullParameter(messages, "");
        Intrinsics.checkNotNullParameter(pagination, "");
        XPDigitalAccountPagingResponse<T> xPDigitalAccountPagingResponse = new XPDigitalAccountPagingResponse<>(errorMessages, isValid, messages, pagination, result);
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return xPDigitalAccountPagingResponse;
    }

    public final T component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        T t = this.result;
        int i5 = i2 + 79;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return t;
        }
        throw null;
    }

    public final PaginationResponse component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.pagination;
        }
        throw null;
    }

    public final List<String> component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 83;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<String> list = this.messages;
        int i4 = i2 + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isValid;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<String> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<String> list = this.errorMessages;
        int i5 = i3 + 45;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XPDigitalAccountPagingResponse copy$default(XPDigitalAccountPagingResponse xPDigitalAccountPagingResponse, List list, boolean z, List list2, PaginationResponse paginationResponse, Object obj, int i, Object obj2) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            list = xPDigitalAccountPagingResponse.errorMessages;
            int i3 = IsEnabledMessage + 77;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        List list3 = list;
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 77;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                boolean z2 = xPDigitalAccountPagingResponse.isValid;
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
            z = xPDigitalAccountPagingResponse.isValid;
        }
        boolean z3 = z;
        if ((i & 4) != 0) {
            list2 = xPDigitalAccountPagingResponse.messages;
        }
        List list4 = list2;
        if ((i & 8) != 0) {
            int i6 = IsEnabledMessage + 115;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            paginationResponse = xPDigitalAccountPagingResponse.pagination;
        }
        PaginationResponse paginationResponse2 = paginationResponse;
        if ((i & 16) != 0) {
            obj = xPDigitalAccountPagingResponse.result;
        }
        return xPDigitalAccountPagingResponse.copy(list3, z3, list4, paginationResponse2, obj);
    }
}
