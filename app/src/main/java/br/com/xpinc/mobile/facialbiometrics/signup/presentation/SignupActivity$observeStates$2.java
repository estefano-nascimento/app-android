package br.com.xpinc.mobile.facialbiometrics.signup.presentation;

import br.com.xpinc.mobile.facialbiometrics.signup.presentation.model.SignUpResultVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class SignupActivity$observeStates$2 extends FunctionReferenceImpl implements Function1<SignUpResultVO.Failure, Unit> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public final void IsEnabledMessage(SignUpResultVO.Failure failure) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(failure, "");
        SignupActivity.IsEnabledMessage((SignupActivity) this.receiver, failure);
        int i4 = ColorUtils + 83;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(SignUpResultVO.Failure failure) {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(failure);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            return unit;
        }
        throw null;
    }

    SignupActivity$observeStates$2(Object obj) {
        super(1, obj, SignupActivity.class, "ICustomTabsServiceStub", "ICustomTabsServiceStub()V", 0);
    }
}
