package androidx.compose.ui.platform;

import android.os.Parcel;
import android.util.Base64;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0007\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/platform/DecodeHelper;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "Landroidx/compose/ui/unit/TextUnit;", "ColorUtilsCompanion", "()J", "Landroid/os/Parcel;", "ColorUtils", "Landroid/os/Parcel;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DecodeHelper {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final Parcel ColorUtilsCompanion;

    public DecodeHelper(String str) {
        Parcel parcelObtain = Parcel.obtain();
        this.ColorUtilsCompanion = parcelObtain;
        byte[] bArrDecode = Base64.decode(str, 0);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
    }

    public final long ColorUtilsCompanion() {
        long jFlutterError;
        byte b = this.ColorUtilsCompanion.readByte();
        if (b == 1) {
            TextUnitType.Companion companion = TextUnitType.INSTANCE;
            jFlutterError = TextUnitType.Companion.IsEnabledMessage();
        } else if (b == 2) {
            TextUnitType.Companion companion2 = TextUnitType.INSTANCE;
            jFlutterError = TextUnitType.Companion.ColorUtilsCompanion();
        } else {
            TextUnitType.Companion companion3 = TextUnitType.INSTANCE;
            jFlutterError = TextUnitType.Companion.FlutterError();
        }
        TextUnitType.Companion companion4 = TextUnitType.INSTANCE;
        if (TextUnitType.IsEnabledMessage(jFlutterError, TextUnitType.Companion.FlutterError())) {
            TextUnit.Companion companion5 = TextUnit.INSTANCE;
            return TextUnit.Companion.FlutterError();
        }
        return TextUnitKt.IsEnabledMessage(this.ColorUtilsCompanion.readFloat(), jFlutterError);
    }
}
