package androidx.compose.foundation.text2.input.internal;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0005\u001a\u00020\u0000*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "p0", "IsEnabledMessageCompanion", "(I)I", "", "FlutterError", "(Ljava/lang/CharSequence;I)I"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CodepointHelpers_jvmKt {
    public static final int FlutterError(CharSequence charSequence, int i) {
        return Character.codePointAt(charSequence, i);
    }

    public static final int IsEnabledMessageCompanion(int i) {
        return Character.charCount(i);
    }
}
