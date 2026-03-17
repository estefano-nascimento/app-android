package androidx.compose.animation.core;

import androidx.compose.animation.core.Transition;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.geometry.Size;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: Add missing generic type declarations: [S] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
public final class TransitionKt$animateSize$1<S> extends Lambda implements Function3<Transition.Segment<S>, Composer, Integer, SpringSpec<Size>> {
    public static final TransitionKt$animateSize$1 IsEnabledMessageCompanion = new TransitionKt$animateSize$1();

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ SpringSpec<Size> invoke(Object obj, Composer composer, Integer num) {
        Composer composer2 = composer;
        composer2.IsEnabledMessage(-1607152761);
        Size.Companion companion = Size.INSTANCE;
        SpringSpec<Size> springSpecColorUtils = AnimationSpecKt.ColorUtils(0.0f, 0.0f, Size.ColorUtils(VisibilityThresholdsKt.IsEnabledMessageCompanion()), 3);
        composer2.Messages_gKt();
        return springSpecColorUtils;
    }

    public TransitionKt$animateSize$1() {
        super(3);
    }
}
