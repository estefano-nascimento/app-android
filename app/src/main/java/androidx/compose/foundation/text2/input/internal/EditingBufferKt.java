package androidx.compose.foundation.text2.input.internal;

import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\"\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/TextRange;", "p0", "p1", "IsEnabledMessageCompanion", "(JJ)J"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class EditingBufferKt {
    public static final long IsEnabledMessageCompanion(long j, long j2) {
        int iFlutterError;
        int iToggleMessageCompanion = TextRange.ToggleMessageCompanion(j);
        int iToggleMessage = TextRange.ToggleMessage(j);
        if (TextRange.IsEnabledMessageCompanion(j2, j)) {
            if (TextRange.ColorUtilsCompanion(j2, j)) {
                iToggleMessageCompanion = TextRange.ToggleMessageCompanion(j2);
                iToggleMessage = iToggleMessageCompanion;
            } else {
                if (TextRange.ColorUtilsCompanion(j, j2)) {
                    iFlutterError = TextRange.FlutterError(j2);
                } else if (TextRange.IsEnabledMessageCompanion(j2, iToggleMessageCompanion)) {
                    iToggleMessageCompanion = TextRange.ToggleMessageCompanion(j2);
                    iFlutterError = TextRange.FlutterError(j2);
                } else {
                    iToggleMessage = TextRange.ToggleMessageCompanion(j2);
                }
                iToggleMessage -= iFlutterError;
            }
        } else if (iToggleMessage > TextRange.ToggleMessageCompanion(j2)) {
            iToggleMessageCompanion -= TextRange.FlutterError(j2);
            iFlutterError = TextRange.FlutterError(j2);
            iToggleMessage -= iFlutterError;
        }
        return TextRangeKt.FlutterError(iToggleMessageCompanion, iToggleMessage);
    }
}
