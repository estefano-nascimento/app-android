package br.com.xpinc.finance.loading.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.finance.loading.presentation.model.FinanceNavigationType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class LoadingHomeViewModel$resolveHome$2 extends FunctionReferenceImpl implements Function1<FinanceNavigationType, Unit> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public final void ColorUtils(FinanceNavigationType financeNavigationType) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ((MutableLiveData) this.receiver).setValue(financeNavigationType);
        int i4 = ColorUtils + 65;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(FinanceNavigationType financeNavigationType) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(financeNavigationType);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 55;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 65 / 0;
        }
        return unit;
    }

    LoadingHomeViewModel$resolveHome$2(Object obj) {
        super(1, obj, MutableLiveData.class, "setValue", "setValue(Ljava/lang/Object;)V", 0);
    }
}
