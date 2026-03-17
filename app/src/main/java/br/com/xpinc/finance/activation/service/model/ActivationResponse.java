package br.com.xpinc.finance.activation.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/activation/service/model/ActivationResponse;", "", "", "activated", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/finance/activation/service/model/ActivationResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getActivated"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ActivationResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final boolean activated;

    public ActivationResponse(boolean z) {
        this.activated = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.activated;
        StringBuilder sb = new StringBuilder("ActivationResponse(activated=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.activated);
        int i4 = FlutterError + 67;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
        return iM;
    }

    public final boolean getActivated() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.activated;
        if (i3 != 0) {
            int i4 = 60 / 0;
        }
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (other instanceof ActivationResponse) {
            return this.activated == ((ActivationResponse) other).activated;
        }
        int i4 = i2 + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final ActivationResponse copy(boolean activated) {
        int i = 2 % 2;
        ActivationResponse activationResponse = new ActivationResponse(activated);
        int i2 = ColorUtils + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return activationResponse;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 67;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.activated;
        int i5 = i2 + 19;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public static /* synthetic */ ActivationResponse copy$default(ActivationResponse activationResponse, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if ((i & 1) != 0) {
            z = activationResponse.activated;
        }
        ActivationResponse activationResponseCopy = activationResponse.copy(z);
        int i5 = FlutterError + 3;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return activationResponseCopy;
    }
}
