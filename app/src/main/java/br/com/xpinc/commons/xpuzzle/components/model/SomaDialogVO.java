package br.com.xpinc.commons.xpuzzle.components.model;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0003\u0010\u000b\u001a\u00020\u0007\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0015J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0015J\u0012\u0010 \u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b \u0010\u001cJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u0015J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u0015J\u0012\u0010#\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b#\u0010\u001cJ¨\u0001\u0010$\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\b\u001a\u00020\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0003\u0010\u000b\u001a\u00020\u00072\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010'\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(J\u0010\u0010*\u001a\u00020)HÖ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010\u0015R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010-\u001a\u0004\b/\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b0\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b1\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b3\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00104\u001a\u0004\b5\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b\u000b\u0010\u001aR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b6\u0010\u0015R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b7\u0010\u0015R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00104\u001a\u0004\b8\u0010\u001cR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010-\u001a\u0004\b9\u0010\u0015R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010-\u001a\u0004\b:\u0010\u0015R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00104\u001a\u0004\b;\u0010\u001c"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaDialogVO;", "", "", "title", "description", "icon", "iconColor", "", "hasCloseButton", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "actionButtonAnalytics", "isRightButtonLinkButton", "rightTitleButton", "rightButtonAction", "rightButtonAnalytics", "leftTitleButton", "leftButtonAction", "leftButtonAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;ZLjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "component6", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;ZLjava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaDialogVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getIcon", "getIconColor", "Z", "getHasCloseButton", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getActionButtonAnalytics", "getRightTitleButton", "getRightButtonAction", "getRightButtonAnalytics", "getLeftTitleButton", "getLeftButtonAction", "getLeftButtonAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaDialogVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final AnalyticsModel actionButtonAnalytics;
    private final String description;
    private final boolean hasCloseButton;
    private final String icon;
    private final String iconColor;
    private final boolean isRightButtonLinkButton;
    private final String leftButtonAction;
    private final AnalyticsModel leftButtonAnalytics;
    private final String leftTitleButton;
    private final String rightButtonAction;
    private final AnalyticsModel rightButtonAnalytics;
    private final String rightTitleButton;
    private final String title;

    public SomaDialogVO(@JsonProperty("title") String str, @JsonProperty("description") String str2, @JsonProperty("icon") String str3, @JsonProperty("iconColor") String str4, @JsonProperty("hasCloseButton") boolean z, @JsonProperty("actionButtonAnalytics") AnalyticsModel analyticsModel, @JsonProperty("isRightButtonLinkButton") boolean z2, @JsonProperty("rightTitleButton") String str5, @JsonProperty("rightButtonAction") String str6, @JsonProperty("rightButtonAnalytics") AnalyticsModel analyticsModel2, @JsonProperty("leftTitleButton") String str7, @JsonProperty("leftButtonAction") String str8, @JsonProperty("leftButtonAnalytics") AnalyticsModel analyticsModel3) {
        this.title = str;
        this.description = str2;
        this.icon = str3;
        this.iconColor = str4;
        this.hasCloseButton = z;
        this.actionButtonAnalytics = analyticsModel;
        this.isRightButtonLinkButton = z2;
        this.rightTitleButton = str5;
        this.rightButtonAction = str6;
        this.rightButtonAnalytics = analyticsModel2;
        this.leftTitleButton = str7;
        this.leftButtonAction = str8;
        this.leftButtonAnalytics = analyticsModel3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaDialogVO(String str, String str2, String str3, String str4, boolean z, AnalyticsModel analyticsModel, boolean z2, String str5, String str6, AnalyticsModel analyticsModel2, String str7, String str8, AnalyticsModel analyticsModel3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str9;
        String str10;
        boolean z3;
        AnalyticsModel analyticsModel4;
        AnalyticsModel analyticsModel5;
        AnalyticsModel analyticsModel6 = null;
        String str11 = (i & 1) != 0 ? null : str;
        String str12 = (i & 2) != 0 ? null : str2;
        boolean z4 = false;
        if ((i & 4) != 0) {
            int i2 = FlutterError + 61;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 14 / 0;
            }
            str9 = null;
        } else {
            str9 = str3;
        }
        if ((i & 8) != 0) {
            int i4 = FlutterError + 15;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
            str10 = null;
        } else {
            str10 = str4;
        }
        if ((i & 16) != 0) {
            int i6 = 2 % 2;
            z3 = false;
        } else {
            z3 = z;
        }
        if ((i & 32) != 0) {
            int i7 = FlutterError + 101;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            analyticsModel4 = null;
        } else {
            analyticsModel4 = analyticsModel;
        }
        if ((i & 64) != 0) {
            int i10 = FlutterError + 77;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            int i12 = 2 % 2;
        } else {
            z4 = z2;
        }
        String str13 = (i & 128) != 0 ? null : str5;
        String str14 = (i & 256) != 0 ? null : str6;
        if ((i & 512) != 0) {
            int i13 = IsEnabledMessage + 89;
            FlutterError = i13 % 128;
            if (i13 % 2 == 0) {
                throw null;
            }
            analyticsModel5 = null;
        } else {
            analyticsModel5 = analyticsModel2;
        }
        String str15 = (i & 1024) != 0 ? null : str7;
        String str16 = (i & 2048) != 0 ? null : str8;
        if ((i & 4096) != 0) {
            int i14 = FlutterError + 11;
            IsEnabledMessage = i14 % 128;
            int i15 = i14 % 2;
        } else {
            analyticsModel6 = analyticsModel3;
        }
        this(str11, str12, str9, str10, z3, analyticsModel4, z4, str13, str14, analyticsModel5, str15, str16, analyticsModel6);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.icon;
        String str4 = this.iconColor;
        boolean z = this.hasCloseButton;
        AnalyticsModel analyticsModel = this.actionButtonAnalytics;
        boolean z2 = this.isRightButtonLinkButton;
        String str5 = this.rightTitleButton;
        String str6 = this.rightButtonAction;
        AnalyticsModel analyticsModel2 = this.rightButtonAnalytics;
        String str7 = this.leftTitleButton;
        String str8 = this.leftButtonAction;
        AnalyticsModel analyticsModel3 = this.leftButtonAnalytics;
        StringBuilder sb = new StringBuilder("SomaDialogVO(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(str3);
        sb.append(", iconColor=");
        sb.append(str4);
        sb.append(", hasCloseButton=");
        sb.append(z);
        sb.append(", actionButtonAnalytics=");
        sb.append(analyticsModel);
        sb.append(", isRightButtonLinkButton=");
        sb.append(z2);
        sb.append(", rightTitleButton=");
        sb.append(str5);
        sb.append(", rightButtonAction=");
        sb.append(str6);
        sb.append(", rightButtonAnalytics=");
        sb.append(analyticsModel2);
        sb.append(", leftTitleButton=");
        sb.append(str7);
        sb.append(", leftButtonAction=");
        sb.append(str8);
        sb.append(", leftButtonAnalytics=");
        sb.append(analyticsModel3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isRightButtonLinkButton() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isRightButtonLinkButton;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = 2 % 2;
        String str = this.title;
        if (str == null) {
            int i2 = IsEnabledMessage + 61;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.description;
        if (str2 == null) {
            int i4 = FlutterError + 39;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        String str3 = this.icon;
        int iHashCode6 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.iconColor;
        int iHashCode7 = str4 == null ? 0 : str4.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.hasCloseButton);
        AnalyticsModel analyticsModel = this.actionButtonAnalytics;
        if (analyticsModel == null) {
            int i6 = IsEnabledMessage + 57;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = analyticsModel.hashCode();
        }
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.isRightButtonLinkButton);
        String str5 = this.rightTitleButton;
        int iHashCode8 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.rightButtonAction;
        int iHashCode9 = str6 == null ? 0 : str6.hashCode();
        AnalyticsModel analyticsModel2 = this.rightButtonAnalytics;
        if (analyticsModel2 == null) {
            int i8 = FlutterError + 117;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = analyticsModel2.hashCode();
        }
        String str7 = this.leftTitleButton;
        int iHashCode10 = str7 == null ? 0 : str7.hashCode();
        String str8 = this.leftButtonAction;
        if (str8 == null) {
            int i10 = FlutterError + 71;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            iHashCode5 = 0;
        } else {
            iHashCode5 = str8.hashCode();
        }
        AnalyticsModel analyticsModel3 = this.leftButtonAnalytics;
        return (((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iM) * 31) + iHashCode3) * 31) + iM2) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode4) * 31) + iHashCode10) * 31) + iHashCode5) * 31) + (analyticsModel3 != null ? analyticsModel3.hashCode() : 0);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 49;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getRightTitleButton() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.rightTitleButton;
        int i5 = i3 + 111;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AnalyticsModel getRightButtonAnalytics() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        AnalyticsModel analyticsModel = this.rightButtonAnalytics;
        int i5 = i2 + 85;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 22 / 0;
        }
        return analyticsModel;
    }

    public final String getRightButtonAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.rightButtonAction;
        }
        throw null;
    }

    public final String getLeftTitleButton() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.leftTitleButton;
        }
        throw null;
    }

    public final AnalyticsModel getLeftButtonAnalytics() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsModel analyticsModel = this.leftButtonAnalytics;
        if (i3 == 0) {
            int i4 = 18 / 0;
        }
        return analyticsModel;
    }

    public final String getLeftButtonAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.leftButtonAction;
        if (i3 == 0) {
            int i4 = 66 / 0;
        }
        return str;
    }

    public final String getIconColor() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.iconColor;
        int i5 = i2 + 109;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 43 / 0;
        }
        return str;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.icon;
        int i5 = i2 + 89;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean getHasCloseButton() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.hasCloseButton;
        int i4 = i2 + 75;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AnalyticsModel getActionButtonAnalytics() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.actionButtonAnalytics;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 31;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            boolean z = i2 % 2 == 0;
            int i4 = i3 + 77;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof SomaDialogVO)) {
            return false;
        }
        SomaDialogVO somaDialogVO = (SomaDialogVO) other;
        if (!Intrinsics.areEqual(this.title, somaDialogVO.title) || !Intrinsics.areEqual(this.description, somaDialogVO.description) || !Intrinsics.areEqual(this.icon, somaDialogVO.icon) || (!Intrinsics.areEqual(this.iconColor, somaDialogVO.iconColor))) {
            return false;
        }
        if (this.hasCloseButton != somaDialogVO.hasCloseButton) {
            int i5 = IsEnabledMessage + 63;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.actionButtonAnalytics, somaDialogVO.actionButtonAnalytics) || this.isRightButtonLinkButton != somaDialogVO.isRightButtonLinkButton) {
            return false;
        }
        if (!Intrinsics.areEqual(this.rightTitleButton, somaDialogVO.rightTitleButton)) {
            int i7 = FlutterError + 117;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.rightButtonAction, somaDialogVO.rightButtonAction)) {
            int i9 = FlutterError + 13;
            IsEnabledMessage = i9 % 128;
            return i9 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.rightButtonAnalytics, somaDialogVO.rightButtonAnalytics)) {
            int i10 = IsEnabledMessage + 11;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.leftTitleButton, somaDialogVO.leftTitleButton) || !Intrinsics.areEqual(this.leftButtonAction, somaDialogVO.leftButtonAction)) {
            return false;
        }
        if (Intrinsics.areEqual(this.leftButtonAnalytics, somaDialogVO.leftButtonAnalytics)) {
            return true;
        }
        int i12 = IsEnabledMessage + 29;
        FlutterError = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    public final SomaDialogVO copy(@JsonProperty("title") String title, @JsonProperty("description") String description, @JsonProperty("icon") String icon, @JsonProperty("iconColor") String iconColor, @JsonProperty("hasCloseButton") boolean hasCloseButton, @JsonProperty("actionButtonAnalytics") AnalyticsModel actionButtonAnalytics, @JsonProperty("isRightButtonLinkButton") boolean isRightButtonLinkButton, @JsonProperty("rightTitleButton") String rightTitleButton, @JsonProperty("rightButtonAction") String rightButtonAction, @JsonProperty("rightButtonAnalytics") AnalyticsModel rightButtonAnalytics, @JsonProperty("leftTitleButton") String leftTitleButton, @JsonProperty("leftButtonAction") String leftButtonAction, @JsonProperty("leftButtonAnalytics") AnalyticsModel leftButtonAnalytics) {
        int i = 2 % 2;
        SomaDialogVO somaDialogVO = new SomaDialogVO(title, description, icon, iconColor, hasCloseButton, actionButtonAnalytics, isRightButtonLinkButton, rightTitleButton, rightButtonAction, rightButtonAnalytics, leftTitleButton, leftButtonAction, leftButtonAnalytics);
        int i2 = IsEnabledMessage + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return somaDialogVO;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.rightButtonAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.rightTitleButton;
        int i5 = i2 + 121;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isRightButtonLinkButton;
        }
        throw null;
    }

    public final AnalyticsModel component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AnalyticsModel analyticsModel = this.actionButtonAnalytics;
        int i5 = i3 + 55;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return analyticsModel;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.hasCloseButton;
        int i5 = i2 + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.iconColor;
        int i5 = i3 + 75;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 51;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 26 / 0;
        }
        return str;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 119;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.description;
            int i4 = 65 / 0;
        } else {
            str = this.description;
        }
        int i5 = i2 + 49;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AnalyticsModel component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.leftButtonAnalytics;
        }
        throw null;
    }

    public final String component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.leftButtonAction;
        if (i3 == 0) {
            int i4 = 38 / 0;
        }
        return str;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.leftTitleButton;
        int i5 = i2 + 19;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AnalyticsModel component10() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AnalyticsModel analyticsModel = this.rightButtonAnalytics;
        int i5 = i2 + 61;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return analyticsModel;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.title;
            int i4 = 60 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 1;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SomaDialogVO copy$default(SomaDialogVO somaDialogVO, String str, String str2, String str3, String str4, boolean z, AnalyticsModel analyticsModel, boolean z2, String str5, String str6, AnalyticsModel analyticsModel2, String str7, String str8, AnalyticsModel analyticsModel3, int i, Object obj) {
        String str9;
        String str10;
        String str11;
        int i2 = 2 % 2;
        String str12 = (i & 1) != 0 ? somaDialogVO.title : str;
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 49;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            str9 = somaDialogVO.description;
            int i6 = i4 + 63;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        } else {
            str9 = str2;
        }
        String str13 = (i & 4) != 0 ? somaDialogVO.icon : str3;
        String str14 = (i & 8) != 0 ? somaDialogVO.iconColor : str4;
        boolean z3 = (i & 16) != 0 ? somaDialogVO.hasCloseButton : z;
        AnalyticsModel analyticsModel4 = (i & 32) != 0 ? somaDialogVO.actionButtonAnalytics : analyticsModel;
        boolean z4 = (i & 64) != 0 ? somaDialogVO.isRightButtonLinkButton : z2;
        if ((i & 128) != 0) {
            str10 = somaDialogVO.rightTitleButton;
            int i8 = IsEnabledMessage + 31;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        } else {
            str10 = str5;
        }
        String str15 = (i & 256) != 0 ? somaDialogVO.rightButtonAction : str6;
        AnalyticsModel analyticsModel5 = (i & 512) != 0 ? somaDialogVO.rightButtonAnalytics : analyticsModel2;
        if ((i & 1024) != 0) {
            int i10 = IsEnabledMessage + 97;
            FlutterError = i10 % 128;
            if (i10 % 2 == 0) {
                String str16 = somaDialogVO.leftTitleButton;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str11 = somaDialogVO.leftTitleButton;
        } else {
            str11 = str7;
        }
        return somaDialogVO.copy(str12, str9, str13, str14, z3, analyticsModel4, z4, str10, str15, analyticsModel5, str11, (i & 2048) != 0 ? somaDialogVO.leftButtonAction : str8, (i & 4096) != 0 ? somaDialogVO.leftButtonAnalytics : analyticsModel3);
    }

    public SomaDialogVO() {
        this(null, null, null, null, false, null, false, null, null, null, null, null, null, 8191, null);
    }
}
