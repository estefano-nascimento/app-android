package br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.models.mapper;

import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.data.models.response.InitializeDataResponse;
import br.com.xpinc.mobile.facialbiometrics.recognitionrouter.domain.models.InitializeDetailsVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/InitializeDataResponse;", "Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/InitializeDetailsVO;", "FlutterError", "(Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/data/models/response/InitializeDataResponse;)Lbr/com/xpinc/mobile/facialbiometrics/recognitionrouter/domain/models/InitializeDetailsVO;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class InitializeDetailsResponseMapperKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final InitializeDetailsVO FlutterError(InitializeDataResponse initializeDataResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(initializeDataResponse, "");
        InitializeDetailsVO initializeDetailsVO = new InitializeDetailsVO(initializeDataResponse.getDeviceKeyIdentifier(), initializeDataResponse.getPublicEncryptionKey(), initializeDataResponse.getLicense(), initializeDataResponse.getSessionToken());
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return initializeDetailsVO;
    }
}
