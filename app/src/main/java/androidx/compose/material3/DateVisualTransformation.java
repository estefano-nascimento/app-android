package androidx.compose.material3;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000b\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\fR\u0014\u0010\u0012\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\f"}, d2 = {"Landroidx/compose/material3/DateVisualTransformation;", "Landroidx/compose/ui/text/input/VisualTransformation;", "Landroidx/compose/material3/DateInputFormat;", "p0", "<init>", "(Landroidx/compose/material3/DateInputFormat;)V", "Landroidx/compose/ui/text/AnnotatedString;", "Landroidx/compose/ui/text/input/TransformedText;", "IsEnabledMessage", "(Landroidx/compose/ui/text/AnnotatedString;)Landroidx/compose/ui/text/input/TransformedText;", "", "ColorUtils", "I", "IsEnabledMessageCompanion", "Landroidx/compose/material3/DateInputFormat;", "ColorUtilsCompanion", "Landroidx/compose/material3/DateVisualTransformation$dateOffsetTranslator$1;", "Landroidx/compose/material3/DateVisualTransformation$dateOffsetTranslator$1;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DateVisualTransformation implements VisualTransformation {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final DateVisualTransformation$dateOffsetTranslator$1 ColorUtils = new OffsetMapping() { // from class: androidx.compose.material3.DateVisualTransformation$dateOffsetTranslator$1
        @Override // androidx.compose.ui.text.input.OffsetMapping
        public final int IsEnabledMessageCompanion(int p0) {
            if (p0 < this.ColorUtilsCompanion.IsEnabledMessageCompanion) {
                return p0;
            }
            if (p0 < this.ColorUtilsCompanion.FlutterError) {
                return p0 + 1;
            }
            if (p0 > this.ColorUtilsCompanion.IsEnabledMessage) {
                p0 = this.ColorUtilsCompanion.IsEnabledMessage;
            }
            return p0 + 2;
        }

        @Override // androidx.compose.ui.text.input.OffsetMapping
        public final int IsEnabledMessage(int p0) {
            return p0 > this.ColorUtilsCompanion.IsEnabledMessageCompanion + (-1) ? p0 <= this.ColorUtilsCompanion.FlutterError + (-1) ? p0 - 1 : p0 <= this.ColorUtilsCompanion.IsEnabledMessage + 1 ? p0 - 2 : this.ColorUtilsCompanion.IsEnabledMessage : p0;
        }
    };
    private final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final DateInputFormat ColorUtilsCompanion;

    /* JADX WARN: Type inference failed for: r8v3, types: [androidx.compose.material3.DateVisualTransformation$dateOffsetTranslator$1] */
    public DateVisualTransformation(DateInputFormat dateInputFormat) {
        this.ColorUtilsCompanion = dateInputFormat;
        this.IsEnabledMessageCompanion = StringsKt.indexOf$default((CharSequence) dateInputFormat.getColorUtilsCompanion(), dateInputFormat.getIsEnabledMessage(), 0, false, 6, (Object) null);
        this.FlutterError = StringsKt.lastIndexOf$default((CharSequence) dateInputFormat.getColorUtilsCompanion(), dateInputFormat.getIsEnabledMessage(), 0, false, 6, (Object) null);
        this.IsEnabledMessage = dateInputFormat.getFlutterError().length();
    }

    @Override // androidx.compose.ui.text.input.VisualTransformation
    public final TransformedText IsEnabledMessage(AnnotatedString p0) {
        String colorUtils;
        int i = 0;
        if (p0.getColorUtils().length() > this.IsEnabledMessage) {
            colorUtils = StringsKt.substring(p0.getColorUtils(), RangesKt.until(0, this.IsEnabledMessage));
        } else {
            colorUtils = p0.getColorUtils();
        }
        String str = colorUtils;
        String string = "";
        int i2 = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            int i3 = i2 + 1;
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append(cCharAt);
            String string2 = sb.toString();
            if (i3 == this.IsEnabledMessageCompanion || i2 + 2 == this.FlutterError) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string2);
                sb2.append(this.ColorUtilsCompanion.getIsEnabledMessage());
                string = sb2.toString();
            } else {
                string = string2;
            }
            i++;
            i2 = i3;
        }
        return new TransformedText(new AnnotatedString(string, null, null, 6, null), this.ColorUtils);
    }
}
