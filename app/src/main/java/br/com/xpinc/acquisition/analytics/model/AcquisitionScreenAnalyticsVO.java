package br.com.xpinc.acquisition.analytics.model;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\t"}, d2 = {"Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "screenView", "ecommerce", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)V", "component1", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "component2", "component3", "copy", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "getScreenView", "getEcommerce", "getError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionScreenAnalyticsVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionScreenAnalyticsVO DEFAULT = new AcquisitionScreenAnalyticsVO(AcquisitionAnalyticsEventVO.INSTANCE.getDEFAULT(), AcquisitionAnalyticsEventVO.INSTANCE.getDEFAULT(), AcquisitionAnalyticsEventVO.INSTANCE.getDEFAULT());
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private final AcquisitionAnalyticsEventVO ecommerce;
    private final AcquisitionAnalyticsEventVO error;
    private final AcquisitionAnalyticsEventVO screenView;

    public AcquisitionScreenAnalyticsVO(AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO2, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO3) {
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventVO, "");
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventVO2, "");
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventVO3, "");
        this.screenView = acquisitionAnalyticsEventVO;
        this.ecommerce = acquisitionAnalyticsEventVO2;
        this.error = acquisitionAnalyticsEventVO3;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/analytics/model/AcquisitionScreenAnalyticsVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public final AcquisitionScreenAnalyticsVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 105;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return AcquisitionScreenAnalyticsVO.access$getDEFAULT$cp();
            }
            AcquisitionScreenAnalyticsVO.access$getDEFAULT$cp();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 43;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.screenView;
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO2 = this.ecommerce;
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO3 = this.error;
        StringBuilder sb = new StringBuilder("AcquisitionScreenAnalyticsVO(screenView=");
        sb.append(acquisitionAnalyticsEventVO);
        sb.append(", ecommerce=");
        sb.append(acquisitionAnalyticsEventVO2);
        sb.append(", error=");
        sb.append(acquisitionAnalyticsEventVO3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((this.screenView.hashCode() - 67) << this.ecommerce.hashCode()) >> 6) - this.error.hashCode() : (((this.screenView.hashCode() * 31) + this.ecommerce.hashCode()) * 31) + this.error.hashCode();
        int i3 = FlutterError + 63;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 18 / 0;
        }
        return iHashCode;
    }

    public final AcquisitionAnalyticsEventVO getScreenView() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.screenView;
        }
        throw null;
    }

    public final AcquisitionAnalyticsEventVO getError() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.error;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 70 / 0;
        }
        return acquisitionAnalyticsEventVO;
    }

    public final AcquisitionAnalyticsEventVO getEcommerce() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.ecommerce;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionAnalyticsEventVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 51;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 9;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                return true;
            }
            throw null;
        }
        if (!(other instanceof AcquisitionScreenAnalyticsVO)) {
            int i7 = i2 + 47;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO = (AcquisitionScreenAnalyticsVO) other;
        if (Intrinsics.areEqual(this.screenView, acquisitionScreenAnalyticsVO.screenView)) {
            return Intrinsics.areEqual(this.ecommerce, acquisitionScreenAnalyticsVO.ecommerce) && Intrinsics.areEqual(this.error, acquisitionScreenAnalyticsVO.error);
        }
        int i9 = FlutterError;
        int i10 = i9 + 87;
        ColorUtils = i10 % 128;
        int i11 = i10 % 2;
        int i12 = i9 + 69;
        ColorUtils = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    public final AcquisitionScreenAnalyticsVO copy(AcquisitionAnalyticsEventVO screenView, AcquisitionAnalyticsEventVO ecommerce, AcquisitionAnalyticsEventVO error) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(screenView, "");
        Intrinsics.checkNotNullParameter(ecommerce, "");
        Intrinsics.checkNotNullParameter(error, "");
        AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO = new AcquisitionScreenAnalyticsVO(screenView, ecommerce, error);
        int i2 = ColorUtils + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionScreenAnalyticsVO;
    }

    public final AcquisitionAnalyticsEventVO component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.error;
        }
        throw null;
    }

    public final AcquisitionAnalyticsEventVO component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ecommerce;
        }
        throw null;
    }

    public final AcquisitionAnalyticsEventVO component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 37;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO = this.screenView;
        int i4 = i2 + 25;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 51 / 0;
        }
        return acquisitionAnalyticsEventVO;
    }

    public static /* synthetic */ AcquisitionScreenAnalyticsVO copy$default(AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO2, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 21;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            acquisitionAnalyticsEventVO = acquisitionScreenAnalyticsVO.screenView;
        }
        if ((i & 2) != 0) {
            int i8 = i3 + 33;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            acquisitionAnalyticsEventVO2 = acquisitionScreenAnalyticsVO.ecommerce;
        }
        if ((i & 4) != 0) {
            acquisitionAnalyticsEventVO3 = acquisitionScreenAnalyticsVO.error;
        }
        return acquisitionScreenAnalyticsVO.copy(acquisitionAnalyticsEventVO, acquisitionAnalyticsEventVO2, acquisitionAnalyticsEventVO3);
    }

    public static final /* synthetic */ AcquisitionScreenAnalyticsVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        AcquisitionScreenAnalyticsVO acquisitionScreenAnalyticsVO = DEFAULT;
        int i4 = i2 + 73;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
        return acquisitionScreenAnalyticsVO;
    }
}
