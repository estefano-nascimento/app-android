package br.com.xpinc.commons.biometric.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/commons/biometric/model/IsRegisteredResult;", "", "", "registered", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/commons/biometric/model/IsRegisteredResult;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getRegistered"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class IsRegisteredResult {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final boolean registered;

    public IsRegisteredResult(@Json(name = "registered") boolean z) {
        this.registered = z;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.registered;
        StringBuilder sb = new StringBuilder("IsRegisteredResult(registered=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.registered);
        int i4 = FlutterError + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final boolean getRegistered() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.registered;
        if (i3 == 0) {
            int i4 = 62 / 0;
        }
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 15;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof IsRegisteredResult)) {
            int i8 = i4 + 83;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (this.registered == ((IsRegisteredResult) other).registered) {
            return true;
        }
        int i10 = i2 + 121;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final IsRegisteredResult copy(@Json(name = "registered") boolean registered) {
        int i = 2 % 2;
        IsRegisteredResult isRegisteredResult = new IsRegisteredResult(registered);
        int i2 = FlutterError + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return isRegisteredResult;
        }
        throw null;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.registered;
        int i4 = i3 + 69;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public static /* synthetic */ IsRegisteredResult copy$default(IsRegisteredResult isRegisteredResult, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 107;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            z = isRegisteredResult.registered;
            int i6 = i4 + 57;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        IsRegisteredResult isRegisteredResultCopy = isRegisteredResult.copy(z);
        int i8 = FlutterError + 17;
        ColorUtilsCompanion = i8 % 128;
        int i9 = i8 % 2;
        return isRegisteredResultCopy;
    }
}
