package br.com.xpinc.preferencecenter.channels.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PreferenceCenterChannelsViewModel$loadChannels$5 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public final void FlutterError(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        PreferenceCenterChannelsViewModel.FlutterError((PreferenceCenterChannelsViewModel) this.receiver, th);
        int i4 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(th);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    PreferenceCenterChannelsViewModel$loadChannels$5(Object obj) {
        super(1, obj, PreferenceCenterChannelsViewModel.class, "onLoadChannelsError", "onLoadChannelsError(Ljava/lang/Throwable;)V", 0);
    }
}
