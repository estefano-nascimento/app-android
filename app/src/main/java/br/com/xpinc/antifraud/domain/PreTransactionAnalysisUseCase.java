package br.com.xpinc.antifraud.domain;

import br.com.xpinc.antifraud.PreTransactionStatus;
import br.com.xpinc.antifraud.common.PreAnalysisMapper;
import br.com.xpinc.antifraud.common.UseCase;
import br.com.xpinc.antifraud.common.flags.FeatureManager;
import br.com.xpinc.antifraud.common.log.AntifraudEvent;
import br.com.xpinc.antifraud.common.log.EventType;
import br.com.xpinc.antifraud.common.log.LOGGER;
import br.com.xpinc.antifraud.controller.model.AntifraudPreTransactionAnalysisInputData;
import br.com.xpinc.antifraud.data.AntifraudRepository;
import br.com.xpinc.antifraud.domain.models.AntifraudPreTransactionAnalysisResponse;
import com.google.android.gms.internal.measurement.zzee;
import io.reactivex.Single;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u0018\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001j\u0002`\u0005B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001b\u0010\f\u001a\u00020\u00048CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u000e\u001a\u00020\u00048CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u001b\u0010\u0016\u001a\u00020\u00048CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015"}, d2 = {"Lbr/com/xpinc/antifraud/domain/PreTransactionAnalysisUseCase;", "Lbr/com/xpinc/antifraud/common/UseCase;", "Lbr/com/xpinc/antifraud/controller/model/AntifraudPreTransactionAnalysisInputData;", "Lio/reactivex/Single;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudPreTransactionAnalysisResponse;", "Lbr/com/xpinc/antifraud/domain/PreTransactionUseCase;", "Lbr/com/xpinc/antifraud/data/AntifraudRepository;", "p0", "Lbr/com/xpinc/antifraud/common/flags/FeatureManager;", "p1", "<init>", "(Lbr/com/xpinc/antifraud/data/AntifraudRepository;Lbr/com/xpinc/antifraud/common/flags/FeatureManager;)V", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/antifraud/controller/model/AntifraudPreTransactionAnalysisInputData;)Lio/reactivex/Single;", "IsEnabledMessage", "Lbr/com/xpinc/antifraud/data/AntifraudRepository;", "ColorUtils", "Lbr/com/xpinc/antifraud/common/flags/FeatureManager;", "FlutterError", "Lkotlin/Lazy;", "ToggleMessage", "()Lbr/com/xpinc/antifraud/domain/models/AntifraudPreTransactionAnalysisResponse;", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "Messages_gKt"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreTransactionAnalysisUseCase implements UseCase<AntifraudPreTransactionAnalysisInputData, Single<AntifraudPreTransactionAnalysisResponse>> {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FeatureManager FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final AntifraudRepository ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = ~(i7 | i);
        int i9 = ~i;
        int i10 = i8 | (~(i9 | i2));
        int i11 = ~(i9 | i6);
        int i12 = i10 | i11;
        int i13 = ~i2;
        int i14 = i11 | (~(i13 | i6));
        int i15 = (~(i | i7 | i13)) | (~(i13 | i9 | i6));
        int i16 = i2 + i6 + i4 + ((-1369571145) * i3) + ((-720088171) * i5);
        int i17 = i16 * i16;
        int i18 = (((-954023988) * i2) - 252706816) + ((-260227018) * i6) + ((-346898485) * i12) + (i14 * 346898485) + (346898485 * i15) + ((-607125504) * i4) + (565182464 * i3) + (1611661312 * i5) + ((-409206784) * i17);
        int i19 = ((i2 * (-1931095572)) - 2087550970) + (i6 * (-1931094842)) + (i12 * (-365)) + (i14 * 365) + (i15 * 365) + (i4 * (-1931095207)) + (i3 * (-789048161)) + (i5 * 356376013) + (i17 * 423362560);
        return i18 + ((i19 * i19) * (-1901854720)) != 1 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    public PreTransactionAnalysisUseCase(AntifraudRepository antifraudRepository, FeatureManager featureManager) {
        Intrinsics.checkNotNullParameter(antifraudRepository, "");
        Intrinsics.checkNotNullParameter(featureManager, "");
        this.ColorUtils = antifraudRepository;
        this.FlutterError = featureManager;
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.antifraud.domain.PreTransactionAnalysisUseCase$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 19;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return PreTransactionAnalysisUseCase.ColorUtilsCompanion();
                }
                PreTransactionAnalysisUseCase.ColorUtilsCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.antifraud.domain.PreTransactionAnalysisUseCase$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 115;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                AntifraudPreTransactionAnalysisResponse antifraudPreTransactionAnalysisResponseColorUtils = PreTransactionAnalysisUseCase.ColorUtils();
                int i4 = IsEnabledMessage + 11;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return antifraudPreTransactionAnalysisResponseColorUtils;
            }
        });
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.antifraud.domain.PreTransactionAnalysisUseCase$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 97;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    int iColorUtils = zzee.ColorUtils();
                    int iColorUtils2 = zzee.ColorUtils();
                    return (AntifraudPreTransactionAnalysisResponse) PreTransactionAnalysisUseCase.ColorUtils(iColorUtils, 415107793, zzee.ColorUtils(), iColorUtils2, zzee.ColorUtils(), -415107793, new Object[0]);
                }
                int iColorUtils3 = zzee.ColorUtils();
                int iColorUtils4 = zzee.ColorUtils();
                throw null;
            }
        });
    }

    @Override // br.com.xpinc.antifraud.common.UseCase
    public final /* bridge */ /* synthetic */ Single<AntifraudPreTransactionAnalysisResponse> IsEnabledMessageCompanion(AntifraudPreTransactionAnalysisInputData antifraudPreTransactionAnalysisInputData) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        Messages_gKt = i2 % 128;
        AntifraudPreTransactionAnalysisInputData antifraudPreTransactionAnalysisInputData2 = antifraudPreTransactionAnalysisInputData;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion2(antifraudPreTransactionAnalysisInputData2);
            throw null;
        }
        Single<AntifraudPreTransactionAnalysisResponse> singleIsEnabledMessageCompanion2 = IsEnabledMessageCompanion2(antifraudPreTransactionAnalysisInputData2);
        int i3 = Messages_gKt + 119;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return singleIsEnabledMessageCompanion2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        PreTransactionAnalysisUseCase preTransactionAnalysisUseCase = (PreTransactionAnalysisUseCase) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        AntifraudPreTransactionAnalysisResponse antifraudPreTransactionAnalysisResponse = (AntifraudPreTransactionAnalysisResponse) preTransactionAnalysisUseCase.IsEnabledMessageCompanion.getValue();
        int i4 = ToggleMessageCompanion + 25;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return antifraudPreTransactionAnalysisResponse;
    }

    private static final AntifraudPreTransactionAnalysisResponse ToggleMessageCompanion() {
        int i = 2 % 2;
        AntifraudPreTransactionAnalysisResponse antifraudPreTransactionAnalysisResponse = new AntifraudPreTransactionAnalysisResponse(PreTransactionStatus.ColorUtilsCompanion.ColorUtilsCompanion());
        int i2 = ToggleMessageCompanion + 121;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 36 / 0;
        }
        return antifraudPreTransactionAnalysisResponse;
    }

    private final AntifraudPreTransactionAnalysisResponse WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AntifraudPreTransactionAnalysisResponse antifraudPreTransactionAnalysisResponse = (AntifraudPreTransactionAnalysisResponse) this.IsEnabledMessage.getValue();
        int i4 = Messages_gKt + 29;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 89 / 0;
        }
        return antifraudPreTransactionAnalysisResponse;
    }

    private static final AntifraudPreTransactionAnalysisResponse IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AntifraudPreTransactionAnalysisResponse antifraudPreTransactionAnalysisResponse = new AntifraudPreTransactionAnalysisResponse(PreTransactionStatus.IsEnabledMessage.ColorUtilsCompanion());
        int i2 = Messages_gKt + 119;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return antifraudPreTransactionAnalysisResponse;
        }
        throw null;
    }

    private final AntifraudPreTransactionAnalysisResponse Messages_gKt() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        AntifraudPreTransactionAnalysisResponse antifraudPreTransactionAnalysisResponse = (AntifraudPreTransactionAnalysisResponse) this.ColorUtilsCompanion.getValue();
        int i3 = Messages_gKt + 7;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 79 / 0;
        }
        return antifraudPreTransactionAnalysisResponse;
    }

    private static final AntifraudPreTransactionAnalysisResponse IsEnabledMessage() {
        int i = 2 % 2;
        AntifraudPreTransactionAnalysisResponse antifraudPreTransactionAnalysisResponse = new AntifraudPreTransactionAnalysisResponse(PreTransactionStatus.ColorUtils.ColorUtilsCompanion());
        int i2 = Messages_gKt + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return antifraudPreTransactionAnalysisResponse;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    private Single<AntifraudPreTransactionAnalysisResponse> IsEnabledMessageCompanion2(AntifraudPreTransactionAnalysisInputData p0) {
        Single<AntifraudPreTransactionAnalysisResponse> singleOnErrorReturnItem;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!this.FlutterError.WakelockPlusApiCompanion()) {
            LOGGER.INSTANCE.logEvent(new AntifraudEvent(EventType.FlutterError, "Feature Pre Transaction without MFA incentive is disabled. Finishing."));
            singleOnErrorReturnItem = Single.just(Messages_gKt());
            Intrinsics.checkNotNull(singleOnErrorReturnItem);
        } else {
            int i2 = ToggleMessageCompanion + 25;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                AntifraudRepository antifraudRepository = this.ColorUtils;
                PreAnalysisMapper preAnalysisMapper = PreAnalysisMapper.FlutterError;
                Intrinsics.checkNotNull(antifraudRepository.ColorUtils(PreAnalysisMapper.ColorUtilsCompanion(p0)).toSingleDefault((AntifraudPreTransactionAnalysisResponse) ColorUtils(zzee.ColorUtils(), 1120861314, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), -1120861313, new Object[]{this})).onErrorReturnItem(WakelockPlusApiCompanion()));
                throw null;
            }
            AntifraudRepository antifraudRepository2 = this.ColorUtils;
            PreAnalysisMapper preAnalysisMapper2 = PreAnalysisMapper.FlutterError;
            singleOnErrorReturnItem = antifraudRepository2.ColorUtils(PreAnalysisMapper.ColorUtilsCompanion(p0)).toSingleDefault((AntifraudPreTransactionAnalysisResponse) ColorUtils(zzee.ColorUtils(), 1120861314, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), -1120861313, new Object[]{this})).onErrorReturnItem(WakelockPlusApiCompanion());
            Intrinsics.checkNotNull(singleOnErrorReturnItem);
        }
        int i3 = Messages_gKt + 43;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return singleOnErrorReturnItem;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            throw null;
        }
        AntifraudPreTransactionAnalysisResponse antifraudPreTransactionAnalysisResponseIsEnabledMessage = IsEnabledMessage();
        int i3 = ToggleMessageCompanion + 1;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return antifraudPreTransactionAnalysisResponseIsEnabledMessage;
    }

    private final AntifraudPreTransactionAnalysisResponse ToggleMessage() {
        return (AntifraudPreTransactionAnalysisResponse) ColorUtils(zzee.ColorUtils(), 1120861314, zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), -1120861313, new Object[]{this});
    }

    public static /* synthetic */ AntifraudPreTransactionAnalysisResponse ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 41;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        AntifraudPreTransactionAnalysisResponse antifraudPreTransactionAnalysisResponseIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 79;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return antifraudPreTransactionAnalysisResponseIsEnabledMessageCompanion;
    }

    public static /* synthetic */ AntifraudPreTransactionAnalysisResponse ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        AntifraudPreTransactionAnalysisResponse antifraudPreTransactionAnalysisResponseToggleMessageCompanion = ToggleMessageCompanion();
        if (i3 == 0) {
            int i4 = 65 / 0;
        }
        return antifraudPreTransactionAnalysisResponseToggleMessageCompanion;
    }

    public static /* synthetic */ AntifraudPreTransactionAnalysisResponse FlutterError() {
        int iColorUtils = zzee.ColorUtils();
        int iColorUtils2 = zzee.ColorUtils();
        return (AntifraudPreTransactionAnalysisResponse) ColorUtils(iColorUtils, 415107793, zzee.ColorUtils(), iColorUtils2, zzee.ColorUtils(), -415107793, new Object[0]);
    }
}
