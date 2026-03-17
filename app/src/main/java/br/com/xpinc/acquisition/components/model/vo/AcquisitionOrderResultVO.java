package br.com.xpinc.acquisition.components.model.vo;

import br.com.xpinc.acquisition.analytics.model.AcquisitionScreenAnalyticsVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultVO;", "", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;", "actions", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "analytics", "<init>", "(Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;)V", "component1", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;", "component2", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "copy", "(Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;", "getActions", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "getAnalytics", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionOrderResultVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionOrderResultVO DEFAULT = new AcquisitionOrderResultVO(AcquisitionOrderResultActionVO.INSTANCE.getDEFAULT(), AcquisitionScreenAnalyticsVO.INSTANCE.getDEFAULT());
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final AcquisitionOrderResultActionVO actions;
    private final AcquisitionScreenAnalyticsVO analytics;

    public AcquisitionOrderResultVO(AcquisitionOrderResultActionVO acquisitionOrderResultActionVO, AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO) {
        Intrinsics.checkNotNullParameter(acquisitionOrderResultActionVO, "");
        Intrinsics.checkNotNullParameter(acquisitionScreenAnalyticsVO, "");
        this.actions = acquisitionOrderResultActionVO;
        this.analytics = acquisitionScreenAnalyticsVO;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public final AcquisitionOrderResultVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = ColorUtils + 71;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionOrderResultVO acquisitionOrderResultVOAccess$getDEFAULT$cp = AcquisitionOrderResultVO.access$getDEFAULT$cp();
            int i4 = ColorUtils + 63;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return acquisitionOrderResultVOAccess$getDEFAULT$cp;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 37;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 69 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionOrderResultActionVO acquisitionOrderResultActionVO = this.actions;
        AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO = this.analytics;
        StringBuilder sb = new StringBuilder("AcquisitionOrderResultVO(actions=");
        sb.append(acquisitionOrderResultActionVO);
        sb.append(", analytics=");
        sb.append(acquisitionScreenAnalyticsVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.actions.hashCode() * 31) + this.analytics.hashCode();
        int i4 = IsEnabledMessage + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final AcquisitionScreenAnalyticsVO getAnalytics() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO = this.analytics;
        int i5 = i2 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionScreenAnalyticsVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionOrderResultActionVO getActions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionOrderResultActionVO acquisitionOrderResultActionVO = this.actions;
        int i5 = i3 + 111;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionOrderResultActionVO;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 39;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            int i5 = i2 + 37;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return true;
            }
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof AcquisitionOrderResultVO)) {
            int i6 = i4 + 71;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        AcquisitionOrderResultVO acquisitionOrderResultVO = (AcquisitionOrderResultVO) other;
        if (!Intrinsics.areEqual(this.actions, acquisitionOrderResultVO.actions)) {
            return false;
        }
        if (Intrinsics.areEqual(this.analytics, acquisitionOrderResultVO.analytics)) {
            return true;
        }
        int i8 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i8 % 128;
        return i8 % 2 == 0;
    }

    public final AcquisitionOrderResultVO copy(AcquisitionOrderResultActionVO actions, AcquisitionScreenAnalyticsVO analytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(actions, "");
        Intrinsics.checkNotNullParameter(analytics, "");
        AcquisitionOrderResultVO acquisitionOrderResultVO = new AcquisitionOrderResultVO(actions, analytics);
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 46 / 0;
        }
        return acquisitionOrderResultVO;
    }

    public final AcquisitionScreenAnalyticsVO component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 59;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO = this.analytics;
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 0 / 0;
        }
        return acquisitionScreenAnalyticsVO;
    }

    public final AcquisitionOrderResultActionVO component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionOrderResultActionVO acquisitionOrderResultActionVO = this.actions;
        int i4 = i3 + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionOrderResultActionVO;
    }

    public static /* synthetic */ AcquisitionOrderResultVO copy$default(AcquisitionOrderResultVO acquisitionOrderResultVO, AcquisitionOrderResultActionVO acquisitionOrderResultActionVO, AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 3;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            acquisitionOrderResultActionVO = acquisitionOrderResultVO.actions;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 25;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO2 = acquisitionOrderResultVO.analytics;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            acquisitionScreenAnalyticsVO = acquisitionOrderResultVO.analytics;
        }
        return acquisitionOrderResultVO.copy(acquisitionOrderResultActionVO, acquisitionScreenAnalyticsVO);
    }

    public static final /* synthetic */ AcquisitionOrderResultVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionOrderResultVO acquisitionOrderResultVO = DEFAULT;
        int i5 = i2 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionOrderResultVO;
    }
}
