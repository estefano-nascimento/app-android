package br.com.xpinc.finance.digitalaccount.home.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.finance.digitalaccount.home.presentation.DigitalAccountHomeState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountHomeViewModel$shouldShowDisclaimer$2 extends FunctionReferenceImpl implements Function1<DigitalAccountHomeState.Disclaimer, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public final void ColorUtils(DigitalAccountHomeState.Disclaimer disclaimer) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ((MutableLiveData) this.receiver).setValue(disclaimer);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ((MutableLiveData) this.receiver).setValue(disclaimer);
        int i3 = FlutterError + 55;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(DigitalAccountHomeState.Disclaimer disclaimer) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(disclaimer);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 101;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    DigitalAccountHomeViewModel$shouldShowDisclaimer$2(Object obj) {
        super(1, obj, MutableLiveData.class, "setValue", "setValue(Ljava/lang/Object;)V", 0);
    }
}
