package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation;

import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.model.RecognitionRouterViewModelEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RecognitionRouterActivity$observeEvents$3 extends FunctionReferenceImpl implements Function1<RecognitionRouterViewModelEvent.ShowOtpDialog, Unit> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtilsCompanion(RecognitionRouterViewModelEvent.ShowOtpDialog showOtpDialog) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(showOtpDialog, "");
            RecognitionRouterActivity.ColorUtilsCompanion((RecognitionRouterActivity) this.receiver, showOtpDialog);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(showOtpDialog, "");
        RecognitionRouterActivity.ColorUtilsCompanion((RecognitionRouterActivity) this.receiver, showOtpDialog);
        int i3 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(RecognitionRouterViewModelEvent.ShowOtpDialog showOtpDialog) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(showOtpDialog);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    RecognitionRouterActivity$observeEvents$3(Object obj) {
        super(1, obj, RecognitionRouterActivity.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent$ShowOtpDialog;)V", 0);
    }
}
