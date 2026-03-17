package io.ktor.network.util;

import io.ktor.network.util.IOCoroutineDispatcher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "IOCoroutineDispatcher.kt", FlutterError = "io.ktor.network.util.IOCoroutineDispatcher$IOThread$run$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {175}, ToggleMessage = {"L$1"}, ToggleMessageCompanion = {"this_$iv$iv"})
final class IOCoroutineDispatcher$IOThread$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ IOCoroutineDispatcher.IOThread this$0;

    /* JADX WARN: Code restructure failed: missing block: B:25:0x004a, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004b, code lost:
    
        r5 = (java.lang.Runnable) r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004d, code lost:
    
        if (r5 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0050, code lost:
    
        r5 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0071, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: all -> 0x001a, TRY_LEAVE, TryCatch #0 {all -> 0x001a, blocks: (B:6:0x0016, B:30:0x0051, B:31:0x0057, B:33:0x005d, B:38:0x0066, B:43:0x0072, B:13:0x0028, B:14:0x0030, B:16:0x0036, B:21:0x003f, B:26:0x004b, B:24:0x0046, B:59:0x00af, B:60:0x00b4, B:53:0x008d, B:46:0x0079, B:54:0x009c, B:41:0x006d, B:57:0x00a9, B:58:0x00ae, B:50:0x0088), top: B:64:0x0016, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00af A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x004f -> B:49:0x0086). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0050 -> B:30:0x0051). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
        */
        //  java.lang.String r2 = "null cannot be cast to non-null type io.ktor.util.internal.Node /* = io.ktor.util.internal.LockFreeLinkedListNode */"
        /*
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L25
            if (r1 != r3) goto L1d
            java.lang.Object r1 = r8.L$1
            io.ktor.network.util.IOCoroutineDispatcher$IOThread r1 = (io.ktor.network.util.IOCoroutineDispatcher.IOThread) r1
            java.lang.Object r5 = r8.L$0
            io.ktor.network.util.IOCoroutineDispatcher$IOThread$run$1 r5 = (io.ktor.network.util.IOCoroutineDispatcher$IOThread$run$1) r5
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L1a
            goto L51
        L1a:
            r9 = move-exception
            goto Lb5
        L1d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L25:
            kotlin.ResultKt.throwOnFailure(r9)
        L28:
            io.ktor.network.util.IOCoroutineDispatcher$IOThread r1 = r8.this$0     // Catch: java.lang.Throwable -> L1a
            io.ktor.util.internal.LockFreeLinkedListHead r9 = io.ktor.network.util.IOCoroutineDispatcher.IOThread.access$getTasks$p(r1)     // Catch: java.lang.Throwable -> L1a
            io.ktor.util.internal.LockFreeLinkedListNode r9 = (io.ktor.util.internal.LockFreeLinkedListNode) r9     // Catch: java.lang.Throwable -> L1a
        L30:
            java.lang.Object r5 = r9.getNext()     // Catch: java.lang.Throwable -> L1a
            if (r5 == 0) goto Laf
            io.ktor.util.internal.LockFreeLinkedListNode r5 = (io.ktor.util.internal.LockFreeLinkedListNode) r5     // Catch: java.lang.Throwable -> L1a
            if (r5 != r9) goto L3b
            goto L4a
        L3b:
            boolean r6 = r5 instanceof java.lang.Runnable
            if (r6 == 0) goto L4a
            boolean r6 = r5.remove()     // Catch: java.lang.Throwable -> L1a
            if (r6 == 0) goto L46
            goto L4b
        L46:
            r5.helpDelete()     // Catch: java.lang.Throwable -> L1a
            goto L30
        L4a:
            r5 = r4
        L4b:
            java.lang.Runnable r5 = (java.lang.Runnable) r5     // Catch: java.lang.Throwable -> L1a
            if (r5 == 0) goto L50
            goto L86
        L50:
            r5 = r8
        L51:
            io.ktor.util.internal.LockFreeLinkedListHead r9 = io.ktor.network.util.IOCoroutineDispatcher.IOThread.access$getTasks$p(r1)     // Catch: java.lang.Throwable -> L1a
            io.ktor.util.internal.LockFreeLinkedListNode r9 = (io.ktor.util.internal.LockFreeLinkedListNode) r9     // Catch: java.lang.Throwable -> L1a
        L57:
            java.lang.Object r6 = r9.getNext()     // Catch: java.lang.Throwable -> L1a
            if (r6 == 0) goto La9
            io.ktor.util.internal.LockFreeLinkedListNode r6 = (io.ktor.util.internal.LockFreeLinkedListNode) r6     // Catch: java.lang.Throwable -> L1a
            if (r6 != r9) goto L62
            goto L71
        L62:
            boolean r7 = r6 instanceof java.lang.Runnable
            if (r7 == 0) goto L71
            boolean r7 = r6.remove()     // Catch: java.lang.Throwable -> L1a
            if (r7 == 0) goto L6d
            goto L72
        L6d:
            r6.helpDelete()     // Catch: java.lang.Throwable -> L1a
            goto L57
        L71:
            r6 = r4
        L72:
            r9 = r6
            java.lang.Runnable r9 = (java.lang.Runnable) r9     // Catch: java.lang.Throwable -> L1a
            if (r9 == 0) goto L79
            r5 = r9
            goto L86
        L79:
            io.ktor.util.internal.LockFreeLinkedListHead r9 = io.ktor.network.util.IOCoroutineDispatcher.IOThread.access$getTasks$p(r1)     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r9 = r9.getNext()     // Catch: java.lang.Throwable -> L1a
            boolean r9 = r9 instanceof io.ktor.network.util.IOCoroutineDispatcher.Poison     // Catch: java.lang.Throwable -> L1a
            if (r9 == 0) goto L9c
            r5 = r4
        L86:
            if (r5 == 0) goto Lc3
            r5.run()     // Catch: java.lang.Throwable -> L8c
            goto L28
        L8c:
            r9 = move-exception
            io.ktor.network.util.IOCoroutineDispatcher$IOThread r1 = r8.this$0     // Catch: java.lang.Throwable -> L1a
            java.util.concurrent.ExecutionException r5 = new java.util.concurrent.ExecutionException     // Catch: java.lang.Throwable -> L1a
            java.lang.String r6 = "Task failed"
            r5.<init>(r6, r9)     // Catch: java.lang.Throwable -> L1a
            java.lang.Throwable r5 = (java.lang.Throwable) r5     // Catch: java.lang.Throwable -> L1a
            io.ktor.network.util.IOCoroutineDispatcher.IOThread.access$onException(r1, r5)     // Catch: java.lang.Throwable -> L1a
            goto L28
        L9c:
            r8.L$0 = r5     // Catch: java.lang.Throwable -> L1a
            r8.L$1 = r1     // Catch: java.lang.Throwable -> L1a
            r8.label = r3     // Catch: java.lang.Throwable -> L1a
            java.lang.Object r9 = r1.waitForTasks(r5)     // Catch: java.lang.Throwable -> L1a
            if (r9 != r0) goto L51
            return r0
        La9:
            java.lang.NullPointerException r9 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L1a
            r9.<init>(r2)     // Catch: java.lang.Throwable -> L1a
            throw r9     // Catch: java.lang.Throwable -> L1a
        Laf:
            java.lang.NullPointerException r9 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L1a
            r9.<init>(r2)     // Catch: java.lang.Throwable -> L1a
            throw r9     // Catch: java.lang.Throwable -> L1a
        Lb5:
            io.ktor.network.util.IOCoroutineDispatcher$IOThread r0 = r8.this$0
            java.util.concurrent.ExecutionException r1 = new java.util.concurrent.ExecutionException
            java.lang.String r2 = "Thread pool worker failed"
            r1.<init>(r2, r9)
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            io.ktor.network.util.IOCoroutineDispatcher.IOThread.access$onException(r0, r1)
        Lc3:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.util.IOCoroutineDispatcher$IOThread$run$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((IOCoroutineDispatcher$IOThread$run$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        return new IOCoroutineDispatcher$IOThread$run$1(this.this$0, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IOCoroutineDispatcher$IOThread$run$1(IOCoroutineDispatcher.IOThread iOThread, Continuation continuation) {
        super(2, continuation);
        this.this$0 = iOThread;
    }
}
