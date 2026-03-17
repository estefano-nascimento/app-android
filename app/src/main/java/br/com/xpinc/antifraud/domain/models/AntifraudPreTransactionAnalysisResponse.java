package br.com.xpinc.antifraud.domain.models;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudPreTransactionAnalysisResponse;", "", "", "status", "<init>", "(I)V", "component1", "()I", "copy", "(I)Lbr/com/xpinc/antifraud/domain/models/AntifraudPreTransactionAnalysisResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudPreTransactionAnalysisResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final int status;

    public AntifraudPreTransactionAnalysisResponse(int i) {
        this.status = i;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.status;
        StringBuilder sb = new StringBuilder("AntifraudPreTransactionAnalysisResponse(status=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.status;
        int i6 = i2 + 101;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.status;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AntifraudPreTransactionAnalysisResponse)) {
            return false;
        }
        if (this.status != ((AntifraudPreTransactionAnalysisResponse) other).status) {
            int i2 = IsEnabledMessage + 85;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        int i4 = ColorUtils + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    public final AntifraudPreTransactionAnalysisResponse copy(int status) {
        int i = 2 % 2;
        AntifraudPreTransactionAnalysisResponse antifraudPreTransactionAnalysisResponse = new AntifraudPreTransactionAnalysisResponse(status);
        int i2 = ColorUtils + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return antifraudPreTransactionAnalysisResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.status;
        if (i3 == 0) {
            int i5 = 17 / 0;
        }
        return i4;
    }

    public static /* synthetic */ AntifraudPreTransactionAnalysisResponse copy$default(AntifraudPreTransactionAnalysisResponse antifraudPreTransactionAnalysisResponse, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 109;
        ColorUtils = i4 % 128;
        int i5 = i2 & 1;
        if (i4 % 2 == 0 ? i5 != 0 : i5 != 0) {
            i = antifraudPreTransactionAnalysisResponse.status;
        }
        AntifraudPreTransactionAnalysisResponse antifraudPreTransactionAnalysisResponseCopy = antifraudPreTransactionAnalysisResponse.copy(i);
        int i6 = ColorUtils + 39;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 11 / 0;
        }
        return antifraudPreTransactionAnalysisResponseCopy;
    }
}
