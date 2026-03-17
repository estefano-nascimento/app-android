package br.com.xpinc.financecomponenents.recycler.home.model.portability;

import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJV\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\"\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b#\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b$\u0010\rR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b%\u0010\rR\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b&\u0010\r"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/portability/BankCardPortabilitySection;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "", "header", "institution", "statusTitle", "status", "currentDays", "currentDaysTitle", "checkPortabilityBtnText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/financecomponenents/recycler/home/model/portability/BankCardPortabilitySection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getHeader", "getInstitution", "getStatusTitle", "getStatus", "getCurrentDays", "getCurrentDaysTitle", "getCheckPortabilityBtnText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankCardPortabilitySection implements IHomeSection {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String checkPortabilityBtnText;
    private final String currentDays;
    private final String currentDaysTitle;
    private final String header;
    private final String institution;
    private final String status;
    private final String statusTitle;

    public BankCardPortabilitySection(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(str6, "");
        Intrinsics.checkNotNullParameter(str7, "");
        this.header = str;
        this.institution = str2;
        this.statusTitle = str3;
        this.status = str4;
        this.currentDays = str5;
        this.currentDaysTitle = str6;
        this.checkPortabilityBtnText = str7;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.header;
        String str2 = this.institution;
        String str3 = this.statusTitle;
        String str4 = this.status;
        String str5 = this.currentDays;
        String str6 = this.currentDaysTitle;
        String str7 = this.checkPortabilityBtnText;
        StringBuilder sb = new StringBuilder("BankCardPortabilitySection(header=");
        sb.append(str);
        sb.append(", institution=");
        sb.append(str2);
        sb.append(", statusTitle=");
        sb.append(str3);
        sb.append(", status=");
        sb.append(str4);
        sb.append(", currentDays=");
        sb.append(str5);
        sb.append(", currentDaysTitle=");
        sb.append(str6);
        sb.append(", checkPortabilityBtnText=");
        sb.append(str7);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((this.header.hashCode() * 31) + this.institution.hashCode()) * 31) + this.statusTitle.hashCode()) * 31) + this.status.hashCode()) * 31) + this.currentDays.hashCode()) * 31) + this.currentDaysTitle.hashCode()) * 31) + this.checkPortabilityBtnText.hashCode();
        int i4 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getStatusTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.statusTitle;
        int i5 = i3 + 5;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.status;
        int i4 = i2 + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getInstitution() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.institution;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getHeader() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.header;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCurrentDaysTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.currentDaysTitle;
        int i5 = i3 + 17;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getCurrentDays() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.currentDays;
        int i4 = i3 + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getCheckPortabilityBtnText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.checkPortabilityBtnText;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 25;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof BankCardPortabilitySection)) {
            return false;
        }
        BankCardPortabilitySection bankCardPortabilitySection = (BankCardPortabilitySection) other;
        if (!Intrinsics.areEqual(this.header, bankCardPortabilitySection.header)) {
            int i4 = IsEnabledMessage + 11;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.institution, bankCardPortabilitySection.institution)) {
            int i6 = ColorUtilsCompanion + 99;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.statusTitle, bankCardPortabilitySection.statusTitle)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.status, bankCardPortabilitySection.status)) {
            int i8 = IsEnabledMessage + 29;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.currentDays, bankCardPortabilitySection.currentDays) || !Intrinsics.areEqual(this.currentDaysTitle, bankCardPortabilitySection.currentDaysTitle)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.checkPortabilityBtnText, bankCardPortabilitySection.checkPortabilityBtnText))) {
            return true;
        }
        int i10 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final BankCardPortabilitySection copy(String header, String institution, String statusTitle, String status, String currentDays, String currentDaysTitle, String checkPortabilityBtnText) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(header, "");
        Intrinsics.checkNotNullParameter(institution, "");
        Intrinsics.checkNotNullParameter(statusTitle, "");
        Intrinsics.checkNotNullParameter(status, "");
        Intrinsics.checkNotNullParameter(currentDays, "");
        Intrinsics.checkNotNullParameter(currentDaysTitle, "");
        Intrinsics.checkNotNullParameter(checkPortabilityBtnText, "");
        BankCardPortabilitySection bankCardPortabilitySection = new BankCardPortabilitySection(header, institution, statusTitle, status, currentDays, currentDaysTitle, checkPortabilityBtnText);
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return bankCardPortabilitySection;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.checkPortabilityBtnText;
        int i5 = i3 + 59;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 89;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.currentDaysTitle;
        int i5 = i2 + 77;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.currentDays;
        int i4 = i3 + 99;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.status;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.statusTitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.institution;
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.header;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ BankCardPortabilitySection copy$default(BankCardPortabilitySection bankCardPortabilitySection, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        String str8;
        String str9;
        String str10;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        String str11 = (i & 1) != 0 ? bankCardPortabilitySection.header : str;
        String str12 = (i & 2) != 0 ? bankCardPortabilitySection.institution : str2;
        if ((i & 4) != 0) {
            int i6 = i3 + 103;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str8 = bankCardPortabilitySection.statusTitle;
        } else {
            str8 = str3;
        }
        String str13 = (i & 8) != 0 ? bankCardPortabilitySection.status : str4;
        String str14 = (i & 16) != 0 ? bankCardPortabilitySection.currentDays : str5;
        if ((i & 32) != 0) {
            int i8 = i3 + 83;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                String str15 = bankCardPortabilitySection.currentDaysTitle;
                throw null;
            }
            str9 = bankCardPortabilitySection.currentDaysTitle;
        } else {
            str9 = str6;
        }
        if ((i & 64) != 0) {
            str10 = bankCardPortabilitySection.checkPortabilityBtnText;
            int i9 = IsEnabledMessage + 91;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 2 % 5;
            }
        } else {
            str10 = str7;
        }
        return bankCardPortabilitySection.copy(str11, str12, str8, str13, str14, str9, str10);
    }
}
