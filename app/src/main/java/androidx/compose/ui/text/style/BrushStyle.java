package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.text.style.TextForegroundStyle;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0012\u001a\u00020\u001b8WX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001cR\u001a\u0010\u0018\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\u0012\u0010\u001e\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/style/BrushStyle;", "Landroidx/compose/ui/text/style/TextForegroundStyle;", "Landroidx/compose/ui/graphics/ShaderBrush;", "p0", "", "p1", "<init>", "(Landroidx/compose/ui/graphics/ShaderBrush;F)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage", "()F", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/Brush;", "FlutterError", "()Landroidx/compose/ui/graphics/Brush;", "ColorUtils", "Landroidx/compose/ui/graphics/Color;", "()J", "Landroidx/compose/ui/graphics/ShaderBrush;", "()Landroidx/compose/ui/graphics/ShaderBrush;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class BrushStyle implements TextForegroundStyle {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final ShaderBrush FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    public BrushStyle(ShaderBrush shaderBrush, float f) {
        this.FlutterError = shaderBrush;
        this.ColorUtilsCompanion = f;
    }

    @Override // androidx.compose.ui.text.style.TextForegroundStyle
    /* JADX INFO: renamed from: ColorUtils */
    public final long getIsEnabledMessageCompanion() {
        Color.Companion companion = Color.INSTANCE;
        return Color.Companion.FlutterError();
    }

    @Override // androidx.compose.ui.text.style.TextForegroundStyle
    public final Brush FlutterError() {
        return this.FlutterError;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrushStyle(FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.ui.text.style.TextForegroundStyle
    public final /* synthetic */ TextForegroundStyle ColorUtilsCompanion(Function0 function0) {
        return TextForegroundStyle.CC.IsEnabledMessage(this, function0);
    }

    @Override // androidx.compose.ui.text.style.TextForegroundStyle
    public final /* synthetic */ TextForegroundStyle ColorUtils(TextForegroundStyle textForegroundStyle) {
        return TextForegroundStyle.CC.ColorUtilsCompanion(this, textForegroundStyle);
    }

    public final int hashCode() {
        return (this.FlutterError.hashCode() * 31) + Float.floatToIntBits(this.ColorUtilsCompanion);
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final ShaderBrush getFlutterError() {
        return this.FlutterError;
    }

    @Override // androidx.compose.ui.text.style.TextForegroundStyle
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final float getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof BrushStyle)) {
            return false;
        }
        BrushStyle brushStyle = (BrushStyle) p0;
        return Intrinsics.areEqual(this.FlutterError, brushStyle.FlutterError) && Float.compare(this.ColorUtilsCompanion, brushStyle.ColorUtilsCompanion) == 0;
    }
}
