package kotlinx.coroutines.future;

import java.util.concurrent.CompletionException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import x.e3$$ExternalSyntheticApiModelOutline0;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0005\u001a\u0006*\u00020\u00040\u0004\"\u0004\b\u0000\u0010\u00002\n\u0010\u0001\u001a\u0006*\u00028\u00008\u00002\n\u0010\u0003\u001a\u0006*\u00020\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "p0", "", "p1", "", "IsEnabledMessage", "(Ljava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class FutureKt$asDeferred$2<T> extends Lambda implements Function2<T, Throwable, Object> {
    final /* synthetic */ CompletableDeferred<T> $IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
    public final Object invoke(T t, Throwable th) {
        boolean zFlutterError;
        Throwable cause;
        try {
            if (th == null) {
                zFlutterError = this.$IsEnabledMessage.ColorUtilsCompanion(t);
            } else {
                CompletableDeferred<T> completableDeferred = this.$IsEnabledMessage;
                CompletionException completionExceptionQY_ = e3$$ExternalSyntheticApiModelOutline0.FlutterError(th) ? e3$$ExternalSyntheticApiModelOutline0.qY_(th) : null;
                if (completionExceptionQY_ != null && (cause = completionExceptionQY_.getCause()) != null) {
                    th = cause;
                }
                zFlutterError = completableDeferred.FlutterError(th);
            }
            return Boolean.valueOf(zFlutterError);
        } catch (Throwable th2) {
            CoroutineExceptionHandlerKt.ColorUtils(EmptyCoroutineContext.INSTANCE, th2);
            return Unit.INSTANCE;
        }
    }
}
