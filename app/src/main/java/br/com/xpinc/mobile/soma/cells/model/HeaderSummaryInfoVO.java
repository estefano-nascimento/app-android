package br.com.xpinc.mobile.soma.cells.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u000fJh\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b$\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b&\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010\u0015R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b)\u0010\u000fR\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b*\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/model/HeaderSummaryInfoVO;", "", "", "receiverName", "receiverLabel", "document", "bankName", "abbreviatedName", "", "icon", "agency", "account", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/lang/Integer;", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/soma/cells/model/HeaderSummaryInfoVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getReceiverName", "getReceiverLabel", "getDocument", "getBankName", "getAbbreviatedName", "Ljava/lang/Integer;", "getIcon", "getAgency", "getAccount"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HeaderSummaryInfoVO {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String abbreviatedName;
    private final String account;
    private final String agency;
    private final String bankName;
    private final String document;
    private final Integer icon;
    private final String receiverLabel;
    private final String receiverName;

    public HeaderSummaryInfoVO(String str, String str2, String str3, String str4, String str5, Integer num, String str6, String str7) {
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(str7, "");
        this.receiverName = str;
        this.receiverLabel = str2;
        this.document = str3;
        this.bankName = str4;
        this.abbreviatedName = str5;
        this.icon = num;
        this.agency = str6;
        this.account = str7;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HeaderSummaryInfoVO(String str, String str2, String str3, String str4, String str5, Integer num, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str8;
        String str9;
        String str10;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 83;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
            str8 = null;
        } else {
            str8 = str;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessage + 83;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            int i5 = 2 % 2;
            str9 = null;
        } else {
            str9 = str2;
        }
        if ((i & 16) != 0) {
            int i6 = IsEnabledMessage + 35;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            str10 = null;
        } else {
            str10 = str5;
        }
        this(str8, str9, str3, str4, str10, (i & 32) != 0 ? null : num, str6, str7);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.receiverName;
        String str2 = this.receiverLabel;
        String str3 = this.document;
        String str4 = this.bankName;
        String str5 = this.abbreviatedName;
        Integer num = this.icon;
        String str6 = this.agency;
        String str7 = this.account;
        StringBuilder sb = new StringBuilder("HeaderSummaryInfoVO(receiverName=");
        sb.append(str);
        sb.append(", receiverLabel=");
        sb.append(str2);
        sb.append(", document=");
        sb.append(str3);
        sb.append(", bankName=");
        sb.append(str4);
        sb.append(", abbreviatedName=");
        sb.append(str5);
        sb.append(", icon=");
        sb.append(num);
        sb.append(", agency=");
        sb.append(str6);
        sb.append(", account=");
        sb.append(str7);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 11 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        String str = this.receiverName;
        int iHashCode3 = 0;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.receiverLabel;
        if (str2 == null) {
            int i2 = IsEnabledMessage + 37;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        int iHashCode5 = this.document.hashCode();
        int iHashCode6 = this.bankName.hashCode();
        String str3 = this.abbreviatedName;
        if (str3 == null) {
            int i4 = IsEnabledMessage + 67;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str3.hashCode();
        }
        Integer num = this.icon;
        if (num != null) {
            int i6 = IsEnabledMessage + 95;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = num.hashCode();
        }
        return (((((((((((((iHashCode4 * 31) + iHashCode) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + this.agency.hashCode()) * 31) + this.account.hashCode();
    }

    public final String getReceiverName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.receiverName;
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getReceiverLabel() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.receiverLabel;
            int i4 = 8 / 0;
        } else {
            str = this.receiverLabel;
        }
        int i5 = i2 + 87;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Integer getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Integer num = this.icon;
        int i5 = i3 + 73;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getDocument() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.document;
        int i4 = i3 + 83;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.bankName;
        int i5 = i3 + 97;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getAgency() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.agency;
        int i5 = i3 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 11;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAbbreviatedName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.abbreviatedName;
        int i5 = i3 + 53;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 86 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeaderSummaryInfoVO)) {
            return false;
        }
        HeaderSummaryInfoVO headerSummaryInfoVO = (HeaderSummaryInfoVO) other;
        if (!Intrinsics.areEqual(this.receiverName, headerSummaryInfoVO.receiverName) || !Intrinsics.areEqual(this.receiverLabel, headerSummaryInfoVO.receiverLabel) || !Intrinsics.areEqual(this.document, headerSummaryInfoVO.document)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.bankName, headerSummaryInfoVO.bankName)) {
            int i3 = IsEnabledMessage + 81;
            FlutterError = i3 % 128;
            return i3 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.abbreviatedName, headerSummaryInfoVO.abbreviatedName)) {
            int i4 = FlutterError + 97;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.icon, headerSummaryInfoVO.icon)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.agency, headerSummaryInfoVO.agency)) {
            int i6 = FlutterError + 19;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (Intrinsics.areEqual(this.account, headerSummaryInfoVO.account)) {
            return true;
        }
        int i7 = IsEnabledMessage + 19;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final HeaderSummaryInfoVO copy(String receiverName, String receiverLabel, String document, String bankName, String abbreviatedName, Integer icon, String agency, String account) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(document, "");
        Intrinsics.checkNotNullParameter(bankName, "");
        Intrinsics.checkNotNullParameter(agency, "");
        Intrinsics.checkNotNullParameter(account, "");
        HeaderSummaryInfoVO headerSummaryInfoVO = new HeaderSummaryInfoVO(receiverName, receiverLabel, document, bankName, abbreviatedName, icon, agency, account);
        int i2 = IsEnabledMessage + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 43 / 0;
        }
        return headerSummaryInfoVO;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.agency;
        int i4 = i2 + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Integer component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Integer num = this.icon;
        int i5 = i3 + 125;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public final String component5() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.abbreviatedName;
            int i4 = 75 / 0;
        } else {
            str = this.abbreviatedName;
        }
        int i5 = i3 + 45;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.bankName;
        int i4 = i3 + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 30 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.document;
        if (i3 != 0) {
            int i4 = 85 / 0;
        }
        return str;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 33;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.receiverLabel;
            int i4 = 24 / 0;
        } else {
            str = this.receiverLabel;
        }
        int i5 = i2 + 25;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.receiverName;
        if (i3 == 0) {
            int i4 = 68 / 0;
        }
        return str;
    }

    public static /* synthetic */ HeaderSummaryInfoVO copy$default(HeaderSummaryInfoVO headerSummaryInfoVO, String str, String str2, String str3, String str4, String str5, Integer num, String str6, String str7, int i, Object obj) {
        String str8;
        String str9;
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0 || (i & 1) == 0) {
            str8 = str;
        } else {
            int i5 = i3 + 35;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                str8 = headerSummaryInfoVO.receiverName;
                int i6 = 35 / 0;
            } else {
                str8 = headerSummaryInfoVO.receiverName;
            }
        }
        String str10 = (i & 2) != 0 ? headerSummaryInfoVO.receiverLabel : str2;
        String str11 = (i & 4) != 0 ? headerSummaryInfoVO.document : str3;
        String str12 = (i & 8) != 0 ? headerSummaryInfoVO.bankName : str4;
        String str13 = (i & 16) != 0 ? headerSummaryInfoVO.abbreviatedName : str5;
        Integer num2 = (i & 32) != 0 ? headerSummaryInfoVO.icon : num;
        String str14 = (i & 64) != 0 ? headerSummaryInfoVO.agency : str6;
        if ((i & 128) != 0) {
            int i7 = IsEnabledMessage + 115;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                String str15 = headerSummaryInfoVO.account;
                throw null;
            }
            str9 = headerSummaryInfoVO.account;
        } else {
            str9 = str7;
        }
        return headerSummaryInfoVO.copy(str8, str10, str11, str12, str13, num2, str14, str9);
    }
}
