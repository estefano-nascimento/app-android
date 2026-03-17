package androidx.compose.foundation;

import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "applyToFling-BMRW4eQ", ColorUtilsCompanion = "AndroidOverscroll.android.kt", FlutterError = "androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect", IsEnabledMessage = {1, 1}, IsEnabledMessageCompanion = {223, 248}, ToggleMessage = {"L$0", "J$0"}, ToggleMessageCompanion = {"this", "remainingVelocity"})
final class AndroidEdgeEffectOverscrollEffect$applyToFling$1 extends ContinuationImpl {
    Object ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    long FlutterError;
    int IsEnabledMessage;
    final /* synthetic */ AndroidEdgeEffectOverscrollEffect IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.IsEnabledMessageCompanion.IsEnabledMessage(0L, (Function2<? super Velocity, ? super Continuation<? super Velocity>, ? extends Object>) null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AndroidEdgeEffectOverscrollEffect$applyToFling$1(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, Continuation<? super AndroidEdgeEffectOverscrollEffect$applyToFling$1> continuation) {
        super(continuation);
        this.IsEnabledMessageCompanion = androidEdgeEffectOverscrollEffect;
    }
}
