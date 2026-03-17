package androidx.compose.material;

import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/BottomNavigationDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "()F", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BottomNavigationDefaults {
    public static final BottomNavigationDefaults INSTANCE = new BottomNavigationDefaults();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final float IsEnabledMessage = Dp.FlutterError(8.0f);

    private BottomNavigationDefaults() {
    }

    public static float ColorUtilsCompanion() {
        return IsEnabledMessage;
    }
}
