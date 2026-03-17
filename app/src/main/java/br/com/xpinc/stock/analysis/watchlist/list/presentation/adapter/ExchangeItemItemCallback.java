package br.com.xpinc.stock.analysis.watchlist.list.presentation.adapter;

import androidx.recyclerview.widget.DiffUtil;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.ExchangeItemVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/adapter/ExchangeItemItemCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/ExchangeItemVO;", "<init>", "()V", "p0", "p1", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/ExchangeItemVO;Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/ExchangeItemVO;)Z", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExchangeItemItemCallback extends DiffUtil.ItemCallback<ExchangeItemVO> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public static final ExchangeItemItemCallback INSTANCE = new ExchangeItemItemCallback();
    private static int IsEnabledMessage;

    private ExchangeItemItemCallback() {
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final /* synthetic */ boolean areContentsTheSame(ExchangeItemVO exchangeItemVO, ExchangeItemVO exchangeItemVO2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtils = ColorUtils(exchangeItemVO, exchangeItemVO2);
        if (i3 != 0) {
            int i4 = 15 / 0;
        }
        return zColorUtils;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
    public final /* synthetic */ boolean areItemsTheSame(ExchangeItemVO exchangeItemVO, ExchangeItemVO exchangeItemVO2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessage = IsEnabledMessage(exchangeItemVO, exchangeItemVO2);
        int i4 = ColorUtils + 119;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 18 / 0;
        }
        return zIsEnabledMessage;
    }

    private static boolean IsEnabledMessage(ExchangeItemVO p0, ExchangeItemVO p1) {
        boolean zAreEqual;
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        ColorUtilsCompanion = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                zAreEqual = Intrinsics.areEqual(p0.getSymbolName(), p1.getSymbolName());
                int i3 = 90 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                zAreEqual = Intrinsics.areEqual(p0.getSymbolName(), p1.getSymbolName());
            }
            return zAreEqual;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean ColorUtils(ExchangeItemVO p0, ExchangeItemVO p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            return p0.contentEquals(p1);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        p0.contentEquals(p1);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 85;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
