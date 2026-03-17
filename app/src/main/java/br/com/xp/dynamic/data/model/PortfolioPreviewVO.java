package br.com.xp.dynamic.data.model;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\nR\"\u0010\u0006\u001a\u00020\u00058\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u0006\u0010\r\"\u0004\b\u001b\u0010\u001c"}, d2 = {"Lbr/com/xp/dynamic/data/model/PortfolioPreviewVO;", "", "", "title", "queryString", "", "isSelected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xp/dynamic/data/model/PortfolioPreviewVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getQueryString", "Z", "setSelected", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PortfolioPreviewVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private boolean isSelected;
    private final String queryString;
    private final String title;

    @JsonCreator
    public PortfolioPreviewVO(@JsonProperty("title") String str, @JsonProperty("queryString") String str2, @JsonProperty("isSelected") boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.queryString = str2;
        this.isSelected = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PortfolioPreviewVO(String str, String str2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = FlutterError + 5;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            z = false;
        }
        this(str, str2, z);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.queryString;
        boolean z = this.isSelected;
        StringBuilder sb = new StringBuilder("PortfolioPreviewVO(title=");
        sb.append(str);
        sb.append(", queryString=");
        sb.append(str2);
        sb.append(", isSelected=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final void setSelected(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.isSelected = z;
        int i5 = i2 + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final boolean isSelected() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isSelected;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.title.hashCode() * 31) + this.queryString.hashCode()) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.isSelected);
        int i4 = FlutterError + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getQueryString() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.queryString;
        int i5 = i2 + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortfolioPreviewVO)) {
            return false;
        }
        PortfolioPreviewVO portfolioPreviewVO = (PortfolioPreviewVO) other;
        if (!Intrinsics.areEqual(this.title, portfolioPreviewVO.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.queryString, portfolioPreviewVO.queryString)) {
            int i3 = IsEnabledMessage + 37;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (this.isSelected == portfolioPreviewVO.isSelected) {
            return true;
        }
        int i5 = IsEnabledMessage + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final PortfolioPreviewVO copy(@JsonProperty("title") String title, @JsonProperty("queryString") String queryString, @JsonProperty("isSelected") boolean isSelected) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(queryString, "");
        PortfolioPreviewVO portfolioPreviewVO = new PortfolioPreviewVO(title, queryString, isSelected);
        int i2 = IsEnabledMessage + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return portfolioPreviewVO;
        }
        throw null;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.isSelected;
        int i5 = i3 + 123;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.queryString;
        int i4 = i3 + 1;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 71;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.title;
            int i4 = 83 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 15;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ PortfolioPreviewVO copy$default(PortfolioPreviewVO portfolioPreviewVO, String str, String str2, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 89;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                str = portfolioPreviewVO.title;
                int i4 = 14 / 0;
            } else {
                str = portfolioPreviewVO.title;
            }
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 1;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                String str3 = portfolioPreviewVO.queryString;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = portfolioPreviewVO.queryString;
        }
        if ((i & 4) != 0) {
            z = portfolioPreviewVO.isSelected;
        }
        return portfolioPreviewVO.copy(str, str2, z);
    }
}
