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
final /* synthetic */ class StepSelectTransferenceBankViewModel$useOriginalListAsFallback$2 extends FunctionReferenceImpl implements Function1<List<? extends BankListable>, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public final void IsEnabledMessageCompanion(List<? extends BankListable> list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        StepSelectTransferenceBankViewModel.ColorUtilsCompanion((StepSelectTransferenceBankViewModel) this.receiver, list);
        int i4 = FlutterError + 41;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(List<? extends BankListable> list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(list);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    StepSelectTransferenceBankViewModel$useOriginalListAsFallback$2(Object obj) {
        super(1, obj, StepSelectTransferenceBankViewModel.class, "IsEnabledMessage", "IsEnabledMessage(Ljava/util/List;)V", 0);
    }
}
