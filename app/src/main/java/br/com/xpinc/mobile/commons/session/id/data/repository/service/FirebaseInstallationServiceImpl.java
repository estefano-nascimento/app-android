package br.com.xpinc.mobile.commons.session.id.data.repository.service;

import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.FirebaseInstallations;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/id/data/repository/service/FirebaseInstallationServiceImpl;", "Lbr/com/xpinc/mobile/commons/session/id/data/repository/service/FirebaseInstallationService;", "Lcom/google/firebase/installations/FirebaseInstallations;", "p0", "<init>", "(Lcom/google/firebase/installations/FirebaseInstallations;)V", "", "ColorUtils", "()Z", "", "FlutterError", "()Ljava/lang/String;", "IsEnabledMessage", "IsEnabledMessageCompanion", "Lcom/google/firebase/installations/FirebaseInstallations;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FirebaseInstallationServiceImpl implements FirebaseInstallationService {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FirebaseInstallations IsEnabledMessage;

    @Inject
    public FirebaseInstallationServiceImpl(FirebaseInstallations firebaseInstallations) {
        Intrinsics.checkNotNullParameter(firebaseInstallations, "");
        this.IsEnabledMessage = firebaseInstallations;
    }

    @Override // br.com.xpinc.mobile.commons.session.id.data.repository.service.FirebaseInstallationService
    public final boolean ColorUtils() {
        boolean z;
        int i = 2 % 2;
        if (this.IsEnabledMessage.getId().isComplete() && this.IsEnabledMessage.getId().isSuccessful()) {
            int i2 = FlutterError + 63;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        } else {
            z = false;
        }
        int i4 = FlutterError + 121;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 97 / 0;
        }
        return z;
    }

    @Override // br.com.xpinc.mobile.commons.session.id.data.repository.service.FirebaseInstallationService
    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String result = this.IsEnabledMessage.getId().getResult();
        Intrinsics.checkNotNullExpressionValue(result, "");
        String str = result;
        int i4 = FlutterError + 25;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.session.id.data.repository.service.FirebaseInstallationService
    public final String IsEnabledMessage() throws ExecutionException, InterruptedException, TimeoutException {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objAwait = Tasks.await(this.IsEnabledMessage.getId(), 100L, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(objAwait, "");
        String str = (String) objAwait;
        int i4 = ColorUtilsCompanion + 71;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 72 / 0;
        }
        return str;
    }
}
