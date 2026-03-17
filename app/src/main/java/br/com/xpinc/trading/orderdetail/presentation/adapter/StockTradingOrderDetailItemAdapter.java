package br.com.xpinc.trading.orderdetail.presentation.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.trading.orderdetail.databinding.StockTradingOrderDetailItemBinding;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderItemDetailUIModel;
import com.xpinc.soma.typography.SomaTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0013B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\u0005\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/adapter/StockTradingOrderDetailItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/trading/orderdetail/presentation/adapter/StockTradingOrderDetailItemAdapter$OptionHolder;", "", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderItemDetailUIModel;", "p0", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "", "p1", "ColorUtils", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/trading/orderdetail/presentation/adapter/StockTradingOrderDetailItemAdapter$OptionHolder;", "getItemCount", "()I", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/trading/orderdetail/presentation/adapter/StockTradingOrderDetailItemAdapter$OptionHolder;I)V", "Ljava/util/List;", "OptionHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderDetailItemAdapter extends RecyclerView.Adapter<OptionHolder> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<StockTradingOrderItemDetailUIModel> ColorUtilsCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion((OptionHolder) viewHolder, i);
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        OptionHolder optionHolderColorUtils = ColorUtils(viewGroup);
        int i5 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return optionHolderColorUtils;
    }

    public StockTradingOrderDetailItemAdapter(List<StockTradingOrderItemDetailUIModel> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtilsCompanion = list;
    }

    private OptionHolder ColorUtils(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        StockTradingOrderDetailItemBinding stockTradingOrderDetailItemBindingColorUtilsCompanion = StockTradingOrderDetailItemBinding.ColorUtilsCompanion(LayoutInflater.from(viewGroup.getContext()));
        Intrinsics.checkNotNullExpressionValue(stockTradingOrderDetailItemBindingColorUtilsCompanion, "");
        OptionHolder optionHolder = new OptionHolder(this, stockTradingOrderDetailItemBindingColorUtilsCompanion);
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return optionHolder;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion.size();
        }
        this.ColorUtilsCompanion.size();
        throw null;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void ColorUtilsCompanion(OptionHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        StockTradingOrderItemDetailUIModel stockTradingOrderItemDetailUIModel = this.ColorUtilsCompanion.get(p1);
        SomaTextView somaTextView = p0.IsEnabledMessage().IsEnabledMessageCompanion;
        somaTextView.setText(stockTradingOrderItemDetailUIModel.getKey());
        Object obj = null;
        somaTextView.setTypeface(null, stockTradingOrderItemDetailUIModel.isKeyBold() ? 1 : 0);
        SomaTextView somaTextView2 = p0.IsEnabledMessage().FlutterError;
        somaTextView2.setText(stockTradingOrderItemDetailUIModel.getValue());
        somaTextView2.setTypeface(null, stockTradingOrderItemDetailUIModel.isValueBold() ? 1 : 0);
        int i4 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/adapter/StockTradingOrderDetailItemAdapter$OptionHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/trading/orderdetail/databinding/StockTradingOrderDetailItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/trading/orderdetail/presentation/adapter/StockTradingOrderDetailItemAdapter;Lbr/com/xpinc/trading/orderdetail/databinding/StockTradingOrderDetailItemBinding;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/trading/orderdetail/databinding/StockTradingOrderDetailItemBinding;", "IsEnabledMessage", "()Lbr/com/xpinc/trading/orderdetail/databinding/StockTradingOrderDetailItemBinding;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class OptionHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final StockTradingOrderDetailItemBinding FlutterError;
        final /* synthetic */ StockTradingOrderDetailItemAdapter IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OptionHolder(StockTradingOrderDetailItemAdapter stockTradingOrderDetailItemAdapter, StockTradingOrderDetailItemBinding stockTradingOrderDetailItemBinding) {
            super(stockTradingOrderDetailItemBinding.ColorUtilsCompanion());
            Intrinsics.checkNotNullParameter(stockTradingOrderDetailItemBinding, "");
            this.IsEnabledMessageCompanion = stockTradingOrderDetailItemAdapter;
            this.FlutterError = stockTradingOrderDetailItemBinding;
        }

        public final StockTradingOrderDetailItemBinding IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError + 1;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return this.FlutterError;
            }
            throw null;
        }
    }
}
