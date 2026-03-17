package br.com.xpinc.preferencecenter.channels.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PreferenceCenterChannelsActivity$bindObservers$2 extends FunctionReferenceImpl implements Function1<ChannelsActions, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public final void FlutterError(ChannelsActions channelsActions) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(channelsActions, "");
        PreferenceCenterChannelsActivity.FlutterError((PreferenceCenterChannelsActivity) this.receiver, channelsActions);
        int i4 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(ChannelsActions channelsActions) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(channelsActions);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 94 / 0;
        }
        return unit;
    }

    PreferenceCenterChannelsActivity$bindObservers$2(Object obj) {
        super(1, obj, PreferenceCenterChannelsActivity.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/preferencecenter/channels/presentation/ChannelsActions;)V", 0);
    }
}
