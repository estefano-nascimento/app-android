package androidx.compose.ui.text.android;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\n8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013R\u0016\u0010\u000e\u001a\u00020\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0011\u0010\u0015\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001d"}, d2 = {"Landroidx/compose/ui/text/android/LayoutIntrinsics;", "", "", "p0", "Landroid/text/TextPaint;", "p1", "", "p2", "<init>", "(Ljava/lang/CharSequence;Landroid/text/TextPaint;I)V", "Landroid/text/BoringLayout$Metrics;", "ColorUtilsCompanion", "Landroid/text/BoringLayout$Metrics;", "", "ColorUtils", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "IsEnabledMessage", "FlutterError", "()Landroid/text/BoringLayout$Metrics;", "", "Messages_gKt", "Z", "Ljava/lang/CharSequence;", "WakelockPlusApi", "()F", "ToggleMessageCompanion", "I", "WakelockPlusApiCompanion", "Landroid/text/TextPaint;", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LayoutIntrinsics {
    private BoringLayout.Metrics ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final TextPaint ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final CharSequence WakelockPlusApi;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private boolean ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private float IsEnabledMessageCompanion = Float.NaN;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public float FlutterError = Float.NaN;

    public LayoutIntrinsics(CharSequence charSequence, TextPaint textPaint, int i) {
        this.WakelockPlusApi = charSequence;
        this.ToggleMessage = textPaint;
        this.WakelockPlusApiCompanion = i;
    }

    public final BoringLayout.Metrics IsEnabledMessage() {
        if (!this.ColorUtils) {
            TextDirectionHeuristic textDirectionHeuristicColorUtilsCompanion = TextLayoutKt.ColorUtilsCompanion(this.WakelockPlusApiCompanion);
            BoringLayoutFactory boringLayoutFactory = BoringLayoutFactory.INSTANCE;
            this.ColorUtilsCompanion = BoringLayoutFactory.ColorUtilsCompanion(this.WakelockPlusApi, this.ToggleMessage, textDirectionHeuristicColorUtilsCompanion);
            this.ColorUtils = true;
        }
        return this.ColorUtilsCompanion;
    }

    public final float ColorUtilsCompanion() {
        if (!Float.isNaN(this.IsEnabledMessageCompanion)) {
            return this.IsEnabledMessageCompanion;
        }
        Float fValueOf = IsEnabledMessage() != null ? Float.valueOf(r0.width) : null;
        if (fValueOf == null) {
            CharSequence charSequence = this.WakelockPlusApi;
            fValueOf = Float.valueOf((float) Math.ceil(Layout.getDesiredWidth(charSequence, 0, charSequence.length(), this.ToggleMessage)));
        }
        if (LayoutIntrinsicsKt.IsEnabledMessage(fValueOf.floatValue(), this.WakelockPlusApi, this.ToggleMessage)) {
            fValueOf = Float.valueOf(fValueOf.floatValue() + 0.5f);
        }
        float fFloatValue = fValueOf.floatValue();
        this.IsEnabledMessageCompanion = fFloatValue;
        return fFloatValue;
    }
}
