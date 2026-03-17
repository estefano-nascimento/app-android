package androidx.compose.foundation.pager;

import androidx.compose.animation.core.AnimationSpec;
import com.microsoft.appcenter.analytics.ingestion.models.PageLog;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "animateScrollToPage", ColorUtilsCompanion = "PagerState.kt", FlutterError = "androidx.compose.foundation.pager.PagerState", IsEnabledMessage = {0, 0, 0, 0}, IsEnabledMessageCompanion = {508, 517}, ToggleMessage = {"L$0", "L$1", "I$0", "F$0"}, ToggleMessageCompanion = {"this", "animationSpec", PageLog.TYPE, "pageOffsetFraction"})
final class PagerState$animateScrollToPage$1 extends ContinuationImpl {
    int ColorUtils;
    Object ColorUtilsCompanion;
    float FlutterError;
    Object IsEnabledMessage;
    int IsEnabledMessageCompanion;
    final /* synthetic */ PagerState ToggleMessage;
    /* synthetic */ Object ToggleMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ToggleMessageCompanion = obj;
        this.ColorUtils |= Integer.MIN_VALUE;
        return this.ToggleMessage.IsEnabledMessageCompanion(0, 0.0f, (AnimationSpec<Float>) null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PagerState$animateScrollToPage$1(PagerState pagerState, Continuation<? super PagerState$animateScrollToPage$1> continuation) {
        super(continuation);
        this.ToggleMessage = pagerState;
    }
}
