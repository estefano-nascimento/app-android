package br.com.oiti.certiface.data.source;

import android.os.Handler;
import br.com.oiti.certiface.UserData;
import br.com.oiti.certiface.data.model.challenge.ChallengeResponse;
import br.com.oiti.certiface.data.source.remote.FaceCaptchaDataSource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ<\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00062\u0017\u0010\u0005\u001a\u0013\u0012\t\u0012\u00070\u000b¢\u0006\u0002\b\f\u0012\u0004\u0012\u00020\r0\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\r0\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017"}, d2 = {"Lbr/com/oiti/certiface/data/source/FaceCaptchaRepository;", "", "Landroid/os/Handler;", "p0", "", "p1", "Lbr/com/oiti/certiface/UserData;", "p2", "<init>", "(Landroid/os/Handler;Ljava/lang/String;Lbr/com/oiti/certiface/UserData;)V", "Lkotlin/Function1;", "Lbr/com/oiti/certiface/data/model/challenge/ChallengeResponse;", "Lkotlin/ParameterName;", "", "Lkotlin/Function0;", "FlutterError", "(Lbr/com/oiti/certiface/UserData;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "ColorUtilsCompanion", "Landroid/os/Handler;", "IsEnabledMessageCompanion", "Lbr/com/oiti/certiface/data/source/remote/FaceCaptchaDataSource;", "Lbr/com/oiti/certiface/data/source/remote/FaceCaptchaDataSource;", "ColorUtils", "Ljava/lang/String;"}, k = 1, mv = {1, 4, 2})
public final class FaceCaptchaRepository {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public Handler IsEnabledMessageCompanion;
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public FaceCaptchaDataSource ColorUtils;

    public FaceCaptchaRepository(Handler handler, String str, UserData userData) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(userData, "");
        this.IsEnabledMessageCompanion = handler;
        this.FlutterError = str;
        this.ColorUtils = new FaceCaptchaDataSource(str, userData.IsEnabledMessage);
    }

    public static final /* synthetic */ void FlutterError(FaceCaptchaRepository faceCaptchaRepository, Function0 function0) {
        Handler handler = faceCaptchaRepository.IsEnabledMessageCompanion;
        if (handler != null) {
            handler.post(new FaceCaptchaRepository$post$1(function0));
        }
    }

    public final void FlutterError(UserData p0, Function1<? super ChallengeResponse, Unit> p1, Function0<Unit> p2) {
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        FaceCaptchaRepository$challenge$1 faceCaptchaRepository$challenge$1 = new FaceCaptchaRepository$challenge$1(this, p0, p1, p2);
        Handler handler = this.IsEnabledMessageCompanion;
        if (handler != null) {
            handler.post(new FaceCaptchaRepository$post$1(faceCaptchaRepository$challenge$1));
        }
    }
}
