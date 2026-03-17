package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicLineChartError;
import br.com.xp.dynamic.data.model.LineChartErrorVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/LineChartErrorViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/LineChartErrorViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/component/XPDynamicLineChartError$RefreshClickListener;", "refreshClickListener", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/component/XPDynamicLineChartError$RefreshClickListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/LineChartErrorViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/LineChartErrorViewHolder;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/component/XPDynamicLineChartError$RefreshClickListener;", "getRefreshClickListener", "()Lbr/com/xp/dynamic/component/XPDynamicLineChartError$RefreshClickListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LineChartErrorViewRenderer extends ViewRenderer<LineChartErrorViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Context context;
    private final XPDynamicLineChartError.RefreshClickListener refreshClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LineChartErrorViewRenderer(Context context, DynamicComponent dynamicComponent, XPDynamicLineChartError.RefreshClickListener refreshClickListener) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        Intrinsics.checkNotNullParameter(refreshClickListener, "");
        this.context = context;
        this.refreshClickListener = refreshClickListener;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (LineChartErrorViewHolder) viewHolder, z, i);
        if (i4 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LineChartErrorViewHolder lineChartErrorViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = IsEnabledMessageCompanion + 111;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return lineChartErrorViewHolderCreateViewHolder;
        }
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final LineChartErrorViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        LineChartErrorViewHolder lineChartErrorViewHolder = new LineChartErrorViewHolder(new XPDynamicLineChartError(this.context, null));
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return lineChartErrorViewHolder;
    }

    public final void bindView(SimpleVO model, LineChartErrorViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        XPDynamicLineChartError item = holder.getItem();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) LineChartErrorVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.LineChartErrorVO");
        }
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        item.setLineChartErrorVO((LineChartErrorVO) objConvertValue);
        holder.getItem().setListener(this.refreshClickListener);
        int i4 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final XPDynamicLineChartError.RefreshClickListener getRefreshClickListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        XPDynamicLineChartError.RefreshClickListener refreshClickListener = this.refreshClickListener;
        int i4 = i2 + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return refreshClickListener;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Context context = this.context;
        if (i3 == 0) {
            int i4 = 43 / 0;
        }
        return context;
    }
}
