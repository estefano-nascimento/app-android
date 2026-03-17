package kotlinx.coroutines;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlin/coroutines/CoroutineContext;", "p0", "Lkotlin/Function0;", "p1", "FlutterError", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class InterruptibleKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
    
        return r5.invoke();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        r0.IsEnabledMessageCompanion();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0042, code lost:
    
        throw r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> T FlutterError(kotlin.coroutines.CoroutineContext r4, kotlin.jvm.functions.Function0<? extends T> r5) throws java.lang.Throwable {
        /*
            kotlinx.coroutines.ThreadState r0 = new kotlinx.coroutines.ThreadState     // Catch: java.lang.InterruptedException -> L43
            kotlinx.coroutines.Job r4 = kotlinx.coroutines.JobKt.ColorUtilsCompanion(r4)     // Catch: java.lang.InterruptedException -> L43
            r0.<init>(r4)     // Catch: java.lang.InterruptedException -> L43
            kotlinx.coroutines.Job r4 = r0.IsEnabledMessageCompanion     // Catch: java.lang.InterruptedException -> L43
            r1 = r0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1     // Catch: java.lang.InterruptedException -> L43
            r2 = 1
            kotlinx.coroutines.DisposableHandle r4 = r4.invokeOnCompletion(r2, r2, r1)     // Catch: java.lang.InterruptedException -> L43
            r0.FlutterError = r4     // Catch: java.lang.InterruptedException -> L43
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = kotlinx.coroutines.ThreadState.ColorUtils     // Catch: java.lang.InterruptedException -> L43
        L17:
            int r1 = r4.get(r0)     // Catch: java.lang.InterruptedException -> L43
            if (r1 == 0) goto L2d
            r4 = 2
            if (r1 == r4) goto L36
            r4 = 3
            if (r1 != r4) goto L24
            goto L36
        L24:
            kotlinx.coroutines.ThreadState.ColorUtilsCompanion(r1)     // Catch: java.lang.InterruptedException -> L43
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException     // Catch: java.lang.InterruptedException -> L43
            r4.<init>()     // Catch: java.lang.InterruptedException -> L43
            throw r4     // Catch: java.lang.InterruptedException -> L43
        L2d:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = kotlinx.coroutines.ThreadState.ColorUtils     // Catch: java.lang.InterruptedException -> L43
            r3 = 0
            boolean r1 = r2.compareAndSet(r0, r1, r3)     // Catch: java.lang.InterruptedException -> L43
            if (r1 == 0) goto L17
        L36:
            java.lang.Object r4 = r5.invoke()     // Catch: java.lang.Throwable -> L3e
            r0.IsEnabledMessageCompanion()     // Catch: java.lang.InterruptedException -> L43
            return r4
        L3e:
            r4 = move-exception
            r0.IsEnabledMessageCompanion()     // Catch: java.lang.InterruptedException -> L43
            throw r4     // Catch: java.lang.InterruptedException -> L43
        L43:
            r4 = move-exception
            java.util.concurrent.CancellationException r5 = new java.util.concurrent.CancellationException
            java.lang.String r0 = "Blocking call was interrupted due to parent cancellation"
            r5.<init>(r0)
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            java.lang.Throwable r4 = r5.initCause(r4)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.InterruptibleKt.FlutterError(kotlin.coroutines.CoroutineContext, kotlin.jvm.functions.Function0):java.lang.Object");
    }
}
