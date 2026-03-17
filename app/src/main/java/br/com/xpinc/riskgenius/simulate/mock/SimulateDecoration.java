package br.com.xpinc.riskgenius.simulate.mock;

import br.com.xpinc.riskgenius.resource.exception.SimulateException;
import br.com.xpinc.riskgenius.simulate.ISimulateRepository;
import br.com.xpinc.riskgenius.simulate.model.RequestSimulateVO;
import br.com.xpinc.riskgenius.simulate.model.SimulateResultVO;
import io.reactivex.Single;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/mock/SimulateDecoration;", "Lbr/com/xpinc/riskgenius/simulate/ISimulateRepository;", "<init>", "()V", "Lbr/com/xpinc/riskgenius/simulate/model/RequestSimulateVO;", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/riskgenius/simulate/model/SimulateResultVO;", "IsEnabledMessage", "(Lbr/com/xpinc/riskgenius/simulate/model/RequestSimulateVO;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimulateDecoration implements ISimulateRepository {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Override // br.com.xpinc.riskgenius.simulate.ISimulateRepository
    public final Single<SimulateResultVO> IsEnabledMessage(final RequestSimulateVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<SimulateResultVO> singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.riskgenius.simulate.mock.SimulateDecoration$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() throws SimulateException {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 43;
                ColorUtils = i3 % 128;
                Object obj = null;
                if (i3 % 2 != 0) {
                    SimulateDecoration.FlutterError(p0);
                    obj.hashCode();
                    throw null;
                }
                SimulateResultVO simulateResultVOFlutterError = SimulateDecoration.FlutterError(p0);
                int i4 = IsEnabledMessageCompanion + 39;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return simulateResultVOFlutterError;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "");
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return singleFromCallable;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.riskgenius.simulate.model.SimulateResultVO IsEnabledMessageCompanion(br.com.xpinc.riskgenius.simulate.model.RequestSimulateVO r6) throws br.com.xpinc.riskgenius.resource.exception.SimulateException {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.simulate.mock.SimulateDecoration.IsEnabledMessageCompanion(br.com.xpinc.riskgenius.simulate.model.RequestSimulateVO):br.com.xpinc.riskgenius.simulate.model.SimulateResultVO");
    }

    public static /* synthetic */ SimulateResultVO FlutterError(RequestSimulateVO requestSimulateVO) throws SimulateException {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SimulateResultVO simulateResultVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(requestSimulateVO);
        int i4 = FlutterError + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return simulateResultVOIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
