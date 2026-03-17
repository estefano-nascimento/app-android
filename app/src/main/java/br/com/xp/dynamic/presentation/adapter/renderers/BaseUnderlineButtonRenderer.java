package br.com.xp.dynamic.presentation.adapter.renderers;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/BaseUnderlineButtonRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/BaseUnderlineButtonViewHolder;", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonClickListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/BaseUnderlineButtonViewHolder;ZI)V", "Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonClickListener;", "getListener", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonClickListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseUnderlineButtonRenderer extends ViewRenderer<BaseUnderlineButtonViewHolder> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final UnderlineButtonClickListener listener;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (BaseUnderlineButtonViewHolder) viewHolder, z, i);
        if (i4 == 0) {
            throw null;
        }
        int i5 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseUnderlineButtonRenderer(DynamicComponent dynamicComponent, UnderlineButtonClickListener underlineButtonClickListener) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        Intrinsics.checkNotNullParameter(underlineButtonClickListener, "");
        this.listener = underlineButtonClickListener;
    }

    private static final void bindView$lambda$0(BaseUnderlineButtonRenderer baseUnderlineButtonRenderer, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(baseUnderlineButtonRenderer, "");
            Intrinsics.checkNotNullParameter(simpleVO, "");
            baseUnderlineButtonRenderer.listener.onUnderlineButtonClickListener(simpleVO);
        } else {
            Intrinsics.checkNotNullParameter(baseUnderlineButtonRenderer, "");
            Intrinsics.checkNotNullParameter(simpleVO, "");
            baseUnderlineButtonRenderer.listener.onUnderlineButtonClickListener(simpleVO);
            int i3 = 73 / 0;
        }
    }

    public void bindView(final SimpleVO model, BaseUnderlineButtonViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        holder.getUnderButtonLight().setSimpleVO(model);
        holder.getUnderButtonLight().setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.BaseUnderlineButtonRenderer$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 47;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                BaseUnderlineButtonRenderer baseUnderlineButtonRenderer = this.f$0;
                if (i4 == 0) {
                    BaseUnderlineButtonRenderer.$r8$lambda$5iydWP3u3OiadXY9qD6Kfyvxe0o(baseUnderlineButtonRenderer, model, view);
                } else {
                    BaseUnderlineButtonRenderer.$r8$lambda$5iydWP3u3OiadXY9qD6Kfyvxe0o(baseUnderlineButtonRenderer, model, view);
                    int i5 = 86 / 0;
                }
            }
        });
        BaseUnderlineButtonRenderer baseUnderlineButtonRenderer = this;
        if (!isHidden) {
            baseUnderlineButtonRenderer.show();
            return;
        }
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            baseUnderlineButtonRenderer.hide();
        } else {
            baseUnderlineButtonRenderer.hide();
            int i3 = 17 / 0;
        }
    }

    public final UnderlineButtonClickListener getListener() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        UnderlineButtonClickListener underlineButtonClickListener = this.listener;
        int i4 = i2 + 91;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return underlineButtonClickListener;
        }
        throw null;
    }

    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-BaseUnderlineButtonViewHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m168x778416d3(BaseUnderlineButtonRenderer baseUnderlineButtonRenderer, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                bindView$lambda$0(baseUnderlineButtonRenderer, simpleVO, view);
                Callback.onClick_exit();
                int i4 = 15 / 0;
            } else {
                bindView$lambda$0(baseUnderlineButtonRenderer, simpleVO, view);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void $r8$lambda$5iydWP3u3OiadXY9qD6Kfyvxe0o(BaseUnderlineButtonRenderer baseUnderlineButtonRenderer, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        m168x778416d3(baseUnderlineButtonRenderer, simpleVO, view);
        if (i3 == 0) {
            throw null;
        }
    }
}
