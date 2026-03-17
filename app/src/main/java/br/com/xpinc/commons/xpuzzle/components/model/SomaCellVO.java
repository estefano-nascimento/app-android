package br.com.xpinc.commons.xpuzzle.components.model;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001Bs\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0013J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0013J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0013J|\u0010 \u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b-\u0010\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b.\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b0\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b2\u0010\u001bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b3\u0010\u0013R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00104\u001a\u0004\b5\u0010\u001eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010)\u001a\u0004\b6\u0010\u0013"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellVO;", "", "", "title", "description", "", "hasDivisor", "badgeText", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellControlType;", "controlType", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellImageType;", "imageType", "action", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analytics", "skeleton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellControlType;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellImageType;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Boolean;", "component4", "component5", "()Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellControlType;", "component6", "()Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellImageType;", "component7", "component8", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellControlType;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellImageType;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;Ljava/lang/String;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "Ljava/lang/Boolean;", "getHasDivisor", "getBadgeText", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellControlType;", "getControlType", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCellImageType;", "getImageType", "getAction", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalytics", "getSkeleton"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaCellVO {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String action;
    private final AnalyticsModel analytics;
    private final String badgeText;
    private final SomaCellControlType controlType;
    private final String description;
    private final Boolean hasDivisor;
    private final SomaCellImageType imageType;
    private final String skeleton;
    private final String title;

    public SomaCellVO(@JsonProperty("title") String str, @JsonProperty("description") String str2, @JsonProperty("hasDivisor") Boolean bool, @JsonProperty("badgeText") String str3, @JsonProperty("controlType") SomaCellControlType somaCellControlType, @JsonProperty("imageType") SomaCellImageType somaCellImageType, @JsonProperty("action") String str4, @JsonProperty("analytics") AnalyticsModel analyticsModel, @JsonProperty("skeleton") String str5) {
        this.title = str;
        this.description = str2;
        this.hasDivisor = bool;
        this.badgeText = str3;
        this.controlType = somaCellControlType;
        this.imageType = somaCellImageType;
        this.action = str4;
        this.analytics = analyticsModel;
        this.skeleton = str5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaCellVO(String str, String str2, Boolean bool, String str3, SomaCellControlType somaCellControlType, SomaCellImageType somaCellImageType, String str4, AnalyticsModel analyticsModel, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        String str7;
        String str8;
        SomaCellControlType somaCellControlType2;
        String str9;
        String str10 = "";
        if ((i & 1) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 119;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                analyticsModel.hashCode();
                throw null;
            }
            int i4 = i2 + 59;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str6 = "";
        } else {
            str6 = str;
        }
        if ((i & 2) != 0) {
            int i7 = 2 % 2;
            str7 = null;
        } else {
            str7 = str2;
        }
        Boolean bool2 = (i & 4) != 0 ? Boolean.FALSE : bool;
        if ((i & 8) != 0) {
            int i8 = FlutterError + 119;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                throw null;
            }
            str8 = null;
        } else {
            str8 = str3;
        }
        if ((i & 16) != 0) {
            int i9 = FlutterError + 71;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 == 0) {
                throw null;
            }
            somaCellControlType2 = null;
        } else {
            somaCellControlType2 = somaCellControlType;
        }
        SomaCellImageType somaCellImageType2 = (i & 32) != 0 ? null : somaCellImageType;
        if ((i & 64) != 0) {
            int i10 = FlutterError + 31;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            str9 = null;
        } else {
            str9 = str4;
        }
        analyticsModel = (i & 128) == 0 ? analyticsModel : null;
        if ((i & 256) != 0) {
            int i12 = FlutterError + 123;
            int i13 = i12 % 128;
            IsEnabledMessage = i13;
            if (i12 % 2 == 0) {
                int i14 = 50 / 0;
            }
            int i15 = i13 + 25;
            FlutterError = i15 % 128;
            if (i15 % 2 == 0) {
                int i16 = 2 % 2;
            }
        } else {
            str10 = str5;
        }
        this(str6, str7, bool2, str8, somaCellControlType2, somaCellImageType2, str9, analyticsModel, str10);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        Boolean bool = this.hasDivisor;
        String str3 = this.badgeText;
        SomaCellControlType somaCellControlType = this.controlType;
        SomaCellImageType somaCellImageType = this.imageType;
        String str4 = this.action;
        AnalyticsModel analyticsModel = this.analytics;
        String str5 = this.skeleton;
        StringBuilder sb = new StringBuilder("SomaCellVO(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", hasDivisor=");
        sb.append(bool);
        sb.append(", badgeText=");
        sb.append(str3);
        sb.append(", controlType=");
        sb.append(somaCellControlType);
        sb.append(", imageType=");
        sb.append(somaCellImageType);
        sb.append(", action=");
        sb.append(str4);
        sb.append(", analytics=");
        sb.append(analyticsModel);
        sb.append(", skeleton=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 3 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = 2 % 2;
        String str = this.title;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        String str2 = this.description;
        int iHashCode6 = str2 == null ? 0 : str2.hashCode();
        Boolean bool = this.hasDivisor;
        if (bool == null) {
            int i2 = FlutterError + 87;
            IsEnabledMessage = i2 % 128;
            iHashCode = i2 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = bool.hashCode();
            int i3 = IsEnabledMessage + 125;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
        String str3 = this.badgeText;
        if (str3 == null) {
            int i5 = IsEnabledMessage + 39;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str3.hashCode();
            int i7 = FlutterError + 45;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        SomaCellControlType somaCellControlType = this.controlType;
        if (somaCellControlType == null) {
            int i9 = IsEnabledMessage + 125;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = somaCellControlType.hashCode();
        }
        SomaCellImageType somaCellImageType = this.imageType;
        int iHashCode7 = somaCellImageType == null ? 0 : somaCellImageType.hashCode();
        String str4 = this.action;
        int iHashCode8 = str4 == null ? 0 : str4.hashCode();
        AnalyticsModel analyticsModel = this.analytics;
        if (analyticsModel == null) {
            int i11 = FlutterError + 49;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = analyticsModel.hashCode();
        }
        String str5 = this.skeleton;
        return (((((((((((((((iHashCode5 * 31) + iHashCode6) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode4) * 31) + (str5 != null ? str5.hashCode() : 0);
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.title;
            int i4 = 68 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 79;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getSkeleton() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.skeleton;
        int i5 = i2 + 9;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final SomaCellImageType getImageType() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        SomaCellImageType somaCellImageType = this.imageType;
        int i5 = i3 + 97;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return somaCellImageType;
    }

    public final Boolean getHasDivisor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = this.hasDivisor;
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
        return bool;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 == 0) {
            int i4 = 88 / 0;
        }
        return str;
    }

    public final SomaCellControlType getControlType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        SomaCellControlType somaCellControlType = this.controlType;
        int i4 = i2 + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return somaCellControlType;
        }
        throw null;
    }

    public final String getBadgeText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.badgeText;
        int i4 = i3 + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final AnalyticsModel getAnalytics() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.analytics;
        }
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 89;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError;
            int i3 = i2 + 41;
            IsEnabledMessage = i3 % 128;
            boolean z = i3 % 2 != 0;
            int i4 = i2 + 55;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return z;
            }
            throw null;
        }
        if (!(other instanceof SomaCellVO)) {
            int i5 = IsEnabledMessage + 45;
            FlutterError = i5 % 128;
            return i5 % 2 != 0;
        }
        SomaCellVO somaCellVO = (SomaCellVO) other;
        if (!Intrinsics.areEqual(this.title, somaCellVO.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.description, somaCellVO.description)) {
            int i6 = IsEnabledMessage + 105;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.hasDivisor, somaCellVO.hasDivisor)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.badgeText, somaCellVO.badgeText)) {
            int i8 = FlutterError + 9;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 49 / 0;
            }
            return false;
        }
        if ((!Intrinsics.areEqual(this.controlType, somaCellVO.controlType)) || !Intrinsics.areEqual(this.imageType, somaCellVO.imageType) || !Intrinsics.areEqual(this.action, somaCellVO.action)) {
            return false;
        }
        if (Intrinsics.areEqual(this.analytics, somaCellVO.analytics)) {
            return Intrinsics.areEqual(this.skeleton, somaCellVO.skeleton);
        }
        int i10 = FlutterError + 71;
        IsEnabledMessage = i10 % 128;
        return i10 % 2 == 0;
    }

    public final SomaCellVO copy(@JsonProperty("title") String title, @JsonProperty("description") String description, @JsonProperty("hasDivisor") Boolean hasDivisor, @JsonProperty("badgeText") String badgeText, @JsonProperty("controlType") SomaCellControlType controlType, @JsonProperty("imageType") SomaCellImageType imageType, @JsonProperty("action") String action, @JsonProperty("analytics") AnalyticsModel analytics, @JsonProperty("skeleton") String skeleton) {
        int i = 2 % 2;
        SomaCellVO somaCellVO = new SomaCellVO(title, description, hasDivisor, badgeText, controlType, imageType, action, analytics, skeleton);
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return somaCellVO;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.skeleton;
        int i5 = i2 + 11;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AnalyticsModel component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        AnalyticsModel analyticsModel = this.analytics;
        int i5 = i2 + 93;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return analyticsModel;
        }
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 41;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final SomaCellImageType component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 7;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        SomaCellImageType somaCellImageType = this.imageType;
        int i4 = i2 + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return somaCellImageType;
        }
        obj.hashCode();
        throw null;
    }

    public final SomaCellControlType component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        SomaCellControlType somaCellControlType = this.controlType;
        int i5 = i2 + 73;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return somaCellControlType;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.badgeText;
        int i5 = i2 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Boolean bool = this.hasDivisor;
        int i5 = i3 + 65;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.title;
            int i4 = 2 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 73;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ SomaCellVO copy$default(SomaCellVO somaCellVO, String str, String str2, Boolean bool, String str3, SomaCellControlType somaCellControlType, SomaCellImageType somaCellImageType, String str4, AnalyticsModel analyticsModel, String str5, int i, Object obj) {
        String str6;
        SomaCellControlType somaCellControlType2;
        SomaCellImageType somaCellImageType2;
        String str7;
        String str8;
        int i2 = 2 % 2;
        int i3 = FlutterError + 1;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        String str9 = (i3 % 2 != 0 ? (i & 1) == 0 : (i & 1) == 0) ? str : somaCellVO.title;
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i5 = i4 + 57;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                String str10 = somaCellVO.description;
                obj2.hashCode();
                throw null;
            }
            str6 = somaCellVO.description;
        } else {
            str6 = str2;
        }
        Boolean bool2 = (i & 4) != 0 ? somaCellVO.hasDivisor : bool;
        String str11 = (i & 8) != 0 ? somaCellVO.badgeText : str3;
        if ((i & 16) != 0) {
            int i6 = i4 + 63;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            somaCellControlType2 = somaCellVO.controlType;
        } else {
            somaCellControlType2 = somaCellControlType;
        }
        if ((i & 32) != 0) {
            int i8 = FlutterError + 13;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                SomaCellImageType somaCellImageType3 = somaCellVO.imageType;
                throw null;
            }
            somaCellImageType2 = somaCellVO.imageType;
        } else {
            somaCellImageType2 = somaCellImageType;
        }
        if ((i & 64) != 0) {
            int i9 = IsEnabledMessage + 3;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                str7 = somaCellVO.action;
                int i10 = 21 / 0;
            } else {
                str7 = somaCellVO.action;
            }
        } else {
            str7 = str4;
        }
        AnalyticsModel analyticsModel2 = (i & 128) != 0 ? somaCellVO.analytics : analyticsModel;
        if ((i & 256) != 0) {
            int i11 = FlutterError + 21;
            IsEnabledMessage = i11 % 128;
            if (i11 % 2 == 0) {
                String str12 = somaCellVO.skeleton;
                obj2.hashCode();
                throw null;
            }
            str8 = somaCellVO.skeleton;
        } else {
            str8 = str5;
        }
        return somaCellVO.copy(str9, str6, bool2, str11, somaCellControlType2, somaCellImageType2, str7, analyticsModel2, str8);
    }

    public SomaCellVO() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }
}
