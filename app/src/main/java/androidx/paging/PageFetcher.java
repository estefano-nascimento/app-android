package androidx.paging;

import androidx.paging.ViewportHint;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001:\u0002\u001b\u001cJ5\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0004H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0006\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\fR\u0016\u0010\u000f\u001a\u0004\u0018\u00018\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR9\u0010\t\u001a$\b\u0001\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00108\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\r\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Landroidx/paging/PageFetcher;", "", "Key", "Value", "Landroidx/paging/PagingSource;", "p0", "ColorUtils", "(Landroidx/paging/PagingSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "IsEnabledMessage", "()V", "Landroidx/paging/PagingConfig;", "Landroidx/paging/PagingConfig;", "IsEnabledMessageCompanion", "Ljava/lang/Object;", "FlutterError", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lkotlin/jvm/functions/Function1;", "Landroidx/paging/ConflatedEventBus;", "", "ColorUtilsCompanion", "Landroidx/paging/ConflatedEventBus;", "Landroidx/paging/RemoteMediator;", "Landroidx/paging/RemoteMediator;", "ToggleMessage", "ToggleMessageCompanion", "GenerationInfo", "PagerUiReceiver"}, k = 1, mv = {1, 4, 2})
public final class PageFetcher<Key, Value> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function1<Continuation<? super PagingSource<Key, Value>>, Object> IsEnabledMessage;
    private final ConflatedEventBus<Boolean> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RemoteMediator<Key, Value> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PagingConfig ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Key FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final ConflatedEventBus<Unit> ToggleMessageCompanion;

    public final void IsEnabledMessage() {
        this.ColorUtilsCompanion.ColorUtilsCompanion(Boolean.TRUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final /* synthetic */ java.lang.Object ColorUtils(androidx.paging.PagingSource<Key, Value> r6, kotlin.coroutines.Continuation<? super androidx.paging.PagingSource<Key, Value>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof androidx.paging.PageFetcher$generateNewPagingSource$1
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r0 == 0) goto L14
            r0 = r7
            androidx.paging.PageFetcher$generateNewPagingSource$1 r0 = (androidx.paging.PageFetcher$generateNewPagingSource$1) r0
            int r2 = r0.ColorUtils
            r2 = r2 & r1
            if (r2 == 0) goto L14
            int r7 = r0.ColorUtils
            int r7 = r7 + r1
            r0.ColorUtils = r7
            goto L19
        L14:
            androidx.paging.PageFetcher$generateNewPagingSource$1 r0 = new androidx.paging.PageFetcher$generateNewPagingSource$1
            r0.<init>(r5, r7)
        L19:
            java.lang.Object r7 = r0.IsEnabledMessageCompanion
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r0.ColorUtils
            r4 = 1
            if (r3 == 0) goto L3a
            if (r3 != r4) goto L32
            java.lang.Object r6 = r0.ColorUtilsCompanion
            androidx.paging.PagingSource r6 = (androidx.paging.PagingSource) r6
            java.lang.Object r0 = r0.FlutterError
            androidx.paging.PageFetcher r0 = (androidx.paging.PageFetcher) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4d
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super androidx.paging.PagingSource<Key, Value>>, java.lang.Object> r7 = r5.IsEnabledMessage
            r0.FlutterError = r5
            r0.ColorUtilsCompanion = r6
            r0.ColorUtils = r4
            java.lang.Object r7 = r7.invoke(r0)
            if (r7 != r2) goto L4c
            return r2
        L4c:
            r0 = r5
        L4d:
            androidx.paging.PagingSource r7 = (androidx.paging.PagingSource) r7
            boolean r2 = r7 instanceof androidx.paging.LegacyPagingSource
            if (r2 == 0) goto L84
            r2 = r7
            androidx.paging.LegacyPagingSource r2 = (androidx.paging.LegacyPagingSource) r2
            androidx.paging.PagingConfig r3 = r0.ColorUtils
            int r3 = r3.ColorUtilsCompanion
            int r4 = r2.IsEnabledMessageCompanion
            if (r4 == r1) goto L82
            if (r3 != r4) goto L61
            goto L82
        L61:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Page size is already set to "
            r6.<init>(r7)
            int r7 = r2.IsEnabledMessageCompanion
            r6.append(r7)
            r7 = 46
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            throw r7
        L82:
            r2.IsEnabledMessageCompanion = r3
        L84:
            if (r7 == r6) goto Lb1
            r1 = r0
            androidx.paging.PageFetcher r1 = (androidx.paging.PageFetcher) r1
            androidx.paging.PageFetcher$generateNewPagingSource$3 r1 = new androidx.paging.PageFetcher$generateNewPagingSource$3
            r1.<init>(r0)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            java.util.concurrent.CopyOnWriteArrayList<kotlin.jvm.functions.Function0<kotlin.Unit>> r3 = r7.ColorUtilsCompanion
            r3.add(r1)
            if (r6 == 0) goto Lab
            androidx.paging.PageFetcher$generateNewPagingSource$4 r1 = new androidx.paging.PageFetcher$generateNewPagingSource$4
            r1.<init>(r0)
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            java.util.concurrent.CopyOnWriteArrayList<kotlin.jvm.functions.Function0<kotlin.Unit>> r0 = r6.ColorUtilsCompanion
            r0.remove(r1)
        Lab:
            if (r6 == 0) goto Lb0
            r6.FlutterError()
        Lb0:
            return r7
        Lb1:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "An instance of PagingSource was re-used when Pager expected to create a new\ninstance. Ensure that the pagingSourceFactory passed to Pager always returns a\nnew instance of PagingSource."
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcher.ColorUtils(androidx.paging.PagingSource, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0004B)\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Landroidx/paging/PageFetcher$PagerUiReceiver;", "", "Key", "Value", "Landroidx/paging/UiReceiver;", "Landroidx/paging/PageFetcherSnapshot;", "p0", "Landroidx/paging/ConflatedEventBus;", "", "p1", "<init>", "(Landroidx/paging/PageFetcher;Landroidx/paging/PageFetcherSnapshot;Landroidx/paging/ConflatedEventBus;)V", "Landroidx/paging/ViewportHint;", "ColorUtilsCompanion", "(Landroidx/paging/ViewportHint;)V", "ColorUtils", "Landroidx/paging/PageFetcherSnapshot;", "FlutterError", "IsEnabledMessage", "Landroidx/paging/ConflatedEventBus;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 4, 2})
    public final class PagerUiReceiver<Key, Value> implements UiReceiver {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final PageFetcherSnapshot<Key, Value> FlutterError;
        final /* synthetic */ PageFetcher FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final ConflatedEventBus<Unit> IsEnabledMessageCompanion;

        public PagerUiReceiver(PageFetcher pageFetcher, PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, ConflatedEventBus<Unit> conflatedEventBus) {
            Intrinsics.checkNotNullParameter(pageFetcherSnapshot, "");
            Intrinsics.checkNotNullParameter(conflatedEventBus, "");
            this.FlutterError = pageFetcher;
            this.FlutterError = pageFetcherSnapshot;
            this.IsEnabledMessageCompanion = conflatedEventBus;
        }

        @Override // androidx.paging.UiReceiver
        public final void ColorUtilsCompanion(ViewportHint p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            PageFetcherSnapshot<Key, Value> pageFetcherSnapshot = this.FlutterError;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p0 instanceof ViewportHint.Access) {
                pageFetcherSnapshot.ColorUtils = (ViewportHint.Access) p0;
            }
            pageFetcherSnapshot.IsEnabledMessageCompanion.FlutterError(p0);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000*\b\b\u0002\u0010\u0002*\u00020\u0001*\b\b\u0003\u0010\u0003*\u00020\u00012\u00020\u0001B1\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0007¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR(\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u0003\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u0010"}, d2 = {"Landroidx/paging/PageFetcher$GenerationInfo;", "", "Key", "Value", "Landroidx/paging/PageFetcherSnapshot;", "p0", "Landroidx/paging/PagingState;", "p1", "<init>", "(Landroidx/paging/PageFetcherSnapshot;Landroidx/paging/PagingState;)V", "FlutterError", "Landroidx/paging/PageFetcherSnapshot;", "IsEnabledMessageCompanion", "()Landroidx/paging/PageFetcherSnapshot;", "ColorUtils", "Landroidx/paging/PagingState;", "()Landroidx/paging/PagingState;", "ColorUtilsCompanion"}, k = 1, mv = {1, 4, 2})
    static final class GenerationInfo<Key, Value> {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final PagingState<Key, Value> ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final PageFetcherSnapshot<Key, Value> ColorUtils;

        public GenerationInfo(PageFetcherSnapshot<Key, Value> pageFetcherSnapshot, PagingState<Key, Value> pagingState) {
            Intrinsics.checkNotNullParameter(pageFetcherSnapshot, "");
            this.ColorUtils = pageFetcherSnapshot;
            this.ColorUtilsCompanion = pagingState;
        }

        public final PagingState<Key, Value> FlutterError() {
            return this.ColorUtilsCompanion;
        }

        public final PageFetcherSnapshot<Key, Value> IsEnabledMessageCompanion() {
            return this.ColorUtils;
        }
    }

    public static final /* synthetic */ Flow ColorUtils(PageFetcherSnapshot pageFetcherSnapshot, RemoteMediatorAccessor remoteMediatorAccessor) {
        if (remoteMediatorAccessor == null) {
            return pageFetcherSnapshot.ColorUtilsCompanion();
        }
        return SimpleChannelFlowKt.IsEnabledMessage(new PageFetcher$injectRemoteEvents$1(pageFetcherSnapshot, remoteMediatorAccessor, null));
    }
}
