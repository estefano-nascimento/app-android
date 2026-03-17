package br.com.xpinc.mobile.facialbiometrics.core.data.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JH\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0014J\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b#\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010\u0014R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b'\u0010\u0016"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/ChallengeDataResponse;", "", "", "transactionId", "", "frequency", "duration", "", "numberOfChallenges", "", "Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/ChallengeResponse;", "challenges", "<init>", "(Ljava/lang/String;JJILjava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()J", "component3", "component4", "()I", "component5", "()Ljava/util/List;", "copy", "(Ljava/lang/String;JJILjava/util/List;)Lbr/com/xpinc/mobile/facialbiometrics/core/data/models/response/ChallengeDataResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTransactionId", "J", "getFrequency", "getDuration", "I", "getNumberOfChallenges", "Ljava/util/List;", "getChallenges"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChallengeDataResponse {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final List<ChallengeResponse> challenges;
    private final long duration;
    private final long frequency;
    private final int numberOfChallenges;
    private final String transactionId;

    public ChallengeDataResponse(String str, long j, long j2, int i, List<ChallengeResponse> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.transactionId = str;
        this.frequency = j;
        this.duration = j2;
        this.numberOfChallenges = i;
        this.challenges = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.transactionId;
        long j = this.frequency;
        long j2 = this.duration;
        int i2 = this.numberOfChallenges;
        List<ChallengeResponse> list = this.challenges;
        StringBuilder sb = new StringBuilder("ChallengeDataResponse(transactionId=");
        sb.append(str);
        sb.append(", frequency=");
        sb.append(j);
        sb.append(", duration=");
        sb.append(j2);
        sb.append(", numberOfChallenges=");
        sb.append(i2);
        sb.append(", challenges=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.transactionId.hashCode();
        return i3 != 0 ? (((((((iHashCode * 61) >>> UByte$$ExternalSyntheticBackport0.m(this.frequency)) >>> 91) % UByte$$ExternalSyntheticBackport0.m(this.duration)) % 9) * this.numberOfChallenges) + 86) >>> this.challenges.hashCode() : (((((((iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.frequency)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.duration)) * 31) + this.numberOfChallenges) * 31) + this.challenges.hashCode();
    }

    public final String getTransactionId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.transactionId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getNumberOfChallenges() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.numberOfChallenges;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long getFrequency() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        long j = this.frequency;
        int i5 = i3 + 1;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return j;
        }
        throw null;
    }

    public final long getDuration() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.duration;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<ChallengeResponse> getChallenges() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<ChallengeResponse> list = this.challenges;
        int i5 = i2 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChallengeDataResponse)) {
            return false;
        }
        ChallengeDataResponse challengeDataResponse = (ChallengeDataResponse) other;
        if (!Intrinsics.areEqual(this.transactionId, challengeDataResponse.transactionId)) {
            return false;
        }
        if (this.frequency != challengeDataResponse.frequency) {
            int i3 = IsEnabledMessageCompanion + 7;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (this.duration != challengeDataResponse.duration) {
            int i5 = IsEnabledMessageCompanion + 107;
            IsEnabledMessage = i5 % 128;
            return i5 % 2 == 0;
        }
        if (this.numberOfChallenges != challengeDataResponse.numberOfChallenges) {
            return false;
        }
        if (Intrinsics.areEqual(this.challenges, challengeDataResponse.challenges)) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final ChallengeDataResponse copy(String transactionId, long frequency, long duration, int numberOfChallenges, List<ChallengeResponse> challenges) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(transactionId, "");
        Intrinsics.checkNotNullParameter(challenges, "");
        ChallengeDataResponse challengeDataResponse = new ChallengeDataResponse(transactionId, frequency, duration, numberOfChallenges, challenges);
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 34 / 0;
        }
        return challengeDataResponse;
    }

    public final List<ChallengeResponse> component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<ChallengeResponse> list = this.challenges;
        int i5 = i2 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 113;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.numberOfChallenges;
        int i5 = i2 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final long component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        long j = this.duration;
        int i5 = i2 + 65;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return j;
        }
        throw null;
    }

    public final long component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        long j = this.frequency;
        int i5 = i3 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.transactionId;
        int i5 = i3 + 31;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChallengeDataResponse copy$default(ChallengeDataResponse challengeDataResponse, String str, long j, long j2, int i, List list, int i2, Object obj) {
        String str2;
        long j3;
        int i3;
        int i4 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i5 = IsEnabledMessageCompanion + 125;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                String str3 = challengeDataResponse.transactionId;
                throw null;
            }
            str2 = challengeDataResponse.transactionId;
        } else {
            str2 = str;
        }
        long j4 = (i2 & 2) != 0 ? challengeDataResponse.frequency : j;
        if ((i2 & 4) != 0) {
            int i6 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            j3 = challengeDataResponse.duration;
        } else {
            j3 = j2;
        }
        if ((i2 & 8) != 0) {
            int i8 = IsEnabledMessageCompanion + 111;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            i3 = challengeDataResponse.numberOfChallenges;
        } else {
            i3 = i;
        }
        ChallengeDataResponse challengeDataResponseCopy = challengeDataResponse.copy(str2, j4, j3, i3, (i2 & 16) != 0 ? challengeDataResponse.challenges : list);
        int i10 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i10 % 128;
        if (i10 % 2 == 0) {
            return challengeDataResponseCopy;
        }
        throw null;
    }
}
