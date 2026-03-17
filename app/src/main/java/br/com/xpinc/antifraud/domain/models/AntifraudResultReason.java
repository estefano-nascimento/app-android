package br.com.xpinc.antifraud.domain.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudResultReason;", "", "Lbr/com/xpinc/antifraud/domain/models/BiometryState;", "facialBiometricRegisterReason", "<init>", "(Lbr/com/xpinc/antifraud/domain/models/BiometryState;)V", "component1", "()Lbr/com/xpinc/antifraud/domain/models/BiometryState;", "copy", "(Lbr/com/xpinc/antifraud/domain/models/BiometryState;)Lbr/com/xpinc/antifraud/domain/models/AntifraudResultReason;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/antifraud/domain/models/BiometryState;", "getFacialBiometricRegisterReason"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudResultReason {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final BiometryState facialBiometricRegisterReason;

    public AntifraudResultReason(BiometryState biometryState) {
        Intrinsics.checkNotNullParameter(biometryState, "");
        this.facialBiometricRegisterReason = biometryState;
    }

    public final String toString() {
        int i = 2 % 2;
        BiometryState biometryState = this.facialBiometricRegisterReason;
        StringBuilder sb = new StringBuilder("AntifraudResultReason(facialBiometricRegisterReason=");
        sb.append(biometryState);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.facialBiometricRegisterReason.hashCode();
        if (i3 != 0) {
            int i4 = 84 / 0;
        }
        return iHashCode;
    }

    public final BiometryState getFacialBiometricRegisterReason() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BiometryState biometryState = this.facialBiometricRegisterReason;
        if (i3 != 0) {
            int i4 = 42 / 0;
        }
        return biometryState;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 99;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AntifraudResultReason)) {
            int i4 = IsEnabledMessage + 55;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.facialBiometricRegisterReason, ((AntifraudResultReason) other).facialBiometricRegisterReason))) {
            return true;
        }
        int i6 = IsEnabledMessage + 101;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final AntifraudResultReason copy(BiometryState facialBiometricRegisterReason) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricRegisterReason, "");
        AntifraudResultReason antifraudResultReason = new AntifraudResultReason(facialBiometricRegisterReason);
        int i2 = IsEnabledMessage + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return antifraudResultReason;
    }

    public final BiometryState component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        BiometryState biometryState = this.facialBiometricRegisterReason;
        int i5 = i2 + 53;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return biometryState;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AntifraudResultReason copy$default(AntifraudResultReason antifraudResultReason, BiometryState biometryState, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 101;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 45;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            biometryState = antifraudResultReason.facialBiometricRegisterReason;
        }
        return antifraudResultReason.copy(biometryState);
    }
}
