package br.com.xpinc.antifraud.controller.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/antifraud/controller/model/AntifraudCanEnrollMfaInputData;", "Lbr/com/xpinc/antifraud/controller/model/GetMfaEnrollmentStatusInputData;", "IsEnabledMessage", "(Lbr/com/xpinc/antifraud/controller/model/AntifraudCanEnrollMfaInputData;)Lbr/com/xpinc/antifraud/controller/model/GetMfaEnrollmentStatusInputData;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AntifraudCanEnrollMfaInputDataKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public static final GetMfaEnrollmentStatusInputData IsEnabledMessage(AntifraudCanEnrollMfaInputData antifraudCanEnrollMfaInputData) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(antifraudCanEnrollMfaInputData, "");
        GetMfaEnrollmentStatusInputData getMfaEnrollmentStatusInputData = new GetMfaEnrollmentStatusInputData(antifraudCanEnrollMfaInputData.getMfaProductId(), antifraudCanEnrollMfaInputData.getFingerprintSessionId());
        int i2 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return getMfaEnrollmentStatusInputData;
    }
}
