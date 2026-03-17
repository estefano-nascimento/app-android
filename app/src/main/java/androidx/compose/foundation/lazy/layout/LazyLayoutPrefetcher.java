package androidx.compose.foundation.lazy.layout;

import android.os.Trace;
import android.view.Choreographer;
import android.view.View;
import androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 12\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u000212B'\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J\"\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001b\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0015\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001eR\u0018\u0010\u0013\u001a\u0006*\u00020\u001f0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u0016\u0010\u001d\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0016\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010*\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010#R\u0014\u0010(\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010+\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\"\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetcher;", "Landroidx/compose/runtime/RememberObserver;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$Prefetcher;", "Ljava/lang/Runnable;", "Landroid/view/Choreographer$FrameCallback;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "p0", "Landroidx/compose/ui/layout/SubcomposeLayoutState;", "p1", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;", "p2", "Landroid/view/View;", "p3", "<init>", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;Landroidx/compose/ui/layout/SubcomposeLayoutState;Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;Landroid/view/View;)V", "", "", "doFrame", "(J)V", "ColorUtilsCompanion", "()V", "IsEnabledMessageCompanion", "IsEnabledMessage", "run", "", "Landroidx/compose/ui/unit/Constraints;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "FlutterError", "(IJ)Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "ColorUtils", "J", "Landroid/view/Choreographer;", "Landroid/view/Choreographer;", "", "WakelockPlusApi", "Z", "ToggleMessage", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetcher$PrefetchRequest;", "Messages_gKt", "Landroidx/compose/runtime/collection/MutableVector;", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState;", "ArtificialStackFrames", "Landroidx/compose/ui/layout/SubcomposeLayoutState;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroid/view/View;", "Companion", "PrefetchRequest"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyLayoutPrefetcher implements RememberObserver, LazyLayoutPrefetchState.Prefetcher, Runnable, Choreographer.FrameCallback {
    private static long FlutterError;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final SubcomposeLayoutState ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private long FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final LazyLayoutItemContentFactory IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final LazyLayoutPrefetchState Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private boolean ColorUtils;
    private boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final View WakelockPlusApi;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int IsEnabledMessageCompanion = 8;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final MutableVector<PrefetchRequest> ToggleMessage = new MutableVector<>(new PrefetchRequest[16]);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Choreographer ColorUtilsCompanion = Choreographer.getInstance();

    @Override // androidx.compose.runtime.RememberObserver
    public final void ColorUtilsCompanion() {
    }

    public LazyLayoutPrefetcher(LazyLayoutPrefetchState lazyLayoutPrefetchState, SubcomposeLayoutState subcomposeLayoutState, LazyLayoutItemContentFactory lazyLayoutItemContentFactory, View view) {
        this.Messages_gKt = lazyLayoutPrefetchState;
        this.ToggleMessageCompanion = subcomposeLayoutState;
        this.IsEnabledMessage = lazyLayoutItemContentFactory;
        this.WakelockPlusApi = view;
        Companion.ColorUtilsCompanion(view);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long p0) {
        if (this.ColorUtils) {
            this.WakelockPlusApi.post(this);
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.Prefetcher
    public final LazyLayoutPrefetchState.PrefetchHandle FlutterError(int p0, long p1) {
        PrefetchRequest prefetchRequest = new PrefetchRequest(p0, p1, null);
        this.ToggleMessage.FlutterError(prefetchRequest);
        if (!this.WakelockPlusApiCompanion) {
            this.WakelockPlusApiCompanion = true;
            this.WakelockPlusApi.post(this);
        }
        return prefetchRequest;
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void IsEnabledMessage() {
        this.Messages_gKt.FlutterError = this;
        this.ColorUtils = true;
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u000e\u0010\u0014R\u0016\u0010\t\u001a\u00020\u000b8\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0010\u0010\rR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00158\u0007@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\t\u0010\u0016\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetcher$PrefetchRequest;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetchState$PrefetchHandle;", "", "p0", "Landroidx/compose/ui/unit/Constraints;", "p1", "<init>", "(IJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "ColorUtilsCompanion", "()V", "", "ColorUtils", "Z", "IsEnabledMessage", "J", "FlutterError", "()J", "IsEnabledMessageCompanion", "I", "()I", "Landroidx/compose/ui/layout/SubcomposeLayoutState$PrecomposedSlotHandle;", "Landroidx/compose/ui/layout/SubcomposeLayoutState$PrecomposedSlotHandle;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class PrefetchRequest implements LazyLayoutPrefetchState.PrefetchHandle {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        boolean IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        SubcomposeLayoutState.PrecomposedSlotHandle ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        boolean ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final long FlutterError;
        private final int IsEnabledMessageCompanion;

        private PrefetchRequest(int i, long j) {
            this.IsEnabledMessageCompanion = i;
            this.FlutterError = j;
        }

        @Override // androidx.compose.foundation.lazy.layout.LazyLayoutPrefetchState.PrefetchHandle
        public final void ColorUtilsCompanion() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = this.ColorUtils;
            if (precomposedSlotHandle != null) {
                precomposedSlotHandle.FlutterError();
            }
            this.ColorUtils = null;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final int getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final long getFlutterError() {
            return this.FlutterError;
        }

        public /* synthetic */ PrefetchRequest(int i, long j, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, j);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutPrefetcher$Companion;", "", "<init>", "()V", "", "FlutterError", "J", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static final /* synthetic */ void ColorUtilsCompanion(android.view.View r4) {
            /*
                long r0 = androidx.compose.foundation.lazy.layout.LazyLayoutPrefetcher.ColorUtils()
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 != 0) goto L2a
                android.view.Display r0 = r4.getDisplay()
                boolean r4 = r4.isInEditMode()
                if (r4 != 0) goto L20
                if (r0 == 0) goto L20
                float r4 = r0.getRefreshRate()
                r0 = 1106247680(0x41f00000, float:30.0)
                int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
                if (r0 >= 0) goto L22
            L20:
                r4 = 1114636288(0x42700000, float:60.0)
            L22:
                r0 = 1315859240(0x4e6e6b28, float:1.0E9)
                float r0 = r0 / r4
                long r0 = (long) r0
                androidx.compose.foundation.lazy.layout.LazyLayoutPrefetcher.ColorUtils(r0)
            L2a:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyLayoutPrefetcher.Companion.ColorUtilsCompanion(android.view.View):void");
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void IsEnabledMessageCompanion() {
        this.ColorUtils = false;
        this.Messages_gKt.FlutterError = null;
        this.WakelockPlusApi.removeCallbacks(this);
        this.ColorUtilsCompanion.removeFrameCallback(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        long j;
        int i = 0;
        if (this.ToggleMessage.ColorUtils == 0 || !this.WakelockPlusApiCompanion || !this.ColorUtils || this.WakelockPlusApi.getWindowVisibility() != 0) {
            this.WakelockPlusApiCompanion = false;
            return;
        }
        long nanos = TimeUnit.MILLISECONDS.toNanos(this.WakelockPlusApi.getDrawingTime()) + FlutterError;
        int i2 = System.nanoTime() > nanos ? 1 : 0;
        boolean z = false;
        while (this.ToggleMessage.ColorUtils != 0 && !z) {
            PrefetchRequest prefetchRequest = this.ToggleMessage.IsEnabledMessage[i];
            LazyLayoutItemProvider lazyLayoutItemProviderInvoke = this.IsEnabledMessage.IsEnabledMessageCompanion().invoke();
            if (!prefetchRequest.IsEnabledMessage) {
                int iIsEnabledMessage = lazyLayoutItemProviderInvoke.IsEnabledMessage();
                int isEnabledMessageCompanion = prefetchRequest.getIsEnabledMessageCompanion();
                if (isEnabledMessageCompanion >= 0 && isEnabledMessageCompanion < iIsEnabledMessage) {
                    if (prefetchRequest.ColorUtils == null) {
                        Trace.beginSection("compose:lazylist:prefetch:compose");
                        try {
                            long jNanoTime = System.nanoTime();
                            boolean z2 = z;
                            if (jNanoTime + this.FlutterError >= nanos && i2 == 0) {
                                z = true;
                            } else {
                                Object objColorUtilsCompanion = lazyLayoutItemProviderInvoke.ColorUtilsCompanion(prefetchRequest.getIsEnabledMessageCompanion());
                                Function2<Composer, Integer, Unit> function2ColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(prefetchRequest.getIsEnabledMessageCompanion(), objColorUtilsCompanion, lazyLayoutItemProviderInvoke.IsEnabledMessageCompanion(prefetchRequest.getIsEnabledMessageCompanion()));
                                LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.ToggleMessageCompanion.ColorUtilsCompanion;
                                if (layoutNodeSubcompositionsState == null) {
                                    throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout".toString());
                                }
                                prefetchRequest.ColorUtils = layoutNodeSubcompositionsState.IsEnabledMessage(objColorUtilsCompanion, function2ColorUtilsCompanion);
                                long jNanoTime2 = System.nanoTime();
                                long j2 = this.FlutterError;
                                long j3 = jNanoTime2 - jNanoTime;
                                if (j2 != 0) {
                                    j3 = (j3 / 4) + ((j2 / 4) * 3);
                                }
                                this.FlutterError = j3;
                                i2 = i;
                                z = z2;
                            }
                            Unit unit = Unit.INSTANCE;
                        } finally {
                        }
                    } else {
                        boolean z3 = z;
                        if (!(!prefetchRequest.ColorUtilsCompanion)) {
                            throw new IllegalStateException("request already measured".toString());
                        }
                        Trace.beginSection("compose:lazylist:prefetch:measure");
                        try {
                            long jNanoTime3 = System.nanoTime();
                            if (this.IsEnabledMessageCompanion + jNanoTime3 >= nanos && i2 == 0) {
                                Unit unit2 = Unit.INSTANCE;
                                j = nanos;
                                z3 = true;
                            } else {
                                SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = prefetchRequest.ColorUtils;
                                Intrinsics.checkNotNull(precomposedSlotHandle);
                                int iIsEnabledMessageCompanion = precomposedSlotHandle.IsEnabledMessageCompanion();
                                int i3 = i;
                                while (i3 < iIsEnabledMessageCompanion) {
                                    precomposedSlotHandle.ColorUtilsCompanion(i3, prefetchRequest.getFlutterError());
                                    i3++;
                                    nanos = nanos;
                                }
                                j = nanos;
                                long jNanoTime4 = System.nanoTime();
                                long j4 = this.IsEnabledMessageCompanion;
                                long j5 = jNanoTime4 - jNanoTime3;
                                if (j4 != 0) {
                                    long j6 = j4 / 4;
                                    long j7 = j5 / 4;
                                    Long.signum(j6);
                                    j5 = j7 + (j6 * 3);
                                }
                                this.IsEnabledMessageCompanion = j5;
                                this.ToggleMessage.IsEnabledMessage(0);
                                i2 = 0;
                            }
                            Trace.endSection();
                            z = z3;
                            nanos = j;
                            i = 0;
                        } finally {
                        }
                    }
                }
            }
            this.ToggleMessage.IsEnabledMessage(0);
            i = 0;
            z = z;
            nanos = nanos;
        }
        boolean z4 = i;
        if (z) {
            this.ColorUtilsCompanion.postFrameCallback(this);
        } else {
            this.WakelockPlusApiCompanion = z4;
        }
    }
}
