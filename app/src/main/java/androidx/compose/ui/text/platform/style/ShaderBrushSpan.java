package androidx.compose.ui.text.platform.style;

import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.text.platform.AndroidTextPaint_androidKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\r\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00138\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R.\u0010\u0011\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u00178G@GX\u0087\u008e\u0002ø\u0001\u0000¢\u0006\u0012\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u000f\u0010\u0019\"\u0004\b\u0016\u0010\u001a\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/platform/style/ShaderBrushSpan;", "Landroid/text/style/CharacterStyle;", "Landroid/text/style/UpdateAppearance;", "Landroidx/compose/ui/graphics/ShaderBrush;", "p0", "", "p1", "<init>", "(Landroidx/compose/ui/graphics/ShaderBrush;F)V", "Landroid/text/TextPaint;", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils", "Landroidx/compose/ui/graphics/ShaderBrush;", "IsEnabledMessageCompanion", "()Landroidx/compose/ui/graphics/ShaderBrush;", "Landroidx/compose/runtime/State;", "Landroid/graphics/Shader;", "Landroidx/compose/runtime/State;", "IsEnabledMessage", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/runtime/MutableState;", "()J", "(J)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ShaderBrushSpan extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ShaderBrush FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final float ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableState IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final State<Shader> IsEnabledMessage;

    public ShaderBrushSpan(ShaderBrush shaderBrush, float f) {
        this.FlutterError = shaderBrush;
        this.ColorUtils = f;
        Size.Companion companion = Size.INSTANCE;
        this.IsEnabledMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Size.ColorUtils(Size.Companion.IsEnabledMessage()), null, 2, null);
        this.IsEnabledMessage = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<Shader>() { // from class: androidx.compose.ui.text.platform.style.ShaderBrushSpan$shaderState$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final Shader invoke() {
                long jColorUtils = this.FlutterError.ColorUtils();
                Size.Companion companion2 = Size.INSTANCE;
                if (jColorUtils == Size.Companion.IsEnabledMessage() || Size.Messages_gKt(this.FlutterError.ColorUtils())) {
                    return null;
                }
                return this.FlutterError.getFlutterError().IsEnabledMessageCompanion(this.FlutterError.ColorUtils());
            }

            {
                super(0);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long ColorUtils() {
        return ((Size) this.IsEnabledMessageCompanion.getIsEnabledMessage()).ColorUtilsCompanion;
    }

    public final void IsEnabledMessage(long j) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(Size.ColorUtils(j));
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint p0) {
        AndroidTextPaint_androidKt.FlutterError(p0, this.ColorUtils);
        p0.setShader(this.IsEnabledMessage.getIsEnabledMessage());
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final ShaderBrush getFlutterError() {
        return this.FlutterError;
    }
}
