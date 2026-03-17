package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.databinding.ViewDynamicDoubleRightItemBinding;
import br.com.xp.dynamic.domain.DynamicComponent;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/DoubleRightRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/DoubleRightItemHolder;", "Landroid/content/Context;", "context", "Lkotlin/Function0;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/DoubleRightItemHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/DoubleRightItemHolder;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lkotlin/jvm/functions/Function0;", "getListener", "()Lkotlin/jvm/functions/Function0;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DoubleRightRenderer extends ViewRenderer<DoubleRightItemHolder> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Context context;
    private final Function0<Unit> listener;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 31;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (DoubleRightItemHolder) viewHolder, z, i);
        if (i4 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        DoubleRightItemHolder doubleRightItemHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = ColorUtils + 117;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return doubleRightItemHolderCreateViewHolder;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleRightRenderer(Context context, Function0<Unit> function0) {
        super(DynamicComponent.DOUBLERIGHTITEM.getType());
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(function0, "");
        this.context = context;
        this.listener = function0;
    }

    private static final void bindView$lambda$0(DoubleRightItemHolder doubleRightItemHolder, DoubleRightRenderer doubleRightRenderer, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(doubleRightItemHolder, "");
        Intrinsics.checkNotNullParameter(doubleRightRenderer, "");
        doubleRightItemHolder.getBinding().ColorUtils.setVisibility(8);
        doubleRightRenderer.listener.invoke();
        int i4 = IsEnabledMessageCompanion + 125;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final DoubleRightItemHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ViewDynamicDoubleRightItemBinding viewDynamicDoubleRightItemBindingColorUtils = ViewDynamicDoubleRightItemBinding.ColorUtils(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(viewDynamicDoubleRightItemBindingColorUtils, "");
        DoubleRightItemHolder doubleRightItemHolder = new DoubleRightItemHolder(viewDynamicDoubleRightItemBindingColorUtils);
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return doubleRightItemHolder;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void bindView(br.com.xp.dynamic.data.model.SimpleVO r7, final br.com.xp.dynamic.presentation.adapter.renderers.DoubleRightItemHolder r8, boolean r9, int r10) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.presentation.adapter.renderers.DoubleRightRenderer.bindView(br.com.xp.dynamic.data.model.SimpleVO, br.com.xp.dynamic.presentation.adapter.renderers.DoubleRightItemHolder, boolean, int):void");
    }

    public final Function0<Unit> getListener() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Function0<Unit> function0 = this.listener;
        if (i3 == 0) {
            int i4 = 16 / 0;
        }
        return function0;
    }

    public final Context getContext() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 51;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Context context = this.context;
        int i5 = i2 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return context;
    }

    /* JADX INFO: renamed from: instrumented$0$bindView$-Lbr-com-xp-dynamic-data-model-SimpleVO-Lbr-com-xp-dynamic-presentation-adapter-renderers-DoubleRightItemHolder-ZI-V, reason: not valid java name */
    private static /* synthetic */ void m172xfad97327(DoubleRightItemHolder doubleRightItemHolder, DoubleRightRenderer doubleRightRenderer, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                bindView$lambda$0(doubleRightItemHolder, doubleRightRenderer, view);
            } else {
                bindView$lambda$0(doubleRightItemHolder, doubleRightRenderer, view);
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void $r8$lambda$hVNGrwN8LBj1D8uzFKCXTrU1iN8(DoubleRightItemHolder doubleRightItemHolder, DoubleRightRenderer doubleRightRenderer, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        m172xfad97327(doubleRightItemHolder, doubleRightRenderer, view);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
