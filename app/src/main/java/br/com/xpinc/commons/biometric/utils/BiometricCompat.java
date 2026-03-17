package br.com.xpinc.commons.biometric.utils;

import br.com.xpinc.commons.biometric.Biometric;
import br.com.xpinc.commons.biometric.utils.callback.BiometricCallback;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\u000eB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/commons/biometric/utils/BiometricCompat;", "Lbr/com/xpinc/commons/biometric/utils/BiometricV23Compat;", "Lbr/com/xpinc/commons/biometric/Biometric;", "p0", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p1", "<init>", "(Lbr/com/xpinc/commons/biometric/Biometric;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "WakelockPlusApiCompanion", "Lbr/com/xpinc/commons/biometric/Biometric;", "IsEnabledMessageCompanion", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "IsEnabledMessage", "BiometricBuilder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BiometricCompat extends BiometricV23Compat {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final IReporter IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Biometric IsEnabledMessageCompanion;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/commons/biometric/utils/BiometricCompat$BiometricBuilder;", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BiometricBuilder {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public BiometricCompat(Biometric biometric, IReporter iReporter) {
        super(iReporter);
        Intrinsics.checkNotNullParameter(biometric, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.IsEnabledMessageCompanion = biometric;
        this.IsEnabledMessage = iReporter;
    }

    private static final void IsEnabledMessageCompanion(BiometricCallback biometricCallback) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(biometricCallback, "");
        int i4 = ToggleMessageCompanion + 97;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(BiometricCallback biometricCallback) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 107;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(biometricCallback);
        int i4 = ToggleMessageCompanion + 59;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 64 / 0;
        }
    }
}
