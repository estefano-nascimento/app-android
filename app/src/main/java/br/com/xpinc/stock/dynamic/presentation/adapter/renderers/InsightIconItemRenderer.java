package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.dynamic.component.XPDynamicNewsIconItemView;
import br.com.xpinc.stock.dynamic.data.model.InsightItemVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicNewsIconItemStockBinding;
import br.com.xpinc.stock.dynamic.domain.ActionNewsItemVo;
import br.com.xpinc.stock.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u000e\u0010\u0011R\u0011\u0010\u0013\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/InsightIconItemRenderer;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/InsightIconItemViewHolder;", "Lbr/com/xpinc/stock/dynamic/domain/ActionNewsItemVo;", "p0", "<init>", "(Lbr/com/xpinc/stock/dynamic/domain/ActionNewsItemVo;)V", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "p1", "", "p2", "", "p3", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/InsightIconItemViewHolder;)V", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/InsightIconItemViewHolder;", "Lbr/com/xpinc/stock/dynamic/domain/ActionNewsItemVo;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InsightIconItemRenderer extends ViewRenderer<InsightIconItemViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ActionNewsItemVo IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsightIconItemRenderer(ActionNewsItemVo actionNewsItemVo) {
        super(DynamicComponent.ColorUtils.IsEnabledMessage());
        Intrinsics.checkNotNullParameter(actionNewsItemVo, "");
        this.IsEnabledMessage = actionNewsItemVo;
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        InsightIconItemViewHolder insightIconItemViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup);
        int i4 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return insightIconItemViewHolderIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void IsEnabledMessageCompanion(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion(simpleVO, (InsightIconItemViewHolder) viewHolder);
        int i5 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    private static InsightIconItemViewHolder IsEnabledMessageCompanion(ViewGroup p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        InsightIconItemViewHolder insightIconItemViewHolder = new InsightIconItemViewHolder(new XPDynamicNewsIconItemView(context));
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return insightIconItemViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void IsEnabledMessageCompanion(SimpleVO simpleVO, InsightIconItemViewHolder insightIconItemViewHolder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(simpleVO, "");
        Intrinsics.checkNotNullParameter(insightIconItemViewHolder, "");
        ViewDynamicNewsIconItemStockBinding viewDynamicNewsIconItemStockBindingIsEnabledMessage = insightIconItemViewHolder.IsEnabledMessageCompanion().IsEnabledMessage();
        Object objConvertValue = new ObjectMapper().convertValue(simpleVO.getValue(), (Class<Object>) InsightItemVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xpinc.stock.dynamic.data.model.InsightItemVO");
        }
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        InsightItemVO insightItemVO = (InsightItemVO) objConvertValue;
        if (i2 % 2 == 0) {
            viewDynamicNewsIconItemStockBindingIsEnabledMessage.ColorUtils(insightItemVO);
            insightIconItemViewHolder.IsEnabledMessageCompanion().IsEnabledMessage().ColorUtilsCompanion(this.IsEnabledMessage);
        } else {
            viewDynamicNewsIconItemStockBindingIsEnabledMessage.ColorUtils(insightItemVO);
            insightIconItemViewHolder.IsEnabledMessageCompanion().IsEnabledMessage().ColorUtilsCompanion(this.IsEnabledMessage);
            throw null;
        }
    }
}
