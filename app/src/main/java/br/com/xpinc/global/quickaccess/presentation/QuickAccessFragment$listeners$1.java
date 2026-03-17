package br.com.xpinc.global.quickaccess.presentation;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class QuickAccessFragment$listeners$1 extends FunctionReferenceImpl implements Function2<String, AnalyticsUserInteraction, Unit> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void IsEnabledMessageCompanion(String str, AnalyticsUserInteraction analyticsUserInteraction) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ((QuickAccessViewModel) this.receiver).IsEnabledMessage(str, analyticsUserInteraction);
            int i3 = 3 / 0;
        } else {
            ((QuickAccessViewModel) this.receiver).IsEnabledMessage(str, analyticsUserInteraction);
        }
        int i4 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Unit invoke(String str, AnalyticsUserInteraction analyticsUserInteraction) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(str, analyticsUserInteraction);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            int i4 = 64 / 0;
        }
        return unit;
    }

    QuickAccessFragment$listeners$1(Object obj) {
        super(2, obj, QuickAccessViewModel.class, "onActionClicked", "onActionClicked(Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;)V", 0);
    }
}
