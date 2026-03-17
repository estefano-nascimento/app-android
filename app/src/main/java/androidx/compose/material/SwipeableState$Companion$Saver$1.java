package androidx.compose.material;

import androidx.compose.runtime.saveable.SaverScope;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00018\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Landroidx/compose/runtime/saveable/SaverScope;", "Landroidx/compose/material/SwipeableState;", "p0", "IsEnabledMessage", "(Landroidx/compose/runtime/saveable/SaverScope;Landroidx/compose/material/SwipeableState;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class SwipeableState$Companion$Saver$1<T> extends Lambda implements Function2<SaverScope, SwipeableState<T>, T> {
    public static final SwipeableState$Companion$Saver$1 FlutterError = new SwipeableState$Companion$Saver$1();

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
    public final T invoke(SaverScope saverScope, SwipeableState<T> swipeableState) {
        return swipeableState.ToggleMessage();
    }

    SwipeableState$Companion$Saver$1() {
        super(2);
    }
}
