package androidx.compose.material;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "snapElevation", ColorUtilsCompanion = "FloatingActionButton.kt", FlutterError = "androidx.compose.material.FloatingActionButtonElevationAnimatable", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {381}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"this"})
final class FloatingActionButtonElevationAnimatable$snapElevation$1 extends ContinuationImpl {
    int ColorUtilsCompanion;
    final /* synthetic */ FloatingActionButtonElevationAnimatable FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return this.FlutterError.IsEnabledMessage((Continuation<? super Unit>) this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingActionButtonElevationAnimatable$snapElevation$1(FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable, Continuation<? super FloatingActionButtonElevationAnimatable$snapElevation$1> continuation) {
        super(continuation);
        this.FlutterError = floatingActionButtonElevationAnimatable;
    }
}
