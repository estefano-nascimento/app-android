package androidx.paging;

import androidx.paging.LoadStates;
import androidx.paging.PageEvent;
import androidx.paging.PagingSource;
import androidx.paging.ViewportHint;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u00012B\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\n\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f¢\u0006\u0004\b\n\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0016*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0017\u0010\u0018R&\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0014\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\u0016\u0010\n\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001cR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R&\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020$0#8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\n\u0010'R\u001e\u0010 \u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8\u0001@BX\u0081\u000e¢\u0006\u0006\n\u0004\b(\u0010\u001cR,\u0010*\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f0)8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b*\u0010\u001a\u001a\u0004\b\u0014\u0010+R\u0016\u0010(\u001a\u00020\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\f0\u001d8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b,\u0010\u001fR\u001e\u0010,\u001a\u00020.2\u0006\u0010\u0005\u001a\u00020.8\u0001@BX\u0081\u000e¢\u0006\u0006\n\u0004\b-\u0010/R\u0014\u00101\u001a\u00020\f8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u00100"}, d2 = {"Landroidx/paging/PageFetcherSnapshotState;", "", "Key", "Value", "Landroidx/paging/PagingConfig;", "p0", "<init>", "(Landroidx/paging/PagingConfig;)V", "Landroidx/paging/ViewportHint$Access;", "Landroidx/paging/PagingState;", "FlutterError", "(Landroidx/paging/ViewportHint$Access;)Landroidx/paging/PagingState;", "", "Landroidx/paging/LoadType;", "p1", "Landroidx/paging/PagingSource$LoadResult$Page;", "p2", "", "(ILandroidx/paging/LoadType;Landroidx/paging/PagingSource$LoadResult$Page;)Z", "Landroidx/paging/LoadState;", "ColorUtilsCompanion", "(Landroidx/paging/LoadType;Landroidx/paging/LoadState;)Z", "Landroidx/paging/PageEvent;", "IsEnabledMessage", "(Landroidx/paging/PagingSource$LoadResult$Page;Landroidx/paging/LoadType;)Landroidx/paging/PageEvent;", "", "Ljava/util/List;", "ColorUtils", "I", "Lkotlinx/coroutines/channels/Channel;", "IsEnabledMessageCompanion", "Lkotlinx/coroutines/channels/Channel;", "WakelockPlusApiCompanion", "Landroidx/paging/PagingConfig;", "ToggleMessageCompanion", "", "Landroidx/paging/ViewportHint;", "ToggleMessage", "Ljava/util/Map;", "()Ljava/util/Map;", "Messages_gKt", "", "WakelockPlusApi", "()Ljava/util/List;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ArtificialStackFrames", "Landroidx/paging/LoadStates;", "Landroidx/paging/LoadStates;", "()I", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Holder"}, k = 1, mv = {1, 4, 2})
public final class PageFetcherSnapshotState<Key, Value> {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    LoadStates WakelockPlusApiCompanionExternalSyntheticLambda1;
    int ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final List<PagingSource.LoadResult.Page<Key, Value>> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    int FlutterError;
    final Channel<Integer> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    int WakelockPlusApiCompanion;
    final Map<LoadType, ViewportHint> ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    int Messages_gKt;
    final List<PagingSource.LoadResult.Page<Key, Value>> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    final PagingConfig ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    final Channel<Integer> ArtificialStackFrames;

    private PageFetcherSnapshotState(PagingConfig pagingConfig) {
        this.ToggleMessageCompanion = pagingConfig;
        ArrayList arrayList = new ArrayList();
        this.IsEnabledMessage = arrayList;
        this.WakelockPlusApi = arrayList;
        this.ArtificialStackFrames = ChannelKt.ColorUtilsCompanion(-1, null, 6);
        this.IsEnabledMessageCompanion = ChannelKt.ColorUtilsCompanion(-1, null, 6);
        this.ToggleMessage = new LinkedHashMap();
        LoadStates.Companion companion = LoadStates.INSTANCE;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = LoadStates.Companion.ColorUtilsCompanion();
    }

    public /* synthetic */ PageFetcherSnapshotState(PagingConfig pagingConfig, DefaultConstructorMarker defaultConstructorMarker) {
        this(pagingConfig);
    }

