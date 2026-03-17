package br.com.xpinc.commons.xpuzzle.components.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaTextStyle;", "", "", "theme", "textColor", "Lbr/com/xpinc/commons/xpuzzle/components/model/Alignment;", "textAlignment", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/components/model/Alignment;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/commons/xpuzzle/components/model/Alignment;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/components/model/Alignment;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaTextStyle;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTheme", "getTextColor", "Lbr/com/xpinc/commons/xpuzzle/components/model/Alignment;", "getTextAlignment"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaTextStyle {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Alignment textAlignment;
    private final String textColor;
    private final String theme;

    public SomaTextStyle(@JsonProperty("theme") String str, @JsonProperty("textColor") String str2, @JsonProperty("textAlignment") Alignment alignment) {
        this.theme = str;
        this.textColor = str2;
        this.textAlignment = alignment;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaTextStyle(String str, String str2, Alignment alignment, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 25;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 14 / 0;
            }
            str = "";
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 27;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str2 = "";
        }
        if ((i & 4) != 0) {
            int i7 = IsEnabledMessage + 27;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            alignment = Alignment.LEFT;
            int i9 = 2 % 2;
        }
        this(str, str2, alignment);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.theme;
        String str2 = this.textColor;
        Alignment alignment = this.textAlignment;
        StringBuilder sb = new StringBuilder("SomaTextStyle(theme=");
        sb.append(str);
        sb.append(", textColor=");
        sb.append(str2);
        sb.append(", textAlignment=");
        sb.append(alignment);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 65 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        String str = this.theme;
        int iHashCode3 = 0;
        if (str == null) {
            int i2 = IsEnabledMessage + 17;
            IsEnabledMessageCompanion = i2 % 128;
            iHashCode = i2 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
            int i3 = IsEnabledMessageCompanion + 7;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        String str2 = this.textColor;
        if (str2 == null) {
            int i5 = IsEnabledMessage + 75;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        Alignment alignment = this.textAlignment;
        if (alignment != null) {
            int i7 = IsEnabledMessage + 23;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            iHashCode3 = alignment.hashCode();
            int i9 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
        }
        return (((iHashCode * 31) + iHashCode2) * 31) + iHashCode3;
    }

    public final String getTheme() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.theme;
        }
        throw null;
    }

    public final String getTextColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.textColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Alignment getTextAlignment() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Alignment alignment = this.textAlignment;
        int i5 = i3 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return alignment;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaTextStyle)) {
            return false;
        }
        SomaTextStyle somaTextStyle = (SomaTextStyle) other;
        if (!Intrinsics.areEqual(this.theme, somaTextStyle.theme)) {
            int i3 = IsEnabledMessage + 29;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual(this.textColor, somaTextStyle.textColor)) {
            return false;
        }
        if (this.textAlignment == somaTextStyle.textAlignment) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final SomaTextStyle copy(@JsonProperty("theme") String theme, @JsonProperty("textColor") String textColor, @JsonProperty("textAlignment") Alignment textAlignment) {
        int i = 2 % 2;
        SomaTextStyle somaTextStyle = new SomaTextStyle(theme, textColor, textAlignment);
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaTextStyle;
    }

    public final Alignment component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Alignment alignment = this.textAlignment;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return alignment;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 21;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.textColor;
        int i5 = i2 + 47;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.theme;
            int i4 = 96 / 0;
        } else {
            str = this.theme;
        }
        int i5 = i3 + 21;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SomaTextStyle copy$default(SomaTextStyle somaTextStyle, String str, String str2, Alignment alignment, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 73;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str = somaTextStyle.theme;
        }
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 45;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                String str3 = somaTextStyle.textColor;
                obj2.hashCode();
                throw null;
            }
            str2 = somaTextStyle.textColor;
        }
        if ((i & 4) != 0) {
            int i6 = IsEnabledMessageCompanion + 113;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            alignment = somaTextStyle.textAlignment;
        }
        SomaTextStyle somaTextStyleCopy = somaTextStyle.copy(str, str2, alignment);
        int i8 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return somaTextStyleCopy;
        }
        throw null;
    }

    public SomaTextStyle() {
        this(null, null, null, 7, null);
    }
}
