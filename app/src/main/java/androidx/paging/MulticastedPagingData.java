package androidx.paging;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0013\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00078\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015"}, d2 = {"Landroidx/paging/MulticastedPagingData;", "", "T", "Lkotlinx/coroutines/CoroutineScope;", "p0", "Landroidx/paging/PagingData;", "p1", "Landroidx/paging/ActiveFlowTracker;", "p2", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Landroidx/paging/PagingData;Landroidx/paging/ActiveFlowTracker;)V", "Landroidx/paging/CachedPageEventFlow;", "IsEnabledMessage", "Landroidx/paging/CachedPageEventFlow;", "FlutterError", "Landroidx/paging/PagingData;", "IsEnabledMessageCompanion", "ColorUtils", "Lkotlinx/coroutines/CoroutineScope;", "ColorUtilsCompanion", "Landroidx/paging/ActiveFlowTracker;", "()Landroidx/paging/ActiveFlowTracker;"}, k = 1, mv = {1, 4, 2})
final class MulticastedPagingData<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CoroutineScope ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ActiveFlowTracker FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final PagingData<T> IsEnabledMessageCompanion;
    final CachedPageEventFlow<T> IsEnabledMessage;

    private MulticastedPagingData(CoroutineScope coroutineScope, PagingData<T> pagingData, ActiveFlowTracker activeFlowTracker) {
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(pagingData, "");
        this.ColorUtilsCompanion = coroutineScope;
        this.IsEnabledMessageCompanion = pagingData;
        this.FlutterError = activeFlowTracker;
        this.IsEnabledMessage = new CachedPageEventFlow<>(FlowKt.ColorUtilsCompanion(FlowKt.Messages_gKt((Flow) pagingData.FlutterError(), (Function2) new MulticastedPagingData$accumulated$1(this, null)), (Function3) new MulticastedPagingData$accumulated$2(this, null)), coroutineScope);
    }

    public /* synthetic */ MulticastedPagingData(CoroutineScope coroutineScope, PagingData pagingData, ActiveFlowTracker activeFlowTracker, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(coroutineScope, pagingData, (i & 4) != 0 ? null : activeFlowTracker);
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final ActiveFlowTracker getFlutterError() {
        return this.FlutterError;
    }
}
