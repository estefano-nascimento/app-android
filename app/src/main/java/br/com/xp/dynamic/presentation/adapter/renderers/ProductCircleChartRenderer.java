package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.data.model.ProductCircleChartVO;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ItemCircleChartProductBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR(\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductCircleChartRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductCircleChartHolder;", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lkotlin/Function1;", "Lbr/com/xp/dynamic/data/model/ProductCircleChartVO;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lbr/com/xp/dynamic/domain/DynamicComponent;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductCircleChartHolder;", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductCircleChartHolder;ZI)V", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "getDynamicComponent", "()Lbr/com/xp/dynamic/domain/DynamicComponent;", "Lkotlin/jvm/functions/Function1;", "getListener", "()Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class ProductCircleChartRenderer extends ViewRenderer<ProductCircleChartHolder> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final DynamicComponent dynamicComponent;
    private final Function1<ProductCircleChartVO, Unit> listener;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ProductCircleChartRenderer(DynamicComponent dynamicComponent, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = FlutterError + 47;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 != 0) {
                int i4 = 75 / 0;
            }
            int i5 = i3 + 71;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            function1 = null;
        }
        this(dynamicComponent, function1);
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 45;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (ProductCircleChartHolder) viewHolder, z, i);
        int i5 = FlutterError + 47;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ProductCircleChartHolder productCircleChartHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = ColorUtils + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 50 / 0;
        }
        return productCircleChartHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProductCircleChartRenderer(DynamicComponent dynamicComponent, Function1<? super ProductCircleChartVO, Unit> function1) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        this.dynamicComponent = dynamicComponent;
        this.listener = function1;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public ProductCircleChartHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ItemCircleChartProductBinding itemCircleChartProductBindingColorUtils = ItemCircleChartProductBinding.ColorUtils(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(itemCircleChartProductBindingColorUtils, "");
        ProductCircleChartHolder productCircleChartHolder = new ProductCircleChartHolder(itemCircleChartProductBindingColorUtils);
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return productCircleChartHolder;
        }
        throw null;
    }

    private static final void bindView$lambda$0(ProductCircleChartRenderer productCircleChartRenderer, ProductCircleChartVO productCircleChartVO, View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(productCircleChartRenderer, "");
        Intrinsics.checkNotNullParameter(productCircleChartVO, "");
        Function1<ProductCircleChartVO, Unit> function1 = productCircleChartRenderer.listener;
        if (function1 != null) {
            int i2 = FlutterError + 45;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            function1.invoke(productCircleChartVO);
        }
        int i4 = ColorUtils + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public void bindView(SimpleVO model, ProductCircleChartHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) ProductCircleChartVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.ProductCircleChartVO");
        }
        final ProductCircleChartVO productCircleChartVO = (ProductCircleChartVO) objConvertValue;
        holder.getBinding().FlutterError.setProgress(100.0f);
        holder.getBinding().FlutterError.setProgressText(productCircleChartVO.getPrefix());
        holder.getBinding().IsEnabledMessageCompanion.setText(productCircleChartVO.getTitle());
        holder.getBinding().IsEnabledMessage.setText(productCircleChartVO.getValue());
        holder.getBinding().FlutterError.setColor(R.color.ToggleMessageCompanion);
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.ProductCircleChartRenderer$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                ProductCircleChartRenderer productCircleChartRenderer = this.f$0;
                if (i4 != 0) {
                    ProductCircleChartRenderer.m184$r8$lambda$ukd_tsP9DVZflWwJotMgQTvcss(productCircleChartRenderer, productCircleChartVO, view);
                } else {
                    ProductCircleChartRenderer.m184$r8$lambda$ukd_tsP9DVZflWwJotMgQTvcss(productCircleChartRenderer, productCircleChartVO, view);
                    int i5 = 71 / 0;
                }
            }
        });
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public final Function1<ProductCircleChartVO, Unit> getListener() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 101;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Function1<ProductCircleChartVO, Unit> function1 = this.listener;
        int i5 = i2 + 41;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return function1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final DynamicComponent getDynamicComponent() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 81;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        DynamicComponent dynamicComponent = this.dynamicComponent;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return dynamicComponent;
        }
        throw null;
    }

    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-ProductCircleChartHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m185x4710db6e(ProductCircleChartRenderer productCircleChartRenderer, ProductCircleChartVO productCircleChartVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                bindView$lambda$0(productCircleChartRenderer, productCircleChartVO, view);
                Callback.onClick_exit();
                int i4 = 13 / 0;
            } else {
                bindView$lambda$0(productCircleChartRenderer, productCircleChartVO, view);
                Callback.onClick_exit();
            }
            int i5 = ColorUtils + 23;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$ukd_tsP9DVZflWwJ-otMgQTvcss, reason: not valid java name */
    public static /* synthetic */ void m184$r8$lambda$ukd_tsP9DVZflWwJotMgQTvcss(ProductCircleChartRenderer productCircleChartRenderer, ProductCircleChartVO productCircleChartVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        m185x4710db6e(productCircleChartRenderer, productCircleChartVO, view);
        if (i3 != 0) {
            throw null;
        }
    }
}
