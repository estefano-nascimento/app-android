package androidx.compose.runtime;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0002\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0005"}, d2 = {"", "p0", "IsEnabledMessageCompanion", "(I)I", "", "Ljava/lang/Object;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RecomposeScopeImplKt {
    private static final Object IsEnabledMessageCompanion = new Object();

    public static final int IsEnabledMessageCompanion(int i) {
        int i2 = 306783378 & i;
        int i3 = 613566756 & i;
        return (i & (-920350135)) | (i3 >> 1) | i2 | ((i2 << 1) & i3);
    }
}
