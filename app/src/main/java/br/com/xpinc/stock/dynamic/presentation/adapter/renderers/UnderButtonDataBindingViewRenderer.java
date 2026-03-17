package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.dynamic.component.XPUnderButtonDataBinding;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.domain.ClickControl;
import br.com.xpinc.stock.widget.xpviewcomponents.XPUnderButtonStock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000b\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u000f8\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/UnderButtonDataBindingViewRenderer;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/UnderButtonDataBindingViewHolder;", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "p0", "p1", "", "p2", "", "p3", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/UnderButtonDataBindingViewHolder;)V", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/UnderButtonDataBindingViewHolder;", "Lbr/com/xpinc/stock/dynamic/domain/ClickControl;", "IsEnabledMessage", "Lbr/com/xpinc/stock/dynamic/domain/ClickControl;", "ColorUtils", "ColorUtilsCompanion", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UnderButtonDataBindingViewRenderer extends ViewRenderer<UnderButtonDataBindingViewHolder> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ClickControl ColorUtils;

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        UnderButtonDataBindingViewHolder underButtonDataBindingViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup);
        if (i3 == 0) {
            return underButtonDataBindingViewHolderIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void IsEnabledMessageCompanion(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion(simpleVO, (UnderButtonDataBindingViewHolder) viewHolder);
        if (i4 != 0) {
            throw null;
        }
        int i5 = IsEnabledMessageCompanion + 29;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 81 / 0;
        }
    }

    private void IsEnabledMessageCompanion(SimpleVO simpleVO, UnderButtonDataBindingViewHolder underButtonDataBindingViewHolder) {
        XPUnderButtonStock xPUnderButtonStock;
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 125;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(simpleVO, "");
        Intrinsics.checkNotNullParameter(underButtonDataBindingViewHolder, "");
        underButtonDataBindingViewHolder.ColorUtilsCompanion().ColorUtilsCompanion().FlutterError(simpleVO);
        underButtonDataBindingViewHolder.ColorUtilsCompanion().ColorUtilsCompanion().ColorUtils(this.ColorUtils);
        if (!this.IsEnabledMessage) {
            underButtonDataBindingViewHolder.ColorUtilsCompanion().ColorUtilsCompanion().ColorUtils.setVisibility(8);
            return;
        }
        int i5 = ColorUtils + 109;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            xPUnderButtonStock = underButtonDataBindingViewHolder.ColorUtilsCompanion().ColorUtilsCompanion().ColorUtils;
            i = 1;
        } else {
            xPUnderButtonStock = underButtonDataBindingViewHolder.ColorUtilsCompanion().ColorUtilsCompanion().ColorUtils;
            i = 0;
        }
        xPUnderButtonStock.setVisibility(i);
        int i6 = ColorUtils + 75;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private static UnderButtonDataBindingViewHolder IsEnabledMessageCompanion(ViewGroup p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        UnderButtonDataBindingViewHolder underButtonDataBindingViewHolder = new UnderButtonDataBindingViewHolder(new XPUnderButtonDataBinding(context, null, 2, null));
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return underButtonDataBindingViewHolder;
    }
}
