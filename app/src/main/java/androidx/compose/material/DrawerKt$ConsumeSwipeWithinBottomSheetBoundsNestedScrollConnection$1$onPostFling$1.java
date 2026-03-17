package androidx.compose.material;

import com.google.firebase.firestore.local.SQLitePersistence;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "onPostFling-RZ2iAVY", ColorUtilsCompanion = "Drawer.kt", FlutterError = "androidx.compose.material.DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {SQLitePersistence.MAX_ARGS}, ToggleMessage = {"J$0"}, ToggleMessageCompanion = {"available"})
final class DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1 extends ContinuationImpl {
    final /* synthetic */ DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1 ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    int IsEnabledMessage;
    long IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.ColorUtils.ColorUtils(0L, 0L, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1(DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1 drawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1, Continuation<? super DrawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1$onPostFling$1> continuation) {
        super(continuation);
        this.ColorUtils = drawerKt$ConsumeSwipeWithinBottomSheetBoundsNestedScrollConnection$1;
    }
}
