package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicLineChartEmpty;
import br.com.xp.dynamic.data.model.LineChartEmptyVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/LineChartEmptyViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/LineChartEmptyViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/component/XPDynamicLineChartEmpty$InvestClickListener;", "investClickListener", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/component/XPDynamicLineChartEmpty$InvestClickListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/LineChartEmptyViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/LineChartEmptyViewHolder;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/component/XPDynamicLineChartEmpty$InvestClickListener;", "getInvestClickListener", "()Lbr/com/xp/dynamic/component/XPDynamicLineChartEmpty$InvestClickListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LineChartEmptyViewRenderer extends ViewRenderer<LineChartEmptyViewHolder> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Context context;
    private final XPDynamicLineChartEmpty.InvestClickListener investClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LineChartEmptyViewRenderer(Context context, DynamicComponent dynamicComponent, XPDynamicLineChartEmpty.InvestClickListener investClickListener) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        Intrinsics.checkNotNullParameter(investClickListener, "");
        this.context = context;
        this.investClickListener = investClickListener;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 105;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (LineChartEmptyViewHolder) viewHolder, z, i);
        int i5 = ColorUtils + 71;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        LineChartEmptyViewHolder lineChartEmptyViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
        int i5 = ColorUtilsCompanion + 123;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return lineChartEmptyViewHolderCreateViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final LineChartEmptyViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        LineChartEmptyViewHolder lineChartEmptyViewHolder = new LineChartEmptyViewHolder(new XPDynamicLineChartEmpty(this.context, null));
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return lineChartEmptyViewHolder;
        }
        throw null;
    }

    public final void bindView(SimpleVO model, LineChartEmptyViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        XPDynamicLineChartEmpty item = holder.getItem();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) LineChartEmptyVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.LineChartEmptyVO");
        }
        int i2 = ColorUtilsCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        item.setLineChartEmptyVO((LineChartEmptyVO) objConvertValue);
        holder.getItem().setListener(this.investClickListener);
        int i4 = ColorUtilsCompanion + 125;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 66 / 0;
        }
    }

    public final XPDynamicLineChartEmpty.InvestClickListener getInvestClickListener() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        XPDynamicLineChartEmpty.InvestClickListener investClickListener = this.investClickListener;
        int i5 = i3 + 39;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return investClickListener;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Context context = this.context;
        int i5 = i3 + 63;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return context;
    }
}
