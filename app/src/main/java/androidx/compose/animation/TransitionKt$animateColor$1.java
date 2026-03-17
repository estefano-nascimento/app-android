package androidx.compose.animation;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [S] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
public final class TransitionKt$animateColor$1<S> extends Lambda implements Function3<Transition.Segment<S>, Composer, Integer, SpringSpec<Color>> {
    public static final TransitionKt$animateColor$1 IsEnabledMessageCompanion = new TransitionKt$animateColor$1();

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ SpringSpec<Color> invoke(Object obj, Composer composer, Integer num) {
        Composer composer2 = composer;
        composer2.IsEnabledMessage(-1457805428);
        SpringSpec<Color> springSpecColorUtils = AnimationSpecKt.ColorUtils(0.0f, 0.0f, null, 7);
        composer2.Messages_gKt();
        return springSpecColorUtils;
    }

    public TransitionKt$animateColor$1() {
        super(3);
    }
}
