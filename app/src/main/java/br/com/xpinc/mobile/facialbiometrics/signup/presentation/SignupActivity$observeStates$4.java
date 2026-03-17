package br.com.xpinc.mobile.facialbiometrics.signup.presentation;

import br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates.SignupViewModelState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class SignupActivity$observeStates$4 extends FunctionReferenceImpl implements Function1<SignupViewModelState, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public final void IsEnabledMessage(SignupViewModelState signupViewModelState) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signupViewModelState, "");
        SignupActivity.ColorUtils((SignupActivity) this.receiver, signupViewModelState);
        int i4 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(SignupViewModelState signupViewModelState) throws Throwable {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(signupViewModelState);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            int i4 = 93 / 0;
        }
        return unit;
    }

    SignupActivity$observeStates$4(Object obj) {
        super(1, obj, SignupActivity.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/delegates/SignupViewModelState;)V", 0);
    }
}
