package br.com.xpinc.acquisition.analytics.model;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/analytics/model/AcquisitionSendErrorEventVO;", "", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "screenName", "<init>", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "component1", "()Ljava/lang/Throwable;", "component2", "()Ljava/lang/String;", "copy", "(Ljava/lang/Throwable;Ljava/lang/String;)Lbr/com/xpinc/acquisition/analytics/model/AcquisitionSendErrorEventVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/Throwable;", "getError", "Ljava/lang/String;", "getScreenName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionSendErrorEventVO {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Throwable error;
    private final String screenName;

    public AcquisitionSendErrorEventVO(Throwable th, String str) {
        Intrinsics.checkNotNullParameter(th, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.error = th;
        this.screenName = str;
    }

    public final String toString() {
        int i = 2 % 2;
        Throwable th = this.error;
        String str = this.screenName;
        StringBuilder sb = new StringBuilder("AcquisitionSendErrorEventVO(error=");
        sb.append(th);
        sb.append(", screenName=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 73 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.error.hashCode() * 31) + this.screenName.hashCode();
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
        return iHashCode;
    }

    public final String getScreenName() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.screenName;
            int i4 = 62 / 0;
        } else {
            str = this.screenName;
        }
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Throwable getError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 99;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Throwable th = this.error;
        int i5 = i2 + 99;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return th;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 23;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return true;
            }
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof AcquisitionSendErrorEventVO)) {
            int i5 = i2 + 57;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        AcquisitionSendErrorEventVO acquisitionSendErrorEventVO = (AcquisitionSendErrorEventVO) other;
        if (!Intrinsics.areEqual(this.error, acquisitionSendErrorEventVO.error)) {
            int i7 = ColorUtilsCompanion + 53;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.screenName, acquisitionSendErrorEventVO.screenName)) {
            return true;
        }
        int i9 = ColorUtilsCompanion + 75;
        int i10 = i9 % 128;
        IsEnabledMessage = i10;
        int i11 = i9 % 2;
        int i12 = i10 + 123;
        ColorUtilsCompanion = i12 % 128;
        if (i12 % 2 != 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }

    public final AcquisitionSendErrorEventVO copy(Throwable error, String screenName) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(error, "");
        Intrinsics.checkNotNullParameter(screenName, "");
        AcquisitionSendErrorEventVO acquisitionSendErrorEventVO = new AcquisitionSendErrorEventVO(error, screenName);
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionSendErrorEventVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.screenName;
        if (i3 != 0) {
            int i4 = 33 / 0;
        }
        return str;
    }

    public final Throwable component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Throwable th = this.error;
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return th;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionSendErrorEventVO copy$default(AcquisitionSendErrorEventVO acquisitionSendErrorEventVO, Throwable th, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 7;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            th = acquisitionSendErrorEventVO.error;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 93;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str = acquisitionSendErrorEventVO.screenName;
            int i7 = i4 + 89;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        return acquisitionSendErrorEventVO.copy(th, str);
    }
}
