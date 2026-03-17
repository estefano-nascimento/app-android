package kotlinx.coroutines.selects;

import androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.Volatile;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancelHandler;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.internal.Segment;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004:\u0001HB\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000eH\u0002J\u001a\u0010\u001d\u001a\u00020\u001b2\u0010\u0010\u001e\u001a\f0\nR\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002J\u0011\u0010\u001f\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010 J\u0010\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020#H\u0016J\u0011\u0010$\u001a\u00028\u0000H\u0091@ø\u0001\u0000¢\u0006\u0002\u0010 J\u0011\u0010%\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010 J\u001c\u0010&\u001a\u000e\u0018\u00010\nR\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001c\u001a\u00020\u000eH\u0002J\u0013\u0010'\u001a\u00020\u001b2\b\u0010(\u001a\u0004\u0018\u00010)H\u0096\u0002J\u001c\u0010*\u001a\u00020\u001b2\n\u0010+\u001a\u0006\u0012\u0002\b\u00030,2\u0006\u0010-\u001a\u00020\u0014H\u0016J-\u0010.\u001a\u00028\u00002\u0010\u0010/\u001a\f0\nR\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0082@ø\u0001\u0000¢\u0006\u0002\u00100J\u0010\u00101\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000eH\u0002J\u0012\u00102\u001a\u00020\u001b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0016J\u001a\u00103\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u000e2\b\u00104\u001a\u0004\u0018\u00010\u000eH\u0016J\u0018\u00105\u001a\u0002062\u0006\u0010\u001c\u001a\u00020\u000e2\b\u00104\u001a\u0004\u0018\u00010\u000eJ\u001a\u00107\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0002J\u0011\u00108\u001a\u00020\u001bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010 J3\u0010'\u001a\u00020\u001b*\u0002092\u001c\u0010:\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000<\u0012\u0006\u0012\u0004\u0018\u00010\u000e0;H\u0096\u0002ø\u0001\u0000¢\u0006\u0002\u0010=JE\u0010'\u001a\u00020\u001b\"\u0004\b\u0001\u0010>*\b\u0012\u0004\u0012\u0002H>0?2\"\u0010:\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H>\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000<\u0012\u0006\u0012\u0004\u0018\u00010\u000e0@H\u0096\u0002ø\u0001\u0000¢\u0006\u0002\u0010AJY\u0010'\u001a\u00020\u001b\"\u0004\b\u0001\u0010B\"\u0004\b\u0002\u0010>*\u000e\u0012\u0004\u0012\u0002HB\u0012\u0004\u0012\u0002H>0C2\u0006\u0010D\u001a\u0002HB2\"\u0010:\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H>\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000<\u0012\u0006\u0012\u0004\u0018\u00010\u000e0@H\u0096\u0002ø\u0001\u0000¢\u0006\u0002\u0010EJ \u0010F\u001a\u00020\u001b*\f0\nR\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010G\u001a\u00020\u0010H\u0001R \u0010\b\u001a\u0014\u0012\u000e\u0012\f0\nR\b\u0012\u0004\u0012\u00028\u00000\u0000\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0012R\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0019X\u0082\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006I"}, d2 = {"Lkotlinx/coroutines/selects/SelectImplementation;", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlinx/coroutines/CancelHandler;", "Lkotlinx/coroutines/selects/SelectBuilder;", "Lkotlinx/coroutines/selects/SelectInstanceInternal;", "context", "Lkotlin/coroutines/CoroutineContext;", "(Lkotlin/coroutines/CoroutineContext;)V", "clauses", "", "Lkotlinx/coroutines/selects/SelectImplementation$ClauseData;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "disposableHandleOrSegment", "", "inRegistrationPhase", "", "getInRegistrationPhase", "()Z", "indexInSegment", "", "internalResult", "isCancelled", "isSelected", "state", "Lkotlinx/atomicfu/AtomicRef;", "checkClauseObject", "", "clauseObject", "cleanup", "selectedClause", "complete", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disposeOnCompletion", "disposableHandle", "Lkotlinx/coroutines/DisposableHandle;", "doSelect", "doSelectSuspend", "findClause", "invoke", "cause", "", "invokeOnCancellation", "segment", "Lkotlinx/coroutines/internal/Segment;", FirebaseAnalytics.Param.INDEX, "processResultAndInvokeBlockRecoveringException", "clause", "(Lkotlinx/coroutines/selects/SelectImplementation$ClauseData;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reregisterClause", "selectInRegistrationPhase", "trySelect", "result", "trySelectDetailed", "Lkotlinx/coroutines/selects/TrySelectDetailedResult;", "trySelectInternal", "waitUntilSelected", "Lkotlinx/coroutines/selects/SelectClause0;", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "(Lkotlinx/coroutines/selects/SelectClause0;Lkotlin/jvm/functions/Function1;)V", "Q", "Lkotlinx/coroutines/selects/SelectClause1;", "Lkotlin/Function2;", "(Lkotlinx/coroutines/selects/SelectClause1;Lkotlin/jvm/functions/Function2;)V", "P", "Lkotlinx/coroutines/selects/SelectClause2;", "param", "(Lkotlinx/coroutines/selects/SelectClause2;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "register", "reregister", "ClauseData", "kotlinx-coroutines-core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class SelectImplementation<R> extends CancelHandler implements SelectBuilder<R>, SelectInstanceInternal<R> {
    private static final AtomicReferenceFieldUpdater IsEnabledMessageCompanion = AtomicReferenceFieldUpdater.newUpdater(SelectImplementation.class, Object.class, "state");
    private Object ColorUtils;
    final CoroutineContext IsEnabledMessage;

    @Volatile
    private volatile Object state = SelectKt.WakelockPlusApiCompanion;
    private List<SelectImplementation<R>.ClauseData> FlutterError = new ArrayList(2);
    private int ColorUtilsCompanion = -1;
    private Object Messages_gKt = SelectKt.IsEnabledMessage;

    public static final /* synthetic */ boolean FlutterError(SelectImplementation selectImplementation) {
        return IsEnabledMessageCompanion.get(selectImplementation) == SelectKt.FlutterError;
    }

    public static final /* synthetic */ boolean IsEnabledMessage(SelectImplementation selectImplementation) {
        Object obj = IsEnabledMessageCompanion.get(selectImplementation);
        return obj == SelectKt.WakelockPlusApiCompanion || (obj instanceof List);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* synthetic */ Unit invoke(Throwable th) {
        ColorUtilsCompanion(th);
        return Unit.INSTANCE;
    }

    public SelectImplementation(CoroutineContext coroutineContext) {
        this.IsEnabledMessage = coroutineContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtilsCompanion(kotlin.coroutines.Continuation<? super R> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1
            if (r0 == 0) goto L14
            r0 = r6
            kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1 r0 = (kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1) r0
            int r1 = r0.ColorUtilsCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.ColorUtilsCompanion
            int r6 = r6 + r2
            r0.ColorUtilsCompanion = r6
            goto L19
        L14:
            kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1 r0 = new kotlinx.coroutines.selects.SelectImplementation$doSelectSuspend$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.IsEnabledMessage
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtilsCompanion
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r6)
            goto L58
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L35:
            java.lang.Object r2 = r0.IsEnabledMessageCompanion
            kotlinx.coroutines.selects.SelectImplementation r2 = (kotlinx.coroutines.selects.SelectImplementation) r2
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L3d:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.IsEnabledMessageCompanion = r5
            r0.ColorUtilsCompanion = r4
            java.lang.Object r6 = r5.IsEnabledMessageCompanion(r0)
            if (r6 != r1) goto L4b
            return r1
        L4b:
            r2 = r5
        L4c:
            r6 = 0
            r0.IsEnabledMessageCompanion = r6
            r0.ColorUtilsCompanion = r3
            java.lang.Object r6 = r2.FlutterError(r0)
            if (r6 != r1) goto L58
            return r1
        L58:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.selects.SelectImplementation.ColorUtilsCompanion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    public void ColorUtilsCompanion(SelectClause0 selectClause0, Function1<? super Continuation<? super R>, ? extends Object> function1) {
        IsEnabledMessageCompanion((ClauseData) new ClauseData(selectClause0.getIsEnabledMessageCompanion(), selectClause0.ColorUtilsCompanion(), selectClause0.IsEnabledMessage(), SelectKt.WakelockPlusApiCompanion(), function1, selectClause0.ColorUtils()), false);
    }

    @Override // kotlinx.coroutines.selects.SelectBuilder
    public <Q> void IsEnabledMessageCompanion(SelectClause1<? extends Q> selectClause1, Function2<? super Q, ? super Continuation<? super R>, ? extends Object> function2) {
        IsEnabledMessageCompanion((ClauseData) new ClauseData(selectClause1.getIsEnabledMessageCompanion(), selectClause1.ColorUtilsCompanion(), selectClause1.IsEnabledMessage(), null, function2, selectClause1.ColorUtils()), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void IsEnabledMessageCompanion(SelectImplementation<R>.ClauseData clauseData, boolean z) {
        if (DebugKt.IsEnabledMessage() && IsEnabledMessageCompanion.get(this) == SelectKt.FlutterError) {
            throw new AssertionError();
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = IsEnabledMessageCompanion;
        if (atomicReferenceFieldUpdater.get(this) instanceof ClauseData) {
            return;
        }
        if (!z) {
            IsEnabledMessageCompanion(clauseData.IsEnabledMessageCompanion);
        }
        if (clauseData.ColorUtils(this)) {
            if (!z) {
                List<SelectImplementation<R>.ClauseData> list = this.FlutterError;
                Intrinsics.checkNotNull(list);
                list.add(clauseData);
            }
            clauseData.ColorUtilsCompanion = this.ColorUtils;
            clauseData.IsEnabledMessage = this.ColorUtilsCompanion;
            this.ColorUtils = null;
            this.ColorUtilsCompanion = -1;
            return;
        }
        atomicReferenceFieldUpdater.set(this, clauseData);
    }

    private final void IsEnabledMessageCompanion(Object obj) {
        List<SelectImplementation<R>.ClauseData> list = this.FlutterError;
        Intrinsics.checkNotNull(list);
        List<SelectImplementation<R>.ClauseData> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (((ClauseData) it.next()).IsEnabledMessageCompanion == obj) {
                StringBuilder sb = new StringBuilder("Cannot use select clauses on the same object: ");
                sb.append(obj);
                throw new IllegalStateException(sb.toString().toString());
            }
        }
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    public final boolean ColorUtilsCompanion(Object obj, Object obj2) {
        return FlutterError(obj, obj2) == 0;
    }

    public final int FlutterError(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = IsEnabledMessageCompanion;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj3 instanceof CancellableContinuation) {
                SelectImplementation<R>.ClauseData clauseDataFlutterError = FlutterError(obj);
                if (clauseDataFlutterError != null) {
                    Function1<Throwable, Unit> function1FlutterError = clauseDataFlutterError.FlutterError(this, obj2);
                    if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReferenceFieldUpdater, this, obj3, clauseDataFlutterError)) {
                        this.Messages_gKt = obj2;
                        if (SelectKt.ColorUtils((CancellableContinuation) obj3, function1FlutterError)) {
                            return 0;
                        }
                        this.Messages_gKt = null;
                        return 2;
                    }
                } else {
                    continue;
                }
            } else {
                if (Intrinsics.areEqual(obj3, SelectKt.ColorUtilsCompanion) || (obj3 instanceof ClauseData)) {
                    return 3;
                }
                if (Intrinsics.areEqual(obj3, SelectKt.FlutterError)) {
                    return 2;
                }
                if (Intrinsics.areEqual(obj3, SelectKt.WakelockPlusApiCompanion)) {
                    if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReferenceFieldUpdater, this, obj3, CollectionsKt.listOf(obj))) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        StringBuilder sb = new StringBuilder("Unexpected state: ");
                        sb.append(obj3);
                        throw new IllegalStateException(sb.toString().toString());
                    }
                    if (AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReferenceFieldUpdater, this, obj3, CollectionsKt.plus((Collection<? extends Object>) obj3, obj))) {
                        return 1;
                    }
                }
            }
        }
    }

    private final SelectImplementation<R>.ClauseData FlutterError(Object obj) {
        List<SelectImplementation<R>.ClauseData> list = this.FlutterError;
        Object obj2 = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((ClauseData) next).IsEnabledMessageCompanion == obj) {
                obj2 = next;
                break;
            }
        }
        SelectImplementation<R>.ClauseData clauseData = (ClauseData) obj2;
        if (clauseData != null) {
            return clauseData;
        }
        StringBuilder sb = new StringBuilder("Clause with object ");
        sb.append(obj);
        sb.append(" is not found");
        throw new IllegalStateException(sb.toString().toString());
    }

    private final Object FlutterError(Continuation<? super R> continuation) {
        if (DebugKt.IsEnabledMessage() && !(IsEnabledMessageCompanion.get(this) instanceof ClauseData)) {
            throw new AssertionError();
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = IsEnabledMessageCompanion;
        Object obj = atomicReferenceFieldUpdater.get(this);
        Intrinsics.checkNotNull(obj, "");
        SelectImplementation<R>.ClauseData clauseData = (ClauseData) obj;
        Object obj2 = this.Messages_gKt;
        if (DebugKt.IsEnabledMessage() && !Intrinsics.areEqual(atomicReferenceFieldUpdater.get(this), clauseData)) {
            throw new AssertionError();
        }
        List<SelectImplementation<R>.ClauseData> list = this.FlutterError;
        if (list != null) {
            for (SelectImplementation<R>.ClauseData clauseData2 : list) {
                if (clauseData2 != clauseData) {
                    clauseData2.IsEnabledMessageCompanion();
                }
            }
            IsEnabledMessageCompanion.set(this, SelectKt.ColorUtilsCompanion);
            this.Messages_gKt = SelectKt.IsEnabledMessage;
            this.FlutterError = null;
        }
        if (!DebugKt.ColorUtilsCompanion()) {
            return clauseData.ColorUtils(clauseData.Messages_gKt.invoke(clauseData.IsEnabledMessageCompanion, clauseData.ToggleMessageCompanion, obj2), continuation);
        }
        return IsEnabledMessage(clauseData, obj2, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(kotlinx.coroutines.selects.SelectImplementation<R>.ClauseData r6, java.lang.Object r7, kotlin.coroutines.Continuation<? super R> r8) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r8 instanceof kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1
            if (r0 == 0) goto L14
            r0 = r8
            kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1 r0 = (kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1) r0
            int r1 = r0.ColorUtils
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.ColorUtils
            int r8 = r8 + r2
            r0.ColorUtils = r8
            goto L19
        L14:
            kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1 r0 = new kotlinx.coroutines.selects.SelectImplementation$processResultAndInvokeBlockRecoveringException$1
            r0.<init>(r5, r8)
        L19:
            java.lang.Object r8 = r0.IsEnabledMessageCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtils
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Throwable -> L49
            goto L48
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlin.jvm.functions.Function3<java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object> r8 = r6.Messages_gKt     // Catch: java.lang.Throwable -> L49
            java.lang.Object r2 = r6.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L49
            java.lang.Object r4 = r6.ToggleMessageCompanion     // Catch: java.lang.Throwable -> L49
            java.lang.Object r7 = r8.invoke(r2, r4, r7)     // Catch: java.lang.Throwable -> L49
            r0.ColorUtils = r3     // Catch: java.lang.Throwable -> L49
            java.lang.Object r8 = r6.ColorUtils(r7, r0)     // Catch: java.lang.Throwable -> L49
            if (r8 != r1) goto L48
            return r1
        L48:
            return r8
        L49:
            r6 = move-exception
            boolean r7 = kotlinx.coroutines.DebugKt.ColorUtilsCompanion()
            if (r7 == 0) goto L5c
            boolean r7 = r0 instanceof kotlin.coroutines.jvm.internal.CoroutineStackFrame
            if (r7 != 0) goto L55
            throw r6
        L55:
            kotlin.coroutines.jvm.internal.CoroutineStackFrame r0 = (kotlin.coroutines.jvm.internal.CoroutineStackFrame) r0
            java.lang.Throwable r6 = kotlinx.coroutines.internal.StackTraceRecoveryKt.ColorUtilsCompanion(r6, r0)
            throw r6
        L5c:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.selects.SelectImplementation.IsEnabledMessage(kotlinx.coroutines.selects.SelectImplementation$ClauseData, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.CancelHandlerBase
    public final void ColorUtilsCompanion(Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = IsEnabledMessageCompanion;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == SelectKt.ColorUtilsCompanion) {
                return;
            }
        } while (!AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReferenceFieldUpdater, this, obj, SelectKt.FlutterError));
        List<SelectImplementation<R>.ClauseData> list = this.FlutterError;
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((ClauseData) it.next()).IsEnabledMessageCompanion();
        }
        this.Messages_gKt = SelectKt.IsEnabledMessage;
        this.FlutterError = null;
    }

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\b\u0080\u0004\u0018\u00002\u00020\u0001B¸\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012U\u0010\f\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003j\u0002`\u000b\u0012U\u0010\u000f\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003j\u0002`\u000e\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0011\u001a\u00020\u0001\u0012g\u0010\u0016\u001ac\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0012\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\u0013\u0018\u00010\u0003j\u0004\u0018\u0001`\u0015¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n\u0018\u00010\u00132\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00028\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010\u001d\u001a\u00020 2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u001f¢\u0006\u0004\b\u001d\u0010!R\u0014\u0010\u001d\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0011\u0010\u001b\u001a\u00020\u00018\u0006¢\u0006\u0006\n\u0004\b\u001b\u0010#R\u0018\u0010$\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u0016\u0010'\u001a\u00020%8\u0006@\u0006X\u0086\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010&RT\u0010\u0019\u001aE\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0007¢\u0006\u0002\b\u0004\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0004\u0012\u000b\u0012\t\u0018\u00010\u0001¢\u0006\u0002\b\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\n0\u0013\u0018\u00010\u0003j\u0004\u0018\u0001`\u00158\u0006¢\u0006\u0006\n\u0004\b\u0019\u0010(R\u0016\u0010)\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010#Rc\u0010+\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\r\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003j\u0002`\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(Rc\u0010*\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003j\u0002`\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010(\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lkotlinx/coroutines/selects/SelectImplementation$ClauseData;", "", "p0", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "clauseObject", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "param", "", "Lkotlinx/coroutines/selects/RegistrationFunction;", "p1", "clauseResult", "Lkotlinx/coroutines/selects/ProcessResultFunction;", "p2", "p3", "p4", "internalResult", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "p5", "<init>", "(Lkotlinx/coroutines/selects/SelectImplementation;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "FlutterError", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)Lkotlin/jvm/functions/Function1;", "IsEnabledMessageCompanion", "()V", "ColorUtils", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/selects/SelectImplementation;", "", "(Lkotlinx/coroutines/selects/SelectImplementation;)Z", "WakelockPlusApi", "Ljava/lang/Object;", "ColorUtilsCompanion", "", "I", "IsEnabledMessage", "Lkotlin/jvm/functions/Function3;", "ToggleMessageCompanion", "ToggleMessage", "Messages_gKt", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ClauseData {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        public int IsEnabledMessage = -1;
        public Object ColorUtilsCompanion;
        public final Function3<SelectInstance<?>, Object, Object, Function1<Throwable, Unit>> FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        final Object ToggleMessageCompanion;
        public final Object IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        final Function3<Object, Object, Object, Object> Messages_gKt;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private final Object ColorUtils;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private final Function3<Object, SelectInstance<?>, Object, Unit> ToggleMessage;

        /* JADX WARN: Multi-variable type inference failed */
        public ClauseData(Object obj, Function3<Object, ? super SelectInstance<?>, Object, Unit> function3, Function3<Object, Object, Object, ? extends Object> function32, Object obj2, Object obj3, Function3<? super SelectInstance<?>, Object, Object, ? extends Function1<? super Throwable, Unit>> function33) {
            this.IsEnabledMessageCompanion = obj;
            this.ToggleMessage = function3;
            this.Messages_gKt = function32;
            this.ToggleMessageCompanion = obj2;
            this.ColorUtils = obj3;
            this.FlutterError = function33;
        }

        public final boolean ColorUtils(SelectImplementation<R> p0) {
            if (DebugKt.IsEnabledMessage() && !SelectImplementation.IsEnabledMessage((SelectImplementation) p0) && !SelectImplementation.FlutterError((SelectImplementation) p0)) {
                throw new AssertionError();
            }
            if (DebugKt.IsEnabledMessage() && ((SelectImplementation) p0).Messages_gKt != SelectKt.IsEnabledMessage) {
                throw new AssertionError();
            }
            this.ToggleMessage.invoke(this.IsEnabledMessageCompanion, p0, this.ToggleMessageCompanion);
            return ((SelectImplementation) p0).Messages_gKt == SelectKt.IsEnabledMessage;
        }

        public final Object ColorUtils(Object obj, Continuation<? super R> continuation) {
            Object obj2 = this.ColorUtils;
            if (this.ToggleMessageCompanion == SelectKt.WakelockPlusApiCompanion()) {
                Intrinsics.checkNotNull(obj2, "");
                return ((Function1) obj2).invoke(continuation);
            }
            Intrinsics.checkNotNull(obj2, "");
            return ((Function2) obj2).invoke(obj, continuation);
        }

        public final void IsEnabledMessageCompanion() {
            Object obj = this.ColorUtilsCompanion;
            SelectImplementation<R> selectImplementation = SelectImplementation.this;
            if (obj instanceof Segment) {
                ((Segment) obj).FlutterError(this.IsEnabledMessage, selectImplementation.IsEnabledMessage);
                return;
            }
            DisposableHandle disposableHandle = obj instanceof DisposableHandle ? (DisposableHandle) obj : null;
            if (disposableHandle != null) {
                disposableHandle.dispose();
            }
        }

        public final Function1<Throwable, Unit> FlutterError(SelectInstance<?> p0, Object p1) {
            Function3<SelectInstance<?>, Object, Object, Function1<Throwable, Unit>> function3 = this.FlutterError;
            if (function3 != null) {
                return function3.invoke(p0, this.ToggleMessageCompanion, p1);
            }
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0075, code lost:
    
        r0 = r0.ToggleMessageCompanion();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007d, code lost:
    
        if (r0 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007f, code lost:
    
        kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0086, code lost:
    
        if (r0 != kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0088, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008b, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object IsEnabledMessageCompanion(kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r7 = this;
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r8)
            r2 = 1
            r0.<init>(r1, r2)
            r0.WakelockPlusApi()
            r1 = r0
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = kotlinx.coroutines.selects.SelectImplementation.IsEnabledMessageCompanion
        L12:
            java.lang.Object r4 = r3.get(r7)
            kotlinx.coroutines.internal.Symbol r5 = kotlinx.coroutines.selects.SelectKt.IsEnabledMessageCompanion()
            if (r4 != r5) goto L2d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = kotlinx.coroutines.selects.SelectImplementation.IsEnabledMessageCompanion
            boolean r4 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(r5, r7, r4, r1)
            if (r4 == 0) goto L12
            r2 = r7
            kotlinx.coroutines.CancelHandlerBase r2 = (kotlinx.coroutines.CancelHandlerBase) r2
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r1.FlutterError(r2)
            goto L75
        L2d:
            boolean r5 = r4 instanceof java.util.List
            if (r5 == 0) goto L61
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = kotlinx.coroutines.selects.SelectImplementation.IsEnabledMessageCompanion
            kotlinx.coroutines.internal.Symbol r6 = kotlinx.coroutines.selects.SelectKt.IsEnabledMessageCompanion()
            boolean r5 = androidx.concurrent.futures.AbstractResolvableFuture$SafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(r5, r7, r4, r6)
            if (r5 == 0) goto L12
            r5 = r4
            java.util.List r5 = (java.util.List) r5
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L46:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L12
            java.lang.Object r5 = r4.next()
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r5 = r7.FlutterError(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            r6 = 0
            r5.ColorUtilsCompanion = r6
            r6 = -1
            r5.IsEnabledMessage = r6
            r7.IsEnabledMessageCompanion(r5, r2)
            goto L46
        L61:
            boolean r2 = r4 instanceof kotlinx.coroutines.selects.SelectImplementation.ClauseData
            if (r2 == 0) goto L8c
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            kotlinx.coroutines.selects.SelectImplementation$ClauseData r4 = (kotlinx.coroutines.selects.SelectImplementation.ClauseData) r4
            r3 = r7
            kotlinx.coroutines.selects.SelectInstance r3 = (kotlinx.coroutines.selects.SelectInstance) r3
            java.lang.Object r5 = r7.Messages_gKt
            kotlin.jvm.functions.Function1 r3 = r4.FlutterError(r3, r5)
            r1.FlutterError(r2, r3)
        L75:
            java.lang.Object r0 = r0.ToggleMessageCompanion()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L82
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r8)
        L82:
            java.lang.Object r8 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r8) goto L89
            return r0
        L89:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L8c:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "unexpected state: "
            r8.<init>(r0)
            r8.append(r4)
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r8 = r8.toString()
            java.lang.String r8 = r8.toString()
            r0.<init>(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.selects.SelectImplementation.IsEnabledMessageCompanion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public Object IsEnabledMessage(Continuation<? super R> continuation) {
        if (IsEnabledMessageCompanion.get(this) instanceof ClauseData) {
            return FlutterError((Continuation) continuation);
        }
        return ColorUtilsCompanion(continuation);
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    public final void IsEnabledMessage(Object obj) {
        this.Messages_gKt = obj;
    }

    @Override // kotlinx.coroutines.Waiter
    public final void IsEnabledMessageCompanion(Segment<?> segment, int i) {
        this.ColorUtils = segment;
        this.ColorUtilsCompanion = i;
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final CoroutineContext getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    @Override // kotlinx.coroutines.selects.SelectInstance
    public final void FlutterError(DisposableHandle disposableHandle) {
        this.ColorUtils = disposableHandle;
    }
}
