package androidx.paging;

import androidx.paging.LegacyPageFetcher;
import androidx.paging.LoadState;
import androidx.paging.PagedList;
import androidx.paging.PagedStorage;
import androidx.paging.PagingSource;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 B*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u00042\u00020\u00052\b\u0012\u0004\u0012\u00028\u00010\u0006:\u0001BBi\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u00172\u0006\u0010\f\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u00172\u0006\u0010\n\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ)\u0010\u0019\u001a\u00020\u00182\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u00180\u001dH\u0016¢\u0006\u0004\b\u0019\u0010 J\u0017\u0010\"\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010#J'\u0010%\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020!2\u0006\u0010\n\u001a\u00020!2\u0006\u0010\f\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010&J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020!2\u0006\u0010\n\u001a\u00020!2\u0006\u0010\f\u001a\u00020!H\u0016¢\u0006\u0004\b\u001b\u0010&J)\u0010%\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u001e2\u0010\u0010\n\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00010\u0012H\u0016¢\u0006\u0004\b%\u0010'J\u001f\u0010%\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020!2\u0006\u0010\n\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010(J\u001f\u0010\"\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020!2\u0006\u0010\n\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010(J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\u0019\u0010)J\u001f\u0010%\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u001e2\u0006\u0010\n\u001a\u00020\u001fH\u0016¢\u0006\u0004\b%\u0010)J%\u0010%\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u001e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010*H\u0002¢\u0006\u0004\b%\u0010+J\u0017\u0010%\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b%\u0010,R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010-R\"\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u000e8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b\"\u00100R\u0016\u0010$\u001a\u00020\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010%\u001a\u00020\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b3\u00102R\u0016\u0010\u0019\u001a\u00020!8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b4\u0010-R\u0016\u00101\u001a\u0004\u0018\u00018\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00103\u001a\u0004\u0018\u00018\u00008WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u00107R\u0016\u00104\u001a\u00020!8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b8\u0010-R \u00105\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001098\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b:\u0010;R&\u0010.\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b\u001b\u0010>R\u0016\u0010@\u001a\u00020!8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b?\u0010-R\u0016\u0010:\u001a\u00020\u00178\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b@\u00102R\u0014\u00108\u001a\u00020\u00178\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bA\u00102"}, d2 = {"Landroidx/paging/ContiguousPagedList;", "", "K", "V", "Landroidx/paging/PagedList;", "Landroidx/paging/PagedStorage$Callback;", "Landroidx/paging/LegacyPageFetcher$PageConsumer;", "Landroidx/paging/PagingSource;", "p0", "Lkotlinx/coroutines/CoroutineScope;", "p1", "Lkotlinx/coroutines/CoroutineDispatcher;", "p2", "p3", "Landroidx/paging/PagedList$BoundaryCallback;", "p4", "Landroidx/paging/PagedList$Config;", "p5", "Landroidx/paging/PagingSource$LoadResult$Page;", "p6", "p7", "<init>", "(Landroidx/paging/PagingSource;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlinx/coroutines/CoroutineDispatcher;Landroidx/paging/PagedList$BoundaryCallback;Landroidx/paging/PagedList$Config;Landroidx/paging/PagingSource$LoadResult$Page;Ljava/lang/Object;)V", "", "", "FlutterError", "(ZZZ)V", "IsEnabledMessageCompanion", "(ZZ)V", "Lkotlin/Function2;", "Landroidx/paging/LoadType;", "Landroidx/paging/LoadState;", "(Lkotlin/jvm/functions/Function2;)V", "", "IsEnabledMessage", "(I)V", "ColorUtils", "ColorUtilsCompanion", "(III)V", "(Landroidx/paging/LoadType;Landroidx/paging/PagingSource$LoadResult$Page;)Z", "(II)V", "(Landroidx/paging/LoadType;Landroidx/paging/LoadState;)V", "", "(Landroidx/paging/LoadType;Ljava/util/List;)V", "(Z)V", "I", "WakelockPlusApiCompanion", "Landroidx/paging/PagedList$BoundaryCallback;", "()Landroidx/paging/PagedList$BoundaryCallback;", "ToggleMessageCompanion", "Z", "Messages_gKt", "ToggleMessage", "WakelockPlusApi", "Ljava/lang/Object;", "()Ljava/lang/Object;", "ArtificialStackFrames", "Landroidx/paging/LegacyPageFetcher;", "WakelockPlusApiCodec", "Landroidx/paging/LegacyPageFetcher;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/paging/PagingSource;", "()Landroidx/paging/PagingSource;", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda0", "_BOUNDARY", "Companion"}, k = 1, mv = {1, 4, 2})
public class ContiguousPagedList<K, V> extends PagedList<V> implements PagedStorage.Callback, LegacyPageFetcher.PageConsumer<V> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private int ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private int IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private boolean ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final K ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final LegacyPageFetcher<K, V> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final PagedList.BoundaryCallback<V> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private boolean WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final PagingSource<K, V> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final boolean ArtificialStackFrames;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContiguousPagedList(PagingSource<K, V> pagingSource, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, PagedList.BoundaryCallback<V> boundaryCallback, PagedList.Config config, PagingSource.LoadResult.Page<K, V> page, K k) {
        super(pagingSource, coroutineScope, coroutineDispatcher, new PagedStorage(), config);
        Intrinsics.checkNotNullParameter(pagingSource, "");
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "");
        Intrinsics.checkNotNullParameter(coroutineDispatcher2, "");
        Intrinsics.checkNotNullParameter(config, "");
        Intrinsics.checkNotNullParameter(page, "");
        this.WakelockPlusApiCompanion = pagingSource;
        this.IsEnabledMessageCompanion = boundaryCallback;
        this.ToggleMessageCompanion = k;
        this.ToggleMessage = Integer.MAX_VALUE;
        this.FlutterError = Integer.MIN_VALUE;
        this.ArtificialStackFrames = config.ColorUtilsCompanion != Integer.MAX_VALUE;
        ContiguousPagedList<K, V> contiguousPagedList = this;
        PagedStorage<V> pagedStorageToggleMessageCompanion = ToggleMessageCompanion();
        if (pagedStorageToggleMessageCompanion != null) {
            this.WakelockPlusApi = new LegacyPageFetcher<>(coroutineScope, config, pagingSource, coroutineDispatcher, coroutineDispatcher2, contiguousPagedList, pagedStorageToggleMessageCompanion);
            if (config.FlutterError) {
                ToggleMessageCompanion().ColorUtils(page.getFlutterError() != Integer.MIN_VALUE ? page.getFlutterError() : 0, page, page.getIsEnabledMessage() != Integer.MIN_VALUE ? page.getIsEnabledMessage() : 0, 0, this, (page.getFlutterError() == Integer.MIN_VALUE || page.getIsEnabledMessage() == Integer.MIN_VALUE) ? false : true);
            } else {
                ToggleMessageCompanion().ColorUtils(0, page, 0, page.getFlutterError() != Integer.MIN_VALUE ? page.getFlutterError() : 0, this, false);
            }
            ColorUtilsCompanion(LoadType.REFRESH, page.ColorUtilsCompanion());
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.paging.LegacyPageFetcher.KeyProvider<K>");
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\tJ'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\t"}, d2 = {"Landroidx/paging/ContiguousPagedList$Companion;", "", "<init>", "()V", "", "p0", "p1", "p2", "IsEnabledMessageCompanion", "(III)I", "IsEnabledMessage"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        public static int IsEnabledMessage(int p0, int p1, int p2) {
            return p0 - (p1 - p2);
        }

        public static int IsEnabledMessageCompanion(int p0, int p1, int p2) {
            return ((p1 + p0) + 1) - p2;
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.paging.PagedList
    public final K ColorUtilsCompanion() {
        PagingState<K, V> pagingState;
        K kIsEnabledMessage;
        PagedStorage<V> pagedStorageToggleMessageCompanion = ToggleMessageCompanion();
        PagedList.Config colorUtilsCompanion = getColorUtilsCompanion();
        Intrinsics.checkNotNullParameter(colorUtilsCompanion, "");
        if (pagedStorageToggleMessageCompanion.IsEnabledMessage.isEmpty()) {
            pagingState = null;
        } else {
            List list = CollectionsKt.toList(pagedStorageToggleMessageCompanion.IsEnabledMessage);
            if (list != null) {
                pagingState = new PagingState<>(list, Integer.valueOf(pagedStorageToggleMessageCompanion.Messages_gKt + pagedStorageToggleMessageCompanion.IsEnabledMessageCompanion), new PagingConfig(colorUtilsCompanion.IsEnabledMessageCompanion, colorUtilsCompanion.ColorUtils, colorUtilsCompanion.FlutterError, colorUtilsCompanion.IsEnabledMessage, colorUtilsCompanion.ColorUtilsCompanion, 0, 32, null), pagedStorageToggleMessageCompanion.Messages_gKt);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<androidx.paging.PagingSource.LoadResult.Page<kotlin.Any, T>>");
            }
        }
        return (pagingState == null || (kIsEnabledMessage = this.WakelockPlusApiCompanion.IsEnabledMessage(pagingState)) == null) ? this.ToggleMessageCompanion : kIsEnabledMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fe  */
    @Override // androidx.paging.LegacyPageFetcher.PageConsumer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ColorUtilsCompanion(androidx.paging.LoadType r11, androidx.paging.PagingSource.LoadResult.Page<?, V> r12) {
        /*
            Method dump skipped, instruction units count: 528
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.ContiguousPagedList.ColorUtilsCompanion(androidx.paging.LoadType, androidx.paging.PagingSource$LoadResult$Page):boolean");
    }

    @Override // androidx.paging.LegacyPageFetcher.PageConsumer
    public final void FlutterError(LoadType p0, LoadState p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        ColorUtils(p0, p1);
    }

    private final void ColorUtilsCompanion(LoadType p0, List<? extends V> p1) {
        if (this.IsEnabledMessageCompanion != null) {
            boolean z = false;
            boolean z2 = ToggleMessageCompanion().size() == 0;
            boolean z3 = !z2 && p0 == LoadType.PREPEND && p1.isEmpty();
            if (!z2 && p0 == LoadType.APPEND && p1.isEmpty()) {
                z = true;
            }
            FlutterError(z2, z3, z);
        }
    }

    private void FlutterError(boolean p0, boolean p1, boolean p2) {
        if (this.IsEnabledMessageCompanion == null) {
            throw new IllegalStateException("Can't defer BoundaryCallback, no instance");
        }
        if (this.ToggleMessage == Integer.MAX_VALUE) {
            this.ToggleMessage = ToggleMessageCompanion().size();
        }
        if (this.FlutterError == Integer.MIN_VALUE) {
            this.FlutterError = 0;
        }
        if (p0 || p1 || p2) {
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(getIsEnabledMessage(), getToggleMessage(), null, new ContiguousPagedList$deferBoundaryCallbacks$1(this, p0, p1, p2, null), 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ColorUtilsCompanion(boolean p0) {
        boolean z = this.ColorUtils && this.ToggleMessage <= getColorUtilsCompanion().ColorUtils;
        boolean z2 = this.ColorUtilsCompanion && this.FlutterError >= (size() - 1) - getColorUtilsCompanion().ColorUtils;
        if (z || z2) {
            if (z) {
                this.ColorUtils = false;
            }
            if (z2) {
                this.ColorUtilsCompanion = false;
            }
            if (p0) {
                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(getIsEnabledMessage(), getToggleMessage(), null, new ContiguousPagedList$tryDispatchBoundaryCallbacks$1(this, z, z2, null), 2, null);
            } else {
                IsEnabledMessageCompanion(z, z2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessageCompanion(boolean p0, boolean p1) {
        if (p0) {
            Intrinsics.checkNotNull(this.IsEnabledMessageCompanion);
            PagedList.BoundaryCallback.FlutterError(CollectionsKt.first(((PagingSource.LoadResult.Page) CollectionsKt.first((List) ToggleMessageCompanion().IsEnabledMessage)).ColorUtilsCompanion()));
        }
        if (p1) {
            Intrinsics.checkNotNull(this.IsEnabledMessageCompanion);
            PagedList.BoundaryCallback.ColorUtils(CollectionsKt.last(((PagingSource.LoadResult.Page) CollectionsKt.last((List) ToggleMessageCompanion().IsEnabledMessage)).ColorUtilsCompanion()));
        }
    }

    @Override // androidx.paging.PagedList
    public final void IsEnabledMessage(int p0) {
        int iIsEnabledMessage = Companion.IsEnabledMessage(getColorUtilsCompanion().ColorUtils, p0, ToggleMessageCompanion().Messages_gKt);
        int iIsEnabledMessageCompanion = Companion.IsEnabledMessageCompanion(getColorUtilsCompanion().ColorUtils, p0, ToggleMessageCompanion().Messages_gKt + ToggleMessageCompanion().ToggleMessageCompanion);
        int iMax = Math.max(iIsEnabledMessage, this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = iMax;
        if (iMax > 0) {
            LegacyPageFetcher<K, V> legacyPageFetcher = this.WakelockPlusApi;
            LoadState loadState = legacyPageFetcher.ColorUtils.ColorUtilsCompanion;
            if ((loadState instanceof LoadState.NotLoading) && !loadState.getColorUtilsCompanion()) {
                legacyPageFetcher.IsEnabledMessageCompanion();
            }
        }
        int iMax2 = Math.max(iIsEnabledMessageCompanion, this.IsEnabledMessage);
        this.IsEnabledMessage = iMax2;
        if (iMax2 > 0) {
            LegacyPageFetcher<K, V> legacyPageFetcher2 = this.WakelockPlusApi;
            LoadState loadState2 = legacyPageFetcher2.ColorUtils.ColorUtils;
            if ((loadState2 instanceof LoadState.NotLoading) && !loadState2.getColorUtilsCompanion()) {
                legacyPageFetcher2.FlutterError();
            }
        }
        this.ToggleMessage = Math.min(this.ToggleMessage, p0);
        this.FlutterError = Math.max(this.FlutterError, p0);
        ColorUtilsCompanion(true);
    }

    @Override // androidx.paging.PagedStorage.Callback
    public final void ColorUtils(int p0) {
        IsEnabledMessageCompanion(0, p0);
        this.WakelockPlusApiCodec = ToggleMessageCompanion().Messages_gKt > 0 || ToggleMessageCompanion().ColorUtilsCompanion > 0;
    }

    @Override // androidx.paging.PagedStorage.Callback
    public final void IsEnabledMessageCompanion(int p0, int p1, int p2) {
        ColorUtils(p0, p1);
        IsEnabledMessageCompanion(0, p2);
        this.ToggleMessage += p2;
        this.FlutterError += p2;
    }

    @Override // androidx.paging.PagedStorage.Callback
    public final void ColorUtilsCompanion(int p0, int p1, int p2) {
        ColorUtils(p0, p1);
        IsEnabledMessageCompanion(p0 + p1, p2);
    }

    @Override // androidx.paging.PagedStorage.Callback
    public final void ColorUtilsCompanion(int p0, int p1) {
        if (p1 != 0) {
            Iterator it = CollectionsKt.reversed(this.FlutterError).iterator();
            while (it.hasNext()) {
                PagedList.Callback callback = (PagedList.Callback) ((WeakReference) it.next()).get();
                if (callback != null) {
                    callback.IsEnabledMessage(p0, p1);
                }
            }
        }
    }

    @Override // androidx.paging.PagedStorage.Callback
    public final void IsEnabledMessage(int p0, int p1) {
        ColorUtils(p0, p1);
    }

    @Override // androidx.paging.PagedList
    public final void FlutterError(Function2<? super LoadType, ? super LoadState, Unit> p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        PagedList.LoadStateManager loadStateManager = this.WakelockPlusApi.ColorUtils;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.invoke(LoadType.REFRESH, loadStateManager.IsEnabledMessage);
        p0.invoke(LoadType.PREPEND, loadStateManager.ColorUtilsCompanion);
        p0.invoke(LoadType.APPEND, loadStateManager.ColorUtils);
    }

    @Override // androidx.paging.PagedList
    public final void ColorUtilsCompanion(LoadType p0, LoadState p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.WakelockPlusApi.ColorUtils.ColorUtilsCompanion(p0, p1);
    }

    @Override // androidx.paging.PagedList
    public final PagingSource<K, V> IsEnabledMessageCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    public final PagedList.BoundaryCallback<V> IsEnabledMessage() {
        return this.IsEnabledMessageCompanion;
    }
}
