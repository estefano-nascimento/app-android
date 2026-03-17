package androidx.compose.runtime;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [P, R] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "P", "p0", "", "IsEnabledMessage", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class MovableContentKt$movableContentWithReceiverOf$2<P, R> extends Lambda implements Function4<R, P, Composer, Integer, Unit> {
    final /* synthetic */ MovableContent<Pair<R, P>> $FlutterError;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function4
    public final /* synthetic */ Unit invoke(Object obj, Object obj2, Composer composer, Integer num) {
        IsEnabledMessage(obj, obj2, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessage(R r, P p, Composer composer, int i) {
        int i2;
        if ((i & 14) == 0) {
            i2 = (composer.IsEnabledMessageCompanion(r) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composer.IsEnabledMessageCompanion(p) ? 32 : 16;
        }
        if ((i2 & 731) == 146 && composer.ICustomTabsServiceDefault()) {
            composer.ICustomTabsCallbackStub();
        } else {
            composer.ColorUtils(this.$FlutterError, TuplesKt.to(r, p));
        }
    }
}
