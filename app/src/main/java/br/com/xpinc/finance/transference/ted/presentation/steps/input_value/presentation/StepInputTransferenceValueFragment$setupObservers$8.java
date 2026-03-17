package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepInputTransferenceValueFragment$setupObservers$8 extends FunctionReferenceImpl implements Function1<NavDirection, Unit> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public final void ColorUtils(NavDirection navDirection) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(navDirection, "");
            StepInputTransferenceValueFragment.IsEnabledMessageCompanion((StepInputTransferenceValueFragment) this.receiver, navDirection);
            int i3 = 9 / 0;
        } else {
            Intrinsics.checkNotNullParameter(navDirection, "");
            StepInputTransferenceValueFragment.IsEnabledMessageCompanion((StepInputTransferenceValueFragment) this.receiver, navDirection);
        }
        int i4 = IsEnabledMessage + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(NavDirection navDirection) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(navDirection);
        if (i3 == 0) {
            return Unit.INSTANCE;
        }
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    StepInputTransferenceValueFragment$setupObservers$8(Object obj) {
        super(1, obj, StepInputTransferenceValueFragment.class, "onNavigation", "onNavigation(Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;)V", 0);
    }
}
