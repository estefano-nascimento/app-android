package br.com.xpinc.financecomponenents.bottomsheet.filter.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\"\u0010\u0007\u001a\u00020\u00068\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\"\u001a\u0004\b\u0007\u0010\u0011\"\u0004\b#\u0010$R\"\u0010\b\u001a\u00020\u00068\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\b\u0010\"\u001a\u0004\b\b\u0010\u0011\"\u0004\b%\u0010$R\"\u0010\t\u001a\u00020\u00068\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\t\u0010\"\u001a\u0004\b\t\u0010\u0011\"\u0004\b&\u0010$"}, d2 = {"Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/OriginFilterItem;", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/FilterItem;", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/StringFilterType;", "valueWrapper", "", "text", "", "isDefault", "isSelected", "isDatePicker", "<init>", "(Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/StringFilterType;Ljava/lang/String;ZZZ)V", "component1", "()Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/StringFilterType;", "component2", "()Ljava/lang/String;", "component3", "()Z", "component4", "component5", "copy", "(Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/StringFilterType;Ljava/lang/String;ZZZ)Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/OriginFilterItem;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/financecomponenents/bottomsheet/filter/model/StringFilterType;", "getValueWrapper", "Ljava/lang/String;", "getText", "Z", "setDefault", "(Z)V", "setSelected", "setDatePicker"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OriginFilterItem extends FilterItem {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private boolean isDatePicker;
    private boolean isDefault;
    private boolean isSelected;
    private final String text;
    private final StringFilterType valueWrapper;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OriginFilterItem(StringFilterType stringFilterType, String str, boolean z, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z4;
        boolean z5;
        boolean z6;
        if ((i & 4) != 0) {
            int i2 = 2 % 2;
            z4 = false;
        } else {
            z4 = z;
        }
        if ((i & 8) != 0) {
            int i3 = ColorUtilsCompanion + 49;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 % 2;
            }
            z5 = false;
        } else {
            z5 = z2;
        }
        if ((i & 16) != 0) {
            int i5 = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            z6 = false;
        } else {
            z6 = z3;
        }
        this(stringFilterType, str, z4, z5, z6);
    }

    public OriginFilterItem(StringFilterType stringFilterType, String str, boolean z, boolean z2, boolean z3) {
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
        StringBuilder sb = new StringBuilder("OriginFilterItem(valueWrapper=");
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
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final void setSelected(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.isSelected = z;
        int i5 = i3 + 103;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final void setDefault(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.isDefault = z;
        int i5 = i3 + 85;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final void setDatePicker(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.isDatePicker = z;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final boolean isSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isSelected;
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
        return z;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final boolean isDefault() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isDefault;
        }
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final boolean isDatePicker() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 9;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.isDatePicker;
            int i4 = 52 / 0;
        } else {
            z = this.isDatePicker;
        }
        int i5 = i2 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.valueWrapper.hashCode() * 31) + this.text.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isDefault)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isSelected)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isDatePicker);
        int i4 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final StringFilterType getValueWrapper() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        StringFilterType stringFilterType = this.valueWrapper;
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return stringFilterType;
    }

    @Override // br.com.xpinc.financecomponenents.bottomsheet.filter.model.FilterItem
    public final String getText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.text;
        int i5 = i2 + 9;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if ((r6 instanceof br.com.xpinc.financecomponenents.bottomsheet.filter.model.OriginFilterItem) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        r6 = (br.com.xpinc.financecomponenents.bottomsheet.filter.model.OriginFilterItem) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.valueWrapper, r6.valueWrapper) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
    
        r6 = br.com.xpinc.financecomponenents.bottomsheet.filter.model.OriginFilterItem.IsEnabledMessageCompanion + 47;
        br.com.xpinc.financecomponenents.bottomsheet.filter.model.OriginFilterItem.ColorUtilsCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        if ((r6 % 2) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0040, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.text, r6.text) != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0050, code lost:
    
        if (r5.isDefault == r6.isDefault) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0057, code lost:
    
        if (r5.isSelected == r6.isSelected) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0059, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005e, code lost:
    
        if (r5.isDatePicker == r6.isDatePicker) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0060, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0061, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 11;
        br.com.xpinc.financecomponenents.bottomsheet.filter.model.OriginFilterItem.IsEnabledMessageCompanion = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if ((r1 % 2) != 0) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.bottomsheet.filter.model.OriginFilterItem.ColorUtilsCompanion
            int r2 = r1 + 81
            int r3 = r2 % 128
            br.com.xpinc.financecomponenents.bottomsheet.filter.model.OriginFilterItem.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L16
            r2 = 99
            int r2 = r2 / r4
            if (r5 != r6) goto L23
            goto L18
        L16:
            if (r5 != r6) goto L23
        L18:
            int r1 = r1 + 11
            int r6 = r1 % 128
            br.com.xpinc.financecomponenents.bottomsheet.filter.model.OriginFilterItem.IsEnabledMessageCompanion = r6
            int r1 = r1 % r0
            if (r1 != 0) goto L22
            r3 = r4
        L22:
            return r3
        L23:
            boolean r1 = r6 instanceof br.com.xpinc.financecomponenents.bottomsheet.filter.model.OriginFilterItem
            if (r1 != 0) goto L28
            return r4
        L28:
            br.com.xpinc.financecomponenents.bottomsheet.filter.model.OriginFilterItem r6 = (br.com.xpinc.financecomponenents.bottomsheet.filter.model.OriginFilterItem) r6
            br.com.xpinc.financecomponenents.bottomsheet.filter.model.StringFilterType r1 = r5.valueWrapper
            br.com.xpinc.financecomponenents.bottomsheet.filter.model.StringFilterType r2 = r6.valueWrapper
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L41
            int r6 = br.com.xpinc.financecomponenents.bottomsheet.filter.model.OriginFilterItem.IsEnabledMessageCompanion
            int r6 = r6 + 47
            int r1 = r6 % 128
            br.com.xpinc.financecomponenents.bottomsheet.filter.model.OriginFilterItem.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L40
            return r3
        L40:
            return r4
        L41:
            java.lang.String r0 = r5.text
            java.lang.String r1 = r6.text
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L4c
            return r4
        L4c:
            boolean r0 = r5.isDefault
            boolean r1 = r6.isDefault
            if (r0 == r1) goto L53
            return r4
        L53:
            boolean r0 = r5.isSelected
            boolean r1 = r6.isSelected
            if (r0 == r1) goto L5a
            return r4
        L5a:
            boolean r0 = r5.isDatePicker
            boolean r6 = r6.isDatePicker
            if (r0 == r6) goto L61
            return r4
        L61:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.bottomsheet.filter.model.OriginFilterItem.equals(java.lang.Object):boolean");
    }

    public final OriginFilterItem copy(StringFilterType valueWrapper, String text, boolean isDefault, boolean isSelected, boolean isDatePicker) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(valueWrapper, "");
        Intrinsics.checkNotNullParameter(text, "");
        OriginFilterItem originFilterItem = new OriginFilterItem(valueWrapper, text, isDefault, isSelected, isDatePicker);
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return originFilterItem;
        }
        throw null;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isDatePicker;
        int i5 = i3 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.isSelected;
        int i4 = i3 + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isDefault;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 75;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final StringFilterType component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.valueWrapper;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ OriginFilterItem copy$default(OriginFilterItem originFilterItem, StringFilterType stringFilterType, String str, boolean z, boolean z2, boolean z3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 119;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 37;
            int i7 = i6 % 128;
            IsEnabledMessageCompanion = i7;
            int i8 = i6 % 2;
            StringFilterType stringFilterType2 = originFilterItem.valueWrapper;
            int i9 = i7 + 107;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            stringFilterType = stringFilterType2;
        }
        if ((i & 2) != 0) {
            str = originFilterItem.text;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            z = originFilterItem.isDefault;
        }
        boolean z4 = z;
        if ((i & 8) != 0) {
            z2 = originFilterItem.isSelected;
        }
        boolean z5 = z2;
        if ((i & 16) != 0) {
            z3 = originFilterItem.isDatePicker;
        }
        return originFilterItem.copy(stringFilterType, str2, z4, z5, z3);
    }
}
