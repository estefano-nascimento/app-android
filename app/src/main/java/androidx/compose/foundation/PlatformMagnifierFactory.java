package androidx.compose.foundation;

import android.os.Build;
import android.view.View;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015JR\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH&ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00048'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0013ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/PlatformMagnifierFactory;", "", "Landroid/view/View;", "p0", "", "p1", "Landroidx/compose/ui/unit/DpSize;", "p2", "Landroidx/compose/ui/unit/Dp;", "p3", "p4", "p5", "Landroidx/compose/ui/unit/Density;", "p6", "", "p7", "Landroidx/compose/foundation/PlatformMagnifier;", "ColorUtilsCompanion", "(Landroid/view/View;ZJFFZLandroidx/compose/ui/unit/Density;F)Landroidx/compose/foundation/PlatformMagnifier;", "()Z", "FlutterError", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface PlatformMagnifierFactory {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.IsEnabledMessageCompanion;

    PlatformMagnifier ColorUtilsCompanion(View p0, boolean p1, long p2, float p3, float p4, boolean p5, Density p6, float p7);

    boolean ColorUtilsCompanion();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/foundation/PlatformMagnifierFactory$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/PlatformMagnifierFactory;", "FlutterError", "()Landroidx/compose/foundation/PlatformMagnifierFactory;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion IsEnabledMessageCompanion = new Companion();

        private Companion() {
        }

        public static PlatformMagnifierFactory FlutterError() {
            if (!Magnifier_androidKt.IsEnabledMessageCompanion()) {
                throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
            }
            if (Build.VERSION.SDK_INT == 28) {
                return PlatformMagnifierFactoryApi28Impl.INSTANCE;
            }
            return PlatformMagnifierFactoryApi29Impl.INSTANCE;
        }
    }
}
