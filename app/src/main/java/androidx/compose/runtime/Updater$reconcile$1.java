package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000*\u00028\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "", "p0", "ColorUtils", "(Ljava/lang/Object;Lkotlin/Unit;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class Updater$reconcile$1<T> extends Lambda implements Function2<T, Unit, Unit> {
    final /* synthetic */ Function1<T, Unit> $IsEnabledMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Unit invoke(Object obj, Unit unit) {
        ColorUtils(obj, unit);
        return Unit.INSTANCE;
    }

    public final void ColorUtils(T t, Unit unit) {
        this.$IsEnabledMessageCompanion.invoke(t);
    }
}
