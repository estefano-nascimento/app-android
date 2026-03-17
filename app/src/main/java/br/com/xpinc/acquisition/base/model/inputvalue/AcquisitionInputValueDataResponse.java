package br.com.xpinc.acquisition.base.model.inputvalue;

import br.com.xpinc.acquisition.base.model.AcquisitionRulesResponse;
import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b&\u0010\u001fJ\u008a\u0001\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020\n2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010-\u001a\u00020,HÖ\u0001¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b/\u0010\u0017R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00100\u001a\u0004\b2\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00103\u001a\u0004\b4\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00105\u001a\u0004\b6\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b7\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00108\u001a\u0004\b\u000b\u0010\u001fR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00109\u001a\u0004\b:\u0010!R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010;\u001a\u0004\b<\u0010#R\"\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010=\u001a\u0004\b>\u0010%R\u001a\u0010\u0013\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00108\u001a\u0004\b?\u0010\u001f"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionInputValueDataResponse;", "", "", "label", "title", "", "initialValue", "Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "rules", "inputType", "", "isHidden", "Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionInformativeNotificationResponse;", "informativeNotification", "Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionCarouselOptionsResponse;", "carouselOptions", "", "Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionActionsOptionsResponse;", "actionsOptions", "disabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;Ljava/lang/String;ZLbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionInformativeNotificationResponse;Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionCarouselOptionsResponse;Ljava/util/List;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Double;", "component4", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "component5", "component6", "()Z", "component7", "()Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionInformativeNotificationResponse;", "component8", "()Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionCarouselOptionsResponse;", "component9", "()Ljava/util/List;", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;Ljava/lang/String;ZLbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionInformativeNotificationResponse;Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionCarouselOptionsResponse;Ljava/util/List;Z)Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionInputValueDataResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getTitle", "Ljava/lang/Double;", "getInitialValue", "Lbr/com/xpinc/acquisition/base/model/AcquisitionRulesResponse;", "getRules", "getInputType", "Z", "Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionInformativeNotificationResponse;", "getInformativeNotification", "Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionCarouselOptionsResponse;", "getCarouselOptions", "Ljava/util/List;", "getActionsOptions", "getDisabled"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionInputValueDataResponse {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final List<AcquisitionActionsOptionsResponse> actionsOptions;
    private final AcquisitionCarouselOptionsResponse carouselOptions;
    private final boolean disabled;
    private final AcquisitionInformativeNotificationResponse informativeNotification;
    private final Double initialValue;
    private final String inputType;
    private final boolean isHidden;
    private final String label;
    private final AcquisitionRulesResponse rules;
    private final String title;

    public AcquisitionInputValueDataResponse(String str, String str2, Double d, AcquisitionRulesResponse acquisitionRulesResponse, String str3, boolean z, AcquisitionInformativeNotificationResponse acquisitionInformativeNotificationResponse, AcquisitionCarouselOptionsResponse acquisitionCarouselOptionsResponse, List<AcquisitionActionsOptionsResponse> list, boolean z2) {
        this.label = str;
        this.title = str2;
        this.initialValue = d;
        this.rules = acquisitionRulesResponse;
        this.inputType = str3;
        this.isHidden = z;
        this.informativeNotification = acquisitionInformativeNotificationResponse;
        this.carouselOptions = acquisitionCarouselOptionsResponse;
        this.actionsOptions = list;
        this.disabled = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionInputValueDataResponse(String str, String str2, Double d, AcquisitionRulesResponse acquisitionRulesResponse, String str3, boolean z, AcquisitionInformativeNotificationResponse acquisitionInformativeNotificationResponse, AcquisitionCarouselOptionsResponse acquisitionCarouselOptionsResponse, List list, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        String str5;
        AcquisitionInformativeNotificationResponse acquisitionInformativeNotificationResponse2;
        AcquisitionCarouselOptionsResponse acquisitionCarouselOptionsResponse2;
        List list2 = null;
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            str4 = null;
        } else {
            str4 = str;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 95;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str5 = null;
        } else {
            str5 = str2;
        }
        Double d2 = (i & 4) != 0 ? null : d;
        AcquisitionRulesResponse acquisitionRulesResponse2 = (i & 8) != 0 ? null : acquisitionRulesResponse;
        String str6 = (i & 16) != 0 ? null : str3;
        boolean z3 = false;
        boolean z4 = (i & 32) != 0 ? false : z;
        if ((i & 64) != 0) {
            int i5 = IsEnabledMessage + 117;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            acquisitionInformativeNotificationResponse2 = null;
        } else {
            acquisitionInformativeNotificationResponse2 = acquisitionInformativeNotificationResponse;
        }
        if ((i & 128) != 0) {
            int i8 = ColorUtilsCompanion + 113;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            acquisitionCarouselOptionsResponse2 = null;
        } else {
            acquisitionCarouselOptionsResponse2 = acquisitionCarouselOptionsResponse;
        }
        if ((i & 256) != 0) {
            int i11 = 2 % 2;
        } else {
            list2 = list;
        }
        if ((i & 512) != 0) {
            int i12 = IsEnabledMessage + 97;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
            int i14 = 2 % 2;
        } else {
            z3 = z2;
        }
        this(str4, str5, d2, acquisitionRulesResponse2, str6, z4, acquisitionInformativeNotificationResponse2, acquisitionCarouselOptionsResponse2, list2, z3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        String str2 = this.title;
        Double d = this.initialValue;
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        String str3 = this.inputType;
        boolean z = this.isHidden;
        AcquisitionInformativeNotificationResponse acquisitionInformativeNotificationResponse = this.informativeNotification;
        AcquisitionCarouselOptionsResponse acquisitionCarouselOptionsResponse = this.carouselOptions;
        List<AcquisitionActionsOptionsResponse> list = this.actionsOptions;
        boolean z2 = this.disabled;
        StringBuilder sb = new StringBuilder("AcquisitionInputValueDataResponse(label=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", initialValue=");
        sb.append(d);
        sb.append(", rules=");
        sb.append(acquisitionRulesResponse);
        sb.append(", inputType=");
        sb.append(str3);
        sb.append(", isHidden=");
        sb.append(z);
        sb.append(", informativeNotification=");
        sb.append(acquisitionInformativeNotificationResponse);
        sb.append(", carouselOptions=");
        sb.append(acquisitionCarouselOptionsResponse);
        sb.append(", actionsOptions=");
        sb.append(list);
        sb.append(", disabled=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isHidden() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isHidden;
        int i5 = i3 + 97;
        IsEnabledMessage = i5 % 128;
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
        String str = this.label;
        int iHashCode3 = 0;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.title;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        Double d = this.initialValue;
        int iHashCode6 = d == null ? 0 : d.hashCode();
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        int iHashCode7 = acquisitionRulesResponse == null ? 0 : acquisitionRulesResponse.hashCode();
        String str3 = this.inputType;
        if (str3 == null) {
            int i2 = IsEnabledMessage + 55;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str3.hashCode();
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isHidden);
        AcquisitionInformativeNotificationResponse acquisitionInformativeNotificationResponse = this.informativeNotification;
        if (acquisitionInformativeNotificationResponse == null) {
            int i4 = IsEnabledMessage + 95;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = acquisitionInformativeNotificationResponse.hashCode();
        }
        AcquisitionCarouselOptionsResponse acquisitionCarouselOptionsResponse = this.carouselOptions;
        int iHashCode8 = acquisitionCarouselOptionsResponse == null ? 0 : acquisitionCarouselOptionsResponse.hashCode();
        List<AcquisitionActionsOptionsResponse> list = this.actionsOptions;
        if (list != null) {
            int i6 = IsEnabledMessage + 109;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                list.hashCode();
                throw null;
            }
            iHashCode3 = list.hashCode();
        }
        return (((((((((((((((((iHashCode4 * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode) * 31) + iM) * 31) + iHashCode2) * 31) + iHashCode8) * 31) + iHashCode3) * 31) + UByte$$ExternalSyntheticBackport0.m(this.disabled);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionRulesResponse getRules() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        int i5 = i3 + 109;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionRulesResponse;
        }
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.label;
        int i4 = i2 + 87;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getInputType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.inputType;
        }
        throw null;
    }

    public final Double getInitialValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.initialValue;
        int i5 = i2 + 123;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final AcquisitionInformativeNotificationResponse getInformativeNotification() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionInformativeNotificationResponse acquisitionInformativeNotificationResponse = this.informativeNotification;
        if (i3 != 0) {
            int i4 = 5 / 0;
        }
        return acquisitionInformativeNotificationResponse;
    }

    public final boolean getDisabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.disabled;
        }
        throw null;
    }

    public final AcquisitionCarouselOptionsResponse getCarouselOptions() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionCarouselOptionsResponse acquisitionCarouselOptionsResponse = this.carouselOptions;
        int i5 = i3 + 97;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionCarouselOptionsResponse;
    }

    public final List<AcquisitionActionsOptionsResponse> getActionsOptions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.actionsOptions;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionInputValueDataResponse)) {
            return false;
        }
        AcquisitionInputValueDataResponse acquisitionInputValueDataResponse = (AcquisitionInputValueDataResponse) other;
        if (!Intrinsics.areEqual(this.label, acquisitionInputValueDataResponse.label)) {
            int i2 = IsEnabledMessage + 105;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, acquisitionInputValueDataResponse.title)) {
            int i4 = ColorUtilsCompanion + 21;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.initialValue, (Object) acquisitionInputValueDataResponse.initialValue) || !Intrinsics.areEqual(this.rules, acquisitionInputValueDataResponse.rules)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.inputType, acquisitionInputValueDataResponse.inputType)) {
            int i6 = IsEnabledMessage + 47;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.isHidden != acquisitionInputValueDataResponse.isHidden) {
            int i8 = ColorUtilsCompanion + 67;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.informativeNotification, acquisitionInputValueDataResponse.informativeNotification)) {
            return false;
        }
        if (Intrinsics.areEqual(this.carouselOptions, acquisitionInputValueDataResponse.carouselOptions)) {
            return Intrinsics.areEqual(this.actionsOptions, acquisitionInputValueDataResponse.actionsOptions) && this.disabled == acquisitionInputValueDataResponse.disabled;
        }
        int i10 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final AcquisitionInputValueDataResponse copy(String label, String title, Double initialValue, AcquisitionRulesResponse rules, String inputType, boolean isHidden, AcquisitionInformativeNotificationResponse informativeNotification, AcquisitionCarouselOptionsResponse carouselOptions, List<AcquisitionActionsOptionsResponse> actionsOptions, boolean disabled) {
        int i = 2 % 2;
        AcquisitionInputValueDataResponse acquisitionInputValueDataResponse = new AcquisitionInputValueDataResponse(label, title, initialValue, rules, inputType, isHidden, informativeNotification, carouselOptions, actionsOptions, disabled);
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionInputValueDataResponse;
        }
        throw null;
    }

    public final List<AcquisitionActionsOptionsResponse> component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.actionsOptions;
        }
        throw null;
    }

    public final AcquisitionCarouselOptionsResponse component8() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionCarouselOptionsResponse acquisitionCarouselOptionsResponse = this.carouselOptions;
        int i5 = i2 + 103;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionCarouselOptionsResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionInformativeNotificationResponse component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.informativeNotification;
        }
        throw null;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        boolean z = this.isHidden;
        int i4 = i2 + 107;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.inputType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionRulesResponse component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionRulesResponse acquisitionRulesResponse = this.rules;
        int i5 = i3 + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 33 / 0;
        }
        return acquisitionRulesResponse;
    }

    public final Double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.initialValue;
        int i5 = i3 + 121;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 26 / 0;
        }
        return d;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 7;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.disabled;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.label;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionInputValueDataResponse copy$default(AcquisitionInputValueDataResponse acquisitionInputValueDataResponse, String str, String str2, Double d, AcquisitionRulesResponse acquisitionRulesResponse, String str3, boolean z, AcquisitionInformativeNotificationResponse acquisitionInformativeNotificationResponse, AcquisitionCarouselOptionsResponse acquisitionCarouselOptionsResponse, List list, boolean z2, int i, Object obj) {
        String str4;
        boolean z3;
        AcquisitionInformativeNotificationResponse acquisitionInformativeNotificationResponse2;
        AcquisitionCarouselOptionsResponse acquisitionCarouselOptionsResponse2;
        int i2 = 2 % 2;
        String str5 = (i & 1) != 0 ? acquisitionInputValueDataResponse.label : str;
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessage + 125;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str4 = acquisitionInputValueDataResponse.title;
        } else {
            str4 = str2;
        }
        Double d2 = (i & 4) != 0 ? acquisitionInputValueDataResponse.initialValue : d;
        AcquisitionRulesResponse acquisitionRulesResponse2 = (i & 8) != 0 ? acquisitionInputValueDataResponse.rules : acquisitionRulesResponse;
        String str6 = (i & 16) != 0 ? acquisitionInputValueDataResponse.inputType : str3;
        if ((i & 32) != 0) {
            int i5 = IsEnabledMessage + 55;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            z3 = acquisitionInputValueDataResponse.isHidden;
        } else {
            z3 = z;
        }
        if ((i & 64) != 0) {
            int i7 = ColorUtilsCompanion + 89;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                acquisitionInformativeNotificationResponse2 = acquisitionInputValueDataResponse.informativeNotification;
                int i8 = 75 / 0;
            } else {
                acquisitionInformativeNotificationResponse2 = acquisitionInputValueDataResponse.informativeNotification;
            }
        } else {
            acquisitionInformativeNotificationResponse2 = acquisitionInformativeNotificationResponse;
        }
        if ((i & 128) != 0) {
            acquisitionCarouselOptionsResponse2 = acquisitionInputValueDataResponse.carouselOptions;
            int i9 = IsEnabledMessage + 29;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
        } else {
            acquisitionCarouselOptionsResponse2 = acquisitionCarouselOptionsResponse;
        }
        return acquisitionInputValueDataResponse.copy(str5, str4, d2, acquisitionRulesResponse2, str6, z3, acquisitionInformativeNotificationResponse2, acquisitionCarouselOptionsResponse2, (i & 256) != 0 ? acquisitionInputValueDataResponse.actionsOptions : list, (i & 512) != 0 ? acquisitionInputValueDataResponse.disabled : z2);
    }

    public AcquisitionInputValueDataResponse() {
        this(null, null, null, null, null, false, null, null, null, false, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }
}
