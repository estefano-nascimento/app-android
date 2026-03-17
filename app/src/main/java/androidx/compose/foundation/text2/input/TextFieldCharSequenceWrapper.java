package androidx.compose.foundation.text2.input;

import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0017X\u0096\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\n\u001a\u00020\u00048\u0017X\u0097\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001d\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001f\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text2/input/TextFieldCharSequenceWrapper;", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "", "p0", "Landroidx/compose/ui/text/TextRange;", "p1", "p2", "<init>", "(Ljava/lang/CharSequence;JLandroidx/compose/ui/text/TextRange;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "ColorUtilsCompanion", "(Ljava/lang/CharSequence;)Z", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "subSequence", "(II)Ljava/lang/CharSequence;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/text/TextRange;", "IsEnabledMessage", "()Landroidx/compose/ui/text/TextRange;", "IsEnabledMessageCompanion", "FlutterError", "J", "ColorUtils", "()J", "Ljava/lang/CharSequence;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class TextFieldCharSequenceWrapper implements TextFieldCharSequence {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TextRange IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final CharSequence ColorUtils;

    private TextFieldCharSequenceWrapper(CharSequence charSequence, long j, TextRange textRange) {
        this.ColorUtils = charSequence;
        this.ColorUtilsCompanion = TextRangeKt.ColorUtils(j, charSequence.length());
        this.IsEnabledMessageCompanion = textRange != null ? TextRange.ColorUtilsCompanion(TextRangeKt.ColorUtils(textRange.Messages_gKt, charSequence.length())) : null;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i) {
        return this.ColorUtils.charAt(i);
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return this.ColorUtils.length();
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int p0, int p1) {
        return this.ColorUtils.subSequence(p0, p1);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.ColorUtils.toString();
    }

    @Override // androidx.compose.foundation.text2.input.TextFieldCharSequence
    public final boolean ColorUtilsCompanion(CharSequence p0) {
        return StringsKt.contentEquals(this.ColorUtils, p0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || getClass() != p0.getClass()) {
            return false;
        }
        TextFieldCharSequenceWrapper textFieldCharSequenceWrapper = (TextFieldCharSequenceWrapper) p0;
        if (TextRange.ColorUtils(getColorUtilsCompanion(), textFieldCharSequenceWrapper.getColorUtilsCompanion()) && Intrinsics.areEqual(getIsEnabledMessageCompanion(), textFieldCharSequenceWrapper.getIsEnabledMessageCompanion())) {
            return StringsKt.contentEquals(this.ColorUtils, textFieldCharSequenceWrapper.ColorUtils);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtils.hashCode();
        int iWakelockPlusApiCompanion = TextRange.WakelockPlusApiCompanion(getColorUtilsCompanion());
        TextRange isEnabledMessageCompanion = getIsEnabledMessageCompanion();
        return (((iHashCode * 31) + iWakelockPlusApiCompanion) * 31) + (isEnabledMessageCompanion != null ? TextRange.WakelockPlusApiCompanion(isEnabledMessageCompanion.Messages_gKt) : 0);
    }

    @Override // androidx.compose.foundation.text2.input.TextFieldCharSequence
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final long getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.compose.foundation.text2.input.TextFieldCharSequence
    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final TextRange getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public /* synthetic */ TextFieldCharSequenceWrapper(CharSequence charSequence, long j, TextRange textRange, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, j, textRange);
    }
}
