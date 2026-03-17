package androidx.compose.material.ripple;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;
import androidx.compose.ui.geometry.Size;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 ,2\u00020\u0001:\u0001,B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J0\u0010\u001d\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u001cø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR\u0018\u0010\u0018\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001e\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010$\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010\u0007\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010+\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material/ripple/RippleHostView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "FlutterError", "()V", "Landroid/graphics/drawable/Drawable;", "p0", "invalidateDrawable", "(Landroid/graphics/drawable/Drawable;)V", "", "", "p1", "p2", "p3", "p4", "onLayout", "(ZIIII)V", "onMeasure", "(II)V", "refreshDrawableState", "IsEnabledMessageCompanion", "(Z)V", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/graphics/Color;", "", "ColorUtilsCompanion", "(JIJF)V", "Ljava/lang/Boolean;", "", "ToggleMessage", "Ljava/lang/Long;", "Lkotlin/Function0;", "ColorUtils", "Lkotlin/jvm/functions/Function0;", "IsEnabledMessage", "Ljava/lang/Runnable;", "WakelockPlusApi", "Ljava/lang/Runnable;", "Landroidx/compose/material/ripple/UnprojectedRipple;", "Landroidx/compose/material/ripple/UnprojectedRipple;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RippleHostView extends View {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    Function0<Unit> IsEnabledMessage;
    UnprojectedRipple FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    Boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private Long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private Runnable ColorUtils;
    public static final int IsEnabledMessage = 8;
    private static final int[] ColorUtilsCompanion = {android.R.attr.state_pressed, android.R.attr.state_enabled};
    private static final int[] Messages_gKt = new int[0];

    @Override // android.view.View
    protected final void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    public RippleHostView(Context context) {
        super(context);
    }

    @Override // android.view.View
    protected final void onMeasure(int p0, int p1) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable p0) {
        Function0<Unit> function0 = this.IsEnabledMessage;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void ColorUtilsCompanion(long p0, int p1, long p2, float p3) {
        UnprojectedRipple unprojectedRipple = this.FlutterError;
        if (unprojectedRipple == null) {
            return;
        }
        unprojectedRipple.ColorUtils(p1);
        unprojectedRipple.ColorUtils(p2, p3);
        Rect rect = new Rect(0, 0, MathKt.roundToInt(Size.IsEnabledMessage(p0)), MathKt.roundToInt(Size.FlutterError(p0)));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        unprojectedRipple.setBounds(rect);
    }

    public final void FlutterError() {
        this.IsEnabledMessage = null;
        Runnable runnable = this.ColorUtils;
        if (runnable != null) {
            removeCallbacks(runnable);
            Runnable runnable2 = this.ColorUtils;
            Intrinsics.checkNotNull(runnable2);
            runnable2.run();
        } else {
            UnprojectedRipple unprojectedRipple = this.FlutterError;
            if (unprojectedRipple != null) {
                unprojectedRipple.setState(Messages_gKt);
            }
        }
        UnprojectedRipple unprojectedRipple2 = this.FlutterError;
        if (unprojectedRipple2 == null) {
            return;
        }
        unprojectedRipple2.setVisible(false, false);
        unscheduleDrawable(unprojectedRipple2);
    }

    final void IsEnabledMessageCompanion(boolean p0) {
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.ColorUtils;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l = this.IsEnabledMessageCompanion;
        long jLongValue = l != null ? l.longValue() : 0L;
        if (p0 || jCurrentAnimationTimeMillis - jLongValue >= 5) {
            int[] iArr = p0 ? ColorUtilsCompanion : Messages_gKt;
            UnprojectedRipple unprojectedRipple = this.FlutterError;
            if (unprojectedRipple != null) {
                unprojectedRipple.setState(iArr);
            }
        } else {
            Runnable runnable2 = new Runnable() { // from class: androidx.compose.material.ripple.RippleHostView$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    RippleHostView.ColorUtils(this.FlutterError);
                }
            };
            this.ColorUtils = runnable2;
            postDelayed(runnable2, 50L);
        }
        this.IsEnabledMessageCompanion = Long.valueOf(jCurrentAnimationTimeMillis);
    }

    public static /* synthetic */ void ColorUtils(RippleHostView rippleHostView) {
        UnprojectedRipple unprojectedRipple = rippleHostView.FlutterError;
        if (unprojectedRipple != null) {
            unprojectedRipple.setState(Messages_gKt);
        }
        rippleHostView.ColorUtils = null;
    }
}
