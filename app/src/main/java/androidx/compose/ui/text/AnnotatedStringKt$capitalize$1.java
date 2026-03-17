package androidx.compose.ui.text;

import androidx.compose.ui.text.intl.LocaleList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "p0", "", "p1", "p2", "ColorUtilsCompanion", "(Ljava/lang/String;II)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class AnnotatedStringKt$capitalize$1 extends Lambda implements Function3<String, Integer, Integer, String> {
    final /* synthetic */ LocaleList $ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ String invoke(String str, Integer num, Integer num2) {
        return ColorUtilsCompanion(str, num.intValue(), num2.intValue());
    }

    public final String ColorUtilsCompanion(String str, int i, int i2) {
        if (i == 0) {
            String strSubstring = str.substring(i, i2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            return StringKt.IsEnabledMessage(strSubstring, this.$ColorUtilsCompanion);
        }
        String strSubstring2 = str.substring(i, i2);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "");
        return strSubstring2;
    }
}
