package androidx.compose.runtime;

import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.external.kotlinx.collections.immutable.ExtensionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentSet;
import androidx.compose.runtime.snapshots.MutableSnapshot;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotApplyResult;
import androidx.compose.runtime.tooling.CompositionData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 ¹\u00012\u00020\u0001:\n¹\u0001º\u0001»\u0001¼\u0001½\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010]\u001a\u00020\\2\u0006\u0010^\u001a\u00020\u0007H\u0002J\u0010\u0010_\u001a\u00020\\2\u0006\u0010`\u001a\u00020aH\u0002J\u0006\u0010b\u001a\u00020cJ\u000e\u0010d\u001a\u00020\\H\u0086@¢\u0006\u0002\u0010eJ\u000e\u0010f\u001a\u00020\\H\u0082@¢\u0006\u0002\u0010eJ\u0006\u0010g\u001a\u00020\\J\b\u0010h\u001a\u00020\\H\u0002J\u0006\u0010i\u001a\u00020\\J*\u0010j\u001a\u00020\\2\u0006\u0010^\u001a\u00020\u00072\u0011\u0010k\u001a\r\u0012\u0004\u0012\u00020\\0l¢\u0006\u0002\bmH\u0010¢\u0006\u0004\bn\u0010oJ:\u0010p\u001a\u0002Hq\"\u0004\b\u0000\u0010q2\u0006\u0010^\u001a\u00020\u00072\u000e\u0010r\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010R2\f\u0010s\u001a\b\u0012\u0004\u0012\u0002Hq0lH\u0082\b¢\u0006\u0002\u0010tJ\u0015\u0010u\u001a\u00020\\2\u0006\u0010v\u001a\u00020\u001fH\u0010¢\u0006\u0002\bwJ\u0010\u0010x\u001a\n\u0012\u0004\u0012\u00020\\\u0018\u00010[H\u0002J\b\u0010y\u001a\u00020\\H\u0002J\u0015\u0010z\u001a\u00020\\2\u0006\u0010v\u001a\u00020\u001fH\u0010¢\u0006\u0002\b{J\u0015\u0010|\u001a\u00020\\2\u0006\u0010^\u001a\u00020\u0007H\u0010¢\u0006\u0002\b}J\u0017\u0010~\u001a\u00020\\2\u0007\u0010\u007f\u001a\u00030\u0080\u0001H\u0010¢\u0006\u0003\b\u0081\u0001J\u000f\u0010\u0082\u0001\u001a\u00020\\H\u0086@¢\u0006\u0002\u0010eJ \u0010\u0083\u0001\u001a\u00020\\2\u0006\u0010v\u001a\u00020\u001f2\u0007\u0010\u0084\u0001\u001a\u00020 H\u0010¢\u0006\u0003\b\u0085\u0001J\u0019\u0010\u0086\u0001\u001a\u0004\u0018\u00010 2\u0006\u0010v\u001a\u00020\u001fH\u0010¢\u0006\u0003\b\u0087\u0001J\u0007\u0010\u0088\u0001\u001a\u00020\\J\u0011\u0010\u0089\u0001\u001a\u00020\\2\u0006\u0010^\u001a\u00020\u0007H\u0002J.\u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\r\u0010\u008b\u0001\u001a\b\u0012\u0004\u0012\u00020\u001f0\t2\u000e\u0010r\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010RH\u0002J#\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u00072\u0006\u0010^\u001a\u00020\u00072\u000e\u0010r\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010RH\u0002J0\u0010\u008d\u0001\u001a\u00020\\2\r\u0010\u008e\u0001\u001a\b0\u008f\u0001j\u0003`\u0090\u00012\u000b\b\u0002\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00072\t\b\u0002\u0010\u0092\u0001\u001a\u00020\u0017H\u0002J\u001e\u0010\u0093\u0001\u001a\u000f\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\\0\u0094\u00012\u0006\u0010^\u001a\u00020\u0007H\u0002JV\u0010\u0095\u0001\u001a\u00020\\2D\u0010s\u001a@\b\u0001\u0012\u0005\u0012\u00030\u0097\u0001\u0012\u0017\u0012\u00150\u0098\u0001¢\u0006\u000f\b\u0099\u0001\u0012\n\b\u009a\u0001\u0012\u0005\b\b(\u009b\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\\0\u009c\u0001\u0012\u0006\u0012\u0004\u0018\u00010$0\u0096\u0001¢\u0006\u0003\b\u009d\u0001H\u0082@¢\u0006\u0003\u0010\u009e\u0001J\t\u0010\u009f\u0001\u001a\u00020\u0017H\u0002J \u0010\u009f\u0001\u001a\u00020\\2\u0014\u0010 \u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\\0\u0094\u0001H\u0082\bJ\u001f\u0010¡\u0001\u001a\u00020\\2\u000e\u0010¢\u0001\u001a\t\u0012\u0005\u0012\u00030£\u00010'H\u0010¢\u0006\u0003\b¤\u0001J\u0017\u0010¥\u0001\u001a\u00020\\2\u0006\u0010^\u001a\u00020\u0007H\u0010¢\u0006\u0003\b¦\u0001J\u0012\u0010§\u0001\u001a\u00020\\2\u0007\u0010¨\u0001\u001a\u00020NH\u0002J\u0011\u0010©\u0001\u001a\u00020\\2\u0006\u0010^\u001a\u00020\u0007H\u0002J\u0017\u0010ª\u0001\u001a\u00020\\2\u0006\u0010^\u001a\u00020\u0007H\u0010¢\u0006\u0003\b«\u0001J\u000b\u0010¬\u0001\u001a\u0004\u0018\u000106H\u0002J\u0007\u0010\u00ad\u0001\u001a\u00020\\J\t\u0010®\u0001\u001a\u00020\\H\u0002J$\u0010¯\u0001\u001a\u00020\\2\b\u0010\u009b\u0001\u001a\u00030\u0098\u00012\b\u0010°\u0001\u001a\u00030±\u0001H\u0082@¢\u0006\u0003\u0010²\u0001J\u000f\u0010³\u0001\u001a\u00020\\H\u0086@¢\u0006\u0002\u0010eJ\u0018\u0010´\u0001\u001a\u00020\\2\u0006\u0010I\u001a\u00020\u0003H\u0087@¢\u0006\u0003\u0010µ\u0001J\u0017\u0010¶\u0001\u001a\u00020\\2\u0006\u0010^\u001a\u00020\u0007H\u0010¢\u0006\u0003\b·\u0001J.\u0010¸\u0001\u001a\u000f\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\\0\u0094\u00012\u0006\u0010^\u001a\u00020\u00072\u000e\u0010r\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010RH\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00178PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00178PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0019R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\"\u001a\u001c\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010$0#\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u00060\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\u00020)8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u000e\u0010,\u001a\u00020)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\f0.8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00107\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u00109\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u0019R\u0014\u0010;\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u0019R\u0014\u0010=\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u0019R\u0014\u0010?\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010\u0019R\u0011\u0010A\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\bB\u0010\u0019R\u0014\u0010C\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010\u0019R\u000e\u0010E\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00070\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010I\u001a\u00020\u00038PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bJ\u00102R\u0012\u0010K\u001a\u00060LR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010M\u001a\u0004\u0018\u00010NX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010O\u001a\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010\u0019R\u0014\u0010Q\u001a\b\u0012\u0004\u0012\u00020$0RX\u0082\u000e¢\u0006\u0002\n\u0000R \u0010S\u001a\b\u0012\u0004\u0012\u00020\f0T8FX\u0087\u0004¢\u0006\f\u0012\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u000e\u0010Y\u001a\u00020$X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010Z\u001a\n\u0012\u0004\u0012\u00020\\\u0018\u00010[X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006¾\u0001"}, d2 = {"Landroidx/compose/runtime/Recomposer;", "Landroidx/compose/runtime/CompositionContext;", "effectCoroutineContext", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlin/coroutines/CoroutineContext;)V", "_knownCompositions", "", "Landroidx/compose/runtime/ControlledComposition;", "_knownCompositionsCache", "", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Landroidx/compose/runtime/Recomposer$State;", "broadcastFrameClock", "Landroidx/compose/runtime/BroadcastFrameClock;", "<set-?>", "", "changeCount", "getChangeCount", "()J", "closeCause", "", "collectingParameterInformation", "", "getCollectingParameterInformation$runtime_release", "()Z", "collectingSourceInformation", "getCollectingSourceInformation$runtime_release", "compositionInvalidations", "compositionValueStatesAvailable", "", "Landroidx/compose/runtime/MovableContentStateReference;", "Landroidx/compose/runtime/MovableContentState;", "compositionValuesAwaitingInsert", "compositionValuesRemoved", "Landroidx/compose/runtime/MovableContent;", "", "compositionsAwaitingApply", "compositionsRemoved", "", "compoundHashKey", "", "getCompoundHashKey$runtime_release", "()I", "concurrentCompositionsOutstanding", "currentState", "Lkotlinx/coroutines/flow/StateFlow;", "getCurrentState", "()Lkotlinx/coroutines/flow/StateFlow;", "getEffectCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "effectJob", "Lkotlinx/coroutines/CompletableJob;", "errorState", "Landroidx/compose/runtime/Recomposer$RecomposerErrorState;", "failedCompositions", "frameClockPaused", "hasBroadcastFrameClockAwaiters", "getHasBroadcastFrameClockAwaiters", "hasBroadcastFrameClockAwaitersLocked", "getHasBroadcastFrameClockAwaitersLocked", "hasConcurrentFrameWorkLocked", "getHasConcurrentFrameWorkLocked", "hasFrameWorkLocked", "getHasFrameWorkLocked", "hasPendingWork", "getHasPendingWork", "hasSchedulingWork", "getHasSchedulingWork", "isClosed", "knownCompositions", "getKnownCompositions", "()Ljava/util/List;", "recomposeCoroutineContext", "getRecomposeCoroutineContext$runtime_release", "recomposerInfo", "Landroidx/compose/runtime/Recomposer$RecomposerInfoImpl;", "runnerJob", "Lkotlinx/coroutines/Job;", "shouldKeepRecomposing", "getShouldKeepRecomposing", "snapshotInvalidations", "Landroidx/compose/runtime/collection/IdentityArraySet;", "state", "Lkotlinx/coroutines/flow/Flow;", "getState$annotations", "()V", "getState", "()Lkotlinx/coroutines/flow/Flow;", "stateLock", "workContinuation", "Lkotlinx/coroutines/CancellableContinuation;", "", "addKnownCompositionLocked", "composition", "applyAndCheck", "snapshot", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "asRecomposerInfo", "Landroidx/compose/runtime/RecomposerInfo;", "awaitIdle", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitWorkAvailable", "cancel", "clearKnownCompositionsLocked", "close", "composeInitial", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "composeInitial$runtime_release", "(Landroidx/compose/runtime/ControlledComposition;Lkotlin/jvm/functions/Function2;)V", "composing", "T", "modifiedValues", "block", "(Landroidx/compose/runtime/ControlledComposition;Landroidx/compose/runtime/collection/IdentityArraySet;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "deletedMovableContent", "reference", "deletedMovableContent$runtime_release", "deriveStateLocked", "discardUnusedValues", "insertMovableContent", "insertMovableContent$runtime_release", "invalidate", "invalidate$runtime_release", "invalidateScope", "scope", "Landroidx/compose/runtime/RecomposeScopeImpl;", "invalidateScope$runtime_release", "join", "movableContentStateReleased", "data", "movableContentStateReleased$runtime_release", "movableContentStateResolve", "movableContentStateResolve$runtime_release", "pauseCompositionFrameClock", "performInitialMovableContentInserts", "performInsertValues", "references", "performRecompose", "processCompositionError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "failedInitialComposition", "recoverable", "readObserverOf", "Lkotlin/Function1;", "recompositionRunner", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/runtime/MonotonicFrameClock;", "Lkotlin/ParameterName;", "name", "parentFrameClock", "Lkotlin/coroutines/Continuation;", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordComposerModifications", "onEachInvalidComposition", "recordInspectionTable", "table", "Landroidx/compose/runtime/tooling/CompositionData;", "recordInspectionTable$runtime_release", "registerComposition", "registerComposition$runtime_release", "registerRunnerJob", "callingJob", "removeKnownCompositionLocked", "reportRemovedComposition", "reportRemovedComposition$runtime_release", "resetErrorState", "resumeCompositionFrameClock", "retryFailedCompositions", "runFrameLoop", "frameSignal", "Landroidx/compose/runtime/ProduceFrameSignal;", "(Landroidx/compose/runtime/MonotonicFrameClock;Landroidx/compose/runtime/ProduceFrameSignal;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runRecomposeAndApplyChanges", "runRecomposeConcurrentlyAndApplyChanges", "(Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unregisterComposition", "unregisterComposition$runtime_release", "writeObserverOf", "Companion", "HotReloadable", "RecomposerErrorState", "RecomposerInfoImpl", "State", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Recomposer extends CompositionContext {
    private final List<ControlledComposition> ArtificialStackFrames;
    long ColorUtils;
    private Set<ControlledComposition> CoroutineDebuggingKt;
    public final MutableStateFlow<State> FlutterError;
    private final Map<MovableContentStateReference, MovableContentState> ICustomTabsCallback;
    private final Map<MovableContent<Object>, List<MovableContentStateReference>> ICustomTabsCallbackDefault;
    private RecomposerErrorState ICustomTabsCallbackStub;
    private List<ControlledComposition> ICustomTabsCallbackStubProxy;
    private int ICustomTabsCallback_Parcel;
    private final RecomposerInfoImpl ICustomTabsService;
    private final CoroutineContext ICustomTabsServiceDefault;
    private CancellableContinuation<? super Unit> ICustomTabsServiceStub;
    private Job IEngagementSignalsCallback;
    private IdentityArraySet<Object> IEngagementSignalsCallbackDefault;
    final CompletableJob IsEnabledMessageCompanion;
    public final Object ToggleMessage;
    public boolean ToggleMessageCompanion;
    private Throwable WakelockPlusApiCodec;
    boolean WakelockPlusApiCompanion;
    private List<? extends ControlledComposition> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final List<ControlledComposition> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final BroadcastFrameClock WakelockPlusApiCompanioncodec2;
    private final List<ControlledComposition> _BOUNDARY;
    private final List<MovableContentStateReference> _CREATION;
    public static final Companion IsEnabledMessage = new Companion(null);
    public static final int ColorUtilsCompanion = 8;
    private static final MutableStateFlow<PersistentSet<RecomposerInfoImpl>> Messages_gKt = StateFlowKt.IsEnabledMessage(ExtensionsKt.ColorUtilsCompanion());
    private static final AtomicReference<Boolean> WakelockPlusApi = new AtomicReference<>(Boolean.FALSE);

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\b\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Landroidx/compose/runtime/Recomposer$HotReloadable;", ""}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class HotReloadable {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t"}, d2 = {"Landroidx/compose/runtime/Recomposer$State;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "WakelockPlusApiCompanion", "ColorUtils", "IsEnabledMessage", "ColorUtilsCompanion", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum State {
        ShutDown,
        ShuttingDown,
        Inactive,
        InactivePendingWork,
        Idle,
        PendingWork
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void FlutterError(Set<CompositionData> set) {
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final boolean FlutterError() {
        return false;
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final boolean IsEnabledMessage() {
        return false;
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final int ToggleMessageCompanion() {
        return 1000;
    }

    public static final /* synthetic */ void FlutterError(Recomposer recomposer) {
        int i;
        ArrayList arrayListEmptyList;
        synchronized (recomposer.ToggleMessage) {
            if (!recomposer.ICustomTabsCallbackDefault.isEmpty()) {
                List listFlatten = CollectionsKt.flatten(recomposer.ICustomTabsCallbackDefault.values());
                recomposer.ICustomTabsCallbackDefault.clear();
                ArrayList arrayList = new ArrayList(listFlatten.size());
                int size = listFlatten.size();
                for (int i2 = 0; i2 < size; i2++) {
                    MovableContentStateReference movableContentStateReference = (MovableContentStateReference) listFlatten.get(i2);
                    arrayList.add(TuplesKt.to(movableContentStateReference, recomposer.ICustomTabsCallback.get(movableContentStateReference)));
                }
                arrayListEmptyList = arrayList;
                recomposer.ICustomTabsCallback.clear();
            } else {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
        }
        int size2 = arrayListEmptyList.size();
        for (i = 0; i < size2; i++) {
            Pair pair = (Pair) arrayListEmptyList.get(i);
            MovableContentStateReference movableContentStateReference2 = (MovableContentStateReference) pair.component1();
            MovableContentState movableContentState = (MovableContentState) pair.component2();
            if (movableContentState != null) {
                movableContentStateReference2.getColorUtilsCompanion().IsEnabledMessage(movableContentState);
            }
        }
    }

    public static final /* synthetic */ void IsEnabledMessage(Recomposer recomposer, Job job) {
        synchronized (recomposer.ToggleMessage) {
            Throwable th = recomposer.WakelockPlusApiCodec;
            if (th != null) {
                throw th;
            }
            if (recomposer.FlutterError.ColorUtilsCompanion().compareTo(State.ShuttingDown) <= 0) {
                throw new IllegalStateException("Recomposer shut down".toString());
            }
            if (recomposer.IEngagementSignalsCallback != null) {
                throw new IllegalStateException("Recomposer already running".toString());
            }
            recomposer.IEngagementSignalsCallback = job;
            recomposer.IsEnabledMessageCompanion();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a4 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00a2 -> B:49:0x00a5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ java.lang.Object IsEnabledMessageCompanion(androidx.compose.runtime.Recomposer r6, androidx.compose.runtime.MonotonicFrameClock r7, final androidx.compose.runtime.ProduceFrameSignal r8, kotlin.coroutines.Continuation r9) {
        /*
            boolean r0 = r9 instanceof androidx.compose.runtime.Recomposer$runFrameLoop$1
            if (r0 == 0) goto L14
            r0 = r9
            androidx.compose.runtime.Recomposer$runFrameLoop$1 r0 = (androidx.compose.runtime.Recomposer$runFrameLoop$1) r0
            int r1 = r0.WakelockPlusApiCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.WakelockPlusApiCompanion
            int r9 = r9 + r2
            r0.WakelockPlusApiCompanion = r9
            goto L19
        L14:
            androidx.compose.runtime.Recomposer$runFrameLoop$1 r0 = new androidx.compose.runtime.Recomposer$runFrameLoop$1
            r0.<init>(r6, r9)
        L19:
            java.lang.Object r9 = r0.WakelockPlusApi
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.WakelockPlusApiCompanion
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L61
            if (r2 == r4) goto L49
            if (r2 != r3) goto L41
            java.lang.Object r6 = r0.IsEnabledMessage
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r7 = r0.FlutterError
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r0.IsEnabledMessageCompanion
            androidx.compose.runtime.ProduceFrameSignal r8 = (androidx.compose.runtime.ProduceFrameSignal) r8
            java.lang.Object r2 = r0.ColorUtils
            androidx.compose.runtime.MonotonicFrameClock r2 = (androidx.compose.runtime.MonotonicFrameClock) r2
            java.lang.Object r5 = r0.ColorUtilsCompanion
            androidx.compose.runtime.Recomposer r5 = (androidx.compose.runtime.Recomposer) r5
            kotlin.ResultKt.throwOnFailure(r9)
            goto La5
        L41:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L49:
            java.lang.Object r6 = r0.IsEnabledMessage
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r7 = r0.FlutterError
            java.util.List r7 = (java.util.List) r7
            java.lang.Object r8 = r0.IsEnabledMessageCompanion
            androidx.compose.runtime.ProduceFrameSignal r8 = (androidx.compose.runtime.ProduceFrameSignal) r8
            java.lang.Object r2 = r0.ColorUtils
            androidx.compose.runtime.MonotonicFrameClock r2 = (androidx.compose.runtime.MonotonicFrameClock) r2
            java.lang.Object r5 = r0.ColorUtilsCompanion
            androidx.compose.runtime.Recomposer r5 = (androidx.compose.runtime.Recomposer) r5
            kotlin.ResultKt.throwOnFailure(r9)
            goto L8b
        L61:
            kotlin.ResultKt.throwOnFailure(r9)
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.List r9 = (java.util.List) r9
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
        L72:
            java.lang.Object r5 = r6.ToggleMessage
            r0.ColorUtilsCompanion = r6
            r0.ColorUtils = r7
            r0.IsEnabledMessageCompanion = r8
            r0.FlutterError = r9
            r0.IsEnabledMessage = r2
            r0.WakelockPlusApiCompanion = r4
            java.lang.Object r5 = r8.ColorUtils(r5, r0)
            if (r5 != r1) goto L87
            return r1
        L87:
            r5 = r6
            r6 = r2
            r2 = r7
            r7 = r9
        L8b:
            androidx.compose.runtime.Recomposer$runFrameLoop$2 r9 = new androidx.compose.runtime.Recomposer$runFrameLoop$2
            r9.<init>()
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            r0.ColorUtilsCompanion = r5
            r0.ColorUtils = r2
            r0.IsEnabledMessageCompanion = r8
            r0.FlutterError = r7
            r0.IsEnabledMessage = r6
            r0.WakelockPlusApiCompanion = r3
            java.lang.Object r9 = r2.FlutterError(r9, r0)
            if (r9 != r1) goto La5
            return r1
        La5:
            r9 = r7
            r7 = r2
            r2 = r6
            r6 = r5
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer.IsEnabledMessageCompanion(androidx.compose.runtime.Recomposer, androidx.compose.runtime.MonotonicFrameClock, androidx.compose.runtime.ProduceFrameSignal, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final /* synthetic */ boolean WakelockPlusApiCompanion(Recomposer recomposer) {
        if (!recomposer._BOUNDARY.isEmpty()) {
            return true;
        }
        return !recomposer.ToggleMessageCompanion && recomposer.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
    }

    public Recomposer(CoroutineContext coroutineContext) {
        BroadcastFrameClock broadcastFrameClock = new BroadcastFrameClock(new Function0<Unit>() { // from class: androidx.compose.runtime.Recomposer$broadcastFrameClock$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                ColorUtilsCompanion();
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion() {
                CancellableContinuation cancellableContinuationIsEnabledMessageCompanion;
                Object obj = this.ColorUtilsCompanion.ToggleMessage;
                Recomposer recomposer = this.ColorUtilsCompanion;
                synchronized (obj) {
                    cancellableContinuationIsEnabledMessageCompanion = recomposer.IsEnabledMessageCompanion();
                    if (((Recomposer.State) recomposer.FlutterError.ColorUtilsCompanion()).compareTo(Recomposer.State.ShuttingDown) <= 0) {
                        throw ExceptionsKt.IsEnabledMessage("Recomposer shutdown; frame clock awaiter will never resume", recomposer.WakelockPlusApiCodec);
                    }
                }
                if (cancellableContinuationIsEnabledMessageCompanion != null) {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuationIsEnabledMessageCompanion.resumeWith(Result.m1872constructorimpl(Unit.INSTANCE));
                }
            }

            {
                super(0);
            }
        });
        this.WakelockPlusApiCompanioncodec2 = broadcastFrameClock;
        this.ToggleMessage = new Object();
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new ArrayList();
        this.IEngagementSignalsCallbackDefault = new IdentityArraySet<>();
        this.ArtificialStackFrames = new ArrayList();
        this._BOUNDARY = new ArrayList();
        this._CREATION = new ArrayList();
        this.ICustomTabsCallbackDefault = new LinkedHashMap();
        this.ICustomTabsCallback = new LinkedHashMap();
        this.FlutterError = StateFlowKt.IsEnabledMessage(State.Inactive);
        CompletableJob completableJobIsEnabledMessage = JobKt.IsEnabledMessage((Job) coroutineContext.get(Job.FlutterError));
        completableJobIsEnabledMessage.invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: androidx.compose.runtime.Recomposer$effectJob$1$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Throwable th) {
                ColorUtilsCompanion(th);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(final Throwable th) {
                CancellableContinuation cancellableContinuation;
                CancellableContinuation cancellableContinuation2;
                CancellationException cancellationExceptionIsEnabledMessage = ExceptionsKt.IsEnabledMessage("Recomposer effect job completed", th);
                Object obj = this.FlutterError.ToggleMessage;
                final Recomposer recomposer = this.FlutterError;
                synchronized (obj) {
                    Job job = recomposer.IEngagementSignalsCallback;
                    cancellableContinuation = null;
                    if (job != null) {
                        recomposer.FlutterError.ColorUtilsCompanion(Recomposer.State.ShuttingDown);
                        if (recomposer.WakelockPlusApiCompanion) {
                            if (recomposer.ICustomTabsServiceStub != null) {
                                cancellableContinuation2 = recomposer.ICustomTabsServiceStub;
                            }
                            recomposer.ICustomTabsServiceStub = null;
                            job.invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: androidx.compose.runtime.Recomposer$effectJob$1$1$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Unit invoke(Throwable th2) {
                                    FlutterError(th2);
                                    return Unit.INSTANCE;
                                }

                                public final void FlutterError(Throwable th2) {
                                    Object obj2 = recomposer.ToggleMessage;
                                    Recomposer recomposer2 = recomposer;
                                    Throwable th3 = th;
                                    synchronized (obj2) {
                                        if (th3 != null) {
                                            if (th2 != null) {
                                                if (!(!(th2 instanceof CancellationException))) {
                                                    th2 = null;
                                                }
                                                if (th2 != null) {
                                                    kotlin.ExceptionsKt.addSuppressed(th3, th2);
                                                }
                                            }
                                        }
                                        th3 = null;
                                        recomposer2.WakelockPlusApiCodec = th3;
                                        recomposer2.FlutterError.ColorUtilsCompanion(Recomposer.State.ShutDown);
                                        Unit unit = Unit.INSTANCE;
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }
                            });
                            cancellableContinuation = cancellableContinuation2;
                        } else {
                            job.cancel(cancellationExceptionIsEnabledMessage);
                        }
                        cancellableContinuation2 = null;
                        recomposer.ICustomTabsServiceStub = null;
                        job.invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: androidx.compose.runtime.Recomposer$effectJob$1$1$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(Throwable th2) {
                                FlutterError(th2);
                                return Unit.INSTANCE;
                            }

                            public final void FlutterError(Throwable th2) {
                                Object obj2 = recomposer.ToggleMessage;
                                Recomposer recomposer2 = recomposer;
                                Throwable th3 = th;
                                synchronized (obj2) {
                                    if (th3 != null) {
                                        if (th2 != null) {
                                            if (!(!(th2 instanceof CancellationException))) {
                                                th2 = null;
                                            }
                                            if (th2 != null) {
                                                kotlin.ExceptionsKt.addSuppressed(th3, th2);
                                            }
                                        }
                                    }
                                    th3 = null;
                                    recomposer2.WakelockPlusApiCodec = th3;
                                    recomposer2.FlutterError.ColorUtilsCompanion(Recomposer.State.ShutDown);
                                    Unit unit = Unit.INSTANCE;
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }
                        });
                        cancellableContinuation = cancellableContinuation2;
                    } else {
                        recomposer.WakelockPlusApiCodec = cancellationExceptionIsEnabledMessage;
                        recomposer.FlutterError.ColorUtilsCompanion(Recomposer.State.ShutDown);
                        Unit unit = Unit.INSTANCE;
                    }
                }
                if (cancellableContinuation != null) {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuation.resumeWith(Result.m1872constructorimpl(Unit.INSTANCE));
                }
            }

            {
                super(1);
            }
        });
        this.IsEnabledMessageCompanion = completableJobIsEnabledMessage;
        this.ICustomTabsServiceDefault = coroutineContext.plus(broadcastFrameClock).plus(completableJobIsEnabledMessage);
        this.ICustomTabsService = new RecomposerInfoImpl();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<ControlledComposition> CoroutineDebuggingKt() {
        List list = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        List list2 = list;
        if (list == null) {
            List<ControlledComposition> list3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            List listEmptyList = list3.isEmpty() ? CollectionsKt.emptyList() : new ArrayList(list3);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = listEmptyList;
            list2 = listEmptyList;
        }
        return list2;
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final CoroutineContext WakelockPlusApiCompanion() {
        return EmptyCoroutineContext.INSTANCE;
    }

    public final CancellableContinuation<Unit> IsEnabledMessageCompanion() {
        State state;
        if (this.FlutterError.ColorUtilsCompanion().compareTo(State.ShuttingDown) > 0) {
            if (this.ICustomTabsCallbackStub != null) {
                state = State.Inactive;
            } else if (this.IEngagementSignalsCallback == null) {
                this.IEngagementSignalsCallbackDefault = new IdentityArraySet<>();
                this.ArtificialStackFrames.clear();
                if (!this.ToggleMessageCompanion && this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion()) {
                    state = State.InactivePendingWork;
                } else {
                    state = State.Inactive;
                }
            } else if ((!this.ArtificialStackFrames.isEmpty()) || this.IEngagementSignalsCallbackDefault.getColorUtils() > 0 || (!this._BOUNDARY.isEmpty()) || (!this._CREATION.isEmpty()) || this.ICustomTabsCallback_Parcel > 0 || (!this.ToggleMessageCompanion && this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion())) {
                state = State.PendingWork;
            } else {
                state = State.Idle;
            }
            this.FlutterError.ColorUtilsCompanion(state);
            if (state != State.PendingWork) {
                return null;
            }
            CancellableContinuation cancellableContinuation = this.ICustomTabsServiceStub;
            this.ICustomTabsServiceStub = null;
            return cancellableContinuation;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1.clear();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = CollectionsKt.emptyList();
        this.IEngagementSignalsCallbackDefault = new IdentityArraySet<>();
        this.ArtificialStackFrames.clear();
        this._BOUNDARY.clear();
        this._CREATION.clear();
        this.ICustomTabsCallbackStubProxy = null;
        CancellableContinuation<? super Unit> cancellableContinuation2 = this.ICustomTabsServiceStub;
        if (cancellableContinuation2 != null) {
            cancellableContinuation2.IsEnabledMessageCompanion(null);
        }
        this.ICustomTabsServiceStub = null;
        this.ICustomTabsCallbackStub = null;
        return null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/runtime/Recomposer$RecomposerInfoImpl;", "Landroidx/compose/runtime/RecomposerInfo;", "<init>", "(Landroidx/compose/runtime/Recomposer;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class RecomposerInfoImpl implements RecomposerInfo {
        public RecomposerInfoImpl() {
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001e\u0010\f\u001a\u00060\u0004j\u0002`\u00058\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00028\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Landroidx/compose/runtime/Recomposer$RecomposerErrorState;", "Landroidx/compose/runtime/RecomposerErrorInfo;", "", "p0", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "p1", "<init>", "(ZLjava/lang/Exception;)V", "IsEnabledMessageCompanion", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "IsEnabledMessage", "FlutterError", "Z", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class RecomposerErrorState implements RecomposerErrorInfo {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final boolean ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Exception IsEnabledMessage;

        public RecomposerErrorState(boolean z, Exception exc) {
            this.ColorUtilsCompanion = z;
            this.IsEnabledMessage = exc;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final Exception getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }
    }

    public final Object ColorUtils(Continuation<? super Unit> continuation) {
        Object objIsEnabledMessageCompanion = BuildersKt.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2, new Recomposer$recompositionRunner$2(this, new Recomposer$runRecomposeAndApplyChanges$2(this, null), MonotonicFrameClockKt.IsEnabledMessageCompanion(continuation.getContext()), null), continuation);
        if (objIsEnabledMessageCompanion != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objIsEnabledMessageCompanion = Unit.INSTANCE;
        }
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    static /* synthetic */ void ColorUtilsCompanion(Recomposer recomposer, Exception exc, boolean z, int i) throws Exception {
        if ((i & 4) != 0) {
            z = false;
        }
        recomposer.ColorUtilsCompanion(exc, null, z);
    }

    private final void ColorUtilsCompanion(Exception exc, ControlledComposition controlledComposition, boolean z) throws Exception {
        if (WakelockPlusApi.get().booleanValue() && !(exc instanceof ComposeRuntimeError)) {
            synchronized (this.ToggleMessage) {
                ActualAndroid_androidKt.IsEnabledMessageCompanion();
                this._BOUNDARY.clear();
                this.ArtificialStackFrames.clear();
                this.IEngagementSignalsCallbackDefault = new IdentityArraySet<>();
                this._CREATION.clear();
                this.ICustomTabsCallbackDefault.clear();
                this.ICustomTabsCallback.clear();
                this.ICustomTabsCallbackStub = new RecomposerErrorState(z, exc);
                if (controlledComposition != null) {
                    ArrayList arrayList = this.ICustomTabsCallbackStubProxy;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        this.ICustomTabsCallbackStubProxy = arrayList;
                    }
                    if (!arrayList.contains(controlledComposition)) {
                        arrayList.add(controlledComposition);
                    }
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.remove(controlledComposition);
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
                }
                IsEnabledMessageCompanion();
            }
            return;
        }
        synchronized (this.ToggleMessage) {
            RecomposerErrorState recomposerErrorState = this.ICustomTabsCallbackStub;
            if (recomposerErrorState == null) {
                this.ICustomTabsCallbackStub = new RecomposerErrorState(false, exc);
                Unit unit = Unit.INSTANCE;
            } else {
                throw recomposerErrorState.getIsEnabledMessage();
            }
        }
        throw exc;
    }

    public final Object FlutterError(Continuation<? super Unit> continuation) {
        if (WakelockPlusApiCompanionExternalSyntheticLambda0()) {
            return Unit.INSTANCE;
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.WakelockPlusApi();
        CancellableContinuationImpl cancellableContinuationImpl2 = cancellableContinuationImpl;
        synchronized (this.ToggleMessage) {
            if (!WakelockPlusApiCompanionExternalSyntheticLambda0()) {
                this.ICustomTabsServiceStub = cancellableContinuationImpl2;
                cancellableContinuationImpl2 = null;
            }
        }
        if (cancellableContinuationImpl2 != null) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationImpl2.resumeWith(Result.m1872constructorimpl(Unit.INSTANCE));
        }
        Object objToggleMessageCompanion = cancellableContinuationImpl.ToggleMessageCompanion();
        if (objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objToggleMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objToggleMessageCompanion : Unit.INSTANCE;
    }

    public final Object IsEnabledMessageCompanion(Continuation<? super Unit> continuation) {
        Object objIsEnabledMessageCompanion = FlowKt.IsEnabledMessageCompanion(this.FlutterError, new Recomposer$join$2(null), continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void IsEnabledMessageCompanion(ControlledComposition controlledComposition, Function2<? super Composer, ? super Integer, Unit> function2) throws Exception {
        boolean zToggleMessage = controlledComposition.ToggleMessage();
        try {
            Snapshot.Companion companion = Snapshot.INSTANCE;
            MutableSnapshot mutableSnapshotColorUtilsCompanion = Snapshot.Companion.ColorUtilsCompanion(new Recomposer$readObserverOf$1(controlledComposition), new Recomposer$writeObserverOf$1(controlledComposition, null));
            try {
                Snapshot snapshot_CREATION = mutableSnapshotColorUtilsCompanion._CREATION();
                try {
                    controlledComposition.IsEnabledMessageCompanion(function2);
                    Unit unit = Unit.INSTANCE;
                    if (!zToggleMessage) {
                        Snapshot.Companion companion2 = Snapshot.INSTANCE;
                        Snapshot.Companion.ColorUtilsCompanion();
                    }
                    synchronized (this.ToggleMessage) {
                        if (this.FlutterError.ColorUtilsCompanion().compareTo(State.ShuttingDown) > 0 && !CoroutineDebuggingKt().contains(controlledComposition)) {
                            this.WakelockPlusApiCompanionExternalSyntheticLambda1.add(controlledComposition);
                            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
                        }
                        Unit unit2 = Unit.INSTANCE;
                    }
                    try {
                        ColorUtilsCompanion(controlledComposition);
                        try {
                            controlledComposition.ColorUtils();
                            controlledComposition.IsEnabledMessage();
                            if (zToggleMessage) {
                                return;
                            }
                            Snapshot.Companion companion3 = Snapshot.INSTANCE;
                            Snapshot.Companion.ColorUtilsCompanion();
                        } catch (Exception e) {
                            ColorUtilsCompanion(e, null, false);
                        }
                    } catch (Exception e2) {
                        ColorUtilsCompanion(e2, controlledComposition, true);
                    }
                } finally {
                    Snapshot.ColorUtilsCompanion(snapshot_CREATION);
                }
            } finally {
                ColorUtilsCompanion(mutableSnapshotColorUtilsCompanion);
            }
        } catch (Exception e3) {
            ColorUtilsCompanion(e3, controlledComposition, true);
        }
    }

    private static final void ColorUtils(List<MovableContentStateReference> list, Recomposer recomposer, ControlledComposition controlledComposition) {
        list.clear();
        synchronized (recomposer.ToggleMessage) {
            Iterator<MovableContentStateReference> it = recomposer._CREATION.iterator();
            while (it.hasNext()) {
                MovableContentStateReference next = it.next();
                if (Intrinsics.areEqual(next.getColorUtilsCompanion(), controlledComposition)) {
                    list.add(next);
                    it.remove();
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final ControlledComposition ColorUtils(final ControlledComposition controlledComposition, final IdentityArraySet<Object> identityArraySet) {
        Set<ControlledComposition> set;
        if (controlledComposition.ToggleMessage() || controlledComposition.ColorUtilsCompanion() || ((set = this.CoroutineDebuggingKt) != null && set.contains(controlledComposition))) {
            return null;
        }
        Snapshot.Companion companion = Snapshot.INSTANCE;
        MutableSnapshot mutableSnapshotColorUtilsCompanion = Snapshot.Companion.ColorUtilsCompanion(new Recomposer$readObserverOf$1(controlledComposition), new Recomposer$writeObserverOf$1(controlledComposition, identityArraySet));
        try {
            Snapshot snapshot_CREATION = mutableSnapshotColorUtilsCompanion._CREATION();
            if (identityArraySet != null) {
                try {
                    if (identityArraySet.getColorUtils() > 0) {
                        controlledComposition.IsEnabledMessage(new Function0<Unit>() { // from class: androidx.compose.runtime.Recomposer$performRecompose$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public final /* synthetic */ Unit invoke() {
                                IsEnabledMessage();
                                return Unit.INSTANCE;
                            }

                            public final void IsEnabledMessage() {
                                IdentityArraySet<Object> identityArraySet2 = identityArraySet;
                                ControlledComposition controlledComposition2 = controlledComposition;
                                Object[] objArr = identityArraySet2.ColorUtilsCompanion;
                                int colorUtils = identityArraySet2.getColorUtils();
                                for (int i = 0; i < colorUtils; i++) {
                                    Object obj = objArr[i];
                                    Intrinsics.checkNotNull(obj, "");
                                    controlledComposition2.IsEnabledMessageCompanion(obj);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }
                        });
                    }
                } finally {
                    Snapshot.ColorUtilsCompanion(snapshot_CREATION);
                }
            }
            if (controlledComposition.WakelockPlusApiCodec()) {
                return controlledComposition;
            }
            return null;
        } finally {
            ColorUtilsCompanion(mutableSnapshotColorUtilsCompanion);
        }
    }

    private static void ColorUtilsCompanion(MutableSnapshot mutableSnapshot) {
        try {
            if (mutableSnapshot.IsEnabledMessageCompanion() instanceof SnapshotApplyResult.Failure) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.".toString());
            }
        } finally {
            mutableSnapshot.ColorUtilsCompanion();
        }
    }

    private final boolean WakelockPlusApiCompanionExternalSyntheticLambda1() {
        if (!this.ArtificialStackFrames.isEmpty()) {
            return true;
        }
        return !this.ToggleMessageCompanion && this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R,\u0010\t\u001a\u001a\u0012\b\u0012\u0006*\u00020\u00050\u00050\u0004j\f\u0012\b\u0012\u0006*\u00020\u00050\u0005`\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060\fR\u00020\r0\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/compose/runtime/Recomposer$Companion;", "", "<init>", "()V", "Ljava/util/concurrent/atomic/AtomicReference;", "", "Landroidx/compose/runtime/IsEnabledMessage;", "WakelockPlusApi", "Ljava/util/concurrent/atomic/AtomicReference;", "IsEnabledMessageCompanion", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentSet;", "Landroidx/compose/runtime/Recomposer$RecomposerInfoImpl;", "Landroidx/compose/runtime/Recomposer;", "Messages_gKt", "Lkotlinx/coroutines/flow/MutableStateFlow;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static final /* synthetic */ void FlutterError(RecomposerInfoImpl recomposerInfoImpl) {
            PersistentSet persistentSet;
            PersistentSet persistentSetIsEnabledMessage;
            do {
                persistentSet = (PersistentSet) Recomposer.Messages_gKt.ColorUtilsCompanion();
                persistentSetIsEnabledMessage = persistentSet.IsEnabledMessage(recomposerInfoImpl);
                if (persistentSet == persistentSetIsEnabledMessage) {
                    return;
                }
            } while (!Recomposer.Messages_gKt.FlutterError(persistentSet, persistentSetIsEnabledMessage));
        }

        public static final /* synthetic */ void ColorUtilsCompanion(RecomposerInfoImpl recomposerInfoImpl) {
            PersistentSet persistentSet;
            PersistentSet persistentSetIsEnabledMessageCompanion;
            do {
                persistentSet = (PersistentSet) Recomposer.Messages_gKt.ColorUtilsCompanion();
                persistentSetIsEnabledMessageCompanion = persistentSet.IsEnabledMessageCompanion(recomposerInfoImpl);
                if (persistentSet == persistentSetIsEnabledMessageCompanion) {
                    return;
                }
            } while (!Recomposer.Messages_gKt.FlutterError(persistentSet, persistentSetIsEnabledMessageCompanion));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean WakelockPlusApiCompanioncodec2() {
        /*
            r2 = this;
            java.lang.Object r0 = r2.ToggleMessage
            monitor-enter(r0)
            boolean r1 = r2.ToggleMessageCompanion     // Catch: java.lang.Throwable -> L14
            if (r1 != 0) goto L11
            androidx.compose.runtime.BroadcastFrameClock r1 = r2.WakelockPlusApiCompanioncodec2     // Catch: java.lang.Throwable -> L14
            boolean r1 = r1.IsEnabledMessageCompanion()     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L11
            r1 = 1
            goto L12
        L11:
            r1 = 0
        L12:
            monitor-exit(r0)
            return r1
        L14:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer.WakelockPlusApiCompanioncodec2():boolean");
    }

    public final boolean ICustomTabsCallback() {
        boolean z;
        synchronized (this.ToggleMessage) {
            z = this.WakelockPlusApiCompanion;
        }
        if (!z) {
            return true;
        }
        Iterator<Job> it = this.IsEnabledMessageCompanion.getChildren().iterator();
        while (it.hasNext()) {
            if (it.next().isActive()) {
                return true;
            }
        }
        return false;
    }

    public final boolean ICustomTabsCallbackDefault() {
        List<ControlledComposition> listCoroutineDebuggingKt;
        boolean zWakelockPlusApiCompanionExternalSyntheticLambda1;
        synchronized (this.ToggleMessage) {
            if (this.IEngagementSignalsCallbackDefault.isEmpty()) {
                return WakelockPlusApiCompanionExternalSyntheticLambda1();
            }
            IdentityArraySet<Object> identityArraySet = this.IEngagementSignalsCallbackDefault;
            this.IEngagementSignalsCallbackDefault = new IdentityArraySet<>();
            synchronized (this.ToggleMessage) {
                listCoroutineDebuggingKt = CoroutineDebuggingKt();
            }
            try {
                Recomposer recomposer = this;
                int size = listCoroutineDebuggingKt.size();
                for (int i = 0; i < size; i++) {
                    listCoroutineDebuggingKt.get(i).ColorUtilsCompanion(identityArraySet);
                    if (this.FlutterError.ColorUtilsCompanion().compareTo(State.ShuttingDown) <= 0) {
                        break;
                    }
                }
                this.IEngagementSignalsCallbackDefault = new IdentityArraySet<>();
                synchronized (this.ToggleMessage) {
                    if (IsEnabledMessageCompanion() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges".toString());
                    }
                    zWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1();
                }
                return zWakelockPlusApiCompanionExternalSyntheticLambda1;
            } catch (Throwable th) {
                synchronized (this.ToggleMessage) {
                    this.IEngagementSignalsCallbackDefault.IsEnabledMessageCompanion(identityArraySet);
                    Unit unit = Unit.INSTANCE;
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean WakelockPlusApiCompanionExternalSyntheticLambda0() {
        /*
            r4 = this;
            java.lang.Object r0 = r4.ToggleMessage
            monitor-enter(r0)
            androidx.compose.runtime.collection.IdentityArraySet<java.lang.Object> r1 = r4.IEngagementSignalsCallbackDefault     // Catch: java.lang.Throwable -> L2c
            int r1 = r1.getColorUtils()     // Catch: java.lang.Throwable -> L2c
            r2 = 0
            r3 = 1
            if (r1 <= 0) goto Lf
            r1 = r3
            goto L10
        Lf:
            r1 = r2
        L10:
            if (r1 != 0) goto L29
            java.util.List<androidx.compose.runtime.ControlledComposition> r1 = r4.ArtificialStackFrames     // Catch: java.lang.Throwable -> L2c
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L2c
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L2c
            r1 = r1 ^ r3
            if (r1 != 0) goto L29
            boolean r1 = r4.ToggleMessageCompanion     // Catch: java.lang.Throwable -> L2c
            if (r1 != 0) goto L2a
            androidx.compose.runtime.BroadcastFrameClock r1 = r4.WakelockPlusApiCompanioncodec2     // Catch: java.lang.Throwable -> L2c
            boolean r1 = r1.IsEnabledMessageCompanion()     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto L2a
        L29:
            r2 = r3
        L2a:
            monitor-exit(r0)
            return r2
        L2c:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer.WakelockPlusApiCompanionExternalSyntheticLambda0():boolean");
    }

    public final void WakelockPlusApiCodec() {
        synchronized (this.ToggleMessage) {
            if (this.FlutterError.ColorUtilsCompanion().compareTo(State.Idle) >= 0) {
                this.FlutterError.ColorUtilsCompanion(State.ShuttingDown);
            }
            Unit unit = Unit.INSTANCE;
        }
        this.IsEnabledMessageCompanion.cancel((CancellationException) null);
    }

    private final void ColorUtilsCompanion(ControlledComposition controlledComposition) {
        synchronized (this.ToggleMessage) {
            List<MovableContentStateReference> list = this._CREATION;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(list.get(i).getColorUtilsCompanion(), controlledComposition)) {
                    Unit unit = Unit.INSTANCE;
                    ArrayList arrayList = new ArrayList();
                    ColorUtils(arrayList, this, controlledComposition);
                    while (!arrayList.isEmpty()) {
                        ColorUtilsCompanion(arrayList, (IdentityArraySet<Object>) null);
                        ColorUtils(arrayList, this, controlledComposition);
                    }
                    return;
                }
            }
        }
    }

    public final List<ControlledComposition> ColorUtilsCompanion(List<MovableContentStateReference> list, IdentityArraySet<Object> identityArraySet) {
        ArrayList arrayList;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            MovableContentStateReference movableContentStateReference = list.get(i);
            ControlledComposition colorUtilsCompanion = movableContentStateReference.getColorUtilsCompanion();
            HashMap map2 = map;
            Object arrayList2 = map2.get(colorUtilsCompanion);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map2.put(colorUtilsCompanion, arrayList2);
            }
            ((ArrayList) arrayList2).add(movableContentStateReference);
        }
        HashMap map3 = map;
        for (Map.Entry entry : map3.entrySet()) {
            ControlledComposition controlledComposition = (ControlledComposition) entry.getKey();
            List list2 = (List) entry.getValue();
            if (!controlledComposition.ToggleMessage()) {
                Snapshot.Companion companion = Snapshot.INSTANCE;
                MutableSnapshot mutableSnapshotColorUtilsCompanion = Snapshot.Companion.ColorUtilsCompanion(new Recomposer$readObserverOf$1(controlledComposition), new Recomposer$writeObserverOf$1(controlledComposition, identityArraySet));
                try {
                    Snapshot snapshot_CREATION = mutableSnapshotColorUtilsCompanion._CREATION();
                    try {
                        synchronized (this.ToggleMessage) {
                            ArrayList arrayList3 = new ArrayList(list2.size());
                            int size2 = list2.size();
                            for (int i2 = 0; i2 < size2; i2++) {
                                MovableContentStateReference movableContentStateReference2 = (MovableContentStateReference) list2.get(i2);
                                arrayList3.add(TuplesKt.to(movableContentStateReference2, RecomposerKt.IsEnabledMessage(this.ICustomTabsCallbackDefault, movableContentStateReference2.IsEnabledMessageCompanion())));
                            }
                            arrayList = arrayList3;
                        }
                        controlledComposition.ColorUtils(arrayList);
                        Unit unit = Unit.INSTANCE;
                    } finally {
                    }
                } finally {
                    ColorUtilsCompanion(mutableSnapshotColorUtilsCompanion);
                }
            } else {
                ComposerKt.IsEnabledMessage("Check failed".toString());
                throw new KotlinNothingValueException();
            }
        }
        return CollectionsKt.toList(map3.keySet());
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void IsEnabledMessageCompanion(ControlledComposition controlledComposition) {
        synchronized (this.ToggleMessage) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.remove(controlledComposition);
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
            this.ArtificialStackFrames.remove(controlledComposition);
            this._BOUNDARY.remove(controlledComposition);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void ColorUtils(ControlledComposition controlledComposition) {
        CancellableContinuation<Unit> cancellableContinuationIsEnabledMessageCompanion;
        synchronized (this.ToggleMessage) {
            if (this.ArtificialStackFrames.contains(controlledComposition)) {
                cancellableContinuationIsEnabledMessageCompanion = null;
            } else {
                this.ArtificialStackFrames.add(controlledComposition);
                cancellableContinuationIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            }
        }
        if (cancellableContinuationIsEnabledMessageCompanion != null) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationIsEnabledMessageCompanion.resumeWith(Result.m1872constructorimpl(Unit.INSTANCE));
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void FlutterError(MovableContentStateReference movableContentStateReference) {
        CancellableContinuation<Unit> cancellableContinuationIsEnabledMessageCompanion;
        synchronized (this.ToggleMessage) {
            this._CREATION.add(movableContentStateReference);
            cancellableContinuationIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        if (cancellableContinuationIsEnabledMessageCompanion != null) {
            Result.Companion companion = Result.INSTANCE;
            cancellableContinuationIsEnabledMessageCompanion.resumeWith(Result.m1872constructorimpl(Unit.INSTANCE));
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void IsEnabledMessage(MovableContentStateReference movableContentStateReference) {
        synchronized (this.ToggleMessage) {
            RecomposerKt.ColorUtils(this.ICustomTabsCallbackDefault, movableContentStateReference.IsEnabledMessageCompanion(), movableContentStateReference);
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void FlutterError(MovableContentStateReference movableContentStateReference, MovableContentState movableContentState) {
        synchronized (this.ToggleMessage) {
            this.ICustomTabsCallback.put(movableContentStateReference, movableContentState);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final void IsEnabledMessage(ControlledComposition controlledComposition) {
        synchronized (this.ToggleMessage) {
            LinkedHashSet linkedHashSet = this.CoroutineDebuggingKt;
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                this.CoroutineDebuggingKt = linkedHashSet;
            }
            linkedHashSet.add(controlledComposition);
        }
    }

    @Override // androidx.compose.runtime.CompositionContext
    public final MovableContentState IsEnabledMessageCompanion(MovableContentStateReference movableContentStateReference) {
        MovableContentState movableContentStateRemove;
        synchronized (this.ToggleMessage) {
            movableContentStateRemove = this.ICustomTabsCallback.remove(movableContentStateReference);
        }
        return movableContentStateRemove;
    }

    @Override // androidx.compose.runtime.CompositionContext
    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final CoroutineContext getICustomTabsServiceDefault() {
        return this.ICustomTabsServiceDefault;
    }
}
