package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import br.com.xp.dynamic.data.model.CircleChartVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ItemCircleChartBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/BasePortfolioCircleChartRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartListener;", "clickListener", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartListener;)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartHolder;", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartHolder;ZI)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "getDynamicComponent", "()Lbr/com/xp/dynamic/domain/DynamicComponent;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartListener;", "getClickListener$dynamic_ricoRelease", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/PortfolioCircleChartListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BasePortfolioCircleChartRenderer extends ViewRenderer<PortfolioCircleChartHolder> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final PortfolioCircleChartListener clickListener;
    private final Context context;
    private final DynamicComponent dynamicComponent;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BasePortfolioCircleChartRenderer(Context context, DynamicComponent dynamicComponent, PortfolioCircleChartListener portfolioCircleChartListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = FlutterError + 73;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 17;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            portfolioCircleChartListener = null;
        }
        this(context, dynamicComponent, portfolioCircleChartListener);
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (PortfolioCircleChartHolder) viewHolder, z, i);
        int i5 = FlutterError + 33;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        PortfolioCircleChartHolder portfolioCircleChartHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 != 0) {
            throw null;
        }
        int i4 = FlutterError + 15;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return portfolioCircleChartHolderCreateViewHolder;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePortfolioCircleChartRenderer(Context context, DynamicComponent dynamicComponent, PortfolioCircleChartListener portfolioCircleChartListener) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        this.context = context;
        this.dynamicComponent = dynamicComponent;
        this.clickListener = portfolioCircleChartListener;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public PortfolioCircleChartHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ItemCircleChartBinding itemCircleChartBindingIsEnabledMessageCompanion = ItemCircleChartBinding.IsEnabledMessageCompanion(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(itemCircleChartBindingIsEnabledMessageCompanion, "");
        PortfolioCircleChartHolder portfolioCircleChartHolder = new PortfolioCircleChartHolder(itemCircleChartBindingIsEnabledMessageCompanion);
        int i2 = FlutterError + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return portfolioCircleChartHolder;
    }

    public void bindView(SimpleVO model, PortfolioCircleChartHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) CircleChartVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.CircleChartVO");
        }
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CircleChartVO circleChartVO = (CircleChartVO) objConvertValue;
        ViewBinding binding = holder.getBinding();
        Intrinsics.checkNotNull(binding, "");
        ((ItemCircleChartBinding) holder.getBinding()).ColorUtils.setProgress(circleChartVO.getPercentage());
        ((ItemCircleChartBinding) holder.getBinding()).WakelockPlusApi.setText(circleChartVO.getTitle());
        ((ItemCircleChartBinding) holder.getBinding()).ColorUtilsCompanion.setText(circleChartVO.getValue());
        BasePortfolioCircleChartRenderer basePortfolioCircleChartRenderer = this;
        if (!isHidden) {
            basePortfolioCircleChartRenderer.show();
            return;
        }
        basePortfolioCircleChartRenderer.hide();
        int i4 = ColorUtils + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final DynamicComponent getDynamicComponent() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 111;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        DynamicComponent dynamicComponent = this.dynamicComponent;
        int i5 = i2 + 67;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return dynamicComponent;
    }

    public final Context getContext() {
        Context context;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            context = this.context;
            int i4 = 35 / 0;
        } else {
            context = this.context;
        }
        int i5 = i2 + 93;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return context;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PortfolioCircleChartListener getClickListener$dynamic_ricoRelease() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        PortfolioCircleChartListener portfolioCircleChartListener = this.clickListener;
        int i5 = i2 + 23;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return portfolioCircleChartListener;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
