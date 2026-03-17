package br.com.xpinc.acquisition.components.datepickerinput.model;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u0010\u0010\u001d\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0015J\u0010\u0010 \u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b\"\u0010#Jt\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010HÆ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u000e2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00100\u001a\u0004\b1\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b3\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b4\u0010\u0015R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010.\u001a\u0004\b5\u0010\u0015R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b6\u0010\u0015R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00107\u001a\u0004\b8\u0010\u001eR\u001a\u0010\r\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b9\u0010\u0015R\u001a\u0010\u000f\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010:\u001a\u0004\b\u000f\u0010!R\u001a\u0010\u0011\u001a\u00020\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010;\u001a\u0004\b<\u0010#"}, d2 = {"Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "", "uniqueId", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "styles", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "action", "label", "text", "icon", "Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerWarningVO;", "warning", "endpoint", "", "isEnabled", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "analytics", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerWarningVO;Ljava/lang/String;ZLbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "component3", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "component4", "component5", "component6", "component7", "()Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerWarningVO;", "component8", "component9", "()Z", "component10", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerWarningVO;Ljava/lang/String;ZLbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerVO;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUniqueId", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "getStyles", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "getAction", "getLabel", "getText", "getIcon", "Lbr/com/xpinc/acquisition/components/datepickerinput/model/AcquisitionDatePickerWarningVO;", "getWarning", "getEndpoint", "Z", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "getAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionDatePickerVO implements AcquisitionComponentVO {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final AcquisitionActionVO action;
    private final AcquisitionAnalyticsEventVO analytics;
    private final String endpoint;
    private final String icon;
    private final boolean isEnabled;
    private final String label;
    private final AcquisitionComponentStylesVO styles;
    private final String text;
    private final String uniqueId;
    private final AcquisitionDatePickerWarningVO warning;

    public AcquisitionDatePickerVO(String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, AcquisitionActionVO acquisitionActionVO, String str2, String str3, String str4, AcquisitionDatePickerWarningVO acquisitionDatePickerWarningVO, String str5, boolean z, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesVO, "");
        Intrinsics.checkNotNullParameter(acquisitionActionVO, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(acquisitionDatePickerWarningVO, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventVO, "");
        this.uniqueId = str;
        this.styles = acquisitionComponentStylesVO;
        this.action = acquisitionActionVO;
        this.label = str2;
        this.text = str3;
        this.icon = str4;
        this.warning = acquisitionDatePickerWarningVO;
        this.endpoint = str5;
        this.isEnabled = z;
        this.analytics = acquisitionAnalyticsEventVO;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.uniqueId;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        AcquisitionActionVO acquisitionActionVO = this.action;
        String str2 = this.label;
        String str3 = this.text;
        String str4 = this.icon;
        AcquisitionDatePickerWarningVO acquisitionDatePickerWarningVO = this.warning;
        String str5 = this.endpoint;
        boolean z = this.isEnabled;
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.analytics;
        StringBuilder sb = new StringBuilder("AcquisitionDatePickerVO(uniqueId=");
        sb.append(str);
        sb.append(", styles=");
        sb.append(acquisitionComponentStylesVO);
        sb.append(", action=");
        sb.append(acquisitionActionVO);
        sb.append(", label=");
        sb.append(str2);
        sb.append(", text=");
        sb.append(str3);
        sb.append(", icon=");
        sb.append(str4);
        sb.append(", warning=");
        sb.append(acquisitionDatePickerWarningVO);
        sb.append(", endpoint=");
        sb.append(str5);
        sb.append(", isEnabled=");
        sb.append(z);
        sb.append(", analytics=");
        sb.append(acquisitionAnalyticsEventVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 119;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isEnabled;
        int i5 = i2 + 17;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 48 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((((((this.uniqueId.hashCode() * 31) + this.styles.hashCode()) * 31) + this.action.hashCode()) * 31) + this.label.hashCode()) * 31) + this.text.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.warning.hashCode()) * 31) + this.endpoint.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isEnabled)) * 31) + this.analytics.hashCode();
        int i4 = IsEnabledMessageCompanion + 113;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final AcquisitionDatePickerWarningVO getWarning() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AcquisitionDatePickerWarningVO acquisitionDatePickerWarningVO = this.warning;
        int i5 = i3 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 41 / 0;
        }
        return acquisitionDatePickerWarningVO;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 15;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 88 / 0;
        }
        return str;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.text;
        }
        throw null;
    }

    public final AcquisitionComponentStylesVO getStyles() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        int i5 = i3 + 125;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionComponentStylesVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 101;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getEndpoint() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.endpoint;
        int i5 = i3 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionAnalyticsEventVO getAnalytics() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.analytics;
        if (i3 != 0) {
            int i4 = 73 / 0;
        }
        return acquisitionAnalyticsEventVO;
    }

    public final AcquisitionActionVO getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionActionVO acquisitionActionVO = this.action;
        int i5 = i2 + 53;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionActionVO;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 35;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AcquisitionDatePickerVO)) {
            return false;
        }
        AcquisitionDatePickerVO acquisitionDatePickerVO = (AcquisitionDatePickerVO) other;
        if (!Intrinsics.areEqual(this.uniqueId, acquisitionDatePickerVO.uniqueId)) {
            int i4 = FlutterError + 125;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.styles, acquisitionDatePickerVO.styles) || !Intrinsics.areEqual(this.action, acquisitionDatePickerVO.action)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.label, acquisitionDatePickerVO.label)) {
            int i6 = FlutterError + 1;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        Object obj = null;
        if (!Intrinsics.areEqual(this.text, acquisitionDatePickerVO.text)) {
            int i8 = FlutterError + 37;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual(this.icon, acquisitionDatePickerVO.icon)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.warning, acquisitionDatePickerVO.warning)) {
            int i9 = FlutterError + 125;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.endpoint, acquisitionDatePickerVO.endpoint)) {
            int i10 = FlutterError + 105;
            IsEnabledMessageCompanion = i10 % 128;
            return i10 % 2 == 0;
        }
        if (this.isEnabled != acquisitionDatePickerVO.isEnabled) {
            return false;
        }
        if (Intrinsics.areEqual(this.analytics, acquisitionDatePickerVO.analytics)) {
            return true;
        }
        int i11 = IsEnabledMessageCompanion + 91;
        FlutterError = i11 % 128;
        if (i11 % 2 == 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }

    public final AcquisitionDatePickerVO copy(String uniqueId, AcquisitionComponentStylesVO styles, AcquisitionActionVO action, String label, String text, String icon, AcquisitionDatePickerWarningVO warning, String endpoint, boolean isEnabled, AcquisitionAnalyticsEventVO analytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(styles, "");
        Intrinsics.checkNotNullParameter(action, "");
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(text, "");
        Intrinsics.checkNotNullParameter(icon, "");
        Intrinsics.checkNotNullParameter(warning, "");
        Intrinsics.checkNotNullParameter(endpoint, "");
        Intrinsics.checkNotNullParameter(analytics, "");
        AcquisitionDatePickerVO acquisitionDatePickerVO = new AcquisitionDatePickerVO(uniqueId, styles, action, label, text, icon, warning, endpoint, isEnabled, analytics);
        int i2 = FlutterError + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionDatePickerVO;
    }

    public final boolean component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.isEnabled;
        int i5 = i3 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.endpoint;
        int i5 = i3 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionDatePickerWarningVO component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionDatePickerWarningVO acquisitionDatePickerWarningVO = this.warning;
        int i5 = i2 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 15 / 0;
        }
        return acquisitionDatePickerWarningVO;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.icon;
        int i5 = i2 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.text;
        int i5 = i2 + 83;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionActionVO component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        AcquisitionActionVO acquisitionActionVO = this.action;
        int i4 = i2 + 125;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionActionVO;
    }

    public final AcquisitionComponentStylesVO component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        int i5 = i2 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionComponentStylesVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionAnalyticsEventVO component10() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.analytics;
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        return acquisitionAnalyticsEventVO;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 65;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionDatePickerVO copy$default(AcquisitionDatePickerVO acquisitionDatePickerVO, String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, AcquisitionActionVO acquisitionActionVO, String str2, String str3, String str4, AcquisitionDatePickerWarningVO acquisitionDatePickerWarningVO, String str5, boolean z, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, int i, Object obj) {
        AcquisitionComponentStylesVO acquisitionComponentStylesVO2;
        boolean z2;
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO2;
        int i2 = 2 % 2;
        String str6 = (i & 1) != 0 ? acquisitionDatePickerVO.uniqueId : str;
        if ((i & 2) != 0) {
            int i3 = FlutterError + 83;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            acquisitionComponentStylesVO2 = acquisitionDatePickerVO.styles;
            int i6 = i4 + 99;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        } else {
            acquisitionComponentStylesVO2 = acquisitionComponentStylesVO;
        }
        AcquisitionActionVO acquisitionActionVO2 = (i & 4) != 0 ? acquisitionDatePickerVO.action : acquisitionActionVO;
        String str7 = (i & 8) != 0 ? acquisitionDatePickerVO.label : str2;
        String str8 = (i & 16) != 0 ? acquisitionDatePickerVO.text : str3;
        String str9 = (i & 32) != 0 ? acquisitionDatePickerVO.icon : str4;
        AcquisitionDatePickerWarningVO acquisitionDatePickerWarningVO2 = (i & 64) != 0 ? acquisitionDatePickerVO.warning : acquisitionDatePickerWarningVO;
        String str10 = (i & 128) != 0 ? acquisitionDatePickerVO.endpoint : str5;
        if ((i & 256) != 0) {
            int i8 = IsEnabledMessageCompanion + 125;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            z2 = acquisitionDatePickerVO.isEnabled;
        } else {
            z2 = z;
        }
        if ((i & 512) != 0) {
            int i10 = FlutterError + 11;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO3 = acquisitionDatePickerVO.analytics;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            acquisitionAnalyticsEventVO2 = acquisitionDatePickerVO.analytics;
        } else {
            acquisitionAnalyticsEventVO2 = acquisitionAnalyticsEventVO;
        }
        return acquisitionDatePickerVO.copy(str6, acquisitionComponentStylesVO2, acquisitionActionVO2, str7, str8, str9, acquisitionDatePickerWarningVO2, str10, z2, acquisitionAnalyticsEventVO2);
    }
}
