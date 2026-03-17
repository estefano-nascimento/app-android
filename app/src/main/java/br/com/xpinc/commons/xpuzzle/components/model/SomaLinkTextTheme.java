package br.com.xpinc.commons.xpuzzle.components.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J@\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b\b\u0010\u0011"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaLinkTextTheme;", "", "", "textColor", "Lbr/com/xpinc/commons/xpuzzle/components/model/LinkTextAlignment;", "alignment", "iconColor", "", "isInverse", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/components/model/LinkTextAlignment;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/commons/xpuzzle/components/model/LinkTextAlignment;", "component3", "component4", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/components/model/LinkTextAlignment;Ljava/lang/String;Ljava/lang/Boolean;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaLinkTextTheme;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTextColor", "Lbr/com/xpinc/commons/xpuzzle/components/model/LinkTextAlignment;", "getAlignment", "getIconColor", "Ljava/lang/Boolean;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaLinkTextTheme {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final LinkTextAlignment alignment;
    private final String iconColor;
    private final Boolean isInverse;
    private final String textColor;

    public SomaLinkTextTheme(@JsonProperty("textColor") String str, @JsonProperty("alignment") LinkTextAlignment linkTextAlignment, @JsonProperty("iconColor") String str2, @JsonProperty("isInverse") Boolean bool) {
        this.textColor = str;
        this.alignment = linkTextAlignment;
        this.iconColor = str2;
        this.isInverse = bool;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaLinkTextTheme(String str, LinkTextAlignment linkTextAlignment, String str2, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion + 33;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 18 / 0;
            }
            int i4 = 2 % 2;
            linkTextAlignment = null;
        }
        if ((i & 4) != 0) {
            int i5 = 2 % 2;
            str2 = null;
        }
        if ((i & 8) != 0) {
            int i6 = FlutterError + 31;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 2;
            }
            bool = null;
        }
        this(str, linkTextAlignment, str2, bool);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.textColor;
        LinkTextAlignment linkTextAlignment = this.alignment;
        String str2 = this.iconColor;
        Boolean bool = this.isInverse;
        StringBuilder sb = new StringBuilder("SomaLinkTextTheme(textColor=");
        sb.append(str);
        sb.append(", alignment=");
        sb.append(linkTextAlignment);
        sb.append(", iconColor=");
        sb.append(str2);
        sb.append(", isInverse=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final Boolean isInverse() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Boolean bool = this.isInverse;
        int i5 = i3 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.textColor;
        int iHashCode4 = 0;
        if (str == null) {
            int i5 = i3 + 37;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        LinkTextAlignment linkTextAlignment = this.alignment;
        if (linkTextAlignment == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = linkTextAlignment.hashCode();
            int i7 = IsEnabledMessageCompanion + 7;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        String str2 = this.iconColor;
        if (str2 == null) {
            int i9 = IsEnabledMessageCompanion + 23;
            int i10 = i9 % 128;
            FlutterError = i10;
            iHashCode3 = i9 % 2 != 0 ? 1 : 0;
            int i11 = i10 + 101;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
        } else {
            iHashCode3 = str2.hashCode();
        }
        Boolean bool = this.isInverse;
        if (bool != null) {
            int i13 = IsEnabledMessageCompanion + 11;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
            iHashCode4 = bool.hashCode();
        }
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4;
    }

    public final String getTextColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.textColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getIconColor() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.iconColor;
            int i4 = 41 / 0;
        } else {
            str = this.iconColor;
        }
        int i5 = i2 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final LinkTextAlignment getAlignment() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        LinkTextAlignment linkTextAlignment = this.alignment;
        int i5 = i2 + 11;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return linkTextAlignment;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaLinkTextTheme)) {
            return false;
        }
        SomaLinkTextTheme somaLinkTextTheme = (SomaLinkTextTheme) other;
        if (!Intrinsics.areEqual(this.textColor, somaLinkTextTheme.textColor)) {
            return false;
        }
        if (this.alignment != somaLinkTextTheme.alignment) {
            int i3 = IsEnabledMessageCompanion + 89;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.iconColor, somaLinkTextTheme.iconColor)) {
            int i5 = FlutterError + 105;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.isInverse, somaLinkTextTheme.isInverse)) {
            return true;
        }
        int i7 = IsEnabledMessageCompanion + 65;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final SomaLinkTextTheme copy(@JsonProperty("textColor") String textColor, @JsonProperty("alignment") LinkTextAlignment alignment, @JsonProperty("iconColor") String iconColor, @JsonProperty("isInverse") Boolean isInverse) {
        int i = 2 % 2;
        SomaLinkTextTheme somaLinkTextTheme = new SomaLinkTextTheme(textColor, alignment, iconColor, isInverse);
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaLinkTextTheme;
    }

    public final Boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Boolean bool = this.isInverse;
        int i4 = i3 + 9;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.iconColor;
        int i5 = i3 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 69 / 0;
        }
        return str;
    }

    public final LinkTextAlignment component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        LinkTextAlignment linkTextAlignment = this.alignment;
        int i4 = i3 + 17;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return linkTextAlignment;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.textColor;
            int i4 = 30 / 0;
        } else {
            str = this.textColor;
        }
        int i5 = i3 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 93 / 0;
        }
        return str;
    }

    public static /* synthetic */ SomaLinkTextTheme copy$default(SomaLinkTextTheme somaLinkTextTheme, String str, LinkTextAlignment linkTextAlignment, String str2, Boolean bool, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = somaLinkTextTheme.textColor;
        }
        if ((i & 2) != 0) {
            linkTextAlignment = somaLinkTextTheme.alignment;
        }
        if ((i & 4) != 0) {
            int i3 = FlutterError + 107;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str2 = somaLinkTextTheme.iconColor;
        }
        if ((i & 8) != 0) {
            int i5 = IsEnabledMessageCompanion;
            int i6 = i5 + 73;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            Boolean bool2 = somaLinkTextTheme.isInverse;
            int i8 = i5 + 1;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            bool = bool2;
        }
        return somaLinkTextTheme.copy(str, linkTextAlignment, str2, bool);
    }

    public SomaLinkTextTheme() {
        this(null, null, null, null, 15, null);
    }
}
