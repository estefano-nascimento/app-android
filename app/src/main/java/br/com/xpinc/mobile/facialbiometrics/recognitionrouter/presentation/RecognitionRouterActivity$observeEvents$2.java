package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation;

import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RecognitionRouterActivity$observeEvents$2 extends FunctionReferenceImpl implements Function1<FacialBiometricsResult, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtilsCompanion(FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsResult, "");
        RecognitionRouterActivity.IsEnabledMessageCompanion((RecognitionRouterActivity) this.receiver, facialBiometricsResult);
        int i4 = FlutterError + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(facialBiometricsResult);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 9;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    RecognitionRouterActivity$observeEvents$2(Object obj) {
        super(1, obj, RecognitionRouterActivity.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;)V", 0);
    }
}
