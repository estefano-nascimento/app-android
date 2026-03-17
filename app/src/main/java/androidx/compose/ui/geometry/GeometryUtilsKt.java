package androidx.compose.ui.geometry;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "", "p0", "", "IsEnabledMessageCompanion", "(F)Ljava/lang/String;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class GeometryUtilsKt {
    public static final String IsEnabledMessageCompanion(float f) {
        int iMax = Math.max(1, 0);
        float fPow = (float) Math.pow(10.0d, iMax);
        float f2 = f * fPow;
        int i = (int) f2;
        if (f2 - i >= 0.5f) {
            i++;
        }
        float f3 = i / fPow;
        if (iMax > 0) {
            return String.valueOf(f3);
        }
        return String.valueOf((int) f3);
    }
}
