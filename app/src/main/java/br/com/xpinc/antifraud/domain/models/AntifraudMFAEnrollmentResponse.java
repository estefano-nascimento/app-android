package br.com.xpinc.antifraud.domain.models;

import br.com.xpinc.antifraud.MFAResultStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudMFAEnrollmentResponse;", "", "Lbr/com/xpinc/antifraud/MFAResultStatus;", "mfaEnrollmentResponse", "<init>", "(Lbr/com/xpinc/antifraud/MFAResultStatus;)V", "component1", "()Lbr/com/xpinc/antifraud/MFAResultStatus;", "copy", "(Lbr/com/xpinc/antifraud/MFAResultStatus;)Lbr/com/xpinc/antifraud/domain/models/AntifraudMFAEnrollmentResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/antifraud/MFAResultStatus;", "getMfaEnrollmentResponse"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudMFAEnrollmentResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final MFAResultStatus mfaEnrollmentResponse;

    public AntifraudMFAEnrollmentResponse(MFAResultStatus mFAResultStatus) {
        Intrinsics.checkNotNullParameter(mFAResultStatus, "");
        this.mfaEnrollmentResponse = mFAResultStatus;
    }

    public final String toString() {
        int i = 2 % 2;
        MFAResultStatus mFAResultStatus = this.mfaEnrollmentResponse;
        StringBuilder sb = new StringBuilder("AntifraudMFAEnrollmentResponse(mfaEnrollmentResponse=");
        sb.append(mFAResultStatus);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 40 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        MFAResultStatus mFAResultStatus = this.mfaEnrollmentResponse;
        if (i3 != 0) {
            return mFAResultStatus.hashCode();
        }
        mFAResultStatus.hashCode();
        throw null;
    }

    public final MFAResultStatus getMfaEnrollmentResponse() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        MFAResultStatus mFAResultStatus = this.mfaEnrollmentResponse;
        int i5 = i3 + 39;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return mFAResultStatus;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AntifraudMFAEnrollmentResponse)) {
            int i2 = FlutterError + 91;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.mfaEnrollmentResponse, ((AntifraudMFAEnrollmentResponse) other).mfaEnrollmentResponse)) {
            return true;
        }
        int i4 = IsEnabledMessage + 43;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AntifraudMFAEnrollmentResponse copy(MFAResultStatus mfaEnrollmentResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(mfaEnrollmentResponse, "");
        AntifraudMFAEnrollmentResponse antifraudMFAEnrollmentResponse = new AntifraudMFAEnrollmentResponse(mfaEnrollmentResponse);
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return antifraudMFAEnrollmentResponse;
    }

    public final MFAResultStatus component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        MFAResultStatus mFAResultStatus = this.mfaEnrollmentResponse;
        int i5 = i2 + 1;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return mFAResultStatus;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AntifraudMFAEnrollmentResponse copy$default(AntifraudMFAEnrollmentResponse antifraudMFAEnrollmentResponse, MFAResultStatus mFAResultStatus, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            mFAResultStatus = antifraudMFAEnrollmentResponse.mfaEnrollmentResponse;
            int i5 = i3 + 49;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        AntifraudMFAEnrollmentResponse antifraudMFAEnrollmentResponseCopy = antifraudMFAEnrollmentResponse.copy(mFAResultStatus);
        int i7 = FlutterError + 51;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return antifraudMFAEnrollmentResponseCopy;
    }
}
