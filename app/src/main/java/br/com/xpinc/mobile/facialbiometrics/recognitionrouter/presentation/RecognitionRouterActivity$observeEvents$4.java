package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation;

import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.viewmodel.RecognitionRouterViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RecognitionRouterActivity$observeEvents$4 extends FunctionReferenceImpl implements Function1<RecognitionRouterViewModel.VerifyState.VerifyResult, Unit> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessageCompanion(RecognitionRouterViewModel.VerifyState.VerifyResult verifyResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(verifyResult, "");
        RecognitionRouterActivity.IsEnabledMessage((RecognitionRouterActivity) this.receiver, verifyResult);
        int i4 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(RecognitionRouterViewModel.VerifyState.VerifyResult verifyResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(verifyResult);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    RecognitionRouterActivity$observeEvents$4(Object obj) {
        super(1, obj, RecognitionRouterActivity.class, "IsEnabledMessage", "IsEnabledMessage(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/viewmodel/RecognitionRouterViewModel$VerifyState$VerifyResult;)V", 0);
    }
}
