package br.com.xpinc.financecomponenents.recycler.home.transactions;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TransactionSectionViewHolder$recyclerView$2 extends FunctionReferenceImpl implements Function0<RecyclerView> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public final RecyclerView ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RecyclerView recyclerViewIsEnabledMessage = TransactionSectionViewHolder.IsEnabledMessage((TransactionSectionViewHolder) this.receiver);
        int i4 = ColorUtils + 91;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return recyclerViewIsEnabledMessage;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ RecyclerView invoke() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RecyclerView recyclerViewColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 85 / 0;
        }
        return recyclerViewColorUtilsCompanion;
    }

    TransactionSectionViewHolder$recyclerView$2(Object obj) {
        super(0, obj, TransactionSectionViewHolder.class, "createRecyclerView", "createRecyclerView()Landroidx/recyclerview/widget/RecyclerView;", 0);
    }
}
