package br.com.xpinc.mobile.facialbiometrics.core.data.models.response;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/ChallengeResponse;", "", "", "message", "", "duration", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/FaceTypeResponse;", "faceType", "<init>", "(Ljava/lang/String;JLbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/FaceTypeResponse;)V", "component1", "()Ljava/lang/String;", "component2", "()J", "component3", "()Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/FaceTypeResponse;", "copy", "(Ljava/lang/String;JLbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/FaceTypeResponse;)Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/ChallengeResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getMessage", "J", "getDuration", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/FaceTypeResponse;", "getFaceType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChallengeResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final long duration;
    private final FaceTypeResponse faceType;
    private final String message;

    public ChallengeResponse(String str, long j, FaceTypeResponse faceTypeResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(faceTypeResponse, "");
        this.message = str;
        this.duration = j;
        this.faceType = faceTypeResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.message;
        long j = this.duration;
        FaceTypeResponse faceTypeResponse = this.faceType;
        StringBuilder sb = new StringBuilder("ChallengeResponse(message=");
        sb.append(str);
        sb.append(", duration=");
        sb.append(j);
        sb.append(", faceType=");
        sb.append(faceTypeResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.message.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.duration)) * 31) + this.faceType.hashCode();
        int i4 = IsEnabledMessageCompanion + 33;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.message;
        int i4 = i3 + 99;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final FaceTypeResponse getFaceType() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        FaceTypeResponse faceTypeResponse = this.faceType;
        int i5 = i3 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return faceTypeResponse;
    }

    public final long getDuration() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        long j = this.duration;
        int i5 = i2 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 57;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ChallengeResponse)) {
            int i4 = FlutterError + 105;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        ChallengeResponse challengeResponse = (ChallengeResponse) other;
        if (!Intrinsics.areEqual(this.message, challengeResponse.message)) {
            int i6 = FlutterError + 117;
            IsEnabledMessageCompanion = i6 % 128;
            return i6 % 2 == 0;
        }
        if (this.duration != challengeResponse.duration) {
            return false;
        }
        if (Intrinsics.areEqual(this.faceType, challengeResponse.faceType)) {
            int i7 = IsEnabledMessageCompanion + 59;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return true;
        }
        int i9 = FlutterError + 85;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final ChallengeResponse copy(String message, long duration, FaceTypeResponse faceType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(message, "");
        Intrinsics.checkNotNullParameter(faceType, "");
        ChallengeResponse challengeResponse = new ChallengeResponse(message, duration, faceType);
        int i2 = IsEnabledMessageCompanion + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return challengeResponse;
    }

    public final FaceTypeResponse component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.faceType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        long j = this.duration;
        int i4 = i2 + 117;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return j;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.message;
        int i5 = i3 + 29;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ ChallengeResponse copy$default(ChallengeResponse challengeResponse, String str, long j, FaceTypeResponse faceTypeResponse, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = challengeResponse.message;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 123;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            j = challengeResponse.duration;
        }
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 3;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                faceTypeResponse = challengeResponse.faceType;
                int i6 = 58 / 0;
            } else {
                faceTypeResponse = challengeResponse.faceType;
            }
        }
        return challengeResponse.copy(str, j, faceTypeResponse);
    }
}
