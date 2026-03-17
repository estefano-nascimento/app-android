package br.com.xpinc.stock.trading.termtrading.presentation.view.adapter;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.home.investment.presentation.view.InvestmentFragment$special$$inlined$appViewModel$2;
import br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeItemUIModel;
import br.com.xpinc.stock.trading.termtrading.presentation.view.component.StockTradingTermCardView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0004\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u00020\u00102\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0016\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/view/adapter/StockTradingTermTradeListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/view/adapter/StockTradingTermTradeViewHolder;", "Lbr/com/xpinc/stock/trading/termtrading/presentation/view/adapter/StockTradingTermTradeListListener;", "p0", "<init>", "(Lbr/com/xpinc/stock/trading/termtrading/presentation/view/adapter/StockTradingTermTradeListListener;)V", "Landroid/view/ViewGroup;", "", "p1", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/trading/termtrading/presentation/view/adapter/StockTradingTermTradeViewHolder;", "getItemCount", "()I", "", "Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeItemUIModel;", "", "FlutterError", "(Ljava/util/List;)V", "(Lbr/com/xpinc/stock/trading/termtrading/presentation/view/adapter/StockTradingTermTradeViewHolder;I)V", "ColorUtils", "(I)V", "Lbr/com/xpinc/stock/trading/termtrading/presentation/view/adapter/StockTradingTermTradeListListener;", "IsEnabledMessageCompanion", "", "Ljava/util/List;", "ColorUtilsCompanion", "I", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingTermTradeListAdapter extends RecyclerView.Adapter<StockTradingTermTradeViewHolder> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private StockTradingTermTradeListListener IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private List<StockTradingTermTradeItemUIModel> ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i6;
        int i9 = ~i;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = (~(i | i6)) | (~(i7 | i9));
        int i12 = ~(i9 | i3 | i6);
        int i13 = i3 + i6 + i4 + ((-194346734) * i2) + (9035316 * i5);
        int i14 = i13 * i13;
        int i15 = (((-787818500) * i3) - 443744256) + ((-1492047866) * i6) + (352114683 * i10) + (i11 * (-352114683)) + ((-352114683) * i12) + ((-1139933184) * i4) + (1190920192 * i2) + (1456996352 * i5) + ((-1774911488) * i14);
        int i16 = (i3 * 1174986172) + 1294669563 + (i6 * 1174986598) + (i10 * (-213)) + (i11 * 213) + (i12 * 213) + (i4 * 1174986385) + (i2 * (-1060063438)) + (i5 * 107475828) + (i14 * 168099840);
        return i15 + ((i16 * i16) * 40566784) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 53;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FlutterError((StockTradingTermTradeViewHolder) viewHolder, i);
        if (i4 == 0) {
            int i5 = 42 / 0;
        }
        int i6 = IsEnabledMessageCompanion + 119;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockTradingTermTradeViewHolder stockTradingTermTradeViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup);
        if (i4 != 0) {
            return stockTradingTermTradeViewHolderIsEnabledMessage;
        }
        throw null;
    }

    public StockTradingTermTradeListAdapter(StockTradingTermTradeListListener stockTradingTermTradeListListener) {
        Intrinsics.checkNotNullParameter(stockTradingTermTradeListListener, "");
        this.IsEnabledMessageCompanion = stockTradingTermTradeListListener;
        this.ColorUtilsCompanion = new ArrayList();
        this.IsEnabledMessage = -1;
    }

    private static StockTradingTermTradeViewHolder IsEnabledMessage(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        StockTradingTermTradeViewHolder stockTradingTermTradeViewHolder = new StockTradingTermTradeViewHolder(new StockTradingTermCardView(context, null, 2, 0 == true ? 1 : 0));
        int i2 = FlutterError + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingTermTradeViewHolder;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockTradingTermTradeListAdapter stockTradingTermTradeListAdapter = (StockTradingTermTradeListAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            stockTradingTermTradeListAdapter.ColorUtilsCompanion.size();
            throw null;
        }
        int size = stockTradingTermTradeListAdapter.ColorUtilsCompanion.size();
        int i3 = FlutterError + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return Integer.valueOf(size);
    }

    public final void FlutterError(List<StockTradingTermTradeItemUIModel> p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.ColorUtilsCompanion.isEmpty()) {
            int i4 = FlutterError + 31;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                this.IsEnabledMessage = -1;
                this.ColorUtilsCompanion.clear();
                throw null;
            }
            this.IsEnabledMessage = -1;
            this.ColorUtilsCompanion.clear();
        }
        this.ColorUtilsCompanion.addAll(p0);
        notifyDataSetChanged();
        int i5 = IsEnabledMessageCompanion + 51;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(StockTradingTermTradeListAdapter stockTradingTermTradeListAdapter, int i, StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel) {
        StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel2;
        boolean zIsSelected;
        int i2 = 2 % 2;
        int i3 = FlutterError + 33;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingTermTradeListAdapter, "");
            Intrinsics.checkNotNullParameter(stockTradingTermTradeItemUIModel, "");
            stockTradingTermTradeItemUIModel2 = stockTradingTermTradeListAdapter.ColorUtilsCompanion.get(i);
            zIsSelected = stockTradingTermTradeItemUIModel.isSelected();
        } else {
            Intrinsics.checkNotNullParameter(stockTradingTermTradeListAdapter, "");
            Intrinsics.checkNotNullParameter(stockTradingTermTradeItemUIModel, "");
            stockTradingTermTradeItemUIModel2 = stockTradingTermTradeListAdapter.ColorUtilsCompanion.get(i);
            zIsSelected = !stockTradingTermTradeItemUIModel.isSelected();
        }
        stockTradingTermTradeItemUIModel2.setSelected(zIsSelected);
        stockTradingTermTradeListAdapter.notifyItemChanged(i);
        stockTradingTermTradeListAdapter.ColorUtils(i);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 45;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private void FlutterError(StockTradingTermTradeViewHolder p0, final int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel = this.ColorUtilsCompanion.get(p1);
        p0.ColorUtils().setNumbersOfDays(stockTradingTermTradeItemUIModel.getDueDate());
        p0.ColorUtils().setTax(stockTradingTermTradeItemUIModel.getTax());
        p0.ColorUtils().setPrice(stockTradingTermTradeItemUIModel.getPrice());
        p0.ColorUtils().setVolume(stockTradingTermTradeItemUIModel.getVolume());
        p0.ColorUtils().setSelected(Boolean.valueOf(stockTradingTermTradeItemUIModel.isSelected()));
        p0.ColorUtils().setCardCallBack(new Function0() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.view.adapter.StockTradingTermTradeListAdapter$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 83;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StockTradingTermTradeListAdapter.IsEnabledMessage(this.ColorUtils, p1, stockTradingTermTradeItemUIModel);
                int i5 = IsEnabledMessage + 83;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        });
        p0.ColorUtils().setSelectItemCallBack(new Function0() { // from class: br.com.xpinc.stock.trading.termtrading.presentation.view.adapter.StockTradingTermTradeListAdapter$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 63;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StockTradingTermTradeListAdapter.ColorUtils(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{this.IsEnabledMessageCompanion, Integer.valueOf(p1)}, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -1613330100, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), 1613330100);
                int i5 = FlutterError + 117;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(StockTradingTermTradeListAdapter stockTradingTermTradeListAdapter, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 35;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingTermTradeListAdapter, "");
            stockTradingTermTradeListAdapter.ColorUtils(i);
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingTermTradeListAdapter, "");
        stockTradingTermTradeListAdapter.ColorUtils(i);
        Unit unit2 = Unit.INSTANCE;
        int i4 = FlutterError + 61;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit2;
        }
        throw null;
    }

    private final void ColorUtils(int p0) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.IsEnabledMessage;
        if (i5 == p0) {
            this.ColorUtilsCompanion.get(i5).setSelected(false);
            notifyItemChanged(this.IsEnabledMessage);
            this.IsEnabledMessage = -1;
            this.IsEnabledMessageCompanion.IsEnabledMessage(null);
            return;
        }
        int i6 = i2 + 79;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        if (i5 != -1) {
            this.ColorUtilsCompanion.get(i5).setSelected(false);
            notifyItemChanged(this.IsEnabledMessage);
            int i8 = IsEnabledMessageCompanion + 97;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        }
        this.IsEnabledMessage = p0;
        this.IsEnabledMessageCompanion.IsEnabledMessage(this.ColorUtilsCompanion.get(p0));
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/view/adapter/StockTradingTermTradeListAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StockTradingTermTradeListAdapter stockTradingTermTradeListAdapter = (StockTradingTermTradeListAdapter) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stockTradingTermTradeListAdapter, iIntValue);
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 95;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessageCompanion;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((Integer) ColorUtils(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{this}, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), 1050749575, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -1050749574)).intValue();
    }

    static {
        int i = Messages_gKt + 53;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit ColorUtils(StockTradingTermTradeListAdapter stockTradingTermTradeListAdapter, int i) {
        return (Unit) ColorUtils(InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), new Object[]{stockTradingTermTradeListAdapter, Integer.valueOf(i)}, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), -1613330100, InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), InvestmentFragment$special$$inlined$appViewModel$2.ColorUtilsCompanion(), 1613330100);
    }

    public static /* synthetic */ Unit IsEnabledMessage(StockTradingTermTradeListAdapter stockTradingTermTradeListAdapter, int i, StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 119;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return ColorUtilsCompanion(stockTradingTermTradeListAdapter, i, stockTradingTermTradeItemUIModel);
        }
        ColorUtilsCompanion(stockTradingTermTradeListAdapter, i, stockTradingTermTradeItemUIModel);
        throw null;
    }
}
