package br.com.xpinc.commons.xpuzzle.components.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\tR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0005\u0010\u000b"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaButtonStyle;", "", "", "theme", "", "isInverse", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaButtonStyle;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTheme", "Ljava/lang/Boolean;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaButtonStyle {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Boolean isInverse;
    private final String theme;

    public SomaButtonStyle(@JsonProperty("theme") String str, @JsonProperty("isInverse") Boolean bool) {
        this.theme = str;
        this.isInverse = bool;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaButtonStyle(String str, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 25;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str = "";
        }
        if ((i & 2) != 0) {
            bool = Boolean.TRUE;
            int i5 = ColorUtils + 25;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
        }
        this(str, bool);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.theme;
        Boolean bool = this.isInverse;
        StringBuilder sb = new StringBuilder("SomaButtonStyle(theme=");
        sb.append(str);
        sb.append(", isInverse=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final Boolean isInverse() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isInverse;
        }
        throw null;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int iHashCode2 = 0;
        if (i2 % 2 != 0) {
            str = this.theme;
            iHashCode = 1;
            if (str != null) {
                iHashCode2 = 1;
                iHashCode = iHashCode2;
                iHashCode2 = str.hashCode();
            }
            int i4 = i3 + 79;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } else {
            str = this.theme;
            if (str == null) {
                iHashCode = 0;
                int i42 = i3 + 79;
                ColorUtils = i42 % 128;
                int i52 = i42 % 2;
            }
            iHashCode = iHashCode2;
            iHashCode2 = str.hashCode();
        }
        Boolean bool = this.isInverse;
        if (bool != null) {
            int i6 = ColorUtils + 5;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode = bool.hashCode();
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final String getTheme() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.theme;
        int i4 = i2 + 3;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 51;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 79;
            ColorUtilsCompanion = i5 % 128;
            return i5 % 2 == 0;
        }
        if (!(other instanceof SomaButtonStyle)) {
            int i6 = i2 + 93;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        SomaButtonStyle somaButtonStyle = (SomaButtonStyle) other;
        if (!Intrinsics.areEqual(this.theme, somaButtonStyle.theme)) {
            int i8 = ColorUtils + 97;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.isInverse, somaButtonStyle.isInverse)) {
            return true;
        }
        int i10 = ColorUtils + 85;
        ColorUtilsCompanion = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 55 / 0;
        }
        return false;
    }

    public final SomaButtonStyle copy(@JsonProperty("theme") String theme, @JsonProperty("isInverse") Boolean isInverse) {
        int i = 2 % 2;
        SomaButtonStyle somaButtonStyle = new SomaButtonStyle(theme, isInverse);
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 71 / 0;
        }
        return somaButtonStyle;
    }

    public final Boolean component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Boolean bool = this.isInverse;
        int i5 = i3 + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.theme;
            int i4 = 10 / 0;
        } else {
            str = this.theme;
        }
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 58 / 0;
        }
        return str;
    }

    public static /* synthetic */ SomaButtonStyle copy$default(SomaButtonStyle somaButtonStyle, String str, Boolean bool, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 115;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = somaButtonStyle.theme;
        }
        if ((i & 2) != 0) {
            bool = somaButtonStyle.isInverse;
        }
        SomaButtonStyle somaButtonStyleCopy = somaButtonStyle.copy(str, bool);
        int i4 = ColorUtilsCompanion + 57;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return somaButtonStyleCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public SomaButtonStyle() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
