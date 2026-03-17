package br.com.xpinc.antifraud.controller;

import br.com.xpinc.antifraud.common.UseCase;
import br.com.xpinc.antifraud.controller.model.AntifraudAnalysisInputData;
import br.com.xpinc.antifraud.controller.model.AntifraudInputData;
import br.com.xpinc.antifraud.controller.model.AntifraudMFAEnrollmentInputData;
import br.com.xpinc.antifraud.controller.model.AntifraudPreTransactionAnalysisInputData;
import br.com.xpinc.antifraud.controller.model.GetMfaEnrollmentStatusInputData;
import br.com.xpinc.antifraud.domain.AntifraudAnalysisUseCase;
import br.com.xpinc.antifraud.domain.AntifraudFacialBiometricsRegistrationUseCase;
import br.com.xpinc.antifraud.domain.GetMfaEnrollmentStatusUseCase;
import br.com.xpinc.antifraud.domain.MFAEnrollmentUseCase;
import br.com.xpinc.antifraud.domain.PreTransactionAnalysisUseCase;
import br.com.xpinc.antifraud.domain.models.AntifraudAnalysisResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0011\"\b\b\u0000\u0010\u000f*\u00020\u000e\"\u0004\b\u0001\u0010\u00102\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00112\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0019\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eR\u0014\u0010\u001f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 "}, d2 = {"Lbr/com/xpinc/antifraud/controller/AntifraudUseCaseFactoryImpl;", "Lbr/com/xpinc/antifraud/controller/AntifraudUseCaseFactory;", "Lbr/com/xpinc/antifraud/domain/AntifraudAnalysisUseCase;", "p0", "Lbr/com/xpinc/antifraud/domain/AntifraudFacialBiometricsRegistrationUseCase;", "p1", "Lbr/com/xpinc/antifraud/domain/PreTransactionAnalysisUseCase;", "p2", "Lbr/com/xpinc/antifraud/domain/MFAEnrollmentUseCase;", "p3", "Lbr/com/xpinc/antifraud/domain/GetMfaEnrollmentStatusUseCase;", "p4", "<init>", "(Lbr/com/xpinc/antifraud/domain/AntifraudAnalysisUseCase;Lbr/com/xpinc/antifraud/domain/AntifraudFacialBiometricsRegistrationUseCase;Lbr/com/xpinc/antifraud/domain/PreTransactionAnalysisUseCase;Lbr/com/xpinc/antifraud/domain/MFAEnrollmentUseCase;Lbr/com/xpinc/antifraud/domain/GetMfaEnrollmentStatusUseCase;)V", "Lbr/com/xpinc/antifraud/controller/model/AntifraudInputData;", "TData", "TResult", "Lbr/com/xpinc/antifraud/common/UseCase;", "ColorUtilsCompanion", "(Lbr/com/xpinc/antifraud/controller/model/AntifraudInputData;)Lbr/com/xpinc/antifraud/common/UseCase;", "Lbr/com/xpinc/antifraud/controller/model/AntifraudAnalysisInputData;", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudAnalysisResponse;", "IsEnabledMessage", "(Lbr/com/xpinc/antifraud/controller/model/AntifraudAnalysisInputData;)Lbr/com/xpinc/antifraud/common/UseCase;", "ColorUtils", "Lbr/com/xpinc/antifraud/domain/AntifraudAnalysisUseCase;", "FlutterError", "Lbr/com/xpinc/antifraud/domain/AntifraudFacialBiometricsRegistrationUseCase;", "Lbr/com/xpinc/antifraud/domain/PreTransactionAnalysisUseCase;", "Lbr/com/xpinc/antifraud/domain/MFAEnrollmentUseCase;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/antifraud/domain/GetMfaEnrollmentStatusUseCase;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudUseCaseFactoryImpl implements AntifraudUseCaseFactory {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AntifraudAnalysisUseCase IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PreTransactionAnalysisUseCase ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final AntifraudFacialBiometricsRegistrationUseCase ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MFAEnrollmentUseCase FlutterError;
    private final GetMfaEnrollmentStatusUseCase IsEnabledMessageCompanion;

    public AntifraudUseCaseFactoryImpl(AntifraudAnalysisUseCase antifraudAnalysisUseCase, AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase, PreTransactionAnalysisUseCase preTransactionAnalysisUseCase, MFAEnrollmentUseCase mFAEnrollmentUseCase, GetMfaEnrollmentStatusUseCase getMfaEnrollmentStatusUseCase) {
        Intrinsics.checkNotNullParameter(antifraudAnalysisUseCase, "");
        Intrinsics.checkNotNullParameter(antifraudFacialBiometricsRegistrationUseCase, "");
        Intrinsics.checkNotNullParameter(preTransactionAnalysisUseCase, "");
        Intrinsics.checkNotNullParameter(mFAEnrollmentUseCase, "");
        Intrinsics.checkNotNullParameter(getMfaEnrollmentStatusUseCase, "");
        this.IsEnabledMessage = antifraudAnalysisUseCase;
        this.ColorUtilsCompanion = antifraudFacialBiometricsRegistrationUseCase;
        this.ColorUtils = preTransactionAnalysisUseCase;
        this.FlutterError = mFAEnrollmentUseCase;
        this.IsEnabledMessageCompanion = getMfaEnrollmentStatusUseCase;
    }

    @Override // br.com.xpinc.antifraud.controller.AntifraudUseCaseFactory
    public final <TData extends AntifraudInputData, TResult> UseCase<TData, TResult> ColorUtilsCompanion(TData p0) {
        PreTransactionAnalysisUseCase preTransactionAnalysisUseCaseIsEnabledMessage;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof AntifraudAnalysisInputData) {
            preTransactionAnalysisUseCaseIsEnabledMessage = IsEnabledMessage((AntifraudAnalysisInputData) p0);
        } else {
            Object obj = null;
            if (p0 instanceof AntifraudPreTransactionAnalysisInputData) {
                int i2 = ToggleMessageCompanion + 57;
                WakelockPlusApiCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    PreTransactionAnalysisUseCase preTransactionAnalysisUseCase = this.ColorUtils;
                    obj.hashCode();
                    throw null;
                }
                preTransactionAnalysisUseCaseIsEnabledMessage = this.ColorUtils;
            } else if (p0 instanceof AntifraudMFAEnrollmentInputData) {
                int i3 = ToggleMessageCompanion + 69;
                WakelockPlusApiCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    MFAEnrollmentUseCase mFAEnrollmentUseCase = this.FlutterError;
                    throw null;
                }
                preTransactionAnalysisUseCaseIsEnabledMessage = this.FlutterError;
            } else {
                if (!(p0 instanceof GetMfaEnrollmentStatusInputData)) {
                    throw new IllegalArgumentException("Couldn't create use case factory for supplied input data");
                }
                preTransactionAnalysisUseCaseIsEnabledMessage = this.IsEnabledMessageCompanion;
                int i4 = ToggleMessageCompanion + 17;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        Intrinsics.checkNotNull(preTransactionAnalysisUseCaseIsEnabledMessage, "");
        return preTransactionAnalysisUseCaseIsEnabledMessage;
    }

    private final UseCase<AntifraudAnalysisInputData, Single<AntifraudAnalysisResponse>> IsEnabledMessage(AntifraudAnalysisInputData p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0 ? p0.getProductId() != 22 : p0.getProductId() != 71) {
            return this.IsEnabledMessage;
        }
        int i3 = WakelockPlusApiCompanion;
        int i4 = i3 + 95;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        AntifraudFacialBiometricsRegistrationUseCase antifraudFacialBiometricsRegistrationUseCase = this.ColorUtilsCompanion;
        int i6 = i3 + 121;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return antifraudFacialBiometricsRegistrationUseCase;
        }
        int i7 = 3 % 4;
        return antifraudFacialBiometricsRegistrationUseCase;
    }
}
