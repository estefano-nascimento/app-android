package br.com.xpinc.antifraud.domain;

import br.com.xpinc.antifraud.data.models.SSEData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class GetMfaEnrollmentStatusUseCase$startAnalysisProcess$sseData$1 extends FunctionReferenceImpl implements Function1<SSEData, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public final void ColorUtilsCompanion(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(sSEData, "");
            GetMfaEnrollmentStatusUseCase.IsEnabledMessageCompanion((GetMfaEnrollmentStatusUseCase) this.receiver, sSEData);
            throw null;
        }
        Intrinsics.checkNotNullParameter(sSEData, "");
        GetMfaEnrollmentStatusUseCase.IsEnabledMessageCompanion((GetMfaEnrollmentStatusUseCase) this.receiver, sSEData);
        int i3 = IsEnabledMessage + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(SSEData sSEData) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(sSEData);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 5;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 83 / 0;
        }
        return unit;
    }

    GetMfaEnrollmentStatusUseCase$startAnalysisProcess$sseData$1(Object obj) {
        super(1, obj, GetMfaEnrollmentStatusUseCase.class, "logResponse", "logResponse(Lbr/com/xpinc/antifraud/data/models/SSEData;)V", 0);
    }
}
