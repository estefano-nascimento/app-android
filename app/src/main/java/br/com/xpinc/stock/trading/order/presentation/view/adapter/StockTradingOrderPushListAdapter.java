package br.com.xpinc.stock.trading.order.presentation.view.adapter;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.exchange.data.ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderPushItemUIModel;
import br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderPushCard;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0011\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderPushListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderPushViewHolder;", "Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderPushListListener;", "p0", "<init>", "(Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderPushListListener;)V", "Landroid/view/ViewGroup;", "", "p1", "ColorUtils", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderPushViewHolder;", "", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderPushItemUIModel;", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)V", "ColorUtilsCompanion", "(I)V", "(Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderPushViewHolder;I)V", "getItemCount", "()I", "Lbr/com/xpinc/stock/trading/order/presentation/view/adapter/StockTradingOrderPushListListener;", "", "FlutterError", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderPushListAdapter extends RecyclerView.Adapter<StockTradingOrderPushViewHolder> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private List<StockTradingOrderPushItemUIModel> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private StockTradingOrderPushListListener ColorUtilsCompanion;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i3;
        int i9 = ~(i7 | i8);
        int i10 = ~(i6 | i3);
        int i11 = i9 | i10;
        int i12 = ~i6;
        int i13 = i9 | (~(i12 | i5)) | i10;
        int i14 = (~(i3 | i6 | i5)) | (~(i7 | i12 | i8));
        int i15 = i6 + i5 + i + (1322235619 * i4) + (440487356 * i2);
        int i16 = i15 * i15;
        int i17 = (((-1102165783) * i6) - 2100690944) + ((-281430247) * i5) + ((-820735536) * i11) + (i13 * 410367768) + (410367768 * i14) + ((-691798016) * i) + ((-942931968) * i4) + ((-1410334720) * i2) + (1251606528 * i16);
        int i18 = (i6 * 157034417) + 1376579869 + (i5 * 157036385) + (i11 * (-1968)) + (i13 * 984) + (i14 * 984) + (i * 157035401) + (i4 * (-982187909)) + (i2 * (-1869533796)) + (i16 * (-899022848));
        return i17 + ((i18 * i18) * (-511311872)) != 1 ? ColorUtils(objArr) : FlutterError(objArr);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((StockTradingOrderPushViewHolder) viewHolder, i);
        int i5 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        StockTradingOrderPushViewHolder stockTradingOrderPushViewHolderColorUtils = ColorUtils(viewGroup);
        if (i4 == 0) {
            throw null;
        }
        int i5 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return stockTradingOrderPushViewHolderColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    public StockTradingOrderPushListAdapter(StockTradingOrderPushListListener stockTradingOrderPushListListener) {
        Intrinsics.checkNotNullParameter(stockTradingOrderPushListListener, "");
        this.ColorUtilsCompanion = stockTradingOrderPushListListener;
        this.FlutterError = new ArrayList();
    }

    private static StockTradingOrderPushViewHolder ColorUtils(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        StockTradingOrderPushViewHolder stockTradingOrderPushViewHolder = new StockTradingOrderPushViewHolder(new StockTradingOrderPushCard(context, null, 2, 0 == true ? 1 : 0));
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderPushViewHolder;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(java.util.List<br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderPushItemUIModel> r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.order.presentation.view.adapter.StockTradingOrderPushListAdapter.IsEnabledMessage
            int r1 = r1 + 89
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.order.presentation.view.adapter.StockTradingOrderPushListAdapter.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            java.util.List<br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderPushItemUIModel> r1 = r3.FlutterError
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ 1
            if (r1 == 0) goto L34
            goto L2f
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            java.util.List<br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderPushItemUIModel> r1 = r3.FlutterError
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ 1
            if (r1 == 0) goto L34
        L2f:
            java.util.List<br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderPushItemUIModel> r1 = r3.FlutterError
            r1.clear()
        L34:
            java.util.List<br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderPushItemUIModel> r1 = r3.FlutterError
            java.util.Collection r4 = (java.util.Collection) r4
            r1.addAll(r4)
            int r4 = br.com.xpinc.stock.trading.order.presentation.view.adapter.StockTradingOrderPushListAdapter.ColorUtilsCompanion
            int r4 = r4 + 115
            int r1 = r4 % 128
            br.com.xpinc.stock.trading.order.presentation.view.adapter.StockTradingOrderPushListAdapter.IsEnabledMessage = r1
            int r4 = r4 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.presentation.view.adapter.StockTradingOrderPushListAdapter.IsEnabledMessageCompanion(java.util.List):void");
    }

    public final void ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.FlutterError.remove(p0);
            notifyItemRemoved(p0);
            notifyItemRangeChanged(p0, this.FlutterError.size());
            obj.hashCode();
            throw null;
        }
        this.FlutterError.remove(p0);
        notifyItemRemoved(p0);
        notifyItemRangeChanged(p0, this.FlutterError.size());
        int i3 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StockTradingOrderPushListAdapter stockTradingOrderPushListAdapter = (StockTradingOrderPushListAdapter) objArr[0];
        StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel = (StockTradingOrderPushItemUIModel) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderPushListAdapter, "");
            Intrinsics.checkNotNullParameter(stockTradingOrderPushItemUIModel, "");
            stockTradingOrderPushListAdapter.ColorUtilsCompanion.FlutterError(stockTradingOrderPushItemUIModel);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderPushListAdapter, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderPushItemUIModel, "");
        stockTradingOrderPushListAdapter.ColorUtilsCompanion.FlutterError(stockTradingOrderPushItemUIModel);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unit2;
        }
        throw null;
    }

    private static final Unit IsEnabledMessage(StockTradingOrderPushListAdapter stockTradingOrderPushListAdapter, StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderPushListAdapter, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderPushItemUIModel, "");
        stockTradingOrderPushListAdapter.ColorUtilsCompanion.ColorUtils(stockTradingOrderPushItemUIModel, i);
        Unit unit = Unit.INSTANCE;
        int i5 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    private static final Unit ColorUtils(StockTradingOrderPushListAdapter stockTradingOrderPushListAdapter, StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderPushListAdapter, "");
        Intrinsics.checkNotNullParameter(stockTradingOrderPushItemUIModel, "");
        stockTradingOrderPushListAdapter.ColorUtilsCompanion.FlutterError(stockTradingOrderPushItemUIModel, i);
        Unit unit = Unit.INSTANCE;
        int i5 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    private void ColorUtilsCompanion(StockTradingOrderPushViewHolder p0, final int p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel = this.FlutterError.get(p1);
        StockTradingOrderPushCard stockTradingOrderPushCardFlutterError = p0.FlutterError();
        stockTradingOrderPushCardFlutterError.setStatusDate(stockTradingOrderPushItemUIModel.getStatusDate());
        stockTradingOrderPushCardFlutterError.setTitle(stockTradingOrderPushItemUIModel.getAssetDescription());
        stockTradingOrderPushCardFlutterError.setStatusDate(stockTradingOrderPushItemUIModel.getStatusDate());
        stockTradingOrderPushCardFlutterError.setStatusDescription(stockTradingOrderPushItemUIModel.getStatusDescription());
        if (stockTradingOrderPushItemUIModel.isStatusRejected()) {
            int i4 = ColorUtilsCompanion + 121;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            stockTradingOrderPushCardFlutterError.setStatusColor(stockTradingOrderPushItemUIModel.getStatusColor());
        }
        stockTradingOrderPushCardFlutterError.setListDetail(stockTradingOrderPushItemUIModel.getDetail());
        stockTradingOrderPushCardFlutterError.setMessage(stockTradingOrderPushItemUIModel.getMessage());
        stockTradingOrderPushCardFlutterError.setEditOrderVisibility(stockTradingOrderPushItemUIModel.getAction().getShowEdit());
        stockTradingOrderPushCardFlutterError.setEditAction(new Function0() { // from class: br.com.xpinc.stock.trading.order.presentation.view.adapter.StockTradingOrderPushListAdapter$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 73;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                Unit unitColorUtilsCompanion = StockTradingOrderPushListAdapter.ColorUtilsCompanion(this.IsEnabledMessage, stockTradingOrderPushItemUIModel);
                int i9 = FlutterError + 39;
                ColorUtils = i9 % 128;
                if (i9 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                throw null;
            }
        });
        stockTradingOrderPushCardFlutterError.setApproveOrderVisibility(stockTradingOrderPushItemUIModel.getAction().getShowApprove());
        stockTradingOrderPushCardFlutterError.setApproveAction(new Function0() { // from class: br.com.xpinc.stock.trading.order.presentation.view.adapter.StockTradingOrderPushListAdapter$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = FlutterError + 37;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                Unit unitIsEnabledMessageCompanion = StockTradingOrderPushListAdapter.IsEnabledMessageCompanion(this.ColorUtilsCompanion, stockTradingOrderPushItemUIModel, p1);
                int i9 = ColorUtils + 39;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                return unitIsEnabledMessageCompanion;
            }
        });
        stockTradingOrderPushCardFlutterError.setRejectOrderVisibility(stockTradingOrderPushItemUIModel.getAction().getShowReject());
        stockTradingOrderPushCardFlutterError.setRejectAction(new Function0() { // from class: br.com.xpinc.stock.trading.order.presentation.view.adapter.StockTradingOrderPushListAdapter$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 105;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                StockTradingOrderPushListAdapter stockTradingOrderPushListAdapter = this.FlutterError;
                if (i8 == 0) {
                    return StockTradingOrderPushListAdapter.FlutterError(stockTradingOrderPushListAdapter, stockTradingOrderPushItemUIModel, p1);
                }
                StockTradingOrderPushListAdapter.FlutterError(stockTradingOrderPushListAdapter, stockTradingOrderPushItemUIModel, p1);
                throw null;
            }
        });
        int i6 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StockTradingOrderPushListAdapter stockTradingOrderPushListAdapter = (StockTradingOrderPushListAdapter) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int size = stockTradingOrderPushListAdapter.FlutterError.size();
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return Integer.valueOf(size);
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        Object[] objArr = {this};
        return ((Integer) FlutterError(ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), objArr, ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), 673979547, -673979546)).intValue();
    }

    private static final Unit FlutterError(StockTradingOrderPushListAdapter stockTradingOrderPushListAdapter, StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel) {
        Object[] objArr = {stockTradingOrderPushListAdapter, stockTradingOrderPushItemUIModel};
        return (Unit) FlutterError(ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), objArr, ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), 598942893, -598942893);
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StockTradingOrderPushListAdapter stockTradingOrderPushListAdapter, StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion();
        Unit unit = (Unit) FlutterError(ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), iColorUtilsCompanion, new Object[]{stockTradingOrderPushListAdapter, stockTradingOrderPushItemUIModel}, ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda15.ColorUtilsCompanion(), 598942893, -598942893);
        int i4 = ColorUtilsCompanion + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    public static /* synthetic */ Unit FlutterError(StockTradingOrderPushListAdapter stockTradingOrderPushListAdapter, StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            ColorUtils(stockTradingOrderPushListAdapter, stockTradingOrderPushItemUIModel, i);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(stockTradingOrderPushListAdapter, stockTradingOrderPushItemUIModel, i);
        int i4 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StockTradingOrderPushListAdapter stockTradingOrderPushListAdapter, StockTradingOrderPushItemUIModel stockTradingOrderPushItemUIModel, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stockTradingOrderPushListAdapter, stockTradingOrderPushItemUIModel, i);
        if (i4 == 0) {
            int i5 = 56 / 0;
        }
        return unitIsEnabledMessage;
    }
}
