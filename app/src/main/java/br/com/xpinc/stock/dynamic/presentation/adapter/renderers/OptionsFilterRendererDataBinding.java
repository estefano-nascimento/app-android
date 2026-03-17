package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.dynamic.component.XPDynamicOptionsFilterViewDataBinding;
import br.com.xpinc.stock.dynamic.data.model.OptionFilterVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.domain.DynamicComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000e\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionsFilterRendererDataBinding;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionsFilterViewHolderDataBinding;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionFilterControl;", "p0", "<init>", "(Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionFilterControl;)V", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "p1", "", "p2", "", "p3", "", "ColorUtils", "(Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionsFilterViewHolderDataBinding;)V", "Landroid/view/ViewGroup;", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionsFilterViewHolderDataBinding;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/OptionFilterControl;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OptionsFilterRendererDataBinding extends ViewRenderer<OptionsFilterViewHolderDataBinding> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final OptionFilterControl ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptionsFilterRendererDataBinding(OptionFilterControl optionFilterControl) {
        super(DynamicComponent.ToggleMessageCompanion.IsEnabledMessage());
        Intrinsics.checkNotNullParameter(optionFilterControl, "");
        this.ColorUtils = optionFilterControl;
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        OptionsFilterViewHolderDataBinding optionsFilterViewHolderDataBindingColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtils + 89;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return optionsFilterViewHolderDataBindingColorUtilsCompanion;
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ void IsEnabledMessageCompanion(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 81;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils(simpleVO, (OptionsFilterViewHolderDataBinding) viewHolder);
        if (i4 != 0) {
            throw null;
        }
    }

    private void ColorUtils(SimpleVO simpleVO, OptionsFilterViewHolderDataBinding optionsFilterViewHolderDataBinding) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(simpleVO, "");
        Intrinsics.checkNotNullParameter(optionsFilterViewHolderDataBinding, "");
        optionsFilterViewHolderDataBinding.IsEnabledMessageCompanion().getBinding().IsEnabledMessage((OptionFilterVO) simpleVO);
        optionsFilterViewHolderDataBinding.IsEnabledMessageCompanion().getBinding().IsEnabledMessage(this.ColorUtils);
        int i4 = ColorUtils + 25;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 11 / 0;
        }
    }

    private static OptionsFilterViewHolderDataBinding ColorUtilsCompanion(ViewGroup p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        OptionsFilterViewHolderDataBinding optionsFilterViewHolderDataBinding = new OptionsFilterViewHolderDataBinding(new XPDynamicOptionsFilterViewDataBinding(context, null));
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return optionsFilterViewHolderDataBinding;
        }
        throw null;
    }
}
