package androidx.paging;

import androidx.paging.PagedList;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Cancellable;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "PagedList is deprecated and has been replaced by PagingData")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0001\u0004"}, d2 = {"Landroidx/paging/RxPagedListBuilder;", "", "Key", "Value", "PagingObservableOnSubscribe"}, k = 1, mv = {1, 4, 2})
public final class RxPagedListBuilder<Key, Value> {

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\u00050\u00042\u00020\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\u00072\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\u00050\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u00118\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00148\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\f\u001a\u00020\u00168\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00030\u00058\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001cR\"\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\u00050\u000e8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001d\u001a\u00020 8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010!\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010#R\u0014\u0010%\u001a\u00020 8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R&\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030&0\u00148\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0015R\u0014\u0010*\u001a\u00020'8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b(\u0010)"}, d2 = {"Landroidx/paging/RxPagedListBuilder$PagingObservableOnSubscribe;", "", "Key", "Value", "Lio/reactivex/ObservableOnSubscribe;", "Landroidx/paging/PagedList;", "Lio/reactivex/functions/Cancellable;", "", "ColorUtils", "()V", "", "p0", "FlutterError", "(Z)V", "Lio/reactivex/ObservableEmitter;", "subscribe", "(Lio/reactivex/ObservableEmitter;)V", "Landroidx/paging/PagedList$BoundaryCallback;", "Landroidx/paging/PagedList$BoundaryCallback;", "IsEnabledMessage", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "Landroidx/paging/PagedList$Config;", "ColorUtilsCompanion", "Landroidx/paging/PagedList$Config;", "IsEnabledMessageCompanion", "Landroidx/paging/PagedList;", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/Job;", "ToggleMessage", "Lio/reactivex/ObservableEmitter;", "WakelockPlusApi", "Lkotlinx/coroutines/CoroutineDispatcher;", "Messages_gKt", "Lkotlinx/coroutines/CoroutineDispatcher;", "Z", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Landroidx/paging/PagingSource;", "Ljava/lang/Runnable;", "WakelockPlusApiCompanioncodec2", "Ljava/lang/Runnable;", "ArtificialStackFrames"}, k = 1, mv = {1, 4, 2})
    public static final class PagingObservableOnSubscribe<Key, Value> implements ObservableOnSubscribe<PagedList<Value>>, Cancellable {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final PagedList.BoundaryCallback<Value> IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final PagedList.Config FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private Job ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final Function0<Unit> ColorUtils;
        private PagedList<Value> IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        private final CoroutineDispatcher ToggleMessage;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        private ObservableEmitter<PagedList<Value>> WakelockPlusApi;

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        private final Function0<PagingSource<Key, Value>> WakelockPlusApiCompanion;

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        private boolean Messages_gKt;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        private final CoroutineDispatcher ToggleMessageCompanion;

        /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
        private final Runnable ArtificialStackFrames;

        public static final /* synthetic */ ObservableEmitter IsEnabledMessageCompanion(PagingObservableOnSubscribe pagingObservableOnSubscribe) {
            ObservableEmitter<PagedList<Value>> observableEmitter = pagingObservableOnSubscribe.WakelockPlusApi;
            if (observableEmitter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            return observableEmitter;
        }

        @Override // io.reactivex.ObservableOnSubscribe
        public final void subscribe(ObservableEmitter<PagedList<Value>> p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.WakelockPlusApi = p0;
            p0.setCancellable(this);
            if (this.Messages_gKt) {
                p0.onNext(this.IsEnabledMessageCompanion);
                this.Messages_gKt = false;
            }
            FlutterError(false);
        }

        @Override // io.reactivex.functions.Cancellable
        public final void ColorUtils() {
            PagingSource<?, Value> pagingSourceIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            Function0<Unit> function0 = this.ColorUtils;
            Intrinsics.checkNotNullParameter(function0, "");
            pagingSourceIsEnabledMessageCompanion.ColorUtilsCompanion.remove(function0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void FlutterError(boolean p0) {
            Job job = this.ColorUtilsCompanion;
            if (job == null || p0) {
                if (job != null) {
                    job.cancel((CancellationException) null);
                }
                this.ColorUtilsCompanion = BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(GlobalScope.INSTANCE, this.ToggleMessage, null, new RxPagedListBuilder$PagingObservableOnSubscribe$invalidate$1(this, null), 2, null);
            }
        }

        public static final /* synthetic */ void FlutterError(PagingObservableOnSubscribe pagingObservableOnSubscribe, PagedList pagedList, PagedList pagedList2) {
            pagedList.WakelockPlusApiCompanion = null;
            pagedList2.WakelockPlusApiCompanion = pagingObservableOnSubscribe.ArtificialStackFrames;
        }
    }
}
