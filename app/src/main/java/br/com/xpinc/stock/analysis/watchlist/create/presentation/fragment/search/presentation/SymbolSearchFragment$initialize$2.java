package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation;

import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class SymbolSearchFragment$initialize$2 extends FunctionReferenceImpl implements Function0<List<? extends QuoteSearchItem>> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final List<QuoteSearchItem> FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        List<QuoteSearchItem> listIsEnabledMessageCompanion = ((SymbolSearchViewModel) this.receiver).IsEnabledMessageCompanion();
        int i4 = FlutterError + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return listIsEnabledMessageCompanion;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ List<? extends QuoteSearchItem> invoke() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<QuoteSearchItem> listFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return listFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    SymbolSearchFragment$initialize$2(Object obj) {
        super(0, obj, SymbolSearchViewModel.class, "getSelectedList", "getSelectedList()Ljava/util/List;", 0);
    }
}
