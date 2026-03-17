package androidx.compose.animation.core;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [S] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
public final class TransitionKt$animateInt$1<S> extends Lambda implements Function3<Transition.Segment<S>, Composer, Integer, SpringSpec<Integer>> {
    public static final TransitionKt$animateInt$1 FlutterError = new TransitionKt$animateInt$1();

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ SpringSpec<Integer> invoke(Object obj, Composer composer, Integer num) {
        Composer composer2 = composer;
        composer2.IsEnabledMessage(-785273069);
        SpringSpec<Integer> springSpecColorUtils = AnimationSpecKt.ColorUtils(0.0f, 0.0f, 1, 3);
        composer2.Messages_gKt();
        return springSpecColorUtils;
    }

    public TransitionKt$animateInt$1() {
        super(3);
    }
}
