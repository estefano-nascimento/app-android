package br.com.xpinc.preferencecenter.channels.presentation;

import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PreferenceCenterChannelsActivity$bindObservers$1 extends FunctionReferenceImpl implements Function1<PreferenceCenterChannelsVO, Unit> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public final void IsEnabledMessageCompanion(PreferenceCenterChannelsVO preferenceCenterChannelsVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(preferenceCenterChannelsVO, "");
        PreferenceCenterChannelsActivity.ColorUtilsCompanion((PreferenceCenterChannelsActivity) this.receiver, preferenceCenterChannelsVO);
        int i4 = IsEnabledMessage + 125;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(PreferenceCenterChannelsVO preferenceCenterChannelsVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(preferenceCenterChannelsVO);
        if (i3 != 0) {
            return Unit.INSTANCE;
        }
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    PreferenceCenterChannelsActivity$bindObservers$1(Object obj) {
        super(1, obj, PreferenceCenterChannelsActivity.class, "IsEnabledMessage", "IsEnabledMessage(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;)V", 0);
    }
}
