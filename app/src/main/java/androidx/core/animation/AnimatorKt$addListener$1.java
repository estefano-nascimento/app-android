package androidx.core.animation;

import android.animation.Animator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/animation/Animator;", "p0", "", "IsEnabledMessage", "(Landroid/animation/Animator;)V"}, k = 3, mv = {1, 8, 0}, xi = 176)
public final class AnimatorKt$addListener$1 extends Lambda implements Function1<Animator, Unit> {
    public static final AnimatorKt$addListener$1 IsEnabledMessageCompanion = new AnimatorKt$addListener$1();

    public final void IsEnabledMessage(Animator animator) {
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Animator animator) {
        IsEnabledMessage(animator);
        return Unit.INSTANCE;
    }

    public AnimatorKt$addListener$1() {
        super(1);
    }
}
