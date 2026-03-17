package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J*\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/TransformScope;", "", "", "p0", "Landroidx/compose/ui/geometry/Offset;", "p1", "p2", "", "FlutterError", "(FJF)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface TransformScope {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    void FlutterError(float p0, long p1, float p2);

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.TransformScope$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ void ColorUtilsCompanion(TransformScope transformScope, float f, long j, float f2, int i) {
            if ((i & 1) != 0) {
                f = 1.0f;
            }
            if ((i & 2) != 0) {
                Offset.Companion companion = Offset.ColorUtilsCompanion;
                j = Offset.Companion.IsEnabledMessageCompanion();
            }
            if ((i & 4) != 0) {
                f2 = 0.0f;
            }
            transformScope.FlutterError(f, j, f2);
        }
    }
}
