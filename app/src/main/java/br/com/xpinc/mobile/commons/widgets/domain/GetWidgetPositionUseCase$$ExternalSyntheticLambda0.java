package br.com.xpinc.mobile.commons.widgets.domain;

import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class GetWidgetPositionUseCase$$ExternalSyntheticLambda0 implements MaybeOnSubscribe {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ String ColorUtilsCompanion;
    public final /* synthetic */ GetWidgetPositionUseCase IsEnabledMessageCompanion;

    @Override // io.reactivex.MaybeOnSubscribe
    public final void subscribe(MaybeEmitter maybeEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        GetWidgetPositionUseCase getWidgetPositionUseCase = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            GetWidgetPositionUseCase.ColorUtilsCompanion(getWidgetPositionUseCase, this.ColorUtilsCompanion, maybeEmitter);
            return;
        }
        GetWidgetPositionUseCase.ColorUtilsCompanion(getWidgetPositionUseCase, this.ColorUtilsCompanion, maybeEmitter);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
