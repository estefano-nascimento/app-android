package br.com.xpinc.mobile.facialbiometrics.signup.presentation;

import br.com.xpinc.mobile.facialbiometrics.signup.presentation.model.SignUpResultVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class SignupActivity$observeStates$1 extends FunctionReferenceImpl implements Function1<SignUpResultVO.Success, Unit> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public final void FlutterError(SignUpResultVO.Success success) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(success, "");
        SignupActivity.ColorUtilsCompanion((SignupActivity) this.receiver, success);
        int i4 = FlutterError + 121;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(SignUpResultVO.Success success) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        FlutterError(success);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    SignupActivity$observeStates$1(Object obj) {
        super(1, obj, SignupActivity.class, "IsEnabledMessage", "IsEnabledMessage(Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/model/SignUpResultVO$Success;)V", 0);
    }
}
