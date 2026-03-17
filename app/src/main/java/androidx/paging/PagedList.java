package androidx.paging;

import androidx.paging.LoadState;
import androidx.paging.PagingSource;
import java.lang.ref.WeakReference;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "PagedList is deprecated and has been replaced by PagingData")
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\b'\u0018\u0000 8*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u00069:;8<=BA\b\u0000\u0012\u0010\u0010\u0005\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0014\u001a\u00020\u00132\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0010H&¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u0005\u001a\u00020\u0018H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0018H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u0018¢\u0006\u0004\b\u0016\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001f\u0010\u0017R \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u0017\u0010\u001f\u001a\u00020\f8\u0007¢\u0006\f\n\u0004\b\u0014\u0010$\u001a\u0004\b\u0016\u0010%R\u001a\u0010\u001b\u001a\u00020\u00068\u0001X\u0081\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u0014\u0010(R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00018'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010)R2\u0010\u001e\u001a \u0012\u001c\u0012\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00100!0 8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010#R\u001a\u0010&\u001a\u00020\b8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b&\u0010,R$\u00100\u001a\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00028\u00000\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b\u001e\u0010/R\u0018\u00103\u001a\u0004\u0018\u0001018\u0000@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u001e\u00102R\u001a\u0010*\u001a\u00020\u00188\u0001X\u0081\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b*\u00105R \u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001b\u00106\u001a\u0004\b0\u00107"}, d2 = {"Landroidx/paging/PagedList;", "", "T", "Ljava/util/AbstractList;", "Landroidx/paging/PagingSource;", "p0", "Lkotlinx/coroutines/CoroutineScope;", "p1", "Lkotlinx/coroutines/CoroutineDispatcher;", "p2", "Landroidx/paging/PagedStorage;", "p3", "Landroidx/paging/PagedList$Config;", "p4", "<init>", "(Landroidx/paging/PagingSource;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;Landroidx/paging/PagedStorage;Landroidx/paging/PagedList$Config;)V", "Lkotlin/Function2;", "Landroidx/paging/LoadType;", "Landroidx/paging/LoadState;", "", "FlutterError", "(Lkotlin/jvm/functions/Function2;)V", "ColorUtils", "(Landroidx/paging/LoadType;Landroidx/paging/LoadState;)V", "", "get", "(I)Ljava/lang/Object;", "IsEnabledMessage", "(I)V", "(II)V", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "", "Ljava/lang/ref/WeakReference;", "Landroidx/paging/PagedList$Callback;", "Ljava/util/List;", "Landroidx/paging/PagedList$Config;", "()Landroidx/paging/PagedList$Config;", "ToggleMessage", "Lkotlinx/coroutines/CoroutineScope;", "()Lkotlinx/coroutines/CoroutineScope;", "()Ljava/lang/Object;", "Messages_gKt", "Lkotlinx/coroutines/CoroutineDispatcher;", "()Lkotlinx/coroutines/CoroutineDispatcher;", "WakelockPlusApi", "Landroidx/paging/PagingSource;", "()Landroidx/paging/PagingSource;", "ToggleMessageCompanion", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "WakelockPlusApiCompanion", "I", "()I", "Landroidx/paging/PagedStorage;", "()Landroidx/paging/PagedStorage;", "Companion", "BoundaryCallback", "Builder", "Callback", "Config", "LoadStateManager"}, k = 1, mv = {1, 4, 2})
public abstract class PagedList<T> extends AbstractList<T> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final List<WeakReference<Callback>> FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final List<WeakReference<Function2<LoadType, LoadState, Unit>>> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Config ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final PagedStorage<T> WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public Runnable WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final CoroutineDispatcher ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final CoroutineScope IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final PagingSource<?, T> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int Messages_gKt;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u0001*\b\b\u0002\u0010\u0003*\u00020\u00012\u00020\u0001"}, d2 = {"Landroidx/paging/PagedList$Builder;", "", "Key", "Value"}, k = 1, mv = {1, 4, 2})
    @Deprecated(message = "PagedList is deprecated and has been replaced by PagingData, which no longer supports constructing snapshots of loaded data manually.", replaceWith = @ReplaceWith(expression = "Pager.flow", imports = {"androidx.paging.Pager"}))
    public static final class Builder<Key, Value> {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\t"}, d2 = {"Landroidx/paging/PagedList$Callback;", "", "<init>", "()V", "", "p0", "p1", "", "IsEnabledMessageCompanion", "(II)V", "FlutterError", "IsEnabledMessage"}, k = 1, mv = {1, 4, 2})
    public static abstract class Callback {
        public abstract void FlutterError(int p0, int p1);

        public abstract void IsEnabledMessage(int p0, int p1);

        public abstract void IsEnabledMessageCompanion(int p0, int p1);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0002\f\u000bR\u0011\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0011\u0010\t\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\u0005\u0010\bR\u0011\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0011\u0010\n\u001a\u00020\u00068\u0006¢\u0006\u0006\n\u0004\b\n\u0010\b"}, d2 = {"Landroidx/paging/PagedList$Config;", "", "", "ColorUtilsCompanion", "Z", "FlutterError", "", "IsEnabledMessageCompanion", "I", "IsEnabledMessage", "ColorUtils", "Companion", "Builder"}, k = 1, mv = {1, 4, 2})
    public static final class Config {
        public final int ColorUtils;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        public final boolean FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        public final int ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        public final int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        public final int IsEnabledMessage;

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0005\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0016\u0010\f\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\n"}, d2 = {"Landroidx/paging/PagedList$Config$Builder;", "", "<init>", "()V", "", "IsEnabledMessageCompanion", "Z", "FlutterError", "", "ColorUtilsCompanion", "I", "IsEnabledMessage", "ColorUtils", "Companion"}, k = 1, mv = {1, 4, 2})
        public static final class Builder {

            /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
            private int ColorUtilsCompanion = -1;

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            private int ColorUtils = -1;

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private int IsEnabledMessageCompanion = -1;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private boolean FlutterError = true;
            private int IsEnabledMessage = Integer.MAX_VALUE;
        }
    }

    public abstract Object ColorUtilsCompanion();

    public abstract void FlutterError(Function2<? super LoadType, ? super LoadState, Unit> p0);

    public abstract void IsEnabledMessage(int p0);

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return this.WakelockPlusApi.size();
    }

    public PagedList(PagingSource<?, T> pagingSource, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, PagedStorage<T> pagedStorage, Config config) {
        Intrinsics.checkNotNullParameter(pagingSource, "");
        Intrinsics.checkNotNullParameter(coroutineScope, "");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "");
        Intrinsics.checkNotNullParameter(pagedStorage, "");
        Intrinsics.checkNotNullParameter(config, "");
        this.ToggleMessageCompanion = pagingSource;
        this.IsEnabledMessage = coroutineScope;
        this.ToggleMessage = coroutineDispatcher;
        this.WakelockPlusApi = pagedStorage;
        this.ColorUtilsCompanion = config;
        this.Messages_gKt = (config.ColorUtils * 2) + config.IsEnabledMessageCompanion;
        this.FlutterError = new ArrayList();
        this.IsEnabledMessageCompanion = new ArrayList();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u008d\u0001\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00020\u0014\"\b\b\u0001\u0010\u0004*\u00020\u0001\"\b\b\u0002\u0010\u0005*\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00062\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00028\u0002\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00018\u0001H\u0007¢\u0006\u0004\b\u0015\u0010\u0016"}, d2 = {"Landroidx/paging/PagedList$Companion;", "", "<init>", "()V", "K", "T", "Landroidx/paging/PagingSource;", "p0", "Landroidx/paging/PagingSource$LoadResult$Page;", "p1", "Lkotlinx/coroutines/CoroutineScope;", "p2", "Lkotlinx/coroutines/CoroutineDispatcher;", "p3", "p4", "Landroidx/paging/PagedList$BoundaryCallback;", "p5", "Landroidx/paging/PagedList$Config;", "p6", "p7", "Landroidx/paging/PagedList;", "IsEnabledMessageCompanion", "(Landroidx/paging/PagingSource;Landroidx/paging/PagingSource$LoadResult$Page;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlinx/coroutines/CoroutineDispatcher;Landroidx/paging/PagedList$BoundaryCallback;Landroidx/paging/PagedList$Config;Ljava/lang/Object;)Landroidx/paging/PagedList;"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public static <K, T> PagedList<T> IsEnabledMessageCompanion(PagingSource<K, T> p0, PagingSource.LoadResult.Page<K, T> p1, CoroutineScope p2, CoroutineDispatcher p3, CoroutineDispatcher p4, BoundaryCallback<T> p5, Config p6, K p7) {
            PagingSource.LoadResult.Page<K, T> page;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Intrinsics.checkNotNullParameter(p3, "");
            Intrinsics.checkNotNullParameter(p4, "");
            Intrinsics.checkNotNullParameter(p6, "");
            if (p1 == null) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = (T) new PagingSource.LoadParams.Refresh(p7, p6.IsEnabledMessage, p6.FlutterError);
                page = (PagingSource.LoadResult.Page) BuildersKt__BuildersKt.ColorUtils$default(null, new PagedList$Companion$create$resolvedInitialPage$1(p0, objectRef, null), 1, null);
            } else {
                page = p1;
            }
            return new ContiguousPagedList(p0, p2, p3, p4, p5, p6, page, p7);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nR\u0016\u0010\t\u001a\u00020\u00068\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0016\u0010\u000b\u001a\u00020\u00068\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\r"}, d2 = {"Landroidx/paging/PagedList$LoadStateManager;", "", "<init>", "()V", "Landroidx/paging/LoadType;", "p0", "Landroidx/paging/LoadState;", "p1", "", "ColorUtils", "(Landroidx/paging/LoadType;Landroidx/paging/LoadState;)V", "ColorUtilsCompanion", "IsEnabledMessage", "Landroidx/paging/LoadState;", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {1, 4, 2})
    public static abstract class LoadStateManager {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        LoadState ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        LoadState ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        public LoadState IsEnabledMessage;

        public abstract void ColorUtils(LoadType p0, LoadState p1);

        public LoadStateManager() {
            LoadState.NotLoading.Companion companion = LoadState.NotLoading.INSTANCE;
            this.IsEnabledMessage = LoadState.NotLoading.Companion.IsEnabledMessage();
            LoadState.NotLoading.Companion companion2 = LoadState.NotLoading.INSTANCE;
            this.ColorUtilsCompanion = LoadState.NotLoading.Companion.IsEnabledMessage();
            LoadState.NotLoading.Companion companion3 = LoadState.NotLoading.INSTANCE;
            this.ColorUtils = LoadState.NotLoading.Companion.IsEnabledMessage();
        }

        public final void ColorUtilsCompanion(LoadType p0, LoadState p1) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            int i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (Intrinsics.areEqual(this.ColorUtils, p1)) {
                            return;
                        } else {
                            this.ColorUtils = p1;
                        }
                    }
                } else if (Intrinsics.areEqual(this.ColorUtilsCompanion, p1)) {
                    return;
                } else {
                    this.ColorUtilsCompanion = p1;
                }
            } else if (Intrinsics.areEqual(this.IsEnabledMessage, p1)) {
                return;
            } else {
                this.IsEnabledMessage = p1;
            }
            ColorUtils(p0, p1);
        }

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LoadType.values().length];
                $EnumSwitchMapping$0 = iArr;
                iArr[LoadType.REFRESH.ordinal()] = 1;
                iArr[LoadType.PREPEND.ordinal()] = 2;
                iArr[LoadType.APPEND.ordinal()] = 3;
            }
        }
    }

    public final void ColorUtils(LoadType p0, LoadState p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.IsEnabledMessage, this.ToggleMessage, null, new PagedList$dispatchStateChangeAsync$1(this, p0, p1, null), 2, null);
    }

    @Override // java.util.AbstractList, java.util.List
    public T get(int p0) {
        return this.WakelockPlusApi.get(p0);
    }

    public final void IsEnabledMessageCompanion(int p0, int p1) {
        if (p1 == 0) {
            return;
        }
        Iterator<T> it = CollectionsKt.reversed(this.FlutterError).iterator();
        while (it.hasNext()) {
            Callback callback = (Callback) ((WeakReference) it.next()).get();
            if (callback != null) {
                callback.FlutterError(p0, p1);
            }
        }
    }

    public final void ColorUtils(int p0, int p1) {
        if (p1 == 0) {
            return;
        }
        Iterator<T> it = CollectionsKt.reversed(this.FlutterError).iterator();
        while (it.hasNext()) {
            Callback callback = (Callback) ((WeakReference) it.next()).get();
            if (callback != null) {
                callback.IsEnabledMessageCompanion(p0, p1);
            }
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ T remove(int i) {
        return (T) super.remove(i);
    }

    public void ColorUtilsCompanion(LoadType p0, LoadState p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
    }

    public final PagedStorage<T> ToggleMessageCompanion() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final int getMessages_gKt() {
        return this.Messages_gKt;
    }

    public PagingSource<?, T> IsEnabledMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final CoroutineDispatcher getToggleMessage() {
        return this.ToggleMessage;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b&\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\t\u0010\b"}, d2 = {"Landroidx/paging/PagedList$BoundaryCallback;", "", "T", "<init>", "()V", "p0", "", "ColorUtils", "(Ljava/lang/Object;)V", "FlutterError"}, k = 1, mv = {1, 4, 2})
    public static abstract class BoundaryCallback<T> {
        public static void FlutterError(T p0) {
            Intrinsics.checkNotNullParameter(p0, "");
        }

        public static void ColorUtils(T p0) {
            Intrinsics.checkNotNullParameter(p0, "");
        }
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final CoroutineScope getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final Config getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }
}
