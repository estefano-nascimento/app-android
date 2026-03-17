package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicWealthBarChartView;
import br.com.xp.dynamic.data.model.OptionFilterVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.data.model.WealthBarChartVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010%"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/WealthBarChartViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/WealthBarChartViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/component/XPDynamicWealthBarChartView$ChartActionListener;", "scrubListener", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ContentUpdatedListener;", "contentUpdatedListener", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/component/XPDynamicWealthBarChartView$ChartActionListener;Lbr/com/xp/dynamic/presentation/adapter/renderers/ContentUpdatedListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/WealthBarChartViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/WealthBarChartViewHolder;", "Lbr/com/xp/dynamic/data/model/OptionFilterVO;", "optionFilterVO", "updateContent", "(Lbr/com/xp/dynamic/data/model/OptionFilterVO;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/component/XPDynamicWealthBarChartView$ChartActionListener;", "getScrubListener", "()Lbr/com/xp/dynamic/component/XPDynamicWealthBarChartView$ChartActionListener;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ContentUpdatedListener;", "getContentUpdatedListener", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/ContentUpdatedListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WealthBarChartViewRenderer extends ViewRenderer<WealthBarChartViewHolder> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final ContentUpdatedListener contentUpdatedListener;
    private final Context context;
    private final XPDynamicWealthBarChartView.ChartActionListener scrubListener;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WealthBarChartViewRenderer(Context context, XPDynamicWealthBarChartView.ChartActionListener chartActionListener, ContentUpdatedListener contentUpdatedListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = ColorUtilsCompanion + 115;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            Object obj = null;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = i3 + 53;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            contentUpdatedListener = null;
        }
        this(context, chartActionListener, contentUpdatedListener);
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (WealthBarChartViewHolder) viewHolder, z, i);
        int i5 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WealthBarChartViewHolder wealthBarChartViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = IsEnabledMessageCompanion + 65;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return wealthBarChartViewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WealthBarChartViewRenderer(Context context, XPDynamicWealthBarChartView.ChartActionListener chartActionListener, ContentUpdatedListener contentUpdatedListener) {
        super(DynamicComponent.WEALTHBARCHART.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(chartActionListener, "");
        this.context = context;
        this.scrubListener = chartActionListener;
        this.contentUpdatedListener = contentUpdatedListener;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final WealthBarChartViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Object obj = null;
        WealthBarChartViewHolder wealthBarChartViewHolder = new WealthBarChartViewHolder(new XPDynamicWealthBarChartView(this.context, null));
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return wealthBarChartViewHolder;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final void updateContent(OptionFilterVO optionFilterVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(optionFilterVO, "");
        ContentUpdatedListener contentUpdatedListener = this.contentUpdatedListener;
        if (contentUpdatedListener != null) {
            int i4 = ColorUtilsCompanion + 107;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            contentUpdatedListener.onContentUpdated(optionFilterVO);
        }
    }

    public final void bindView(SimpleVO model, WealthBarChartViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        holder.getItem().setScrubListener(this.scrubListener);
        XPDynamicWealthBarChartView item = holder.getItem();
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) WealthBarChartVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.WealthBarChartVO");
        }
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        item.setChartData((WealthBarChartVO) objConvertValue);
        int i4 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final XPDynamicWealthBarChartView.ChartActionListener getScrubListener() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.scrubListener;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Context context = this.context;
        if (i3 == 0) {
            int i4 = 93 / 0;
        }
        return context;
    }

    public final ContentUpdatedListener getContentUpdatedListener() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.contentUpdatedListener;
        }
        throw null;
    }
}
