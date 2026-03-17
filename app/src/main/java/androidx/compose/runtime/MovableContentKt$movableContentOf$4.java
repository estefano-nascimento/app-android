package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [P1, P2, P3] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"P1", "P2", "P3", "p0", "p1", "p2", "", "IsEnabledMessage", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class MovableContentKt$movableContentOf$4<P1, P2, P3> extends Lambda implements Function5<P1, P2, P3, Composer, Integer, Unit> {
    final /* synthetic */ MovableContent<Pair<Pair<P1, P2>, P3>> $IsEnabledMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function5
    public final /* synthetic */ Unit invoke(Object obj, Object obj2, Object obj3, Composer composer, Integer num) {
        IsEnabledMessage(obj, obj2, obj3, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessage(P1 p1, P2 p2, P3 p3, Composer composer, int i) {
        int i2;
        if ((i & 14) == 0) {
            i2 = (composer.IsEnabledMessageCompanion(p1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composer.IsEnabledMessageCompanion(p2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composer.IsEnabledMessageCompanion(p3) ? 256 : 128;
        }
        if ((i2 & 5851) == 1170 && composer.ICustomTabsServiceDefault()) {
            composer.ICustomTabsCallbackStub();
        } else {
            composer.ColorUtils(this.$IsEnabledMessageCompanion, TuplesKt.to(TuplesKt.to(p1, p2), p3));
        }
    }
}
