package br.com.xpinc.commons.xpuzzle.dynamic.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.lang.Enum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\b\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003B\u001f\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00018\u00002\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00018\u00008\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u0006\u0010\f"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleTheme;", "", "T", "", "theme", "", "isInverse", "<init>", "(Ljava/lang/Enum;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/Enum;", "component2", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/Enum;Ljava/lang/Boolean;)Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleTheme;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Enum;", "getTheme", "Ljava/lang/Boolean;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPuzzleTheme<T extends Enum<T>> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Boolean isInverse;
    private final T theme;

    public XPuzzleTheme(@JsonProperty("theme") T t, @JsonProperty("isInverse") Boolean bool) {
        this.theme = t;
        this.isInverse = bool;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPuzzleTheme(Enum r3, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 41;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            r3 = null;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 57;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
            int i6 = 2 % 2;
            bool = null;
        }
        this(r3, bool);
    }

    public final String toString() {
        int i = 2 % 2;
        T t = this.theme;
        Boolean bool = this.isInverse;
        StringBuilder sb = new StringBuilder("XPuzzleTheme(theme=");
        sb.append(t);
        sb.append(", isInverse=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final Boolean isInverse() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isInverse;
        }
        throw null;
    }

    public final int hashCode() {
        T t;
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int iHashCode = 0;
        int iHashCode2 = (i2 % 2 != 0 ? (t = this.theme) != null : (t = this.theme) != null) ? t.hashCode() : 0;
        Boolean bool = this.isInverse;
        if (bool != null) {
            int i3 = IsEnabledMessageCompanion + 51;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                bool.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode = bool.hashCode();
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final T getTheme() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        T t = this.theme;
        int i4 = i2 + 121;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return t;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 89;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof XPuzzleTheme)) {
            return false;
        }
        XPuzzleTheme xPuzzleTheme = (XPuzzleTheme) other;
        if (!Intrinsics.areEqual(this.theme, xPuzzleTheme.theme)) {
            return false;
        }
        if (Intrinsics.areEqual(this.isInverse, xPuzzleTheme.isInverse)) {
            return true;
        }
        int i7 = ColorUtils + 5;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final XPuzzleTheme<T> copy(@JsonProperty("theme") T theme, @JsonProperty("isInverse") Boolean isInverse) {
        int i = 2 % 2;
        XPuzzleTheme<T> xPuzzleTheme = new XPuzzleTheme<>(theme, isInverse);
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return xPuzzleTheme;
    }

    public final Boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.isInverse;
        int i5 = i2 + 45;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return bool;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final T component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.theme;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XPuzzleTheme copy$default(XPuzzleTheme xPuzzleTheme, Enum r2, Boolean bool, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            r2 = xPuzzleTheme.theme;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 71;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                Boolean bool2 = xPuzzleTheme.isInverse;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            bool = xPuzzleTheme.isInverse;
        }
        XPuzzleTheme xPuzzleThemeCopy = xPuzzleTheme.copy(r2, bool);
        int i4 = IsEnabledMessageCompanion + 123;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 56 / 0;
        }
        return xPuzzleThemeCopy;
    }

    public XPuzzleTheme() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
