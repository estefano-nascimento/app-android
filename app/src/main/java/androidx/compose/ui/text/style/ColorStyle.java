package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.text.style.TextForegroundStyle;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00148WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0018\u001a\u00020\u00028WX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0017R\u0017\u0010\u0019\u001a\u00020\u00028\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/style/ColorStyle;", "Landroidx/compose/ui/text/style/TextForegroundStyle;", "Landroidx/compose/ui/graphics/Color;", "p0", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "IsEnabledMessage", "()F", "ColorUtils", "Landroidx/compose/ui/graphics/Brush;", "FlutterError", "()Landroidx/compose/ui/graphics/Brush;", "()J", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "J"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class ColorStyle implements TextForegroundStyle {
    private final long IsEnabledMessageCompanion;

    @Override // androidx.compose.ui.text.style.TextForegroundStyle
    public final Brush FlutterError() {
        return null;
    }

    private ColorStyle(long j) {
        this.IsEnabledMessageCompanion = j;
        Color.Companion companion = Color.INSTANCE;
        if (j == Color.Companion.FlutterError()) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.".toString());
        }
    }

    @Override // androidx.compose.ui.text.style.TextForegroundStyle
    /* JADX INFO: renamed from: IsEnabledMessage */
    public final float getColorUtilsCompanion() {
        return Color.ToggleMessage(this.IsEnabledMessageCompanion);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ColorStyle(IsEnabledMessageCompanion=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(this.IsEnabledMessageCompanion));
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
        return Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessageCompanion);
    }

    @Override // androidx.compose.ui.text.style.TextForegroundStyle
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final long getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof ColorStyle) && Color.ColorUtils(this.IsEnabledMessageCompanion, ((ColorStyle) p0).IsEnabledMessageCompanion);
    }

    public /* synthetic */ ColorStyle(long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(j);
    }
}
