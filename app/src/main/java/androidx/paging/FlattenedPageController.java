package androidx.paging;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u00020\u000b2\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\"\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/FlattenedPageController;", "", "T", "<init>", "()V", "Landroidx/paging/TemporaryDownstream;", "ColorUtilsCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/collections/IndexedValue;", "Landroidx/paging/PageEvent;", "p0", "", "FlutterError", "(Lkotlin/collections/IndexedValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/FlattenedPageEventStorage;", "IsEnabledMessage", "Landroidx/paging/FlattenedPageEventStorage;", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "ColorUtils", "", "Ljava/util/List;"}, k = 1, mv = {1, 4, 2})
final class FlattenedPageController<T> {
    private final FlattenedPageEventStorage<T> IsEnabledMessage = new FlattenedPageEventStorage<>();

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private List<TemporaryDownstream<T>> FlutterError = CollectionsKt.emptyList();

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Mutex ColorUtils = MutexKt.IsEnabledMessageCompanion();

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x01d3: INVOKE (r7 I:kotlinx.coroutines.sync.Mutex), (r3 I:java.lang.Object) INTERFACE call: kotlinx.coroutines.sync.Mutex.ColorUtils(java.lang.Object):void A[MD:(java.lang.Object):void (m)] (LINE:303), block:B:64:0x01d3 */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0196 A[Catch: all -> 0x01d2, TryCatch #0 {all -> 0x01d2, blocks: (B:13:0x0040, B:57:0x01b2, B:52:0x0190, B:54:0x0196, B:60:0x01c6, B:59:0x01c2, B:22:0x0075, B:24:0x0087, B:29:0x00a5, B:51:0x017e, B:30:0x00b8, B:31:0x00d1, B:33:0x00d7, B:34:0x00ec, B:35:0x010a, B:37:0x010e, B:40:0x0131, B:42:0x013f, B:43:0x0147, B:44:0x0150, B:45:0x0151, B:47:0x015f, B:48:0x0167, B:50:0x016b), top: B:66:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c2 A[Catch: all -> 0x01d2, TryCatch #0 {all -> 0x01d2, blocks: (B:13:0x0040, B:57:0x01b2, B:52:0x0190, B:54:0x0196, B:60:0x01c6, B:59:0x01c2, B:22:0x0075, B:24:0x0087, B:29:0x00a5, B:51:0x017e, B:30:0x00b8, B:31:0x00d1, B:33:0x00d7, B:34:0x00ec, B:35:0x010a, B:37:0x010e, B:40:0x0131, B:42:0x013f, B:43:0x0147, B:44:0x0150, B:45:0x0151, B:47:0x015f, B:48:0x0167, B:50:0x016b), top: B:66:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c6 A[Catch: all -> 0x01d2, TRY_LEAVE, TryCatch #0 {all -> 0x01d2, blocks: (B:13:0x0040, B:57:0x01b2, B:52:0x0190, B:54:0x0196, B:60:0x01c6, B:59:0x01c2, B:22:0x0075, B:24:0x0087, B:29:0x00a5, B:51:0x017e, B:30:0x00b8, B:31:0x00d1, B:33:0x00d7, B:34:0x00ec, B:35:0x010a, B:37:0x010e, B:40:0x0131, B:42:0x013f, B:43:0x0147, B:44:0x0150, B:45:0x0151, B:47:0x015f, B:48:0x0167, B:50:0x016b), top: B:66:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x01af -> B:57:0x01b2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object FlutterError(kotlin.collections.IndexedValue<? extends androidx.paging.PageEvent<T>> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 471
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.FlattenedPageController.FlutterError(kotlin.collections.IndexedValue, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0164 A[Catch: all -> 0x019e, TryCatch #1 {all -> 0x019e, blocks: (B:48:0x015e, B:50:0x0164, B:52:0x016c, B:53:0x016f, B:24:0x0072, B:26:0x008b, B:47:0x0155, B:27:0x00c2, B:29:0x00d7, B:30:0x00df, B:32:0x00ee, B:33:0x00f6, B:35:0x0105, B:36:0x010d, B:38:0x0113, B:40:0x0121, B:41:0x0129, B:43:0x0137, B:44:0x013f, B:46:0x014d), top: B:65:0x0072 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtilsCompanion(kotlin.coroutines.Continuation<? super androidx.paging.TemporaryDownstream<T>> r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.FlattenedPageController.ColorUtilsCompanion(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
