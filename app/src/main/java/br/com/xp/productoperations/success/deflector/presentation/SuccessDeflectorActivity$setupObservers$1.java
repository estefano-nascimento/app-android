package br.com.xp.productoperations.success.deflector.presentation;

import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class SuccessDeflectorActivity$setupObservers$1 extends FunctionReferenceImpl implements Function1<StateComponent.State, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void IsEnabledMessageCompanion(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SuccessDeflectorActivity.access$handleViewState((SuccessDeflectorActivity) this.receiver, state);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(StateComponent.State state) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(state);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    SuccessDeflectorActivity$setupObservers$1(Object obj) {
        super(1, obj, SuccessDeflectorActivity.class, "handleViewState", "handleViewState(Lcom/xpinc/soma/view/StateComponent$State;)V", 0);
    }
}
