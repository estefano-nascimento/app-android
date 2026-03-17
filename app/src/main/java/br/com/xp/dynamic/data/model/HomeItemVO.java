package br.com.xp.dynamic.data.model;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xp/dynamic/data/model/HomeItemVO;", "", "", "title", "", "value", "action", "<init>", "(Ljava/lang/String;DLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()D", "component3", "copy", "(Ljava/lang/String;DLjava/lang/String;)Lbr/com/xp/dynamic/data/model/HomeItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "D", "getValue", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class HomeItemVO {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String action;
    private final String title;
    private final double value;

    @JsonCreator
    public HomeItemVO(@JsonProperty("title") String str, @JsonProperty("value") double d, @JsonProperty("action") String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.value = d;
        this.action = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        double d = this.value;
        String str2 = this.action;
        StringBuilder sb = new StringBuilder("HomeItemVO(title=");
        sb.append(str);
        sb.append(", value=");
        sb.append(d);
        sb.append(", action=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (((this.title.hashCode() / 5) * ResponseStatus$$ExternalSyntheticBackport0.m(this.value)) * 97) - this.action.hashCode() : (((this.title.hashCode() * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.value)) * 31) + this.action.hashCode();
        int i3 = IsEnabledMessageCompanion + 101;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        double d = this.value;
        int i4 = i3 + 55;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 71;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeItemVO)) {
            int i2 = FlutterError + 9;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        HomeItemVO homeItemVO = (HomeItemVO) other;
        if (!Intrinsics.areEqual(this.title, homeItemVO.title)) {
            return false;
        }
        if (Double.compare(this.value, homeItemVO.value) != 0) {
            int i4 = IsEnabledMessageCompanion + 13;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.action, homeItemVO.action)) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 21;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final HomeItemVO copy(@JsonProperty("title") String title, @JsonProperty("value") double value, @JsonProperty("action") String action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(action, "");
        HomeItemVO homeItemVO = new HomeItemVO(title, value, action);
        int i2 = FlutterError + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return homeItemVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.action;
        }
        throw null;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        double d = this.value;
        int i5 = i3 + 83;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 89 / 0;
        }
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ HomeItemVO copy$default(HomeItemVO homeItemVO, String str, double d, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 77;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 105;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                String str3 = homeItemVO.title;
                throw null;
            }
            str = homeItemVO.title;
        }
        if ((i & 2) != 0) {
            int i7 = i4 + 77;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                double d2 = homeItemVO.value;
                throw null;
            }
            d = homeItemVO.value;
        }
        if ((i & 4) != 0) {
            str2 = homeItemVO.action;
        }
        return homeItemVO.copy(str, d, str2);
    }
}
