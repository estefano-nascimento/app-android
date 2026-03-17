package br.com.xpinc.financeui.bankcontacts.detail.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ:\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\r"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountHeaderCellVO;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactListItem;", "", "id", "name", "abbreviation", "document", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactAccountCellTypesEnum;", "getType", "()Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactAccountCellTypesEnum;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountHeaderCellVO;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getName", "getAbbreviation", "getDocument"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankAccountHeaderCellVO implements BankContactListItem {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String abbreviation;
    private final String document;
    private final String id;
    private final String name;

    public BankAccountHeaderCellVO(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.id = str;
        this.name = str2;
        this.abbreviation = str3;
        this.document = str4;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem
    public final BankContactAccountCellTypesEnum getType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            BankContactAccountCellTypesEnum bankContactAccountCellTypesEnum = BankContactAccountCellTypesEnum.Header;
            throw null;
        }
        BankContactAccountCellTypesEnum bankContactAccountCellTypesEnum2 = BankContactAccountCellTypesEnum.Header;
        int i3 = ColorUtils + 23;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return bankContactAccountCellTypesEnum2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.name;
        String str3 = this.abbreviation;
        String str4 = this.document;
        StringBuilder sb = new StringBuilder("BankAccountHeaderCellVO(id=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", abbreviation=");
        sb.append(str3);
        sb.append(", document=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iHashCode = this.id.hashCode();
        int iHashCode2 = this.name.hashCode();
        int iHashCode3 = this.abbreviation.hashCode();
        String str = this.document;
        if (str == null) {
            int i3 = FlutterError + 45;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            int iHashCode4 = str.hashCode();
            int i5 = ColorUtils + 73;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 3 / 3;
            }
            i = iHashCode4;
        }
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + i;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 99;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem
    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 != 0) {
            int i4 = 99 / 0;
        }
        return str;
    }

    public final String getDocument() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.document;
        int i5 = i2 + 89;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAbbreviation() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.abbreviation;
        int i4 = i3 + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof BankAccountHeaderCellVO)) {
            int i2 = ColorUtils + 105;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        BankAccountHeaderCellVO bankAccountHeaderCellVO = (BankAccountHeaderCellVO) other;
        if (!Intrinsics.areEqual(this.id, bankAccountHeaderCellVO.id)) {
            int i3 = ColorUtils + 69;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.name, bankAccountHeaderCellVO.name)) {
            return false;
        }
        if (Intrinsics.areEqual(this.abbreviation, bankAccountHeaderCellVO.abbreviation)) {
            return Intrinsics.areEqual(this.document, bankAccountHeaderCellVO.document);
        }
        int i5 = FlutterError + 17;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final BankAccountHeaderCellVO copy(String id, String name, String abbreviation, String document) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(abbreviation, "");
        BankAccountHeaderCellVO bankAccountHeaderCellVO = new BankAccountHeaderCellVO(id, name, abbreviation, document);
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return bankAccountHeaderCellVO;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.document;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.abbreviation;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.name;
        if (i3 != 0) {
            int i4 = 35 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.id;
        }
        throw null;
    }

    public static /* synthetic */ BankAccountHeaderCellVO copy$default(BankAccountHeaderCellVO bankAccountHeaderCellVO, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 69;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = bankAccountHeaderCellVO.id;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 69;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str2 = bankAccountHeaderCellVO.name;
        }
        if ((i & 4) != 0) {
            int i8 = FlutterError + 51;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                str3 = bankAccountHeaderCellVO.abbreviation;
                int i9 = 46 / 0;
            } else {
                str3 = bankAccountHeaderCellVO.abbreviation;
            }
        }
        if ((i & 8) != 0) {
            str4 = bankAccountHeaderCellVO.document;
        }
        return bankAccountHeaderCellVO.copy(str, str2, str3, str4);
    }
}
