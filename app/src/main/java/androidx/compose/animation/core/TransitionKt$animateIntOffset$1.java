package androidx.compose.animation.core;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [S] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
public final class TransitionKt$animateIntOffset$1<S> extends Lambda implements Function3<Transition.Segment<S>, Composer, Integer, SpringSpec<IntOffset>> {
    public static final TransitionKt$animateIntOffset$1 FlutterError = new TransitionKt$animateIntOffset$1();

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ SpringSpec<IntOffset> invoke(Object obj, Composer composer, Integer num) {
        Composer composer2 = composer;
        composer2.IsEnabledMessage(-1953479610);
        SpringSpec<IntOffset> springSpecColorUtils = AnimationSpecKt.ColorUtils(0.0f, 0.0f, IntOffset.IsEnabledMessage(IntOffsetKt.ColorUtilsCompanion(1, 1)), 3);
        composer2.Messages_gKt();
        return springSpecColorUtils;
    }

    public TransitionKt$animateIntOffset$1() {
        super(3);
    }
}
