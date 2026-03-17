package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "animateElevation", ColorUtilsCompanion = "FloatingActionButton.kt", FlutterError = "androidx.compose.material3.FloatingActionButtonElevationAnimatable", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {623}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "to"})
final class FloatingActionButtonElevationAnimatable$animateElevation$1 extends ContinuationImpl {
    int ColorUtils;
    Object ColorUtilsCompanion;
    final /* synthetic */ FloatingActionButtonElevationAnimatable FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return this.FlutterError.ColorUtils(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingActionButtonElevationAnimatable$animateElevation$1(FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable, Continuation<? super FloatingActionButtonElevationAnimatable$animateElevation$1> continuation) {
        super(continuation);
        this.FlutterError = floatingActionButtonElevationAnimatable;
    }
}
