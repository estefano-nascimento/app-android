package br.com.xpinc.preferencecenter.channels.presentation;

import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterChannelsVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PreferenceCenterChannelsViewModel$loadChannels$4 extends FunctionReferenceImpl implements Function1<PreferenceCenterChannelsVO, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtils(PreferenceCenterChannelsVO preferenceCenterChannelsVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(preferenceCenterChannelsVO, "");
            PreferenceCenterChannelsViewModel.ColorUtils((PreferenceCenterChannelsViewModel) this.receiver, preferenceCenterChannelsVO);
            throw null;
        }
        Intrinsics.checkNotNullParameter(preferenceCenterChannelsVO, "");
        PreferenceCenterChannelsViewModel.ColorUtils((PreferenceCenterChannelsViewModel) this.receiver, preferenceCenterChannelsVO);
        int i3 = IsEnabledMessageCompanion + 75;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(PreferenceCenterChannelsVO preferenceCenterChannelsVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(preferenceCenterChannelsVO);
        if (i3 == 0) {
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 75;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit2;
    }

    PreferenceCenterChannelsViewModel$loadChannels$4(Object obj) {
        super(1, obj, PreferenceCenterChannelsViewModel.class, "onLoadChannelsSuccess", "onLoadChannelsSuccess(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterChannelsVO;)V", 0);
    }
}
