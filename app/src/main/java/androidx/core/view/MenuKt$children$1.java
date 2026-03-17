package androidx.core.view;

import android.view.Menu;
import android.view.MenuItem;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.sequences.Sequence;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\b\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/core/view/MenuKt$children$1;", "Lkotlin/sequences/Sequence;", "Landroid/view/MenuItem;", "", "iterator", "()Ljava/util/Iterator;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MenuKt$children$1 implements Sequence<MenuItem> {
    final /* synthetic */ Menu IsEnabledMessageCompanion;

    @Override // kotlin.sequences.Sequence
    public final Iterator<MenuItem> iterator() {
        return MenuKt.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
    }
}
