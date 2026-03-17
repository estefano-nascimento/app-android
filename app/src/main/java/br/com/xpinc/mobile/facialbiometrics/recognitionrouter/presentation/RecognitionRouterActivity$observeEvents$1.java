package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation;

import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.presentation.model.RecognitionRouterViewModelEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RecognitionRouterActivity$observeEvents$1 extends FunctionReferenceImpl implements Function1<RecognitionRouterViewModelEvent, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public final void ColorUtils(RecognitionRouterViewModelEvent recognitionRouterViewModelEvent) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(recognitionRouterViewModelEvent, "");
            RecognitionRouterActivity.IsEnabledMessage((RecognitionRouterActivity) this.receiver, recognitionRouterViewModelEvent);
            int i3 = 31 / 0;
        } else {
            Intrinsics.checkNotNullParameter(recognitionRouterViewModelEvent, "");
            RecognitionRouterActivity.IsEnabledMessage((RecognitionRouterActivity) this.receiver, recognitionRouterViewModelEvent);
        }
        int i4 = ColorUtilsCompanion + 101;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(RecognitionRouterViewModelEvent recognitionRouterViewModelEvent) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(recognitionRouterViewModelEvent);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 69;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    RecognitionRouterActivity$observeEvents$1(Object obj) {
        super(1, obj, RecognitionRouterActivity.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/presentation/model/RecognitionRouterViewModelEvent;)V", 0);
    }
}
