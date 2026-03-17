package br.com.xpinc.financecomponenents.bottomsheet.filter.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\"\u0010\u0007\u001a\u00020\u00068\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b\u0007\u0010\u0011\"\u0004\b#\u0010$R\"\u0010\b\u001a\u00020\u00068\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\b\u0010\"\u001a\u0004\b\b\u0010\u0011\"\u0004\b%\u0010$R\"\u0010\t\u001a\u00020\u00068\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\t\u0010\"\u001a\u0004\b\t\u0010\u0011\"\u0004\b&\u0010$"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/TransactionTypeFilterItem;", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItem;", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/StringFilterType;", "valueWrapper", "", "text", "", "isDefault", "isSelected", "isDatePicker", "<init>", "(Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/StringFilterType;Ljava/lang/String;ZZZ)V", "component1", "()Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/StringFilterType;", "component2", "()Ljava/lang/String;", "component3", "()Z", "component4", "component5", "copy", "(Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/StringFilterType;Ljava/lang/String;ZZZ)Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/TransactionTypeFilterItem;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/StringFilterType;", "getValueWrapper", "Ljava/lang/String;", "getText", "Z", "setDefault", "(Z)V", "setSelected", "setDatePicker"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransactionTypeFilterItem extends FilterItem {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private boolean isDatePicker;
    private boolean isDefault;
    private boolean isSelected;
    private final String text;
    private final StringFilterType valueWrapper;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TransactionTypeFilterItem(StringFilterType stringFilterType, String str, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z4;
        boolean z5;
        boolean z6;
        if ((i & 4) != 0) {
            int i2 = ColorUtils + 109;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            z4 = false;
        } else {
            z4 = z;
        }
        if ((i & 8) != 0) {
            int i5 = 2 % 2;
            z5 = false;
        } else {
            z5 = z2;
        }
        if ((i & 16) != 0) {
            int i6 = ColorUtilsCompanion + 117;
            int i7 = i6 % 128;
            ColorUtils = i7;
            int i8 = i6 % 2;
            int i9 = i7 + 77;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 2 % 2;
            }
            z6 = false;
        } else {
            z6 = z3;
        }
        this(stringFilterType, str, z4, z5, z6);
    }

    public TransactionTypeFilterItem(StringFilterType stringFilterType, String str, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(stringFilterType, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.valueWrapper = stringFilterType;
        this.text = str;
        this.isDefault = z;
        this.isSelected = z2;
        this.isDatePicker = z3;
    }

    public final String toString() {
        int i = 2 % 2;
        StringFilterType stringFilterType = this.valueWrapper;
        String str = this.text;
        boolean z = this.isDefault;
        boolean z2 = this.isSelected;
        boolean z3 = this.isDatePicker;
        StringBuilder sb = new StringBuilder("TransactionTypeFilterItem(valueWrapper=");
        sb.append(stringFilterType);
        sb.append(", text=");
        sb.append(str);
        sb.append(", isDefault=");
        sb.append(z);
        sb.append(", isSelected=");
        sb.append(z2);
        sb.append(", isDatePicker=");
        sb.append(z3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final void setSelected(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 5;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.isSelected = z;
        int i5 = i2 + 3;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final void setDefault(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.isDefault = z;
        int i5 = i3 + 1;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final void setDatePicker(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 103;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.isDatePicker = z;
        int i5 = i2 + 71;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final boolean isSelected() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            z = this.isSelected;
            int i4 = 18 / 0;
        } else {
            z = this.isSelected;
        }
        int i5 = i3 + 79;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final boolean isDefault() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isDefault;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final boolean isDatePicker() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 3;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isDatePicker;
        int i5 = i2 + 9;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.valueWrapper.hashCode() * 31) + this.text.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isDefault)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isSelected)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isDatePicker);
        int i4 = ColorUtilsCompanion + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final StringFilterType getValueWrapper() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        StringFilterType stringFilterType = this.valueWrapper;
        int i4 = i2 + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return stringFilterType;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final String getText() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 75;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.text;
            int i4 = 14 / 0;
        } else {
            str = this.text;
        }
        int i5 = i2 + 97;
        ColorUtils = i5 % 128;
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
        if (!(other instanceof TransactionTypeFilterItem)) {
            int i2 = ColorUtils + 107;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        TransactionTypeFilterItem transactionTypeFilterItem = (TransactionTypeFilterItem) other;
        if (!Intrinsics.areEqual(this.valueWrapper, transactionTypeFilterItem.valueWrapper)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.text, transactionTypeFilterItem.text)) {
            int i3 = ColorUtilsCompanion + 29;
            ColorUtils = i3 % 128;
            return i3 % 2 != 0;
        }
        if (this.isDefault != transactionTypeFilterItem.isDefault || this.isSelected != transactionTypeFilterItem.isSelected) {
            return false;
        }
        if (this.isDatePicker == transactionTypeFilterItem.isDatePicker) {
            return true;
        }
        int i4 = ColorUtils + 85;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final TransactionTypeFilterItem copy(StringFilterType valueWrapper, String text, boolean isDefault, boolean isSelected, boolean isDatePicker) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(valueWrapper, "");
        Intrinsics.checkNotNullParameter(text, "");
        TransactionTypeFilterItem transactionTypeFilterItem = new TransactionTypeFilterItem(valueWrapper, text, isDefault, isSelected, isDatePicker);
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return transactionTypeFilterItem;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.isDatePicker;
        int i5 = i3 + 83;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isSelected;
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isDefault;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 47;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 41 / 0;
        }
        return str;
    }

    public final StringFilterType component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StringFilterType stringFilterType = this.valueWrapper;
        if (i3 == 0) {
            int i4 = 63 / 0;
        }
        return stringFilterType;
    }

    public static /* synthetic */ TransactionTypeFilterItem copy$default(TransactionTypeFilterItem transactionTypeFilterItem, StringFilterType stringFilterType, String str, boolean z, boolean z2, boolean z3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 107;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 19;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            stringFilterType = transactionTypeFilterItem.valueWrapper;
            if (i7 == 0) {
                int i8 = 57 / 0;
            }
        }
        StringFilterType stringFilterType2 = stringFilterType;
        if ((i & 2) != 0) {
            str = transactionTypeFilterItem.text;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            int i9 = ColorUtilsCompanion + 75;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            z = transactionTypeFilterItem.isDefault;
        }
        boolean z4 = z;
        if ((i & 8) != 0) {
            int i11 = ColorUtils + 101;
            ColorUtilsCompanion = i11 % 128;
            if (i11 % 2 == 0) {
                boolean z5 = transactionTypeFilterItem.isSelected;
                throw null;
            }
            z2 = transactionTypeFilterItem.isSelected;
        }
        boolean z6 = z2;
        if ((i & 16) != 0) {
            z3 = transactionTypeFilterItem.isDatePicker;
        }
        return transactionTypeFilterItem.copy(stringFilterType2, str2, z4, z6, z3);
    }
}
