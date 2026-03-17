package androidx.paging;

import androidx.paging.LoadState;
import androidx.paging.PagedList;
import androidx.paging.PagingSource;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u000201BW\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00132\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00132\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u0019R\u0011\u0010\u001d\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0018\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010 \u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\"R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010#R\u0016\u0010\u0016\u001a\u00020$8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0016\u0010%R\u0014\u0010'\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00010\r8\u0007¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001d\u0010*R\u0014\u0010+\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b+\u0010,R&\u0010-\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b \u0010/"}, d2 = {"Landroidx/paging/LegacyPageFetcher;", "", "K", "V", "Lkotlinx/coroutines/CoroutineScope;", "p0", "Landroidx/paging/PagedList$Config;", "p1", "Landroidx/paging/PagingSource;", "p2", "Lkotlinx/coroutines/CoroutineDispatcher;", "p3", "p4", "Landroidx/paging/LegacyPageFetcher$PageConsumer;", "p5", "Landroidx/paging/LegacyPageFetcher$KeyProvider;", "p6", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Landroidx/paging/PagedList$Config;Landroidx/paging/PagingSource;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlinx/coroutines/CoroutineDispatcher;Landroidx/paging/LegacyPageFetcher$PageConsumer;Landroidx/paging/LegacyPageFetcher$KeyProvider;)V", "Landroidx/paging/LoadType;", "Landroidx/paging/PagingSource$LoadResult$Page;", "", "ColorUtils", "(Landroidx/paging/LoadType;Landroidx/paging/PagingSource$LoadResult$Page;)V", "FlutterError", "()V", "Landroidx/paging/PagingSource$LoadParams;", "IsEnabledMessageCompanion", "(Landroidx/paging/LoadType;Landroidx/paging/PagingSource$LoadParams;)V", "ColorUtilsCompanion", "Landroidx/paging/PagedList$Config;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "IsEnabledMessage", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Landroidx/paging/LegacyPageFetcher$KeyProvider;", "Landroidx/paging/PagedList$LoadStateManager;", "Landroidx/paging/PagedList$LoadStateManager;", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "WakelockPlusApi", "Landroidx/paging/LegacyPageFetcher$PageConsumer;", "()Landroidx/paging/LegacyPageFetcher$PageConsumer;", "ToggleMessage", "Lkotlinx/coroutines/CoroutineScope;", "Messages_gKt", "Landroidx/paging/PagingSource;", "()Landroidx/paging/PagingSource;", "KeyProvider", "PageConsumer"}, k = 1, mv = {1, 4, 2})
public final class LegacyPageFetcher<K, V> {
    PagedList.LoadStateManager ColorUtils;
    private final PagedList.Config ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CoroutineDispatcher IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final AtomicBoolean FlutterError;
    private final KeyProvider<K> IsEnabledMessageCompanion;
    private final PagingSource<K, V> Messages_gKt;
    private final CoroutineScope ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final CoroutineDispatcher WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final PageConsumer<V> ToggleMessageCompanion;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b`\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001R\u0016\u0010\u0005\u001a\u0004\u0018\u00018\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\u0006\u001a\u0004\u0018\u00018\u00028'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0004"}, d2 = {"Landroidx/paging/LegacyPageFetcher$KeyProvider;", "", "K", "ColorUtilsCompanion", "()Ljava/lang/Object;", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 4, 2})
    public interface KeyProvider<K> {
        K ColorUtilsCompanion();

        K IsEnabledMessage();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b`\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u00012\u00020\u0001J)\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0010\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00020\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\nH&¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Landroidx/paging/LegacyPageFetcher$PageConsumer;", "", "V", "Landroidx/paging/LoadType;", "p0", "Landroidx/paging/PagingSource$LoadResult$Page;", "p1", "", "ColorUtilsCompanion", "(Landroidx/paging/LoadType;Landroidx/paging/PagingSource$LoadResult$Page;)Z", "Landroidx/paging/LoadState;", "", "FlutterError", "(Landroidx/paging/LoadType;Landroidx/paging/LoadState;)V"}, k = 1, mv = {1, 4, 2})
    public interface PageConsumer<V> {
        boolean ColorUtilsCompanion(LoadType p0, PagingSource.LoadResult.Page<?, V> p1);

        void FlutterError(LoadType p0, LoadState p1);
    }

    public LegacyPageFetcher(CoroutineScope coroutineScope, PagedList.Config config, PagingSource<K, V> pagingSource, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, PageConsumer<V> pageConsumer, KeyProvider<K> keyProvider) {
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(config, "");
        Intrinsics.checkNotNullParameter(pagingSource, "");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "");
        Intrinsics.checkNotNullParameter(coroutineDispatcher2, "");
        Intrinsics.checkNotNullParameter(pageConsumer, "");
        Intrinsics.checkNotNullParameter(keyProvider, "");
        this.ToggleMessage = coroutineScope;
        this.ColorUtilsCompanion = config;
        this.Messages_gKt = pagingSource;
        this.WakelockPlusApiCompanion = coroutineDispatcher;
        this.IsEnabledMessage = coroutineDispatcher2;
        this.ToggleMessageCompanion = pageConsumer;
        this.IsEnabledMessageCompanion = keyProvider;
        this.FlutterError = new AtomicBoolean(false);
        this.ColorUtils = new PagedList.LoadStateManager() { // from class: androidx.paging.LegacyPageFetcher$loadStateManager$1
            @Override // androidx.paging.PagedList.LoadStateManager
            public final void ColorUtils(LoadType p0, LoadState p1) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                this.ColorUtilsCompanion.ColorUtilsCompanion().FlutterError(p0, p1);
            }
        };
    }

    private final void IsEnabledMessageCompanion(LoadType p0, PagingSource.LoadParams<K> p1) {
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.ToggleMessage, this.IsEnabledMessage, null, new LegacyPageFetcher$scheduleLoad$1(this, p1, p0, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ColorUtils(LoadType p0, PagingSource.LoadResult.Page<K, V> p1) {
        LoadState.NotLoading notLoadingIsEnabledMessage;
        if (this.FlutterError.get()) {
            return;
        }
        if (this.ToggleMessageCompanion.ColorUtilsCompanion(p0, p1)) {
            int i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
            if (i == 1) {
                IsEnabledMessageCompanion();
                return;
            } else {
                if (i == 2) {
                    FlutterError();
                    return;
                }
                throw new IllegalStateException("Can only fetch more during append/prepend");
            }
        }
        PagedList.LoadStateManager loadStateManager = this.ColorUtils;
        if (p1.ColorUtilsCompanion().isEmpty()) {
            LoadState.NotLoading.Companion companion = LoadState.NotLoading.INSTANCE;
            notLoadingIsEnabledMessage = LoadState.NotLoading.Companion.IsEnabledMessageCompanion();
        } else {
            LoadState.NotLoading.Companion companion2 = LoadState.NotLoading.INSTANCE;
            notLoadingIsEnabledMessage = LoadState.NotLoading.Companion.IsEnabledMessage();
        }
        loadStateManager.ColorUtilsCompanion(p0, notLoadingIsEnabledMessage);
    }

    final void IsEnabledMessageCompanion() {
        K kIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage();
        if (kIsEnabledMessage == null) {
            LoadType loadType = LoadType.PREPEND;
            PagingSource.LoadResult.Page.Companion companion = PagingSource.LoadResult.Page.INSTANCE;
            PagingSource.LoadResult.Page<K, V> pageFlutterError = PagingSource.LoadResult.Page.Companion.FlutterError();
            if (pageFlutterError != null) {
                ColorUtils(loadType, pageFlutterError);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.paging.PagingSource.LoadResult.Page<Key, Value>");
        }
        this.ColorUtils.ColorUtilsCompanion(LoadType.PREPEND, LoadState.Loading.INSTANCE);
        IsEnabledMessageCompanion(LoadType.PREPEND, new PagingSource.LoadParams.Prepend(kIsEnabledMessage, this.ColorUtilsCompanion.IsEnabledMessageCompanion, this.ColorUtilsCompanion.FlutterError));
    }

    final void FlutterError() {
        K kColorUtilsCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion();
        if (kColorUtilsCompanion == null) {
            LoadType loadType = LoadType.APPEND;
            PagingSource.LoadResult.Page.Companion companion = PagingSource.LoadResult.Page.INSTANCE;
            PagingSource.LoadResult.Page<K, V> pageFlutterError = PagingSource.LoadResult.Page.Companion.FlutterError();
            if (pageFlutterError != null) {
                ColorUtils(loadType, pageFlutterError);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.paging.PagingSource.LoadResult.Page<Key, Value>");
        }
        this.ColorUtils.ColorUtilsCompanion(LoadType.APPEND, LoadState.Loading.INSTANCE);
        IsEnabledMessageCompanion(LoadType.APPEND, new PagingSource.LoadParams.Append(kColorUtilsCompanion, this.ColorUtilsCompanion.IsEnabledMessageCompanion, this.ColorUtilsCompanion.FlutterError));
    }

    public static final /* synthetic */ void IsEnabledMessage(LegacyPageFetcher legacyPageFetcher, LoadType loadType, Throwable th) {
        if (legacyPageFetcher.FlutterError.get()) {
            return;
        }
        legacyPageFetcher.ColorUtils.ColorUtilsCompanion(loadType, new LoadState.Error(th));
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoadType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[LoadType.PREPEND.ordinal()] = 1;
            iArr[LoadType.APPEND.ordinal()] = 2;
        }
    }

    public final PagingSource<K, V> IsEnabledMessage() {
        return this.Messages_gKt;
    }

    public final PageConsumer<V> ColorUtilsCompanion() {
        return this.ToggleMessageCompanion;
    }
}
