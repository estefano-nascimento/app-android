package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.data.model.StackDoubleItemVO;
import br.com.xp.dynamic.databinding.ViewDynamicStackDoubleItemBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001a"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/StackDoubleItemRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/StackDoubleItemHolder;", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "onCloseClick", "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/StackDoubleItemHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/StackDoubleItemHolder;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lkotlin/jvm/functions/Function0;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StackDoubleItemRenderer extends ViewRenderer<StackDoubleItemHolder> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Context context;
    private final Function0<Unit> onCloseClick;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 121;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (StackDoubleItemHolder) viewHolder, z, i);
        if (i4 == 0) {
            throw null;
        }
        int i5 = FlutterError + 11;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 79 / 0;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StackDoubleItemHolder stackDoubleItemHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 != 0) {
            int i4 = 14 / 0;
        }
        int i5 = FlutterError + 31;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 36 / 0;
        }
        return stackDoubleItemHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackDoubleItemRenderer(Context context, Function0<Unit> function0) {
        super(DynamicComponent.STACKDOUBLEITEM.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(function0, "");
        this.context = context;
        this.onCloseClick = function0;
    }

    private static final void bindView$lambda$0(StackDoubleItemRenderer stackDoubleItemRenderer, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stackDoubleItemRenderer, "");
        stackDoubleItemRenderer.onCloseClick.invoke();
        int i4 = IsEnabledMessageCompanion + 25;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final StackDoubleItemHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ViewDynamicStackDoubleItemBinding viewDynamicStackDoubleItemBindingIsEnabledMessageCompanion = ViewDynamicStackDoubleItemBinding.IsEnabledMessageCompanion(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(viewDynamicStackDoubleItemBindingIsEnabledMessageCompanion, "");
        StackDoubleItemHolder stackDoubleItemHolder = new StackDoubleItemHolder(viewDynamicStackDoubleItemBindingIsEnabledMessageCompanion);
        int i2 = FlutterError + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 39 / 0;
        }
        return stackDoubleItemHolder;
    }

    public final void bindView(SimpleVO model, StackDoubleItemHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) StackDoubleItemVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.StackDoubleItemVO");
        }
        StackDoubleItemVO stackDoubleItemVO = (StackDoubleItemVO) objConvertValue;
        holder.getBinding().ColorUtils.setText(stackDoubleItemVO.getLeftTitle());
        holder.getBinding().ColorUtilsCompanion.setText(stackDoubleItemVO.getLeftValue());
        holder.getBinding().FlutterError.setText(stackDoubleItemVO.getRightTitle());
        holder.getBinding().ToggleMessageCompanion.setText(stackDoubleItemVO.getRightValue());
        if (stackDoubleItemVO.getAction() != null) {
            int i2 = FlutterError + 89;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            holder.getBinding().IsEnabledMessageCompanion.setAlpha(1.0f);
            holder.getBinding().WakelockPlusApi.setAlpha(1.0f);
        } else {
            holder.getBinding().IsEnabledMessageCompanion.setAlpha(0.0f);
            holder.getBinding().WakelockPlusApi.setAlpha(0.0f);
            int i4 = FlutterError + 101;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        holder.getBinding().IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.StackDoubleItemRenderer$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 41;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                StackDoubleItemRenderer.m194$r8$lambda$jKhY1bwRoV9aGPcImbYe7KaM4(this.f$0, view);
                int i9 = ColorUtils + 75;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    throw null;
                }
            }
        });
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.context;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-StackDoubleItemHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m195x34efcdb9(StackDoubleItemRenderer stackDoubleItemRenderer, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            bindView$lambda$0(stackDoubleItemRenderer, view);
            Callback.onClick_exit();
            int i4 = FlutterError + 11;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 30 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$-j-KhY1bwRoV9aGPcImbYe7KaM4, reason: not valid java name */
    public static /* synthetic */ void m194$r8$lambda$jKhY1bwRoV9aGPcImbYe7KaM4(StackDoubleItemRenderer stackDoubleItemRenderer, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        m195x34efcdb9(stackDoubleItemRenderer, view);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = FlutterError + 69;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }
}