    public final int IsEnabledMessage() {
        Iterator<T> it = this.WakelockPlusApi.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((PagingSource.LoadResult.Page) it.next()).ColorUtilsCompanion().size();
        }
        return size;
    }

    public final boolean ColorUtilsCompanion(LoadType p0, LoadState p1) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        if (Intrinsics.areEqual(this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(p0), p1)) {
            return false;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = this.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(p0, p1);
        return true;
    }

    public final PageEvent<Value> IsEnabledMessage(PagingSource.LoadResult.Page<Key, Value> page, LoadType loadType) {
        int size;
        Intrinsics.checkNotNullParameter(page, "");
        Intrinsics.checkNotNullParameter(loadType, "");
        int i = WhenMappings.$EnumSwitchMapping$1[loadType.ordinal()];
        if (i == 1) {
            size = 0;
        } else if (i == 2) {
            size = 0 - this.WakelockPlusApiCompanion;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            size = (this.WakelockPlusApi.size() - this.WakelockPlusApiCompanion) - 1;
        }
        List listListOf = CollectionsKt.listOf(new TransformablePage(size, page.ColorUtilsCompanion()));
        int i2 = WhenMappings.$EnumSwitchMapping$2[loadType.ordinal()];
        if (i2 == 1) {
            PageEvent.Insert.Companion companion = PageEvent.Insert.INSTANCE;
            return PageEvent.Insert.Companion.IsEnabledMessage(listListOf, this.ToggleMessageCompanion.FlutterError ? this.ColorUtilsCompanion : 0, this.ToggleMessageCompanion.FlutterError ? this.ColorUtils : 0, new CombinedLoadStates(this.WakelockPlusApiCompanionExternalSyntheticLambda1.getFlutterError(), this.WakelockPlusApiCompanionExternalSyntheticLambda1.getColorUtils(), this.WakelockPlusApiCompanionExternalSyntheticLambda1.getIsEnabledMessageCompanion(), this.WakelockPlusApiCompanionExternalSyntheticLambda1, null));
        }
        if (i2 == 2) {
            PageEvent.Insert.Companion companion2 = PageEvent.Insert.INSTANCE;
            return PageEvent.Insert.Companion.ColorUtilsCompanion(listListOf, this.ToggleMessageCompanion.FlutterError ? this.ColorUtilsCompanion : 0, new CombinedLoadStates(this.WakelockPlusApiCompanionExternalSyntheticLambda1.getFlutterError(), this.WakelockPlusApiCompanionExternalSyntheticLambda1.getColorUtils(), this.WakelockPlusApiCompanionExternalSyntheticLambda1.getIsEnabledMessageCompanion(), this.WakelockPlusApiCompanionExternalSyntheticLambda1, null));
        }
        if (i2 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        PageEvent.Insert.Companion companion3 = PageEvent.Insert.INSTANCE;
        return PageEvent.Insert.Companion.IsEnabledMessageCompanion(listListOf, this.ToggleMessageCompanion.FlutterError ? this.ColorUtils : 0, new CombinedLoadStates(this.WakelockPlusApiCompanionExternalSyntheticLambda1.getFlutterError(), this.WakelockPlusApiCompanionExternalSyntheticLambda1.getColorUtils(), this.WakelockPlusApiCompanionExternalSyntheticLambda1.getIsEnabledMessageCompanion(), this.WakelockPlusApiCompanionExternalSyntheticLambda1, null));
    }

    public final boolean FlutterError(int p0, LoadType p1, PagingSource.LoadResult.Page<Key, Value> p2) {
        int flutterError;
        int isEnabledMessage;
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        int i = WhenMappings.$EnumSwitchMapping$3[p1.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (!(!this.WakelockPlusApi.isEmpty())) {
                        throw new IllegalStateException("should've received an init before append".toString());
                    }
                    if (p0 != this.FlutterError) {
                        return false;
                    }
                    this.IsEnabledMessage.add(p2);
                    if (p2.getIsEnabledMessage() == Integer.MIN_VALUE) {
                        isEnabledMessage = RangesKt.coerceAtLeast((this.ToggleMessageCompanion.FlutterError ? this.ColorUtils : 0) - p2.ColorUtilsCompanion().size(), 0);
                    } else {
                        isEnabledMessage = p2.getIsEnabledMessage();
                    }
                    this.ColorUtils = isEnabledMessage != Integer.MIN_VALUE ? isEnabledMessage : 0;
                    this.ToggleMessage.remove(LoadType.APPEND);
                }
            } else {
                if (!(!this.WakelockPlusApi.isEmpty())) {
                    throw new IllegalStateException("should've received an init before prepend".toString());
                }
                if (p0 != this.Messages_gKt) {
                    return false;
                }
                this.IsEnabledMessage.add(0, p2);
                this.WakelockPlusApiCompanion++;
                if (p2.getFlutterError() == Integer.MIN_VALUE) {
                    flutterError = RangesKt.coerceAtLeast((this.ToggleMessageCompanion.FlutterError ? this.ColorUtilsCompanion : 0) - p2.ColorUtilsCompanion().size(), 0);
                } else {
                    flutterError = p2.getFlutterError();
                }
                this.ColorUtilsCompanion = flutterError != Integer.MIN_VALUE ? flutterError : 0;
                this.ToggleMessage.remove(LoadType.PREPEND);
            }
        } else {
            if (!this.WakelockPlusApi.isEmpty()) {
                throw new IllegalStateException("cannot receive multiple init calls".toString());
            }
            if (p0 != 0) {
                throw new IllegalStateException("init loadId must be the initial value, 0".toString());
            }
            this.IsEnabledMessage.add(p2);
            this.WakelockPlusApiCompanion = 0;
            int isEnabledMessage2 = p2.getIsEnabledMessage();
            if (isEnabledMessage2 == Integer.MIN_VALUE) {
                isEnabledMessage2 = 0;
            }
            this.ColorUtils = isEnabledMessage2;
            int flutterError2 = p2.getFlutterError();
            this.ColorUtilsCompanion = flutterError2 != Integer.MIN_VALUE ? flutterError2 : 0;
        }
        return true;
    }

    public final PagingState<Key, Value> FlutterError(ViewportHint.Access p0) {
        Integer numValueOf;
        int size;
        List list = CollectionsKt.toList(this.WakelockPlusApi);
        if (p0 != null) {
            int i = this.ToggleMessageCompanion.FlutterError ? this.ColorUtilsCompanion : 0;
            int i2 = -this.WakelockPlusApiCompanion;
            int lastIndex = CollectionsKt.getLastIndex(this.WakelockPlusApi);
            int i3 = this.WakelockPlusApiCompanion;
            int colorUtils = p0.getColorUtils();
            for (int i4 = i2; i4 < colorUtils; i4++) {
                if (i4 > lastIndex - i3) {
                    size = this.ToggleMessageCompanion.ColorUtilsCompanion;
                } else {
                    size = this.WakelockPlusApi.get(this.WakelockPlusApiCompanion + i4).ColorUtilsCompanion().size();
                }
                i += size;
            }
            int colorUtilsCompanion = i + p0.getColorUtilsCompanion();
            if (p0.getColorUtils() < i2) {
                colorUtilsCompanion -= this.ToggleMessageCompanion.ColorUtilsCompanion;
            }
            numValueOf = Integer.valueOf(colorUtilsCompanion);
        } else {
            numValueOf = null;
        }
        PagingConfig pagingConfig = this.ToggleMessageCompanion;
        return new PagingState<>(list, numValueOf, pagingConfig, pagingConfig.FlutterError ? this.ColorUtilsCompanion : 0);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J>\u0010\f\u001a\u00028\u0004\"\u0004\b\u0004\u0010\b2#\u0010\u0005\u001a\u001f\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\n¢\u0006\u0002\b\u000b\u0012\u0004\u0012\u00028\u00040\tH\u0086Hø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/PageFetcherSnapshotState$Holder;", "", "Key", "Value", "Landroidx/paging/PagingConfig;", "p0", "<init>", "(Landroidx/paging/PagingConfig;)V", "T", "Lkotlin/Function1;", "Landroidx/paging/PageFetcherSnapshotState;", "Lkotlin/ParameterName;", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/paging/PagingConfig;", "ColorUtils", "Lkotlinx/coroutines/sync/Mutex;", "FlutterError", "Lkotlinx/coroutines/sync/Mutex;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Landroidx/paging/PageFetcherSnapshotState;"}, k = 1, mv = {1, 4, 2})
    public static final class Holder<Key, Value> {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final PagingConfig ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final Mutex IsEnabledMessageCompanion;
        private final PageFetcherSnapshotState<Key, Value> IsEnabledMessage;

        public Holder(PagingConfig pagingConfig) {
            Intrinsics.checkNotNullParameter(pagingConfig, "");
            this.ColorUtils = pagingConfig;
            this.IsEnabledMessageCompanion = MutexKt.IsEnabledMessageCompanion();
            this.IsEnabledMessage = new PageFetcherSnapshotState<>(pagingConfig, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final <T> java.lang.Object ColorUtilsCompanion(kotlin.jvm.functions.Function1<? super androidx.paging.PageFetcherSnapshotState<Key, Value>, ? extends T> r6, kotlin.coroutines.Continuation<? super T> r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof androidx.paging.PageFetcherSnapshotState$Holder$withLock$1
                if (r0 == 0) goto L14
                r0 = r7
                androidx.paging.PageFetcherSnapshotState$Holder$withLock$1 r0 = (androidx.paging.PageFetcherSnapshotState$Holder$withLock$1) r0
                int r1 = r0.IsEnabledMessageCompanion
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r1 = r1 & r2
                if (r1 == 0) goto L14
                int r7 = r0.IsEnabledMessageCompanion
                int r7 = r7 + r2
                r0.IsEnabledMessageCompanion = r7
                goto L19
            L14:
                androidx.paging.PageFetcherSnapshotState$Holder$withLock$1 r0 = new androidx.paging.PageFetcherSnapshotState$Holder$withLock$1
                r0.<init>(r5, r7)
            L19:
                java.lang.Object r7 = r0.IsEnabledMessage
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.IsEnabledMessageCompanion
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L41
                if (r2 != r4) goto L39
                java.lang.Object r6 = r0.FlutterError
                kotlinx.coroutines.sync.Mutex r6 = (kotlinx.coroutines.sync.Mutex) r6
                java.lang.Object r1 = r0.ColorUtilsCompanion
                kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
                java.lang.Object r0 = r0.ColorUtils
                androidx.paging.PageFetcherSnapshotState$Holder r0 = (androidx.paging.PageFetcherSnapshotState.Holder) r0
                kotlin.ResultKt.throwOnFailure(r7)
                r7 = r6
                r6 = r1
                goto L56
            L39:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L41:
                kotlin.ResultKt.throwOnFailure(r7)
                kotlinx.coroutines.sync.Mutex r7 = r5.IsEnabledMessageCompanion
                r0.ColorUtils = r5
                r0.ColorUtilsCompanion = r6
                r0.FlutterError = r7
                r0.IsEnabledMessageCompanion = r4
                java.lang.Object r0 = r7.ColorUtils(r3, r0)
                if (r0 != r1) goto L55
                return r1
            L55:
                r0 = r5
            L56:
                androidx.paging.PageFetcherSnapshotState<Key, Value> r0 = r0.IsEnabledMessage     // Catch: java.lang.Throwable -> L66
                java.lang.Object r6 = r6.invoke(r0)     // Catch: java.lang.Throwable -> L66
                kotlin.jvm.internal.InlineMarker.finallyStart(r4)
                r7.ColorUtils(r3)
                kotlin.jvm.internal.InlineMarker.finallyEnd(r4)
                return r6
            L66:
                r6 = move-exception
                kotlin.jvm.internal.InlineMarker.finallyStart(r4)
                r7.ColorUtils(r3)
                kotlin.jvm.internal.InlineMarker.finallyEnd(r4)
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcherSnapshotState.Holder.ColorUtilsCompanion(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        public static final /* synthetic */ int[] $EnumSwitchMapping$4;
        public static final /* synthetic */ int[] $EnumSwitchMapping$5;
        public static final /* synthetic */ int[] $EnumSwitchMapping$6;
        public static final /* synthetic */ int[] $EnumSwitchMapping$7;
        public static final /* synthetic */ int[] $EnumSwitchMapping$8;

        static {
            int[] iArr = new int[LoadType.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[LoadType.REFRESH.ordinal()] = 1;
            iArr[LoadType.PREPEND.ordinal()] = 2;
            iArr[LoadType.APPEND.ordinal()] = 3;
            int[] iArr2 = new int[LoadType.values().length];
            $EnumSwitchMapping$1 = iArr2;
            iArr2[LoadType.REFRESH.ordinal()] = 1;
            iArr2[LoadType.PREPEND.ordinal()] = 2;
            iArr2[LoadType.APPEND.ordinal()] = 3;
            int[] iArr3 = new int[LoadType.values().length];
            $EnumSwitchMapping$2 = iArr3;
            iArr3[LoadType.REFRESH.ordinal()] = 1;
            iArr3[LoadType.PREPEND.ordinal()] = 2;
            iArr3[LoadType.APPEND.ordinal()] = 3;
            int[] iArr4 = new int[LoadType.values().length];
            $EnumSwitchMapping$3 = iArr4;
            iArr4[LoadType.REFRESH.ordinal()] = 1;
            iArr4[LoadType.PREPEND.ordinal()] = 2;
            iArr4[LoadType.APPEND.ordinal()] = 3;
            int[] iArr5 = new int[LoadType.values().length];
            $EnumSwitchMapping$4 = iArr5;
            iArr5[LoadType.PREPEND.ordinal()] = 1;
            iArr5[LoadType.APPEND.ordinal()] = 2;
            int[] iArr6 = new int[LoadType.values().length];
            $EnumSwitchMapping$5 = iArr6;
            iArr6[LoadType.PREPEND.ordinal()] = 1;
            int[] iArr7 = new int[LoadType.values().length];
            $EnumSwitchMapping$6 = iArr7;
            iArr7[LoadType.PREPEND.ordinal()] = 1;
            int[] iArr8 = new int[LoadType.values().length];
            $EnumSwitchMapping$7 = iArr8;
            iArr8[LoadType.PREPEND.ordinal()] = 1;
            int[] iArr9 = new int[LoadType.values().length];
            $EnumSwitchMapping$8 = iArr9;
            iArr9[LoadType.PREPEND.ordinal()] = 1;
        }
    }

    public final List<PagingSource.LoadResult.Page<Key, Value>> ColorUtilsCompanion() {
        return this.WakelockPlusApi;
    }

    public final Map<LoadType, ViewportHint> FlutterError() {
        return this.ToggleMessage;
    }
}
