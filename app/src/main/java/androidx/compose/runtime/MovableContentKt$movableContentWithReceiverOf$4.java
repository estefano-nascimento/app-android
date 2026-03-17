package androidx.compose.runtime;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [P1, R, P2, P3] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002\"\u0004\b\u0003\u0010\u0003*\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0005\u001a\u00028\u00022\u0006\u0010\u0006\u001a\u00028\u0003H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "P1", "P2", "P3", "p0", "p1", "p2", "", "IsEnabledMessageCompanion", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class MovableContentKt$movableContentWithReceiverOf$4<P1, P2, P3, R> extends Lambda implements Function6<R, P1, P2, P3, Composer, Integer, Unit> {
    final /* synthetic */ MovableContent<Pair<Pair<R, P1>, Pair<P2, P3>>> $ColorUtilsCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function6
    public final /* synthetic */ Unit invoke(Object obj, Object obj2, Object obj3, Object obj4, Composer composer, Integer num) {
        IsEnabledMessageCompanion(obj, obj2, obj3, obj4, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessageCompanion(R r, P1 p1, P2 p2, P3 p3, Composer composer, int i) {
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
        if ((i & 7168) == 0) {
            i2 |= composer.IsEnabledMessageCompanion(p3) ? 2048 : 1024;
        }
        if ((46811 & i2) == 9362 && composer.ICustomTabsServiceDefault()) {
            composer.ICustomTabsCallbackStub();
        } else {
            composer.ColorUtils(this.$ColorUtilsCompanion, TuplesKt.to(TuplesKt.to(r, p1), TuplesKt.to(p2, p3)));
        }
    }
}
