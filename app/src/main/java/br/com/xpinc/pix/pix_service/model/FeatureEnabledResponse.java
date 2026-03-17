package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0003\u0010\u0007"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/FeatureEnabledResponse;", "", "", "isEnabled", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/pix/pix_service/model/FeatureEnabledResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FeatureEnabledResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final boolean isEnabled;

    public FeatureEnabledResponse(boolean z) {
        this.isEnabled = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.isEnabled;
        StringBuilder sb = new StringBuilder("FeatureEnabledResponse(isEnabled=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final boolean isEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isEnabled;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isEnabled);
        int i4 = FlutterError + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iM;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i2 + 33;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof FeatureEnabledResponse)) {
            return false;
        }
        if (this.isEnabled == ((FeatureEnabledResponse) other).isEnabled) {
            return true;
        }
        int i8 = i4 + 31;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final FeatureEnabledResponse copy(boolean isEnabled) {
        int i = 2 % 2;
        FeatureEnabledResponse featureEnabledResponse = new FeatureEnabledResponse(isEnabled);
        int i2 = FlutterError + 121;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return featureEnabledResponse;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.isEnabled;
        int i4 = i3 + 61;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public static /* synthetic */ FeatureEnabledResponse copy$default(FeatureEnabledResponse featureEnabledResponse, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i & 1;
        if (i3 % 2 == 0 ? i4 != 0 : i4 != 0) {
            z = featureEnabledResponse.isEnabled;
        }
        FeatureEnabledResponse featureEnabledResponseCopy = featureEnabledResponse.copy(z);
        int i5 = FlutterError + 1;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return featureEnabledResponseCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
