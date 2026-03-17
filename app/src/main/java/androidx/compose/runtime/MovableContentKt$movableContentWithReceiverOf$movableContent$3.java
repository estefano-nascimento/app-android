package androidx.compose.runtime;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [P1, R, P2] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u001e\u0010\u0004\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0004\u0012\u00028\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "P1", "P2", "Lkotlin/Pair;", "p0", "", "ColorUtilsCompanion", "(Lkotlin/Pair;Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class MovableContentKt$movableContentWithReceiverOf$movableContent$3<P1, P2, R> extends Lambda implements Function3<Pair<? extends Pair<? extends R, ? extends P1>, ? extends P2>, Composer, Integer, Unit> {
    final /* synthetic */ Function5<R, P1, P2, Composer, Integer, Unit> $FlutterError;

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Unit invoke(Object obj, Composer composer, Integer num) {
        ColorUtilsCompanion((Pair) obj, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void ColorUtilsCompanion(Pair<? extends Pair<? extends R, ? extends P1>, ? extends P2> pair, Composer composer, int i) {
        this.$FlutterError.invoke(pair.getFirst().getFirst(), pair.getFirst().getSecond(), pair.getSecond(), composer, 0);
    }
}
