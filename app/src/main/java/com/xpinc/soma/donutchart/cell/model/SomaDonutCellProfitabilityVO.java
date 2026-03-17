package com.xpinc.soma.donutchart.cell.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJF\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellProfitabilityVO;", "", "", "icon", "value", "percentage", "iconColor", "iconColorRef", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellProfitabilityVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getValue", "getPercentage", "getIconColor", "getIconColorRef"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaDonutCellProfitabilityVO {
    private final String icon;
    private final String iconColor;
    private final String iconColorRef;
    private final String percentage;
    private final String value;

    public SomaDonutCellProfitabilityVO(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.icon = str;
        this.value = str2;
        this.percentage = str3;
        this.iconColor = str4;
        this.iconColorRef = str5;
    }

    public /* synthetic */ SomaDonutCellProfitabilityVO(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5);
    }

    public final String toString() {
        String str = this.icon;
        String str2 = this.value;
        String str3 = this.percentage;
        String str4 = this.iconColor;
        String str5 = this.iconColorRef;
        StringBuilder sb = new StringBuilder("SomaDonutCellProfitabilityVO(icon=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", percentage=");
        sb.append(str3);
        sb.append(", iconColor=");
        sb.append(str4);
        sb.append(", iconColorRef=");
        sb.append(str5);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.icon.hashCode();
        int iHashCode2 = this.value.hashCode();
        int iHashCode3 = this.percentage.hashCode();
        String str = this.iconColor;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.iconColorRef;
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final String getValue() {
        return this.value;
    }

    public final String getPercentage() {
        return this.percentage;
    }

    public final String getIconColorRef() {
        return this.iconColorRef;
    }

    public final String getIconColor() {
        return this.iconColor;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaDonutCellProfitabilityVO)) {
            return false;
        }
        SomaDonutCellProfitabilityVO somaDonutCellProfitabilityVO = (SomaDonutCellProfitabilityVO) other;
        return Intrinsics.areEqual(this.icon, somaDonutCellProfitabilityVO.icon) && Intrinsics.areEqual(this.value, somaDonutCellProfitabilityVO.value) && Intrinsics.areEqual(this.percentage, somaDonutCellProfitabilityVO.percentage) && Intrinsics.areEqual(this.iconColor, somaDonutCellProfitabilityVO.iconColor) && Intrinsics.areEqual(this.iconColorRef, somaDonutCellProfitabilityVO.iconColorRef);
    }

    public final SomaDonutCellProfitabilityVO copy(String icon, String value, String percentage, String iconColor, String iconColorRef) {
        Intrinsics.checkNotNullParameter(icon, "");
        Intrinsics.checkNotNullParameter(value, "");
        Intrinsics.checkNotNullParameter(percentage, "");
        return new SomaDonutCellProfitabilityVO(icon, value, percentage, iconColor, iconColorRef);
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getIconColorRef() {
        return this.iconColorRef;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIconColor() {
        return this.iconColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPercentage() {
        return this.percentage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    public static /* synthetic */ SomaDonutCellProfitabilityVO copy$default(SomaDonutCellProfitabilityVO somaDonutCellProfitabilityVO, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = somaDonutCellProfitabilityVO.icon;
        }
        if ((i & 2) != 0) {
            str2 = somaDonutCellProfitabilityVO.value;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = somaDonutCellProfitabilityVO.percentage;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = somaDonutCellProfitabilityVO.iconColor;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = somaDonutCellProfitabilityVO.iconColorRef;
        }
        return somaDonutCellProfitabilityVO.copy(str, str6, str7, str8, str5);
    }
}
