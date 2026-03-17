package br.com.xpinc.stock.services.list.presentation.view;

import br.com.xpinc.stock.services.list.presentation.viewmodel.NewServicesTabViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class NewServicesTabFragment$setupObservers$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ((NewServicesTabViewModel) this.receiver).IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 10 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError();
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    NewServicesTabFragment$setupObservers$1$1(Object obj) {
        super(0, obj, NewServicesTabViewModel.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion()V", 0);
    }
}
