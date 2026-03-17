package br.com.xp.push.pendingItem.presentation.view;

import br.com.xp.components.keyboard.model.Key;
import br.com.xp.push.summary.domain.model.PendingItem;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/push/pendingItem/presentation/view/PendingItemListener;", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p0", "Ljava/util/ArrayList;", "Lbr/com/xp/components/keyboard/model/Key;", "p1", "", "ColorUtils", "(Lbr/com/xp/push/summary/domain/model/PendingItem;Ljava/util/ArrayList;)V", "ToggleMessage", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PendingItemListener {
    void ColorUtils(PendingItem p0, ArrayList<Key> p1);

    void ToggleMessage(PendingItem p0);
}
