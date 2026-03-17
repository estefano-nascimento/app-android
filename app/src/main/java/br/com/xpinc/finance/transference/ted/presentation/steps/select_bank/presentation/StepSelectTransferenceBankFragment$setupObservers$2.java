package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation;

import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepSelectTransferenceBankFragment$setupObservers$2 extends FunctionReferenceImpl implements Function1<List<? extends BankListable>, Unit> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public final void ColorUtilsCompanion(List<? extends BankListable> list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        StepSelectTransferenceBankFragment.ColorUtils((StepSelectTransferenceBankFragment) this.receiver, list);
        int i4 = FlutterError + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 77 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(List<? extends BankListable> list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(list);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 73;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    StepSelectTransferenceBankFragment$setupObservers$2(Object obj) {
        super(1, obj, StepSelectTransferenceBankFragment.class, "IsEnabledMessage", "IsEnabledMessage(Ljava/util/List;)V", 0);
    }
}
