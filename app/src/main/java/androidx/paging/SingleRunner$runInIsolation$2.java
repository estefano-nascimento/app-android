package androidx.paging;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SingleRunner.kt", FlutterError = "androidx.paging.SingleRunner$runInIsolation$2", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {55, 59, 61, 61}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"myJob", "myJob"})
final class SingleRunner$runInIsolation$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $ColorUtils;
    final /* synthetic */ Function1 $ColorUtilsCompanion;
    int FlutterError;
    final /* synthetic */ SingleRunner IsEnabledMessage;
    private /* synthetic */ Object IsEnabledMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008f A[RETURN] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference failed for: r1v10, types: [kotlinx.coroutines.Job] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [androidx.paging.SingleRunner$Holder] */
    /* JADX WARN: Type inference failed for: r9v16, types: [androidx.paging.SingleRunner$Holder] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Throwable {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.FlutterError
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L3c
            if (r1 == r5) goto L34
            if (r1 == r4) goto L2a
            if (r1 == r3) goto L25
            if (r1 == r2) goto L1c
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1c:
            java.lang.Object r0 = r8.IsEnabledMessageCompanion
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto La2
        L25:
            kotlin.ResultKt.throwOnFailure(r9)
            goto La3
        L2a:
            java.lang.Object r1 = r8.IsEnabledMessageCompanion
            kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L32
            goto L7e
        L32:
            r9 = move-exception
            goto L90
        L34:
            java.lang.Object r1 = r8.IsEnabledMessageCompanion
            kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L69
        L3c:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.IsEnabledMessageCompanion
            kotlinx.coroutines.CoroutineScope r9 = (kotlinx.coroutines.CoroutineScope) r9
            kotlin.coroutines.CoroutineContext r9 = r9.getCoroutineContext()
            kotlinx.coroutines.Job$Key r1 = kotlinx.coroutines.Job.FlutterError
            kotlin.coroutines.CoroutineContext$Key r1 = (kotlin.coroutines.CoroutineContext.Key) r1
            kotlin.coroutines.CoroutineContext$Element r9 = r9.get(r1)
            if (r9 == 0) goto La6
            kotlinx.coroutines.Job r9 = (kotlinx.coroutines.Job) r9
            androidx.paging.SingleRunner r1 = r8.IsEnabledMessage
            androidx.paging.SingleRunner$Holder r1 = androidx.paging.SingleRunner.ColorUtils(r1)
            int r6 = r8.$ColorUtils
            r8.IsEnabledMessageCompanion = r9
            r8.FlutterError = r5
            java.lang.Object r1 = r1.IsEnabledMessage(r6, r9, r8)
            if (r1 != r0) goto L66
            return r0
        L66:
            r7 = r1
            r1 = r9
            r9 = r7
        L69:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto La3
            kotlin.jvm.functions.Function1 r9 = r8.$ColorUtilsCompanion     // Catch: java.lang.Throwable -> L32
            r8.IsEnabledMessageCompanion = r1     // Catch: java.lang.Throwable -> L32
            r8.FlutterError = r4     // Catch: java.lang.Throwable -> L32
            java.lang.Object r9 = r9.invoke(r8)     // Catch: java.lang.Throwable -> L32
            if (r9 != r0) goto L7e
            return r0
        L7e:
            androidx.paging.SingleRunner r9 = r8.IsEnabledMessage
            androidx.paging.SingleRunner$Holder r9 = androidx.paging.SingleRunner.ColorUtils(r9)
            r2 = 0
            r8.IsEnabledMessageCompanion = r2
            r8.FlutterError = r3
            java.lang.Object r9 = r9.IsEnabledMessage(r1, r8)
            if (r9 != r0) goto La3
            return r0
        L90:
            androidx.paging.SingleRunner r3 = r8.IsEnabledMessage
            androidx.paging.SingleRunner$Holder r3 = androidx.paging.SingleRunner.ColorUtils(r3)
            r8.IsEnabledMessageCompanion = r9
            r8.FlutterError = r2
            java.lang.Object r1 = r3.IsEnabledMessage(r1, r8)
            if (r1 != r0) goto La1
            return r0
        La1:
            r0 = r9
        La2:
            throw r0
        La3:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        La6:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "Internal error. coroutineScope should've created a job."
            java.lang.String r0 = r0.toString()
            r9.<init>(r0)
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.SingleRunner$runInIsolation$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SingleRunner$runInIsolation$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        SingleRunner$runInIsolation$2 singleRunner$runInIsolation$2 = new SingleRunner$runInIsolation$2(this.IsEnabledMessage, this.$ColorUtils, this.$ColorUtilsCompanion, continuation);
        singleRunner$runInIsolation$2.IsEnabledMessageCompanion = obj;
        return singleRunner$runInIsolation$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SingleRunner$runInIsolation$2(SingleRunner singleRunner, int i, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.IsEnabledMessage = singleRunner;
        this.$ColorUtils = i;
        this.$ColorUtilsCompanion = function1;
    }
}
