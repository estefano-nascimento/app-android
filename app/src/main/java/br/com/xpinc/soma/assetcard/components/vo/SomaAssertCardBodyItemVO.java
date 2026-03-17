package br.com.xpinc.soma.assetcard.components.vo;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0012J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0012J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0084\u0001\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b.\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b/\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b0\u0010\u0012R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b1\u0010\u0017R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00102\u001a\u0004\b3\u0010\u001d"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssertCardBodyItemVO;", "", "", "label", "value", "valueColorHex", "valueColorRef", "", "valueColorInt", "valueIconRef", "valueIconRes", "valueIconColorRef", "valueIconColorInt", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardBodyItemInfoVO;", "info", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardBodyItemInfoVO;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Integer;", "component6", "component7", "component8", "component9", "component10", "()Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardBodyItemInfoVO;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardBodyItemInfoVO;)Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssertCardBodyItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getValue", "getValueColorHex", "getValueColorRef", "Ljava/lang/Integer;", "getValueColorInt", "getValueIconRef", "getValueIconRes", "getValueIconColorRef", "getValueIconColorInt", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardBodyItemInfoVO;", "getInfo"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaAssertCardBodyItemVO {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final SomaAssetCardBodyItemInfoVO info;
    private final String label;
    private final String value;
    private final String valueColorHex;
    private final Integer valueColorInt;
    private final String valueColorRef;
    private final Integer valueIconColorInt;
    private final String valueIconColorRef;
    private final String valueIconRef;
    private final Integer valueIconRes;

    public SomaAssertCardBodyItemVO(String str, String str2, String str3, String str4, Integer num, String str5, Integer num2, String str6, Integer num3, SomaAssetCardBodyItemInfoVO somaAssetCardBodyItemInfoVO) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.label = str;
        this.value = str2;
        this.valueColorHex = str3;
        this.valueColorRef = str4;
        this.valueColorInt = num;
        this.valueIconRef = str5;
        this.valueIconRes = num2;
        this.valueIconColorRef = str6;
        this.valueIconColorInt = num3;
        this.info = somaAssetCardBodyItemInfoVO;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAssertCardBodyItemVO(String str, String str2, String str3, String str4, Integer num, String str5, Integer num2, String str6, Integer num3, SomaAssetCardBodyItemInfoVO somaAssetCardBodyItemInfoVO, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        Integer num4;
        String str8;
        Integer num5;
        String str9;
        Integer num6;
        SomaAssetCardBodyItemInfoVO somaAssetCardBodyItemInfoVO2;
        Object obj = null;
        if ((i & 4) != 0) {
            int i2 = IsEnabledMessage + 63;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
            str7 = null;
        } else {
            str7 = str3;
        }
        String str10 = (i & 8) != 0 ? null : str4;
        if ((i & 16) != 0) {
            int i4 = 2 % 2;
            num4 = null;
        } else {
            num4 = num;
        }
        if ((i & 32) != 0) {
            int i5 = IsEnabledMessage + 29;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str8 = null;
        } else {
            str8 = str5;
        }
        if ((i & 64) != 0) {
            int i7 = IsEnabledMessage + 43;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            num5 = null;
        } else {
            num5 = num2;
        }
        if ((i & 128) != 0) {
            int i9 = ColorUtilsCompanion;
            int i10 = i9 + 67;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            int i12 = i9 + 115;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
            int i14 = 2 % 2;
            str9 = null;
        } else {
            str9 = str6;
        }
        if ((i & 256) != 0) {
            int i15 = 2 % 2;
            num6 = null;
        } else {
            num6 = num3;
        }
        if ((i & 512) != 0) {
            int i16 = ColorUtilsCompanion + 85;
            IsEnabledMessage = i16 % 128;
            if (i16 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            somaAssetCardBodyItemInfoVO2 = null;
        } else {
            somaAssetCardBodyItemInfoVO2 = somaAssetCardBodyItemInfoVO;
        }
        this(str, str2, str7, str10, num4, str8, num5, str9, num6, somaAssetCardBodyItemInfoVO2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        String str2 = this.value;
        String str3 = this.valueColorHex;
        String str4 = this.valueColorRef;
        Integer num = this.valueColorInt;
        String str5 = this.valueIconRef;
        Integer num2 = this.valueIconRes;
        String str6 = this.valueIconColorRef;
        Integer num3 = this.valueIconColorInt;
        SomaAssetCardBodyItemInfoVO somaAssetCardBodyItemInfoVO = this.info;
        StringBuilder sb = new StringBuilder("SomaAssertCardBodyItemVO(label=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", valueColorHex=");
        sb.append(str3);
        sb.append(", valueColorRef=");
        sb.append(str4);
        sb.append(", valueColorInt=");
        sb.append(num);
        sb.append(", valueIconRef=");
        sb.append(str5);
        sb.append(", valueIconRes=");
        sb.append(num2);
        sb.append(", valueIconColorRef=");
        sb.append(str6);
        sb.append(", valueIconColorInt=");
        sb.append(num3);
        sb.append(", info=");
        sb.append(somaAssetCardBodyItemInfoVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.label.hashCode();
        int iHashCode4 = this.value.hashCode();
        String str = this.valueColorHex;
        if (str == null) {
            int i2 = IsEnabledMessage + 69;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.valueColorRef;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        Integer num = this.valueColorInt;
        int iHashCode6 = num == null ? 0 : num.hashCode();
        String str3 = this.valueIconRef;
        int iHashCode7 = str3 == null ? 0 : str3.hashCode();
        Integer num2 = this.valueIconRes;
        if (num2 == null) {
            int i4 = ColorUtilsCompanion + 5;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = num2.hashCode();
        }
        String str4 = this.valueIconColorRef;
        int iHashCode8 = str4 == null ? 0 : str4.hashCode();
        Integer num3 = this.valueIconColorInt;
        int iHashCode9 = num3 == null ? 0 : num3.hashCode();
        SomaAssetCardBodyItemInfoVO somaAssetCardBodyItemInfoVO = this.info;
        return (((((((((((((((((iHashCode3 * 31) + iHashCode4) * 31) + iHashCode) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode2) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + (somaAssetCardBodyItemInfoVO != null ? somaAssetCardBodyItemInfoVO.hashCode() : 0);
    }

    public final Integer getValueIconRes() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.valueIconRes;
        }
        throw null;
    }

    public final String getValueIconRef() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.valueIconRef;
        int i5 = i2 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 95 / 0;
        }
        return str;
    }

    public final String getValueIconColorRef() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.valueIconColorRef;
        int i5 = i2 + 77;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer getValueIconColorInt() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.valueIconColorInt;
        int i5 = i3 + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 6 / 0;
        }
        return num;
    }

    public final String getValueColorRef() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.valueColorRef;
            int i4 = 52 / 0;
        } else {
            str = this.valueColorRef;
        }
        int i5 = i3 + 85;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 84 / 0;
        }
        return str;
    }

    public final Integer getValueColorInt() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Integer num = this.valueColorInt;
        int i4 = i3 + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 92 / 0;
        }
        return num;
    }

    public final String getValueColorHex() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.valueColorHex;
        int i5 = i2 + 7;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 113;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.value;
        int i4 = i2 + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 72 / 0;
        }
        return str;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.label;
        int i4 = i2 + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final SomaAssetCardBodyItemInfoVO getInfo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        SomaAssetCardBodyItemInfoVO somaAssetCardBodyItemInfoVO = this.info;
        int i5 = i3 + 7;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return somaAssetCardBodyItemInfoVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i3 + 23;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return true;
            }
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof SomaAssertCardBodyItemVO)) {
            return false;
        }
        SomaAssertCardBodyItemVO somaAssertCardBodyItemVO = (SomaAssertCardBodyItemVO) other;
        if (!Intrinsics.areEqual(this.label, somaAssertCardBodyItemVO.label) || !Intrinsics.areEqual(this.value, somaAssertCardBodyItemVO.value) || !Intrinsics.areEqual(this.valueColorHex, somaAssertCardBodyItemVO.valueColorHex)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.valueColorRef, somaAssertCardBodyItemVO.valueColorRef)) {
            int i5 = IsEnabledMessage + 63;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.valueColorInt, somaAssertCardBodyItemVO.valueColorInt)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.valueIconRef, somaAssertCardBodyItemVO.valueIconRef)) {
            int i7 = IsEnabledMessage + 55;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.valueIconRes, somaAssertCardBodyItemVO.valueIconRes)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.valueIconColorRef, somaAssertCardBodyItemVO.valueIconColorRef)) {
            int i9 = IsEnabledMessage + 55;
            ColorUtilsCompanion = i9 % 128;
            return i9 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.valueIconColorInt, somaAssertCardBodyItemVO.valueIconColorInt)) {
            return false;
        }
        if (Intrinsics.areEqual(this.info, somaAssertCardBodyItemVO.info)) {
            return true;
        }
        int i10 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final SomaAssertCardBodyItemVO copy(String label, String value, String valueColorHex, String valueColorRef, Integer valueColorInt, String valueIconRef, Integer valueIconRes, String valueIconColorRef, Integer valueIconColorInt, SomaAssetCardBodyItemInfoVO info) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(value, "");
        SomaAssertCardBodyItemVO somaAssertCardBodyItemVO = new SomaAssertCardBodyItemVO(label, value, valueColorHex, valueColorRef, valueColorInt, valueIconRef, valueIconRes, valueIconColorRef, valueIconColorInt, info);
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 66 / 0;
        }
        return somaAssertCardBodyItemVO;
    }

    public final Integer component9() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 51;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.valueIconColorInt;
        int i4 = i2 + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 77 / 0;
        }
        return num;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.valueIconColorRef;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Integer num = this.valueIconRes;
        int i5 = i3 + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 107;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.valueIconRef;
        int i4 = i2 + 33;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 95 / 0;
        }
        return str;
    }

    public final Integer component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.valueColorInt;
        int i4 = i2 + 61;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 91 / 0;
        }
        return num;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.valueColorRef;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.valueColorHex;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.value;
        int i4 = i3 + 95;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final SomaAssetCardBodyItemInfoVO component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SomaAssetCardBodyItemInfoVO somaAssetCardBodyItemInfoVO = this.info;
        int i4 = i3 + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
        return somaAssetCardBodyItemInfoVO;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.label;
            int i4 = 59 / 0;
        } else {
            str = this.label;
        }
        int i5 = i2 + 21;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 42 / 0;
        }
        return str;
    }

    public static /* synthetic */ SomaAssertCardBodyItemVO copy$default(SomaAssertCardBodyItemVO somaAssertCardBodyItemVO, String str, String str2, String str3, String str4, Integer num, String str5, Integer num2, String str6, Integer num3, SomaAssetCardBodyItemInfoVO somaAssetCardBodyItemInfoVO, int i, Object obj) {
        String str7;
        Integer num4;
        String str8;
        Integer num5;
        Integer num6;
        SomaAssetCardBodyItemInfoVO somaAssetCardBodyItemInfoVO2;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 69;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str7 = somaAssertCardBodyItemVO.label;
        } else {
            str7 = str;
        }
        String str9 = (i & 2) != 0 ? somaAssertCardBodyItemVO.value : str2;
        String str10 = (i & 4) != 0 ? somaAssertCardBodyItemVO.valueColorHex : str3;
        String str11 = (i & 8) != 0 ? somaAssertCardBodyItemVO.valueColorRef : str4;
        if ((i & 16) != 0) {
            num4 = somaAssertCardBodyItemVO.valueColorInt;
            int i5 = ColorUtilsCompanion + 73;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        } else {
            num4 = num;
        }
        Object obj2 = null;
        if ((i & 32) != 0) {
            int i7 = ColorUtilsCompanion + 5;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 == 0) {
                String str12 = somaAssertCardBodyItemVO.valueIconRef;
                obj2.hashCode();
                throw null;
            }
            str8 = somaAssertCardBodyItemVO.valueIconRef;
        } else {
            str8 = str5;
        }
        if ((i & 64) != 0) {
            int i8 = IsEnabledMessage + 69;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            num5 = somaAssertCardBodyItemVO.valueIconRes;
        } else {
            num5 = num2;
        }
        String str13 = (i & 128) != 0 ? somaAssertCardBodyItemVO.valueIconColorRef : str6;
        if ((i & 256) != 0) {
            int i10 = ColorUtilsCompanion + 95;
            IsEnabledMessage = i10 % 128;
            if (i10 % 2 == 0) {
                num6 = somaAssertCardBodyItemVO.valueIconColorInt;
                int i11 = 96 / 0;
            } else {
                num6 = somaAssertCardBodyItemVO.valueIconColorInt;
            }
        } else {
            num6 = num3;
        }
        if ((i & 512) != 0) {
            int i12 = IsEnabledMessage + 93;
            ColorUtilsCompanion = i12 % 128;
            if (i12 % 2 != 0) {
                SomaAssetCardBodyItemInfoVO somaAssetCardBodyItemInfoVO3 = somaAssertCardBodyItemVO.info;
                obj2.hashCode();
                throw null;
            }
            somaAssetCardBodyItemInfoVO2 = somaAssertCardBodyItemVO.info;
        } else {
            somaAssetCardBodyItemInfoVO2 = somaAssetCardBodyItemInfoVO;
        }
        return somaAssertCardBodyItemVO.copy(str7, str9, str10, str11, num4, str8, num5, str13, num6, somaAssetCardBodyItemInfoVO2);
    }
}
