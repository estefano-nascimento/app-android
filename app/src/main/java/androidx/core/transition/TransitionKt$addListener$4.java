package androidx.core.transition;

import android.transition.Transition;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/transition/Transition;", "p0", "", "ColorUtils", "(Landroid/transition/Transition;)V"}, k = 3, mv = {1, 8, 0}, xi = 176)
public final class TransitionKt$addListener$4 extends Lambda implements Function1<Transition, Unit> {
    public static final TransitionKt$addListener$4 IsEnabledMessageCompanion = new TransitionKt$addListener$4();

    public final void ColorUtils(Transition transition) {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Transition transition) {
        ColorUtils(transition);
        return Unit.INSTANCE;
    }

    public TransitionKt$addListener$4() {
        super(1);
    }
}
