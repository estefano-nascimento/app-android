package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model;

import com.adobe.marketing.mobile.internal.configuration.MobileIdentitiesProvider;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JF\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0014R\u001a\u0010\t\u001a\u00020\b8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankOption;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankListable;", "", "name", "bankCode", "abbreviation", "", "bankIcon", "Ljava/util/UUID;", MobileIdentitiesProvider.SharedStateKeys.Audience.UUID, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/UUID;)V", "", "isXp", "()Z", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/lang/Integer;", "component5", "()Ljava/util/UUID;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/util/UUID;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankOption;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "getBankCode", "getAbbreviation", "Ljava/lang/Integer;", "getBankIcon", "Ljava/util/UUID;", "getUuid"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankOption implements BankListable {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String abbreviation;
    private final String bankCode;
    private final Integer bankIcon;
    private final String name;
    private final UUID uuid;

    public BankOption(String str, String str2, String str3, Integer num, UUID uuid) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(uuid, "");
        this.name = str;
        this.bankCode = str2;
        this.abbreviation = str3;
        this.bankIcon = num;
        this.uuid = uuid;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BankOption(String str, String str2, String str3, Integer num, UUID uuid, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        Integer num2;
        if ((i & 4) != 0) {
            int i2 = ColorUtils + 19;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str4 = null;
        } else {
            str4 = str3;
        }
        if ((i & 8) != 0) {
            int i5 = ColorUtils + 11;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i & 16) != 0) {
            int i8 = ColorUtils + 17;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            uuid = UUID.randomUUID();
        }
        this(str, str2, str4, num2, uuid);
    }

    public final boolean isXp() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.areEqual(this.bankCode, "348");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean zAreEqual = Intrinsics.areEqual(this.bankCode, "348");
        int i3 = ColorUtilsCompanion + 35;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return zAreEqual;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        String str2 = this.bankCode;
        String str3 = this.abbreviation;
        Integer num = this.bankIcon;
        UUID uuid = this.uuid;
        StringBuilder sb = new StringBuilder("BankOption(name=");
        sb.append(str);
        sb.append(", bankCode=");
        sb.append(str2);
        sb.append(", abbreviation=");
        sb.append(str3);
        sb.append(", bankIcon=");
        sb.append(num);
        sb.append(", uuid=");
        sb.append(uuid);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.name.hashCode();
        int iHashCode3 = this.bankCode.hashCode();
        String str = this.abbreviation;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 65;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        Integer num = this.bankIcon;
        int iHashCode4 = (((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode) * 31) + (num != null ? num.hashCode() : 0)) * 31) + this.uuid.hashCode();
        int i4 = ColorUtils + 19;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode4;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable
    public final UUID getUuid() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.uuid;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable
    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 27;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Integer getBankIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bankIcon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getBankCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bankCode;
        int i5 = i2 + 15;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getAbbreviation() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.abbreviation;
        int i5 = i2 + 1;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankOption)) {
            return false;
        }
        BankOption bankOption = (BankOption) other;
        if (!Intrinsics.areEqual(this.name, bankOption.name)) {
            int i2 = ColorUtils + 11;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.bankCode, bankOption.bankCode)) {
            int i3 = ColorUtilsCompanion + 91;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.abbreviation, bankOption.abbreviation))) {
            if (Intrinsics.areEqual(this.bankIcon, bankOption.bankIcon)) {
                return Intrinsics.areEqual(this.uuid, bankOption.uuid);
            }
            int i5 = ColorUtils + 61;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        return false;
    }

    public final BankOption copy(String name, String bankCode, String abbreviation, Integer bankIcon, UUID uuid) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(bankCode, "");
        Intrinsics.checkNotNullParameter(uuid, "");
        BankOption bankOption = new BankOption(name, bankCode, abbreviation, bankIcon, uuid);
        int i2 = ColorUtilsCompanion + 123;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return bankOption;
        }
        throw null;
    }

    public final UUID component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        UUID uuid = this.uuid;
        int i5 = i2 + 17;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return uuid;
        }
        throw null;
    }

    public final Integer component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.bankIcon;
        int i5 = i3 + 37;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.abbreviation;
            int i4 = 42 / 0;
        } else {
            str = this.abbreviation;
        }
        int i5 = i3 + 37;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 3;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bankCode;
        int i5 = i2 + 21;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 109;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ BankOption copy$default(BankOption bankOption, String str, String str2, String str3, Integer num, UUID uuid, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = bankOption.name;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 55;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str2 = bankOption.bankCode;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = bankOption.abbreviation;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            int i5 = ColorUtilsCompanion + 43;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                Integer num2 = bankOption.bankIcon;
                throw null;
            }
            num = bankOption.bankIcon;
        }
        Integer num3 = num;
        if ((i & 16) != 0) {
            uuid = bankOption.uuid;
        }
        BankOption bankOptionCopy = bankOption.copy(str4, str5, str6, num3, uuid);
        int i6 = ColorUtilsCompanion + 59;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return bankOptionCopy;
    }
}
