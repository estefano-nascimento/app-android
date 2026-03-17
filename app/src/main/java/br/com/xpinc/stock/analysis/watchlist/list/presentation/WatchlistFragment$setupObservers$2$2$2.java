package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class WatchlistFragment$setupObservers$2$2$2 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ((WatchlistViewModel) this.receiver).IPostMessageService();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        Unit unit;
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion();
        if (i3 != 0) {
            unit = Unit.INSTANCE;
            int i4 = 99 / 0;
        } else {
            unit = Unit.INSTANCE;
        }
        int i5 = ColorUtilsCompanion + 1;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 2 / 0;
        }
        return unit;
    }

    WatchlistFragment$setupObservers$2$2$2(Object obj) {
        super(0, obj, WatchlistViewModel.class, "onEditOptionSelected", "onEditOptionSelected()V", 0);
    }
}
