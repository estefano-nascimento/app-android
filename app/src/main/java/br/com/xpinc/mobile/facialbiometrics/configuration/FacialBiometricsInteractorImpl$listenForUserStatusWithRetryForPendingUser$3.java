package br.com.xpinc.mobile.facialbiometrics.configuration;

import br.com.xpinc.mobile.facialbiometrics.configuration.mapper.FacialBiometricsResultMapperKt;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import br.com.xpinc.mobile.facialbiometrics.shared.enums.FacialBiometricsUserStatusEnum;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class FacialBiometricsInteractorImpl$listenForUserStatusWithRetryForPendingUser$3 extends FunctionReferenceImpl implements Function1<FacialBiometricsUserStatusEnum, FacialBiometricsResult> {
    private static int ColorUtils = 1;
    public static final FacialBiometricsInteractorImpl$listenForUserStatusWithRetryForPendingUser$3 ColorUtilsCompanion = new FacialBiometricsInteractorImpl$listenForUserStatusWithRetryForPendingUser$3();
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    private static FacialBiometricsResult IsEnabledMessage(FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(facialBiometricsUserStatusEnum, "");
            FacialBiometricsResultMapperKt.FlutterError(facialBiometricsUserStatusEnum);
            throw null;
        }
        Intrinsics.checkNotNullParameter(facialBiometricsUserStatusEnum, "");
        FacialBiometricsResult facialBiometricsResultFlutterError = FacialBiometricsResultMapperKt.FlutterError(facialBiometricsUserStatusEnum);
        int i3 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return facialBiometricsResultFlutterError;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ FacialBiometricsResult invoke(FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsResult facialBiometricsResultIsEnabledMessage = IsEnabledMessage(facialBiometricsUserStatusEnum);
        int i4 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return facialBiometricsResultIsEnabledMessage;
        }
        throw null;
    }

    FacialBiometricsInteractorImpl$listenForUserStatusWithRetryForPendingUser$3() {
        super(1, FacialBiometricsResultMapperKt.class, "toFacialBiometricsResult", "toFacialBiometricsResult(Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;)Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", 1);
    }

    static {
        int i = ColorUtils + 67;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
