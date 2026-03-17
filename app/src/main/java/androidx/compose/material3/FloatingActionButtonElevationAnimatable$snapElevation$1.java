package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "snapElevation", ColorUtilsCompanion = "FloatingActionButton.kt", FlutterError = "androidx.compose.material3.FloatingActionButtonElevationAnimatable", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {609}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class FloatingActionButtonElevationAnimatable$snapElevation$1 extends ContinuationImpl {
    Object ColorUtilsCompanion;
    int FlutterError;
    final /* synthetic */ FloatingActionButtonElevationAnimatable IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return this.IsEnabledMessage.ColorUtilsCompanion(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingActionButtonElevationAnimatable$snapElevation$1(FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable, Continuation<? super FloatingActionButtonElevationAnimatable$snapElevation$1> continuation) {
        super(continuation);
        this.IsEnabledMessage = floatingActionButtonElevationAnimatable;
    }
}
