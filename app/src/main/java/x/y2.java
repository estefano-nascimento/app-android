package x;

import android.location.Location;
import br.com.xpinc.xmd.common.external.XMDExtractorType;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;
import com.google.android.recaptcha.RecaptchaDefinitions;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class y2 extends LocationCallback {
    public final /* synthetic */ z2 IsEnabledMessage;

    @Override // com.google.android.gms.location.LocationCallback
    public final void onLocationResult(LocationResult locationResult) {
        Object next;
        int i;
        Intrinsics.checkNotNullParameter(locationResult, "");
        boolean zMessages_gKt = y0.Messages_gKt(this.IsEnabledMessage.ColorUtilsCompanion);
        boolean z = zMessages_gKt || y0.WakelockPlusApi(this.IsEnabledMessage.ColorUtilsCompanion);
        List<Location> locations = locationResult.getLocations();
        Intrinsics.checkNotNullExpressionValue(locations, "");
        if (locations.isEmpty()) {
            return;
        }
        Iterator<T> it = locations.iterator();
        Object next2 = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long time = ((Location) next).getTime();
                do {
                    Object next3 = it.next();
                    long time2 = ((Location) next3).getTime();
                    if (time < time2) {
                        next = next3;
                        time = time2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Location location = (Location) next;
        Iterator<T> it2 = locations.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                float accuracy = ((Location) next2).getAccuracy();
                do {
                    Object next4 = it2.next();
                    float accuracy2 = ((Location) next4).getAccuracy();
                    if (Float.compare(accuracy, accuracy2) > 0) {
                        next2 = next4;
                        accuracy = accuracy2;
                    }
                } while (it2.hasNext());
            }
        }
        Location location2 = (Location) next2;
        if (location == null || location2 == null || Math.abs(location.getTime() - location2.getTime()) > RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT) {
            i = 1;
        } else {
            i = 2;
            location = location2;
        }
        if (location != null) {
            t3 t3Var = new t3();
            z2 z2Var = this.IsEnabledMessage;
            t3Var.ColorUtilsCompanion.put(w2.IsEnabledMessageCompanion[0].getName(), x2.ColorUtilsCompanion(location));
            t3Var.ToggleMessage.put(w2.IsEnabledMessageCompanion[1].getName(), x2.IsEnabledMessage(location));
            t3Var.ToggleMessageCompanion.put(w2.IsEnabledMessageCompanion[2].getName(), x2.IsEnabledMessageCompanion(location));
            t3Var.WakelockPlusApi.put(w2.IsEnabledMessageCompanion[3].getName(), x2.ToggleMessageCompanion(location));
            t3Var.Messages_gKt.put(w2.IsEnabledMessageCompanion[4].getName(), x2.FlutterError(location));
            t3Var.WakelockPlusApiCompanion.put(w2.IsEnabledMessageCompanion[5].getName(), x2.WakelockPlusApi(location));
            t3Var.WakelockPlusApiCompanioncodec2.put(w2.IsEnabledMessageCompanion[6].getName(), x2.Messages_gKt(location));
            t3Var.WakelockPlusApiCompanionExternalSyntheticLambda0.put(w2.IsEnabledMessageCompanion[7].getName(), x2.WakelockPlusApiCompanion(location));
            t3Var.WakelockPlusApiCodec.put(w2.IsEnabledMessageCompanion[8].getName(), u0.IsEnabledMessage(z ? 5 : 4));
            t3Var.WakelockPlusApiCompanionExternalSyntheticLambda1.put(w2.IsEnabledMessageCompanion[9].getName(), String.valueOf(u.FlutterError(z)));
            t3Var.ArtificialStackFrames.put(w2.IsEnabledMessageCompanion[10].getName(), x2.IsEnabledMessageCompanion(z2Var.ColorUtilsCompanion));
            t3Var._CREATION.put(w2.IsEnabledMessageCompanion[11].getName(), x2.ToggleMessage(location));
            t3Var.ICustomTabsCallback.put(w2.IsEnabledMessageCompanion[12].getName(), String.valueOf(u.FlutterError(zMessages_gKt)));
            t3Var.IsEnabledMessage.put(t3.ColorUtils[0].getName(), Character.valueOf(s3.IsEnabledMessageCompanion(i)));
            t3Var._BOUNDARY.put(w2.IsEnabledMessageCompanion[13].getName(), x2.ColorUtils(location));
            LinkedHashMap linkedHashMapIsEnabledMessage = x2.IsEnabledMessage(y0.ColorUtilsCompanion(z2Var.ColorUtilsCompanion));
            Intrinsics.checkNotNullParameter(linkedHashMapIsEnabledMessage, "");
            t3Var.FlutterError.put(t3.ColorUtils[1].getName(), linkedHashMapIsEnabledMessage);
            this.IsEnabledMessage.IsEnabledMessage.IsEnabledMessageCompanion(t3Var);
            this.IsEnabledMessage.IsEnabledMessageCompanion.FlutterError(XMDExtractorType.PRECISE_LOCATION.IsEnabledMessage(), t3Var);
        }
    }

    public y2(z2 z2Var) {
        this.IsEnabledMessage = z2Var;
    }
}
