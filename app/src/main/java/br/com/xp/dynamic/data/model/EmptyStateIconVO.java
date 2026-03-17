package br.com.xp.dynamic.data.model;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u0006\u0010\r"}, d2 = {"Lbr/com/xp/dynamic/data/model/EmptyStateIconVO;", "", "", "description", "icon", "", "isDarkTheme", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xp/dynamic/data/model/EmptyStateIconVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDescription", "getIcon", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EmptyStateIconVO {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String description;
    private final String icon;
    private final boolean isDarkTheme;

    @JsonCreator
    public EmptyStateIconVO(@JsonProperty("description") String str, @JsonProperty("icon") String str2, @JsonProperty("isDarkTheme") boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.description = str;
        this.icon = str2;
        this.isDarkTheme = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.description;
        String str2 = this.icon;
        boolean z = this.isDarkTheme;
        StringBuilder sb = new StringBuilder("EmptyStateIconVO(description=");
        sb.append(str);
        sb.append(", icon=");
        sb.append(str2);
        sb.append(", isDarkTheme=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isDarkTheme() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isDarkTheme;
        if (i3 != 0) {
            int i4 = 68 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((this.description.hashCode() + 72) * this.icon.hashCode()) + 57) - ResponseStatus$$ExternalSyntheticBackport0.m(this.isDarkTheme) : (((this.description.hashCode() * 31) + this.icon.hashCode()) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.isDarkTheme);
        int i3 = ColorUtilsCompanion + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.icon;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 63;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 70 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 47;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof EmptyStateIconVO)) {
            int i4 = IsEnabledMessage + 5;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        EmptyStateIconVO emptyStateIconVO = (EmptyStateIconVO) other;
        if (!Intrinsics.areEqual(this.description, emptyStateIconVO.description)) {
            int i6 = ColorUtilsCompanion + 85;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.icon, emptyStateIconVO.icon)) {
            return false;
        }
        if (this.isDarkTheme == emptyStateIconVO.isDarkTheme) {
            return true;
        }
        int i8 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final EmptyStateIconVO copy(@JsonProperty("description") String description, @JsonProperty("icon") String icon, @JsonProperty("isDarkTheme") boolean isDarkTheme) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(icon, "");
        EmptyStateIconVO emptyStateIconVO = new EmptyStateIconVO(description, icon, isDarkTheme);
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return emptyStateIconVO;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isDarkTheme;
        int i5 = i2 + 123;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.icon;
        int i5 = i2 + 67;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 83;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ EmptyStateIconVO copy$default(EmptyStateIconVO emptyStateIconVO, String str, String str2, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 61;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                String str3 = emptyStateIconVO.description;
                obj2.hashCode();
                throw null;
            }
            str = emptyStateIconVO.description;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessage;
            int i5 = i4 + 9;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                String str4 = emptyStateIconVO.icon;
                obj2.hashCode();
                throw null;
            }
            String str5 = emptyStateIconVO.icon;
            int i6 = i4 + 7;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str2 = str5;
        }
        if ((i & 4) != 0) {
            z = emptyStateIconVO.isDarkTheme;
        }
        return emptyStateIconVO.copy(str, str2, z);
    }
}
