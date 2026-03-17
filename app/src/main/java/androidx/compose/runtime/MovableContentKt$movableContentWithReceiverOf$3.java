package androidx.compose.runtime;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [P1, R, P2] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u00012\u0006\u0010\u0004\u001a\u00028\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "P1", "P2", "p0", "p1", "", "IsEnabledMessage", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class MovableContentKt$movableContentWithReceiverOf$3<P1, P2, R> extends Lambda implements Function5<R, P1, P2, Composer, Integer, Unit> {
    final /* synthetic */ MovableContent<Pair<Pair<R, P1>, P2>> $ColorUtilsCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function5
    public final /* synthetic */ Unit invoke(Object obj, Object obj2, Object obj3, Composer composer, Integer num) {
        IsEnabledMessage(obj, obj2, obj3, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessage(R r, P1 p1, P2 p2, Composer composer, int i) {
        int i2;
        if ((i & 14) == 0) {
            i2 = (composer.IsEnabledMessageCompanion(r) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composer.IsEnabledMessageCompanion(p1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composer.IsEnabledMessageCompanion(p2) ? 256 : 128;
        }
        if ((i2 & 5851) == 1170 && composer.ICustomTabsServiceDefault()) {
            composer.ICustomTabsCallbackStub();
        } else {
            composer.ColorUtils(this.$ColorUtilsCompanion, TuplesKt.to(TuplesKt.to(r, p1), p2));
        }
    }
}
