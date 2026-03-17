package androidx.paging;

import androidx.paging.LoadState;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\b\u0012\u0004\u0012\u00028\u00010\u0005R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/paging/PagingDataAdapter;", "", "T", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/paging/AsyncPagingDataDiffer;", "IsEnabledMessageCompanion", "Landroidx/paging/AsyncPagingDataDiffer;", "ColorUtils", "", "FlutterError", "Z"}, k = 1, mv = {1, 4, 2})
public abstract class PagingDataAdapter<T, VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    private boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final AsyncPagingDataDiffer<T> ColorUtils;

    /* JADX INFO: renamed from: androidx.paging.PagingDataAdapter$1, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "VH", "", "IsEnabledMessage", "()V"}, k = 3, mv = {1, 4, 2})
    static final class AnonymousClass1 extends Lambda implements Function0<Unit> {
        final /* synthetic */ PagingDataAdapter ColorUtils;

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Unit invoke() {
            IsEnabledMessage();
            return Unit.INSTANCE;
        }

        public final void IsEnabledMessage() {
            if (this.ColorUtils.getStateRestorationPolicy() != RecyclerView.Adapter.StateRestorationPolicy.PREVENT || this.ColorUtils.FlutterError) {
                return;
            }
            this.ColorUtils.setStateRestorationPolicy(RecyclerView.Adapter.StateRestorationPolicy.ALLOW);
        }
    }

    /* JADX INFO: renamed from: androidx.paging.PagingDataAdapter$2, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/paging/PagingDataAdapter$2;", "Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver;", "", "p0", "p1", "", "onItemRangeInserted", "(II)V"}, k = 1, mv = {1, 4, 2})
    public static final class AnonymousClass2 extends RecyclerView.AdapterDataObserver {
        final /* synthetic */ AnonymousClass1 ColorUtils;
        final /* synthetic */ PagingDataAdapter IsEnabledMessageCompanion;

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public final void onItemRangeInserted(int p0, int p1) {
            this.ColorUtils.IsEnabledMessage();
            this.IsEnabledMessageCompanion.unregisterAdapterDataObserver(this);
            super.onItemRangeInserted(p0, p1);
        }
    }

    /* JADX INFO: renamed from: androidx.paging.PagingDataAdapter$3, reason: invalid class name */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/paging/PagingDataAdapter$3;", "Lkotlin/Function1;", "Landroidx/paging/CombinedLoadStates;", "", "", "IsEnabledMessageCompanion", "Z"}, k = 1, mv = {1, 4, 2})
    public static final class AnonymousClass3 implements Function1<CombinedLoadStates, Unit> {
        final /* synthetic */ PagingDataAdapter ColorUtils;
        final /* synthetic */ AnonymousClass1 IsEnabledMessage;
        private boolean IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(CombinedLoadStates combinedLoadStates) {
            CombinedLoadStates combinedLoadStates2 = combinedLoadStates;
            Intrinsics.checkNotNullParameter(combinedLoadStates2, "");
            if (this.IsEnabledMessageCompanion) {
                this.IsEnabledMessageCompanion = false;
            } else if (combinedLoadStates2.getColorUtilsCompanion().getFlutterError() instanceof LoadState.NotLoading) {
                this.IsEnabledMessage.IsEnabledMessage();
                PagingDataAdapter pagingDataAdapter = this.ColorUtils;
                AnonymousClass3 anonymousClass3 = this;
                Intrinsics.checkNotNullParameter(anonymousClass3, "");
                AsyncPagingDataDiffer<T> asyncPagingDataDiffer = pagingDataAdapter.ColorUtils;
                Intrinsics.checkNotNullParameter(anonymousClass3, "");
                AsyncPagingDataDiffer$differBase$1 asyncPagingDataDiffer$differBase$1 = asyncPagingDataDiffer.ColorUtils;
                Intrinsics.checkNotNullParameter(anonymousClass3, "");
                asyncPagingDataDiffer$differBase$1.ToggleMessage.remove(anonymousClass3);
            }
            return Unit.INSTANCE;
        }
    }
}
