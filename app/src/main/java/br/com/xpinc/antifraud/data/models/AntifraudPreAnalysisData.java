package br.com.xpinc.antifraud.data.models;

import com.appsflyer.AppsFlyerProperties;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b"}, d2 = {"Lbr/com/xpinc/antifraud/data/models/AntifraudPreAnalysisData;", "", "", AppsFlyerProperties.CHANNEL, "", "fingerprintSessionId", "<init>", "(ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lbr/com/xpinc/antifraud/data/models/AntifraudPreAnalysisData;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getChannel", "Ljava/lang/String;", "getFingerprintSessionId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudPreAnalysisData {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final int channel;
    private final String fingerprintSessionId;

    public AntifraudPreAnalysisData(int i, String str) {
        this.channel = i;
        this.fingerprintSessionId = str;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.channel;
        String str = this.fingerprintSessionId;
        StringBuilder sb = new StringBuilder("AntifraudPreAnalysisData(channel=");
        sb.append(i2);
        sb.append(", fingerprintSessionId=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i3 = this.channel;
        String str = this.fingerprintSessionId;
        int iHashCode = (i3 * 31) + (str == null ? 0 : str.hashCode());
        int i4 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getFingerprintSessionId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.fingerprintSessionId;
        int i5 = i3 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getChannel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 91;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.channel;
        int i5 = i2 + 83;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 87;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof AntifraudPreAnalysisData)) {
            int i3 = IsEnabledMessage + 23;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 26 / 0;
            }
            return false;
        }
        AntifraudPreAnalysisData antifraudPreAnalysisData = (AntifraudPreAnalysisData) other;
        if (this.channel != antifraudPreAnalysisData.channel) {
            return false;
        }
        if (!Intrinsics.areEqual(this.fingerprintSessionId, antifraudPreAnalysisData.fingerprintSessionId)) {
            int i5 = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        int i7 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AntifraudPreAnalysisData copy(int channel, String fingerprintSessionId) {
        int i = 2 % 2;
        AntifraudPreAnalysisData antifraudPreAnalysisData = new AntifraudPreAnalysisData(channel, fingerprintSessionId);
        int i2 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return antifraudPreAnalysisData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.fingerprintSessionId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.channel;
        int i5 = i3 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 74 / 0;
        }
        return i4;
    }

    public static /* synthetic */ AntifraudPreAnalysisData copy$default(AntifraudPreAnalysisData antifraudPreAnalysisData, int i, String str, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            i = antifraudPreAnalysisData.channel;
            int i4 = IsEnabledMessage + 49;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        if ((i2 & 2) != 0) {
            int i6 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = antifraudPreAnalysisData.fingerprintSessionId;
        }
        return antifraudPreAnalysisData.copy(i, str);
    }
}
