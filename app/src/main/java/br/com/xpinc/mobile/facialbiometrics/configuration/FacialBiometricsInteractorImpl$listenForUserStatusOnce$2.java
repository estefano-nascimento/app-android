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
final /* synthetic */ class FacialBiometricsInteractorImpl$listenForUserStatusOnce$2 extends FunctionReferenceImpl implements Function1<FacialBiometricsUserStatusEnum, FacialBiometricsResult> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    public static final FacialBiometricsInteractorImpl$listenForUserStatusOnce$2 IsEnabledMessage = new FacialBiometricsInteractorImpl$listenForUserStatusOnce$2();
    private static int IsEnabledMessageCompanion = 1;

    private static FacialBiometricsResult ColorUtils(FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsUserStatusEnum, "");
        FacialBiometricsResult facialBiometricsResultFlutterError = FacialBiometricsResultMapperKt.FlutterError(facialBiometricsUserStatusEnum);
        int i4 = FlutterError + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricsResultFlutterError;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ FacialBiometricsResult invoke(FacialBiometricsUserStatusEnum facialBiometricsUserStatusEnum) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricsResult facialBiometricsResultColorUtils = ColorUtils(facialBiometricsUserStatusEnum);
        int i4 = ColorUtils + 27;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return facialBiometricsResultColorUtils;
        }
        throw null;
    }

    FacialBiometricsInteractorImpl$listenForUserStatusOnce$2() {
        super(1, FacialBiometricsResultMapperKt.class, "toFacialBiometricsResult", "toFacialBiometricsResult(Lbr/com/xpinc/mobile/facialbiometrics/shared/enums/FacialBiometricsUserStatusEnum;)Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", 1);
    }

    static {
        int i = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
