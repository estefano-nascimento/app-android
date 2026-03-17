package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.xpviewcomponents.databinding.ItemRadioBinding;
import br.com.xpinc.stock.dynamic.component.XPDynamicOptionPreviewWithButtonView;
import br.com.xpinc.stock.dynamic.data.model.OptionPreviewVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicOptionPreviewWithButtonStockBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u000e\u001a\u00020\u00108\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionPreviewWithButtonViewRenderer;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionPreviewWithButtonViewHolder;", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "p0", "p1", "", "p2", "", "p3", "", "FlutterError", "(Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionPreviewWithButtonViewHolder;)V", "Landroid/view/ViewGroup;", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionPreviewWithButtonViewHolder;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionPreviewWithButtonControl;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionPreviewWithButtonControl;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OptionPreviewWithButtonViewRenderer extends ViewRenderer<OptionPreviewWithButtonViewHolder> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final OptionPreviewWithButtonControl IsEnabledMessage;

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OptionPreviewWithButtonViewHolder optionPreviewWithButtonViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup);
        int i4 = IsEnabledMessage + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return optionPreviewWithButtonViewHolderIsEnabledMessage;
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ void IsEnabledMessageCompanion(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        FlutterError(simpleVO, (OptionPreviewWithButtonViewHolder) viewHolder);
        if (i4 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void FlutterError(SimpleVO simpleVO, OptionPreviewWithButtonViewHolder optionPreviewWithButtonViewHolder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(simpleVO, "");
        Intrinsics.checkNotNullParameter(optionPreviewWithButtonViewHolder, "");
        ViewDynamicOptionPreviewWithButtonStockBinding binding = optionPreviewWithButtonViewHolder.ColorUtilsCompanion().getBinding();
        Object value = simpleVO.getValue();
        Intrinsics.checkNotNull(value, "");
        binding.ColorUtilsCompanion((OptionPreviewVO) value);
        optionPreviewWithButtonViewHolder.ColorUtilsCompanion().getBinding().IsEnabledMessageCompanion(this.IsEnabledMessage);
        OptionPreviewVO optionPreviewVOIsEnabledMessageCompanion = optionPreviewWithButtonViewHolder.ColorUtilsCompanion().getBinding().IsEnabledMessageCompanion();
        if (optionPreviewVOIsEnabledMessageCompanion != null) {
            int i4 = ColorUtils + 31;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0 ? optionPreviewVOIsEnabledMessageCompanion.getShowLoading() : !optionPreviewVOIsEnabledMessageCompanion.getShowLoading()) {
                int i5 = ColorUtils + 25;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                optionPreviewWithButtonViewHolder.ColorUtilsCompanion().ColorUtils();
                return;
            }
        }
        XPDynamicOptionPreviewWithButtonView.IsEnabledMessage(new Object[]{optionPreviewWithButtonViewHolder.ColorUtilsCompanion()}, -957123990, ItemRadioBinding.IsEnabledMessage(), 957123990, ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage(), ItemRadioBinding.IsEnabledMessage());
        int i7 = ColorUtils + 13;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 94 / 0;
        }
    }

    private static OptionPreviewWithButtonViewHolder IsEnabledMessage(ViewGroup p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        OptionPreviewWithButtonViewHolder optionPreviewWithButtonViewHolder = new OptionPreviewWithButtonViewHolder(new XPDynamicOptionPreviewWithButtonView(context, null, 2, null));
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 20 / 0;
        }
        return optionPreviewWithButtonViewHolder;
    }
}
