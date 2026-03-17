package androidx.paging;

import androidx.paging.LoadState;
import androidx.paging.PageFetcherSnapshotState;
import androidx.paging.PagingSource;
import androidx.paging.ViewportHint;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001B\u0085\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0010\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\nH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0017J#\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u001aH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0006\u0010\u0004\u001a\u00020\u00192\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001eJ%\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00192\b\u0010\u0006\u001a\u0004\u0018\u00010\u001fH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010 J%\u0010\u0016\u001a\u00020\n*\b\u0012\u0004\u0012\u00020!0\t2\u0006\u0010\u0004\u001a\u00020\u0019H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\"J9\u0010$\u001a\u0004\u0018\u00018\u0000*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#2\u0006\u0010\u0004\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020!2\u0006\u0010\b\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J+\u0010\u0018\u001a\u00020\n*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#2\u0006\u0010\u0004\u001a\u00020\u0019H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010&R\u0014\u0010(\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010'R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010*R\u0016\u0010\u0016\u001a\u0004\u0018\u00018\u00008\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b(\u0010+R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010\u0018\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010/R \u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000101008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010,\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00109R#\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0001010\t8\u0007¢\u0006\f\n\u0004\b7\u0010:\u001a\u0004\b\u001b\u0010;R&\u00105\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0001X\u0081\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b(\u0010>R\"\u0010A\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00108\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b?\u0010@R(\u0010D\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\b\u0016\u0010CR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bE\u0010:R \u0010E\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010G8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bF\u0010HR\u0014\u0010?\u001a\u00020\f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bD\u0010I\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/PageFetcherSnapshot;", "", "Key", "Value", "p0", "Landroidx/paging/PagingSource;", "p1", "Landroidx/paging/PagingConfig;", "p2", "Lkotlinx/coroutines/flow/Flow;", "", "p3", "", "p4", "Landroidx/paging/RemoteMediatorConnection;", "p5", "Landroidx/paging/PagingState;", "p6", "Lkotlin/Function0;", "p7", "<init>", "(Ljava/lang/Object;Landroidx/paging/PagingSource;Landroidx/paging/PagingConfig;Lkotlinx/coroutines/flow/Flow;ZLandroidx/paging/RemoteMediatorConnection;Landroidx/paging/PagingState;Lkotlin/jvm/functions/Function0;)V", "IsEnabledMessage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ColorUtils", "Landroidx/paging/LoadType;", "Landroidx/paging/GenerationalViewportHint;", "ColorUtilsCompanion", "(Landroidx/paging/LoadType;Landroidx/paging/GenerationalViewportHint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/PagingSource$LoadParams;", "(Landroidx/paging/LoadType;Ljava/lang/Object;)Landroidx/paging/PagingSource$LoadParams;", "Landroidx/paging/ViewportHint;", "(Landroidx/paging/LoadType;Landroidx/paging/ViewportHint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "(Lkotlinx/coroutines/flow/Flow;Landroidx/paging/LoadType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/PageFetcherSnapshotState;", "IsEnabledMessageCompanion", "(Landroidx/paging/PageFetcherSnapshotState;Landroidx/paging/LoadType;II)Ljava/lang/Object;", "(Landroidx/paging/PageFetcherSnapshotState;Landroidx/paging/LoadType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/PagingConfig;", "FlutterError", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Ljava/lang/Object;", "ToggleMessageCompanion", "Lkotlin/jvm/functions/Function0;", "Landroidx/paging/ViewportHint$Access;", "Landroidx/paging/ViewportHint$Access;", "Lkotlinx/coroutines/channels/Channel;", "Landroidx/paging/PageEvent;", "ToggleMessage", "Lkotlinx/coroutines/channels/Channel;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "WakelockPlusApiCompanion", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Messages_gKt", "Lkotlinx/coroutines/CompletableJob;", "Lkotlinx/coroutines/CompletableJob;", "Lkotlinx/coroutines/flow/Flow;", "()Lkotlinx/coroutines/flow/Flow;", "WakelockPlusApi", "Landroidx/paging/PagingSource;", "()Landroidx/paging/PagingSource;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/paging/PagingState;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/paging/RemoteMediatorConnection;", "()Landroidx/paging/RemoteMediatorConnection;", "WakelockPlusApiCodec", "WakelockPlusApiCompanioncodec2", "ArtificialStackFrames", "Landroidx/paging/PageFetcherSnapshotState$Holder;", "Landroidx/paging/PageFetcherSnapshotState$Holder;", "Z"}, k = 1, mv = {1, 4, 2})
public final class PageFetcherSnapshot<Key, Value> {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final PageFetcherSnapshotState.Holder<Key, Value> WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PagingConfig FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final MutableSharedFlow<ViewportHint> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Key IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    ViewportHint.Access ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final CompletableJob ToggleMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Flow<PageEvent<Value>> WakelockPlusApi;
    private final Channel<PageEvent<Value>> ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Function0<Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final PagingSource<Key, Value> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final boolean WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final AtomicBoolean Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final RemoteMediatorConnection<Key, Value> WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final PagingState<Key, Value> WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Flow<Unit> ArtificialStackFrames;

