package br.com.xpinc.soma.riskgenius.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ<\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001e\u0010\r"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusHeaderItemVO;", "", "", "iconRes", "", "iconRef", "label", "value", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusHeaderItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/Integer;", "getIconRes", "Ljava/lang/String;", "getIconRef", "getLabel", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaRiskGeniusHeaderItemVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String iconRef;
    private final Integer iconRes;
    private final String label;
    private final String value;

    public SomaRiskGeniusHeaderItemVO(Integer num, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.iconRes = num;
        this.iconRef = str;
        this.label = str2;
        this.value = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaRiskGeniusHeaderItemVO(Integer num, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 75;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            int i4 = i2 + 49;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            num = null;
        }
        if ((i & 2) != 0) {
            int i7 = IsEnabledMessage + 125;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 2 % 2;
            }
            str = null;
        }
        this(num, str, str2, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        Integer num = this.iconRes;
        String str = this.iconRef;
        String str2 = this.label;
        String str3 = this.value;
        StringBuilder sb = new StringBuilder("SomaRiskGeniusHeaderItemVO(iconRes=");
        sb.append(num);
        sb.append(", iconRef=");
        sb.append(str);
        sb.append(", label=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.iconRes;
        if (num == null) {
            int i5 = i2 + 113;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = num.hashCode();
        }
        String str = this.iconRef;
        return (((((iHashCode * 31) + (str != null ? str.hashCode() : 0)) * 31) + this.label.hashCode()) * 31) + this.value.hashCode();
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.value;
        int i4 = i3 + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.label;
        int i4 = i3 + 67;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Integer getIconRes() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.iconRes;
        int i5 = i2 + 73;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getIconRef() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.iconRef;
        if (i3 != 0) {
            int i4 = 72 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 65;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof SomaRiskGeniusHeaderItemVO)) {
            return false;
        }
        SomaRiskGeniusHeaderItemVO somaRiskGeniusHeaderItemVO = (SomaRiskGeniusHeaderItemVO) other;
        if (!Intrinsics.areEqual(this.iconRes, somaRiskGeniusHeaderItemVO.iconRes)) {
            int i7 = IsEnabledMessage + 103;
            ColorUtils = i7 % 128;
            return i7 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.iconRef, somaRiskGeniusHeaderItemVO.iconRef)) {
            return false;
        }
        if (Intrinsics.areEqual(this.label, somaRiskGeniusHeaderItemVO.label)) {
            return Intrinsics.areEqual(this.value, somaRiskGeniusHeaderItemVO.value);
        }
        int i8 = IsEnabledMessage + 33;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final SomaRiskGeniusHeaderItemVO copy(Integer iconRes, String iconRef, String label, String value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(value, "");
        SomaRiskGeniusHeaderItemVO somaRiskGeniusHeaderItemVO = new SomaRiskGeniusHeaderItemVO(iconRes, iconRef, label, value);
        int i2 = ColorUtils + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return somaRiskGeniusHeaderItemVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 121;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.value;
        int i4 = i2 + 43;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 25 / 0;
        }
        return str;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.label;
            int i4 = 78 / 0;
        } else {
            str = this.label;
        }
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.iconRef;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.iconRes;
        int i5 = i2 + 111;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public static /* synthetic */ SomaRiskGeniusHeaderItemVO copy$default(SomaRiskGeniusHeaderItemVO somaRiskGeniusHeaderItemVO, Integer num, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 1;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 69;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            num = somaRiskGeniusHeaderItemVO.iconRes;
        }
        if ((i & 2) != 0) {
            str = somaRiskGeniusHeaderItemVO.iconRef;
        }
        if ((i & 4) != 0) {
            int i8 = i4 + 59;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            str2 = somaRiskGeniusHeaderItemVO.label;
        }
        if ((i & 8) != 0) {
            int i10 = i4 + 99;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            str3 = somaRiskGeniusHeaderItemVO.value;
        }
        return somaRiskGeniusHeaderItemVO.copy(num, str, str2, str3);
    }
}
