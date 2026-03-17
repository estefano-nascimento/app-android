package br.com.xpinc.preferencecenter.channels.presentation;

import br.com.xpinc.preferencecenter.channels.domain.model.PreferenceCenterDataVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PreferenceCenterChannelsActivity$setupRecyclerView$1$1 extends FunctionReferenceImpl implements Function1<PreferenceCenterDataVO, Unit> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public final void FlutterError(PreferenceCenterDataVO preferenceCenterDataVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(preferenceCenterDataVO, "");
            PreferenceCenterChannelsActivity.ColorUtils((PreferenceCenterChannelsActivity) this.receiver, preferenceCenterDataVO);
        } else {
            Intrinsics.checkNotNullParameter(preferenceCenterDataVO, "");
            PreferenceCenterChannelsActivity.ColorUtils((PreferenceCenterChannelsActivity) this.receiver, preferenceCenterDataVO);
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(PreferenceCenterDataVO preferenceCenterDataVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(preferenceCenterDataVO);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 113;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    PreferenceCenterChannelsActivity$setupRecyclerView$1$1(Object obj) {
        super(1, obj, PreferenceCenterChannelsActivity.class, "FlutterError", "FlutterError(Lbr/com/xpinc/preferencecenter/channels/domain/model/PreferenceCenterDataVO;)V", 0);
    }
}