    /* JADX INFO: renamed from: androidx.paging.PageFetcherSnapshot$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Key", "Value", "", "IsEnabledMessage", "()V"}, k = 3, mv = {1, 4, 2})
    static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        public static final AnonymousClass1 IsEnabledMessageCompanion = new AnonymousClass1();

        public final void IsEnabledMessage() {
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Unit invoke() {
            IsEnabledMessage();
            return Unit.INSTANCE;
        }

        AnonymousClass1() {
            super(0);
        }
    }

    public PageFetcherSnapshot(Key key, PagingSource<Key, Value> pagingSource, PagingConfig pagingConfig, Flow<Unit> flow, boolean z, RemoteMediatorConnection<Key, Value> remoteMediatorConnection, PagingState<Key, Value> pagingState, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(pagingSource, "");
        Intrinsics.checkNotNullParameter(pagingConfig, "");
        Intrinsics.checkNotNullParameter(flow, "");
        Intrinsics.checkNotNullParameter(function0, "");
        this.IsEnabledMessage = key;
        this.WakelockPlusApiCompanion = pagingSource;
        this.FlutterError = pagingConfig;
        this.ArtificialStackFrames = flow;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = z;
        this.WakelockPlusApiCodec = remoteMediatorConnection;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = pagingState;
        this.ColorUtilsCompanion = function0;
        if (pagingConfig.IsEnabledMessageCompanion != Integer.MIN_VALUE && !pagingSource.ColorUtilsCompanion()) {
            throw new IllegalArgumentException("PagingConfig.jumpThreshold was set, but the associated PagingSource has not marked support for jumps by overriding PagingSource.jumpingSupported to true.".toString());
        }
        this.IsEnabledMessageCompanion = SharedFlowKt.FlutterError(1, 0, null, 6);
        this.Messages_gKt = new AtomicBoolean(false);
        this.ToggleMessage = ChannelKt.ColorUtilsCompanion(-2, null, 6);
        this.WakelockPlusApiCompanioncodec2 = new PageFetcherSnapshotState.Holder<>(pagingConfig);
        CompletableJob completableJobIsEnabledMessage$default = JobKt__JobKt.IsEnabledMessage$default(null, 1, null);
        this.ToggleMessageCompanion = completableJobIsEnabledMessage$default;
        this.WakelockPlusApi = CancelableChannelFlowKt.ColorUtilsCompanion(completableJobIsEnabledMessage$default, new PageFetcherSnapshot$pageEventFlow$1(this, null));
    }

    public static final /* synthetic */ void ColorUtilsCompanion(PageFetcherSnapshot pageFetcherSnapshot, CoroutineScope coroutineScope) {
        if (pageFetcherSnapshot.FlutterError.IsEnabledMessageCompanion != Integer.MIN_VALUE) {
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, null, new PageFetcherSnapshot$startConsumingHints$1(pageFetcherSnapshot, null), 3, null);
        }
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, null, new PageFetcherSnapshot$startConsumingHints$2(pageFetcherSnapshot, null), 3, null);
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, null, new PageFetcherSnapshot$startConsumingHints$3(pageFetcherSnapshot, null), 3, null);
    }

    final /* synthetic */ Object ColorUtilsCompanion(LoadType loadType, ViewportHint viewportHint, Continuation<? super Unit> continuation) throws Throwable {
        if (WhenMappings.$EnumSwitchMapping$1[loadType.ordinal()] == 1) {
            Object objColorUtils = ColorUtils(continuation);
            if (objColorUtils == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objColorUtils;
            }
        } else {
            if (viewportHint == null) {
                throw new IllegalStateException("Cannot retry APPEND / PREPEND load on PagingSource without ViewportHint".toString());
            }
            this.IsEnabledMessageCompanion.FlutterError(viewportHint);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(kotlin.coroutines.Continuation<? super androidx.paging.PagingState<Key, Value>> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.paging.PageFetcherSnapshot$currentPagingState$1
            if (r0 == 0) goto L14
            r0 = r6
            androidx.paging.PageFetcherSnapshot$currentPagingState$1 r0 = (androidx.paging.PageFetcherSnapshot$currentPagingState$1) r0
            int r1 = r0.ColorUtilsCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.ColorUtilsCompanion
            int r6 = r6 + r2
            r0.ColorUtilsCompanion = r6
            goto L19
        L14:
            androidx.paging.PageFetcherSnapshot$currentPagingState$1 r0 = new androidx.paging.PageFetcherSnapshot$currentPagingState$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.ColorUtils
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.ColorUtilsCompanion
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r1 = r0.IsEnabledMessage
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            java.lang.Object r2 = r0.IsEnabledMessageCompanion
            androidx.paging.PageFetcherSnapshotState$Holder r2 = (androidx.paging.PageFetcherSnapshotState.Holder) r2
            java.lang.Object r0 = r0.FlutterError
            androidx.paging.PageFetcherSnapshot r0 = (androidx.paging.PageFetcherSnapshot) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L59
        L37:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3f:
            kotlin.ResultKt.throwOnFailure(r6)
            androidx.paging.PageFetcherSnapshotState$Holder<Key, Value> r2 = r5.WakelockPlusApiCompanioncodec2
            kotlinx.coroutines.sync.Mutex r6 = androidx.paging.PageFetcherSnapshotState.Holder.IsEnabledMessage(r2)
            r0.FlutterError = r5
            r0.IsEnabledMessageCompanion = r2
            r0.IsEnabledMessage = r6
            r0.ColorUtilsCompanion = r3
            java.lang.Object r0 = r6.ColorUtils(r4, r0)
            if (r0 != r1) goto L57
            return r1
        L57:
            r0 = r5
            r1 = r6
        L59:
            androidx.paging.PageFetcherSnapshotState r6 = androidx.paging.PageFetcherSnapshotState.Holder.ColorUtilsCompanion(r2)     // Catch: java.lang.Throwable -> L67
            androidx.paging.ViewportHint$Access r0 = r0.ColorUtils     // Catch: java.lang.Throwable -> L67
            androidx.paging.PagingState r6 = r6.FlutterError(r0)     // Catch: java.lang.Throwable -> L67
            r1.ColorUtils(r4)
            return r6
        L67:
            r6 = move-exception
            r1.ColorUtils(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshot.IsEnabledMessage(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final PagingSource.LoadParams<Key> ColorUtilsCompanion(LoadType p0, Key p1) {
        PagingSource.LoadParams.Companion companion = PagingSource.LoadParams.INSTANCE;
        return PagingSource.LoadParams.Companion.IsEnabledMessage(p0, p1, p0 == LoadType.REFRESH ? this.FlutterError.ColorUtils : this.FlutterError.ColorUtilsCompanion, this.FlutterError.FlutterError);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02b0 A[Catch: all -> 0x02d7, TRY_LEAVE, TryCatch #2 {all -> 0x02d7, blocks: (B:109:0x0296, B:111:0x02b0), top: B:129:0x0296 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0112 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0130 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0182 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x019d A[Catch: all -> 0x026f, TryCatch #6 {all -> 0x026f, blocks: (B:56:0x0183, B:58:0x019d, B:59:0x01aa, B:61:0x01b3, B:62:0x01c0), top: B:136:0x0183 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b3 A[Catch: all -> 0x026f, TryCatch #6 {all -> 0x026f, blocks: (B:56:0x0183, B:58:0x019d, B:59:0x01aa, B:61:0x01b3, B:62:0x01c0), top: B:136:0x0183 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0202 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0261  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v32, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v9, types: [kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ java.lang.Object ColorUtils(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 766
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshot.ColorUtils(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:184:0x0602, code lost:
    
        r19 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x08a1, code lost:
    
        r2 = r12;
        r12 = r13;
        r0 = r15;
        r13 = r11;
        r11 = r14;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:157:0x056e, B:159:0x0577], limit reached: 326 */
    /* JADX WARN: Path cross not found for [B:203:0x0650, B:199:0x0645], limit reached: 326 */
    /* JADX WARN: Path cross not found for [B:259:0x081c, B:262:0x0827], limit reached: 326 */
    /* JADX WARN: Path cross not found for [B:265:0x082c, B:268:0x0836], limit reached: 326 */
    /* JADX WARN: Removed duplicated region for block: B:112:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x04d1 A[Catch: all -> 0x011c, TryCatch #7 {all -> 0x011c, blocks: (B:134:0x04b9, B:136:0x04d1, B:141:0x04f4, B:21:0x0117), top: B:309:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0548 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x07be A[Catch: all -> 0x08c2, TryCatch #0 {all -> 0x08c2, blocks: (B:233:0x0746, B:237:0x075f, B:243:0x07a8, B:245:0x07be, B:247:0x07c8, B:249:0x07cc, B:251:0x07d9, B:250:0x07d3, B:252:0x07de, B:256:0x0812, B:238:0x0768, B:239:0x0798, B:290:0x08a8, B:291:0x08c1, B:14:0x008b, B:17:0x00c3), top: B:309:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x07cc A[Catch: all -> 0x08c2, TryCatch #0 {all -> 0x08c2, blocks: (B:233:0x0746, B:237:0x075f, B:243:0x07a8, B:245:0x07be, B:247:0x07c8, B:249:0x07cc, B:251:0x07d9, B:250:0x07d3, B:252:0x07de, B:256:0x0812, B:238:0x0768, B:239:0x0798, B:290:0x08a8, B:291:0x08c1, B:14:0x008b, B:17:0x00c3), top: B:309:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x07d3 A[Catch: all -> 0x08c2, TryCatch #0 {all -> 0x08c2, blocks: (B:233:0x0746, B:237:0x075f, B:243:0x07a8, B:245:0x07be, B:247:0x07c8, B:249:0x07cc, B:251:0x07d9, B:250:0x07d3, B:252:0x07de, B:256:0x0812, B:238:0x0768, B:239:0x0798, B:290:0x08a8, B:291:0x08c1, B:14:0x008b, B:17:0x00c3), top: B:309:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0808 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x087e  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0887  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x08a7  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0661 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x029d A[Catch: all -> 0x08d6, TryCatch #3 {all -> 0x08d6, blocks: (B:43:0x023e, B:67:0x02ee, B:49:0x0254, B:50:0x025b, B:51:0x025c, B:53:0x026b, B:54:0x0277, B:56:0x0281, B:58:0x029a, B:59:0x029d, B:61:0x02b4, B:64:0x02d2, B:66:0x02eb), top: B:314:0x023e }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0319 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0339 A[Catch: all -> 0x08cf, TRY_LEAVE, TryCatch #8 {all -> 0x08cf, blocks: (B:72:0x0324, B:74:0x0339), top: B:322:0x0324 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x03a8  */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v107 */
    /* JADX WARN: Type inference failed for: r0v53 */
    /* JADX WARN: Type inference failed for: r0v62, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v64, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v78 */
    /* JADX WARN: Type inference failed for: r11v43 */
    /* JADX WARN: Type inference failed for: r11v45, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v49 */
    /* JADX WARN: Type inference failed for: r11v58, types: [androidx.paging.PageFetcherSnapshot] */
    /* JADX WARN: Type inference failed for: r11v62 */
    /* JADX WARN: Type inference failed for: r11v63 */
    /* JADX WARN: Type inference failed for: r12v33, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v49 */
    /* JADX WARN: Type inference failed for: r13v57, types: [androidx.paging.PageFetcherSnapshot, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v59 */
    /* JADX WARN: Type inference failed for: r13v61 */
    /* JADX WARN: Type inference failed for: r13v64 */
    /* JADX WARN: Type inference failed for: r13v65 */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r15v33 */
    /* JADX WARN: Type inference failed for: r15v37 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r20v6 */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v28, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v6, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v63 */
    /* JADX WARN: Type inference failed for: r7v15, types: [T] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.paging.PageFetcherSnapshot] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:276:0x0867 -> B:315:0x086f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ java.lang.Object ColorUtilsCompanion(androidx.paging.LoadType r22, androidx.paging.GenerationalViewportHint r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshot.ColorUtilsCompanion(androidx.paging.LoadType, androidx.paging.GenerationalViewportHint, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ java.lang.Object ColorUtils(androidx.paging.PageFetcherSnapshotState<Key, Value> r6, androidx.paging.LoadType r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof androidx.paging.PageFetcherSnapshot$setLoading$1
            if (r0 == 0) goto L14
            r0 = r8
            androidx.paging.PageFetcherSnapshot$setLoading$1 r0 = (androidx.paging.PageFetcherSnapshot$setLoading$1) r0
            int r1 = r0.FlutterError
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.FlutterError
            int r8 = r8 + r2
            r0.FlutterError = r8
            goto L19
        L14:
            androidx.paging.PageFetcherSnapshot$setLoading$1 r0 = new androidx.paging.PageFetcherSnapshot$setLoading$1
            r0.<init>(r5, r8)
        L19:
            java.lang.Object r8 = r0.ColorUtils
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.FlutterError
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r8)
            goto L54
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.paging.LoadState$Loading r8 = androidx.paging.LoadState.Loading.INSTANCE
            androidx.paging.LoadState r8 = (androidx.paging.LoadState) r8
            boolean r6 = r6.ColorUtilsCompanion(r7, r8)
            if (r6 == 0) goto L54
            kotlinx.coroutines.channels.Channel<androidx.paging.PageEvent<Value>> r6 = r5.ToggleMessage
            androidx.paging.PageEvent$LoadStateUpdate r8 = new androidx.paging.PageEvent$LoadStateUpdate
            androidx.paging.LoadState$Loading r2 = androidx.paging.LoadState.Loading.INSTANCE
            androidx.paging.LoadState r2 = (androidx.paging.LoadState) r2
            r4 = 0
            r8.<init>(r7, r4, r2)
            r0.FlutterError = r3
            java.lang.Object r6 = r6.IsEnabledMessage(r8, r0)
            if (r6 != r1) goto L54
            return r1
        L54:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshot.ColorUtils(androidx.paging.PageFetcherSnapshotState, androidx.paging.LoadType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Key IsEnabledMessageCompanion(PageFetcherSnapshotState<Key, Value> pageFetcherSnapshotState, LoadType loadType, int i, int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(loadType, "");
        int i4 = PageFetcherSnapshotState.WhenMappings.$EnumSwitchMapping$0[loadType.ordinal()];
        if (i4 != 1) {
            if (i4 == 2) {
                i3 = pageFetcherSnapshotState.Messages_gKt;
            } else {
                if (i4 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i3 = pageFetcherSnapshotState.FlutterError;
            }
            if (i != i3 || (pageFetcherSnapshotState.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(loadType) instanceof LoadState.Error) || i2 >= this.FlutterError.WakelockPlusApiCompanion) {
                return null;
            }
            if (loadType == LoadType.PREPEND) {
                return (Key) ((PagingSource.LoadResult.Page) CollectionsKt.first((List) pageFetcherSnapshotState.ColorUtilsCompanion())).ToggleMessageCompanion();
            }
            return (Key) ((PagingSource.LoadResult.Page) CollectionsKt.last((List) pageFetcherSnapshotState.ColorUtilsCompanion())).IsEnabledMessage();
        }
        throw new IllegalArgumentException("Cannot get loadId for loadType: REFRESH");
    }

    final /* synthetic */ Object IsEnabledMessage(Flow<Integer> flow, final LoadType loadType, Continuation<? super Unit> continuation) {
        Object objCollect = FlowKt.IsEnabledMessageCompanion(FlowExtKt.IsEnabledMessageCompanion(FlowExtKt.FlutterError(flow, new PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$simpleFlatMapLatest$1(null, this, loadType)), new PageFetcherSnapshot$collectAsGenerationalViewportHints$3(loadType, null))).collect(new FlowCollector<GenerationalViewportHint>() { // from class: androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$$inlined$collect$1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(GenerationalViewportHint generationalViewportHint, Continuation continuation2) throws Throwable {
                Object objColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion(loadType, generationalViewportHint, (Continuation<? super Unit>) continuation2);
                return objColorUtilsCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtilsCompanion : Unit.INSTANCE;
            }
        }, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final RemoteMediatorConnection<Key, Value> IsEnabledMessage() {
        return this.WakelockPlusApiCodec;
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;

        static {
            int[] iArr = new int[LoadType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[LoadType.REFRESH.ordinal()] = 1;
            int[] iArr2 = new int[LoadType.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[LoadType.REFRESH.ordinal()] = 1;
            int[] iArr3 = new int[LoadType.values().length];
            $EnumSwitchMapping$2 = iArr3;
            iArr3[LoadType.PREPEND.ordinal()] = 1;
            iArr3[LoadType.APPEND.ordinal()] = 2;
            iArr3[LoadType.REFRESH.ordinal()] = 3;
            int[] iArr4 = new int[LoadType.values().length];
            $EnumSwitchMapping$3 = iArr4;
            iArr4[LoadType.PREPEND.ordinal()] = 1;
            iArr4[LoadType.APPEND.ordinal()] = 2;
            int[] iArr5 = new int[LoadType.values().length];
            $EnumSwitchMapping$4 = iArr5;
            iArr5[LoadType.PREPEND.ordinal()] = 1;
        }
    }

    public final PagingSource<Key, Value> FlutterError() {
        return this.WakelockPlusApiCompanion;
    }

    public final Flow<PageEvent<Value>> ColorUtilsCompanion() {
        return this.WakelockPlusApi;
    }
}
