package br.com.xpinc.financecomponenents.cell;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJF\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfoVO;", "", "", "to", "document", "bankName", "agency", "account", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/financecomponenents/cell/HeaderSummaryInfoVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTo", "getDocument", "getBankName", "getAgency", "getAccount"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HeaderSummaryInfoVO {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String account;
    private final String agency;
    private final String bankName;
    private final String document;
    private final String to;

    public HeaderSummaryInfoVO(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.to = str;
        this.document = str2;
        this.bankName = str3;
        this.agency = str4;
        this.account = str5;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.to;
        String str2 = this.document;
        String str3 = this.bankName;
        String str4 = this.agency;
        String str5 = this.account;
        StringBuilder sb = new StringBuilder("HeaderSummaryInfoVO(to=");
        sb.append(str);
        sb.append(", document=");
        sb.append(str2);
        sb.append(", bankName=");
        sb.append(str3);
        sb.append(", agency=");
        sb.append(str4);
        sb.append(", account=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.to;
        int iHashCode = 0;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        String str2 = this.document;
        if (str2 != null) {
            int i4 = IsEnabledMessageCompanion + 73;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                str2.hashCode();
                throw null;
            }
            iHashCode = str2.hashCode();
        }
        return (((((((iHashCode2 * 31) + iHashCode) * 31) + this.bankName.hashCode()) * 31) + this.agency.hashCode()) * 31) + this.account.hashCode();
    }

    public final String getTo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.to;
        int i5 = i3 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDocument() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.document;
            int i4 = 74 / 0;
        } else {
            str = this.document;
        }
        int i5 = i3 + 117;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.bankName;
        int i4 = i3 + 19;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getAgency() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.agency;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAccount() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.account;
            int i4 = 27 / 0;
        } else {
            str = this.account;
        }
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderSummaryInfoVO)) {
            return false;
        }
        HeaderSummaryInfoVO headerSummaryInfoVO = (HeaderSummaryInfoVO) other;
        if (!Intrinsics.areEqual(this.to, headerSummaryInfoVO.to)) {
            int i2 = IsEnabledMessageCompanion + 81;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 17 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.document, headerSummaryInfoVO.document)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.bankName, headerSummaryInfoVO.bankName)) {
            int i4 = IsEnabledMessage + 37;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.agency, headerSummaryInfoVO.agency)) {
            int i6 = IsEnabledMessage + 45;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.account, headerSummaryInfoVO.account)) {
            return false;
        }
        int i8 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return true;
    }

    public final HeaderSummaryInfoVO copy(String to, String document, String bankName, String agency, String account) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankName, "");
        Intrinsics.checkNotNullParameter(agency, "");
        Intrinsics.checkNotNullParameter(account, "");
        HeaderSummaryInfoVO headerSummaryInfoVO = new HeaderSummaryInfoVO(to, document, bankName, agency, account);
        int i2 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return headerSummaryInfoVO;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 87;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.agency;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bankName;
        int i5 = i2 + 23;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.document;
        int i5 = i3 + 77;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.to;
        int i5 = i2 + 29;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ HeaderSummaryInfoVO copy$default(HeaderSummaryInfoVO headerSummaryInfoVO, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 3;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = headerSummaryInfoVO.to;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            str2 = headerSummaryInfoVO.document;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = headerSummaryInfoVO.bankName;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = headerSummaryInfoVO.agency;
            int i5 = i4 + 39;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 4 / 3;
            }
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            int i7 = IsEnabledMessageCompanion + 109;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str5 = headerSummaryInfoVO.account;
        }
        return headerSummaryInfoVO.copy(str6, str7, str8, str9, str5);
    }
}
