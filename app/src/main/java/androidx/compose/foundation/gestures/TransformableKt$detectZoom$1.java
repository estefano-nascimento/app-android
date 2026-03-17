package androidx.compose.foundation.gestures;

import com.appsflyer.AppsFlyerProperties;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "detectZoom", ColorUtilsCompanion = "Transformable.kt", FlutterError = "androidx.compose.foundation.gestures.TransformableKt", IsEnabledMessage = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, IsEnabledMessageCompanion = {216, 218, 262}, ToggleMessage = {"L$0", "L$1", "L$2", "Z$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "L$0", "L$1", "L$2", "Z$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "L$0", "L$1", "L$2", "L$3", "Z$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "I$2"}, ToggleMessageCompanion = {"$this$detectZoom", AppsFlyerProperties.CHANNEL, "canPan", "panZoomLock", "rotation", "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "$this$detectZoom", AppsFlyerProperties.CHANNEL, "canPan", "panZoomLock", "rotation", "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "$this$detectZoom", AppsFlyerProperties.CHANNEL, "canPan", "event", "panZoomLock", "rotation", "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "canceled"})
final class TransformableKt$detectZoom$1 extends ContinuationImpl {
    Object ArtificialStackFrames;
    float ColorUtils;
    int ColorUtilsCompanion;
    int FlutterError;
    float IsEnabledMessage;
    float IsEnabledMessageCompanion;
    int Messages_gKt;
    Object ToggleMessage;
    Object ToggleMessageCompanion;
    Object WakelockPlusApi;
    long WakelockPlusApiCompanion;
    /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0;
    boolean WakelockPlusApiCompanionExternalSyntheticLambda1;
    int WakelockPlusApiCompanioncodec2;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = obj;
        this.WakelockPlusApiCompanioncodec2 |= Integer.MIN_VALUE;
        return TransformableKt.IsEnabledMessageCompanion(null, false, null, null, this);
    }

    TransformableKt$detectZoom$1(Continuation<? super TransformableKt$detectZoom$1> continuation) {
        super(continuation);
    }
}
