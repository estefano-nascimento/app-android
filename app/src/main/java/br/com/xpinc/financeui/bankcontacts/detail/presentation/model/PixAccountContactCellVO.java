package br.com.xpinc.financeui.bankcontacts.detail.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000eJ8\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\"\u0010\u000e"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/PixAccountContactCellVO;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactListItem;", "", "id", "", "icon", "heading", "description", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactAccountCellTypesEnum;", "getType", "()Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactAccountCellTypesEnum;", "getKey", "()Ljava/lang/String;", "component1", "component2", "()I", "component3", "component4", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/PixAccountContactCellVO;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getId", "I", "getIcon", "getHeading", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixAccountContactCellVO implements BankContactListItem {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String description;
    private final String heading;
    private final int icon;
    private final String id;

    public PixAccountContactCellVO(String str, int i, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.id = str;
        this.icon = i;
        this.heading = str2;
        this.description = str3;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem
    public final BankContactAccountCellTypesEnum getType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BankContactAccountCellTypesEnum bankContactAccountCellTypesEnum = BankContactAccountCellTypesEnum.PixCell;
        int i4 = ColorUtils + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bankContactAccountCellTypesEnum;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        int i2 = this.icon;
        String str2 = this.heading;
        String str3 = this.description;
        StringBuilder sb = new StringBuilder("PixAccountContactCellVO(id=");
        sb.append(str);
        sb.append(", icon=");
        sb.append(i2);
        sb.append(", heading=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((((this.id.hashCode() << 30) / this.icon) / 121) * this.heading.hashCode()) << 51) - this.description.hashCode() : (((((this.id.hashCode() * 31) + this.icon) * 31) + this.heading.hashCode()) * 31) + this.description.hashCode();
        int i3 = ColorUtils + 39;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 125;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 25 / 0;
        }
        return str;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem
    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.icon;
        int i5 = i3 + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String getHeading() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.heading;
        int i5 = i2 + 9;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 63;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PixAccountContactCellVO)) {
            return false;
        }
        PixAccountContactCellVO pixAccountContactCellVO = (PixAccountContactCellVO) other;
        if (!Intrinsics.areEqual(this.id, pixAccountContactCellVO.id)) {
            int i4 = ColorUtils + 121;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.icon != pixAccountContactCellVO.icon) {
            int i6 = ColorUtils + 107;
            IsEnabledMessageCompanion = i6 % 128;
            return i6 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.heading, pixAccountContactCellVO.heading)) {
            int i7 = IsEnabledMessageCompanion + 75;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.description, pixAccountContactCellVO.description)) {
            return true;
        }
        int i9 = IsEnabledMessageCompanion + 65;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final PixAccountContactCellVO copy(String id, int icon, String heading, String description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(heading, "");
        Intrinsics.checkNotNullParameter(description, "");
        PixAccountContactCellVO pixAccountContactCellVO = new PixAccountContactCellVO(id, icon, heading, description);
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 49 / 0;
        }
        return pixAccountContactCellVO;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 7;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.heading;
        int i5 = i2 + 71;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.icon;
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ PixAccountContactCellVO copy$default(PixAccountContactCellVO pixAccountContactCellVO, String str, int i, String str2, String str3, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = IsEnabledMessageCompanion + 51;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            str = pixAccountContactCellVO.id;
        }
        if ((i2 & 2) != 0) {
            i = pixAccountContactCellVO.icon;
        }
        if ((i2 & 4) != 0) {
            int i6 = ColorUtils + 5;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str2 = pixAccountContactCellVO.heading;
        }
        if ((i2 & 8) != 0) {
            int i8 = ColorUtils + 71;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            str3 = pixAccountContactCellVO.description;
        }
        return pixAccountContactCellVO.copy(str, i, str2, str3);
    }
}
