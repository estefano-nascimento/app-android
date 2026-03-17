package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lkotlin/sequences/SequenceScope;", "Lkotlinx/coroutines/Job;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "JobSupport.kt", FlutterError = "kotlinx.coroutines.JobSupport$children$1", IsEnabledMessage = {1, 1, 1}, IsEnabledMessageCompanion = {955, 957}, ToggleMessage = {"L$0", "L$1", "L$2"}, ToggleMessageCompanion = {"$this$sequence", "this_$iv", "cur$iv"})
final class JobSupport$children$1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Job>, Continuation<? super Unit>, Object> {
    int ColorUtils;
    final /* synthetic */ JobSupport ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    private /* synthetic */ Object IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2 A[LOOP:0: B:34:0x0095->B:37:0x00a2, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009d A[EDGE_INSN: B:42:0x009d->B:36:0x009d BREAK  A[LOOP:0: B:34:0x0095->B:37:0x00a2], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x007d -> B:33:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0090 -> B:33:0x0093). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.ColorUtils
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2c
            if (r1 == r3) goto L27
            if (r1 != r2) goto L1f
            java.lang.Object r1 = r7.IsEnabledMessage
            kotlinx.coroutines.internal.LockFreeLinkedListNode r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1
            java.lang.Object r3 = r7.FlutterError
            kotlinx.coroutines.internal.LockFreeLinkedListHead r3 = (kotlinx.coroutines.internal.LockFreeLinkedListHead) r3
            java.lang.Object r4 = r7.IsEnabledMessageCompanion
            kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
            kotlin.ResultKt.throwOnFailure(r8)
            goto L93
        L1f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L27:
            kotlin.ResultKt.throwOnFailure(r8)
            goto Lae
        L2c:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object r8 = r7.IsEnabledMessageCompanion
            kotlin.sequences.SequenceScope r8 = (kotlin.sequences.SequenceScope) r8
            kotlinx.coroutines.JobSupport r1 = r7.ColorUtilsCompanion
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = kotlinx.coroutines.JobSupport.ColorUtils
        L37:
            java.lang.Object r5 = r4.get(r1)
            boolean r6 = r5 instanceof kotlinx.coroutines.internal.OpDescriptor
            if (r6 != 0) goto Lb1
            boolean r1 = r5 instanceof kotlinx.coroutines.ChildHandleNode
            if (r1 == 0) goto L53
            kotlinx.coroutines.ChildHandleNode r5 = (kotlinx.coroutines.ChildHandleNode) r5
            kotlinx.coroutines.ChildJob r1 = r5.FlutterError
            r2 = r7
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r7.ColorUtils = r3
            java.lang.Object r8 = r8.yield(r1, r2)
            if (r8 != r0) goto Lae
            return r0
        L53:
            boolean r1 = r5 instanceof kotlinx.coroutines.Incomplete
            if (r1 == 0) goto Lae
            kotlinx.coroutines.Incomplete r5 = (kotlinx.coroutines.Incomplete) r5
            kotlinx.coroutines.NodeList r1 = r5.getIsEnabledMessage()
            if (r1 == 0) goto Lae
            kotlinx.coroutines.internal.LockFreeLinkedListHead r1 = (kotlinx.coroutines.internal.LockFreeLinkedListHead) r1
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = kotlinx.coroutines.internal.LockFreeLinkedListNode.ColorUtils
        L63:
            java.lang.Object r4 = r3.get(r1)
            boolean r5 = r4 instanceof kotlinx.coroutines.internal.OpDescriptor
            if (r5 != 0) goto La8
            java.lang.String r3 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r3)
            kotlinx.coroutines.internal.LockFreeLinkedListNode r4 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r4
            r3 = r1
            r1 = r4
            r4 = r8
        L75:
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r8 != 0) goto Lae
            boolean r8 = r1 instanceof kotlinx.coroutines.ChildHandleNode
            if (r8 == 0) goto L93
            r8 = r1
            kotlinx.coroutines.ChildHandleNode r8 = (kotlinx.coroutines.ChildHandleNode) r8
            kotlinx.coroutines.ChildJob r8 = r8.FlutterError
            r7.IsEnabledMessageCompanion = r4
            r7.FlutterError = r3
            r7.IsEnabledMessage = r1
            r7.ColorUtils = r2
            java.lang.Object r8 = r4.yield(r8, r7)
            if (r8 != r0) goto L93
            return r0
        L93:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r8 = kotlinx.coroutines.internal.LockFreeLinkedListNode.ColorUtils
        L95:
            java.lang.Object r5 = r8.get(r1)
            boolean r6 = r5 instanceof kotlinx.coroutines.internal.OpDescriptor
            if (r6 != 0) goto La2
            kotlinx.coroutines.internal.LockFreeLinkedListNode r1 = kotlinx.coroutines.internal.LockFreeLinkedListKt.IsEnabledMessage(r5)
            goto L75
        La2:
            kotlinx.coroutines.internal.OpDescriptor r5 = (kotlinx.coroutines.internal.OpDescriptor) r5
            r5.IsEnabledMessageCompanion(r1)
            goto L95
        La8:
            kotlinx.coroutines.internal.OpDescriptor r4 = (kotlinx.coroutines.internal.OpDescriptor) r4
            r4.IsEnabledMessageCompanion(r1)
            goto L63
        Lae:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        Lb1:
            kotlinx.coroutines.internal.OpDescriptor r5 = (kotlinx.coroutines.internal.OpDescriptor) r5
            r5.IsEnabledMessageCompanion(r1)
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport$children$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(SequenceScope<? super Job> sequenceScope, Continuation<? super Unit> continuation) {
        return ((JobSupport$children$1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        JobSupport$children$1 jobSupport$children$1 = new JobSupport$children$1(this.ColorUtilsCompanion, continuation);
        jobSupport$children$1.IsEnabledMessageCompanion = obj;
        return jobSupport$children$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    JobSupport$children$1(JobSupport jobSupport, Continuation<? super JobSupport$children$1> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = jobSupport;
    }
}
