package br.com.xpinc.antifraud.controller;

import br.com.xpinc.antifraud.AntifraudResult;
import br.com.xpinc.antifraud.CanEnrollMfaResult;
import br.com.xpinc.antifraud.MFAEnrollmentResult;
import br.com.xpinc.antifraud.controller.model.AntifraudAnalysisInputData;
import br.com.xpinc.antifraud.controller.model.AntifraudCanEnrollMfaInputData;
import br.com.xpinc.antifraud.controller.model.AntifraudMFAEnrollmentInputData;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\u0006\u0010\u0003\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\u0006\u0010\u0003\u001a\u00020\fH&¢\u0006\u0004\b\n\u0010\u000e"}, d2 = {"Lbr/com/xpinc/antifraud/controller/AntifraudController;", "", "Lbr/com/xpinc/antifraud/controller/model/AntifraudAnalysisInputData;", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/AntifraudResult;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/antifraud/controller/model/AntifraudAnalysisInputData;)Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/controller/model/AntifraudMFAEnrollmentInputData;", "Lbr/com/xpinc/antifraud/MFAEnrollmentResult;", "FlutterError", "(Lbr/com/xpinc/antifraud/controller/model/AntifraudMFAEnrollmentInputData;)Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/controller/model/AntifraudCanEnrollMfaInputData;", "Lbr/com/xpinc/antifraud/CanEnrollMfaResult;", "(Lbr/com/xpinc/antifraud/controller/model/AntifraudCanEnrollMfaInputData;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AntifraudController {
    Single<CanEnrollMfaResult> FlutterError(AntifraudCanEnrollMfaInputData p0);

    Single<MFAEnrollmentResult> FlutterError(AntifraudMFAEnrollmentInputData p0);

    Single<AntifraudResult> IsEnabledMessageCompanion(AntifraudAnalysisInputData p0);
}
