package br.com.xpinc.acquisition.analytics.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsVO;", "", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceEventVO;", "ecommerce", "", "custom", "<init>", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceEventVO;Ljava/util/List;)V", "component1", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceEventVO;", "component2", "()Ljava/util/List;", "copy", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceEventVO;Ljava/util/List;)Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEcommerceEventVO;", "getEcommerce", "Ljava/util/List;", "getCustom", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionAnalyticsVO {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionAnalyticsVO DEFAULT = new AcquisitionAnalyticsVO(AcquisitionAnalyticsEcommerceEventVO.INSTANCE.getDEFAULT(), CollectionsKt.emptyList());
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final List<AcquisitionAnalyticsVO> custom;
    private final AcquisitionAnalyticsEcommerceEventVO ecommerce;

    public AcquisitionAnalyticsVO(AcquisitionAnalyticsEcommerceEventVO acquisitionAnalyticsEcommerceEventVO, List<AcquisitionAnalyticsVO> list) {
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEcommerceEventVO, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.ecommerce = acquisitionAnalyticsEcommerceEventVO;
        this.custom = list;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public final AcquisitionAnalyticsVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 119;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionAnalyticsVO acquisitionAnalyticsVOAccess$getDEFAULT$cp = AcquisitionAnalyticsVO.access$getDEFAULT$cp();
            int i4 = IsEnabledMessageCompanion + 121;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return acquisitionAnalyticsVOAccess$getDEFAULT$cp;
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
        int i = IsEnabledMessageCompanion + 123;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionAnalyticsEcommerceEventVO acquisitionAnalyticsEcommerceEventVO = this.ecommerce;
        List<AcquisitionAnalyticsVO> list = this.custom;
        StringBuilder sb = new StringBuilder("AcquisitionAnalyticsVO(ecommerce=");
        sb.append(acquisitionAnalyticsEcommerceEventVO);
        sb.append(", custom=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (this.ecommerce.hashCode() << 58) >> this.custom.hashCode() : (this.ecommerce.hashCode() * 31) + this.custom.hashCode();
        int i3 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionAnalyticsEcommerceEventVO getEcommerce() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionAnalyticsEcommerceEventVO acquisitionAnalyticsEcommerceEventVO = this.ecommerce;
        int i5 = i3 + 23;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 4 / 0;
        }
        return acquisitionAnalyticsEcommerceEventVO;
    }

    public final List<AcquisitionAnalyticsVO> getCustom() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<AcquisitionAnalyticsVO> list = this.custom;
        int i5 = i2 + 53;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (other instanceof AcquisitionAnalyticsVO) {
            AcquisitionAnalyticsVO acquisitionAnalyticsVO = (AcquisitionAnalyticsVO) other;
            return Intrinsics.areEqual(this.ecommerce, acquisitionAnalyticsVO.ecommerce) && !(Intrinsics.areEqual(this.custom, acquisitionAnalyticsVO.custom) ^ true);
        }
        int i4 = IsEnabledMessage + 5;
        int i5 = i4 % 128;
        ColorUtilsCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 77;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final AcquisitionAnalyticsVO copy(AcquisitionAnalyticsEcommerceEventVO ecommerce, List<AcquisitionAnalyticsVO> custom) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(ecommerce, "");
        Intrinsics.checkNotNullParameter(custom, "");
        AcquisitionAnalyticsVO acquisitionAnalyticsVO = new AcquisitionAnalyticsVO(ecommerce, custom);
        int i2 = IsEnabledMessage + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 89 / 0;
        }
        return acquisitionAnalyticsVO;
    }

    public final List<AcquisitionAnalyticsVO> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.custom;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionAnalyticsEcommerceEventVO component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionAnalyticsEcommerceEventVO acquisitionAnalyticsEcommerceEventVO = this.ecommerce;
        int i5 = i2 + 61;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionAnalyticsEcommerceEventVO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionAnalyticsVO copy$default(AcquisitionAnalyticsVO acquisitionAnalyticsVO, AcquisitionAnalyticsEcommerceEventVO acquisitionAnalyticsEcommerceEventVO, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 107;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            acquisitionAnalyticsEcommerceEventVO = acquisitionAnalyticsVO.ecommerce;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 75;
            int i6 = i5 % 128;
            ColorUtilsCompanion = i6;
            int i7 = i5 % 2;
            List<AcquisitionAnalyticsVO> list2 = acquisitionAnalyticsVO.custom;
            int i8 = i6 + 41;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            list = list2;
        }
        return acquisitionAnalyticsVO.copy(acquisitionAnalyticsEcommerceEventVO, list);
    }

    public static final /* synthetic */ AcquisitionAnalyticsVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionAnalyticsVO acquisitionAnalyticsVO = DEFAULT;
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionAnalyticsVO;
    }
}
