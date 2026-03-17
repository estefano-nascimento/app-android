package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "LazyAnimateScroll.kt", FlutterError = "androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2", IsEnabledMessage = {0, 0, 0, 0, 0, 0, 0, 0, 1}, IsEnabledMessageCompanion = {182, 280}, ToggleMessage = {"L$0", "L$1", "L$2", "L$3", "F$0", "F$1", "F$2", "I$0", "L$0"}, ToggleMessageCompanion = {"$this$scroll", "loop", "anim", "loops", "targetDistancePx", "boundDistancePx", "minDistancePx", "forward", "$this$scroll"})
final class LazyAnimateScrollKt$animateScrollToItem$2 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {
    int ArtificialStackFrames;
    final /* synthetic */ int ColorUtils;
    final /* synthetic */ int ColorUtilsCompanion;
    final /* synthetic */ int FlutterError;
    final /* synthetic */ Density IsEnabledMessage;
    final /* synthetic */ LazyLayoutAnimateScrollScope IsEnabledMessageCompanion;
    float Messages_gKt;
    float ToggleMessage;
    int ToggleMessageCompanion;
    float WakelockPlusApi;
    private /* synthetic */ Object WakelockPlusApiCodec;
    Object WakelockPlusApiCompanion;
    Object WakelockPlusApiCompanionExternalSyntheticLambda0;
    Object WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bf A[Catch: ItemFoundInScroll -> 0x01ad, TryCatch #2 {ItemFoundInScroll -> 0x01ad, blocks: (B:52:0x019a, B:24:0x00bb, B:26:0x00bf, B:28:0x00c7, B:30:0x00d9, B:36:0x00ea, B:40:0x0130, B:44:0x013d), top: B:83:0x019a }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d9 A[Catch: ItemFoundInScroll -> 0x01ad, TryCatch #2 {ItemFoundInScroll -> 0x01ad, blocks: (B:52:0x019a, B:24:0x00bb, B:26:0x00bf, B:28:0x00c7, B:30:0x00d9, B:36:0x00ea, B:40:0x0130, B:44:0x013d), top: B:83:0x019a }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0194 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0195  */
    /* JADX WARN: Type inference failed for: r12v1, types: [T, androidx.compose.animation.core.AnimationState] */
    /* JADX WARN: Type inference failed for: r8v12, types: [T, androidx.compose.animation.core.AnimationState] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0195 -> B:83:0x019a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r36) {
        /*
            Method dump skipped, instruction units count: 592
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public static final /* synthetic */ boolean ColorUtilsCompanion(boolean z, LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i, int i2) {
        if (z) {
            if (lazyLayoutAnimateScrollScope.FlutterError() <= i && (lazyLayoutAnimateScrollScope.FlutterError() != i || lazyLayoutAnimateScrollScope.ColorUtilsCompanion() <= i2)) {
                return false;
            }
        } else if (lazyLayoutAnimateScrollScope.FlutterError() >= i && (lazyLayoutAnimateScrollScope.FlutterError() != i || lazyLayoutAnimateScrollScope.ColorUtilsCompanion() >= i2)) {
            return false;
        }
        return true;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(ScrollScope scrollScope, Continuation<? super Unit> continuation) {
        return ((LazyAnimateScrollKt$animateScrollToItem$2) create(scrollScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LazyAnimateScrollKt$animateScrollToItem$2 lazyAnimateScrollKt$animateScrollToItem$2 = new LazyAnimateScrollKt$animateScrollToItem$2(this.FlutterError, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.ColorUtils, this.ColorUtilsCompanion, continuation);
        lazyAnimateScrollKt$animateScrollToItem$2.WakelockPlusApiCodec = obj;
        return lazyAnimateScrollKt$animateScrollToItem$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LazyAnimateScrollKt$animateScrollToItem$2(int i, Density density, LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i2, int i3, Continuation<? super LazyAnimateScrollKt$animateScrollToItem$2> continuation) {
        super(2, continuation);
        this.FlutterError = i;
        this.IsEnabledMessage = density;
        this.IsEnabledMessageCompanion = lazyLayoutAnimateScrollScope;
        this.ColorUtils = i2;
        this.ColorUtilsCompanion = i3;
    }
}
