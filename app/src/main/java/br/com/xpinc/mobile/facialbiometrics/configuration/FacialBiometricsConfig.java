package br.com.xpinc.mobile.facialbiometrics.configuration;

import br.com.xpinc.mobile.facialbiometrics.network.FacialBiometricsNetwork;
import br.com.xpinc.mobile.facialbiometrics.shared.log.FacialBiometricsLogger;
import br.com.xpinc.mobile.facialbiometrics.shared.log.SDKLogger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\n\u001a\u00020\u00028\u0007@FX\u0086\f¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0016\u0010\u000e\u001a\u00020\u000b8F@FX\u0087\f¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000f8\u0006@FX\u0087\f¢\u0006\u0006\n\u0004\b\b\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00128\u0000@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsConfig;", "", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsEnvironment;", "p0", "<init>", "(Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsEnvironment;)V", "ToggleMessage", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsEnvironment;", "ColorUtilsCompanion", "()Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsEnvironment;", "IsEnabledMessageCompanion", "", "ColorUtils", "I", "FlutterError", "Lbr/com/xpinc/mobile/facialbiometrics/shared/log/FacialBiometricsLogger;", "Lbr/com/xpinc/mobile/facialbiometrics/shared/log/FacialBiometricsLogger;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/facialbiometrics/network/FacialBiometricsNetwork;", "Lbr/com/xpinc/mobile/facialbiometrics/network/FacialBiometricsNetwork;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometricsConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static FacialBiometricsLogger IsEnabledMessageCompanion = new SDKLogger();
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public FacialBiometricsLogger IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public FacialBiometricsNetwork ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private FacialBiometricsEnvironment IsEnabledMessageCompanion;

    public FacialBiometricsConfig(FacialBiometricsEnvironment facialBiometricsEnvironment) {
        Intrinsics.checkNotNullParameter(facialBiometricsEnvironment, "");
        this.IsEnabledMessageCompanion = facialBiometricsEnvironment;
        this.FlutterError = 1;
        this.IsEnabledMessage = new SDKLogger();
        this.ColorUtilsCompanion = new FacialBiometricsNetwork(this);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0007\u001a\u00020\u00048\u0001@\u0000X\u0080\f¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\u0005\u001a\u00020\t8\u0001@\u0000X\u0081\f¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0005\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsConfig$Companion;", "", "<init>", "()V", "", "FlutterError", "I", "IsEnabledMessage", "()I", "Lbr/com/xpinc/mobile/facialbiometrics/shared/log/FacialBiometricsLogger;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/facialbiometrics/shared/log/FacialBiometricsLogger;", "()Lbr/com/xpinc/mobile/facialbiometrics/shared/log/FacialBiometricsLogger;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static int IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iIsEnabledMessage = FacialBiometricsConfig.IsEnabledMessage();
            int i4 = IsEnabledMessageCompanion + 113;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iIsEnabledMessage;
        }

        public static FacialBiometricsLogger FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 39;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            FacialBiometricsLogger facialBiometricsLoggerFlutterError = FacialBiometricsConfig.FlutterError();
            int i4 = IsEnabledMessageCompanion + 103;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return facialBiometricsLoggerFlutterError;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = Messages_gKt + 71;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public final FacialBiometricsEnvironment ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 53;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        FacialBiometricsEnvironment facialBiometricsEnvironment = this.IsEnabledMessageCompanion;
        int i5 = i2 + 17;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return facialBiometricsEnvironment;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ int IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 35;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError;
        }
        throw null;
    }

    public static final /* synthetic */ FacialBiometricsLogger FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 15;
        WakelockPlusApiCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        FacialBiometricsLogger facialBiometricsLogger = IsEnabledMessageCompanion;
        int i4 = i2 + 113;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return facialBiometricsLogger;
        }
        throw null;
    }
}
