package androidx.compose.ui;

import androidx.compose.ui.SessionMutex;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\u008a@"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "T", "Lkotlinx/coroutines/CoroutineScope;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SessionMutex.kt", FlutterError = "androidx.compose.ui.SessionMutex$withSessionCancellingPrevious$2", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {66, 68}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"newSession", "newSession"})
final class SessionMutex$withSessionCancellingPrevious$2<R> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super R>, Object> {
    final /* synthetic */ Function1<CoroutineScope, T> ColorUtils;
    private /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ Function2<T, Continuation<? super R>, Object> FlutterError;
    final /* synthetic */ AtomicReference<SessionMutex.Session<T>> IsEnabledMessage;
    int IsEnabledMessageCompanion;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to androidx.compose.ui.SessionMutex$withSessionCancellingPrevious$2<R> for r6v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.IsEnabledMessageCompanion
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L29
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r0 = r6.ColorUtilsCompanion
            androidx.compose.ui.SessionMutex$Session r0 = (androidx.compose.ui.SessionMutex.Session) r0
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L17
            goto L74
        L17:
            r7 = move-exception
            goto L7c
        L19:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L21:
            java.lang.Object r1 = r6.ColorUtilsCompanion
            androidx.compose.ui.SessionMutex$Session r1 = (androidx.compose.ui.SessionMutex.Session) r1
            kotlin.ResultKt.throwOnFailure(r7)
            goto L62
        L29:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.ColorUtilsCompanion
            kotlinx.coroutines.CoroutineScope r7 = (kotlinx.coroutines.CoroutineScope) r7
            kotlin.coroutines.CoroutineContext r1 = r7.getCoroutineContext()
            kotlinx.coroutines.Job r1 = kotlinx.coroutines.JobKt.ColorUtilsCompanion(r1)
            kotlin.jvm.functions.Function1<kotlinx.coroutines.CoroutineScope, T> r5 = r6.ColorUtils
            java.lang.Object r7 = r5.invoke(r7)
            androidx.compose.ui.SessionMutex$Session r5 = new androidx.compose.ui.SessionMutex$Session
            r5.<init>(r1, r7)
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex$Session<T>> r7 = r6.IsEnabledMessage
            java.lang.Object r7 = r7.getAndSet(r5)
            androidx.compose.ui.SessionMutex$Session r7 = (androidx.compose.ui.SessionMutex.Session) r7
            if (r7 == 0) goto L61
            kotlinx.coroutines.Job r7 = r7.getFlutterError()
            if (r7 == 0) goto L61
            r1 = r6
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            r6.ColorUtilsCompanion = r5
            r6.IsEnabledMessageCompanion = r4
            java.lang.Object r7 = kotlinx.coroutines.JobKt.IsEnabledMessageCompanion(r7, r1)
            if (r7 != r0) goto L61
            return r0
        L61:
            r1 = r5
        L62:
            kotlin.jvm.functions.Function2<T, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r7 = r6.FlutterError     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r4 = r1.FlutterError()     // Catch: java.lang.Throwable -> L7a
            r6.ColorUtilsCompanion = r1     // Catch: java.lang.Throwable -> L7a
            r6.IsEnabledMessageCompanion = r3     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r7 = r7.invoke(r4, r6)     // Catch: java.lang.Throwable -> L7a
            if (r7 != r0) goto L73
            return r0
        L73:
            r0 = r1
        L74:
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex$Session<T>> r1 = r6.IsEnabledMessage
            androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(r1, r0, r2)
            return r7
        L7a:
            r7 = move-exception
            r0 = r1
        L7c:
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex$Session<T>> r1 = r6.IsEnabledMessage
            androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(r1, r0, r2)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.SessionMutex$withSessionCancellingPrevious$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Object obj) {
        return ((SessionMutex$withSessionCancellingPrevious$2) create(coroutineScope, (Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SessionMutex$withSessionCancellingPrevious$2 sessionMutex$withSessionCancellingPrevious$2 = new SessionMutex$withSessionCancellingPrevious$2(this.ColorUtils, this.IsEnabledMessage, this.FlutterError, continuation);
        sessionMutex$withSessionCancellingPrevious$2.ColorUtilsCompanion = obj;
        return sessionMutex$withSessionCancellingPrevious$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    SessionMutex$withSessionCancellingPrevious$2(Function1<? super CoroutineScope, ? extends T> function1, AtomicReference<SessionMutex.Session<T>> atomicReference, Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super SessionMutex$withSessionCancellingPrevious$2> continuation) {
        super(2, continuation);
        this.ColorUtils = function1;
        this.IsEnabledMessage = atomicReference;
        this.FlutterError = function2;
    }
}
