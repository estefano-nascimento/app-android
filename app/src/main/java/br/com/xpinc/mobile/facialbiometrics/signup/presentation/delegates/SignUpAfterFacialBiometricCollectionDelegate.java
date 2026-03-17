package br.com.xpinc.mobile.facialbiometrics.signup.presentation.delegates;

import androidx.view.LiveData;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import br.com.xpinc.mobile.facialbiometrics.signup.data.models.request.UserActivity;
import com.facetec.sdk.FaceTecFaceScanResultCallback;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004JA\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0010H&¢\u0006\u0004\b\r\u0010\u0011R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/presentation/delegates/SignUpAfterFacialBiometricCollectionDelegate;", "", "", "ColorUtilsCompanion", "()V", "", "p0", "p1", "p2", "p3", "p4", "Lcom/facetec/sdk/FaceTecFaceScanResultCallback;", "p5", "FlutterError", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facetec/sdk/FaceTecFaceScanResultCallback;)V", "Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;", "(Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;Lbr/com/xpinc/mobile/facialbiometrics/configuration/response/FacialBiometricsResult;)V", "Landroidx/lifecycle/LiveData;", "IsEnabledMessage", "()Landroidx/lifecycle/LiveData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SignUpAfterFacialBiometricCollectionDelegate {
    void ColorUtilsCompanion();

    void FlutterError(UserActivity p0, FacialBiometricsResult p1);

    void FlutterError(String p0, String p1, String p2, String p3, String p4, FaceTecFaceScanResultCallback p5);

    LiveData<FacialBiometricsResult> IsEnabledMessage();
}
