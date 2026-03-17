package br.com.xpinc.widgets.shared.edit.presentation.model;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\t\u001a\u00020\b\u0012\b\b\u0003\u0010\n\u001a\u00020\b\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJh\u0010\u001d\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\b\u0003\u0010\t\u001a\u00020\b2\b\b\u0003\u0010\n\u001a\u00020\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0011J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010'R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b*\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b+\u0010\u0013R\"\u0010\t\u001a\u00020\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010,\u001a\u0004\b\t\u0010\u0017\"\u0004\b-\u0010.R\"\u0010\n\u001a\u00020\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010,\u001a\u0004\b\n\u0010\u0017\"\u0004\b/\u0010.R$\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00100\u001a\u0004\b\u000b\u0010\u001a\"\u0004\b1\u00102R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00103\u001a\u0004\b4\u0010\u001c"}, d2 = {"Lbr/com/xpinc/widgets/shared/edit/presentation/model/EditItemVO;", "", "", "id", "", "title", "image", "action", "", "isFixed", "isIncluded", "isNew", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analytics", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Boolean;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Z", "component6", "component7", "()Ljava/lang/Boolean;", "component8", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Boolean;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)Lbr/com/xpinc/widgets/shared/edit/presentation/model/EditItemVO;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "setId", "(I)V", "Ljava/lang/String;", "getTitle", "getImage", "getAction", "Z", "setFixed", "(Z)V", "setIncluded", "Ljava/lang/Boolean;", "setNew", "(Ljava/lang/Boolean;)V", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class EditItemVO {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String action;
    private final AnalyticsModel analytics;
    private int id;
    private final String image;
    private boolean isFixed;
    private boolean isIncluded;
    private Boolean isNew;
    private final String title;

    public EditItemVO(@JsonProperty("id") int i, @JsonProperty("title") String str, @JsonProperty("image") String str2, @JsonProperty("action") String str3, @JsonProperty("isFixed") boolean z, @JsonProperty("isIncluded") boolean z2, @JsonProperty("isNew") Boolean bool, @JsonProperty("analytics") AnalyticsModel analyticsModel) {
        Intrinsics.checkNotNullParameter(str, "");
        this.id = i;
        this.title = str;
        this.image = str2;
        this.action = str3;
        this.isFixed = z;
        this.isIncluded = z2;
        this.isNew = bool;
        this.analytics = analyticsModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ EditItemVO(int i, String str, String str2, String str3, boolean z, boolean z2, Boolean bool, AnalyticsModel analyticsModel, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        String str5;
        boolean z3;
        if ((i2 & 2) != 0) {
            int i3 = FlutterError + 107;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 2 % 2;
            }
            str4 = "";
        } else {
            str4 = str;
        }
        AnalyticsModel analyticsModel2 = null;
        if ((i2 & 4) != 0) {
            int i5 = 2 % 2;
            str5 = null;
        } else {
            str5 = str2;
        }
        String str6 = (i2 & 8) != 0 ? null : str3;
        boolean z4 = false;
        if ((i2 & 16) != 0) {
            int i6 = ColorUtilsCompanion + 71;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            z3 = false;
        } else {
            z3 = z;
        }
        if ((i2 & 32) != 0) {
            int i8 = ColorUtilsCompanion + 59;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 2 % 2;
            }
        } else {
            z4 = z2;
        }
        Boolean bool2 = (i2 & 64) != 0 ? Boolean.FALSE : bool;
        if ((i2 & 128) != 0) {
            int i10 = 2 % 2;
        } else {
            analyticsModel2 = analyticsModel;
        }
        this(i, str4, str5, str6, z3, z4, bool2, analyticsModel2);
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.title;
        String str2 = this.image;
        String str3 = this.action;
        boolean z = this.isFixed;
        boolean z2 = this.isIncluded;
        Boolean bool = this.isNew;
        AnalyticsModel analyticsModel = this.analytics;
        StringBuilder sb = new StringBuilder("EditItemVO(id=");
        sb.append(i2);
        sb.append(", title=");
        sb.append(str);
        sb.append(", image=");
        sb.append(str2);
        sb.append(", action=");
        sb.append(str3);
        sb.append(", isFixed=");
        sb.append(z);
        sb.append(", isIncluded=");
        sb.append(z2);
        sb.append(", isNew=");
        sb.append(bool);
        sb.append(", analytics=");
        sb.append(analyticsModel);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 79;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final void setNew(Boolean bool) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.isNew = bool;
        if (i4 != 0) {
            int i5 = 81 / 0;
        }
        int i6 = i2 + 123;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setIncluded(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.isIncluded = z;
        if (i3 != 0) {
            throw null;
        }
    }

    public final void setId(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 33;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        this.id = i;
        int i6 = i3 + 47;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            throw null;
        }
    }

    public final void setFixed(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.isFixed = z;
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 101;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final Boolean isNew() {
        Boolean bool;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 23;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            bool = this.isNew;
            int i4 = 39 / 0;
        } else {
            bool = this.isNew;
        }
        int i5 = i2 + 73;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    public final boolean isIncluded() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isIncluded;
        int i5 = i2 + 63;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final boolean isFixed() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isFixed;
        int i5 = i2 + 81;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = this.id;
        int iHashCode3 = this.title.hashCode();
        String str = this.image;
        if (str == null) {
            int i3 = ColorUtilsCompanion + 65;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.action;
        if (str2 == null) {
            int i5 = ColorUtilsCompanion + 123;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isFixed);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.isIncluded);
        Boolean bool = this.isNew;
        int iHashCode4 = bool == null ? 0 : bool.hashCode();
        AnalyticsModel analyticsModel = this.analytics;
        return (((((((((((((i2 * 31) + iHashCode3) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iM) * 31) + iM2) * 31) + iHashCode4) * 31) + (analyticsModel != null ? analyticsModel.hashCode() : 0);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 76 / 0;
        }
        return str;
    }

    public final String getImage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.image;
        if (i3 == 0) {
            int i4 = 19 / 0;
        }
        return str;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 65;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.id;
        int i5 = i2 + 89;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final AnalyticsModel getAnalytics() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        AnalyticsModel analyticsModel = this.analytics;
        int i5 = i2 + 87;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return analyticsModel;
        }
        throw null;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.action;
        if (i3 == 0) {
            int i4 = 69 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditItemVO)) {
            int i2 = FlutterError + 123;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        EditItemVO editItemVO = (EditItemVO) other;
        if (this.id != editItemVO.id || !Intrinsics.areEqual(this.title, editItemVO.title) || !Intrinsics.areEqual(this.image, editItemVO.image) || !Intrinsics.areEqual(this.action, editItemVO.action) || this.isFixed != editItemVO.isFixed) {
            return false;
        }
        if (this.isIncluded != editItemVO.isIncluded) {
            int i4 = FlutterError + 125;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.isNew, editItemVO.isNew)) {
            return Intrinsics.areEqual(this.analytics, editItemVO.analytics);
        }
        int i6 = ColorUtilsCompanion + 1;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final EditItemVO copy(@JsonProperty("id") int id, @JsonProperty("title") String title, @JsonProperty("image") String image, @JsonProperty("action") String action, @JsonProperty("isFixed") boolean isFixed, @JsonProperty("isIncluded") boolean isIncluded, @JsonProperty("isNew") Boolean isNew, @JsonProperty("analytics") AnalyticsModel analytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        EditItemVO editItemVO = new EditItemVO(id, title, image, action, isFixed, isIncluded, isNew, analytics);
        int i2 = ColorUtilsCompanion + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return editItemVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AnalyticsModel component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.analytics;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean component7() {
        Boolean bool;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 107;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            bool = this.isNew;
            int i4 = 60 / 0;
        } else {
            bool = this.isNew;
        }
        int i5 = i2 + 25;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 62 / 0;
        }
        return bool;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.isIncluded;
        int i4 = i2 + 27;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 19 / 0;
        }
        return z;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isFixed;
        int i5 = i2 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.action;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 53;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.image;
        int i5 = i2 + 43;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.id;
        int i6 = i3 + 59;
        FlutterError = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 56 / 0;
        }
        return i5;
    }

    public static /* synthetic */ EditItemVO copy$default(EditItemVO editItemVO, int i, String str, String str2, String str3, boolean z, boolean z2, Boolean bool, AnalyticsModel analyticsModel, int i2, Object obj) {
        Boolean bool2;
        AnalyticsModel analyticsModel2;
        int i3 = 2 % 2;
        int i4 = (i2 & 1) != 0 ? editItemVO.id : i;
        String str4 = (i2 & 2) != 0 ? editItemVO.title : str;
        String str5 = (i2 & 4) != 0 ? editItemVO.image : str2;
        String str6 = (i2 & 8) != 0 ? editItemVO.action : str3;
        boolean z3 = (i2 & 16) != 0 ? editItemVO.isFixed : z;
        boolean z4 = (i2 & 32) != 0 ? editItemVO.isIncluded : z2;
        if ((i2 & 64) != 0) {
            int i5 = FlutterError + 101;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                bool2 = editItemVO.isNew;
                int i6 = 68 / 0;
            } else {
                bool2 = editItemVO.isNew;
            }
        } else {
            bool2 = bool;
        }
        if ((i2 & 128) != 0) {
            int i7 = ColorUtilsCompanion + 109;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                AnalyticsModel analyticsModel3 = editItemVO.analytics;
                throw null;
            }
            analyticsModel2 = editItemVO.analytics;
        } else {
            analyticsModel2 = analyticsModel;
        }
        return editItemVO.copy(i4, str4, str5, str6, z3, z4, bool2, analyticsModel2);
    }
}
