package androidx.compose.animation.core;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [S] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
public final class TransitionKt$animateIntSize$1<S> extends Lambda implements Function3<Transition.Segment<S>, Composer, Integer, SpringSpec<IntSize>> {
    public static final TransitionKt$animateIntSize$1 FlutterError = new TransitionKt$animateIntSize$1();

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ SpringSpec<IntSize> invoke(Object obj, Composer composer, Integer num) {
        Composer composer2 = composer;
        composer2.IsEnabledMessage(967893300);
        SpringSpec<IntSize> springSpecColorUtils = AnimationSpecKt.ColorUtils(0.0f, 0.0f, IntSize.IsEnabledMessage(IntSizeKt.FlutterError(1, 1)), 3);
        composer2.Messages_gKt();
        return springSpecColorUtils;
    }

    public TransitionKt$animateIntSize$1() {
        super(3);
    }
}
