package androidx.compose.ui.platform;

import android.os.Parcel;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/platform/EncodeHelper;", "", "<init>", "()V", "Landroidx/compose/ui/unit/TextUnit;", "p0", "", "IsEnabledMessageCompanion", "(J)V", "Landroid/os/Parcel;", "ColorUtilsCompanion", "Landroid/os/Parcel;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class EncodeHelper {
    Parcel ColorUtilsCompanion = Parcel.obtain();

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(long r5) {
        /*
            r4 = this;
            long r0 = androidx.compose.ui.unit.TextUnit.ColorUtilsCompanion(r5)
            androidx.compose.ui.unit.TextUnitType$Companion r2 = androidx.compose.ui.unit.TextUnitType.INSTANCE
            long r2 = androidx.compose.ui.unit.TextUnitType.Companion.FlutterError()
            boolean r2 = androidx.compose.ui.unit.TextUnitType.IsEnabledMessage(r0, r2)
            if (r2 != 0) goto L2c
            androidx.compose.ui.unit.TextUnitType$Companion r2 = androidx.compose.ui.unit.TextUnitType.INSTANCE
            long r2 = androidx.compose.ui.unit.TextUnitType.Companion.IsEnabledMessage()
            boolean r2 = androidx.compose.ui.unit.TextUnitType.IsEnabledMessage(r0, r2)
            if (r2 == 0) goto L1e
            r0 = 1
            goto L2d
        L1e:
            androidx.compose.ui.unit.TextUnitType$Companion r2 = androidx.compose.ui.unit.TextUnitType.INSTANCE
            long r2 = androidx.compose.ui.unit.TextUnitType.Companion.ColorUtilsCompanion()
            boolean r0 = androidx.compose.ui.unit.TextUnitType.IsEnabledMessage(r0, r2)
            if (r0 == 0) goto L2c
            r0 = 2
            goto L2d
        L2c:
            r0 = 0
        L2d:
            android.os.Parcel r1 = r4.ColorUtilsCompanion
            r1.writeByte(r0)
            long r0 = androidx.compose.ui.unit.TextUnit.ColorUtilsCompanion(r5)
            androidx.compose.ui.unit.TextUnitType$Companion r2 = androidx.compose.ui.unit.TextUnitType.INSTANCE
            long r2 = androidx.compose.ui.unit.TextUnitType.Companion.FlutterError()
            boolean r0 = androidx.compose.ui.unit.TextUnitType.IsEnabledMessage(r0, r2)
            if (r0 != 0) goto L4b
            float r5 = androidx.compose.ui.unit.TextUnit.IsEnabledMessage(r5)
            android.os.Parcel r6 = r4.ColorUtilsCompanion
            r6.writeFloat(r5)
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.EncodeHelper.IsEnabledMessageCompanion(long):void");
    }
}
