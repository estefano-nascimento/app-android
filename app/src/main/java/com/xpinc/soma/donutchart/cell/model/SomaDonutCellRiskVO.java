package com.xpinc.soma.donutchart.cell.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ&\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellRiskVO;", "", "", "title", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/xpinc/soma/donutchart/cell/model/SomaDonutCellRiskVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaDonutCellRiskVO {
    private final String title;
    private final String value;

    public SomaDonutCellRiskVO(String str, String str2) {
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.value = str2;
    }

    public /* synthetic */ SomaDonutCellRiskVO(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, str2);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.value;
        StringBuilder sb = new StringBuilder("SomaDonutCellRiskVO(title=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.title;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.value.hashCode();
    }

    public final String getValue() {
        return this.value;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaDonutCellRiskVO)) {
            return false;
        }
        SomaDonutCellRiskVO somaDonutCellRiskVO = (SomaDonutCellRiskVO) other;
        return Intrinsics.areEqual(this.title, somaDonutCellRiskVO.title) && Intrinsics.areEqual(this.value, somaDonutCellRiskVO.value);
    }

    public final SomaDonutCellRiskVO copy(String title, String value) {
        Intrinsics.checkNotNullParameter(value, "");
        return new SomaDonutCellRiskVO(title, value);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public static /* synthetic */ SomaDonutCellRiskVO copy$default(SomaDonutCellRiskVO somaDonutCellRiskVO, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = somaDonutCellRiskVO.title;
        }
        if ((i & 2) != 0) {
            str2 = somaDonutCellRiskVO.value;
        }
        return somaDonutCellRiskVO.copy(str, str2);
    }
}
