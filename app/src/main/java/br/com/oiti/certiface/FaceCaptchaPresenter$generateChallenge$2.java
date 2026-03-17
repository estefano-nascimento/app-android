package br.com.oiti.certiface;

import android.content.Context;
import android.media.AudioManager;
import br.com.oiti.certiface.FaceCaptchaContract;
import com.appsamurai.storyly.exoplayer2.common.util.MimeTypes;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "FlutterError", "()V"}, k = 3, mv = {1, 4, 2})
public final class FaceCaptchaPresenter$generateChallenge$2 extends Lambda implements Function0<Unit> {
    public static int ColorUtils;
    public static int FlutterError;
    final /* synthetic */ FaceCaptchaPresenter ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        FlutterError();
        return Unit.INSTANCE;
    }

    public final void FlutterError() {
        FaceCaptchaContract.View view = this.ColorUtilsCompanion.WakelockPlusApi;
        if (view != null) {
            view.ColorUtils(Integer.valueOf(R.string.ToggleMessageCompanion));
        }
    }

    public static int ColorUtilsCompanion() {
        int i = FlutterError;
        int i2 = i % 6887239;
        FlutterError = i + 1;
        if (i2 != 0) {
            return ColorUtils;
        }
        int mode = ((AudioManager) ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getMode();
        ColorUtils = mode;
        return mode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FaceCaptchaPresenter$generateChallenge$2(FaceCaptchaPresenter faceCaptchaPresenter) {
        super(0);
        this.ColorUtilsCompanion = faceCaptchaPresenter;
    }
}
