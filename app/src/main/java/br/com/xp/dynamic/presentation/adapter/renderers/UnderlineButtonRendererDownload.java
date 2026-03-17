package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicUnderButtonLight;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonRendererDownload;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/BaseUnderlineButtonViewHolder;", "Landroid/content/Context;", "context", "Lbr/com/xp/dynamic/domain/DynamicComponent;", "dynamicComponent", "Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/content/Context;Lbr/com/xp/dynamic/domain/DynamicComponent;Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonClickListener;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/BaseUnderlineButtonViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/BaseUnderlineButtonViewHolder;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonClickListener;", "getListener", "()Lbr/com/xp/dynamic/presentation/adapter/renderers/UnderlineButtonClickListener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UnderlineButtonRendererDownload extends ViewRenderer<BaseUnderlineButtonViewHolder> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Context context;
    private final UnderlineButtonClickListener listener;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (BaseUnderlineButtonViewHolder) viewHolder, z, i);
        if (i4 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BaseUnderlineButtonViewHolder baseUnderlineButtonViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return baseUnderlineButtonViewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnderlineButtonRendererDownload(Context context, DynamicComponent dynamicComponent, UnderlineButtonClickListener underlineButtonClickListener) {
        super(dynamicComponent.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(dynamicComponent, "");
        Intrinsics.checkNotNullParameter(underlineButtonClickListener, "");
        this.context = context;
        this.listener = underlineButtonClickListener;
    }

    public final void bindView(final SimpleVO model, BaseUnderlineButtonViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        holder.getUnderButtonLight().setSimpleVO(model);
        holder.getUnderButtonLight().setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.dynamic.presentation.adapter.renderers.UnderlineButtonRendererDownload$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 95;
                ColorUtilsCompanion = i3 % 128;
                Object obj = null;
                if (i3 % 2 != 0) {
                    UnderlineButtonRendererDownload.$r8$lambda$v_OaCQiWnPiUJmkV9JrCfRwzBKI(this.f$0, model, view);
                    obj.hashCode();
                    throw null;
                }
                UnderlineButtonRendererDownload.$r8$lambda$v_OaCQiWnPiUJmkV9JrCfRwzBKI(this.f$0, model, view);
                int i4 = IsEnabledMessageCompanion + 35;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void bindView$lambda$0(UnderlineButtonRendererDownload underlineButtonRendererDownload, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(underlineButtonRendererDownload, "");
        Intrinsics.checkNotNullParameter(simpleVO, "");
        underlineButtonRendererDownload.listener.onUnderlineButtonClickListener(simpleVO);
        int i4 = ColorUtilsCompanion + 95;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final BaseUnderlineButtonViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        BaseUnderlineButtonViewHolder baseUnderlineButtonViewHolder = new BaseUnderlineButtonViewHolder(new XPDynamicUnderButtonLight(this.context, null));
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return baseUnderlineButtonViewHolder;
    }

    public final UnderlineButtonClickListener getListener() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        UnderlineButtonClickListener underlineButtonClickListener = this.listener;
        int i5 = i3 + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return underlineButtonClickListener;
    }

    public final Context getContext() {
        Context context;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            context = this.context;
            int i4 = 59 / 0;
        } else {
            context = this.context;
        }
        int i5 = i2 + 27;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return context;
        }
        throw null;
    }

    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-BaseUnderlineButtonViewHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m197x778416d3(UnderlineButtonRendererDownload underlineButtonRendererDownload, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            bindView$lambda$0(underlineButtonRendererDownload, simpleVO, view);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 7;
            ColorUtils = i4 % 128;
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

    public static /* synthetic */ void $r8$lambda$v_OaCQiWnPiUJmkV9JrCfRwzBKI(UnderlineButtonRendererDownload underlineButtonRendererDownload, SimpleVO simpleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        m197x778416d3(underlineButtonRendererDownload, simpleVO, view);
        int i4 = ColorUtils + 125;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
