package br.com.xpinc.mobile.facialbiometrics.signup.presentation;

import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class SignupActivity$observeStates$3 extends FunctionReferenceImpl implements Function1<FacialBiometricsResult, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void FlutterError(FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(facialBiometricsResult, "");
        SignupActivity.FlutterError((SignupActivity) this.receiver, facialBiometricsResult);
        int i4 = FlutterError + 97;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(FacialBiometricsResult facialBiometricsResult) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(facialBiometricsResult);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 33;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    SignupActivity$observeStates$3(Object obj) {
        super(1, obj, SignupActivity.class, "IsEnabledMessage", "IsEnabledMessage(Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;)V", 0);
    }
}
