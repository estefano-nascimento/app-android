package androidx.compose.ui.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import androidx.compose.ui.text.android.TextLayout;
import androidx.compose.ui.text.android.style.IndentationFixSpan;
import androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidParagraph_androidKt {
    public static final /* synthetic */ CharSequence FlutterError(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return charSequence;
        }
        SpannableString spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
        SpannableExtensions_androidKt.IsEnabledMessage(spannableString, new IndentationFixSpan(), spannableString.length() - 1, spannableString.length() - 1);
        return spannableString;
    }

    public static final /* synthetic */ int IsEnabledMessageCompanion(TextLayout textLayout, int i) {
        int artificialStackFrames = textLayout.getArtificialStackFrames();
        for (int i2 = 0; i2 < artificialStackFrames; i2++) {
            if (textLayout.ColorUtils(i2) > i) {
                return i2;
            }
        }
        return textLayout.getArtificialStackFrames();
    }

    public static final /* synthetic */ boolean IsEnabledMessageCompanion(TextStyle textStyle, boolean z) {
        if (!z || TextUnit.FlutterError(textStyle.ColorUtils.getMessages_gKt(), TextUnitKt.ColorUtilsCompanion(0))) {
            return false;
        }
        long messages_gKt = textStyle.ColorUtils.getMessages_gKt();
        TextUnit.Companion companion = TextUnit.INSTANCE;
        if (TextUnit.FlutterError(messages_gKt, TextUnit.Companion.FlutterError())) {
            return false;
        }
        int toggleMessageCompanion = textStyle.ColorUtilsCompanion.getToggleMessageCompanion();
        TextAlign.Companion companion2 = TextAlign.INSTANCE;
        if (TextAlign.FlutterError(toggleMessageCompanion, TextAlign.Companion.ToggleMessageCompanion())) {
            return false;
        }
        int toggleMessageCompanion2 = textStyle.ColorUtilsCompanion.getToggleMessageCompanion();
        TextAlign.Companion companion3 = TextAlign.INSTANCE;
        if (TextAlign.FlutterError(toggleMessageCompanion2, TextAlign.Companion.WakelockPlusApiCompanion())) {
            return false;
        }
        int toggleMessageCompanion3 = textStyle.ColorUtilsCompanion.getToggleMessageCompanion();
        TextAlign.Companion companion4 = TextAlign.INSTANCE;
        return !TextAlign.FlutterError(toggleMessageCompanion3, TextAlign.Companion.IsEnabledMessageCompanion());
    }

    public static final /* synthetic */ int FlutterError(int i) {
        TextAlign.Companion companion = TextAlign.INSTANCE;
        if (TextAlign.FlutterError(i, TextAlign.Companion.IsEnabledMessage())) {
            return 3;
        }
        TextAlign.Companion companion2 = TextAlign.INSTANCE;
        if (TextAlign.FlutterError(i, TextAlign.Companion.ColorUtilsCompanion())) {
            return 4;
        }
        TextAlign.Companion companion3 = TextAlign.INSTANCE;
        if (TextAlign.FlutterError(i, TextAlign.Companion.FlutterError())) {
            return 2;
        }
        TextAlign.Companion companion4 = TextAlign.INSTANCE;
        if (!TextAlign.FlutterError(i, TextAlign.Companion.WakelockPlusApiCompanion())) {
            TextAlign.Companion companion5 = TextAlign.INSTANCE;
            if (TextAlign.FlutterError(i, TextAlign.Companion.ColorUtils())) {
                return 1;
            }
        }
        return 0;
    }

    public static final /* synthetic */ int ColorUtils(int i) {
        LineBreak.Strategy.Companion companion = LineBreak.Strategy.INSTANCE;
        if (!LineBreak.Strategy.IsEnabledMessageCompanion(i, LineBreak.Strategy.Companion.ColorUtils())) {
            LineBreak.Strategy.Companion companion2 = LineBreak.Strategy.INSTANCE;
            if (LineBreak.Strategy.IsEnabledMessageCompanion(i, LineBreak.Strategy.Companion.IsEnabledMessageCompanion())) {
                return 1;
            }
            LineBreak.Strategy.Companion companion3 = LineBreak.Strategy.INSTANCE;
            if (LineBreak.Strategy.IsEnabledMessageCompanion(i, LineBreak.Strategy.Companion.FlutterError())) {
                return 2;
            }
        }
        return 0;
    }

    public static final /* synthetic */ int IsEnabledMessage(int i) {
        Hyphens.Companion companion = Hyphens.INSTANCE;
        if (Hyphens.FlutterError(i, Hyphens.Companion.IsEnabledMessageCompanion())) {
            return Build.VERSION.SDK_INT <= 32 ? 2 : 4;
        }
        Hyphens.Companion companion2 = Hyphens.INSTANCE;
        Hyphens.FlutterError(i, Hyphens.Companion.IsEnabledMessage());
        return 0;
    }

    public static final /* synthetic */ int ColorUtilsCompanion(int i) {
        LineBreak.Strictness.Companion companion = LineBreak.Strictness.INSTANCE;
        if (!LineBreak.Strictness.IsEnabledMessage(i, LineBreak.Strictness.Companion.IsEnabledMessage())) {
            LineBreak.Strictness.Companion companion2 = LineBreak.Strictness.INSTANCE;
            if (LineBreak.Strictness.IsEnabledMessage(i, LineBreak.Strictness.Companion.ColorUtils())) {
                return 1;
            }
            LineBreak.Strictness.Companion companion3 = LineBreak.Strictness.INSTANCE;
            if (LineBreak.Strictness.IsEnabledMessage(i, LineBreak.Strictness.Companion.IsEnabledMessageCompanion())) {
                return 2;
            }
            LineBreak.Strictness.Companion companion4 = LineBreak.Strictness.INSTANCE;
            if (LineBreak.Strictness.IsEnabledMessage(i, LineBreak.Strictness.Companion.ColorUtilsCompanion())) {
                return 3;
            }
        }
        return 0;
    }

    public static final /* synthetic */ int IsEnabledMessageCompanion(int i) {
        LineBreak.WordBreak.Companion companion = LineBreak.WordBreak.INSTANCE;
        if (!LineBreak.WordBreak.IsEnabledMessageCompanion(i, LineBreak.WordBreak.Companion.IsEnabledMessageCompanion())) {
            LineBreak.WordBreak.Companion companion2 = LineBreak.WordBreak.INSTANCE;
            if (LineBreak.WordBreak.IsEnabledMessageCompanion(i, LineBreak.WordBreak.Companion.IsEnabledMessage())) {
                return 1;
            }
        }
        return 0;
    }
}
