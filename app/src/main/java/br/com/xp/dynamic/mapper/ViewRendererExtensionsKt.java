package br.com.xp.dynamic.mapper;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a.\u0010\u0006\u001a\u00020\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0086\b¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "T", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "", "isHidden", "", "show", "(Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;Z)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ViewRendererExtensionsKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public static final /* synthetic */ <T extends RecyclerView.ViewHolder> void show(ViewRenderer<T> viewRenderer, boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(viewRenderer, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(viewRenderer, "");
        if (z) {
            viewRenderer.hide();
            return;
        }
        viewRenderer.show();
        int i3 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }
}
