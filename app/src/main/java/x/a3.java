package x;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a3 implements g2 {
    public final Context ColorUtilsCompanion;

    @Override // x.g2
    public final h2 FlutterError(j0 j0Var) {
        String strValueOf;
        String strValueOf2;
        Intrinsics.checkNotNullParameter(j0Var, "");
        b3 b3Var = new b3();
        try {
            Result.Companion companion = Result.INSTANCE;
            Context context = this.ColorUtilsCompanion;
            Intrinsics.checkNotNullParameter(context, "");
            Object systemService = context.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            Intrinsics.checkNotNull(systemService, "");
            strValueOf = String.valueOf(((AudioManager) systemService).getMode());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
            if (Result.m1878isFailureimpl(objM1872constructorimpl)) {
                objM1872constructorimpl = "_EC_";
            }
            strValueOf = (String) objM1872constructorimpl;
        }
        b3Var.ColorUtilsCompanion.put(b3.FlutterError[0].getName(), strValueOf);
        try {
            Result.Companion companion3 = Result.INSTANCE;
            Context context2 = this.ColorUtilsCompanion;
            Intrinsics.checkNotNullParameter(context2, "");
            Object systemService2 = context2.getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            Intrinsics.checkNotNull(systemService2, "");
            AudioManager audioManager = (AudioManager) systemService2;
            if (Build.VERSION.SDK_INT >= 31) {
                AudioDeviceInfo communicationDevice = audioManager.getCommunicationDevice();
                strValueOf2 = String.valueOf(communicationDevice != null ? Integer.valueOf(communicationDevice.getType()) : null);
            } else {
                strValueOf2 = audioManager.isSpeakerphoneOn() ? "2" : audioManager.isBluetoothScoOn() ? "7" : "1";
            }
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Object objM1872constructorimpl2 = Result.m1872constructorimpl(ResultKt.createFailure(th2));
            strValueOf2 = (String) (Result.m1878isFailureimpl(objM1872constructorimpl2) ? "_EC_" : objM1872constructorimpl2);
        }
        b3Var.IsEnabledMessage.put(b3.FlutterError[1].getName(), strValueOf2);
        return b3Var;
    }

    public a3(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = context;
    }
}
