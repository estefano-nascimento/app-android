package androidx.compose.foundation.gestures;

import androidx.compose.animation.core.AnimationSpec;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "p0", "Landroidx/compose/foundation/gestures/AnchoredDraggableState;", "IsEnabledMessage", "(Ljava/lang/Object;)Landroidx/compose/foundation/gestures/AnchoredDraggableState;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class AnchoredDraggableState$Companion$Saver$3<T> extends Lambda implements Function1<T, AnchoredDraggableState<T>> {
    final /* synthetic */ AnimationSpec<Float> $ColorUtilsCompanion;
    final /* synthetic */ Function1<T, Boolean> $FlutterError;
    final /* synthetic */ Function1<Float, Float> $IsEnabledMessage;
    final /* synthetic */ Function0<Float> $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
    public final AnchoredDraggableState<T> invoke(T t) {
        return new AnchoredDraggableState<>(t, this.$IsEnabledMessage, this.$IsEnabledMessageCompanion, this.$ColorUtilsCompanion, this.$FlutterError);
    }
}
