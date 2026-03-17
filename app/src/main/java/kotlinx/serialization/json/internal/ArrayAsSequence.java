package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0019\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001J\u001f\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\b\u001a\u00020\u00078\u0007¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u00020\u00028\u0017@\u0017X\u0096\f¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lkotlinx/serialization/json/internal/ArrayAsSequence;", "", "", "p0", "p1", "subSequence", "(II)Ljava/lang/CharSequence;", "", "ColorUtils", "[C", "ColorUtilsCompanion", "I", "IsEnabledMessage"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ArrayAsSequence implements CharSequence {
    final char[] ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    int IsEnabledMessage;

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i) {
        return this.ColorUtils[i];
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int p0, int p1) {
        return StringsKt.concatToString(this.ColorUtils, p0, Math.min(p1, length()));
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return this.IsEnabledMessage;
    }
}
