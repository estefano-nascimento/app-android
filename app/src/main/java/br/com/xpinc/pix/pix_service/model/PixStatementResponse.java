package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JL\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b'\u0010\u000fR\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\u0017"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixStatementResponse;", "", "", "description", "", "amount", "date", "correlationId", "Lbr/com/xpinc/pix/pix_service/model/EntryTypeResponse;", "entryType", "Lbr/com/xpinc/pix/pix_service/model/PixStatementStatusResponse;", "status", "<init>", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/EntryTypeResponse;Lbr/com/xpinc/pix/pix_service/model/PixStatementStatusResponse;)V", "component1", "()Ljava/lang/String;", "component2", "()D", "component3", "component4", "component5", "()Lbr/com/xpinc/pix/pix_service/model/EntryTypeResponse;", "component6", "()Lbr/com/xpinc/pix/pix_service/model/PixStatementStatusResponse;", "copy", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/pix/pix_service/model/EntryTypeResponse;Lbr/com/xpinc/pix/pix_service/model/PixStatementStatusResponse;)Lbr/com/xpinc/pix/pix_service/model/PixStatementResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDescription", "D", "getAmount", "getDate", "getCorrelationId", "Lbr/com/xpinc/pix/pix_service/model/EntryTypeResponse;", "getEntryType", "Lbr/com/xpinc/pix/pix_service/model/PixStatementStatusResponse;", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixStatementResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final double amount;
    private final String correlationId;
    private final String date;
    private final String description;
    private final EntryTypeResponse entryType;
    private final PixStatementStatusResponse status;

    public PixStatementResponse(String str, double d, String str2, String str3, EntryTypeResponse entryTypeResponse, PixStatementStatusResponse pixStatementStatusResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(entryTypeResponse, "");
        Intrinsics.checkNotNullParameter(pixStatementStatusResponse, "");
        this.description = str;
        this.amount = d;
        this.date = str2;
        this.correlationId = str3;
        this.entryType = entryTypeResponse;
        this.status = pixStatementStatusResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.description;
        double d = this.amount;
        String str2 = this.date;
        String str3 = this.correlationId;
        EntryTypeResponse entryTypeResponse = this.entryType;
        PixStatementStatusResponse pixStatementStatusResponse = this.status;
        StringBuilder sb = new StringBuilder("PixStatementResponse(description=");
        sb.append(str);
        sb.append(", amount=");
        sb.append(d);
        sb.append(", date=");
        sb.append(str2);
        sb.append(", correlationId=");
        sb.append(str3);
        sb.append(", entryType=");
        sb.append(entryTypeResponse);
        sb.append(", status=");
        sb.append(pixStatementStatusResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.description.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.amount)) * 31) + this.date.hashCode()) * 31) + this.correlationId.hashCode()) * 31) + this.entryType.hashCode()) * 31) + this.status.hashCode();
        int i4 = IsEnabledMessageCompanion + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final PixStatementStatusResponse getStatus() {
        PixStatementStatusResponse pixStatementStatusResponse;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            pixStatementStatusResponse = this.status;
            int i4 = 6 / 0;
        } else {
            pixStatementStatusResponse = this.status;
        }
        int i5 = i2 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return pixStatementStatusResponse;
    }

    public final EntryTypeResponse getEntryType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 89;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        EntryTypeResponse entryTypeResponse = this.entryType;
        int i5 = i2 + 23;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return entryTypeResponse;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 23;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 29;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.date;
        int i5 = i2 + 15;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCorrelationId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.correlationId;
        int i5 = i3 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double getAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        double d = this.amount;
        int i5 = i3 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof PixStatementResponse)) {
            return false;
        }
        PixStatementResponse pixStatementResponse = (PixStatementResponse) other;
        if (!Intrinsics.areEqual(this.description, pixStatementResponse.description)) {
            return false;
        }
        if (Double.compare(this.amount, pixStatementResponse.amount) != 0) {
            int i3 = IsEnabledMessageCompanion + 69;
            ColorUtils = i3 % 128;
            return i3 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.date, pixStatementResponse.date)) {
            int i4 = IsEnabledMessageCompanion + 83;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.correlationId, pixStatementResponse.correlationId)) {
            return false;
        }
        if (this.entryType != pixStatementResponse.entryType) {
            int i5 = IsEnabledMessageCompanion + 93;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (this.status == pixStatementResponse.status) {
            return true;
        }
        int i7 = IsEnabledMessageCompanion + 109;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final PixStatementResponse copy(String description, double amount, String date, String correlationId, EntryTypeResponse entryType, PixStatementStatusResponse status) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(correlationId, "");
        Intrinsics.checkNotNullParameter(entryType, "");
        Intrinsics.checkNotNullParameter(status, "");
        PixStatementResponse pixStatementResponse = new PixStatementResponse(description, amount, date, correlationId, entryType, status);
        int i2 = ColorUtils + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 33 / 0;
        }
        return pixStatementResponse;
    }

    public final PixStatementStatusResponse component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        PixStatementStatusResponse pixStatementStatusResponse = this.status;
        int i5 = i3 + 21;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return pixStatementStatusResponse;
        }
        throw null;
    }

    public final EntryTypeResponse component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.entryType;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.correlationId;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.date;
        if (i3 != 0) {
            int i4 = 84 / 0;
        }
        return str;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.amount;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 89;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PixStatementResponse copy$default(PixStatementResponse pixStatementResponse, String str, double d, String str2, String str3, EntryTypeResponse entryTypeResponse, PixStatementStatusResponse pixStatementStatusResponse, int i, Object obj) {
        String str4;
        double d2;
        String str5;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 1;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            str4 = pixStatementResponse.description;
        } else {
            str4 = str;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 7;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                double d3 = pixStatementResponse.amount;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            d2 = pixStatementResponse.amount;
        } else {
            d2 = d;
        }
        if ((i & 4) != 0) {
            str5 = pixStatementResponse.date;
            int i6 = IsEnabledMessageCompanion + 123;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        } else {
            str5 = str2;
        }
        return pixStatementResponse.copy(str4, d2, str5, (i & 8) != 0 ? pixStatementResponse.correlationId : str3, (i & 16) != 0 ? pixStatementResponse.entryType : entryTypeResponse, (i & 32) != 0 ? pixStatementResponse.status : pixStatementStatusResponse);
    }
}
