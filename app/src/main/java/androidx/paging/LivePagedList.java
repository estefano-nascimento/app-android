package androidx.paging;

import androidx.paging.PagedList;
import androidx.view.LiveData;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00050\u0004J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\t\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u001c\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R&\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\"0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0012R\u0014\u0010\u001b\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010%"}, d2 = {"Landroidx/paging/LivePagedList;", "", "Key", "Value", "Landroidx/lifecycle/LiveData;", "Landroidx/paging/PagedList;", "", "p0", "", "ColorUtils", "(Z)V", "onActive", "()V", "Landroidx/paging/PagedList$BoundaryCallback;", "IsEnabledMessage", "Landroidx/paging/PagedList$BoundaryCallback;", "ColorUtilsCompanion", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "Landroidx/paging/PagedList$Config;", "FlutterError", "Landroidx/paging/PagedList$Config;", "IsEnabledMessageCompanion", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/paging/PagedList;", "Lkotlinx/coroutines/Job;", "ToggleMessage", "Lkotlinx/coroutines/Job;", "ToggleMessageCompanion", "Lkotlinx/coroutines/CoroutineDispatcher;", "WakelockPlusApiCompanion", "Lkotlinx/coroutines/CoroutineDispatcher;", "WakelockPlusApi", "Landroidx/paging/PagingSource;", "Messages_gKt", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;"}, k = 1, mv = {1, 4, 2})
public final class LivePagedList<Key, Value> extends LiveData<PagedList<Value>> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private PagedList<Value> FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function0<Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final PagedList.Config IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PagedList.BoundaryCallback<Value> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CoroutineScope ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Runnable ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private Job ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Function0<PagingSource<Key, Value>> Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final CoroutineDispatcher WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final CoroutineDispatcher WakelockPlusApi;

    @Override // androidx.view.LiveData
    public final void onActive() {
        super.onActive();
        ColorUtils(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ColorUtils(boolean p0) {
        Job job = this.ToggleMessageCompanion;
        if (job == null || p0) {
            if (job != null) {
                job.cancel((CancellationException) null);
            }
            this.ToggleMessageCompanion = BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.ColorUtils, this.WakelockPlusApi, null, new LivePagedList$invalidate$1(this, null), 2, null);
        }
    }

    public static final /* synthetic */ void ColorUtils(LivePagedList livePagedList, PagedList pagedList, PagedList pagedList2) {
        pagedList.WakelockPlusApiCompanion = null;
        pagedList2.WakelockPlusApiCompanion = livePagedList.ToggleMessage;
    }
}
