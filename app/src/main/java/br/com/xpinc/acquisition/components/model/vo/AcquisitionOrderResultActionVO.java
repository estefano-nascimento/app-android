package br.com.xpinc.acquisition.components.model.vo;

import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;", "", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", EventMetricsAggregator.TECHNOLOGY_TYPE, "<init>", "(Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;)V", "component1", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "copy", "(Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "getAndroid", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionOrderResultActionVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final AcquisitionOrderResultActionVO DEFAULT = new AcquisitionOrderResultActionVO(AcquisitionActionVO.INSTANCE.getDEFAULT());
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final AcquisitionActionVO android;

    public AcquisitionOrderResultActionVO(AcquisitionActionVO acquisitionActionVO) {
        Intrinsics.checkNotNullParameter(acquisitionActionVO, "");
        this.android = acquisitionActionVO;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionOrderResultActionVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public final AcquisitionOrderResultActionVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return AcquisitionOrderResultActionVO.access$getDEFAULT$cp();
            }
            AcquisitionOrderResultActionVO.access$getDEFAULT$cp();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtilsCompanion + 97;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionActionVO acquisitionActionVO = this.android;
        StringBuilder sb = new StringBuilder("AcquisitionOrderResultActionVO(android=");
        sb.append(acquisitionActionVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.android.hashCode();
        int i4 = FlutterError + 73;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final AcquisitionActionVO getAndroid() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionActionVO acquisitionActionVO = this.android;
        int i5 = i3 + 45;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionActionVO;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionOrderResultActionVO)) {
            int i2 = FlutterError;
            int i3 = i2 + 57;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 73;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.android, ((AcquisitionOrderResultActionVO) other).android)) {
            return true;
        }
        int i7 = FlutterError;
        int i8 = i7 + 43;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        int i10 = i7 + 19;
        IsEnabledMessage = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final AcquisitionOrderResultActionVO copy(AcquisitionActionVO android2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(android2, "");
        AcquisitionOrderResultActionVO acquisitionOrderResultActionVO = new AcquisitionOrderResultActionVO(android2);
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionOrderResultActionVO;
    }

    public final AcquisitionActionVO component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        AcquisitionActionVO acquisitionActionVO = this.android;
        int i4 = i2 + 41;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionActionVO;
    }

    public static /* synthetic */ AcquisitionOrderResultActionVO copy$default(AcquisitionOrderResultActionVO acquisitionOrderResultActionVO, AcquisitionActionVO acquisitionActionVO, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 9;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 101;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            acquisitionActionVO = acquisitionOrderResultActionVO.android;
            if (i7 != 0) {
                int i8 = 43 / 0;
            }
        }
        return acquisitionOrderResultActionVO.copy(acquisitionActionVO);
    }

    public static final /* synthetic */ AcquisitionOrderResultActionVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        AcquisitionOrderResultActionVO acquisitionOrderResultActionVO = DEFAULT;
        int i4 = i3 + 81;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionOrderResultActionVO;
    }
}
