package br.com.xpinc.finance.transference.ted.presentation.steps.summary.domain.model;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0010\u0010\u0015\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0010J\u0010\u0010\u0019\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016Jn\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010\u0010R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010\u0016R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b,\u0010\u0010R\u001a\u0010\u000b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b-\u0010\u0010R\u001a\u0010\f\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b.\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/model/TransferenceSummary;", "", "", "to", "bankName", "document", "agency", "account", "", "transferenceValue", "transferenceDate", Constants.MessagePayloadKeys.FROM, "usedOverdraft", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;D)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()D", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;D)Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/domain/model/TransferenceSummary;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTo", "getBankName", "getDocument", "getAgency", "getAccount", "D", "getTransferenceValue", "getTransferenceDate", "getFrom", "getUsedOverdraft"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferenceSummary {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String account;
    private final String agency;
    private final String bankName;
    private final String document;
    private final String from;
    private final String to;
    private final String transferenceDate;
    private final double transferenceValue;
    private final double usedOverdraft;

    public TransferenceSummary(String str, String str2, String str3, String str4, String str5, double d, String str6, String str7, double d2) {
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(str7, "");
        this.to = str;
        this.bankName = str2;
        this.document = str3;
        this.agency = str4;
        this.account = str5;
        this.transferenceValue = d;
        this.transferenceDate = str6;
        this.from = str7;
        this.usedOverdraft = d2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TransferenceSummary(String str, String str2, String str3, String str4, String str5, double d, String str6, String str7, double d2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        double d3;
        if ((i & 256) != 0) {
            int i2 = ColorUtils + 115;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 13;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            d3 = 0.0d;
        } else {
            d3 = d2;
        }
        this(str, str2, str3, str4, str5, d, str6, str7, d3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.to;
        String str2 = this.bankName;
        String str3 = this.document;
        String str4 = this.agency;
        String str5 = this.account;
        double d = this.transferenceValue;
        String str6 = this.transferenceDate;
        String str7 = this.from;
        double d2 = this.usedOverdraft;
        StringBuilder sb = new StringBuilder("TransferenceSummary(to=");
        sb.append(str);
        sb.append(", bankName=");
        sb.append(str2);
        sb.append(", document=");
        sb.append(str3);
        sb.append(", agency=");
        sb.append(str4);
        sb.append(", account=");
        sb.append(str5);
        sb.append(", transferenceValue=");
        sb.append(d);
        sb.append(", transferenceDate=");
        sb.append(str6);
        sb.append(", from=");
        sb.append(str7);
        sb.append(", usedOverdraft=");
        sb.append(d2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.to;
        int iHashCode2 = 0;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 101;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iHashCode3 = this.bankName.hashCode();
        String str2 = this.document;
        if (str2 != null) {
            int i4 = ColorUtilsCompanion + 63;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = str2.hashCode();
            int i6 = ColorUtilsCompanion + 19;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        return (((((((((((((((iHashCode * 31) + iHashCode3) * 31) + iHashCode2) * 31) + this.agency.hashCode()) * 31) + this.account.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.transferenceValue)) * 31) + this.transferenceDate.hashCode()) * 31) + this.from.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.usedOverdraft);
    }

    public final double getUsedOverdraft() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        double d = this.usedOverdraft;
        int i5 = i3 + 39;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final double getTransferenceValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 27;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.transferenceValue;
        int i5 = i2 + 47;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getTransferenceDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.transferenceDate;
        int i5 = i3 + 43;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTo() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.to;
        if (i3 != 0) {
            int i4 = 79 / 0;
        }
        return str;
    }

    public final String getFrom() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.from;
        if (i3 != 0) {
            int i4 = 96 / 0;
        }
        return str;
    }

    public final String getDocument() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.document;
        int i4 = i3 + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getBankName() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.bankName;
        int i5 = i3 + 53;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 47 / 0;
        }
        return str;
    }

    public final String getAgency() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.agency;
        int i4 = i3 + 105;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 48 / 0;
        }
        return str;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.account;
        if (i3 == 0) {
            int i4 = 56 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 91;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof TransferenceSummary)) {
            return false;
        }
        TransferenceSummary transferenceSummary = (TransferenceSummary) other;
        if (!Intrinsics.areEqual(this.to, transferenceSummary.to)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.bankName, transferenceSummary.bankName)) {
            int i4 = ColorUtils + 13;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.document, transferenceSummary.document) || !Intrinsics.areEqual(this.agency, transferenceSummary.agency) || !Intrinsics.areEqual(this.account, transferenceSummary.account)) {
            return false;
        }
        if (Double.compare(this.transferenceValue, transferenceSummary.transferenceValue) != 0) {
            int i5 = ColorUtilsCompanion + 49;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.transferenceDate, transferenceSummary.transferenceDate)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.from, transferenceSummary.from)) {
            int i7 = ColorUtils + 107;
            ColorUtilsCompanion = i7 % 128;
            return i7 % 2 == 0;
        }
        if (Double.compare(this.usedOverdraft, transferenceSummary.usedOverdraft) == 0) {
            return true;
        }
        int i8 = ColorUtils + 29;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TransferenceSummary copy(String to, String bankName, String document, String agency, String account, double transferenceValue, String transferenceDate, String from, double usedOverdraft) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankName, "");
        Intrinsics.checkNotNullParameter(agency, "");
        Intrinsics.checkNotNullParameter(account, "");
        Intrinsics.checkNotNullParameter(transferenceDate, "");
        Intrinsics.checkNotNullParameter(from, "");
        TransferenceSummary transferenceSummary = new TransferenceSummary(to, bankName, document, agency, account, transferenceValue, transferenceDate, from, usedOverdraft);
        int i2 = ColorUtilsCompanion + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return transferenceSummary;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component9() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.usedOverdraft;
        int i4 = i3 + 113;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.from;
        if (i3 != 0) {
            int i4 = 37 / 0;
        }
        return str;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.transferenceDate;
        int i5 = i3 + 87;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 79 / 0;
        }
        return str;
    }

    public final double component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        double d = this.transferenceValue;
        int i4 = i3 + 51;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return d;
        }
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 14 / 0;
        }
        return str;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.agency;
            int i4 = 55 / 0;
        } else {
            str = this.agency;
        }
        int i5 = i3 + 125;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.document;
        if (i3 == 0) {
            int i4 = 25 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.bankName;
        int i5 = i3 + 79;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 25;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.to;
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ TransferenceSummary copy$default(TransferenceSummary transferenceSummary, String str, String str2, String str3, String str4, String str5, double d, String str6, String str7, double d2, int i, Object obj) {
        String str8;
        String str9;
        double d3;
        String str10;
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 91;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                String str11 = transferenceSummary.to;
                throw null;
            }
            str8 = transferenceSummary.to;
        } else {
            str8 = str;
        }
        String str12 = (i & 2) != 0 ? transferenceSummary.bankName : str2;
        String str13 = (i & 4) != 0 ? transferenceSummary.document : str3;
        String str14 = (i & 8) != 0 ? transferenceSummary.agency : str4;
        if ((i & 16) != 0) {
            int i4 = ColorUtilsCompanion + 41;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                String str15 = transferenceSummary.account;
                obj2.hashCode();
                throw null;
            }
            str9 = transferenceSummary.account;
        } else {
            str9 = str5;
        }
        if ((i & 32) != 0) {
            int i5 = ColorUtilsCompanion + 93;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                double d4 = transferenceSummary.transferenceValue;
                obj2.hashCode();
                throw null;
            }
            d3 = transferenceSummary.transferenceValue;
        } else {
            d3 = d;
        }
        if ((i & 64) != 0) {
            int i6 = ColorUtils + 101;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                String str16 = transferenceSummary.transferenceDate;
                obj2.hashCode();
                throw null;
            }
            str10 = transferenceSummary.transferenceDate;
        } else {
            str10 = str6;
        }
        return transferenceSummary.copy(str8, str12, str13, str14, str9, d3, str10, (i & 128) != 0 ? transferenceSummary.from : str7, (i & 256) != 0 ? transferenceSummary.usedOverdraft : d2);
    }
}
