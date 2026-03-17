package br.com.xpinc.mobile.facialbiometrics.core.data.models.request;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/request/ChallengeDataRequest;", "", "", "otp", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/request/ChallengeDataRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOtp"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChallengeDataRequest {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String otp;

    public ChallengeDataRequest(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.otp = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.otp;
        StringBuilder sb = new StringBuilder("ChallengeDataRequest(otp=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.otp.hashCode();
        int i4 = IsEnabledMessageCompanion + 125;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 72 / 0;
        }
        return iHashCode;
    }

    public final String getOtp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.otp;
        int i5 = i3 + 65;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChallengeDataRequest)) {
            int i2 = ColorUtils + 45;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.otp, ((ChallengeDataRequest) other).otp)) {
            return true;
        }
        int i4 = ColorUtils + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final ChallengeDataRequest copy(String otp) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(otp, "");
        ChallengeDataRequest challengeDataRequest = new ChallengeDataRequest(otp);
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 1 / 0;
        }
        return challengeDataRequest;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.otp;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ChallengeDataRequest copy$default(ChallengeDataRequest challengeDataRequest, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i & 1;
        if (i4 % 2 != 0 ? i5 != 0 : i5 != 0) {
            str = challengeDataRequest.otp;
            int i6 = i3 + 87;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        ChallengeDataRequest challengeDataRequestCopy = challengeDataRequest.copy(str);
        int i8 = ColorUtils + 117;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return challengeDataRequestCopy;
    }
}
