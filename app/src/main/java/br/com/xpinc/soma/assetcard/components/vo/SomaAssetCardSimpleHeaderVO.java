package br.com.xpinc.soma.assetcard.components.vo;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J<\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b\t\u0010\u0013"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardSimpleHeaderVO;", "", "", "label", "", "labelTextColor", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleVO;", "title", "", "isShareableAsset", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleVO;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "()Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleVO;", "component4", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleVO;Z)Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardSimpleHeaderVO;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "Ljava/lang/Integer;", "getLabelTextColor", "Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssetCardTitleVO;", "getTitle", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaAssetCardSimpleHeaderVO {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final boolean isShareableAsset;
    private final String label;
    private final Integer labelTextColor;
    private final SomaAssetCardTitleVO title;

    public SomaAssetCardSimpleHeaderVO(String str, Integer num, SomaAssetCardTitleVO somaAssetCardTitleVO, boolean z) {
        Intrinsics.checkNotNullParameter(somaAssetCardTitleVO, "");
        this.label = str;
        this.labelTextColor = num;
        this.title = somaAssetCardTitleVO;
        this.isShareableAsset = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaAssetCardSimpleHeaderVO(String str, Integer num, SomaAssetCardTitleVO somaAssetCardTitleVO, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 107;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessage;
            int i5 = i4 + 101;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 59;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            num = null;
        }
        this(str, num, somaAssetCardTitleVO, (i & 8) != 0 ? false : z);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        Integer num = this.labelTextColor;
        SomaAssetCardTitleVO somaAssetCardTitleVO = this.title;
        boolean z = this.isShareableAsset;
        StringBuilder sb = new StringBuilder("SomaAssetCardSimpleHeaderVO(label=");
        sb.append(str);
        sb.append(", labelTextColor=");
        sb.append(num);
        sb.append(", title=");
        sb.append(somaAssetCardTitleVO);
        sb.append(", isShareableAsset=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isShareableAsset() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isShareableAsset;
        int i5 = i2 + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0 ? (str = this.label) != null : (str = this.label) != null) {
            iHashCode = str.hashCode();
        } else {
            int i4 = i3 + 101;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        }
        Integer num = this.labelTextColor;
        int iHashCode2 = (((((iHashCode * 31) + (num != null ? num.hashCode() : 0)) * 31) + this.title.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isShareableAsset);
        int i6 = IsEnabledMessageCompanion + 67;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return iHashCode2;
        }
        throw null;
    }

    public final SomaAssetCardTitleVO getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        SomaAssetCardTitleVO somaAssetCardTitleVO = this.title;
        int i5 = i3 + 27;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return somaAssetCardTitleVO;
    }

    public final Integer getLabelTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 65;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.labelTextColor;
        int i4 = i2 + 53;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 30 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaAssetCardSimpleHeaderVO)) {
            return false;
        }
        SomaAssetCardSimpleHeaderVO somaAssetCardSimpleHeaderVO = (SomaAssetCardSimpleHeaderVO) other;
        if (!Intrinsics.areEqual(this.label, somaAssetCardSimpleHeaderVO.label)) {
            int i2 = IsEnabledMessageCompanion + 93;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.labelTextColor, somaAssetCardSimpleHeaderVO.labelTextColor) || !Intrinsics.areEqual(this.title, somaAssetCardSimpleHeaderVO.title)) {
            return false;
        }
        if (this.isShareableAsset == somaAssetCardSimpleHeaderVO.isShareableAsset) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SomaAssetCardSimpleHeaderVO copy(String label, Integer labelTextColor, SomaAssetCardTitleVO title, boolean isShareableAsset) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        SomaAssetCardSimpleHeaderVO somaAssetCardSimpleHeaderVO = new SomaAssetCardSimpleHeaderVO(label, labelTextColor, title, isShareableAsset);
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return somaAssetCardSimpleHeaderVO;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isShareableAsset;
        }
        throw null;
    }

    public final SomaAssetCardTitleVO component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        throw null;
    }

    public final Integer component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 51;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.labelTextColor;
        int i5 = i2 + 105;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 27;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SomaAssetCardSimpleHeaderVO copy$default(SomaAssetCardSimpleHeaderVO somaAssetCardSimpleHeaderVO, String str, Integer num, SomaAssetCardTitleVO somaAssetCardTitleVO, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = somaAssetCardSimpleHeaderVO.label;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 41;
            int i7 = i6 % 128;
            IsEnabledMessage = i7;
            int i8 = i6 % 2;
            Integer num2 = somaAssetCardSimpleHeaderVO.labelTextColor;
            int i9 = i7 + 65;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            num = num2;
        }
        if ((i & 4) != 0) {
            somaAssetCardTitleVO = somaAssetCardSimpleHeaderVO.title;
        }
        if ((i & 8) != 0) {
            z = somaAssetCardSimpleHeaderVO.isShareableAsset;
        }
        return somaAssetCardSimpleHeaderVO.copy(str, num, somaAssetCardTitleVO, z);
    }
}
