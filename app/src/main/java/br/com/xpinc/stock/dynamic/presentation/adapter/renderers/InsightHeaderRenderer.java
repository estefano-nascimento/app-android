package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.dynamic.component.XPDynamicNewsHeaderView;
import br.com.xpinc.stock.dynamic.data.model.InsightHeaderVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.databinding.ViewDynamicNewsHeaderStockBinding;
import br.com.xpinc.stock.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/InsightHeaderRenderer;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/InsightHeaderViewHolder;", "<init>", "()V", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "p0", "p1", "", "p2", "", "p3", "", "ColorUtils", "(Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/InsightHeaderViewHolder;)V", "Landroid/view/ViewGroup;", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/InsightHeaderViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InsightHeaderRenderer extends ViewRenderer<InsightHeaderViewHolder> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public InsightHeaderRenderer() {
        super(DynamicComponent.FlutterError.IsEnabledMessage());
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder FlutterError(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        InsightHeaderViewHolder insightHeaderViewHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        int i4 = ColorUtils + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return insightHeaderViewHolderColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ void IsEnabledMessageCompanion(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 105;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils(simpleVO, (InsightHeaderViewHolder) viewHolder);
        if (i4 != 0) {
            throw null;
        }
        int i5 = ColorUtils + 67;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private static InsightHeaderViewHolder ColorUtilsCompanion(ViewGroup p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        InsightHeaderViewHolder insightHeaderViewHolder = new InsightHeaderViewHolder(new XPDynamicNewsHeaderView(context));
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 96 / 0;
        }
        return insightHeaderViewHolder;
    }

    private static void ColorUtils(SimpleVO simpleVO, InsightHeaderViewHolder insightHeaderViewHolder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(simpleVO, "");
        Intrinsics.checkNotNullParameter(insightHeaderViewHolder, "");
        ViewDynamicNewsHeaderStockBinding viewDynamicNewsHeaderStockBindingColorUtilsCompanion = insightHeaderViewHolder.IsEnabledMessage().ColorUtilsCompanion();
        Object objConvertValue = new ObjectMapper().convertValue(simpleVO.getValue(), (Class<Object>) InsightHeaderVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xpinc.stock.dynamic.data.model.InsightHeaderVO");
        }
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        viewDynamicNewsHeaderStockBindingColorUtilsCompanion.ColorUtils((InsightHeaderVO) objConvertValue);
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
