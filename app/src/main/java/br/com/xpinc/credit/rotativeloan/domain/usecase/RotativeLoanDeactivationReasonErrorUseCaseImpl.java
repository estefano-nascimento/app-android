package br.com.xpinc.credit.rotativeloan.domain.usecase;

import br.com.xpinc.credit.network.ext.ThrowableExtKt;
import br.com.xpinc.credit.rotativeloan.domain.usecase.RotativeLoanDeactivationReasonErrorActionState;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorUseCaseImpl;", "Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorUseCase;", "<init>", "()V", "", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorActionState;", "ColorUtilsCompanion", "(Ljava/lang/Throwable;)Lbr/com/xpinc/credit/rotativeloan/domain/usecase/RotativeLoanDeactivationReasonErrorActionState;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanDeactivationReasonErrorUseCaseImpl implements RotativeLoanDeactivationReasonErrorUseCase {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    @Inject
    public RotativeLoanDeactivationReasonErrorUseCaseImpl() {
    }

    @Override // br.com.xpinc.credit.rotativeloan.domain.usecase.RotativeLoanDeactivationReasonErrorUseCase
    public final RotativeLoanDeactivationReasonErrorActionState ColorUtilsCompanion(Throwable p0) throws Throwable {
        ResponseBody responseBody;
        ResponseBody responseBody2;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            if (p0 instanceof HttpException) {
                Response<?> response = ((HttpException) p0).FlutterError;
                if (response != null && (responseBody2 = response.errorBody) != null) {
                    String strString = responseBody2.string();
                    if (strString == null) {
                        int i4 = ColorUtilsCompanion + 125;
                        IsEnabledMessage = i4 % 128;
                        if (i4 % 2 == 0) {
                            int i5 = 16 / 0;
                        }
                    } else {
                        str = strString;
                    }
                }
                return RotativeLoanDeactivationReasonErrorUseCaseKt.FlutterError(str);
            }
            if (!(p0 instanceof com.jakewharton.retrofit2.adapter.rxjava2.HttpException)) {
                throw p0;
            }
            int i6 = ColorUtilsCompanion + 37;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            Response<?> response2 = ((com.jakewharton.retrofit2.adapter.rxjava2.HttpException) p0).ColorUtilsCompanion;
            if (response2 != null && (responseBody = response2.errorBody) != null) {
                int i8 = ColorUtilsCompanion + 3;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                String strString2 = responseBody.string();
                if (strString2 == null) {
                    int i10 = IsEnabledMessage + 31;
                    ColorUtilsCompanion = i10 % 128;
                    int i11 = i10 % 2;
                } else {
                    str = strString2;
                }
            }
            return RotativeLoanDeactivationReasonErrorUseCaseKt.FlutterError(str);
        } catch (Exception e) {
            return new RotativeLoanDeactivationReasonErrorActionState.Error(ThrowableExtKt.ColorUtils(ThrowableExtKt.FlutterError(e)));
        }
    }
}
