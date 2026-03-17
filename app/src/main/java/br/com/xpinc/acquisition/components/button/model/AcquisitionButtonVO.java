package br.com.xpinc.acquisition.components.button.model;

import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsVO;
import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentButtonType;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentStylesVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u0000 72\u00020\u0001:\u00017BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013J\u0010\u0010\u001b\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ`\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u0017R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b1\u0010\u0019R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b2\u0010\u0013R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b\f\u0010\u001cR\u001a\u0010\r\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00103\u001a\u0004\b4\u0010\u001cR\u001a\u0010\u000f\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00105\u001a\u0004\b6\u0010\u001f"}, d2 = {"Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "", "uniqueId", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "styles", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentButtonType;", "type", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "action", "label", "", "isEnabled", "waitValidation", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsVO;", "analytics", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentButtonType;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;Ljava/lang/String;ZZLbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsVO;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "component3", "()Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentButtonType;", "component4", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "component5", "component6", "()Z", "component7", "component8", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsVO;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentButtonType;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;Ljava/lang/String;ZZLbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsVO;)Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUniqueId", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentStylesVO;", "getStyles", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionComponentButtonType;", "getType", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "getAction", "getLabel", "Z", "getWaitValidation", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsVO;", "getAnalytics", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionButtonVO implements AcquisitionComponentVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionButtonVO DEFAULT = new AcquisitionButtonVO("", AcquisitionComponentStylesVO.INSTANCE.getDEFAULT(), AcquisitionComponentButtonType.UNKNOWN, AcquisitionActionVO.INSTANCE.getDEFAULT(), "", false, false, AcquisitionAnalyticsVO.INSTANCE.getDEFAULT());
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final AcquisitionActionVO action;
    private final AcquisitionAnalyticsVO analytics;
    private final boolean isEnabled;
    private final String label;
    private final AcquisitionComponentStylesVO styles;
    private final AcquisitionComponentButtonType type;
    private final String uniqueId;
    private final boolean waitValidation;

    public AcquisitionButtonVO(String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, AcquisitionComponentButtonType acquisitionComponentButtonType, AcquisitionActionVO acquisitionActionVO, String str2, boolean z, boolean z2, AcquisitionAnalyticsVO acquisitionAnalyticsVO) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(acquisitionComponentStylesVO, "");
        Intrinsics.checkNotNullParameter(acquisitionComponentButtonType, "");
        Intrinsics.checkNotNullParameter(acquisitionActionVO, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsVO, "");
        this.uniqueId = str;
        this.styles = acquisitionComponentStylesVO;
        this.type = acquisitionComponentButtonType;
        this.action = acquisitionActionVO;
        this.label = str2;
        this.isEnabled = z;
        this.waitValidation = z2;
        this.analytics = acquisitionAnalyticsVO;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/button/model/AcquisitionButtonVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public final AcquisitionButtonVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = FlutterError + 119;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionButtonVO acquisitionButtonVOAccess$getDEFAULT$cp = AcquisitionButtonVO.access$getDEFAULT$cp();
            int i4 = ColorUtils + 29;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return acquisitionButtonVOAccess$getDEFAULT$cp;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 35;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.uniqueId;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        AcquisitionComponentButtonType acquisitionComponentButtonType = this.type;
        AcquisitionActionVO acquisitionActionVO = this.action;
        String str2 = this.label;
        boolean z = this.isEnabled;
        boolean z2 = this.waitValidation;
        AcquisitionAnalyticsVO acquisitionAnalyticsVO = this.analytics;
        StringBuilder sb = new StringBuilder("AcquisitionButtonVO(uniqueId=");
        sb.append(str);
        sb.append(", styles=");
        sb.append(acquisitionComponentStylesVO);
        sb.append(", type=");
        sb.append(acquisitionComponentButtonType);
        sb.append(", action=");
        sb.append(acquisitionActionVO);
        sb.append(", label=");
        sb.append(str2);
        sb.append(", isEnabled=");
        sb.append(z);
        sb.append(", waitValidation=");
        sb.append(z2);
        sb.append(", analytics=");
        sb.append(acquisitionAnalyticsVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final boolean isEnabled() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isEnabled;
        int i5 = i2 + 5;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((this.uniqueId.hashCode() * 31) + this.styles.hashCode()) * 31) + this.type.hashCode()) * 31) + this.action.hashCode()) * 31) + this.label.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isEnabled)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.waitValidation)) * 31) + this.analytics.hashCode();
        int i4 = IsEnabledMessage + 57;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final boolean getWaitValidation() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.waitValidation;
        int i5 = i3 + 87;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.uniqueId;
        if (i3 != 0) {
            int i4 = 77 / 0;
        }
        return str;
    }

    public final AcquisitionComponentButtonType getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionComponentButtonType acquisitionComponentButtonType = this.type;
        if (i3 == 0) {
            int i4 = 93 / 0;
        }
        return acquisitionComponentButtonType;
    }

    public final AcquisitionComponentStylesVO getStyles() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 49;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        int i5 = i2 + 101;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionComponentStylesVO;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionAnalyticsVO getAnalytics() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionAnalyticsVO acquisitionAnalyticsVO = this.analytics;
        int i4 = i3 + 73;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionAnalyticsVO;
    }

    public final AcquisitionActionVO getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionActionVO acquisitionActionVO = this.action;
        int i5 = i2 + 25;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionActionVO;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(!(other instanceof AcquisitionButtonVO))) {
            AcquisitionButtonVO acquisitionButtonVO = (AcquisitionButtonVO) other;
            if (!Intrinsics.areEqual(this.uniqueId, acquisitionButtonVO.uniqueId) || !Intrinsics.areEqual(this.styles, acquisitionButtonVO.styles)) {
                return false;
            }
            if (this.type != acquisitionButtonVO.type) {
                int i2 = ColorUtilsCompanion + 39;
                IsEnabledMessage = i2 % 128;
                return i2 % 2 != 0;
            }
            if (!Intrinsics.areEqual(this.action, acquisitionButtonVO.action)) {
                int i3 = IsEnabledMessage + 25;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.label, acquisitionButtonVO.label)) {
                return false;
            }
            if (this.isEnabled != acquisitionButtonVO.isEnabled) {
                int i5 = IsEnabledMessage + 117;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (this.waitValidation == acquisitionButtonVO.waitValidation && Intrinsics.areEqual(this.analytics, acquisitionButtonVO.analytics)) {
                return true;
            }
        }
        return false;
    }

    public final AcquisitionButtonVO copy(String uniqueId, AcquisitionComponentStylesVO styles, AcquisitionComponentButtonType type, AcquisitionActionVO action, String label, boolean isEnabled, boolean waitValidation, AcquisitionAnalyticsVO analytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(styles, "");
        Intrinsics.checkNotNullParameter(type, "");
        Intrinsics.checkNotNullParameter(action, "");
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(analytics, "");
        AcquisitionButtonVO acquisitionButtonVO = new AcquisitionButtonVO(uniqueId, styles, type, action, label, isEnabled, waitValidation, analytics);
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionButtonVO;
    }

    public final AcquisitionAnalyticsVO component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.analytics;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 75;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.waitValidation;
        int i5 = i2 + 71;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isEnabled;
        int i5 = i3 + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 53;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionActionVO component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        AcquisitionActionVO acquisitionActionVO = this.action;
        int i4 = i3 + 71;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return acquisitionActionVO;
        }
        throw null;
    }

    public final AcquisitionComponentButtonType component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionComponentButtonType acquisitionComponentButtonType = this.type;
        if (i3 == 0) {
            int i4 = 60 / 0;
        }
        return acquisitionComponentButtonType;
    }

    public final AcquisitionComponentStylesVO component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO = this.styles;
        int i5 = i2 + 113;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionComponentStylesVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 73;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 14 / 0;
        }
        return str;
    }

    public static /* synthetic */ AcquisitionButtonVO copy$default(AcquisitionButtonVO acquisitionButtonVO, String str, AcquisitionComponentStylesVO acquisitionComponentStylesVO, AcquisitionComponentButtonType acquisitionComponentButtonType, AcquisitionActionVO acquisitionActionVO, String str2, boolean z, boolean z2, AcquisitionAnalyticsVO acquisitionAnalyticsVO, int i, Object obj) {
        AcquisitionActionVO acquisitionActionVO2;
        String str3;
        int i2 = 2 % 2;
        String str4 = (i & 1) != 0 ? acquisitionButtonVO.uniqueId : str;
        AcquisitionComponentStylesVO acquisitionComponentStylesVO2 = (i & 2) != 0 ? acquisitionButtonVO.styles : acquisitionComponentStylesVO;
        AcquisitionComponentButtonType acquisitionComponentButtonType2 = (i & 4) != 0 ? acquisitionButtonVO.type : acquisitionComponentButtonType;
        if ((i & 8) != 0) {
            int i3 = IsEnabledMessage + 51;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                AcquisitionActionVO acquisitionActionVO3 = acquisitionButtonVO.action;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            acquisitionActionVO2 = acquisitionButtonVO.action;
        } else {
            acquisitionActionVO2 = acquisitionActionVO;
        }
        if ((i & 16) != 0) {
            int i4 = IsEnabledMessage + 67;
            int i5 = i4 % 128;
            ColorUtilsCompanion = i5;
            int i6 = i4 % 2;
            str3 = acquisitionButtonVO.label;
            int i7 = i5 + 117;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        } else {
            str3 = str2;
        }
        return acquisitionButtonVO.copy(str4, acquisitionComponentStylesVO2, acquisitionComponentButtonType2, acquisitionActionVO2, str3, (i & 32) != 0 ? acquisitionButtonVO.isEnabled : z, (i & 64) != 0 ? acquisitionButtonVO.waitValidation : z2, (i & 128) != 0 ? acquisitionButtonVO.analytics : acquisitionAnalyticsVO);
    }

    public static final /* synthetic */ AcquisitionButtonVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionButtonVO acquisitionButtonVO = DEFAULT;
        int i5 = i3 + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionButtonVO;
        }
        throw null;
    }
}
