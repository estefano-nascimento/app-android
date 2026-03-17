package br.com.xpinc.soma.assetcard.components.vo;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u0006\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0011"}, d2 = {"Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssertCardButtonVO;", "", "", "title", "action", "", "isEnabled", "Lbr/com/xpinc/soma/assetcard/components/vo/CardButtonStyle;", "style", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLbr/com/xpinc/soma/assetcard/components/vo/CardButtonStyle;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "()Lbr/com/xpinc/soma/assetcard/components/vo/CardButtonStyle;", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLbr/com/xpinc/soma/assetcard/components/vo/CardButtonStyle;)Lbr/com/xpinc/soma/assetcard/components/vo/SomaAssertCardButtonVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getAction", "Z", "Lbr/com/xpinc/soma/assetcard/components/vo/CardButtonStyle;", "getStyle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaAssertCardButtonVO {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String action;
    private final boolean isEnabled;
    private final CardButtonStyle style;
    private final String title;

    public SomaAssertCardButtonVO(String str, String str2, boolean z, CardButtonStyle cardButtonStyle) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(cardButtonStyle, "");
        this.title = str;
        this.action = str2;
        this.isEnabled = z;
        this.style = cardButtonStyle;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.action;
        boolean z = this.isEnabled;
        CardButtonStyle cardButtonStyle = this.style;
        StringBuilder sb = new StringBuilder("SomaAssertCardButtonVO(title=");
        sb.append(str);
        sb.append(", action=");
        sb.append(str2);
        sb.append(", isEnabled=");
        sb.append(z);
        sb.append(", style=");
        sb.append(cardButtonStyle);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 51;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 11 / 0;
        }
        return string;
    }

    public final boolean isEnabled() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isEnabled;
        if (i3 != 0) {
            int i4 = 56 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (((((this.title.hashCode() / 78) >>> this.action.hashCode()) >>> 51) >> UByte$$ExternalSyntheticBackport0.m(this.isEnabled)) << 54) * this.style.hashCode() : (((((this.title.hashCode() * 31) + this.action.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isEnabled)) * 31) + this.style.hashCode();
        int i3 = ColorUtils + 51;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 101;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final CardButtonStyle getStyle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.style;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 69;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 63;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 36 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaAssertCardButtonVO)) {
            return false;
        }
        SomaAssertCardButtonVO somaAssertCardButtonVO = (SomaAssertCardButtonVO) other;
        if (!Intrinsics.areEqual(this.title, somaAssertCardButtonVO.title)) {
            int i3 = ColorUtils + 91;
            FlutterError = i3 % 128;
            return i3 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.action, somaAssertCardButtonVO.action) || this.isEnabled != somaAssertCardButtonVO.isEnabled || this.style != somaAssertCardButtonVO.style) {
            return false;
        }
        int i4 = ColorUtils + 107;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return true;
        }
        obj.hashCode();
        throw null;
    }

    public final SomaAssertCardButtonVO copy(String title, String action, boolean isEnabled, CardButtonStyle style) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(action, "");
        Intrinsics.checkNotNullParameter(style, "");
        SomaAssertCardButtonVO somaAssertCardButtonVO = new SomaAssertCardButtonVO(title, action, isEnabled, style);
        int i2 = ColorUtils + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return somaAssertCardButtonVO;
    }

    public final CardButtonStyle component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        CardButtonStyle cardButtonStyle = this.style;
        int i5 = i3 + 19;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return cardButtonStyle;
    }

    public final boolean component3() {
        boolean z;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 89;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.isEnabled;
            int i4 = 77 / 0;
        } else {
            z = this.isEnabled;
        }
        int i5 = i2 + 17;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 89;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 113;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SomaAssertCardButtonVO copy$default(SomaAssertCardButtonVO somaAssertCardButtonVO, String str, String str2, boolean z, CardButtonStyle cardButtonStyle, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 13;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str = somaAssertCardButtonVO.title;
        }
        if ((i & 2) != 0) {
            str2 = somaAssertCardButtonVO.action;
        }
        if ((i & 4) != 0) {
            z = somaAssertCardButtonVO.isEnabled;
            int i8 = ColorUtils + 119;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        }
        if ((i & 8) != 0) {
            cardButtonStyle = somaAssertCardButtonVO.style;
        }
        return somaAssertCardButtonVO.copy(str, str2, z, cardButtonStyle);
    }
}
