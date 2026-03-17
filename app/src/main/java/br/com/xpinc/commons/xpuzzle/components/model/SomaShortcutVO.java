package br.com.xpinc.commons.xpuzzle.components.model;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b,\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0003\u0010\u000b\u001a\u00020\n\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJl\u0010\u001c\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0003\u0010\u000b\u001a\u00020\n2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\u0019J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010&R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010#\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010&R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010#\u001a\u0004\b)\u0010\u0011\"\u0004\b*\u0010&R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010#\u001a\u0004\b+\u0010\u0011\"\u0004\b,\u0010&R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010-\u001a\u0004\b\b\u0010\u0016\"\u0004\b.\u0010/R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010-\u001a\u0004\b\t\u0010\u0016\"\u0004\b0\u0010/R\"\u0010\u000b\u001a\u00020\n8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00101\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u00104R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u00105\u001a\u0004\b6\u0010\u001b\"\u0004\b7\u00108"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaShortcutVO;", "", "", "title", "image", "action", "tag", "", "isLoading", "isHighlighted", "", "count", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;ILbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Boolean;", "component6", "component7", "()I", "component8", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;ILbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaShortcutVO;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "getImage", "setImage", "getAction", "setAction", "getTag", "setTag", "Ljava/lang/Boolean;", "setLoading", "(Ljava/lang/Boolean;)V", "setHighlighted", "I", "getCount", "setCount", "(I)V", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalytics", "setAnalytics", "(Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaShortcutVO {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private String action;
    private AnalyticsModel analytics;
    private int count;
    private String image;
    private Boolean isHighlighted;
    private Boolean isLoading;
    private String tag;
    private String title;

    public SomaShortcutVO(@JsonProperty("title") String str, @JsonProperty("image") String str2, @JsonProperty("action") String str3, @JsonProperty("tag") String str4, @JsonProperty("isLoading") Boolean bool, @JsonProperty("isHighlighted") Boolean bool2, @JsonProperty("badgeCount") int i, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analyticsModel) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.image = str2;
        this.action = str3;
        this.tag = str4;
        this.isLoading = bool;
        this.isHighlighted = bool2;
        this.count = i;
        this.analytics = analyticsModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaShortcutVO(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, int i, AnalyticsModel analyticsModel, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        String str6;
        Boolean bool3;
        int i3;
        String str7 = "";
        if ((i2 & 1) != 0) {
            int i4 = FlutterError + 3;
            int i5 = i4 % 128;
            ColorUtilsCompanion = i5;
            if (i4 % 2 != 0) {
                throw null;
            }
            int i6 = i5 + 29;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            str5 = "";
        } else {
            str5 = str;
        }
        if ((i2 & 2) != 0) {
            int i9 = FlutterError + 53;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 2 % 2;
            }
            str6 = "";
        } else {
            str6 = str2;
        }
        String str8 = (i2 & 4) != 0 ? "" : str3;
        if ((i2 & 8) != 0) {
            int i11 = 2 % 2;
        } else {
            str7 = str4;
        }
        if ((i2 & 16) != 0) {
            bool3 = Boolean.FALSE;
            int i12 = 2 % 2;
        } else {
            bool3 = bool;
        }
        Boolean bool4 = (i2 & 32) != 0 ? Boolean.FALSE : bool2;
        if ((i2 & 64) != 0) {
            int i13 = FlutterError + 123;
            ColorUtilsCompanion = i13 % 128;
            int i14 = i13 % 2;
            i3 = 0;
        } else {
            i3 = i;
        }
        this(str5, str6, str8, str7, bool3, bool4, i3, (i2 & 128) == 0 ? analyticsModel : null);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.image;
        String str3 = this.action;
        String str4 = this.tag;
        Boolean bool = this.isLoading;
        Boolean bool2 = this.isHighlighted;
        int i2 = this.count;
        AnalyticsModel analyticsModel = this.analytics;
        StringBuilder sb = new StringBuilder("SomaShortcutVO(title=");
        sb.append(str);
        sb.append(", image=");
        sb.append(str2);
        sb.append(", action=");
        sb.append(str3);
        sb.append(", tag=");
        sb.append(str4);
        sb.append(", isLoading=");
        sb.append(bool);
        sb.append(", isHighlighted=");
        sb.append(bool2);
        sb.append(", count=");
        sb.append(i2);
        sb.append(", analytics=");
        sb.append(analyticsModel);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 101;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        if (i3 != 0) {
            throw null;
        }
        int i4 = FlutterError + 119;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 89 / 0;
        }
    }

    public final void setTag(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.tag = str;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setLoading(Boolean bool) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.isLoading = bool;
        int i5 = i3 + 105;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setImage(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.image = str;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setHighlighted(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.isHighlighted = bool;
        int i5 = i3 + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setCount(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        this.count = i;
        int i6 = i3 + 113;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setAnalytics(AnalyticsModel analyticsModel) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 19;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.analytics = analyticsModel;
        int i5 = i2 + 45;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setAction(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.action = str;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final Boolean isLoading() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = this.isLoading;
        if (i3 == 0) {
            int i4 = 33 / 0;
        }
        return bool;
    }

    public final Boolean isHighlighted() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isHighlighted;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.title.hashCode();
        String str = this.image;
        int iHashCode3 = 0;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.action;
        if (str2 == null) {
            int i2 = ColorUtilsCompanion + 61;
            FlutterError = i2 % 128;
            iHashCode = i2 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str2.hashCode();
        }
        String str3 = this.tag;
        int iHashCode5 = str3 == null ? 0 : str3.hashCode();
        Boolean bool = this.isLoading;
        int iHashCode6 = bool == null ? 0 : bool.hashCode();
        Boolean bool2 = this.isHighlighted;
        int iHashCode7 = bool2 == null ? 0 : bool2.hashCode();
        int i3 = this.count;
        AnalyticsModel analyticsModel = this.analytics;
        if (analyticsModel != null) {
            int i4 = ColorUtilsCompanion + 77;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                analyticsModel.hashCode();
                throw null;
            }
            iHashCode3 = analyticsModel.hashCode();
        }
        return (((((((((((((iHashCode2 * 31) + iHashCode4) * 31) + iHashCode) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + i3) * 31) + iHashCode3;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 53;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.title;
            int i4 = 86 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 37;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTag() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.tag;
        if (i3 != 0) {
            int i4 = 76 / 0;
        }
        return str;
    }

    public final String getImage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.image;
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getCount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.count;
        int i5 = i3 + 111;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    public final AnalyticsModel getAnalytics() {
        AnalyticsModel analyticsModel;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 1;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            analyticsModel = this.analytics;
            int i4 = 82 / 0;
        } else {
            analyticsModel = this.analytics;
        }
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return analyticsModel;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.action;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaShortcutVO)) {
            return false;
        }
        SomaShortcutVO somaShortcutVO = (SomaShortcutVO) other;
        if (!Intrinsics.areEqual(this.title, somaShortcutVO.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.image, somaShortcutVO.image)) {
            int i4 = ColorUtilsCompanion + 1;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.action, somaShortcutVO.action)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.tag, somaShortcutVO.tag)) {
            int i6 = ColorUtilsCompanion + 17;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.isLoading, somaShortcutVO.isLoading) || !Intrinsics.areEqual(this.isHighlighted, somaShortcutVO.isHighlighted)) {
            return false;
        }
        if (this.count == somaShortcutVO.count) {
            return Intrinsics.areEqual(this.analytics, somaShortcutVO.analytics);
        }
        int i8 = FlutterError + 105;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final SomaShortcutVO copy(@JsonProperty("title") String title, @JsonProperty("image") String image, @JsonProperty("action") String action, @JsonProperty("tag") String tag, @JsonProperty("isLoading") Boolean isLoading, @JsonProperty("isHighlighted") Boolean isHighlighted, @JsonProperty("badgeCount") int count, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        SomaShortcutVO somaShortcutVO = new SomaShortcutVO(title, image, action, tag, isLoading, isHighlighted, count, analytics);
        int i2 = ColorUtilsCompanion + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return somaShortcutVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AnalyticsModel component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        AnalyticsModel analyticsModel = this.analytics;
        int i4 = i3 + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 21 / 0;
        }
        return analyticsModel;
    }

    public final int component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.count;
        int i6 = i3 + 119;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final Boolean component6() {
        Boolean bool;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            bool = this.isHighlighted;
            int i4 = 81 / 0;
        } else {
            bool = this.isHighlighted;
        }
        int i5 = i2 + 85;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final Boolean component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.isLoading;
        int i5 = i2 + 23;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.tag;
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 39;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.image;
        int i4 = i3 + 27;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 37 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 21;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SomaShortcutVO copy$default(SomaShortcutVO somaShortcutVO, String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, int i, AnalyticsModel analyticsModel, int i2, Object obj) {
        String str5;
        String str6;
        Boolean bool3;
        int i3 = 2 % 2;
        int i4 = FlutterError + 63;
        int i5 = i4 % 128;
        ColorUtilsCompanion = i5;
        int i6 = i4 % 2;
        if ((i2 & 1) != 0) {
            int i7 = i5 + 55;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            str5 = somaShortcutVO.title;
        } else {
            str5 = str;
        }
        if ((i2 & 2) != 0) {
            int i9 = i5 + 1;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            str6 = somaShortcutVO.image;
        } else {
            str6 = str2;
        }
        String str7 = (i2 & 4) != 0 ? somaShortcutVO.action : str3;
        String str8 = (i2 & 8) != 0 ? somaShortcutVO.tag : str4;
        if ((i2 & 16) != 0) {
            bool3 = somaShortcutVO.isLoading;
            int i11 = FlutterError + 51;
            ColorUtilsCompanion = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 4 / 4;
            }
        } else {
            bool3 = bool;
        }
        SomaShortcutVO somaShortcutVOCopy = somaShortcutVO.copy(str5, str6, str7, str8, bool3, (i2 & 32) != 0 ? somaShortcutVO.isHighlighted : bool2, (i2 & 64) != 0 ? somaShortcutVO.count : i, (i2 & 128) != 0 ? somaShortcutVO.analytics : analyticsModel);
        int i13 = ColorUtilsCompanion + 17;
        FlutterError = i13 % 128;
        if (i13 % 2 != 0) {
            return somaShortcutVOCopy;
        }
        throw null;
    }

    public SomaShortcutVO() {
        this(null, null, null, null, null, null, 0, null, 255, null);
    }
}
