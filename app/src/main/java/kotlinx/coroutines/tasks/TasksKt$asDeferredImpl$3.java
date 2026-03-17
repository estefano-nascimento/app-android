package kotlinx.coroutines.tasks;

import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.ChildHandle;
import kotlinx.coroutines.ChildJob;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.selects.SelectClause0;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\u0007\u001a\u00028\u0000H\u0096Aø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0097\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\n\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0097\u0001¢\u0006\u0004\b\n\u0010\u000eJ \u0010\n\u001a\u00020\t2\u000e\u0010\u0003\u001a\n\u0018\u00010\u000fj\u0004\u0018\u0001`\u0010H\u0096\u0001¢\u0006\u0004\b\n\u0010\u0011J8\u0010\u0016\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00122\u0006\u0010\u0003\u001a\u00028\u00012\u0018\u0010\u0015\u001a\u0014\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00028\u00010\u0013H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017J*\u0010\u001a\u001a\u0004\u0018\u00018\u0001\"\b\b\u0001\u0010\u0018*\u00020\u00142\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0019H\u0096\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0014\u0010\u001c\u001a\u00060\u000fj\u0002`\u0010H\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00028\u0000H\u0096\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\fH\u0096\u0001¢\u0006\u0004\b \u0010!JI\u0010)\u001a\u00020(2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2'\u0010'\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\t0\"j\u0002`&H\u0096\u0001¢\u0006\u0004\b)\u0010*J9\u0010)\u001a\u00020(2'\u0010\u0003\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\t0\"j\u0002`&H\u0096\u0001¢\u0006\u0004\b)\u0010+J\u0013\u0010,\u001a\u00020\tH\u0096Aø\u0001\u0000¢\u0006\u0004\b,\u0010\bJ\u001c\u0010.\u001a\u00020-2\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0019H\u0096\u0001¢\u0006\u0004\b.\u0010/J\u0018\u00100\u001a\u00020-2\u0006\u0010\u0003\u001a\u00020-H\u0096\u0003¢\u0006\u0004\b0\u00101J\u0018\u00100\u001a\u0002022\u0006\u0010\u0003\u001a\u000202H\u0097\u0003¢\u0006\u0004\b0\u00103J\u0010\u00104\u001a\u00020\rH\u0096\u0001¢\u0006\u0004\b4\u00105R\u001a\u00109\u001a\b\u0012\u0004\u0012\u000202068\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b7\u00108R\u0014\u0010\u001e\u001a\u00020\r8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b:\u00105R\u0014\u0010\u0007\u001a\u00020\r8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b;\u00105R\u0014\u0010=\u001a\u00020\r8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b<\u00105R\u0018\u0010@\u001a\u0006\u0012\u0002\b\u00030\u00198\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0016\u0010G\u001a\u0004\u0018\u0001028\u0017X\u0096\u0005¢\u0006\u0006\u001a\u0004\bE\u0010F\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/tasks/TasksKt$asDeferredImpl$3;", "Lkotlinx/coroutines/Deferred;", "Lkotlinx/coroutines/ChildJob;", "p0", "Lkotlinx/coroutines/ChildHandle;", "attachChild", "(Lkotlinx/coroutines/ChildJob;)Lkotlinx/coroutines/ChildHandle;", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "cancel", "()V", "", "", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/FlutterError;", "(Ljava/util/concurrent/CancellationException;)V", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlin/Function2;", "Lkotlin/coroutines/CoroutineContext$Element;", "p1", "fold", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "E", "Lkotlin/coroutines/CoroutineContext$Key;", "get", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;", "getCancellationException", "()Ljava/util/concurrent/CancellationException;", "ColorUtilsCompanion", "()Ljava/lang/Object;", "R_", "()Ljava/lang/Throwable;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "cause", "Lkotlinx/coroutines/CompletionHandler;", "p2", "Lkotlinx/coroutines/DisposableHandle;", "invokeOnCompletion", "(ZZLkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/DisposableHandle;", "join", "Lkotlin/coroutines/CoroutineContext;", "minusKey", "(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext;", "plus", "(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;", "Lkotlinx/coroutines/Job;", "(Lkotlinx/coroutines/Job;)Lkotlinx/coroutines/Job;", "start", "()Z", "Lkotlin/sequences/Sequence;", "getChildren", "()Lkotlin/sequences/Sequence;", "ColorUtils", "isActive", "isCancelled", "isCompleted", "FlutterError", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "IsEnabledMessage", "Lkotlinx/coroutines/selects/SelectClause0;", "getOnJoin", "()Lkotlinx/coroutines/selects/SelectClause0;", "WakelockPlusApi", "Messages_gKt", "()Lkotlinx/coroutines/Job;", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TasksKt$asDeferredImpl$3<T> implements Deferred<T> {
    private final /* synthetic */ CompletableDeferred<T> ColorUtilsCompanion;

    @Override // kotlinx.coroutines.Job
    public final boolean start() {
        return this.ColorUtilsCompanion.start();
    }

    @Override // kotlinx.coroutines.Job
    @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    public final Job plus(Job p0) {
        return this.ColorUtilsCompanion.plus(p0);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext p0) {
        return this.ColorUtilsCompanion.plus(p0);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.Key<?> p0) {
        return this.ColorUtilsCompanion.minusKey(p0);
    }

    @Override // kotlinx.coroutines.Job
    public final Object join(Continuation<? super Unit> continuation) {
        return this.ColorUtilsCompanion.join(continuation);
    }

    @Override // kotlinx.coroutines.Job
    public final boolean isCompleted() {
        return this.ColorUtilsCompanion.isCompleted();
    }

    @Override // kotlinx.coroutines.Job
    public final boolean isCancelled() {
        return this.ColorUtilsCompanion.isCancelled();
    }

    @Override // kotlinx.coroutines.Job
    public final boolean isActive() {
        return this.ColorUtilsCompanion.isActive();
    }

    @Override // kotlinx.coroutines.Job
    public final DisposableHandle invokeOnCompletion(boolean p0, boolean p1, Function1<? super Throwable, Unit> p2) {
        return this.ColorUtilsCompanion.invokeOnCompletion(p0, p1, p2);
    }

    @Override // kotlinx.coroutines.Job
    public final DisposableHandle invokeOnCompletion(Function1<? super Throwable, Unit> p0) {
        return this.ColorUtilsCompanion.invokeOnCompletion(p0);
    }

    @Override // kotlinx.coroutines.Job
    public final Job Messages_gKt() {
        return this.ColorUtilsCompanion.Messages_gKt();
    }

    @Override // kotlinx.coroutines.Job
    public final SelectClause0 getOnJoin() {
        return this.ColorUtilsCompanion.getOnJoin();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.Key<?> getKey() {
        return this.ColorUtilsCompanion.getKey();
    }

    @Override // kotlinx.coroutines.Deferred
    public final Throwable R_() {
        return this.ColorUtilsCompanion.R_();
    }

    @Override // kotlinx.coroutines.Deferred
    public final T ColorUtilsCompanion() {
        return this.ColorUtilsCompanion.ColorUtilsCompanion();
    }

    @Override // kotlinx.coroutines.Job
    public final Sequence<Job> getChildren() {
        return this.ColorUtilsCompanion.getChildren();
    }

    @Override // kotlinx.coroutines.Job
    public final CancellationException getCancellationException() {
        return this.ColorUtilsCompanion.getCancellationException();
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> p0) {
        return (E) this.ColorUtilsCompanion.get(p0);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final <R> R fold(R p0, Function2<? super R, ? super CoroutineContext.Element, ? extends R> p1) {
        return (R) this.ColorUtilsCompanion.fold(p0, p1);
    }

    @Override // kotlinx.coroutines.Job
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public final /* synthetic */ boolean cancel(Throwable p0) {
        return this.ColorUtilsCompanion.cancel(p0);
    }

    @Override // kotlinx.coroutines.Job
    public final void cancel(CancellationException p0) {
        this.ColorUtilsCompanion.cancel(p0);
    }

    @Override // kotlinx.coroutines.Job
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public final /* synthetic */ void cancel() {
        this.ColorUtilsCompanion.cancel();
    }

    @Override // kotlinx.coroutines.Deferred
    public final Object IsEnabledMessageCompanion(Continuation<? super T> continuation) {
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion(continuation);
    }

    @Override // kotlinx.coroutines.Job
    public final ChildHandle attachChild(ChildJob p0) {
        return this.ColorUtilsCompanion.attachChild(p0);
    }
}
