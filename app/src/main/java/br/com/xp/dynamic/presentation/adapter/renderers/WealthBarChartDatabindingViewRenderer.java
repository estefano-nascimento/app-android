package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.components.chart.bar.BarChartAdapter;
import br.com.xp.dynamic.component.XPDynamicWealthBarChartDatabindingView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.data.model.WealthBarChartVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/WealthBarChartDatabindingViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/WealthBarChartDatabindingViewHolder;", "<init>", "()V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/WealthBarChartDatabindingViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/WealthBarChartDatabindingViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WealthBarChartDatabindingViewRenderer extends ViewRenderer<WealthBarChartDatabindingViewHolder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public WealthBarChartDatabindingViewRenderer() {
        super(DynamicComponent.WEALTHBARCHARTV2.getType());
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 51;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (WealthBarChartDatabindingViewHolder) viewHolder, z, i);
        if (i4 == 0) {
            int i5 = 88 / 0;
        }
        int i6 = IsEnabledMessageCompanion + 7;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WealthBarChartDatabindingViewHolder wealthBarChartDatabindingViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 != 0) {
            int i4 = 84 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 67;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return wealthBarChartDatabindingViewHolderCreateViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final WealthBarChartDatabindingViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        WealthBarChartDatabindingViewHolder wealthBarChartDatabindingViewHolder = new WealthBarChartDatabindingViewHolder(new XPDynamicWealthBarChartDatabindingView(context, null));
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return wealthBarChartDatabindingViewHolder;
        }
        throw null;
    }

    public final void bindView(SimpleVO model, WealthBarChartDatabindingViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) WealthBarChartVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.WealthBarChartVO");
        }
        WealthBarChartVO wealthBarChartVO = (WealthBarChartVO) objConvertValue;
        holder.getItem().getBinding().IsEnabledMessage(wealthBarChartVO);
        holder.getItem().getBinding().ColorUtilsCompanion(new BarChartAdapter(wealthBarChartVO.transformChart()));
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }
}
