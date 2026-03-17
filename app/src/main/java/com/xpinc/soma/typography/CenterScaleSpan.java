package com.xpinc.soma.typography;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lcom/xpinc/soma/typography/CenterScaleSpan;", "Landroid/text/style/MetricAffectingSpan;", "", "p0", "<init>", "()V", "Landroid/text/TextPaint;", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "updateMeasureState", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CenterScaleSpan extends MetricAffectingSpan {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float IsEnabledMessage = 0.6f;

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        int i = p0.baselineShift;
        float fAscent = p0.ascent();
        float f = this.IsEnabledMessage;
        p0.baselineShift = i + (((int) (fAscent * f)) / (f < 0.2f ? 1 : (int) ((f * 10.0f) + 1.0f)));
        p0.setTextSize(p0.getTextSize() * this.IsEnabledMessage);
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint p0) {
        Intrinsics.checkNotNullParameter(p0, "");
        updateDrawState(p0);
    }
}
