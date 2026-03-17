package br.com.xp.dynamic.data.model;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\r"}, d2 = {"Lbr/com/xp/dynamic/data/model/CheckItemVO;", "", "", "action", "title", "", "selected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xp/dynamic/data/model/CheckItemVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAction", "getTitle", "Z", "getSelected"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CheckItemVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String action;
    private final boolean selected;
    private final String title;

    @JsonCreator
    public CheckItemVO(@JsonProperty("action") String str, @JsonProperty("title") String str2, @JsonProperty("selected") boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.action = str;
        this.title = str2;
        this.selected = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.action;
        String str2 = this.title;
        boolean z = this.selected;
        StringBuilder sb = new StringBuilder("CheckItemVO(action=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", selected=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (((this.action.hashCode() % 12) / this.title.hashCode()) - 11) >>> ResponseStatus$$ExternalSyntheticBackport0.m(this.selected) : (((this.action.hashCode() * 31) + this.title.hashCode()) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.selected);
        int i3 = IsEnabledMessageCompanion + 123;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 15;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean getSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.selected;
        int i5 = i2 + 19;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 37;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckItemVO)) {
            return false;
        }
        CheckItemVO checkItemVO = (CheckItemVO) other;
        if (!Intrinsics.areEqual(this.action, checkItemVO.action)) {
            int i4 = ColorUtils + 103;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.title, checkItemVO.title)) {
            if (this.selected == checkItemVO.selected) {
                return true;
            }
            int i6 = IsEnabledMessageCompanion + 31;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        int i8 = IsEnabledMessageCompanion;
        int i9 = i8 + 49;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
        int i11 = i8 + 125;
        ColorUtils = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final CheckItemVO copy(@JsonProperty("action") String action, @JsonProperty("title") String title, @JsonProperty("selected") boolean selected) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(action, "");
        Intrinsics.checkNotNullParameter(title, "");
        CheckItemVO checkItemVO = new CheckItemVO(action, title, selected);
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return checkItemVO;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.selected;
        int i4 = i3 + 13;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 79;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 51;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.action;
        int i4 = i3 + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ CheckItemVO copy$default(CheckItemVO checkItemVO, String str, String str2, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 95;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            int i5 = i4 + 7;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str = checkItemVO.action;
        }
        if ((i & 2) != 0) {
            str2 = checkItemVO.title;
            int i7 = i4 + 95;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i & 4) != 0) {
            z = checkItemVO.selected;
        }
        return checkItemVO.copy(str, str2, z);
    }
}
