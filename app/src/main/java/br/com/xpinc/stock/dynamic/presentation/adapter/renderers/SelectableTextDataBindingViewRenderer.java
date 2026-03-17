package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwner;
import br.com.xpinc.stock.dynamic.component.XPDynamicSelectableDatabindingTextView;
import br.com.xpinc.stock.dynamic.data.model.SelectableTextVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicSelectableDatabindingTextViewStockBinding;
import br.com.xpinc.stock.dynamic.domain.DynamicComponent;
import br.com.xpinc.stock.dynamic.domain.SelectableTextControl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u000e\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/SelectableTextDataBindingViewRenderer;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/SelectableDatabindingViewHolder;", "Lbr/com/xpinc/stock/dynamic/domain/SelectableTextControl;", "p0", "<init>", "(Lbr/com/xpinc/stock/dynamic/domain/SelectableTextControl;)V", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "p1", "", "p2", "", "p3", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/SelectableDatabindingViewHolder;)V", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/SelectableDatabindingViewHolder;", "ColorUtils", "Lbr/com/xpinc/stock/dynamic/domain/SelectableTextControl;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectableTextDataBindingViewRenderer extends ViewRenderer<SelectableDatabindingViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SelectableTextControl ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectableTextDataBindingViewRenderer(SelectableTextControl selectableTextControl) {
        super(DynamicComponent.ToggleMessage.IsEnabledMessage());
        Intrinsics.checkNotNullParameter(selectableTextControl, "");
        this.ColorUtilsCompanion = selectableTextControl;
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SelectableDatabindingViewHolder selectableDatabindingViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup);
        if (i3 != 0) {
            int i4 = 56 / 0;
        }
        int i5 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return selectableDatabindingViewHolderIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ void IsEnabledMessageCompanion(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion(simpleVO, (SelectableDatabindingViewHolder) viewHolder);
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private void IsEnabledMessageCompanion(SimpleVO simpleVO, SelectableDatabindingViewHolder selectableDatabindingViewHolder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(simpleVO, "");
        Intrinsics.checkNotNullParameter(selectableDatabindingViewHolder, "");
        ViewDynamicSelectableDatabindingTextViewStockBinding viewDynamicSelectableDatabindingTextViewStockBindingFlutterError = selectableDatabindingViewHolder.IsEnabledMessageCompanion().FlutterError();
        Object context = selectableDatabindingViewHolder.IsEnabledMessageCompanion().getContext();
        Intrinsics.checkNotNull(context, "");
        viewDynamicSelectableDatabindingTextViewStockBindingFlutterError.setLifecycleOwner((LifecycleOwner) context);
        ViewDynamicSelectableDatabindingTextViewStockBinding viewDynamicSelectableDatabindingTextViewStockBindingFlutterError2 = selectableDatabindingViewHolder.IsEnabledMessageCompanion().FlutterError();
        Object value = simpleVO.getValue();
        Intrinsics.checkNotNull(value, "");
        viewDynamicSelectableDatabindingTextViewStockBindingFlutterError2.FlutterError((SelectableTextVO) value);
        selectableDatabindingViewHolder.IsEnabledMessageCompanion().FlutterError().IsEnabledMessage(this.ColorUtilsCompanion);
        selectableDatabindingViewHolder.IsEnabledMessageCompanion().setSelected(Intrinsics.areEqual(((SelectableTextVO) simpleVO.getValue()).getSelected(), Boolean.TRUE));
        int i4 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static SelectableDatabindingViewHolder IsEnabledMessageCompanion(ViewGroup p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SelectableDatabindingViewHolder selectableDatabindingViewHolder = new SelectableDatabindingViewHolder(new XPDynamicSelectableDatabindingTextView(context, null, 2, null));
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return selectableDatabindingViewHolder;
    }
}
