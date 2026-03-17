package br.com.xpinc.antifraud;

import br.com.xpinc.antifraud.network.AntifraudNetwork;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\n\u001a\u00020\u00028\u0007@FX\u0086\f¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0010\u001a\u00020\u00048\u0007@FX\u0087\f¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u000e\u001a\u00020\u00118\u0001@\u0000X\u0081\f¢\u0006\f\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\u0010\u0010\u0013"}, d2 = {"Lbr/com/xpinc/antifraud/AntifraudConfig;", "", "Lbr/com/xpinc/antifraud/AntifraudEnvironment;", "p0", "Lbr/com/xpinc/antifraud/BiometryEnvironment;", "p1", "<init>", "(Lbr/com/xpinc/antifraud/AntifraudEnvironment;Lbr/com/xpinc/antifraud/BiometryEnvironment;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/antifraud/AntifraudEnvironment;", "ColorUtils", "()Lbr/com/xpinc/antifraud/AntifraudEnvironment;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/antifraud/BiometryEnvironment;", "IsEnabledMessage", "()Lbr/com/xpinc/antifraud/BiometryEnvironment;", "FlutterError", "Lbr/com/xpinc/antifraud/network/AntifraudNetwork;", "Lbr/com/xpinc/antifraud/network/AntifraudNetwork;", "()Lbr/com/xpinc/antifraud/network/AntifraudNetwork;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudConfig {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private AntifraudEnvironment ColorUtils;
    private AntifraudNetwork IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private BiometryEnvironment FlutterError;

    public AntifraudConfig(AntifraudEnvironment antifraudEnvironment, BiometryEnvironment biometryEnvironment) {
        Intrinsics.checkNotNullParameter(antifraudEnvironment, "");
        Intrinsics.checkNotNullParameter(biometryEnvironment, "");
        this.ColorUtils = antifraudEnvironment;
        this.FlutterError = biometryEnvironment;
        this.IsEnabledMessage = new AntifraudNetwork(antifraudEnvironment);
    }

    public final AntifraudNetwork FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        AntifraudNetwork antifraudNetwork = this.IsEnabledMessage;
        int i5 = i2 + 11;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return antifraudNetwork;
    }

    public final AntifraudEnvironment ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 11;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AntifraudEnvironment antifraudEnvironment = this.ColorUtils;
        int i4 = i2 + 23;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return antifraudEnvironment;
    }

    public final BiometryEnvironment IsEnabledMessage() {
        BiometryEnvironment biometryEnvironment;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            biometryEnvironment = this.FlutterError;
            int i4 = 51 / 0;
        } else {
            biometryEnvironment = this.FlutterError;
        }
        int i5 = i2 + 63;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return biometryEnvironment;
        }
        throw null;
    }
}
