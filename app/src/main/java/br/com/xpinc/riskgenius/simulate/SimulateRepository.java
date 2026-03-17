package br.com.xpinc.riskgenius.simulate;

import br.com.xpinc.riskgenius.library.retrofit.StatusCodeHandlerKt;
import br.com.xpinc.riskgenius.resource.exception.RiskGeniusNotAuthorizedRequestException;
import br.com.xpinc.riskgenius.resource.exception.SimulateException;
import br.com.xpinc.riskgenius.simulate.model.RequestSimulateVO;
import br.com.xpinc.riskgenius.simulate.model.SimulateResultVO;
import br.com.xpinc.riskgenius.simulate.service.SimulateApi;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/SimulateRepository;", "Lbr/com/xpinc/riskgenius/simulate/ISimulateRepository;", "Lbr/com/xpinc/riskgenius/simulate/service/SimulateApi;", "p0", "<init>", "(Lbr/com/xpinc/riskgenius/simulate/service/SimulateApi;)V", "Lbr/com/xpinc/riskgenius/simulate/model/RequestSimulateVO;", "Lio/reactivex/Single;", "Lbr/com/xpinc/riskgenius/simulate/model/SimulateResultVO;", "IsEnabledMessage", "(Lbr/com/xpinc/riskgenius/simulate/model/RequestSimulateVO;)Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/riskgenius/simulate/service/SimulateApi;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimulateRepository implements ISimulateRepository {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SimulateApi IsEnabledMessage;

    public SimulateRepository(SimulateApi simulateApi) {
        Intrinsics.checkNotNullParameter(simulateApi, "");
        this.IsEnabledMessage = simulateApi;
    }

    @Override // br.com.xpinc.riskgenius.simulate.ISimulateRepository
    public final Single<SimulateResultVO> IsEnabledMessage(RequestSimulateVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<SimulateResultVO>> singleColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(p0);
        final Function1<Response<SimulateResultVO>, SimulateResultVO> function1 = new Function1<Response<SimulateResultVO>, SimulateResultVO>() { // from class: br.com.xpinc.riskgenius.simulate.SimulateRepository$simulate$$inlined$mapNetworkResponse$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            /* JADX WARN: Type inference failed for: r4v2, types: [br.com.xpinc.riskgenius.simulate.model.SimulateResultVO, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ SimulateResultVO invoke(Response<SimulateResultVO> response) throws SimulateException, RiskGeniusNotAuthorizedRequestException {
                int i2 = 2 % 2;
                int i3 = FlutterError + 117;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ?? IsEnabledMessageCompanion2 = IsEnabledMessageCompanion(response);
                int i5 = IsEnabledMessageCompanion + 49;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return IsEnabledMessageCompanion2;
            }

            private static SimulateResultVO IsEnabledMessageCompanion(Response<SimulateResultVO> response) throws SimulateException, RiskGeniusNotAuthorizedRequestException {
                int i2 = 2 % 2;
                int i3 = FlutterError + 37;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(response, "");
                int iCode = response.rawResponse.code();
                SimulateResultVO simulateResultVO = response.body;
                if (!(!StatusCodeHandlerKt.ColorUtilsCompanion(iCode)) && simulateResultVO != null) {
                    SimulateResultVO simulateResultVO2 = simulateResultVO;
                    int i5 = IsEnabledMessageCompanion + 15;
                    FlutterError = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 48 / 0;
                    }
                    return simulateResultVO2;
                }
                if (StatusCodeHandlerKt.IsEnabledMessage(iCode)) {
                    throw new RiskGeniusNotAuthorizedRequestException();
                }
                SimulateException simulateException = new SimulateException(iCode);
                int i7 = IsEnabledMessageCompanion + 69;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                throw simulateException;
            }
        };
        Single map = singleColorUtilsCompanion.map(new Function(function1) { // from class: br.com.xpinc.riskgenius.simulate.SimulateRepository$inlined$sam$i$io_reactivex_functions_Function$0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;
            private final /* synthetic */ Function1 FlutterError;

            @Override // io.reactivex.functions.Function
            public final /* synthetic */ Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 95;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Object objInvoke = this.FlutterError.invoke(obj);
                int i5 = ColorUtilsCompanion + 53;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return objInvoke;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }

            {
                Intrinsics.checkNotNullParameter(function1, "");
                this.FlutterError = function1;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
