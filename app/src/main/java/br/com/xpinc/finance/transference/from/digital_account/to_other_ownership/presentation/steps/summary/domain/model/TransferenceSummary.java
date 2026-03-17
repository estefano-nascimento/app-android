package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.summary.domain.model;

import br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.model.BankInformation;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010JX\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b$\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b%\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b&\u0010\u0010R\u001a\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b'\u0010\u0010R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\"\u001a\u0004\b(\u0010\u0010\"\u0004\b)\u0010*"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/model/TransferenceSummary;", "", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BankInformation;", "bankInformation", "", "amount", "date", "document", "beneficiaryName", "nameAbbreviated", "note", "<init>", "(Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BankInformation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BankInformation;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "copy", "(Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BankInformation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/summary/domain/model/TransferenceSummary;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/finance/transference/ui/components/bottom_sheet/account_confirmation/model/BankInformation;", "getBankInformation", "Ljava/lang/String;", "getAmount", "getDate", "getDocument", "getBeneficiaryName", "getNameAbbreviated", "getNote", "setNote", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferenceSummary {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String amount;
    private final BankInformation bankInformation;
    private final String beneficiaryName;
    private final String date;
    private final String document;
    private final String nameAbbreviated;
    private String note;

    public TransferenceSummary(BankInformation bankInformation, String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(bankInformation, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.bankInformation = bankInformation;
        this.amount = str;
        this.date = str2;
        this.document = str3;
        this.beneficiaryName = str4;
        this.nameAbbreviated = str5;
        this.note = str6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TransferenceSummary(BankInformation bankInformation, String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        if ((i & 64) != 0) {
            int i2 = ColorUtilsCompanion + 115;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            str7 = null;
        } else {
            str7 = str6;
        }
        this(bankInformation, str, str2, str3, str4, str5, str7);
    }

    public final String toString() {
        int i = 2 % 2;
        BankInformation bankInformation = this.bankInformation;
        String str = this.amount;
        String str2 = this.date;
        String str3 = this.document;
        String str4 = this.beneficiaryName;
        String str5 = this.nameAbbreviated;
        String str6 = this.note;
        StringBuilder sb = new StringBuilder("TransferenceSummary(bankInformation=");
        sb.append(bankInformation);
        sb.append(", amount=");
        sb.append(str);
        sb.append(", date=");
        sb.append(str2);
        sb.append(", document=");
        sb.append(str3);
        sb.append(", beneficiaryName=");
        sb.append(str4);
        sb.append(", nameAbbreviated=");
        sb.append(str5);
        sb.append(", note=");
        sb.append(str6);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setNote(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.note = str;
        int i5 = i2 + 71;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iHashCode = this.bankInformation.hashCode();
        int iHashCode2 = this.amount.hashCode();
        int iHashCode3 = this.date.hashCode();
        int iHashCode4 = this.document.hashCode();
        int iHashCode5 = this.beneficiaryName.hashCode();
        int iHashCode6 = this.nameAbbreviated.hashCode();
        String str = this.note;
        if (str == null) {
            int i3 = ColorUtilsCompanion + 13;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            int iHashCode7 = str.hashCode();
            int i5 = FlutterError + 19;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            i = iHashCode7;
        }
        return (((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + i;
    }

    public final String getNote() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.note;
        }
        throw null;
    }

    public final String getNameAbbreviated() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.nameAbbreviated;
        int i5 = i3 + 83;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDocument() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.document;
        int i5 = i3 + 87;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 16 / 0;
        }
        return str;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.date;
        int i5 = i2 + 111;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getBeneficiaryName() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.beneficiaryName;
        int i5 = i3 + 93;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final BankInformation getBankInformation() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BankInformation bankInformation = this.bankInformation;
        if (i3 == 0) {
            int i4 = 44 / 0;
        }
        return bankInformation;
    }

    public final String getAmount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 29;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.amount;
        int i5 = i2 + 23;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferenceSummary)) {
            int i2 = ColorUtilsCompanion + 95;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        TransferenceSummary transferenceSummary = (TransferenceSummary) other;
        if (!Intrinsics.areEqual(this.bankInformation, transferenceSummary.bankInformation)) {
            int i3 = ColorUtilsCompanion + 31;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.amount, transferenceSummary.amount)) {
            return Intrinsics.areEqual(this.date, transferenceSummary.date) && !(Intrinsics.areEqual(this.document, transferenceSummary.document) ^ true) && Intrinsics.areEqual(this.beneficiaryName, transferenceSummary.beneficiaryName) && Intrinsics.areEqual(this.nameAbbreviated, transferenceSummary.nameAbbreviated) && Intrinsics.areEqual(this.note, transferenceSummary.note);
        }
        int i5 = ColorUtilsCompanion + 41;
        FlutterError = i5 % 128;
        return i5 % 2 != 0;
    }

    public final TransferenceSummary copy(BankInformation bankInformation, String amount, String date, String document, String beneficiaryName, String nameAbbreviated, String note) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankInformation, "");
        Intrinsics.checkNotNullParameter(amount, "");
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(document, "");
        Intrinsics.checkNotNullParameter(beneficiaryName, "");
        Intrinsics.checkNotNullParameter(nameAbbreviated, "");
        TransferenceSummary transferenceSummary = new TransferenceSummary(bankInformation, amount, date, document, beneficiaryName, nameAbbreviated, note);
        int i2 = ColorUtilsCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return transferenceSummary;
        }
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.note;
        }
        throw null;
    }

    public final String component6() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.nameAbbreviated;
            int i4 = 38 / 0;
        } else {
            str = this.nameAbbreviated;
        }
        int i5 = i3 + 121;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.beneficiaryName;
        int i5 = i3 + 57;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.document;
        int i5 = i2 + 11;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.date;
        int i5 = i3 + 63;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 87 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.amount;
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        return str;
    }

    public final BankInformation component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankInformation;
        }
        throw null;
    }

    public static /* synthetic */ TransferenceSummary copy$default(TransferenceSummary transferenceSummary, BankInformation bankInformation, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        BankInformation bankInformation2;
        String str7;
        String str8;
        String str9;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            bankInformation2 = transferenceSummary.bankInformation;
            int i3 = ColorUtilsCompanion + 119;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        } else {
            bankInformation2 = bankInformation;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 3;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str7 = transferenceSummary.amount;
        } else {
            str7 = str;
        }
        String str10 = (i & 4) != 0 ? transferenceSummary.date : str2;
        if ((i & 8) != 0) {
            int i7 = ColorUtilsCompanion + 99;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                str8 = transferenceSummary.document;
                int i8 = 89 / 0;
            } else {
                str8 = transferenceSummary.document;
            }
        } else {
            str8 = str3;
        }
        String str11 = (i & 16) != 0 ? transferenceSummary.beneficiaryName : str4;
        if ((i & 32) != 0) {
            int i9 = FlutterError + 25;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            str9 = transferenceSummary.nameAbbreviated;
        } else {
            str9 = str5;
        }
        return transferenceSummary.copy(bankInformation2, str7, str10, str8, str11, str9, (i & 64) != 0 ? transferenceSummary.note : str6);
    }
}
