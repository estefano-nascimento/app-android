package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicOptionPreviewWithButtonView;
import br.com.xp.dynamic.data.model.OptionPreviewVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicOptionPreviewWithButtonBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionPreviewWithButtonViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionPreviewWithButtonViewHolder;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionPreviewWithButtonControl;", "control", "<init>", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionPreviewWithButtonControl;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionPreviewWithButtonViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionPreviewWithButtonViewHolder;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionPreviewWithButtonControl;", "getControl", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/OptionPreviewWithButtonControl;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OptionPreviewWithButtonViewRenderer extends ViewRenderer<OptionPreviewWithButtonViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final OptionPreviewWithButtonControl control;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptionPreviewWithButtonViewRenderer(OptionPreviewWithButtonControl optionPreviewWithButtonControl) {
        super(DynamicComponent.OPTIONPREVIEWWITHBUTTON.getType());
        Intrinsics.checkNotNullParameter(optionPreviewWithButtonControl, "");
        this.control = optionPreviewWithButtonControl;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 75;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (OptionPreviewWithButtonViewHolder) viewHolder, z, i);
        if (i4 == 0) {
            int i5 = 36 / 0;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        OptionPreviewWithButtonViewHolder optionPreviewWithButtonViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = FlutterError + 23;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return optionPreviewWithButtonViewHolderCreateViewHolder;
        }
        throw null;
    }

    public final void bindView(SimpleVO model, OptionPreviewWithButtonViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        ViewDynamicOptionPreviewWithButtonBinding binding = holder.getItem().getBinding();
        Object value = model.getValue();
        Intrinsics.checkNotNull(value, "");
        binding.IsEnabledMessage((OptionPreviewVO) value);
        holder.getItem().getBinding().ColorUtilsCompanion(this.control);
        OptionPreviewVO optionPreviewVOFlutterError = holder.getItem().getBinding().FlutterError();
        if (optionPreviewVOFlutterError != null) {
            int i2 = FlutterError + 77;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0 ? optionPreviewVOFlutterError.getShowLoading() : optionPreviewVOFlutterError.getShowLoading()) {
                int i3 = FlutterError + 71;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                holder.getItem().showLoading();
                return;
            }
        }
        holder.getItem().removeLoading();
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final OptionPreviewWithButtonViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Object obj = null;
        OptionPreviewWithButtonViewHolder optionPreviewWithButtonViewHolder = new OptionPreviewWithButtonViewHolder(new XPDynamicOptionPreviewWithButtonView(context, null, 2, null));
        int i2 = FlutterError + 5;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return optionPreviewWithButtonViewHolder;
        }
        obj.hashCode();
        throw null;
    }

    public final OptionPreviewWithButtonControl getControl() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        OptionPreviewWithButtonControl optionPreviewWithButtonControl = this.control;
        if (i3 != 0) {
            int i4 = 47 / 0;
        }
        return optionPreviewWithButtonControl;
    }
}
