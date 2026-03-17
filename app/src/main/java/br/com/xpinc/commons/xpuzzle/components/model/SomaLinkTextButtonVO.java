package br.com.xpinc.commons.xpuzzle.components.model;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JJ\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaLinkTextButtonVO;", "", "", "text", "icon", "action", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analytics", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaLinkTextTheme;", "style", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaLinkTextTheme;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "component5", "()Lbr/com/xpinc/commons/xpuzzle/components/model/SomaLinkTextTheme;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaLinkTextTheme;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaLinkTextButtonVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText", "getIcon", "getAction", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalytics", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaLinkTextTheme;", "getStyle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaLinkTextButtonVO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String action;
    private final AnalyticsModel analytics;
    private final String icon;
    private final SomaLinkTextTheme style;
    private final String text;

    public SomaLinkTextButtonVO(@JsonProperty("text") String str, @JsonProperty("icon") String str2, @JsonProperty("action") String str3, @JsonProperty("analytics") AnalyticsModel analyticsModel, @JsonProperty("style") SomaLinkTextTheme somaLinkTextTheme) {
        Intrinsics.checkNotNullParameter(str, "");
        this.text = str;
        this.icon = str2;
        this.action = str3;
        this.analytics = analyticsModel;
        this.style = somaLinkTextTheme;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaLinkTextButtonVO(String str, String str2, String str3, AnalyticsModel analyticsModel, SomaLinkTextTheme somaLinkTextTheme, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        String str5 = "";
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str = "";
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 95;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 19 / 0;
            }
            int i7 = 2 % 2;
            str4 = "";
        } else {
            str4 = str2;
        }
        SomaLinkTextTheme somaLinkTextTheme2 = null;
        if ((i & 4) != 0) {
            int i8 = ColorUtils + 97;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                somaLinkTextTheme2.hashCode();
                throw null;
            }
            int i9 = 2 % 2;
        } else {
            str5 = str3;
        }
        AnalyticsModel analyticsModel2 = (i & 8) != 0 ? null : analyticsModel;
        if ((i & 16) != 0) {
            int i10 = 2 % 2;
        } else {
            somaLinkTextTheme2 = somaLinkTextTheme;
        }
        this(str, str4, str5, analyticsModel2, somaLinkTextTheme2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        String str2 = this.icon;
        String str3 = this.action;
        AnalyticsModel analyticsModel = this.analytics;
        SomaLinkTextTheme somaLinkTextTheme = this.style;
        StringBuilder sb = new StringBuilder("SomaLinkTextButtonVO(text=");
        sb.append(str);
        sb.append(", icon=");
        sb.append(str2);
        sb.append(", action=");
        sb.append(str3);
        sb.append(", analytics=");
        sb.append(analyticsModel);
        sb.append(", style=");
        sb.append(somaLinkTextTheme);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.text.hashCode();
        String str = this.icon;
        int iHashCode4 = 0;
        if (str == null) {
            int i2 = ColorUtilsCompanion + 99;
            ColorUtils = i2 % 128;
            iHashCode = i2 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.action;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        AnalyticsModel analyticsModel = this.analytics;
        if (analyticsModel == null) {
            int i3 = ColorUtilsCompanion + 91;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = analyticsModel.hashCode();
        }
        SomaLinkTextTheme somaLinkTextTheme = this.style;
        if (somaLinkTextTheme != null) {
            int i5 = ColorUtilsCompanion + 25;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                somaLinkTextTheme.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode4 = somaLinkTextTheme.hashCode();
        }
        return (((((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode5) * 31) + iHashCode2) * 31) + iHashCode4;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.text;
        int i5 = i2 + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final SomaLinkTextTheme getStyle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        SomaLinkTextTheme somaLinkTextTheme = this.style;
        int i5 = i2 + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return somaLinkTextTheme;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AnalyticsModel getAnalytics() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsModel analyticsModel = this.analytics;
        if (i3 == 0) {
            int i4 = 77 / 0;
        }
        return analyticsModel;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.action;
        int i4 = i3 + 65;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 39 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 117;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof SomaLinkTextButtonVO)) {
            return false;
        }
        SomaLinkTextButtonVO somaLinkTextButtonVO = (SomaLinkTextButtonVO) other;
        if (!Intrinsics.areEqual(this.text, somaLinkTextButtonVO.text)) {
            int i3 = ColorUtilsCompanion + 65;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 92 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.icon, somaLinkTextButtonVO.icon)) {
            int i5 = ColorUtilsCompanion + 29;
            ColorUtils = i5 % 128;
            return i5 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.action, somaLinkTextButtonVO.action)) {
            return false;
        }
        if (Intrinsics.areEqual(this.analytics, somaLinkTextButtonVO.analytics)) {
            return Intrinsics.areEqual(this.style, somaLinkTextButtonVO.style);
        }
        int i6 = ColorUtilsCompanion + 99;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final SomaLinkTextButtonVO copy(@JsonProperty("text") String text, @JsonProperty("icon") String icon, @JsonProperty("action") String action, @JsonProperty("analytics") AnalyticsModel analytics, @JsonProperty("style") SomaLinkTextTheme style) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        SomaLinkTextButtonVO somaLinkTextButtonVO = new SomaLinkTextButtonVO(text, icon, action, analytics, style);
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaLinkTextButtonVO;
    }

    public final SomaLinkTextTheme component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        SomaLinkTextTheme somaLinkTextTheme = this.style;
        int i5 = i3 + 41;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return somaLinkTextTheme;
    }

    public final AnalyticsModel component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.analytics;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.action;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 63;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.icon;
        int i5 = i2 + 65;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 39 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.text;
        if (i3 == 0) {
            int i4 = 32 / 0;
        }
        return str;
    }

    public static /* synthetic */ SomaLinkTextButtonVO copy$default(SomaLinkTextButtonVO somaLinkTextButtonVO, String str, String str2, String str3, AnalyticsModel analyticsModel, SomaLinkTextTheme somaLinkTextTheme, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 13;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            str = somaLinkTextButtonVO.text;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            str2 = somaLinkTextButtonVO.icon;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = somaLinkTextButtonVO.action;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            int i5 = ColorUtilsCompanion + 25;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            analyticsModel = somaLinkTextButtonVO.analytics;
        }
        AnalyticsModel analyticsModel2 = analyticsModel;
        if ((i & 16) != 0) {
            somaLinkTextTheme = somaLinkTextButtonVO.style;
        }
        return somaLinkTextButtonVO.copy(str4, str5, str6, analyticsModel2, somaLinkTextTheme);
    }

    public SomaLinkTextButtonVO() {
        this(null, null, null, null, null, 31, null);
    }
}
