package androidx.paging;

import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\n8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0016\u0010\f\u001a\u00020\u000f8\u0001@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019"}, d2 = {"Landroidx/paging/AsyncPagingDataDiffer;", "", "T", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "IsEnabledMessageCompanion", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Landroidx/paging/AsyncPagingDataDiffer$differBase$1;", "IsEnabledMessage", "Landroidx/paging/AsyncPagingDataDiffer$differBase$1;", "ColorUtils", "Landroidx/paging/DifferCallback;", "Landroidx/paging/DifferCallback;", "FlutterError", "()Landroidx/paging/DifferCallback;", "ColorUtilsCompanion", "", "Z", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/concurrent/atomic/AtomicInteger;", "Landroidx/recyclerview/widget/ListUpdateCallback;", "Messages_gKt", "Landroidx/recyclerview/widget/ListUpdateCallback;", "ToggleMessageCompanion", "Lkotlinx/coroutines/CoroutineDispatcher;", "ToggleMessage", "Lkotlinx/coroutines/CoroutineDispatcher;", "WakelockPlusApi"}, k = 1, mv = {1, 4, 2})
public final class AsyncPagingDataDiffer<T> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final DifferCallback ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    boolean FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AtomicInteger IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final AsyncPagingDataDiffer$differBase$1 ColorUtils;
    private final DiffUtil.ItemCallback<T> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final ListUpdateCallback ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final CoroutineDispatcher WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final DifferCallback getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
