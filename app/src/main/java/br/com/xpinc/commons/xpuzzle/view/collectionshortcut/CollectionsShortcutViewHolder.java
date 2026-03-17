package br.com.xpinc.commons.xpuzzle.view.collectionshortcut;

import androidx.recyclerview.widget.RecyclerView;
import com.xpinc.soma.shortcuts.lg.SomaShortcutLG;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/view/collectionshortcut/CollectionsShortcutViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/shortcuts/lg/SomaShortcutLG;", "p0", "<init>", "(Lcom/xpinc/soma/shortcuts/lg/SomaShortcutLG;)V", "ColorUtilsCompanion", "Lcom/xpinc/soma/shortcuts/lg/SomaShortcutLG;", "IsEnabledMessageCompanion", "()Lcom/xpinc/soma/shortcuts/lg/SomaShortcutLG;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CollectionsShortcutViewHolder extends RecyclerView.ViewHolder {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SomaShortcutLG IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectionsShortcutViewHolder(SomaShortcutLG somaShortcutLG) {
        super(somaShortcutLG);
        Intrinsics.checkNotNullParameter(somaShortcutLG, "");
        this.IsEnabledMessage = somaShortcutLG;
    }

    public final SomaShortcutLG IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        SomaShortcutLG somaShortcutLG = this.IsEnabledMessage;
        int i5 = i2 + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return somaShortcutLG;
        }
        throw null;
    }
}
