package androidx.compose.animation.core;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [S, T] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
public final class TransitionKt$animateValue$1<S, T> extends Lambda implements Function3<Transition.Segment<S>, Composer, Integer, SpringSpec<T>> {
    public static final TransitionKt$animateValue$1 FlutterError = new TransitionKt$animateValue$1();

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(Object obj, Composer composer, Integer num) {
        Composer composer2 = composer;
        composer2.IsEnabledMessage(-895531546);
        SpringSpec springSpecColorUtils = AnimationSpecKt.ColorUtils(0.0f, 0.0f, null, 7);
        composer2.Messages_gKt();
        return springSpecColorUtils;
    }

    public TransitionKt$animateValue$1() {
        super(3);
    }
}
