package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ:\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, d2 = {"Landroidx/compose/material/FloatingActionButtonDefaults;", "", "()V", "elevation", "Landroidx/compose/material/FloatingActionButtonElevation;", "defaultElevation", "Landroidx/compose/ui/unit/Dp;", "pressedElevation", "elevation-ixp7dh8", "(FFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/FloatingActionButtonElevation;", "hoveredElevation", "focusedElevation", "elevation-xZ9-QkE", "(FFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/FloatingActionButtonElevation;", "material_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FloatingActionButtonDefaults {
    public static final int ColorUtilsCompanion = 0;
    public static final FloatingActionButtonDefaults FlutterError = new FloatingActionButtonDefaults();

    private FloatingActionButtonDefaults() {
    }

    public static FloatingActionButtonElevation IsEnabledMessage(float f, float f2, float f3, float f4, Composer composer, int i) {
        composer.IsEnabledMessage(380403812);
        if ((i & 1) != 0) {
            f = Dp.FlutterError(6.0f);
        }
        float f5 = f;
        if ((i & 2) != 0) {
            f2 = Dp.FlutterError(12.0f);
        }
        float f6 = f2;
        if ((i & 4) != 0) {
            f3 = Dp.FlutterError(8.0f);
        }
        float f7 = f3;
        if ((i & 8) != 0) {
            f4 = Dp.FlutterError(8.0f);
        }
        float f8 = f4;
        Object[] objArr = {Dp.IsEnabledMessageCompanion(f5), Dp.IsEnabledMessageCompanion(f6), Dp.IsEnabledMessageCompanion(f7), Dp.IsEnabledMessageCompanion(f8)};
        composer.IsEnabledMessage(-568225417);
        boolean zIsEnabledMessageCompanion = false;
        for (int i2 = 0; i2 < 4; i2++) {
            zIsEnabledMessageCompanion |= composer.IsEnabledMessageCompanion(objArr[i2]);
        }
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = new DefaultFloatingActionButtonElevation(f5, f6, f7, f8, null);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        composer.Messages_gKt();
        return (DefaultFloatingActionButtonElevation) objICustomTabsCallback_Parcel;
    }
}
