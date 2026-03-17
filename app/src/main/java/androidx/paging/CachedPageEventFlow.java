package androidx.paging;

import androidx.paging.multicast.Multicaster;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR#\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R&\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00130\u00128\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00158\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/paging/CachedPageEventFlow;", "", "T", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/paging/PageEvent;", "p0", "Lkotlinx/coroutines/CoroutineScope;", "p1", "<init>", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/CoroutineScope;)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "ColorUtils", "Ljava/util/concurrent/atomic/AtomicBoolean;", "IsEnabledMessage", "Lkotlinx/coroutines/flow/Flow;", "FlutterError", "()Lkotlinx/coroutines/flow/Flow;", "ColorUtilsCompanion", "Landroidx/paging/multicast/Multicaster;", "Lkotlin/collections/IndexedValue;", "Landroidx/paging/multicast/Multicaster;", "Landroidx/paging/FlattenedPageController;", "IsEnabledMessageCompanion", "Landroidx/paging/FlattenedPageController;"}, k = 1, mv = {1, 4, 2})
public final class CachedPageEventFlow<T> {
    private final AtomicBoolean ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final Multicaster<IndexedValue<PageEvent<T>>> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Flow<PageEvent<T>> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FlattenedPageController<T> FlutterError;

    public CachedPageEventFlow(Flow<? extends PageEvent<T>> flow, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(flow, "");
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        FlattenedPageController<T> flattenedPageController = new FlattenedPageController<>();
        this.FlutterError = flattenedPageController;
        this.ColorUtils = new AtomicBoolean(false);
        this.IsEnabledMessage = new Multicaster<>(coroutineScope, 0, FlowKt.FlutterError(new CachedPageEventFlow$multicastedSrc$1(this, flow, null)), false, new CachedPageEventFlow$multicastedSrc$2(flattenedPageController), true, 8, null);
        this.ColorUtilsCompanion = SimpleChannelFlowKt.IsEnabledMessage(new CachedPageEventFlow$downstreamFlow$1(this, null));
    }

    public final Flow<PageEvent<T>> FlutterError() {
        return this.ColorUtilsCompanion;
    }
}
