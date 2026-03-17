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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JL\u0010\u0012\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0011"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardImageVO;", "", "", "title", "description", "image", "action", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analyticsModel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardImageVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getImage", "getAction", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalyticsModel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaCardImageVO {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String action;
    private final AnalyticsModel analyticsModel;
    private final String description;
    private final String image;
    private final String title;

    public SomaCardImageVO(@JsonProperty("title") String str, @JsonProperty("description") String str2, @JsonProperty("image") String str3, @JsonProperty("action") String str4, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analyticsModel) {
        this.title = str;
        this.description = str2;
        this.image = str3;
        this.action = str4;
        this.analyticsModel = analyticsModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaCardImageVO(String str, String str2, String str3, String str4, AnalyticsModel analyticsModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        String str6;
        AnalyticsModel analyticsModel2;
        String str7 = "";
        String str8 = (i & 1) != 0 ? "" : str;
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion + 123;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
            str5 = "";
        } else {
            str5 = str2;
        }
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessageCompanion + 125;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
        } else {
            str7 = str3;
        }
        Object obj = null;
        if ((i & 8) != 0) {
            int i6 = IsEnabledMessage + 13;
            int i7 = i6 % 128;
            IsEnabledMessageCompanion = i7;
            if (i6 % 2 == 0) {
                throw null;
            }
            int i8 = i7 + 59;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 2 % 2;
            }
            str6 = null;
        } else {
            str6 = str4;
        }
        if ((i & 16) != 0) {
            int i10 = IsEnabledMessageCompanion + 113;
            IsEnabledMessage = i10 % 128;
            if (i10 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            analyticsModel2 = null;
        } else {
            analyticsModel2 = analyticsModel;
        }
        this(str8, str5, str7, str6, analyticsModel2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.image;
        String str4 = this.action;
        AnalyticsModel analyticsModel = this.analyticsModel;
        StringBuilder sb = new StringBuilder("SomaCardImageVO(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", image=");
        sb.append(str3);
        sb.append(", action=");
        sb.append(str4);
        sb.append(", analyticsModel=");
        sb.append(analyticsModel);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 2 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        String str = this.title;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.description;
        if (str2 == null) {
            int i2 = IsEnabledMessage + 71;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        String str3 = this.image;
        if (str3 == null) {
            int i4 = IsEnabledMessageCompanion + 59;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str3.hashCode();
        }
        String str4 = this.action;
        if (str4 == null) {
            int i6 = IsEnabledMessageCompanion + 11;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str4.hashCode();
        }
        AnalyticsModel analyticsModel = this.analyticsModel;
        return (((((((iHashCode4 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (analyticsModel != null ? analyticsModel.hashCode() : 0);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getImage() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.image;
            int i4 = 53 / 0;
        } else {
            str = this.image;
        }
        int i5 = i2 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        throw null;
    }

    public final AnalyticsModel getAnalyticsModel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.analyticsModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.action;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaCardImageVO)) {
            int i2 = IsEnabledMessageCompanion + 17;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 != 0;
        }
        SomaCardImageVO somaCardImageVO = (SomaCardImageVO) other;
        if (!Intrinsics.areEqual(this.title, somaCardImageVO.title)) {
            int i3 = IsEnabledMessageCompanion + 87;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.description, somaCardImageVO.description)) {
            int i5 = IsEnabledMessageCompanion + 41;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if ((!Intrinsics.areEqual(this.image, somaCardImageVO.image)) || !Intrinsics.areEqual(this.action, somaCardImageVO.action)) {
            return false;
        }
        if (Intrinsics.areEqual(this.analyticsModel, somaCardImageVO.analyticsModel)) {
            return true;
        }
        int i7 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final SomaCardImageVO copy(@JsonProperty("title") String title, @JsonProperty("description") String description, @JsonProperty("image") String image, @JsonProperty("action") String action, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analyticsModel) {
        int i = 2 % 2;
        SomaCardImageVO somaCardImageVO = new SomaCardImageVO(title, description, image, action, analyticsModel);
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaCardImageVO;
    }

    public final AnalyticsModel component5() {
        AnalyticsModel analyticsModel;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            analyticsModel = this.analyticsModel;
            int i4 = 6 / 0;
        } else {
            analyticsModel = this.analyticsModel;
        }
        int i5 = i3 + 83;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return analyticsModel;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 39;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.image;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 84 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SomaCardImageVO copy$default(SomaCardImageVO somaCardImageVO, String str, String str2, String str3, String str4, AnalyticsModel analyticsModel, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 103;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = somaCardImageVO.title;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            str2 = somaCardImageVO.description;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            int i8 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                String str7 = somaCardImageVO.image;
                throw null;
            }
            str3 = somaCardImageVO.image;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            int i9 = IsEnabledMessageCompanion + 77;
            int i10 = i9 % 128;
            IsEnabledMessage = i10;
            int i11 = i9 % 2;
            str4 = somaCardImageVO.action;
            int i12 = i10 + 5;
            IsEnabledMessageCompanion = i12 % 128;
            if (i12 % 2 == 0) {
                int i13 = 2 / 4;
            }
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            analyticsModel = somaCardImageVO.analyticsModel;
        }
        return somaCardImageVO.copy(str5, str6, str8, str9, analyticsModel);
    }

    public SomaCardImageVO() {
        this(null, null, null, null, null, 31, null);
    }
}
