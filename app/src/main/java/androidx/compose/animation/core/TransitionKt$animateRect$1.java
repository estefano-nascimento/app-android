package androidx.compose.animation.core;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.geometry.Rect;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [S] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
public final class TransitionKt$animateRect$1<S> extends Lambda implements Function3<Transition.Segment<S>, Composer, Integer, SpringSpec<Rect>> {
    public static final TransitionKt$animateRect$1 ColorUtils = new TransitionKt$animateRect$1();

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ SpringSpec<Rect> invoke(Object obj, Composer composer, Integer num) {
        Composer composer2 = composer;
        composer2.IsEnabledMessage(691336298);
        Rect.Companion companion = Rect.INSTANCE;
        SpringSpec<Rect> springSpecColorUtils = AnimationSpecKt.ColorUtils(0.0f, 0.0f, VisibilityThresholdsKt.Messages_gKt(), 3);
        composer2.Messages_gKt();
        return springSpecColorUtils;
    }

    public TransitionKt$animateRect$1() {
        super(3);
    }
}
