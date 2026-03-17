package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.dynamic.data.model.SimpleHorizontalItemVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.databinding.ItemSimpleLinearHorizontalBinding;
import br.com.xpinc.stock.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\r\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/LinearHorizontalViewRendererDataBinding;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/LinearHorizontalViewHolderDataBinding;", "<init>", "()V", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "p0", "p1", "", "p2", "", "p3", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/LinearHorizontalViewHolderDataBinding;)V", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/LinearHorizontalViewHolderDataBinding;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LinearHorizontalViewRendererDataBinding extends ViewRenderer<LinearHorizontalViewHolderDataBinding> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public LinearHorizontalViewRendererDataBinding() {
        super(DynamicComponent.Messages_gKt.IsEnabledMessage());
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        LinearHorizontalViewHolderDataBinding linearHorizontalViewHolderDataBindingColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        if (i3 == 0) {
            int i4 = 50 / 0;
        }
        return linearHorizontalViewHolderDataBindingColorUtilsCompanion;
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ void IsEnabledMessageCompanion(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        ColorUtilsCompanion(simpleVO, (LinearHorizontalViewHolderDataBinding) viewHolder);
        int i5 = ColorUtils + 51;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    private static LinearHorizontalViewHolderDataBinding ColorUtilsCompanion(ViewGroup p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Object obj = null;
        LinearHorizontalViewHolderDataBinding linearHorizontalViewHolderDataBinding = new LinearHorizontalViewHolderDataBinding(new XPLinearHorizontalViewRendererDataBinding(context, null));
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return linearHorizontalViewHolderDataBinding;
        }
        obj.hashCode();
        throw null;
    }

    private static void ColorUtilsCompanion(SimpleVO simpleVO, LinearHorizontalViewHolderDataBinding linearHorizontalViewHolderDataBinding) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(simpleVO, "");
        Intrinsics.checkNotNullParameter(linearHorizontalViewHolderDataBinding, "");
        ItemSimpleLinearHorizontalBinding binding = linearHorizontalViewHolderDataBinding.FlutterError().getBinding();
        Object objConvertValue = new ObjectMapper().convertValue(simpleVO.getValue(), (Class<Object>) SimpleHorizontalItemVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xpinc.stock.dynamic.data.model.SimpleHorizontalItemVO");
        }
        int i2 = ColorUtils + 83;
        FlutterError = i2 % 128;
        SimpleHorizontalItemVO simpleHorizontalItemVO = (SimpleHorizontalItemVO) objConvertValue;
        if (i2 % 2 != 0) {
            binding.ColorUtilsCompanion(simpleHorizontalItemVO);
        } else {
            binding.ColorUtilsCompanion(simpleHorizontalItemVO);
            int i3 = 68 / 0;
        }
    }
}
