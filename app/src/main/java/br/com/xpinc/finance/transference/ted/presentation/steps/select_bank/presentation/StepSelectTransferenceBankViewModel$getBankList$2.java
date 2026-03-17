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
final /* synthetic */ class StepSelectTransferenceBankViewModel$getBankList$2 extends FunctionReferenceImpl implements Function1<List<? extends BankListable>, Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public final void IsEnabledMessage(List<? extends BankListable> list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(list, "");
            StepSelectTransferenceBankViewModel.ColorUtilsCompanion((StepSelectTransferenceBankViewModel) this.receiver, list);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(list, "");
        StepSelectTransferenceBankViewModel.ColorUtilsCompanion((StepSelectTransferenceBankViewModel) this.receiver, list);
        int i3 = FlutterError + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(List<? extends BankListable> list) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(list);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        return unit;
    }

    StepSelectTransferenceBankViewModel$getBankList$2(Object obj) {
        super(1, obj, StepSelectTransferenceBankViewModel.class, "IsEnabledMessage", "IsEnabledMessage(Ljava/util/List;)V", 0);
    }
}
