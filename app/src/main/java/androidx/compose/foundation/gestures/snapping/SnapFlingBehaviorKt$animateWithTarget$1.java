package androidx.compose.foundation.gestures.snapping;

import com.google.android.gms.wallet.WalletConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "animateWithTarget", ColorUtilsCompanion = "SnapFlingBehavior.kt", FlutterError = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", IsEnabledMessage = {0, 0, 0, 0}, IsEnabledMessageCompanion = {WalletConstants.ERROR_CODE_BUYER_ACCOUNT_ERROR}, ToggleMessage = {"L$0", "L$1", "F$0", "F$1"}, ToggleMessageCompanion = {"animationState", "consumedUpToNow", "targetOffset", "initialVelocity"})
final class SnapFlingBehaviorKt$animateWithTarget$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    int FlutterError;
    float IsEnabledMessage;
    float IsEnabledMessageCompanion;
    /* synthetic */ Object WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApiCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return SnapFlingBehaviorKt.ColorUtils(null, 0.0f, 0.0f, null, null, null, this);
    }

    SnapFlingBehaviorKt$animateWithTarget$1(Continuation<? super SnapFlingBehaviorKt$animateWithTarget$1> continuation) {
        super(continuation);
    }
}
