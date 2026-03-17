package br.com.xpinc.stock.analysis.watchlistdetail.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class WatchlistDetailActivity$setupObserver$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ((WatchlistDetailViewModel) this.receiver).IPostMessageServiceDefault();
        if (i3 == 0) {
            int i4 = 14 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion();
        if (i3 != 0) {
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit2;
    }

    WatchlistDetailActivity$setupObserver$1$2(Object obj) {
        super(0, obj, WatchlistDetailViewModel.class, "IPostMessageServiceDefault", "IPostMessageServiceDefault()V", 0);
    }
}
