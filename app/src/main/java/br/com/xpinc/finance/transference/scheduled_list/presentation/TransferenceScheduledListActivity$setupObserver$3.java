package br.com.xpinc.finance.transference.scheduled_list.presentation;

import br.com.xpinc.finance.transference.scheduled_list.domain.model.Withdrawal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TransferenceScheduledListActivity$setupObserver$3 extends FunctionReferenceImpl implements Function1<Withdrawal, Unit> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public final void ColorUtilsCompanion(Withdrawal withdrawal) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(withdrawal, "");
            TransferenceScheduledListActivity.ColorUtils((TransferenceScheduledListActivity) this.receiver, withdrawal);
        } else {
            Intrinsics.checkNotNullParameter(withdrawal, "");
            TransferenceScheduledListActivity.ColorUtils((TransferenceScheduledListActivity) this.receiver, withdrawal);
            int i3 = 39 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Withdrawal withdrawal) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(withdrawal);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 121;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    TransferenceScheduledListActivity$setupObserver$3(Object obj) {
        super(1, obj, TransferenceScheduledListActivity.class, "onSignatureView", "onSignatureView(Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/Withdrawal;)V", 0);
    }
}
