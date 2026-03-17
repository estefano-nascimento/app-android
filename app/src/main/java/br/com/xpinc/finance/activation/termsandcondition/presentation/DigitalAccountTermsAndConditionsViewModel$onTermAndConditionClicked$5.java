package br.com.xpinc.finance.activation.termsandcondition.presentation;

import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountTermsAndConditionsViewModel$onTermAndConditionClicked$5 extends FunctionReferenceImpl implements Function1<TermActionVO, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void IsEnabledMessage(TermActionVO termActionVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) this.receiver;
        if (i3 != 0) {
            singleLiveEvent.setValue(termActionVO);
        } else {
            singleLiveEvent.setValue(termActionVO);
            int i4 = 40 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(TermActionVO termActionVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(termActionVO);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            int i4 = 15 / 0;
        }
        return unit;
    }

    DigitalAccountTermsAndConditionsViewModel$onTermAndConditionClicked$5(Object obj) {
        super(1, obj, SingleLiveEvent.class, "setValue", "setValue(Ljava/lang/Object;)V", 0);
    }
}
