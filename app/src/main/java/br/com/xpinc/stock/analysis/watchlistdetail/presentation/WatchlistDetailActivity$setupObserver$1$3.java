package br.com.xpinc.stock.analysis.watchlistdetail.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class WatchlistDetailActivity$setupObserver$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ((WatchlistDetailViewModel) this.receiver).IPostMessageServiceStub();
        int i4 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 14 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils();
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    WatchlistDetailActivity$setupObserver$1$3(Object obj) {
        super(0, obj, WatchlistDetailViewModel.class, "IPostMessageServiceStub", "IPostMessageServiceStub()V", 0);
    }
}
