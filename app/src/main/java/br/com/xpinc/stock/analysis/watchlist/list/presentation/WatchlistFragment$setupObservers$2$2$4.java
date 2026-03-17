package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import io.flutter.plugins.webviewflutter.PigeonApiWebResourceError;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class WatchlistFragment$setupObservers$2$2$4 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public final void FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            WatchlistViewModel.ColorUtilsCompanion(255104256, new Object[]{(WatchlistViewModel) this.receiver}, PigeonApiWebResourceError.ColorUtils(), -255104239, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        } else {
            WatchlistViewModel.ColorUtilsCompanion(255104256, new Object[]{(WatchlistViewModel) this.receiver}, PigeonApiWebResourceError.ColorUtils(), -255104239, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        Unit unit;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError();
        if (i3 == 0) {
            unit = Unit.INSTANCE;
            int i4 = 9 / 0;
        } else {
            unit = Unit.INSTANCE;
        }
        int i5 = IsEnabledMessage + 19;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    WatchlistFragment$setupObservers$2$2$4(Object obj) {
        super(0, obj, WatchlistViewModel.class, "onDeleteOptionSelected", "onDeleteOptionSelected()V", 0);
    }
}
