package kotlinx.coroutines;

import androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.LockFreeLinkedListKt;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.OpDescriptor;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.selects.SelectClause0;
import kotlinx.coroutines.selects.SelectClause0Impl;
import kotlinx.coroutines.selects.SelectInstance;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(level = DeprecationLevel.ERROR, message = "This is internal API and may be removed in the future releases")
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\n²\u0001³\u0001´\u0001µ\u0001¶\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010A\u001a\u00020\u00052\u0006\u0010B\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020FH\u0002J\u001e\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020\u00112\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00110KH\u0002J\u0012\u0010L\u001a\u00020H2\b\u00108\u001a\u0004\u0018\u00010\u000bH\u0014J\u000e\u0010M\u001a\u00020\t2\u0006\u0010N\u001a\u00020\u0002J\u0013\u0010O\u001a\u0004\u0018\u00010\u000bH\u0084@ø\u0001\u0000¢\u0006\u0002\u0010PJ\u0013\u0010Q\u001a\u0004\u0018\u00010\u000bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010PJ\u0012\u0010R\u001a\u00020\u00052\b\u0010S\u001a\u0004\u0018\u00010\u0011H\u0017J\u0018\u0010R\u001a\u00020H2\u000e\u0010S\u001a\n\u0018\u00010Tj\u0004\u0018\u0001`UH\u0016J\u0010\u0010V\u001a\u00020\u00052\b\u0010S\u001a\u0004\u0018\u00010\u0011J\u0017\u0010W\u001a\u00020\u00052\b\u0010S\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0002\bXJ\u0010\u0010Y\u001a\u00020H2\u0006\u0010S\u001a\u00020\u0011H\u0016J\u0014\u0010Z\u001a\u0004\u0018\u00010\u000b2\b\u0010S\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u0010[\u001a\u00020\u00052\u0006\u0010S\u001a\u00020\u0011H\u0002J\b\u0010\\\u001a\u00020]H\u0014J\u0010\u0010^\u001a\u00020\u00052\u0006\u0010S\u001a\u00020\u0011H\u0016J\u001a\u0010_\u001a\u00020H2\u0006\u00108\u001a\u00020?2\b\u0010`\u001a\u0004\u0018\u00010\u000bH\u0002J\"\u0010a\u001a\u00020H2\u0006\u00108\u001a\u00020b2\u0006\u0010c\u001a\u00020d2\b\u0010e\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010f\u001a\u00020\u00112\b\u0010S\u001a\u0004\u0018\u00010\u000bH\u0002J&\u0010g\u001a\u00020h2\n\b\u0002\u0010i\u001a\u0004\u0018\u00010]2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010\u0011H\u0080\b¢\u0006\u0002\bjJ\u001c\u0010k\u001a\u0004\u0018\u00010\u000b2\u0006\u00108\u001a\u00020b2\b\u0010e\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010l\u001a\u0004\u0018\u00010d2\u0006\u00108\u001a\u00020?H\u0002J\n\u0010m\u001a\u00060Tj\u0002`UJ\f\u0010n\u001a\u00060Tj\u0002`UH\u0016J\u000f\u0010o\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0002\bpJ\b\u0010q\u001a\u0004\u0018\u00010\u0011J \u0010r\u001a\u0004\u0018\u00010\u00112\u0006\u00108\u001a\u00020b2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00110KH\u0002J\u0012\u0010s\u001a\u0004\u0018\u00010D2\u0006\u00108\u001a\u00020?H\u0002J\u0010\u0010t\u001a\u00020\u00052\u0006\u0010u\u001a\u00020\u0011H\u0014J\u0015\u0010v\u001a\u00020H2\u0006\u0010u\u001a\u00020\u0011H\u0010¢\u0006\u0002\bwJ\u0012\u0010x\u001a\u00020H2\b\u0010/\u001a\u0004\u0018\u00010\u0001H\u0004JA\u0010y\u001a\u00020z2\u0006\u0010{\u001a\u00020\u00052\u0006\u0010|\u001a\u00020\u00052)\u0010}\u001a%\u0012\u0016\u0012\u0014\u0018\u00010\u0011¢\u0006\r\b\u007f\u0012\t\b\u0080\u0001\u0012\u0004\b\b(S\u0012\u0004\u0012\u00020H0~j\u0003`\u0081\u0001J1\u0010y\u001a\u00020z2)\u0010}\u001a%\u0012\u0016\u0012\u0014\u0018\u00010\u0011¢\u0006\r\b\u007f\u0012\t\b\u0080\u0001\u0012\u0004\b\b(S\u0012\u0004\u0012\u00020H0~j\u0003`\u0081\u0001J\u0012\u0010\u0082\u0001\u001a\u00020HH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010PJ\t\u0010\u0083\u0001\u001a\u00020\u0005H\u0002J\u0012\u0010\u0084\u0001\u001a\u00020HH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010PJ\"\u0010\u0085\u0001\u001a\u00030\u0086\u00012\u0015\u0010\u0087\u0001\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020H0~H\u0082\bJ\u0015\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u000b2\b\u0010S\u001a\u0004\u0018\u00010\u000bH\u0002J\u0019\u0010\u0089\u0001\u001a\u00020\u00052\b\u0010e\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0003\b\u008a\u0001J\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u000b2\b\u0010e\u001a\u0004\u0018\u00010\u000bH\u0000¢\u0006\u0003\b\u008c\u0001J<\u0010\u008d\u0001\u001a\u00020F2)\u0010}\u001a%\u0012\u0016\u0012\u0014\u0018\u00010\u0011¢\u0006\r\b\u007f\u0012\t\b\u0080\u0001\u0012\u0004\b\b(S\u0012\u0004\u0012\u00020H0~j\u0003`\u0081\u00012\u0006\u0010{\u001a\u00020\u0005H\u0002J\u000f\u0010\u008e\u0001\u001a\u00020]H\u0010¢\u0006\u0003\b\u008f\u0001J\u0019\u0010\u0090\u0001\u001a\u00020H2\u0006\u0010C\u001a\u00020D2\u0006\u0010S\u001a\u00020\u0011H\u0002J)\u0010\u0091\u0001\u001a\u00020H\"\u000b\b\u0000\u0010\u0092\u0001\u0018\u0001*\u00020F2\u0006\u0010C\u001a\u00020D2\b\u0010S\u001a\u0004\u0018\u00010\u0011H\u0082\bJ!\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u000b2\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u000b2\t\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u000bH\u0002J\"\u0010\u0096\u0001\u001a\u00020H2\f\u0010\u0097\u0001\u001a\u0007\u0012\u0002\b\u00030\u0098\u00012\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010{\u001a\u00020H2\b\u0010S\u001a\u0004\u0018\u00010\u0011H\u0014J\u0013\u0010\u0099\u0001\u001a\u00020H2\b\u00108\u001a\u0004\u0018\u00010\u000bH\u0014J\t\u0010\u009a\u0001\u001a\u00020HH\u0014J\u0010\u0010\u009b\u0001\u001a\u00020H2\u0007\u0010\u009c\u0001\u001a\u00020\u0003J\u0012\u0010\u009d\u0001\u001a\u00020H2\u0007\u00108\u001a\u00030\u009e\u0001H\u0002J\u0011\u0010\u009f\u0001\u001a\u00020H2\u0006\u00108\u001a\u00020FH\u0002J\"\u0010 \u0001\u001a\u00020H2\f\u0010\u0097\u0001\u001a\u0007\u0012\u0002\b\u00030\u0098\u00012\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u000bH\u0002J\u0017\u0010¡\u0001\u001a\u00020H2\u0006\u0010E\u001a\u00020FH\u0000¢\u0006\u0003\b¢\u0001J\u0007\u0010£\u0001\u001a\u00020\u0005J\u0014\u0010¤\u0001\u001a\u00030¥\u00012\b\u00108\u001a\u0004\u0018\u00010\u000bH\u0002J\u0013\u0010¦\u0001\u001a\u00020]2\b\u00108\u001a\u0004\u0018\u00010\u000bH\u0002J\t\u0010§\u0001\u001a\u00020]H\u0007J\t\u0010¨\u0001\u001a\u00020]H\u0016J\u001b\u0010©\u0001\u001a\u00020\u00052\u0006\u00108\u001a\u00020?2\b\u0010`\u001a\u0004\u0018\u00010\u000bH\u0002J\u0019\u0010ª\u0001\u001a\u00020\u00052\u0006\u00108\u001a\u00020?2\u0006\u0010I\u001a\u00020\u0011H\u0002J\u001f\u0010«\u0001\u001a\u0004\u0018\u00010\u000b2\b\u00108\u001a\u0004\u0018\u00010\u000b2\b\u0010e\u001a\u0004\u0018\u00010\u000bH\u0002J\u001d\u0010¬\u0001\u001a\u0004\u0018\u00010\u000b2\u0006\u00108\u001a\u00020?2\b\u0010e\u001a\u0004\u0018\u00010\u000bH\u0002J$\u0010\u00ad\u0001\u001a\u00020\u00052\u0006\u00108\u001a\u00020b2\u0006\u0010N\u001a\u00020d2\b\u0010e\u001a\u0004\u0018\u00010\u000bH\u0082\u0010J\u0010\u0010®\u0001\u001a\u0004\u0018\u00010d*\u00030¯\u0001H\u0002J\u0017\u0010°\u0001\u001a\u00020H*\u00020D2\b\u0010S\u001a\u0004\u0018\u00010\u0011H\u0002J\u001d\u0010±\u0001\u001a\u00060Tj\u0002`U*\u00020\u00112\n\b\u0002\u0010i\u001a\u0004\u0018\u00010]H\u0004R\u0011\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bX\u0082\u0004R\u0011\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\bX\u0082\u0004R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u00118DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u001a\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\u001b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0016R\u0011\u0010\u001c\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016R\u0014\u0010\u001d\u001a\u00020\u00058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0016R\u0015\u0010\u001e\u001a\u0006\u0012\u0002\b\u00030\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!R\u001e\u0010\"\u001a\u0006\u0012\u0002\b\u00030#8DX\u0084\u0004¢\u0006\f\u0012\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0016R\u0017\u0010*\u001a\u00020+8F¢\u0006\f\u0012\u0004\b,\u0010%\u001a\u0004\b-\u0010.R\u0016\u0010/\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R(\u00103\u001a\u0004\u0018\u00010\t2\b\u00102\u001a\u0004\u0018\u00010\t8@@@X\u0080\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0016\u00108\u001a\u0004\u0018\u00010\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u001c\u0010;\u001a\u0004\u0018\u00010\u0011*\u0004\u0018\u00010\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0018\u0010>\u001a\u00020\u0005*\u00020?8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010@\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006·\u0001"}, d2 = {"Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/ChildJob;", "Lkotlinx/coroutines/ParentJob;", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "(Z)V", "_parentHandle", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/ChildHandle;", "_state", "", "children", "Lkotlin/sequences/Sequence;", "getChildren", "()Lkotlin/sequences/Sequence;", "completionCause", "", "getCompletionCause", "()Ljava/lang/Throwable;", "completionCauseHandled", "getCompletionCauseHandled", "()Z", "handlesException", "getHandlesException$kotlinx_coroutines_core", "isActive", "isCancelled", "isCompleted", "isCompletedExceptionally", "isScopedCoroutine", Constants.KEY, "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", "onAwaitInternal", "Lkotlinx/coroutines/selects/SelectClause1;", "getOnAwaitInternal$annotations", "()V", "getOnAwaitInternal", "()Lkotlinx/coroutines/selects/SelectClause1;", "onCancelComplete", "getOnCancelComplete$kotlinx_coroutines_core", "onJoin", "Lkotlinx/coroutines/selects/SelectClause0;", "getOnJoin$annotations", "getOnJoin", "()Lkotlinx/coroutines/selects/SelectClause0;", "parent", "getParent", "()Lkotlinx/coroutines/Job;", "value", "parentHandle", "getParentHandle$kotlinx_coroutines_core", "()Lkotlinx/coroutines/ChildHandle;", "setParentHandle$kotlinx_coroutines_core", "(Lkotlinx/coroutines/ChildHandle;)V", "state", "getState$kotlinx_coroutines_core", "()Ljava/lang/Object;", "exceptionOrNull", "getExceptionOrNull", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "isCancelling", "Lkotlinx/coroutines/Incomplete;", "(Lkotlinx/coroutines/Incomplete;)Z", "addLastAtomic", "expect", "list", "Lkotlinx/coroutines/NodeList;", "node", "Lkotlinx/coroutines/JobNode;", "addSuppressedExceptions", "", "rootCause", "exceptions", "", "afterCompletion", "attachChild", "child", "awaitInternal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitSuspend", "cancel", "cause", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cancelCoroutine", "cancelImpl", "cancelImpl$kotlinx_coroutines_core", "cancelInternal", "cancelMakeCompleting", "cancelParent", "cancellationExceptionMessage", "", "childCancelled", "completeStateFinalization", "update", "continueCompleting", "Lkotlinx/coroutines/JobSupport$Finishing;", "lastChild", "Lkotlinx/coroutines/ChildHandleNode;", "proposedUpdate", "createCauseException", "defaultCancellationException", "Lkotlinx/coroutines/JobCancellationException;", "message", "defaultCancellationException$kotlinx_coroutines_core", "finalizeFinishingState", "firstChild", "getCancellationException", "getChildJobCancellationCause", "getCompletedInternal", "getCompletedInternal$kotlinx_coroutines_core", "getCompletionExceptionOrNull", "getFinalRootCause", "getOrPromoteCancellingList", "handleJobException", Constants.EXCEPTION, "handleOnCompletionException", "handleOnCompletionException$kotlinx_coroutines_core", "initParentJob", "invokeOnCompletion", "Lkotlinx/coroutines/DisposableHandle;", "onCancelling", "invokeImmediately", "handler", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "join", "joinInternal", "joinSuspend", "loopOnState", "", "block", "makeCancelling", "makeCompleting", "makeCompleting$kotlinx_coroutines_core", "makeCompletingOnce", "makeCompletingOnce$kotlinx_coroutines_core", "makeNode", "nameString", "nameString$kotlinx_coroutines_core", "notifyCancelling", "notifyHandlers", "T", "onAwaitInternalProcessResFunc", "ignoredParam", "result", "onAwaitInternalRegFunc", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "onCompletionInternal", "onStart", "parentCancelled", "parentJob", "promoteEmptyToNodeList", "Lkotlinx/coroutines/Empty;", "promoteSingleToNodeList", "registerSelectForOnJoin", "removeNode", "removeNode$kotlinx_coroutines_core", "start", "startInternal", "", "stateString", "toDebugString", "toString", "tryFinalizeSimpleState", "tryMakeCancelling", "tryMakeCompleting", "tryMakeCompletingSlowPath", "tryWaitForChild", "nextChild", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "notifyCompletion", "toCancellationException", "AwaitContinuation", "ChildCompletion", "Finishing", "SelectOnAwaitCompletionHandler", "SelectOnJoinCompletionHandler", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class JobSupport implements Job, ChildJob, ParentJob {
    static final AtomicReferenceFieldUpdater ColorUtils = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_state");
    private static final AtomicReferenceFieldUpdater IsEnabledMessageCompanion = AtomicReferenceFieldUpdater.newUpdater(JobSupport.class, Object.class, "_parentHandle");

    @Volatile
    private volatile Object _parentHandle;

    @Volatile
    private volatile Object _state;

    protected void ColorUtils(Object obj) {
    }

    protected void IsEnabledMessageCompanion(Object obj) {
    }

    public boolean S_() {
        return false;
    }

    protected void ToggleMessageCompanion(Throwable th) {
    }

    /* JADX INFO: renamed from: U_ */
    public boolean getIsEnabledMessageCompanion() {
        return true;
    }

    protected boolean V_() {
        return false;
    }

    protected boolean WakelockPlusApiCompanion(Throwable th) {
        return false;
    }

    protected void WakelockPlusApiCompanioncodec2() {
    }

    public JobSupport(boolean z) {
        Empty empty;
        if (!z) {
            empty = JobSupportKt.IsEnabledMessage;
        } else {
            empty = JobSupportKt.IsEnabledMessageCompanion;
        }
        this._state = empty;
    }

    @Override // kotlinx.coroutines.Job
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public /* synthetic */ void cancel() {
        cancel((CancellationException) null);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) Job.DefaultImpls.ColorUtils(this, r, function2);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
        return (E) Job.DefaultImpls.IsEnabledMessageCompanion(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.Key<?> key) {
        return Job.DefaultImpls.ColorUtils(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        return Job.DefaultImpls.ColorUtils(this, coroutineContext);
    }

    @Override // kotlinx.coroutines.Job
    @Deprecated(level = DeprecationLevel.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    public Job plus(Job job) {
        return Job.DefaultImpls.ColorUtilsCompanion(job);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.Key<?> getKey() {
        return Job.FlutterError;
    }

    public final ChildHandle Z_() {
        return (ChildHandle) IsEnabledMessageCompanion.get(this);
    }

    @Override // kotlinx.coroutines.Job
    public final Job Messages_gKt() {
        ChildHandle childHandle = (ChildHandle) IsEnabledMessageCompanion.get(this);
        if (childHandle != null) {
            return childHandle.ColorUtilsCompanion();
        }
        return null;
    }

    protected final void ColorUtils(Job job) {
        if (DebugKt.IsEnabledMessage() && ((ChildHandle) IsEnabledMessageCompanion.get(this)) != null) {
            throw new AssertionError();
        }
        if (job == null) {
            IsEnabledMessageCompanion.set(this, NonDisposableHandle.INSTANCE);
            return;
        }
        job.start();
        ChildHandle childHandleAttachChild = job.attachChild(this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = IsEnabledMessageCompanion;
        atomicReferenceFieldUpdater.set(this, childHandleAttachChild);
        if (isCompleted()) {
            childHandleAttachChild.dispose();
            atomicReferenceFieldUpdater.set(this, NonDisposableHandle.INSTANCE);
        }
    }

    @Override // kotlinx.coroutines.Job
    public boolean isActive() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
        while (true) {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof OpDescriptor)) {
                break;
            }
            ((OpDescriptor) obj).IsEnabledMessageCompanion(this);
        }
        return (obj instanceof Incomplete) && ((Incomplete) obj).getColorUtils();
    }

    @Override // kotlinx.coroutines.Job
    public final boolean isCompleted() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof OpDescriptor)) {
                return !(obj instanceof Incomplete);
            }
            ((OpDescriptor) obj).IsEnabledMessageCompanion(this);
        }
    }

    @Override // kotlinx.coroutines.Job
    public final boolean isCancelled() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
        while (true) {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof OpDescriptor)) {
                break;
            }
            ((OpDescriptor) obj).IsEnabledMessageCompanion(this);
        }
        if (!(obj instanceof CompletedExceptionally)) {
            if (obj instanceof Finishing) {
                if (((Throwable) Finishing.ColorUtilsCompanion.get((Finishing) obj)) != null) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:241:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object FlutterError(kotlinx.coroutines.JobSupport.Finishing r11, java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 469
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport.FlutterError(kotlinx.coroutines.JobSupport$Finishing, java.lang.Object):java.lang.Object");
    }

    private final boolean ColorUtilsCompanion(Incomplete incomplete, Object obj) throws Throwable {
        if (DebugKt.IsEnabledMessage() && !(incomplete instanceof Empty) && !(incomplete instanceof JobNode)) {
            throw new AssertionError();
        }
        if (DebugKt.IsEnabledMessage() && !(!(obj instanceof CompletedExceptionally))) {
            throw new AssertionError();
        }
        if (!AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(ColorUtils, this, incomplete, JobSupportKt.FlutterError(obj))) {
            return false;
        }
        ToggleMessageCompanion((Throwable) null);
        IsEnabledMessageCompanion(obj);
        IsEnabledMessage(incomplete, obj);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00b0 A[LOOP:2: B:98:0x00a2->B:101:0x00b0, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(kotlinx.coroutines.Incomplete r8, java.lang.Object r9) throws java.lang.Throwable {
        /*
            r7 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.JobSupport.IsEnabledMessageCompanion
            java.lang.Object r1 = r0.get(r7)
            kotlinx.coroutines.ChildHandle r1 = (kotlinx.coroutines.ChildHandle) r1
            if (r1 == 0) goto L14
            r1.dispose()
            kotlinx.coroutines.NonDisposableHandle r1 = kotlinx.coroutines.NonDisposableHandle.INSTANCE
            kotlinx.coroutines.ChildHandle r1 = (kotlinx.coroutines.ChildHandle) r1
            r0.set(r7, r1)
        L14:
            boolean r0 = r9 instanceof kotlinx.coroutines.CompletedExceptionally
            r1 = 0
            if (r0 == 0) goto L1c
            kotlinx.coroutines.CompletedExceptionally r9 = (kotlinx.coroutines.CompletedExceptionally) r9
            goto L1d
        L1c:
            r9 = r1
        L1d:
            if (r9 == 0) goto L22
            java.lang.Throwable r9 = r9.FlutterError
            goto L23
        L22:
            r9 = r1
        L23:
            boolean r0 = r8 instanceof kotlinx.coroutines.JobNode
            java.lang.String r2 = " for "
            java.lang.String r3 = "Exception in completion handler "
            if (r0 == 0) goto L50
            r0 = r8
            kotlinx.coroutines.JobNode r0 = (kotlinx.coroutines.JobNode) r0     // Catch: java.lang.Throwable -> L32
            r0.FlutterError(r9)     // Catch: java.lang.Throwable -> L32
            return
        L32:
            r9 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            r0.append(r8)
            r0.append(r2)
            r0.append(r7)
            kotlinx.coroutines.CompletionHandlerException r8 = new kotlinx.coroutines.CompletionHandlerException
            java.lang.String r0 = r0.toString()
            r8.<init>(r0, r9)
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            r7.a_(r8)
            return
        L50:
            kotlinx.coroutines.NodeList r8 = r8.getIsEnabledMessageCompanion()
            if (r8 == 0) goto Lc4
            kotlinx.coroutines.internal.LockFreeLinkedListHead r8 = (kotlinx.coroutines.internal.LockFreeLinkedListHead) r8
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.internal.LockFreeLinkedListNode.ColorUtils
        L5a:
            java.lang.Object r4 = r0.get(r8)
            boolean r5 = r4 instanceof kotlinx.coroutines.internal.OpDescriptor
            if (r5 != 0) goto Lbe
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4, r0)
            kotlinx.coroutines.internal.LockFreeLinkedListNode r4 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r4
        L69:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r8)
            if (r0 != 0) goto Lb6
            boolean r0 = r4 instanceof kotlinx.coroutines.JobNode
            if (r0 == 0) goto L9f
            r0 = r4
            kotlinx.coroutines.JobNode r0 = (kotlinx.coroutines.JobNode) r0
            r0.FlutterError(r9)     // Catch: java.lang.Throwable -> L7a
            goto L9f
        L7a:
            r5 = move-exception
            r6 = r1
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            if (r6 == 0) goto L85
            kotlin.ExceptionsKt.addSuppressed(r6, r5)
            if (r6 != 0) goto L9f
        L85:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r0)
            r1.append(r2)
            r1.append(r7)
            kotlinx.coroutines.CompletionHandlerException r0 = new kotlinx.coroutines.CompletionHandlerException
            java.lang.String r1 = r1.toString()
            r0.<init>(r1, r5)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto La0
        L9f:
            r0 = r1
        La0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = kotlinx.coroutines.internal.LockFreeLinkedListNode.ColorUtils
        La2:
            java.lang.Object r1 = r5.get(r4)
            boolean r6 = r1 instanceof kotlinx.coroutines.internal.OpDescriptor
            if (r6 != 0) goto Lb0
            kotlinx.coroutines.internal.LockFreeLinkedListNode r4 = kotlinx.coroutines.internal.LockFreeLinkedListKt.IsEnabledMessage(r1)
            r1 = r0
            goto L69
        Lb0:
            kotlinx.coroutines.internal.OpDescriptor r1 = (kotlinx.coroutines.internal.OpDescriptor) r1
            r1.IsEnabledMessageCompanion(r4)
            goto La2
        Lb6:
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            if (r1 == 0) goto Lc4
            r7.a_(r1)
            goto Lc4
        Lbe:
            kotlinx.coroutines.internal.OpDescriptor r4 = (kotlinx.coroutines.internal.OpDescriptor) r4
            r4.IsEnabledMessageCompanion(r8)
            goto L5a
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport.IsEnabledMessage(kotlinx.coroutines.Incomplete, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0062 A[LOOP:2: B:57:0x0054->B:60:0x0062, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(kotlinx.coroutines.NodeList r6, java.lang.Throwable r7) throws java.lang.Throwable {
        /*
            r5 = this;
            r5.ToggleMessageCompanion(r7)
            kotlinx.coroutines.internal.LockFreeLinkedListHead r6 = (kotlinx.coroutines.internal.LockFreeLinkedListHead) r6
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = kotlinx.coroutines.internal.LockFreeLinkedListNode.ColorUtils
        L7:
            java.lang.Object r1 = r0.get(r6)
            boolean r2 = r1 instanceof kotlinx.coroutines.internal.OpDescriptor
            if (r2 != 0) goto L73
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            kotlinx.coroutines.internal.LockFreeLinkedListNode r1 = (kotlinx.coroutines.internal.LockFreeLinkedListNode) r1
            r0 = 0
        L17:
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r2 != 0) goto L68
            boolean r2 = r1 instanceof kotlinx.coroutines.JobCancellingNode
            if (r2 == 0) goto L51
            r2 = r1
            kotlinx.coroutines.JobNode r2 = (kotlinx.coroutines.JobNode) r2
            r2.FlutterError(r7)     // Catch: java.lang.Throwable -> L28
            goto L51
        L28:
            r3 = move-exception
            r4 = r0
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            if (r4 == 0) goto L33
            kotlin.ExceptionsKt.addSuppressed(r4, r3)
            if (r4 != 0) goto L51
        L33:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "Exception in completion handler "
            r0.<init>(r4)
            r0.append(r2)
            java.lang.String r2 = " for "
            r0.append(r2)
            r0.append(r5)
            kotlinx.coroutines.CompletionHandlerException r2 = new kotlinx.coroutines.CompletionHandlerException
            java.lang.String r0 = r0.toString()
            r2.<init>(r0, r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L52
        L51:
            r2 = r0
        L52:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = kotlinx.coroutines.internal.LockFreeLinkedListNode.ColorUtils
        L54:
            java.lang.Object r0 = r3.get(r1)
            boolean r4 = r0 instanceof kotlinx.coroutines.internal.OpDescriptor
            if (r4 != 0) goto L62
            kotlinx.coroutines.internal.LockFreeLinkedListNode r1 = kotlinx.coroutines.internal.LockFreeLinkedListKt.IsEnabledMessage(r0)
            r0 = r2
            goto L17
        L62:
            kotlinx.coroutines.internal.OpDescriptor r0 = (kotlinx.coroutines.internal.OpDescriptor) r0
            r0.IsEnabledMessageCompanion(r1)
            goto L54
        L68:
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            if (r0 == 0) goto L6f
            r5.a_(r0)
        L6f:
            r5.ColorUtilsCompanion(r7)
            return
        L73:
            kotlinx.coroutines.internal.OpDescriptor r1 = (kotlinx.coroutines.internal.OpDescriptor) r1
            r1.IsEnabledMessageCompanion(r6)
            goto L7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport.ColorUtilsCompanion(kotlinx.coroutines.NodeList, java.lang.Throwable):void");
    }

    private final boolean ColorUtilsCompanion(Throwable th) {
        if (V_()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        ChildHandle childHandle = (ChildHandle) IsEnabledMessageCompanion.get(this);
        return (childHandle == null || childHandle == NonDisposableHandle.INSTANCE) ? z : childHandle.ColorUtils(th) || z;
    }

    private final int ToggleMessage(Object obj) {
        if (!(obj instanceof Empty)) {
            if (!(obj instanceof InactiveNodeList)) {
                return 0;
            }
            if (!AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(ColorUtils, this, obj, ((InactiveNodeList) obj).IsEnabledMessageCompanion)) {
                return -1;
            }
            WakelockPlusApiCompanioncodec2();
            return 1;
        }
        if (((Empty) obj).ColorUtils) {
            return 0;
        }
        if (!AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(ColorUtils, this, obj, JobSupportKt.IsEnabledMessageCompanion)) {
            return -1;
        }
        WakelockPlusApiCompanioncodec2();
        return 1;
    }

    @Override // kotlinx.coroutines.Job
    public final CancellationException getCancellationException() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
        while (true) {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof OpDescriptor)) {
                break;
            }
            ((OpDescriptor) obj).IsEnabledMessageCompanion(this);
        }
        if (!(obj instanceof Finishing)) {
            if (obj instanceof Incomplete) {
                StringBuilder sb = new StringBuilder("Job is still new or active: ");
                sb.append(this);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (!(obj instanceof CompletedExceptionally)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(DebugStringsKt.FlutterError(this));
                sb2.append(" has completed normally");
                return new JobCancellationException(sb2.toString(), null, this);
            }
            return ColorUtils(((CompletedExceptionally) obj).FlutterError, null);
        }
        Throwable th = (Throwable) Finishing.ColorUtilsCompanion.get((Finishing) obj);
        if (th != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(DebugStringsKt.FlutterError(this));
            sb3.append(" is cancelling");
            CancellationException cancellationExceptionColorUtils = ColorUtils(th, sb3.toString());
            if (cancellationExceptionColorUtils != null) {
                return cancellationExceptionColorUtils;
            }
        }
        StringBuilder sb4 = new StringBuilder("Job is still new or active: ");
        sb4.append(this);
        throw new IllegalStateException(sb4.toString().toString());
    }

    public CancellationException ColorUtils(Throwable th, String str) {
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (str == null) {
            str = FlutterError();
        }
        return new JobCancellationException(str, th, this);
    }

    protected final Throwable Y_() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
        while (true) {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof OpDescriptor)) {
                break;
            }
            ((OpDescriptor) obj).IsEnabledMessageCompanion(this);
        }
        if (!(obj instanceof Finishing)) {
            if (obj instanceof Incomplete) {
                StringBuilder sb = new StringBuilder("Job is still new or active: ");
                sb.append(this);
                throw new IllegalStateException(sb.toString().toString());
            }
            if (obj instanceof CompletedExceptionally) {
                return ((CompletedExceptionally) obj).FlutterError;
            }
            return null;
        }
        Throwable th = (Throwable) Finishing.ColorUtilsCompanion.get((Finishing) obj);
        if (th != null) {
            return th;
        }
        StringBuilder sb2 = new StringBuilder("Job is still new or active: ");
        sb2.append(this);
        throw new IllegalStateException(sb2.toString().toString());
    }

    protected final boolean ToggleMessageCompanion() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
        while (true) {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof OpDescriptor)) {
                break;
            }
            ((OpDescriptor) obj).IsEnabledMessageCompanion(this);
        }
        if (obj instanceof CompletedExceptionally) {
            if (CompletedExceptionally.IsEnabledMessageCompanion.get((CompletedExceptionally) obj) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlinx.coroutines.Job
    public final DisposableHandle invokeOnCompletion(Function1<? super Throwable, Unit> handler) {
        return invokeOnCompletion(false, true, handler);
    }

    private final boolean ColorUtils(final Object obj, NodeList nodeList, JobNode jobNode) {
        char c;
        NodeList nodeList2 = nodeList;
        final JobNode jobNode2 = jobNode;
        LockFreeLinkedListNode.CondAddOp condAddOp = new LockFreeLinkedListNode.CondAddOp(jobNode2) { // from class: kotlinx.coroutines.JobSupport$addLastAtomic$$inlined$addLastIf$1
            @Override // kotlinx.coroutines.internal.AtomicOp
            public final /* synthetic */ Object ColorUtils(LockFreeLinkedListNode lockFreeLinkedListNode) {
                Object obj2;
                JobSupport jobSupport = this;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = JobSupport.ColorUtils;
                while (true) {
                    obj2 = atomicReferenceFieldUpdater.get(jobSupport);
                    if (!(obj2 instanceof OpDescriptor)) {
                        break;
                    }
                    ((OpDescriptor) obj2).IsEnabledMessageCompanion(jobSupport);
                }
                if (obj2 == obj) {
                    return null;
                }
                return LockFreeLinkedListKt.ColorUtilsCompanion();
            }
        };
        do {
            LockFreeLinkedListNode lockFreeLinkedListNodeMessages_gKt = nodeList2.Messages_gKt();
            if (lockFreeLinkedListNodeMessages_gKt == null) {
                lockFreeLinkedListNodeMessages_gKt = LockFreeLinkedListNode.FlutterError((LockFreeLinkedListNode) LockFreeLinkedListNode.WakelockPlusApiCompanion.get(nodeList2));
            }
            LockFreeLinkedListNode.WakelockPlusApiCompanion.lazySet(jobNode2, lockFreeLinkedListNodeMessages_gKt);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = LockFreeLinkedListNode.ColorUtils;
            atomicReferenceFieldUpdater.lazySet(jobNode2, nodeList2);
            condAddOp.ColorUtilsCompanion = nodeList2;
            if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReferenceFieldUpdater, lockFreeLinkedListNodeMessages_gKt, nodeList2, condAddOp)) {
                c = condAddOp.IsEnabledMessageCompanion(lockFreeLinkedListNodeMessages_gKt) == null ? (char) 1 : (char) 2;
            } else {
                c = 0;
            }
            if (c == 1) {
                return true;
            }
        } while (c != 2);
        return false;
    }

    private final void FlutterError(JobNode jobNode) {
        jobNode.IsEnabledMessage(new NodeList());
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = LockFreeLinkedListNode.ColorUtils;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(jobNode);
            if (obj instanceof OpDescriptor) {
                ((OpDescriptor) obj).IsEnabledMessageCompanion(jobNode);
            } else {
                AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(ColorUtils, this, jobNode, LockFreeLinkedListKt.IsEnabledMessage(obj));
                return;
            }
        }
    }

    @Override // kotlinx.coroutines.Job
    public final SelectClause0 getOnJoin() {
        JobSupport$onJoin$1 jobSupport$onJoin$1 = JobSupport$onJoin$1.FlutterError;
        Intrinsics.checkNotNull(jobSupport$onJoin$1, "");
        return new SelectClause0Impl(this, (Function3) TypeIntrinsics.beforeCheckcastToFunctionOfArity(jobSupport$onJoin$1, 3), null, 4, null);
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lkotlinx/coroutines/JobSupport$SelectOnJoinCompletionHandler;", "Lkotlinx/coroutines/JobNode;", "Lkotlinx/coroutines/selects/SelectInstance;", "p0", "<init>", "(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/selects/SelectInstance;)V", "", "", "FlutterError", "(Ljava/lang/Throwable;)V", "Lkotlinx/coroutines/selects/SelectInstance;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class SelectOnJoinCompletionHandler extends JobNode {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final SelectInstance<?> ColorUtils;

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(Throwable th) {
            this.ColorUtils.ColorUtilsCompanion(JobSupport.this, Unit.INSTANCE);
            return Unit.INSTANCE;
        }

        public SelectOnJoinCompletionHandler(SelectInstance<?> selectInstance) {
            this.ColorUtils = selectInstance;
        }

        @Override // kotlinx.coroutines.CompletionHandlerBase
        public final void FlutterError(Throwable p0) {
            this.ColorUtils.ColorUtilsCompanion(JobSupport.this, Unit.INSTANCE);
        }
    }

    public void ColorUtils(Throwable th) throws Throwable {
        WakelockPlusApiCompanion((Object) th);
    }

    @Override // kotlinx.coroutines.ChildJob
    public final void IsEnabledMessage(ParentJob parentJob) throws Throwable {
        WakelockPlusApiCompanion(parentJob);
    }

    public boolean Messages_gKt(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return WakelockPlusApiCompanion((Object) th) && getIsEnabledMessageCompanion();
    }

    public final boolean IsEnabledMessage(Throwable th) {
        return WakelockPlusApiCompanion((Object) th);
    }

    public final boolean WakelockPlusApiCompanion(Object obj) throws Throwable {
        Object objFlutterError = JobSupportKt.ColorUtils;
        if (S_() && (objFlutterError = ColorUtilsCompanion(obj)) == JobSupportKt.FlutterError) {
            return true;
        }
        if (objFlutterError == JobSupportKt.ColorUtils) {
            objFlutterError = FlutterError(obj);
        }
        if (objFlutterError == JobSupportKt.ColorUtils || objFlutterError == JobSupportKt.FlutterError) {
            return true;
        }
        if (objFlutterError == JobSupportKt.WakelockPlusApiCompanion) {
            return false;
        }
        ColorUtils(objFlutterError);
        return true;
    }

    @Override // kotlinx.coroutines.ParentJob
    public final CancellationException X_() {
        Object obj;
        Throwable th;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
        while (true) {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof OpDescriptor)) {
                break;
            }
            ((OpDescriptor) obj).IsEnabledMessageCompanion(this);
        }
        if (!(obj instanceof Finishing)) {
            if (obj instanceof CompletedExceptionally) {
                th = ((CompletedExceptionally) obj).FlutterError;
            } else {
                if (obj instanceof Incomplete) {
                    StringBuilder sb = new StringBuilder("Cannot be cancelling child in this state: ");
                    sb.append(obj);
                    throw new IllegalStateException(sb.toString().toString());
                }
                th = null;
            }
        } else {
            th = (Throwable) Finishing.ColorUtilsCompanion.get((Finishing) obj);
        }
        CancellationException cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        StringBuilder sb2 = new StringBuilder("Parent job is ");
        sb2.append(WakelockPlusApi(obj));
        return new JobCancellationException(sb2.toString(), th, this);
    }

    private final Throwable IsEnabledMessage(Object obj) {
        if (obj == null || (obj instanceof Throwable)) {
            Throwable th = (Throwable) obj;
            return th == null ? new JobCancellationException(FlutterError(), null, this) : th;
        }
        Intrinsics.checkNotNull(obj, "");
        return ((ParentJob) obj).X_();
    }

    private final NodeList ColorUtilsCompanion(Incomplete incomplete) {
        NodeList isEnabledMessage = incomplete.getIsEnabledMessageCompanion();
        if (isEnabledMessage != null) {
            return isEnabledMessage;
        }
        if (incomplete instanceof Empty) {
            return new NodeList();
        }
        if (incomplete instanceof JobNode) {
            FlutterError((JobNode) incomplete);
            return null;
        }
        StringBuilder sb = new StringBuilder("State should have list: ");
        sb.append(incomplete);
        throw new IllegalStateException(sb.toString().toString());
    }

    private final Object IsEnabledMessage(Object obj, Object obj2) {
        if (obj instanceof Incomplete) {
            if ((!(obj instanceof Empty) && !(obj instanceof JobNode)) || (obj instanceof ChildHandleNode) || (obj2 instanceof CompletedExceptionally)) {
                return IsEnabledMessageCompanion((Incomplete) obj, obj2);
            }
            return ColorUtilsCompanion((Incomplete) obj, obj2) ? obj2 : JobSupportKt.ColorUtilsCompanion;
        }
        return JobSupportKt.ColorUtils;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object IsEnabledMessageCompanion(Incomplete incomplete, Object obj) throws Throwable {
        NodeList nodeListColorUtilsCompanion = ColorUtilsCompanion(incomplete);
        if (nodeListColorUtilsCompanion != null) {
            ChildHandleNode childHandleNodeIsEnabledMessageCompanion = null;
            Finishing finishing = incomplete instanceof Finishing ? (Finishing) incomplete : null;
            if (finishing == null) {
                finishing = new Finishing(nodeListColorUtilsCompanion, null);
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            synchronized (finishing) {
                if (Finishing.IsEnabledMessageCompanion.get(finishing) == 0) {
                    Finishing.IsEnabledMessageCompanion.set(finishing, 1);
                    if (finishing == incomplete || AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(ColorUtils, this, incomplete, finishing)) {
                        if (DebugKt.IsEnabledMessage()) {
                            if (!(!(Finishing.FlutterError.get(finishing) == JobSupportKt.Messages_gKt))) {
                                throw new AssertionError();
                            }
                        }
                        boolean z = ((Throwable) Finishing.ColorUtilsCompanion.get(finishing)) != null;
                        CompletedExceptionally completedExceptionally = obj instanceof CompletedExceptionally ? (CompletedExceptionally) obj : null;
                        if (completedExceptionally != null) {
                            finishing.IsEnabledMessageCompanion(completedExceptionally.FlutterError);
                        }
                        objectRef.element = true ^ z ? (Throwable) Finishing.ColorUtilsCompanion.get(finishing) : 0;
                        Unit unit = Unit.INSTANCE;
                        Throwable th = (Throwable) objectRef.element;
                        if (th != null) {
                            ColorUtilsCompanion(nodeListColorUtilsCompanion, th);
                        }
                        ChildHandleNode childHandleNode = incomplete instanceof ChildHandleNode ? (ChildHandleNode) incomplete : null;
                        if (childHandleNode == null) {
                            NodeList isEnabledMessage = incomplete.getIsEnabledMessageCompanion();
                            if (isEnabledMessage != null) {
                                childHandleNodeIsEnabledMessageCompanion = IsEnabledMessageCompanion((LockFreeLinkedListNode) isEnabledMessage);
                            }
                        } else {
                            childHandleNodeIsEnabledMessageCompanion = childHandleNode;
                        }
                        if (childHandleNodeIsEnabledMessageCompanion != null && IsEnabledMessage(finishing, childHandleNodeIsEnabledMessageCompanion, obj)) {
                            return JobSupportKt.FlutterError;
                        }
                        return FlutterError(finishing, obj);
                    }
                    return JobSupportKt.ColorUtilsCompanion;
                }
                return JobSupportKt.ColorUtils;
            }
        }
        return JobSupportKt.ColorUtilsCompanion;
    }

    private final boolean IsEnabledMessage(Finishing finishing, ChildHandleNode childHandleNode, Object obj) {
        while (Job.DefaultImpls.IsEnabledMessage(childHandleNode.FlutterError, false, false, new ChildCompletion(this, finishing, childHandleNode, obj), 1) == NonDisposableHandle.INSTANCE) {
            childHandleNode = IsEnabledMessageCompanion((LockFreeLinkedListNode) childHandleNode);
            if (childHandleNode == null) {
                return false;
            }
        }
        return true;
    }

    private static ChildHandleNode IsEnabledMessageCompanion(LockFreeLinkedListNode lockFreeLinkedListNode) {
        Object obj;
        while (lockFreeLinkedListNode.ColorUtils()) {
            LockFreeLinkedListNode lockFreeLinkedListNodeMessages_gKt = lockFreeLinkedListNode.Messages_gKt();
            lockFreeLinkedListNode = lockFreeLinkedListNodeMessages_gKt == null ? LockFreeLinkedListNode.FlutterError((LockFreeLinkedListNode) LockFreeLinkedListNode.WakelockPlusApiCompanion.get(lockFreeLinkedListNode)) : lockFreeLinkedListNodeMessages_gKt;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = LockFreeLinkedListNode.ColorUtils;
            while (true) {
                obj = atomicReferenceFieldUpdater.get(lockFreeLinkedListNode);
                if (!(obj instanceof OpDescriptor)) {
                    break;
                }
                ((OpDescriptor) obj).IsEnabledMessageCompanion(lockFreeLinkedListNode);
            }
            lockFreeLinkedListNode = LockFreeLinkedListKt.IsEnabledMessage(obj);
            if (!lockFreeLinkedListNode.ColorUtils()) {
                if (lockFreeLinkedListNode instanceof ChildHandleNode) {
                    return (ChildHandleNode) lockFreeLinkedListNode;
                }
                if (lockFreeLinkedListNode instanceof NodeList) {
                    return null;
                }
            }
        }
    }

    @Override // kotlinx.coroutines.Job
    public final Sequence<Job> getChildren() {
        return SequencesKt.sequence(new JobSupport$children$1(this, null));
    }

    @Override // kotlinx.coroutines.Job
    public final ChildHandle attachChild(ChildJob child) {
        DisposableHandle disposableHandleIsEnabledMessage = Job.DefaultImpls.IsEnabledMessage(this, true, false, new ChildHandleNode(child), 2);
        Intrinsics.checkNotNull(disposableHandleIsEnabledMessage, "");
        return (ChildHandle) disposableHandleIsEnabledMessage;
    }

    public void a_(Throwable th) throws Throwable {
        throw th;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(ColorUtils());
        sb2.append('{');
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof OpDescriptor) {
                ((OpDescriptor) obj).IsEnabledMessageCompanion(this);
            } else {
                sb2.append(WakelockPlusApi(obj));
                sb2.append('}');
                sb.append(sb2.toString());
                sb.append('@');
                sb.append(DebugStringsKt.IsEnabledMessage(this));
                return sb.toString();
            }
        }
    }

    public String ColorUtils() {
        return DebugStringsKt.FlutterError(this);
    }

    private static String WakelockPlusApi(Object obj) {
        if (obj instanceof Finishing) {
            Finishing finishing = (Finishing) obj;
            if (((Throwable) Finishing.ColorUtilsCompanion.get(finishing)) != null) {
                return "Cancelling";
            }
            if (Finishing.IsEnabledMessageCompanion.get(finishing) != 0) {
                return "Completing";
            }
        } else {
            if (!(obj instanceof Incomplete)) {
                return obj instanceof CompletedExceptionally ? "Cancelled" : "Completed";
            }
            if (!((Incomplete) obj).getColorUtils()) {
                return "New";
            }
        }
        return "Active";
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000e\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\tJ\u0018\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\t0&j\b\u0012\u0004\u0012\u00020\t`'H\u0002J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\t0)2\b\u0010*\u001a\u0004\u0018\u00010\tJ\b\u0010+\u001a\u00020,H\u0016R\u0011\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\fX\u0082\u0004R\t\u0010\r\u001a\u00020\u000eX\u0082\u0004R\u0011\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\fX\u0082\u0004R(\u0010\u0011\u001a\u0004\u0018\u00010\u00012\b\u0010\u0010\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0018\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0017R$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0017\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR(\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\t8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006-"}, d2 = {"Lkotlinx/coroutines/JobSupport$Finishing;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "Lkotlinx/coroutines/Incomplete;", "list", "Lkotlinx/coroutines/NodeList;", "isCompleting", "", "rootCause", "", "(Lkotlinx/coroutines/NodeList;ZLjava/lang/Throwable;)V", "_exceptionsHolder", "Lkotlinx/atomicfu/AtomicRef;", "_isCompleting", "Lkotlinx/atomicfu/AtomicBoolean;", "_rootCause", "value", "exceptionsHolder", "getExceptionsHolder", "()Ljava/lang/Object;", "setExceptionsHolder", "(Ljava/lang/Object;)V", "isActive", "()Z", "isCancelling", "setCompleting", "(Z)V", "isSealed", "getList", "()Lkotlinx/coroutines/NodeList;", "getRootCause", "()Ljava/lang/Throwable;", "setRootCause", "(Ljava/lang/Throwable;)V", "addExceptionLocked", "", Constants.EXCEPTION, "allocateList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "sealLocked", "", "proposedException", "toString", "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Finishing implements Incomplete {
        final NodeList IsEnabledMessage;

        @Volatile
        private volatile Object _exceptionsHolder;

        @Volatile
        private volatile int _isCompleting = 0;

        @Volatile
        private volatile Object _rootCause;
        static final AtomicIntegerFieldUpdater IsEnabledMessageCompanion = AtomicIntegerFieldUpdater.newUpdater(Finishing.class, "_isCompleting");
        static final AtomicReferenceFieldUpdater ColorUtilsCompanion = AtomicReferenceFieldUpdater.newUpdater(Finishing.class, Object.class, "_rootCause");
        static final AtomicReferenceFieldUpdater FlutterError = AtomicReferenceFieldUpdater.newUpdater(Finishing.class, Object.class, "_exceptionsHolder");

        public Finishing(NodeList nodeList, Throwable th) {
            this.IsEnabledMessage = nodeList;
            this._rootCause = th;
        }

        @Override // kotlinx.coroutines.Incomplete
        /* JADX INFO: renamed from: T_ */
        public final boolean getColorUtils() {
            return ((Throwable) ColorUtilsCompanion.get(this)) == null;
        }

        public final void IsEnabledMessageCompanion(Throwable th) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtilsCompanion;
            Throwable th2 = (Throwable) atomicReferenceFieldUpdater.get(this);
            if (th2 == null) {
                atomicReferenceFieldUpdater.set(this, th);
                return;
            }
            if (th == th2) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = FlutterError;
            Object obj = atomicReferenceFieldUpdater2.get(this);
            if (obj != null) {
                if (!(obj instanceof Throwable)) {
                    if (obj instanceof ArrayList) {
                        ((ArrayList) obj).add(th);
                        return;
                    } else {
                        StringBuilder sb = new StringBuilder("State is ");
                        sb.append(obj);
                        throw new IllegalStateException(sb.toString().toString());
                    }
                }
                if (th == obj) {
                    return;
                }
                ArrayList arrayList = new ArrayList(4);
                arrayList.add(obj);
                arrayList.add(th);
                atomicReferenceFieldUpdater2.set(this, arrayList);
                return;
            }
            atomicReferenceFieldUpdater2.set(this, th);
        }

        static ArrayList<Throwable> IsEnabledMessage() {
            return new ArrayList<>(4);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Finishing[cancelling=");
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtilsCompanion;
            sb.append(((Throwable) atomicReferenceFieldUpdater.get(this)) != null);
            sb.append(", completing=");
            sb.append(IsEnabledMessageCompanion.get(this) != 0);
            sb.append(", rootCause=");
            sb.append((Throwable) atomicReferenceFieldUpdater.get(this));
            sb.append(", exceptions=");
            sb.append(FlutterError.get(this));
            sb.append(", list=");
            sb.append(this.IsEnabledMessage);
            sb.append(']');
            return sb.toString();
        }

        @Override // kotlinx.coroutines.Incomplete
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final NodeList getIsEnabledMessageCompanion() {
            return this.IsEnabledMessage;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018"}, d2 = {"Lkotlinx/coroutines/JobSupport$ChildCompletion;", "Lkotlinx/coroutines/JobNode;", "Lkotlinx/coroutines/JobSupport;", "p0", "Lkotlinx/coroutines/JobSupport$Finishing;", "p1", "Lkotlinx/coroutines/ChildHandleNode;", "p2", "", "p3", "<init>", "(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/JobSupport$Finishing;Lkotlinx/coroutines/ChildHandleNode;Ljava/lang/Object;)V", "", "", "FlutterError", "(Ljava/lang/Throwable;)V", "ColorUtilsCompanion", "Lkotlinx/coroutines/ChildHandleNode;", "IsEnabledMessage", "Lkotlinx/coroutines/JobSupport;", "IsEnabledMessageCompanion", "Ljava/lang/Object;", "ColorUtils", "Messages_gKt", "Lkotlinx/coroutines/JobSupport$Finishing;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class ChildCompletion extends JobNode {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final ChildHandleNode IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final Object ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final JobSupport IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        private final Finishing ColorUtilsCompanion;

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(Throwable th) {
            JobSupport.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils);
            return Unit.INSTANCE;
        }

        public ChildCompletion(JobSupport jobSupport, Finishing finishing, ChildHandleNode childHandleNode, Object obj) {
            this.IsEnabledMessageCompanion = jobSupport;
            this.ColorUtilsCompanion = finishing;
            this.IsEnabledMessage = childHandleNode;
            this.ColorUtils = obj;
        }

        @Override // kotlinx.coroutines.CompletionHandlerBase
        public final void FlutterError(Throwable p0) {
            JobSupport.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010"}, d2 = {"Lkotlinx/coroutines/JobSupport$AwaitContinuation;", "T", "Lkotlinx/coroutines/CancellableContinuationImpl;", "Lkotlin/coroutines/Continuation;", "p0", "Lkotlinx/coroutines/JobSupport;", "p1", "<init>", "(Lkotlin/coroutines/Continuation;Lkotlinx/coroutines/JobSupport;)V", "Lkotlinx/coroutines/Job;", "", "FlutterError", "(Lkotlinx/coroutines/Job;)Ljava/lang/Throwable;", "", "WakelockPlusApiCompanion", "()Ljava/lang/String;", "Lkotlinx/coroutines/JobSupport;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class AwaitContinuation<T> extends CancellableContinuationImpl<T> {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final JobSupport ColorUtils;

        public AwaitContinuation(Continuation<? super T> continuation, JobSupport jobSupport) {
            super(continuation, 1);
            this.ColorUtils = jobSupport;
        }

        @Override // kotlinx.coroutines.CancellableContinuationImpl
        public final Throwable FlutterError(Job p0) {
            Object obj;
            JobSupport jobSupport = this.ColorUtils;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = JobSupport.ColorUtils;
            while (true) {
                obj = atomicReferenceFieldUpdater.get(jobSupport);
                if (!(obj instanceof OpDescriptor)) {
                    break;
                }
                ((OpDescriptor) obj).IsEnabledMessageCompanion(jobSupport);
            }
            if (obj instanceof Finishing) {
                Throwable th = (Throwable) Finishing.ColorUtilsCompanion.get((Finishing) obj);
                if (th != null) {
                    return th;
                }
            }
            return obj instanceof CompletedExceptionally ? ((CompletedExceptionally) obj).FlutterError : p0.getCancellationException();
        }

        @Override // kotlinx.coroutines.CancellableContinuationImpl
        protected final String WakelockPlusApiCompanion() {
            return "AwaitContinuation";
        }
    }

    public final Throwable R_() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
        while (true) {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof OpDescriptor)) {
                break;
            }
            ((OpDescriptor) obj).IsEnabledMessageCompanion(this);
        }
        if (!(!(obj instanceof Incomplete))) {
            throw new IllegalStateException("This job has not completed yet".toString());
        }
        CompletedExceptionally completedExceptionally = obj instanceof CompletedExceptionally ? (CompletedExceptionally) obj : null;
        if (completedExceptionally != null) {
            return completedExceptionally.FlutterError;
        }
        return null;
    }

    public final Object WakelockPlusApi() throws Throwable {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
        while (true) {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof OpDescriptor)) {
                break;
            }
            ((OpDescriptor) obj).IsEnabledMessageCompanion(this);
        }
        if (!(!(obj instanceof Incomplete))) {
            throw new IllegalStateException("This job has not completed yet".toString());
        }
        if (obj instanceof CompletedExceptionally) {
            throw ((CompletedExceptionally) obj).FlutterError;
        }
        return JobSupportKt.ColorUtilsCompanion(obj);
    }

    protected final Object ColorUtilsCompanion(Continuation<Object> continuation) throws Throwable {
        Object obj;
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
            while (true) {
                obj = atomicReferenceFieldUpdater.get(this);
                if (!(obj instanceof OpDescriptor)) {
                    break;
                }
                ((OpDescriptor) obj).IsEnabledMessageCompanion(this);
            }
            if (!(obj instanceof Incomplete)) {
                if (obj instanceof CompletedExceptionally) {
                    Throwable th = ((CompletedExceptionally) obj).FlutterError;
                    if (DebugKt.ColorUtilsCompanion() && (continuation instanceof CoroutineStackFrame)) {
                        throw StackTraceRecoveryKt.ColorUtilsCompanion(th, (CoroutineStackFrame) continuation);
                    }
                    throw th;
                }
                return JobSupportKt.ColorUtilsCompanion(obj);
            }
        } while (ToggleMessage(obj) < 0);
        AwaitContinuation awaitContinuation = new AwaitContinuation(IntrinsicsKt.intercepted(continuation), this);
        awaitContinuation.WakelockPlusApi();
        CancellableContinuationKt.FlutterError(awaitContinuation, invokeOnCompletion(new ResumeAwaitOnCompletion(awaitContinuation)));
        Object objToggleMessageCompanion = awaitContinuation.ToggleMessageCompanion();
        if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objToggleMessageCompanion;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lkotlinx/coroutines/JobSupport$SelectOnAwaitCompletionHandler;", "Lkotlinx/coroutines/JobNode;", "Lkotlinx/coroutines/selects/SelectInstance;", "p0", "<init>", "(Lkotlinx/coroutines/JobSupport;Lkotlinx/coroutines/selects/SelectInstance;)V", "", "", "FlutterError", "(Ljava/lang/Throwable;)V", "ColorUtilsCompanion", "Lkotlinx/coroutines/selects/SelectInstance;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class SelectOnAwaitCompletionHandler extends JobNode {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final SelectInstance<?> IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(Throwable th) {
            FlutterError(th);
            return Unit.INSTANCE;
        }

        public SelectOnAwaitCompletionHandler(SelectInstance<?> selectInstance) {
            this.IsEnabledMessage = selectInstance;
        }

        @Override // kotlinx.coroutines.CompletionHandlerBase
        public final void FlutterError(Throwable p0) {
            Object objColorUtilsCompanion;
            JobSupport jobSupport = JobSupport.this;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = JobSupport.ColorUtils;
            while (true) {
                objColorUtilsCompanion = atomicReferenceFieldUpdater.get(jobSupport);
                if (!(objColorUtilsCompanion instanceof OpDescriptor)) {
                    break;
                } else {
                    ((OpDescriptor) objColorUtilsCompanion).IsEnabledMessageCompanion(jobSupport);
                }
            }
            if (!(objColorUtilsCompanion instanceof CompletedExceptionally)) {
                objColorUtilsCompanion = JobSupportKt.ColorUtilsCompanion(objColorUtilsCompanion);
            }
            this.IsEnabledMessage.ColorUtilsCompanion(JobSupport.this, objColorUtilsCompanion);
        }
    }

    @Override // kotlinx.coroutines.Job
    public final boolean start() {
        Object obj;
        int iToggleMessage;
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
            while (true) {
                obj = atomicReferenceFieldUpdater.get(this);
                if (!(obj instanceof OpDescriptor)) {
                    break;
                }
                ((OpDescriptor) obj).IsEnabledMessageCompanion(this);
            }
            iToggleMessage = ToggleMessage(obj);
            if (iToggleMessage == 0) {
                return false;
            }
        } while (iToggleMessage != 1);
        return true;
    }

    @Override // kotlinx.coroutines.Job
    public void cancel(CancellationException cause) throws Throwable {
        if (cause == null) {
            cause = new JobCancellationException(FlutterError(), null, this);
        }
        ColorUtils((Throwable) cause);
    }

    private final Object ColorUtilsCompanion(Object obj) {
        Object obj2;
        Object objIsEnabledMessage;
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
            while (true) {
                obj2 = atomicReferenceFieldUpdater.get(this);
                if (!(obj2 instanceof OpDescriptor)) {
                    break;
                }
                ((OpDescriptor) obj2).IsEnabledMessageCompanion(this);
            }
            if (obj2 instanceof Incomplete) {
                if (obj2 instanceof Finishing) {
                    if (Finishing.IsEnabledMessageCompanion.get((Finishing) obj2) != 0) {
                    }
                }
                objIsEnabledMessage = IsEnabledMessage(obj2, new CompletedExceptionally(IsEnabledMessage(obj)));
            }
            return JobSupportKt.ColorUtils;
        } while (objIsEnabledMessage == JobSupportKt.ColorUtilsCompanion);
        return objIsEnabledMessage;
    }

    private final Object FlutterError(Object obj) throws Throwable {
        Object obj2;
        Throwable thIsEnabledMessage = null;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
            while (true) {
                obj2 = atomicReferenceFieldUpdater.get(this);
                if (!(obj2 instanceof OpDescriptor)) {
                    break;
                }
                ((OpDescriptor) obj2).IsEnabledMessageCompanion(this);
            }
            if (!(obj2 instanceof Finishing)) {
                if (obj2 instanceof Incomplete) {
                    if (thIsEnabledMessage == null) {
                        thIsEnabledMessage = IsEnabledMessage(obj);
                    }
                    Incomplete incomplete = (Incomplete) obj2;
                    if (!incomplete.getColorUtils()) {
                        Object objIsEnabledMessage = IsEnabledMessage(obj2, new CompletedExceptionally(thIsEnabledMessage));
                        if (objIsEnabledMessage == JobSupportKt.ColorUtils) {
                            StringBuilder sb = new StringBuilder("Cannot happen in ");
                            sb.append(obj2);
                            throw new IllegalStateException(sb.toString().toString());
                        }
                        if (objIsEnabledMessage != JobSupportKt.ColorUtilsCompanion) {
                            return objIsEnabledMessage;
                        }
                    } else {
                        if (DebugKt.IsEnabledMessage() && !(!(incomplete instanceof Finishing))) {
                            throw new AssertionError();
                        }
                        if (DebugKt.IsEnabledMessage() && !incomplete.getColorUtils()) {
                            throw new AssertionError();
                        }
                        NodeList nodeListColorUtilsCompanion = ColorUtilsCompanion(incomplete);
                        if (nodeListColorUtilsCompanion == null) {
                            continue;
                        } else {
                            if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(ColorUtils, this, incomplete, new Finishing(nodeListColorUtilsCompanion, thIsEnabledMessage))) {
                                ColorUtilsCompanion(nodeListColorUtilsCompanion, thIsEnabledMessage);
                                return JobSupportKt.ColorUtils;
                            }
                        }
                    }
                } else {
                    return JobSupportKt.WakelockPlusApiCompanion;
                }
            } else {
                synchronized (obj2) {
                    if (Finishing.FlutterError.get((Finishing) obj2) != JobSupportKt.Messages_gKt) {
                        boolean z = ((Throwable) Finishing.ColorUtilsCompanion.get((Finishing) obj2)) != null;
                        if (obj != null || !z) {
                            if (thIsEnabledMessage == null) {
                                thIsEnabledMessage = IsEnabledMessage(obj);
                            }
                            ((Finishing) obj2).IsEnabledMessageCompanion(thIsEnabledMessage);
                        }
                        Throwable th = z ^ true ? (Throwable) Finishing.ColorUtilsCompanion.get((Finishing) obj2) : null;
                        if (th != null) {
                            ColorUtilsCompanion(((Finishing) obj2).IsEnabledMessage, th);
                        }
                        return JobSupportKt.ColorUtils;
                    }
                    return JobSupportKt.WakelockPlusApiCompanion;
                }
            }
        }
    }

    public final boolean ToggleMessageCompanion(Object obj) {
        Object obj2;
        Object objIsEnabledMessage;
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
            while (true) {
                obj2 = atomicReferenceFieldUpdater.get(this);
                if (!(obj2 instanceof OpDescriptor)) {
                    break;
                }
                ((OpDescriptor) obj2).IsEnabledMessageCompanion(this);
            }
            objIsEnabledMessage = IsEnabledMessage(obj2, obj);
            if (objIsEnabledMessage == JobSupportKt.ColorUtils) {
                return false;
            }
            if (objIsEnabledMessage == JobSupportKt.FlutterError) {
                return true;
            }
        } while (objIsEnabledMessage == JobSupportKt.ColorUtilsCompanion);
        ColorUtils(objIsEnabledMessage);
        return true;
    }

    public final Object Messages_gKt(Object obj) {
        Object obj2;
        Object objIsEnabledMessage;
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
            while (true) {
                obj2 = atomicReferenceFieldUpdater.get(this);
                if (!(obj2 instanceof OpDescriptor)) {
                    break;
                }
                ((OpDescriptor) obj2).IsEnabledMessageCompanion(this);
            }
            objIsEnabledMessage = IsEnabledMessage(obj2, obj);
            if (objIsEnabledMessage == JobSupportKt.ColorUtils) {
                StringBuilder sb = new StringBuilder("Job ");
                sb.append(this);
                sb.append(" is already complete or completing, but is being completed with ");
                sb.append(obj);
                String string = sb.toString();
                CompletedExceptionally completedExceptionally = obj instanceof CompletedExceptionally ? (CompletedExceptionally) obj : null;
                throw new IllegalStateException(string, completedExceptionally != null ? completedExceptionally.FlutterError : null);
            }
        } while (objIsEnabledMessage == JobSupportKt.ColorUtilsCompanion);
        return objIsEnabledMessage;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(JobSupport jobSupport, Finishing finishing, ChildHandleNode childHandleNode, Object obj) {
        Object obj2;
        if (DebugKt.IsEnabledMessage()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
            while (true) {
                obj2 = atomicReferenceFieldUpdater.get(jobSupport);
                if (!(obj2 instanceof OpDescriptor)) {
                    break;
                } else {
                    ((OpDescriptor) obj2).IsEnabledMessageCompanion(jobSupport);
                }
            }
            if (obj2 != finishing) {
                throw new AssertionError();
            }
        }
        ChildHandleNode childHandleNodeIsEnabledMessageCompanion = IsEnabledMessageCompanion((LockFreeLinkedListNode) childHandleNode);
        if (childHandleNodeIsEnabledMessageCompanion == null || !jobSupport.IsEnabledMessage(finishing, childHandleNodeIsEnabledMessageCompanion, obj)) {
            jobSupport.ColorUtils(jobSupport.FlutterError(finishing, obj));
        }
    }

    public static final /* synthetic */ Object FlutterError(JobSupport jobSupport, Object obj, Object obj2) throws Throwable {
        if (obj2 instanceof CompletedExceptionally) {
            throw ((CompletedExceptionally) obj2).FlutterError;
        }
        return obj2;
    }

    public static final /* synthetic */ void ColorUtilsCompanion(JobSupport jobSupport, SelectInstance selectInstance, Object obj) {
        Object objColorUtilsCompanion;
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
            while (true) {
                objColorUtilsCompanion = atomicReferenceFieldUpdater.get(jobSupport);
                if (!(objColorUtilsCompanion instanceof OpDescriptor)) {
                    break;
                } else {
                    ((OpDescriptor) objColorUtilsCompanion).IsEnabledMessageCompanion(jobSupport);
                }
            }
            if (!(objColorUtilsCompanion instanceof Incomplete)) {
                if (!(objColorUtilsCompanion instanceof CompletedExceptionally)) {
                    objColorUtilsCompanion = JobSupportKt.ColorUtilsCompanion(objColorUtilsCompanion);
                }
                selectInstance.IsEnabledMessage(objColorUtilsCompanion);
                return;
            }
        } while (jobSupport.ToggleMessage(objColorUtilsCompanion) < 0);
        selectInstance.FlutterError(jobSupport.invokeOnCompletion(jobSupport.new SelectOnAwaitCompletionHandler(selectInstance)));
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(JobSupport jobSupport, SelectInstance selectInstance, Object obj) {
        Object obj2;
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
            while (true) {
                obj2 = atomicReferenceFieldUpdater.get(jobSupport);
                if (!(obj2 instanceof OpDescriptor)) {
                    break;
                } else {
                    ((OpDescriptor) obj2).IsEnabledMessageCompanion(jobSupport);
                }
            }
            if (!(obj2 instanceof Incomplete)) {
                selectInstance.IsEnabledMessage(Unit.INSTANCE);
                return;
            }
        } while (jobSupport.ToggleMessage(obj2) < 0);
        selectInstance.FlutterError(jobSupport.invokeOnCompletion(jobSupport.new SelectOnJoinCompletionHandler(selectInstance)));
    }

    @Override // kotlinx.coroutines.Job
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Added since 1.2.0 for binary compatibility with versions <= 1.1.x")
    public /* synthetic */ boolean cancel(Throwable cause) throws Throwable {
        JobCancellationException jobCancellationException;
        if (cause == null || (jobCancellationException = ColorUtils(cause, null)) == null) {
            jobCancellationException = new JobCancellationException(FlutterError(), null, this);
        }
        ColorUtils(jobCancellationException);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x00b7 A[Catch: all -> 0x00ca, TRY_LEAVE, TryCatch #0 {, blocks: (B:171:0x009a, B:175:0x00ab, B:187:0x00c6, B:178:0x00b7, B:183:0x00c1), top: B:214:0x009a }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x00d0 A[SYNTHETIC] */
    @Override // kotlinx.coroutines.Job
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlinx.coroutines.DisposableHandle invokeOnCompletion(boolean r9, boolean r10, kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> r11) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.JobSupport.invokeOnCompletion(boolean, boolean, kotlin.jvm.functions.Function1):kotlinx.coroutines.DisposableHandle");
    }

    @Override // kotlinx.coroutines.Job
    public final Object join(Continuation<? super Unit> continuation) {
        Object obj;
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ColorUtils;
            while (true) {
                obj = atomicReferenceFieldUpdater.get(this);
                if (!(obj instanceof OpDescriptor)) {
                    break;
                }
                ((OpDescriptor) obj).IsEnabledMessageCompanion(this);
            }
            if (!(obj instanceof Incomplete)) {
                JobKt.FlutterError(continuation.getColorUtilsCompanion());
                return Unit.INSTANCE;
            }
        } while (ToggleMessage(obj) < 0);
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.WakelockPlusApi();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        CancellableContinuationKt.FlutterError(cancellableContinuationImpl2, invokeOnCompletion(new ResumeOnCompletion(cancellableContinuationImpl2)));
        Object objToggleMessageCompanion = cancellableContinuationImpl.ToggleMessageCompanion();
        if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        if (objToggleMessageCompanion != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objToggleMessageCompanion = Unit.INSTANCE;
        }
        return objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objToggleMessageCompanion : Unit.INSTANCE;
    }

    public String FlutterError() {
        return "Job was cancelled";
    }
}
