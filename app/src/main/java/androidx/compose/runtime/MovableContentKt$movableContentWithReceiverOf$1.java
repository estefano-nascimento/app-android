package androidx.compose.runtime;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00028\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "", "IsEnabledMessage", "(Ljava/lang/Object;Landroidx/compose/runtime/Composer;I)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class MovableContentKt$movableContentWithReceiverOf$1<R> extends Lambda implements Function3<R, Composer, Integer, Unit> {
    final /* synthetic */ MovableContent<R> $FlutterError;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Unit invoke(Object obj, Composer composer, Integer num) {
        IsEnabledMessage(obj, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void IsEnabledMessage(R r, Composer composer, int i) {
        if ((i & 14) == 0) {
            i |= composer.IsEnabledMessageCompanion(r) ? 4 : 2;
        }
        if ((i & 91) == 18 && composer.ICustomTabsServiceDefault()) {
            composer.ICustomTabsCallbackStub();
        } else {
            composer.ColorUtils((MovableContent<?>) this.$FlutterError, (Object) r);
        }
    }
}
