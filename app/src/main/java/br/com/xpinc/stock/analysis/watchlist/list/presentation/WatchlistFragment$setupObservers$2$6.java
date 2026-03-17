package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class WatchlistFragment$setupObservers$2$6 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ((WatchlistViewModel) this.receiver).IEngagementSignalsCallbackDefault();
        int i4 = ColorUtils + 3;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion();
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 7;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    WatchlistFragment$setupObservers$2$6(Object obj) {
        super(0, obj, WatchlistViewModel.class, "IEngagementSignalsCallbackDefault", "IEngagementSignalsCallbackDefault()V", 0);
    }
}
