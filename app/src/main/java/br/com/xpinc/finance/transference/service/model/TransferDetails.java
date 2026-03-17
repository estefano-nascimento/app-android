package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/TransferDetails;", "", "", "externalId", "", "amount", "note", "schedulingDate", "<init>", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()D", "component3", "component4", "copy", "(Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/transference/service/model/TransferDetails;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getExternalId", "D", "getAmount", "getNote", "getSchedulingDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferDetails {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final double amount;
    private final String externalId;
    private final String note;
    private final String schedulingDate;

    public TransferDetails(String str, double d, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.externalId = str;
        this.amount = d;
        this.note = str2;
        this.schedulingDate = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.externalId;
        double d = this.amount;
        String str2 = this.note;
        String str3 = this.schedulingDate;
        StringBuilder sb = new StringBuilder("TransferDetails(externalId=");
        sb.append(str);
        sb.append(", amount=");
        sb.append(d);
        sb.append(", note=");
        sb.append(str2);
        sb.append(", schedulingDate=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 90 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            this.externalId.hashCode();
            UByte$$ExternalSyntheticBackport0.m(this.amount);
            this.note.hashCode();
            throw null;
        }
        int iHashCode = this.externalId.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.amount);
        int iHashCode2 = this.note.hashCode();
        String str = this.schedulingDate;
        if (str == null) {
            i = 0;
        } else {
            int iHashCode3 = str.hashCode();
            int i4 = ColorUtilsCompanion + 63;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            i = iHashCode3;
        }
        return (((((iHashCode * 31) + iM) * 31) + iHashCode2) * 31) + i;
    }

    public final String getSchedulingDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.schedulingDate;
        int i5 = i2 + 99;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getNote() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.note;
        int i4 = i3 + 69;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getExternalId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.externalId;
        int i5 = i2 + 27;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double getAmount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        double d = this.amount;
        int i4 = i2 + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferDetails)) {
            int i2 = ColorUtilsCompanion + 43;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        TransferDetails transferDetails = (TransferDetails) other;
        if (!Intrinsics.areEqual(this.externalId, transferDetails.externalId) || Double.compare(this.amount, transferDetails.amount) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual(this.note, transferDetails.note)) {
            int i3 = ColorUtilsCompanion + 9;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.schedulingDate, transferDetails.schedulingDate)) {
            int i5 = IsEnabledMessageCompanion + 117;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        int i7 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TransferDetails copy(String externalId, double amount, String note, String schedulingDate) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(externalId, "");
        Intrinsics.checkNotNullParameter(note, "");
        TransferDetails transferDetails = new TransferDetails(externalId, amount, note, schedulingDate);
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return transferDetails;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.schedulingDate;
        if (i3 != 0) {
            int i4 = 67 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.note;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.amount;
        int i5 = i3 + 117;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 117;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.externalId;
        int i5 = i2 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 10 / 0;
        }
        return str;
    }

    public static /* synthetic */ TransferDetails copy$default(TransferDetails transferDetails, String str, double d, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 11;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 67;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = transferDetails.externalId;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            int i8 = i3 + 65;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                double d2 = transferDetails.amount;
                throw null;
            }
            d = transferDetails.amount;
        }
        double d3 = d;
        if ((i & 4) != 0) {
            str2 = transferDetails.note;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = transferDetails.schedulingDate;
        }
        return transferDetails.copy(str4, d3, str5, str3);
    }
}
