package br.com.xpinc.financecomponenents.bottomsheet.filter.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\"\u0010\u0007\u001a\u00020\u00068\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b\u0007\u0010\u0011\"\u0004\b#\u0010$R\"\u0010\b\u001a\u00020\u00068\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\b\u0010\"\u001a\u0004\b\b\u0010\u0011\"\u0004\b%\u0010$R\"\u0010\t\u001a\u00020\u00068\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\t\u0010\"\u001a\u0004\b\t\u0010\u0011\"\u0004\b&\u0010$"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/PeriodFilterItem;", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItem;", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/StringFilterType;", "valueWrapper", "", "text", "", "isDefault", "isSelected", "isDatePicker", "<init>", "(Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/StringFilterType;Ljava/lang/String;ZZZ)V", "component1", "()Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/StringFilterType;", "component2", "()Ljava/lang/String;", "component3", "()Z", "component4", "component5", "copy", "(Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/StringFilterType;Ljava/lang/String;ZZZ)Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/PeriodFilterItem;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/StringFilterType;", "getValueWrapper", "Ljava/lang/String;", "getText", "Z", "setDefault", "(Z)V", "setSelected", "setDatePicker"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PeriodFilterItem extends FilterItem {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private boolean isDatePicker;
    private boolean isDefault;
    private boolean isSelected;
    private final String text;
    private final StringFilterType valueWrapper;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PeriodFilterItem(StringFilterType stringFilterType, String str, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z4;
        boolean z5;
        if ((i & 4) != 0) {
            int i2 = ColorUtilsCompanion + 11;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            z4 = false;
        } else {
            z4 = z;
        }
        boolean z6 = (i & 8) != 0 ? false : z2;
        if ((i & 16) != 0) {
            int i5 = FlutterError + 123;
            int i6 = i5 % 128;
            ColorUtilsCompanion = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 73;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 2 % 2;
            }
            z5 = false;
        } else {
            z5 = z3;
        }
        this(stringFilterType, str, z4, z6, z5);
    }

    public PeriodFilterItem(StringFilterType stringFilterType, String str, boolean z, boolean z2, boolean z3) {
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
        StringBuilder sb = new StringBuilder("PeriodFilterItem(valueWrapper=");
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
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final void setSelected(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.isSelected = z;
        int i5 = i2 + 121;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 52 / 0;
        }
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final void setDefault(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.isDefault = z;
        int i5 = i3 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final void setDatePicker(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.isDatePicker = z;
        int i5 = i3 + 19;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final boolean isSelected() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isSelected;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final boolean isDefault() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isDefault;
        int i5 = i2 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final boolean isDatePicker() {
        boolean z;
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            z = this.isDatePicker;
            int i4 = 47 / 0;
        } else {
            z = this.isDatePicker;
        }
        int i5 = i3 + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.valueWrapper.hashCode() * 31) + this.text.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isDefault)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isSelected)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isDatePicker);
        int i4 = FlutterError + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final StringFilterType getValueWrapper() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        StringFilterType stringFilterType = this.valueWrapper;
        int i4 = i2 + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return stringFilterType;
        }
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final String getText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.text;
        int i5 = i2 + 71;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PeriodFilterItem)) {
            int i2 = FlutterError + 19;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        PeriodFilterItem periodFilterItem = (PeriodFilterItem) other;
        if (!Intrinsics.areEqual(this.valueWrapper, periodFilterItem.valueWrapper)) {
            int i4 = ColorUtilsCompanion + 37;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.text, periodFilterItem.text)) {
            return false;
        }
        if (this.isDefault == periodFilterItem.isDefault) {
            return this.isSelected == periodFilterItem.isSelected && this.isDatePicker == periodFilterItem.isDatePicker;
        }
        int i6 = FlutterError + 103;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final PeriodFilterItem copy(StringFilterType valueWrapper, String text, boolean isDefault, boolean isSelected, boolean isDatePicker) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(valueWrapper, "");
        Intrinsics.checkNotNullParameter(text, "");
        PeriodFilterItem periodFilterItem = new PeriodFilterItem(valueWrapper, text, isDefault, isSelected, isDatePicker);
        int i2 = ColorUtilsCompanion + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 13 / 0;
        }
        return periodFilterItem;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.isDatePicker;
        int i4 = i3 + 79;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 95;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.isSelected;
        int i4 = i2 + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isDefault;
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        return z;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 53;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final StringFilterType component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        StringFilterType stringFilterType = this.valueWrapper;
        int i5 = i3 + 77;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return stringFilterType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PeriodFilterItem copy$default(PeriodFilterItem periodFilterItem, StringFilterType stringFilterType, String str, boolean z, boolean z2, boolean z3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 29;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            stringFilterType = periodFilterItem.valueWrapper;
        }
        StringFilterType stringFilterType2 = stringFilterType;
        if ((i & 2) != 0) {
            int i6 = i4 + 115;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str = periodFilterItem.text;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            z = periodFilterItem.isDefault;
        }
        boolean z4 = z;
        if ((i & 8) != 0) {
            int i8 = FlutterError + 121;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            z2 = periodFilterItem.isSelected;
            if (i9 != 0) {
                int i10 = 87 / 0;
            }
        }
        boolean z5 = z2;
        if ((i & 16) != 0) {
            int i11 = ColorUtilsCompanion + 37;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
            z3 = periodFilterItem.isDatePicker;
        }
        PeriodFilterItem periodFilterItemCopy = periodFilterItem.copy(stringFilterType2, str2, z4, z5, z3);
        int i13 = FlutterError + 55;
        ColorUtilsCompanion = i13 % 128;
        int i14 = i13 % 2;
        return periodFilterItemCopy;
    }
}
