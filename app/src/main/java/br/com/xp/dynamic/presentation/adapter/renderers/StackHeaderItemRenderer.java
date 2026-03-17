package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.data.model.StackHeaderItemVO;
import br.com.xp.dynamic.databinding.ViewDynamicStackHeaderItemBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/StackHeaderItemRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/StackHeaderItemHolder;", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lkotlin/Function0;", "", "onCloseClick", "<init>", "(Lbr/com/xp/dynamic/domain/DynamicComponent;Lkotlin/jvm/functions/Function0;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/StackHeaderItemHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/StackHeaderItemHolder;", "Lkotlin/jvm/functions/Function0;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StackHeaderItemRenderer extends ViewRenderer<StackHeaderItemHolder> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Function0<Unit> onCloseClick;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (StackHeaderItemHolder) viewHolder, z, i);
        int i5 = IsEnabledMessage + 55;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StackHeaderItemHolder stackHeaderItemHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = FlutterError + 77;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return stackHeaderItemHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackHeaderItemRenderer(DynamicComponent dynamicComponent, Function0<Unit> function0) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        Intrinsics.checkNotNullParameter(function0, "");
        this.onCloseClick = function0;
    }

    private static final void bindView$lambda$0(StackHeaderItemRenderer stackHeaderItemRenderer, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stackHeaderItemRenderer, "");
        stackHeaderItemRenderer.onCloseClick.invoke();
        int i4 = IsEnabledMessage + 73;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final StackHeaderItemHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ViewDynamicStackHeaderItemBinding viewDynamicStackHeaderItemBindingIsEnabledMessage = ViewDynamicStackHeaderItemBinding.IsEnabledMessage(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(viewDynamicStackHeaderItemBindingIsEnabledMessage, "");
        StackHeaderItemHolder stackHeaderItemHolder = new StackHeaderItemHolder(viewDynamicStackHeaderItemBindingIsEnabledMessage);
        int i2 = IsEnabledMessage + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return stackHeaderItemHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void bindView(SimpleVO model, StackHeaderItemHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) StackHeaderItemVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.StackHeaderItemVO");
        }
        StackHeaderItemVO stackHeaderItemVO = (StackHeaderItemVO) objConvertValue;
        holder.getBinding().ColorUtils().setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        holder.getBinding().ColorUtils.setText(stackHeaderItemVO.getTitle());
        holder.getBinding().IsEnabledMessageCompanion.setText(stackHeaderItemVO.getValue());
        if (stackHeaderItemVO.getAction() != null) {
            int i2 = FlutterError + 3;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                ImageView imageView = holder.getBinding().ColorUtilsCompanion;
                Intrinsics.checkNotNullExpressionValue(imageView, "");
                KotlinExtensionsKt.ToggleMessageCompanion(imageView);
                int i3 = 38 / 0;
            } else {
                ImageView imageView2 = holder.getBinding().ColorUtilsCompanion;
                Intrinsics.checkNotNullExpressionValue(imageView2, "");
                KotlinExtensionsKt.ToggleMessageCompanion(imageView2);
            }
        } else {
            ImageView imageView3 = holder.getBinding().ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(imageView3, "");
            KotlinExtensionsKt.ColorUtils(imageView3);
            int i4 = IsEnabledMessage + 97;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        holder.getBinding().ColorUtils().setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.StackHeaderItemRenderer$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = ColorUtilsCompanion + 89;
                ColorUtils = i7 % 128;
                if (i7 % 2 == 0) {
                    StackHeaderItemRenderer.$r8$lambda$421wcdevx4WwDjNw4WZHJvVlwxQ(this.f$0, view);
                    int i8 = 55 / 0;
                } else {
                    StackHeaderItemRenderer.$r8$lambda$421wcdevx4WwDjNw4WZHJvVlwxQ(this.f$0, view);
                }
                int i9 = ColorUtils + 99;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    throw null;
                }
            }
        });
    }

    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-StackHeaderItemHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m196x1298977d(StackHeaderItemRenderer stackHeaderItemRenderer, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            bindView$lambda$0(stackHeaderItemRenderer, view);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 27;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void $r8$lambda$421wcdevx4WwDjNw4WZHJvVlwxQ(StackHeaderItemRenderer stackHeaderItemRenderer, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        m196x1298977d(stackHeaderItemRenderer, view);
        int i4 = IsEnabledMessage + 97;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }
}
