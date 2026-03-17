package br.com.xpinc.stock.widget.overview;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.widget.databinding.ItemOverviewBinding;
import br.com.xpinc.stock.widget.overview.model.OverviewItem;
import com.xpinc.soma.typography.SomaTextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0014B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\u0005\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/widget/overview/OverviewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/widget/overview/OverviewAdapter$OptionHolder;", "", "Lbr/com/xpinc/stock/widget/overview/model/OverviewItem;", "p0", "<init>", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "", "p1", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/widget/overview/OverviewAdapter$OptionHolder;", "getItemCount", "()I", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/widget/overview/OverviewAdapter$OptionHolder;I)V", "Ljava/util/List;", "ColorUtils", "OptionHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OverviewAdapter extends RecyclerView.Adapter<OptionHolder> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public List<OverviewItem> ColorUtils;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 83;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion((OptionHolder) viewHolder, i);
        int i5 = ColorUtilsCompanion + 37;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 83;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        OptionHolder optionHolderIsEnabledMessage = IsEnabledMessage(viewGroup);
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = ColorUtilsCompanion + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return optionHolderIsEnabledMessage;
    }

    public OverviewAdapter(List<OverviewItem> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtils = list;
    }

    private OptionHolder IsEnabledMessage(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        ItemOverviewBinding itemOverviewBindingColorUtilsCompanion = ItemOverviewBinding.ColorUtilsCompanion(LayoutInflater.from(viewGroup.getContext()));
        Intrinsics.checkNotNullExpressionValue(itemOverviewBindingColorUtilsCompanion, "");
        OptionHolder optionHolder = new OptionHolder(this, itemOverviewBindingColorUtilsCompanion);
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return optionHolder;
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ColorUtils.size();
        int i4 = ColorUtilsCompanion + 7;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return size;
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
    private void IsEnabledMessageCompanion(OptionHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        OverviewItem overviewItem = this.ColorUtils.get(p1);
        SomaTextView somaTextView = p0.IsEnabledMessage().IsEnabledMessageCompanion;
        somaTextView.setText(overviewItem.getItemDescription().getString());
        Object obj = null;
        somaTextView.setTypeface(null, overviewItem.getItemDescription().isBold() ? 1 : 0);
        SomaTextView somaTextView2 = p0.IsEnabledMessage().IsEnabledMessage;
        somaTextView2.setText(overviewItem.getItemValue().getString());
        somaTextView2.setTypeface(null, overviewItem.getItemValue().isBold() ? 1 : 0);
        int i4 = ColorUtils + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0006\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/widget/overview/OverviewAdapter$OptionHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/widget/databinding/ItemOverviewBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/widget/overview/OverviewAdapter;Lbr/com/xpinc/stock/widget/databinding/ItemOverviewBinding;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/widget/databinding/ItemOverviewBinding;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/widget/databinding/ItemOverviewBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class OptionHolder extends RecyclerView.ViewHolder {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;
        final /* synthetic */ OverviewAdapter ColorUtils;
        private final ItemOverviewBinding ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OptionHolder(OverviewAdapter overviewAdapter, ItemOverviewBinding itemOverviewBinding) {
            super(itemOverviewBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemOverviewBinding, "");
            this.ColorUtils = overviewAdapter;
            this.ColorUtilsCompanion = itemOverviewBinding;
        }

        public final ItemOverviewBinding IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 19;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            ItemOverviewBinding itemOverviewBinding = this.ColorUtilsCompanion;
            int i4 = i2 + 109;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 7 / 0;
            }
            return itemOverviewBinding;
        }
    }
}
