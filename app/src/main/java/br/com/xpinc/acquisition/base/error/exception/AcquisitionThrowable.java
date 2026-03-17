package br.com.xpinc.acquisition.base.error.exception;

import br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/acquisition/base/error/exception/AcquisitionThrowable;", "", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "ColorUtilsCompanion", "()Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorVO;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionThrowable extends Throwable {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AcquisitionErrorVO IsEnabledMessageCompanion;

    public AcquisitionThrowable(AcquisitionErrorVO acquisitionErrorVO) {
        Intrinsics.checkNotNullParameter(acquisitionErrorVO, "");
        this.IsEnabledMessageCompanion = acquisitionErrorVO;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        AcquisitionErrorVO acquisitionErrorVO = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("AcquisitionThrowable(IsEnabledMessageCompanion=");
        sb.append(acquisitionErrorVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            iHashCode = this.IsEnabledMessageCompanion.hashCode();
            int i3 = 27 / 0;
        } else {
            iHashCode = this.IsEnabledMessageCompanion.hashCode();
        }
        int i4 = IsEnabledMessageCompanion + 111;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final AcquisitionErrorVO ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 25;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        AcquisitionErrorVO acquisitionErrorVO = this.IsEnabledMessageCompanion;
        int i4 = i2 + 111;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 37 / 0;
        }
        return acquisitionErrorVO;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof AcquisitionThrowable)) {
            int i5 = i3 + 47;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((AcquisitionThrowable) p0).IsEnabledMessageCompanion)) {
            int i7 = ColorUtilsCompanion + 11;
            int i8 = i7 % 128;
            IsEnabledMessageCompanion = i8;
            z = i7 % 2 != 0;
            int i9 = i8 + 95;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
        }
        return z;
    }
}
