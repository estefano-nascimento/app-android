package kotlinx.coroutines.future;

import java.util.function.BiFunction;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class FutureKt$$ExternalSyntheticLambda8 implements BiFunction {
    public final /* synthetic */ Job IsEnabledMessageCompanion;

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        return FutureKt.FlutterError(this.IsEnabledMessageCompanion, (Throwable) obj2);
    }
}
