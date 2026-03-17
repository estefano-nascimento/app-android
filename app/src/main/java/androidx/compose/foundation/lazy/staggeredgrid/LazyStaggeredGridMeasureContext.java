package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.ui.layout.Placeable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ$\u0010\u001d\u001a\u00020\u001c*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\r*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0005¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u001f\u001a\u00020\u00058\u0007¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u001a\u0010\u001d\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\"\u001a\u0004\b$\u0010#R\u001d\u0010!\u001a\u00020\u000b8\u0007X\u0087\u0004ø\u0001\u0001¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u001d\u0010%\u001a\u00020\u00128\u0007X\u0087\u0004ø\u0001\u0001¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b\u001d\u0010'R\u001a\u0010$\u001a\u00020\u00188\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010(\u001a\u0004\b\u001f\u0010)R\u001a\u0010.\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010*\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b.\u00101R\u001a\u00102\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b.\u0010\"\u001a\u0004\b/\u0010#R\u001a\u00105\u001a\u0002038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b5\u00106R\u001a\u0010/\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b5\u0010\"\u001a\u0004\b2\u0010#R\u001a\u00108\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b7\u0010\"\u001a\u0004\b*\u0010#R\u001a\u00109\u001a\u00020\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b9\u0010;R\u001a\u0010=\u001a\u00020<8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b=\u0010?R \u00107\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010@\u001a\u0004\b7\u0010AR\u001a\u0010B\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bB\u0010DR\u001a\u0010F\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\bE\u0010+\u001a\u0004\b8\u0010-R\u001a\u0010J\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bG\u0010I\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;", "", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "p0", "", "", "p1", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "p2", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "p3", "Landroidx/compose/ui/unit/Constraints;", "p4", "", "p5", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "p6", "p7", "Landroidx/compose/ui/unit/IntOffset;", "p8", "p9", "p10", "p11", "p12", "Lkotlinx/coroutines/CoroutineScope;", "p13", "<init>", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;JZLandroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;IJIIZILkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/lazy/staggeredgrid/SpanRange;", "ColorUtils", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;II)J", "FlutterError", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;I)Z", "ColorUtilsCompanion", "I", "()I", "IsEnabledMessageCompanion", "IsEnabledMessage", "J", "()J", "Lkotlinx/coroutines/CoroutineScope;", "()Lkotlinx/coroutines/CoroutineScope;", "Messages_gKt", "Z", "_CREATION", "()Z", "WakelockPlusApi", "ToggleMessage", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "ToggleMessageCompanion", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo;", "WakelockPlusApiCompanion", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo;", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureProvider;", "WakelockPlusApiCodec", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureProvider;", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureProvider;", "Ljava/util/List;", "()Ljava/util/List;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "_BOUNDARY", "CoroutineDebuggingKt", "ICustomTabsCallback", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "ICustomTabsCallbackDefault"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridMeasureContext {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final int ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CoroutineScope IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final LazyStaggeredGridState ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final long IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final boolean WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final LazyStaggeredGridItemProvider Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final LazyStaggeredGridLaneInfo WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final int ToggleMessageCompanion;
    private final LazyStaggeredGridMeasureProvider WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final List<Integer> ArtificialStackFrames;
    private final LazyStaggeredGridSlots WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final LazyLayoutMeasureScope WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final boolean CoroutineDebuggingKt;

    private LazyStaggeredGridMeasureContext(LazyStaggeredGridState lazyStaggeredGridState, List<Integer> list, final LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider, final LazyStaggeredGridSlots lazyStaggeredGridSlots, long j, final boolean z, final LazyLayoutMeasureScope lazyLayoutMeasureScope, int i, long j2, int i2, int i3, boolean z2, int i4, CoroutineScope coroutineScope) {
        this.ICustomTabsCallbackDefault = lazyStaggeredGridState;
        this.ArtificialStackFrames = list;
        this.Messages_gKt = lazyStaggeredGridItemProvider;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = lazyStaggeredGridSlots;
        this.ColorUtilsCompanion = j;
        this.WakelockPlusApi = z;
        this.WakelockPlusApiCompanioncodec2 = lazyLayoutMeasureScope;
        this.ToggleMessage = i;
        this.IsEnabledMessage = j2;
        this.ColorUtils = i2;
        this.FlutterError = i3;
        this.CoroutineDebuggingKt = z2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i4;
        this.IsEnabledMessageCompanion = coroutineScope;
        this.WakelockPlusApiCodec = new LazyStaggeredGridMeasureProvider(z, lazyStaggeredGridItemProvider, lazyLayoutMeasureScope, lazyStaggeredGridSlots) { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext$measuredItemProvider$1
            @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureProvider
            public final LazyStaggeredGridMeasuredItem ColorUtilsCompanion(int p0, int p1, int p2, Object p3, Object p4, List<? extends Placeable> p5) {
                return new LazyStaggeredGridMeasuredItem(p0, p3, p5, this.IsEnabledMessage.getWakelockPlusApi(), this.IsEnabledMessage.getWakelockPlusApiCompanionExternalSyntheticLambda0(), p1, p2, this.IsEnabledMessage.getColorUtils(), this.IsEnabledMessage.getFlutterError(), p4, this.IsEnabledMessage.getICustomTabsCallbackDefault().getICustomTabsCallbackStubProxy());
            }
        };
        this.WakelockPlusApiCompanion = lazyStaggeredGridState.get_CREATION();
        this.ToggleMessageCompanion = lazyStaggeredGridSlots.getFlutterError().length;
    }

    public static boolean FlutterError(LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider, int i) {
        return lazyStaggeredGridItemProvider.ColorUtils().FlutterError(i);
    }

    public final long ColorUtils(LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider, int i, int i2) {
        boolean zFlutterError = lazyStaggeredGridItemProvider.ColorUtils().FlutterError(i);
        int i3 = zFlutterError ? this.ToggleMessageCompanion : 1;
        if (zFlutterError) {
            i2 = 0;
        }
        return SpanRange.FlutterError(i2, i3);
    }

    /* JADX INFO: renamed from: _CREATION, reason: from getter */
    public final boolean getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from getter */
    public final LazyStaggeredGridState getICustomTabsCallbackDefault() {
        return this.ICustomTabsCallbackDefault;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from getter */
    public final boolean getCoroutineDebuggingKt() {
        return this.CoroutineDebuggingKt;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from getter */
    public final LazyStaggeredGridSlots getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public final List<Integer> ArtificialStackFrames() {
        return this.ArtificialStackFrames;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from getter */
    public final LazyStaggeredGridMeasureProvider getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
    public final LazyLayoutMeasureScope getWakelockPlusApiCompanioncodec2() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final int getWakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final int getToggleMessage() {
        return this.ToggleMessage;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final LazyStaggeredGridLaneInfo getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final int getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final LazyStaggeredGridItemProvider getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final CoroutineScope getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final long getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final long getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    public /* synthetic */ LazyStaggeredGridMeasureContext(LazyStaggeredGridState lazyStaggeredGridState, List list, LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider, LazyStaggeredGridSlots lazyStaggeredGridSlots, long j, boolean z, LazyLayoutMeasureScope lazyLayoutMeasureScope, int i, long j2, int i2, int i3, boolean z2, int i4, CoroutineScope coroutineScope, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyStaggeredGridState, list, lazyStaggeredGridItemProvider, lazyStaggeredGridSlots, j, z, lazyLayoutMeasureScope, i, j2, i2, i3, z2, i4, coroutineScope);
    }
}
