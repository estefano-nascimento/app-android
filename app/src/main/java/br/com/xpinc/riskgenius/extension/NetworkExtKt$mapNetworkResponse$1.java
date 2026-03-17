package br.com.xpinc.riskgenius.extension;

import br.com.xpinc.riskgenius.library.retrofit.StatusCodeHandlerKt;
import br.com.xpinc.riskgenius.resource.exception.RiskGeniusNotAuthorizedRequestException;
import br.com.xpinc.riskgenius.resource.exception.SimulateException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: Add missing generic type declarations: [R, U] */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class NetworkExtKt$mapNetworkResponse$1<R, U> implements Function1<Response<R>, U> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    final /* synthetic */ Function1<R, U> ColorUtils;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Object invoke(Object obj) throws SimulateException, RiskGeniusNotAuthorizedRequestException {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessage = i2 % 128;
        Response<R> response = (Response) obj;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(response);
        }
        IsEnabledMessageCompanion(response);
        throw null;
    }

    private U IsEnabledMessageCompanion(Response<R> response) throws SimulateException, RiskGeniusNotAuthorizedRequestException {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(response, "");
            int iCode = response.rawResponse.code();
            R r = response.body;
            StatusCodeHandlerKt.ColorUtilsCompanion(iCode);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(response, "");
        int iCode2 = response.rawResponse.code();
        R r2 = response.body;
        if (StatusCodeHandlerKt.ColorUtilsCompanion(iCode2) && r2 != null) {
            return this.ColorUtils.invoke(r2);
        }
        if (!StatusCodeHandlerKt.IsEnabledMessage(iCode2)) {
            throw new SimulateException(iCode2);
        }
        RiskGeniusNotAuthorizedRequestException riskGeniusNotAuthorizedRequestException = new RiskGeniusNotAuthorizedRequestException();
        int i3 = FlutterError + 87;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        throw riskGeniusNotAuthorizedRequestException;
    }
}
