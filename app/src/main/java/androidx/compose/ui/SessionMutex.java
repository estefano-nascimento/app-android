package androidx.compose.ui;

import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0016B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004JS\u0010\r\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u00062'\u0010\f\u001a#\b\u0001\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00020\tH\u0086@¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0010\u001a\u0004\u0018\u00018\u00008G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000fR4\u0010\r\u001a\"\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00120\u0011j\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0012`\u00138\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u0088\u0001\u0017\u0092\u0001\"\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00120\u0011j\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0012`\u0013"}, d2 = {"Landroidx/compose/ui/SessionMutex;", "T", "", "IsEnabledMessageCompanion", "()Ljava/util/concurrent/atomic/AtomicReference;", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlin/Function1;", "Lkotlinx/coroutines/CoroutineScope;", "p0", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "Lkotlin/coroutines/Continuation;", "p1", "ColorUtilsCompanion", "(Ljava/util/concurrent/atomic/AtomicReference;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Object;", "IsEnabledMessage", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/ui/SessionMutex$Session;", "Landroidx/compose/ui/FlutterError;", "ColorUtils", "Ljava/util/concurrent/atomic/AtomicReference;", "Session", "currentSessionHolder"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class SessionMutex<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AtomicReference<Session<T>> ColorUtilsCompanion;

    public static <T> AtomicReference<Session<T>> IsEnabledMessageCompanion() {
        return new AtomicReference<>(null);
    }

    public static final T ColorUtilsCompanion(AtomicReference<Session<T>> atomicReference) {
        Session<T> session = atomicReference.get();
        if (session != null) {
            return session.FlutterError();
        }
        return null;
    }

    public static final <R> Object ColorUtilsCompanion(AtomicReference<Session<T>> atomicReference, Function1<? super CoroutineScope, ? extends T> function1, Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) {
        return CoroutineScopeKt.IsEnabledMessageCompanion(new SessionMutex$withSessionCancellingPrevious$2(function1, atomicReference, function2, null), continuation);
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\u00028\u00018\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r"}, d2 = {"Landroidx/compose/ui/SessionMutex$Session;", "T", "", "Lkotlinx/coroutines/Job;", "p0", "p1", "<init>", "(Lkotlinx/coroutines/Job;Ljava/lang/Object;)V", "FlutterError", "Lkotlinx/coroutines/Job;", "IsEnabledMessageCompanion", "()Lkotlinx/coroutines/Job;", "Ljava/lang/Object;", "()Ljava/lang/Object;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Session<T> {
        private final Job FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final T ColorUtilsCompanion;

        public Session(Job job, T t) {
            this.FlutterError = job;
            this.ColorUtilsCompanion = t;
        }

        public final T FlutterError() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final Job getFlutterError() {
            return this.FlutterError;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof SessionMutex) && Intrinsics.areEqual(this.ColorUtilsCompanion, ((SessionMutex) obj).ColorUtilsCompanion);
    }

    public final int hashCode() {
        return this.ColorUtilsCompanion.hashCode();
    }

    public final String toString() {
        AtomicReference<Session<T>> atomicReference = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("SessionMutex(currentSessionHolder=");
        sb.append(atomicReference);
        sb.append(')');
        return sb.toString();
    }
}
