package androidx.compose.foundation;

import android.view.View;
import android.widget.Magnifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JR\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u00068\u0017X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/PlatformMagnifierFactoryApi28Impl;", "Landroidx/compose/foundation/PlatformMagnifierFactory;", "<init>", "()V", "Landroid/view/View;", "p0", "", "p1", "Landroidx/compose/ui/unit/DpSize;", "p2", "Landroidx/compose/ui/unit/Dp;", "p3", "p4", "p5", "Landroidx/compose/ui/unit/Density;", "p6", "", "p7", "Landroidx/compose/foundation/PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl;", "ColorUtils", "(Landroid/view/View;ZJFFZLandroidx/compose/ui/unit/Density;F)Landroidx/compose/foundation/PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl;", "Z", "ColorUtilsCompanion", "()Z", "PlatformMagnifierImpl"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PlatformMagnifierFactoryApi28Impl implements PlatformMagnifierFactory {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final boolean ColorUtilsCompanion = false;
    public static final PlatformMagnifierFactoryApi28Impl INSTANCE = new PlatformMagnifierFactoryApi28Impl();

    private PlatformMagnifierFactoryApi28Impl() {
    }

    @Override // androidx.compose.foundation.PlatformMagnifierFactory
    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
    public final PlatformMagnifierImpl ColorUtilsCompanion(View p0, boolean p1, long p2, float p3, float p4, boolean p5, Density p6, float p7) {
        return new PlatformMagnifierImpl(new Magnifier(p0));
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ*\u0010\r\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u000f\u001a\u00020\u00148WX\u0096\u0004ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl;", "Landroidx/compose/foundation/PlatformMagnifier;", "Landroid/widget/Magnifier;", "p0", "<init>", "(Landroid/widget/Magnifier;)V", "", "FlutterError", "()V", "Landroidx/compose/ui/geometry/Offset;", "p1", "", "p2", "IsEnabledMessage", "(JJF)V", "ColorUtilsCompanion", "Landroid/widget/Magnifier;", "cM_", "()Landroid/widget/Magnifier;", "ColorUtils", "Landroidx/compose/ui/unit/IntSize;", "()J"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static class PlatformMagnifierImpl implements PlatformMagnifier {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final Magnifier ColorUtils;

        public PlatformMagnifierImpl(Magnifier magnifier) {
            this.ColorUtils = magnifier;
        }

        @Override // androidx.compose.foundation.PlatformMagnifier
        public long IsEnabledMessage() {
            return IntSizeKt.FlutterError(this.ColorUtils.getWidth(), this.ColorUtils.getHeight());
        }

        @Override // androidx.compose.foundation.PlatformMagnifier
        public void ColorUtilsCompanion() {
            this.ColorUtils.update();
        }

        @Override // androidx.compose.foundation.PlatformMagnifier
        public void IsEnabledMessage(long p0, long p1, float p2) {
            this.ColorUtils.show(Offset.ToggleMessage(p0), Offset.Messages_gKt(p0));
        }

        @Override // androidx.compose.foundation.PlatformMagnifier
        public void FlutterError() {
            this.ColorUtils.dismiss();
        }

        /* JADX INFO: renamed from: cM_, reason: from getter */
        public final Magnifier getColorUtils() {
            return this.ColorUtils;
        }
    }

    @Override // androidx.compose.foundation.PlatformMagnifierFactory
    public final boolean ColorUtilsCompanion() {
        return ColorUtilsCompanion;
    }
}
