package br.com.xpinc.preferencecenter.channels.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PreferenceCenterChannelsViewModel$putChannels$1$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(th, "");
            PreferenceCenterChannelsViewModel.ColorUtils((PreferenceCenterChannelsViewModel) this.receiver, th);
            int i3 = 69 / 0;
        } else {
            Intrinsics.checkNotNullParameter(th, "");
            PreferenceCenterChannelsViewModel.ColorUtils((PreferenceCenterChannelsViewModel) this.receiver, th);
        }
        int i4 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(th);
        if (i3 != 0) {
            return Unit.INSTANCE;
        }
        int i4 = 5 / 0;
        return Unit.INSTANCE;
    }

    PreferenceCenterChannelsViewModel$putChannels$1$2(Object obj) {
        super(1, obj, PreferenceCenterChannelsViewModel.class, "handlePutChannelsError", "handlePutChannelsError(Ljava/lang/Throwable;)V", 0);
    }
}
