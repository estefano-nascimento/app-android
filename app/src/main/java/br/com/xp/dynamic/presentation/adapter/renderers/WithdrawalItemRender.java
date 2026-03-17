package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.data.model.WithdrawalItemVO;
import br.com.xp.dynamic.databinding.WithdrawalItemBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/WithdrawalItemRender;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/WithdrawalItemHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/presentation/adapter/renderers/WithdrawalCancelButtonListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/presentation/adapter/renderers/WithdrawalCancelButtonListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/WithdrawalItemHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/WithdrawalItemHolder;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/WithdrawalCancelButtonListener;", "getListener", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/WithdrawalCancelButtonListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WithdrawalItemRender extends ViewRenderer<WithdrawalItemHolder> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Context context;
    private final WithdrawalCancelButtonListener listener;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (WithdrawalItemHolder) viewHolder, z, i);
        int i5 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WithdrawalItemHolder withdrawalItemHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 != 0) {
            return withdrawalItemHolderCreateViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WithdrawalItemRender(Context context, WithdrawalCancelButtonListener withdrawalCancelButtonListener) {
        super(DynamicComponent.WITHDRAWALITEM.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(withdrawalCancelButtonListener, "");
        this.context = context;
        this.listener = withdrawalCancelButtonListener;
    }

    private static final void bindView$lambda$0(WithdrawalItemRender withdrawalItemRender, WithdrawalItemVO withdrawalItemVO, WithdrawalItemHolder withdrawalItemHolder, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(withdrawalItemRender, "");
        Intrinsics.checkNotNullParameter(withdrawalItemVO, "");
        Intrinsics.checkNotNullParameter(withdrawalItemHolder, "");
        withdrawalItemRender.listener.onCancelButtonClicked(withdrawalItemVO, withdrawalItemHolder.getAdapterPosition());
        withdrawalItemHolder.getBinding().IsEnabledMessage.setButtonState(2);
        int i4 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 39 / 0;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final WithdrawalItemHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        WithdrawalItemBinding withdrawalItemBindingIsEnabledMessage = WithdrawalItemBinding.IsEnabledMessage(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(withdrawalItemBindingIsEnabledMessage, "");
        WithdrawalItemHolder withdrawalItemHolder = new WithdrawalItemHolder(withdrawalItemBindingIsEnabledMessage);
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return withdrawalItemHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void bindView(SimpleVO model, final WithdrawalItemHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        Object objConvertValue = new ObjectMapper().convertValue(model.getValue(), (Class<Object>) WithdrawalItemVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xp.dynamic.data.model.WithdrawalItemVO");
        }
        final WithdrawalItemVO withdrawalItemVO = (WithdrawalItemVO) objConvertValue;
        holder.getBinding().ToggleMessageCompanion.setText(KotlinExtensionsKt.ColorUtils(withdrawalItemVO.getRequestDate()));
        holder.getBinding().ArtificialStackFrames.setText(KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(withdrawalItemVO.getAmount())));
        holder.getBinding().ToggleMessage.setText(withdrawalItemVO.getBankName());
        TextView textView = holder.getBinding().Messages_gKt;
        long agencyCode = withdrawalItemVO.getAgencyCode();
        String str = (String) KotlinExtensionsKt.ColorUtilsCompanion(-1828871310, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), 1828871318, new Object[]{String.valueOf(withdrawalItemVO.getAccountCode())});
        StringBuilder sb = new StringBuilder();
        sb.append(agencyCode);
        sb.append(" / ");
        sb.append(str);
        textView.setText(sb.toString());
        holder.getBinding().WakelockPlusApiCompanion.setText(KotlinExtensionsKt.ColorUtils(withdrawalItemVO.getSchedulingDate()));
        if (withdrawalItemVO.isLoading()) {
            int i2 = ColorUtilsCompanion + 25;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            holder.getBinding().IsEnabledMessage.setButtonState(2);
            int i4 = IsEnabledMessageCompanion + 69;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            holder.getBinding().IsEnabledMessage.setButtonState(1);
        }
        holder.getBinding().IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.WithdrawalItemRender$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 57;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                WithdrawalItemRender withdrawalItemRender = this.f$0;
                if (i8 == 0) {
                    WithdrawalItemRender.m201$r8$lambda$UIOJLsmE2ZISqnoU6cuyiEpQ2Q(withdrawalItemRender, withdrawalItemVO, holder, view);
                    return;
                }
                WithdrawalItemRender.m201$r8$lambda$UIOJLsmE2ZISqnoU6cuyiEpQ2Q(withdrawalItemRender, withdrawalItemVO, holder, view);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    public final WithdrawalCancelButtonListener getListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        WithdrawalCancelButtonListener withdrawalCancelButtonListener = this.listener;
        int i4 = i3 + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return withdrawalCancelButtonListener;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Context context = this.context;
        int i5 = i3 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return context;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-WithdrawalItemHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m202x27d2bce5(WithdrawalItemRender withdrawalItemRender, WithdrawalItemVO withdrawalItemVO, WithdrawalItemHolder withdrawalItemHolder, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            bindView$lambda$0(withdrawalItemRender, withdrawalItemVO, withdrawalItemHolder, view);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 23;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$-UIOJLsmE2ZISqnoU6cuyiEpQ2Q, reason: not valid java name */
    public static /* synthetic */ void m201$r8$lambda$UIOJLsmE2ZISqnoU6cuyiEpQ2Q(WithdrawalItemRender withdrawalItemRender, WithdrawalItemVO withdrawalItemVO, WithdrawalItemHolder withdrawalItemHolder, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        m202x27d2bce5(withdrawalItemRender, withdrawalItemVO, withdrawalItemHolder, view);
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
