package androidx.compose.runtime;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [P, R] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "P", "Lkotlin/Pair;", "p0", "", "FlutterError", "(Lkotlin/Pair;Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class MovableContentKt$movableContentWithReceiverOf$movableContent$2<P, R> extends Lambda implements Function3<Pair<? extends R, ? extends P>, Composer, Integer, Unit> {
    final /* synthetic */ Function4<R, P, Composer, Integer, Unit> $FlutterError;

    public final void FlutterError(Pair<? extends R, ? extends P> pair, Composer composer, int i) {
        if ((i & 14) == 0) {
            i |= composer.IsEnabledMessageCompanion(pair) ? 4 : 2;
        }
        if ((i & 91) == 18 && composer.ICustomTabsServiceDefault()) {
            composer.ICustomTabsCallbackStub();
        } else {
            this.$FlutterError.invoke(pair.getFirst(), pair.getSecond(), composer, 0);
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Unit invoke(Object obj, Composer composer, Integer num) {
        FlutterError((Pair) obj, composer, num.intValue());
        return Unit.INSTANCE;
    }
}
