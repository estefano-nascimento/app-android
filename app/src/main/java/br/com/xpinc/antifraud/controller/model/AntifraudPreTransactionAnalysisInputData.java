package br.com.xpinc.antifraud.controller.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/antifraud/controller/model/AntifraudPreTransactionAnalysisInputData;", "Lbr/com/xpinc/antifraud/controller/model/AntifraudInputData;", "", "fingerprintSessionId", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/antifraud/controller/model/AntifraudPreTransactionAnalysisInputData;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getFingerprintSessionId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudPreTransactionAnalysisInputData implements AntifraudInputData {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String fingerprintSessionId;

    public AntifraudPreTransactionAnalysisInputData(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.fingerprintSessionId = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.fingerprintSessionId;
        StringBuilder sb = new StringBuilder("AntifraudPreTransactionAnalysisInputData(fingerprintSessionId=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.fingerprintSessionId.hashCode();
            throw null;
        }
        int iHashCode = this.fingerprintSessionId.hashCode();
        int i3 = ColorUtilsCompanion + 25;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getFingerprintSessionId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.fingerprintSessionId;
        int i5 = i3 + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 45;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AntifraudPreTransactionAnalysisInputData)) {
            int i4 = i2 + 1;
            ColorUtils = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.fingerprintSessionId, ((AntifraudPreTransactionAnalysisInputData) other).fingerprintSessionId)) {
            return false;
        }
        int i5 = ColorUtilsCompanion + 43;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return true;
        }
        throw null;
    }

    public final AntifraudPreTransactionAnalysisInputData copy(String fingerprintSessionId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fingerprintSessionId, "");
        AntifraudPreTransactionAnalysisInputData antifraudPreTransactionAnalysisInputData = new AntifraudPreTransactionAnalysisInputData(fingerprintSessionId);
        int i2 = ColorUtils + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return antifraudPreTransactionAnalysisInputData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.fingerprintSessionId;
        int i5 = i3 + 53;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AntifraudPreTransactionAnalysisInputData copy$default(AntifraudPreTransactionAnalysisInputData antifraudPreTransactionAnalysisInputData, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if ((i & 1) != 0) {
            str = antifraudPreTransactionAnalysisInputData.fingerprintSessionId;
        }
        AntifraudPreTransactionAnalysisInputData antifraudPreTransactionAnalysisInputDataCopy = antifraudPreTransactionAnalysisInputData.copy(str);
        int i5 = ColorUtilsCompanion + 111;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return antifraudPreTransactionAnalysisInputDataCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
