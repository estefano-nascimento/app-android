package androidx.compose.material.ripple;

import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0011¢\u0006\u0004\b\u000f\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/material/ripple/UnprojectedRipple;", "Landroid/graphics/drawable/RippleDrawable;", "", "p0", "<init>", "(Z)V", "Landroid/graphics/Rect;", "getDirtyBounds", "()Landroid/graphics/Rect;", "isProjected", "()Z", "Landroidx/compose/ui/graphics/Color;", "", "p1", "", "ColorUtils", "(JF)V", "", "(I)V", "IsEnabledMessage", "Z", "ColorUtilsCompanion", "FlutterError", "IsEnabledMessageCompanion", "Landroidx/compose/ui/graphics/Color;", "Ljava/lang/Integer;", "Companion", "MRadiusHelper"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class UnprojectedRipple extends RippleDrawable {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Color IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Integer ColorUtils;

    public UnprojectedRipple(boolean z) {
        super(ColorStateList.valueOf(-16777216), null, z ? new ColorDrawable(-1) : null);
        this.ColorUtilsCompanion = z;
    }

    public final void ColorUtils(long p0, float p1) {
        if (Build.VERSION.SDK_INT < 28) {
            p1 *= 2.0f;
        }
        long jFlutterError = Color.FlutterError(p0, RangesKt.coerceAtMost(p1, 1.0f));
        Color color = this.IsEnabledMessage;
        if (color == null || !Color.ColorUtils(color.Messages_gKt, jFlutterError)) {
            this.IsEnabledMessage = Color.ColorUtilsCompanion(jFlutterError);
            setColor(ColorStateList.valueOf(ColorKt.FlutterError(jFlutterError)));
        }
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.Drawable
    public final Rect getDirtyBounds() {
        if (!this.ColorUtilsCompanion) {
            this.IsEnabledMessageCompanion = true;
        }
        Rect dirtyBounds = super.getDirtyBounds();
        this.IsEnabledMessageCompanion = false;
        return dirtyBounds;
    }

    public final void ColorUtils(int p0) {
        Integer num = this.ColorUtils;
        if (num == null || num.intValue() != p0) {
            this.ColorUtils = Integer.valueOf(p0);
            MRadiusHelper mRadiusHelper = MRadiusHelper.INSTANCE;
            MRadiusHelper.ColorUtils(this, p0);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/material/ripple/UnprojectedRipple$MRadiusHelper;", "", "<init>", "()V", "Landroid/graphics/drawable/RippleDrawable;", "p0", "", "p1", "", "ColorUtils", "(Landroid/graphics/drawable/RippleDrawable;I)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class MRadiusHelper {
        public static final MRadiusHelper INSTANCE = new MRadiusHelper();

        private MRadiusHelper() {
        }

        public static void ColorUtils(RippleDrawable p0, int p1) {
            p0.setRadius(p1);
        }
    }

    @Override // android.graphics.drawable.RippleDrawable, android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    /* JADX INFO: renamed from: isProjected, reason: from getter */
    public final boolean getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
