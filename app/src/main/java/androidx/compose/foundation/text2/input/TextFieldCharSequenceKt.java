package androidx.compose.foundation.text2.input;

import androidx.compose.foundation.text2.input.internal.ToCharArray_androidKt;
import androidx.compose.ui.text.TextRange;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0004\u001a.\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a&\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\f\u0010\f\u001a\u00020\u0003*\u00020\u0001H\u0000\u001a\u0014\u0010\r\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\u001a\u0014\u0010\u0010\u001a\u00020\u0003*\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000fH\u0000\u001a,\u0010\u0011\u001a\u00020\u0012*\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u000fH\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, d2 = {"TextFieldCharSequence", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "text", "", "selection", "Landroidx/compose/ui/text/TextRange;", "composition", "TextFieldCharSequence-3r_uNRQ", "(Ljava/lang/CharSequence;JLandroidx/compose/ui/text/TextRange;)Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "", "TextFieldCharSequence-FDrldGo", "(Ljava/lang/String;J)Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "getSelectedText", "getTextAfterSelection", "maxChars", "", "getTextBeforeSelection", "toCharArray", "", FirebaseAnalytics.Param.DESTINATION, "", "destinationOffset", "sourceStartIndex", "sourceEndIndex", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextFieldCharSequenceKt {
    public static final TextFieldCharSequence IsEnabledMessage(String str, long j) {
        return new TextFieldCharSequenceWrapper(str, j, null, null);
    }

    public static final TextFieldCharSequence IsEnabledMessageCompanion(CharSequence charSequence, long j, TextRange textRange) {
        return new TextFieldCharSequenceWrapper(charSequence, j, textRange, null);
    }

    public static final void IsEnabledMessageCompanion(TextFieldCharSequence textFieldCharSequence, char[] cArr, int i, int i2, int i3) {
        Intrinsics.checkNotNull(textFieldCharSequence, "");
        ToCharArray_androidKt.IsEnabledMessageCompanion(((TextFieldCharSequenceWrapper) textFieldCharSequence).ColorUtils, cArr, i, i2, i3);
    }

    public static final CharSequence IsEnabledMessageCompanion(TextFieldCharSequence textFieldCharSequence, int i) {
        return textFieldCharSequence.subSequence(Math.max(0, TextRange.ToggleMessageCompanion(textFieldCharSequence.getColorUtilsCompanion()) - i), TextRange.ToggleMessageCompanion(textFieldCharSequence.getColorUtilsCompanion()));
    }

    public static final CharSequence FlutterError(TextFieldCharSequence textFieldCharSequence, int i) {
        return textFieldCharSequence.subSequence(TextRange.ToggleMessage(textFieldCharSequence.getColorUtilsCompanion()), Math.min(TextRange.ToggleMessage(textFieldCharSequence.getColorUtilsCompanion()) + i, textFieldCharSequence.length()));
    }

    public static final CharSequence ColorUtilsCompanion(TextFieldCharSequence textFieldCharSequence) {
        return textFieldCharSequence.subSequence(TextRange.ToggleMessageCompanion(textFieldCharSequence.getColorUtilsCompanion()), TextRange.ToggleMessage(textFieldCharSequence.getColorUtilsCompanion()));
    }

    public static /* synthetic */ TextFieldCharSequence IsEnabledMessageCompanion(CharSequence charSequence, long j) {
        return new TextFieldCharSequenceWrapper(charSequence, j, null, null);
    }
}
