package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class WatchlistFragment$setupObservers$2$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ((WatchlistViewModel) this.receiver).ICustomTabsCallbackStubProxy();
        int i4 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError();
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    WatchlistFragment$setupObservers$2$2$1(Object obj) {
        super(0, obj, WatchlistViewModel.class, "onAddSelected", "onAddSelected()V", 0);
    }
}
