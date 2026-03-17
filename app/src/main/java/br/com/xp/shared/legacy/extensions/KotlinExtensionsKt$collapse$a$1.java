package br.com.xp.shared.legacy.extensions;

import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.LinearLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/shared/legacy/extensions/KotlinExtensionsKt$collapse$a$1;", "Landroid/view/animation/Animation;", "", "p0", "Landroid/view/animation/Transformation;", "p1", "", "applyTransformation", "(FLandroid/view/animation/Transformation;)V", "", "willChangeBounds", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class KotlinExtensionsKt$collapse$a$1 extends Animation {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    final /* synthetic */ int ColorUtils;
    final /* synthetic */ LinearLayout IsEnabledMessage;

    @Override // android.view.animation.Animation
    protected final void applyTransformation(float p0, Transformation p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p1, "");
            if (p0 == 2.0f) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(p1, "");
            if (p0 == 1.0f) {
                return;
            }
        }
        int i3 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            ViewGroup.LayoutParams layoutParams = this.IsEnabledMessage.getLayoutParams();
            int i4 = this.ColorUtils;
            layoutParams.height = i4 / ((int) (i4 * p0));
        } else {
            ViewGroup.LayoutParams layoutParams2 = this.IsEnabledMessage.getLayoutParams();
            int i5 = this.ColorUtils;
            layoutParams2.height = i5 - ((int) (i5 * p0));
        }
        this.IsEnabledMessage.requestLayout();
    }

    @Override // android.view.animation.Animation
    public final boolean willChangeBounds() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 125;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }
}
