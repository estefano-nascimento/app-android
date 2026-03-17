package br.com.xpinc.commons.xpuzzle.components.model;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JV\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010!R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010!R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010!R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b(\u0010\r\"\u0004\b)\u0010!R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010\u0013\"\u0004\b,\u0010-"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaCardServiceVO;", "", "", "title", "description", "tag", "action", "icon", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)Lbr/com/xpinc/commons/xpuzzle/components/model/CollectionSomaCardServiceVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "setTitle", "(Ljava/lang/String;)V", "getDescription", "setDescription", "getTag", "setTag", "getAction", "setAction", "getIcon", "setIcon", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalytics", "setAnalytics", "(Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CollectionSomaCardServiceVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private String action;
    private AnalyticsModel analytics;
    private String description;
    private String icon;
    private String tag;
    private String title;

    public CollectionSomaCardServiceVO(@JsonProperty("title") String str, @JsonProperty("description") String str2, @JsonProperty("tag") String str3, @JsonProperty("action") String str4, @JsonProperty("icon") String str5, @JsonProperty("analytics") AnalyticsModel analyticsModel) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.description = str2;
        this.tag = str3;
        this.action = str4;
        this.icon = str5;
        this.analytics = analyticsModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CollectionSomaCardServiceVO(String str, String str2, String str3, String str4, String str5, AnalyticsModel analyticsModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        String str7;
        String str8;
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            str = "";
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 123;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str6 = "";
        } else {
            str6 = str2;
        }
        AnalyticsModel analyticsModel2 = null;
        if ((i & 4) != 0) {
            int i5 = ColorUtilsCompanion + 53;
            int i6 = i5 % 128;
            ColorUtils = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 111;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            str7 = null;
        } else {
            str7 = str3;
        }
        String str9 = (i & 8) == 0 ? str4 : "";
        if ((i & 16) != 0) {
            int i11 = ColorUtils + 113;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            int i13 = 2 % 2;
            str8 = null;
        } else {
            str8 = str5;
        }
        if ((i & 32) != 0) {
            int i14 = 2 % 2;
        } else {
            analyticsModel2 = analyticsModel;
        }
        this(str, str6, str7, str9, str8, analyticsModel2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.tag;
        String str4 = this.action;
        String str5 = this.icon;
        AnalyticsModel analyticsModel = this.analytics;
        StringBuilder sb = new StringBuilder("CollectionSomaCardServiceVO(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", tag=");
        sb.append(str3);
        sb.append(", action=");
        sb.append(str4);
        sb.append(", icon=");
        sb.append(str5);
        sb.append(", analytics=");
        sb.append(analyticsModel);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 53 / 0;
        }
    }

    public final void setTag(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 113;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.tag = str;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setIcon(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.icon = str;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 113;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setDescription(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.description = str;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setAnalytics(AnalyticsModel analyticsModel) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.analytics = analyticsModel;
        int i5 = i3 + 15;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setAction(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.action = str;
        int i5 = i3 + 27;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        int iHashCode4 = this.title.hashCode();
        String str = this.description;
        if (str == null) {
            int i2 = ColorUtils + 47;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.tag;
        if (str2 == null) {
            int i4 = ColorUtilsCompanion + 43;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        String str3 = this.action;
        int iHashCode5 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.icon;
        if (str4 == null) {
            int i6 = ColorUtilsCompanion + 69;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str4.hashCode();
        }
        AnalyticsModel analyticsModel = this.analytics;
        return (((((((((iHashCode4 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode5) * 31) + iHashCode3) * 31) + (analyticsModel != null ? analyticsModel.hashCode() : 0);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 73;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTag() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.tag;
        int i5 = i3 + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 69 / 0;
        }
        return str;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.icon;
        int i4 = i3 + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 111;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 109;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final AnalyticsModel getAnalytics() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 63;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        AnalyticsModel analyticsModel = this.analytics;
        int i4 = i2 + 85;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsModel;
        }
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 65;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 89;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof CollectionSomaCardServiceVO)) {
            return false;
        }
        CollectionSomaCardServiceVO collectionSomaCardServiceVO = (CollectionSomaCardServiceVO) other;
        if ((!Intrinsics.areEqual(this.title, collectionSomaCardServiceVO.title)) || !Intrinsics.areEqual(this.description, collectionSomaCardServiceVO.description)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.tag, collectionSomaCardServiceVO.tag)) {
            int i4 = ColorUtilsCompanion + 5;
            ColorUtils = i4 % 128;
            return i4 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.action, collectionSomaCardServiceVO.action)) {
            return Intrinsics.areEqual(this.icon, collectionSomaCardServiceVO.icon) && !(Intrinsics.areEqual(this.analytics, collectionSomaCardServiceVO.analytics) ^ true);
        }
        int i5 = ColorUtilsCompanion;
        int i6 = i5 + 23;
        ColorUtils = i6 % 128;
        boolean z = true ^ (i6 % 2 == 0);
        int i7 = i5 + 123;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return z;
    }

    public final CollectionSomaCardServiceVO copy(@JsonProperty("title") String title, @JsonProperty("description") String description, @JsonProperty("tag") String tag, @JsonProperty("action") String action, @JsonProperty("icon") String icon, @JsonProperty("analytics") AnalyticsModel analytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        CollectionSomaCardServiceVO collectionSomaCardServiceVO = new CollectionSomaCardServiceVO(title, description, tag, action, icon, analytics);
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return collectionSomaCardServiceVO;
        }
        throw null;
    }

    public final AnalyticsModel component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AnalyticsModel analyticsModel = this.analytics;
        int i5 = i3 + 83;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return analyticsModel;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.icon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 95;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 10 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 91;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tag;
        int i5 = i2 + 79;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 29;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 35;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 25 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 111;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CollectionSomaCardServiceVO copy$default(CollectionSomaCardServiceVO collectionSomaCardServiceVO, String str, String str2, String str3, String str4, String str5, AnalyticsModel analyticsModel, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = collectionSomaCardServiceVO.title;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            int i3 = ColorUtils + 37;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                String str7 = collectionSomaCardServiceVO.description;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = collectionSomaCardServiceVO.description;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = collectionSomaCardServiceVO.tag;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = collectionSomaCardServiceVO.action;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = collectionSomaCardServiceVO.icon;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            int i4 = ColorUtilsCompanion + 85;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            analyticsModel = collectionSomaCardServiceVO.analytics;
        }
        CollectionSomaCardServiceVO collectionSomaCardServiceVOCopy = collectionSomaCardServiceVO.copy(str6, str8, str9, str10, str11, analyticsModel);
        int i6 = ColorUtils + 51;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return collectionSomaCardServiceVOCopy;
    }

    public CollectionSomaCardServiceVO() {
        this(null, null, null, null, null, null, 63, null);
    }
}
