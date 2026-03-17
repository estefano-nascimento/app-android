package br.com.oiti.certiface.data.model.challenge;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0007¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014"}, d2 = {"Lbr/com/oiti/certiface/data/model/challenge/ChallengeResponse;", "", "", "chkey", "", "totalTime", "snapFrequenceInMillis", "", "Lbr/com/oiti/certiface/data/model/challenge/ChallengeDataResponse;", "challenges", "<init>", "(Ljava/lang/String;IILjava/util/List;)V", "Ljava/util/List;", "getChallenges", "()Ljava/util/List;", "Ljava/lang/String;", "getChkey", "()Ljava/lang/String;", "I", "getSnapFrequenceInMillis", "()I", "getTotalTime"}, k = 1, mv = {1, 4, 2})
public final class ChallengeResponse {
    private final List<ChallengeDataResponse> challenges;
    private final String chkey;
    private final int snapFrequenceInMillis;
    private final int totalTime;

    public ChallengeResponse(String str, int i, int i2, List<ChallengeDataResponse> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.chkey = str;
        this.totalTime = i;
        this.snapFrequenceInMillis = i2;
        this.challenges = list;
    }

    public final int getTotalTime() {
        return this.totalTime;
    }

    public final int getSnapFrequenceInMillis() {
        return this.snapFrequenceInMillis;
    }

    public final String getChkey() {
        return this.chkey;
    }

    public final List<ChallengeDataResponse> getChallenges() {
        return this.challenges;
    }
}
