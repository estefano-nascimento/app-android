package androidx.compose.ui.graphics;

import android.graphics.Shader;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\u000f\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H&ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u000b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u001e\u0010\u0012\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/ShaderBrush;", "Landroidx/compose/ui/graphics/Brush;", "<init>", "()V", "Landroidx/compose/ui/geometry/Size;", "p0", "Landroidx/compose/ui/graphics/Paint;", "p1", "", "p2", "", "ColorUtils", "(JLandroidx/compose/ui/graphics/Paint;F)V", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/ColorUtils;", "IsEnabledMessageCompanion", "(J)Landroid/graphics/Shader;", "J", "FlutterError", "Landroid/graphics/Shader;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class ShaderBrush extends Brush {
    private Shader FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private long ColorUtils;

    public abstract Shader IsEnabledMessageCompanion(long p0);

    public ShaderBrush() {
        super(null);
        Size.Companion companion = Size.INSTANCE;
        this.ColorUtils = Size.Companion.IsEnabledMessage();
    }

    @Override // androidx.compose.ui.graphics.Brush
    public final void ColorUtils(long p0, Paint p1, float p2) {
        Shader shaderIsEnabledMessageCompanion = this.FlutterError;
        if (shaderIsEnabledMessageCompanion == null || !Size.IsEnabledMessageCompanion(this.ColorUtils, p0)) {
            if (Size.Messages_gKt(p0)) {
                shaderIsEnabledMessageCompanion = null;
                this.FlutterError = null;
                Size.Companion companion = Size.INSTANCE;
                this.ColorUtils = Size.Companion.IsEnabledMessage();
            } else {
                shaderIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0);
                this.FlutterError = shaderIsEnabledMessageCompanion;
                this.ColorUtils = p0;
            }
        }
        long jColorUtilsCompanion = p1.ColorUtilsCompanion();
        Color.Companion companion2 = Color.INSTANCE;
        if (!Color.ColorUtils(jColorUtilsCompanion, Color.Companion.IsEnabledMessageCompanion())) {
            Color.Companion companion3 = Color.INSTANCE;
            p1.IsEnabledMessage(Color.Companion.IsEnabledMessageCompanion());
        }
        if (!Intrinsics.areEqual(p1.ToggleMessageCompanion(), shaderIsEnabledMessageCompanion)) {
            p1.IsEnabledMessageCompanion(shaderIsEnabledMessageCompanion);
        }
        if (p1.IsEnabledMessage() != p2) {
            p1.ColorUtils(p2);
        }
    }
}
