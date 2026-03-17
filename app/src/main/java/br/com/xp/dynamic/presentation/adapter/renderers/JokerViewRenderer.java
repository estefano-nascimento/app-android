package br.com.xp.dynamic.presentation.adapter.renderers;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.DynamicComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/JokerViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/JokerViewHolder;", "<init>", "()V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/JokerViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/JokerViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class JokerViewRenderer extends ViewRenderer<JokerViewHolder> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public JokerViewRenderer() {
        super(DynamicComponent.PLACEHOLDER.getType());
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (JokerViewHolder) viewHolder, z, i);
        if (i4 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        JokerViewHolder jokerViewHolderCreateViewHolder = createViewHolder(viewGroup);
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return jokerViewHolderCreateViewHolder;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final JokerViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        JokerViewHolder jokerViewHolder = new JokerViewHolder(new View(parent.getContext()));
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return jokerViewHolder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void bindView(SimpleVO model, JokerViewHolder holder, boolean isHidden, int position) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(model, "");
        Intrinsics.checkNotNullParameter(holder, "");
        int i4 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
