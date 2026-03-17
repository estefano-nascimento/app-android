package br.com.xpinc.acquisition.base.error.exception;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/acquisition/base/error/exception/AcquisitionActionThrowable;", "", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionActionThrowable extends Throwable {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AcquisitionActionVO FlutterError;

    public AcquisitionActionThrowable(AcquisitionActionVO acquisitionActionVO) {
        Intrinsics.checkNotNullParameter(acquisitionActionVO, "");
        this.FlutterError = acquisitionActionVO;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        AcquisitionActionVO acquisitionActionVO = this.FlutterError;
        StringBuilder sb = new StringBuilder("AcquisitionActionThrowable(FlutterError=");
        sb.append(acquisitionActionVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.FlutterError.hashCode();
        int i4 = ColorUtilsCompanion + 59;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final AcquisitionActionVO IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        throw null;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 45;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == p0) {
            return true;
        }
        if (p0 instanceof AcquisitionActionThrowable) {
            if (Intrinsics.areEqual(this.FlutterError, ((AcquisitionActionThrowable) p0).FlutterError)) {
                return true;
            }
            int i4 = ColorUtilsCompanion + 53;
            FlutterError = i4 % 128;
            return i4 % 2 != 0;
        }
        int i5 = i2 + 17;
        int i6 = i5 % 128;
        FlutterError = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 37;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }
}
