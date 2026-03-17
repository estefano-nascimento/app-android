package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import io.flutter.plugins.webviewflutter.PigeonApiWebResourceError;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class WatchlistFragment$setupObservers$2$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WatchlistViewModel.ColorUtilsCompanion(255104256, new Object[]{(WatchlistViewModel) this.receiver}, PigeonApiWebResourceError.ColorUtils(), -255104239, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        int i4 = ColorUtils + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils();
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    WatchlistFragment$setupObservers$2$1$3(Object obj) {
        super(0, obj, WatchlistViewModel.class, "ICustomTabsService_Parcel", "ICustomTabsService_Parcel()V", 0);
    }
}
