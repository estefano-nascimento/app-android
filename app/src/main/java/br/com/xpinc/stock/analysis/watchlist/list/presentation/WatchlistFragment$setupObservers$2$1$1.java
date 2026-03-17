package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class WatchlistFragment$setupObservers$2$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ((WatchlistViewModel) this.receiver).IPostMessageService();
        if (i3 == 0) {
            int i4 = 9 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError();
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            return unit;
        }
        throw null;
    }

    WatchlistFragment$setupObservers$2$1$1(Object obj) {
        super(0, obj, WatchlistViewModel.class, "onEditOptionSelected", "onEditOptionSelected()V", 0);
    }
}
