package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicSimplePieChartErrorBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b&\u0010'"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/SimplePieChartErrorViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/SimplePieChartErrorViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/SimplePieChartErrorViewHolder;", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/SimplePieChartErrorViewHolder;ZI)V", "getMinHeight", "()I", "hideLoading", "()V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/SimplePieChartErrorViewRenderer$RefreshClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lbr/com/xp/dynamic/presentation/adapter/renderers/SimplePieChartErrorViewRenderer$RefreshClickListener;", "getListener", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/SimplePieChartErrorViewRenderer$RefreshClickListener;", "setListener", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/SimplePieChartErrorViewRenderer$RefreshClickListener;)V", "Lbr/com/xp/dynamic/databinding/ViewDynamicSimplePieChartErrorBinding;", "binding", "Lbr/com/xp/dynamic/databinding/ViewDynamicSimplePieChartErrorBinding;", "RefreshClickListener"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimplePieChartErrorViewRenderer extends ViewRenderer<SimplePieChartErrorViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private ViewDynamicSimplePieChartErrorBinding binding;
    private final Context context;
    private RefreshClickListener listener;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/SimplePieChartErrorViewRenderer$RefreshClickListener;", "", "Landroid/view/View;", Promotion.ACTION_VIEW, "", "onRefreshClicked", "(Landroid/view/View;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface RefreshClickListener {
        void onRefreshClicked(View view);
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (SimplePieChartErrorViewHolder) viewHolder, z, i);
        int i5 = ColorUtilsCompanion + 59;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SimplePieChartErrorViewHolder simplePieChartErrorViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = ColorUtilsCompanion + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 23 / 0;
        }
        return simplePieChartErrorViewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimplePieChartErrorViewRenderer(Context context, DynamicComponent dynamicComponent) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        this.context = context;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final SimplePieChartErrorViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ViewDynamicSimplePieChartErrorBinding viewDynamicSimplePieChartErrorBindingIsEnabledMessage = ViewDynamicSimplePieChartErrorBinding.IsEnabledMessage(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(viewDynamicSimplePieChartErrorBindingIsEnabledMessage, "");
        SimplePieChartErrorViewHolder simplePieChartErrorViewHolder = new SimplePieChartErrorViewHolder(viewDynamicSimplePieChartErrorBindingIsEnabledMessage);
        int i2 = ColorUtilsCompanion + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return simplePieChartErrorViewHolder;
    }

    public final void bindView(SimpleVO model, SimplePieChartErrorViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        ViewDynamicSimplePieChartErrorBinding binding = holder.getBinding();
        binding.ColorUtilsCompanion.setDisplayedChild(1);
        RefreshClickListener refreshClickListener = this.listener;
        if (refreshClickListener != null) {
            int i2 = FlutterError + 25;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            ConstraintLayout constraintLayoutColorUtils = binding.ColorUtils();
            Intrinsics.checkNotNullExpressionValue(constraintLayoutColorUtils, "");
            if (i3 != 0) {
                refreshClickListener.onRefreshClicked(constraintLayoutColorUtils);
                int i4 = 90 / 0;
            } else {
                refreshClickListener.onRefreshClicked(constraintLayoutColorUtils);
            }
        }
        int i5 = ColorUtilsCompanion + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void hideLoading() {
        int i = 2 % 2;
        ViewDynamicSimplePieChartErrorBinding viewDynamicSimplePieChartErrorBinding = this.binding;
        if (viewDynamicSimplePieChartErrorBinding == null) {
            int i2 = ColorUtilsCompanion + 83;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ColorUtilsCompanion + 117;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            viewDynamicSimplePieChartErrorBinding = null;
        }
        viewDynamicSimplePieChartErrorBinding.ColorUtilsCompanion.setDisplayedChild(0);
        int i6 = FlutterError + 43;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 92 / 0;
        }
    }

    public final void setListener(RefreshClickListener refreshClickListener) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 55;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.listener = refreshClickListener;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 91;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final int getMinHeight() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        FlutterError = i2 % 128;
        return i2 % 2 == 0 ? 11914 : 236;
    }

    public final RefreshClickListener getListener() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 71;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        RefreshClickListener refreshClickListener = this.listener;
        int i5 = i2 + 73;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return refreshClickListener;
    }

    public final Context getContext() {
        Context context;
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            context = this.context;
            int i4 = 6 / 0;
        } else {
            context = this.context;
        }
        int i5 = i3 + 81;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 9 / 0;
        }
        return context;
    }
}
