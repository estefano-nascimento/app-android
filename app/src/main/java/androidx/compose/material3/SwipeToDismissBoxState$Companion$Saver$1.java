package androidx.compose.material3;

import androidx.compose.runtime.saveable.SaverScope;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/runtime/saveable/SaverScope;", "Landroidx/compose/material3/SwipeToDismissBoxState;", "p0", "Landroidx/compose/material3/SwipeToDismissBoxValue;", "IsEnabledMessage", "(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/material3/SwipeToDismissBoxState;)Landroidx/compose/material3/SwipeToDismissBoxValue;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class SwipeToDismissBoxState$Companion$Saver$1 extends Lambda implements Function2<SaverScope, SwipeToDismissBoxState, SwipeToDismissBoxValue> {
    public static final SwipeToDismissBoxState$Companion$Saver$1 ColorUtilsCompanion = new SwipeToDismissBoxState$Companion$Saver$1();

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
    public final SwipeToDismissBoxValue invoke(SaverScope saverScope, SwipeToDismissBoxState swipeToDismissBoxState) {
        return swipeToDismissBoxState.ColorUtils.ToggleMessageCompanion();
    }

    SwipeToDismissBoxState$Companion$Saver$1() {
        super(2);
    }
}
