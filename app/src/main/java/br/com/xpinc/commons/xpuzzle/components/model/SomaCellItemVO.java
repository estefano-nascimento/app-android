package br.com.xpinc.commons.xpuzzle.components.model;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.squareup.moshi.Json;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Deprecated(message = "Use SomaCellVO instead.")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007\u0012\b\b\u0003\u0010\t\u001a\u00020\u0007\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0010J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019Jl\u0010\u001a\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\t\u001a\u00020\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b'\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u0015R\u001a\u0010\t\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b*\u0010\u0015R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b+\u0010\u0010R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010\u0019"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellItemVO;", "", "", "title", "description", "icon", "iconColor", "", "hasAction", "hasDivider", "action", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analyticsModel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "component6", "component7", "component8", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellItemVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getIcon", "getIconColor", "Z", "getHasAction", "getHasDivider", "getAction", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalyticsModel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaCellItemVO {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String action;
    private final AnalyticsModel analyticsModel;
    private final String description;
    private final boolean hasAction;
    private final boolean hasDivider;
    private final String icon;
    private final String iconColor;
    private final String title;

    public SomaCellItemVO(@JsonProperty("title") String str, @JsonProperty("description") String str2, @JsonProperty("icon") String str3, @JsonProperty("iconColor") String str4, @JsonProperty("hasAction") boolean z, @JsonProperty("hasDivider") boolean z2, @JsonProperty("action") String str5, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analyticsModel) {
        this.title = str;
        this.description = str2;
        this.icon = str3;
        this.iconColor = str4;
        this.hasAction = z;
        this.hasDivider = z2;
        this.action = str5;
        this.analyticsModel = analyticsModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaCellItemVO(String str, String str2, String str3, String str4, boolean z, boolean z2, String str5, AnalyticsModel analyticsModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        String str7;
        String str8;
        String str9 = "";
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            str6 = "";
        } else {
            str6 = str;
        }
        if ((i & 2) != 0) {
            int i3 = 2 % 2;
            str7 = "";
        } else {
            str7 = str2;
        }
        String str10 = (i & 4) != 0 ? "" : str3;
        if ((i & 8) != 0) {
            int i4 = IsEnabledMessageCompanion + 119;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
        } else {
            str9 = str4;
        }
        boolean z3 = (i & 16) != 0 ? false : z;
        boolean z4 = (i & 32) == 0 ? z2 : false;
        AnalyticsModel analyticsModel2 = null;
        if ((i & 64) != 0) {
            int i7 = ColorUtilsCompanion + 41;
            int i8 = i7 % 128;
            IsEnabledMessageCompanion = i8;
            int i9 = i7 % 2;
            int i10 = i8 + 57;
            ColorUtilsCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                int i11 = 2 % 2;
            }
            str8 = null;
        } else {
            str8 = str5;
        }
        if ((i & 128) != 0) {
            int i12 = IsEnabledMessageCompanion + 15;
            ColorUtilsCompanion = i12 % 128;
            if (i12 % 2 == 0) {
                int i13 = 2 % 2;
            }
        } else {
            analyticsModel2 = analyticsModel;
        }
        this(str6, str7, str10, str9, z3, z4, str8, analyticsModel2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.icon;
        String str4 = this.iconColor;
        boolean z = this.hasAction;
        boolean z2 = this.hasDivider;
        String str5 = this.action;
        AnalyticsModel analyticsModel = this.analyticsModel;
        StringBuilder sb = new StringBuilder("SomaCellItemVO(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(str3);
        sb.append(", iconColor=");
        sb.append(str4);
        sb.append(", hasAction=");
        sb.append(z);
        sb.append(", hasDivider=");
        sb.append(z2);
        sb.append(", action=");
        sb.append(str5);
        sb.append(", analyticsModel=");
        sb.append(analyticsModel);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int iHashCode4 = (i2 % 2 == 0 ? (str = this.title) != null : (str = this.title) != null) ? str.hashCode() : 0;
        String str2 = this.description;
        if (str2 == null) {
            int i3 = ColorUtilsCompanion + 75;
            IsEnabledMessageCompanion = i3 % 128;
            iHashCode = i3 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str2.hashCode();
        }
        String str3 = this.icon;
        if (str3 == null) {
            int i4 = IsEnabledMessageCompanion + 27;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str3.hashCode();
        }
        String str4 = this.iconColor;
        if (str4 == null) {
            int i6 = ColorUtilsCompanion + 15;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str4.hashCode();
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.hasAction);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.hasDivider);
        String str5 = this.action;
        int iHashCode5 = str5 == null ? 0 : str5.hashCode();
        AnalyticsModel analyticsModel = this.analyticsModel;
        return (((((((((((((iHashCode4 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iM) * 31) + iM2) * 31) + iHashCode5) * 31) + (analyticsModel != null ? analyticsModel.hashCode() : 0);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIconColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.iconColor;
        if (i3 == 0) {
            int i4 = 62 / 0;
        }
        return str;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.icon;
        int i4 = i2 + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean getHasDivider() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.hasDivider;
        int i5 = i3 + 45;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getHasAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 103;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        boolean z = this.hasAction;
        int i4 = i2 + 69;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 101;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AnalyticsModel getAnalyticsModel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 33;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AnalyticsModel analyticsModel = this.analyticsModel;
        int i5 = i2 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return analyticsModel;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.action;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 95;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof SomaCellItemVO)) {
            int i4 = IsEnabledMessageCompanion + 115;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        SomaCellItemVO somaCellItemVO = (SomaCellItemVO) other;
        if (!Intrinsics.areEqual(this.title, somaCellItemVO.title)) {
            int i6 = ColorUtilsCompanion;
            int i7 = i6 + 11;
            IsEnabledMessageCompanion = i7 % 128;
            boolean z = i7 % 2 == 0;
            int i8 = i6 + 101;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                return z;
            }
            throw null;
        }
        if (!Intrinsics.areEqual(this.description, somaCellItemVO.description)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.icon, somaCellItemVO.icon)) {
            int i9 = ColorUtilsCompanion + 23;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.iconColor, somaCellItemVO.iconColor) || this.hasAction != somaCellItemVO.hasAction || this.hasDivider != somaCellItemVO.hasDivider) {
            return false;
        }
        if (!Intrinsics.areEqual(this.action, somaCellItemVO.action)) {
            int i11 = ColorUtilsCompanion + 17;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.analyticsModel, somaCellItemVO.analyticsModel)) {
            return false;
        }
        int i13 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i13 % 128;
        if (i13 % 2 != 0) {
            int i14 = 63 / 0;
        }
        return true;
    }

    public final SomaCellItemVO copy(@JsonProperty("title") String title, @JsonProperty("description") String description, @JsonProperty("icon") String icon, @JsonProperty("iconColor") String iconColor, @JsonProperty("hasAction") boolean hasAction, @JsonProperty("hasDivider") boolean hasDivider, @JsonProperty("action") String action, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analyticsModel) {
        int i = 2 % 2;
        SomaCellItemVO somaCellItemVO = new SomaCellItemVO(title, description, icon, iconColor, hasAction, hasDivider, action, analyticsModel);
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaCellItemVO;
    }

    public final AnalyticsModel component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 77;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        AnalyticsModel analyticsModel = this.analyticsModel;
        int i5 = i2 + 119;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return analyticsModel;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.hasDivider;
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.hasAction;
        int i5 = i3 + 13;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.iconColor;
        int i5 = i2 + 29;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 27 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        throw null;
    }

    public static /* synthetic */ SomaCellItemVO copy$default(SomaCellItemVO somaCellItemVO, String str, String str2, String str3, String str4, boolean z, boolean z2, String str5, AnalyticsModel analyticsModel, int i, Object obj) {
        boolean z3;
        AnalyticsModel analyticsModel2;
        int i2 = 2 % 2;
        String str6 = (i & 1) != 0 ? somaCellItemVO.title : str;
        String str7 = (i & 2) != 0 ? somaCellItemVO.description : str2;
        String str8 = (i & 4) != 0 ? somaCellItemVO.icon : str3;
        String str9 = (i & 8) != 0 ? somaCellItemVO.iconColor : str4;
        boolean z4 = (i & 16) != 0 ? somaCellItemVO.hasAction : z;
        if ((i & 32) != 0) {
            int i3 = ColorUtilsCompanion + 113;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                boolean z5 = somaCellItemVO.hasDivider;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            z3 = somaCellItemVO.hasDivider;
        } else {
            z3 = z2;
        }
        String str10 = (i & 64) != 0 ? somaCellItemVO.action : str5;
        if ((i & 128) != 0) {
            int i4 = ColorUtilsCompanion + 79;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            analyticsModel2 = somaCellItemVO.analyticsModel;
        } else {
            analyticsModel2 = analyticsModel;
        }
        return somaCellItemVO.copy(str6, str7, str8, str9, z4, z3, str10, analyticsModel2);
    }

    public SomaCellItemVO() {
        this(null, null, null, null, false, false, null, null, 255, null);
    }
}
