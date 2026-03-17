package br.com.xpinc.credit.rotativeloan.domain.usecase;

import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonErrorModel;
import br.com.xpinc.credit.rotativeloan.domain.usecase.RotativeLoanDeactivationReasonErrorActionState;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorActionState;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorActionState;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanDeactivationReasonErrorUseCaseKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public static final /* synthetic */ RotativeLoanDeactivationReasonErrorActionState FlutterError(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanDeactivationReasonErrorActionState rotativeLoanDeactivationReasonErrorActionStateColorUtilsCompanion = ColorUtilsCompanion(str);
        int i4 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanDeactivationReasonErrorActionStateColorUtilsCompanion;
    }

    private static final RotativeLoanDeactivationReasonErrorActionState ColorUtilsCompanion(String str) {
        RotativeLoanDeactivationReasonErrorActionState.Error error;
        int i;
        int i2 = 2 % 2;
        RotativeLoanDeactivationReasonErrorModel rotativeLoanDeactivationReasonErrorModel = (RotativeLoanDeactivationReasonErrorModel) new Moshi.Builder().add((JsonAdapter.Factory) new KotlinJsonAdapterFactory()).build().adapter(RotativeLoanDeactivationReasonErrorModel.class).fromJson(str);
        if (rotativeLoanDeactivationReasonErrorModel != null) {
            error = new RotativeLoanDeactivationReasonErrorActionState.OpenContractsError(rotativeLoanDeactivationReasonErrorModel);
            i = IsEnabledMessageCompanion + 11;
            ColorUtilsCompanion = i % 128;
        } else {
            error = new RotativeLoanDeactivationReasonErrorActionState.Error(NetworkErrorType.Generic.INSTANCE);
            i = ColorUtilsCompanion + 85;
            IsEnabledMessageCompanion = i % 128;
        }
        int i3 = i % 2;
        return error;
    }
}
