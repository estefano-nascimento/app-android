package androidx.compose.ui.text.android.style;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tR\u0011\u0010\r\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/ui/text/android/style/LetterSpacingSpanPx;", "Landroid/text/style/MetricAffectingSpan;", "", "p0", "<init>", "(F)V", "Landroid/text/TextPaint;", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "updateMeasureState", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LetterSpacingSpanPx extends MetricAffectingSpan {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    public LetterSpacingSpanPx(float f) {
        this.IsEnabledMessageCompanion = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint p0) {
        float textSize = p0.getTextSize() * p0.getTextScaleX();
        if (textSize != 0.0f) {
            p0.setLetterSpacing(this.IsEnabledMessageCompanion / textSize);
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint p0) {
        float textSize = p0.getTextSize() * p0.getTextScaleX();
        if (textSize != 0.0f) {
            p0.setLetterSpacing(this.IsEnabledMessageCompanion / textSize);
        }
    }
}
