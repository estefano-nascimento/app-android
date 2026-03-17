package androidx.compose.ui.text.platform.extensions;

import android.text.Spannable;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.PlaceholderVerticalAlign;
import androidx.compose.ui.text.android.style.PlaceholderSpan;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitType;
import androidx.emoji2.text.EmojiSpan;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a/\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\"\u0018\u0010\f\u001a\u00020\u000b*\u00020\n8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r"}, d2 = {"Landroid/text/Spannable;", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "p0", "Landroidx/compose/ui/unit/Density;", "p1", "", "IsEnabledMessageCompanion", "(Landroid/text/Spannable;Ljava/util/List;Landroidx/compose/ui/unit/Density;)V", "Landroidx/compose/ui/unit/TextUnit;", "", "ColorUtils", "(J)I"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PlaceholderExtensions_androidKt {
    private static final int ColorUtils(long j) {
        long jColorUtilsCompanion = TextUnit.ColorUtilsCompanion(j);
        TextUnitType.Companion companion = TextUnitType.INSTANCE;
        if (TextUnitType.IsEnabledMessage(jColorUtilsCompanion, TextUnitType.Companion.IsEnabledMessage())) {
            return 0;
        }
        TextUnitType.Companion companion2 = TextUnitType.INSTANCE;
        return TextUnitType.IsEnabledMessage(jColorUtilsCompanion, TextUnitType.Companion.ColorUtilsCompanion()) ? 1 : 2;
    }

    public static final void IsEnabledMessageCompanion(Spannable spannable, List<AnnotatedString.Range<Placeholder>> list, Density density) {
        int i;
        int i2;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            AnnotatedString.Range<Placeholder> range = list.get(i3);
            Placeholder placeholder = range.IsEnabledMessageCompanion;
            int i4 = range.ColorUtils;
            int i5 = range.FlutterError;
            for (Object obj : spannable.getSpans(i4, i5, EmojiSpan.class)) {
                spannable.removeSpan((EmojiSpan) obj);
            }
            float fIsEnabledMessage = TextUnit.IsEnabledMessage(placeholder.getIsEnabledMessage());
            int iColorUtils = ColorUtils(placeholder.getIsEnabledMessage());
            float fIsEnabledMessage2 = TextUnit.IsEnabledMessage(placeholder.getColorUtils());
            int iColorUtils2 = ColorUtils(placeholder.getColorUtils());
            float fColorUtilsCompanion = density.getIsEnabledMessage();
            float colorUtilsCompanion = density.getColorUtilsCompanion();
            int colorUtilsCompanion2 = placeholder.getColorUtilsCompanion();
            PlaceholderVerticalAlign.Companion companion = PlaceholderVerticalAlign.INSTANCE;
            if (PlaceholderVerticalAlign.FlutterError(colorUtilsCompanion2, PlaceholderVerticalAlign.Companion.ColorUtilsCompanion())) {
                i2 = 0;
            } else {
                PlaceholderVerticalAlign.Companion companion2 = PlaceholderVerticalAlign.INSTANCE;
                if (PlaceholderVerticalAlign.FlutterError(colorUtilsCompanion2, PlaceholderVerticalAlign.Companion.ToggleMessageCompanion())) {
                    i = 1;
                } else {
                    PlaceholderVerticalAlign.Companion companion3 = PlaceholderVerticalAlign.INSTANCE;
                    if (PlaceholderVerticalAlign.FlutterError(colorUtilsCompanion2, PlaceholderVerticalAlign.Companion.IsEnabledMessage())) {
                        i = 2;
                    } else {
                        PlaceholderVerticalAlign.Companion companion4 = PlaceholderVerticalAlign.INSTANCE;
                        if (PlaceholderVerticalAlign.FlutterError(colorUtilsCompanion2, PlaceholderVerticalAlign.Companion.FlutterError())) {
                            i = 3;
                        } else {
                            PlaceholderVerticalAlign.Companion companion5 = PlaceholderVerticalAlign.INSTANCE;
                            if (PlaceholderVerticalAlign.FlutterError(colorUtilsCompanion2, PlaceholderVerticalAlign.Companion.WakelockPlusApi())) {
                                i = 4;
                            } else {
                                PlaceholderVerticalAlign.Companion companion6 = PlaceholderVerticalAlign.INSTANCE;
                                if (PlaceholderVerticalAlign.FlutterError(colorUtilsCompanion2, PlaceholderVerticalAlign.Companion.ColorUtils())) {
                                    i = 5;
                                } else {
                                    PlaceholderVerticalAlign.Companion companion7 = PlaceholderVerticalAlign.INSTANCE;
                                    if (!PlaceholderVerticalAlign.FlutterError(colorUtilsCompanion2, PlaceholderVerticalAlign.Companion.IsEnabledMessageCompanion())) {
                                        throw new IllegalStateException("Invalid PlaceholderVerticalAlign".toString());
                                    }
                                    i = 6;
                                }
                            }
                        }
                    }
                }
                i2 = i;
            }
            SpannableExtensions_androidKt.IsEnabledMessage(spannable, new PlaceholderSpan(fIsEnabledMessage, iColorUtils, fIsEnabledMessage2, iColorUtils2, fColorUtilsCompanion * colorUtilsCompanion, i2), i4, i5);
        }
    }
}
