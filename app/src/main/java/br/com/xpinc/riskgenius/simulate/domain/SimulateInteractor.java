package br.com.xpinc.riskgenius.simulate.domain;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType;
import br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache;
import br.com.xpinc.riskgenius.authorize.domain.mapper.RequestSimulateMapperKt;
import br.com.xpinc.riskgenius.authorizefallback.data.cache.OfflineAuthorizeCache;
import br.com.xpinc.riskgenius.core.cache.GeniusStateCache;
import br.com.xpinc.riskgenius.core.cache.SimulateRiskCache;
import br.com.xpinc.riskgenius.extension.RetryWhenUtilKt;
import br.com.xpinc.riskgenius.geniusoffline.data.GeniusOfflineContentRepository;
import br.com.xpinc.riskgenius.remoteconfig.RiskGeniusRemoteConfigRepository;
import br.com.xpinc.riskgenius.remoteconfig.model.RiskGeniusRemoteConfigContentVO;
import br.com.xpinc.riskgenius.resource.exception.RiskGeniusNotAuthorizedRequestException;
import br.com.xpinc.riskgenius.simulate.ISimulateRepository;
import br.com.xpinc.riskgenius.simulate.domain.mapper.GenioSimulateMapperKt;
import br.com.xpinc.riskgenius.simulate.domain.model.RequestSimulate;
import br.com.xpinc.riskgenius.simulate.domain.model.SimulateRiskContent;
import br.com.xpinc.riskgenius.simulate.model.SimulateResultVO;
import com.appsamurai.storyly.storylypresenter.cart.sheet.d;
import io.reactivex.Maybe;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0003\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u001dH\u0016¢\u0006\u0004\b\u001b\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J'\u0010 \u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\"2\u0006\u0010\u0005\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020#H\u0002¢\u0006\u0004\b \u0010$J\u000f\u0010%\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010)\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010*R\u0014\u0010-\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010%\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010+\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00102R\u0014\u0010'\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010.\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u00105R\u0014\u00103\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00106R\u0014\u00100\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u00107"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/domain/SimulateInteractor;", "Lbr/com/xpinc/riskgenius/simulate/domain/ISimulateInteractor;", "Lbr/com/xpinc/riskgenius/simulate/ISimulateRepository;", "p0", "Lbr/com/xpinc/riskgenius/geniusoffline/data/GeniusOfflineContentRepository;", "p1", "Lbr/com/xpinc/riskgenius/remoteconfig/RiskGeniusRemoteConfigRepository;", "p2", "Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityType;", "p3", "Lbr/com/xpinc/riskgenius/core/cache/SimulateRiskCache;", "p4", "Lbr/com/xpinc/riskgenius/core/cache/GeniusStateCache;", "p5", "Lio/reactivex/Scheduler;", "p6", "Lbr/com/xpinc/riskgenius/authorize/data/cache/AuthorizeRequestCache;", "p7", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p8", "Lbr/com/xpinc/riskgenius/authorizefallback/data/cache/OfflineAuthorizeCache;", "p9", "<init>", "(Lbr/com/xpinc/riskgenius/simulate/ISimulateRepository;Lbr/com/xpinc/riskgenius/geniusoffline/data/GeniusOfflineContentRepository;Lbr/com/xpinc/riskgenius/remoteconfig/RiskGeniusRemoteConfigRepository;Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityType;Lbr/com/xpinc/riskgenius/core/cache/SimulateRiskCache;Lbr/com/xpinc/riskgenius/core/cache/GeniusStateCache;Lio/reactivex/Scheduler;Lbr/com/xpinc/riskgenius/authorize/data/cache/AuthorizeRequestCache;Lbr/com/xpinc/mobile/commons/reporter/IReporter;Lbr/com/xpinc/riskgenius/authorizefallback/data/cache/OfflineAuthorizeCache;)V", "Lbr/com/xpinc/riskgenius/simulate/domain/model/RequestSimulate;", "Lio/reactivex/Single;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateRiskContent;", "ColorUtils", "(Lbr/com/xpinc/riskgenius/simulate/domain/model/RequestSimulate;)Lio/reactivex/Single;", "Lio/reactivex/Maybe;", "()Lio/reactivex/Maybe;", "", "ColorUtilsCompanion", "()V", "Lbr/com/xpinc/riskgenius/simulate/model/SimulateResultVO;", "", "(Lbr/com/xpinc/riskgenius/simulate/model/SimulateResultVO;ZZ)V", "IsEnabledMessage", "()Z", "WakelockPlusApiCompanion", "Lbr/com/xpinc/riskgenius/simulate/ISimulateRepository;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/riskgenius/geniusoffline/data/GeniusOfflineContentRepository;", "ToggleMessage", "Lbr/com/xpinc/riskgenius/remoteconfig/RiskGeniusRemoteConfigRepository;", "FlutterError", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/commons/session/customer/model/SuitabilityType;", "WakelockPlusApi", "Lbr/com/xpinc/riskgenius/core/cache/SimulateRiskCache;", "Lbr/com/xpinc/riskgenius/core/cache/GeniusStateCache;", "Messages_gKt", "Lio/reactivex/Scheduler;", "Lbr/com/xpinc/riskgenius/authorize/data/cache/AuthorizeRequestCache;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "Lbr/com/xpinc/riskgenius/authorizefallback/data/cache/OfflineAuthorizeCache;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimulateInteractor implements ISimulateInteractor {
    private static int ArtificialStackFrames = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final OfflineAuthorizeCache WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final GeniusStateCache ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IReporter Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final GeniusOfflineContentRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AuthorizeRequestCache ToggleMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Scheduler WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final RiskGeniusRemoteConfigRepository FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final SuitabilityType ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final SimulateRiskCache IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final ISimulateRepository IsEnabledMessageCompanion;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~(i7 | i2);
        int i9 = ~i3;
        int i10 = ~i2;
        int i11 = i8 | (~(i9 | i10 | i));
        int i12 = (~(i2 | i9 | i)) | (~(i10 | i7));
        int i13 = ~(i7 | i9);
        int i14 = i3 + i + i6 + (563899752 * i4) + (667302295 * i5);
        int i15 = i14 * i14;
        int i16 = ((i3 * 1426164010) - 416808960) + (1426164010 * i) + (i11 * 480671447) + (i12 * 480671447) + (480671447 * i13) + (1906835456 * i6) + ((-1270874112) * i4) + (1914175488 * i5) + ((-1995833344) * i15);
        int i17 = (i3 * (-901935710)) + 144807674 + (i * (-901935710)) + (i11 * 171) + (i12 * 171) + (i13 * 171) + (i6 * (-901935539)) + (i4 * 42244168) + (i5 * (-913566613)) + (i15 * (-1006501888));
        int i18 = i16 + (i17 * i17 * (-1006239744));
        return i18 != 1 ? i18 != 2 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr);
    }

    public SimulateInteractor(ISimulateRepository iSimulateRepository, GeniusOfflineContentRepository geniusOfflineContentRepository, RiskGeniusRemoteConfigRepository riskGeniusRemoteConfigRepository, SuitabilityType suitabilityType, SimulateRiskCache simulateRiskCache, GeniusStateCache geniusStateCache, Scheduler scheduler, AuthorizeRequestCache authorizeRequestCache, IReporter iReporter, OfflineAuthorizeCache offlineAuthorizeCache) {
        Intrinsics.checkNotNullParameter(iSimulateRepository, "");
        Intrinsics.checkNotNullParameter(geniusOfflineContentRepository, "");
        Intrinsics.checkNotNullParameter(riskGeniusRemoteConfigRepository, "");
        Intrinsics.checkNotNullParameter(suitabilityType, "");
        Intrinsics.checkNotNullParameter(simulateRiskCache, "");
        Intrinsics.checkNotNullParameter(geniusStateCache, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(authorizeRequestCache, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        Intrinsics.checkNotNullParameter(offlineAuthorizeCache, "");
        this.IsEnabledMessageCompanion = iSimulateRepository;
        this.ColorUtilsCompanion = geniusOfflineContentRepository;
        this.FlutterError = riskGeniusRemoteConfigRepository;
        this.ColorUtils = suitabilityType;
        this.IsEnabledMessage = simulateRiskCache;
        this.ToggleMessage = geniusStateCache;
        this.WakelockPlusApiCompanion = scheduler;
        this.ToggleMessageCompanion = authorizeRequestCache;
        this.Messages_gKt = iReporter;
        this.WakelockPlusApi = offlineAuthorizeCache;
    }

    private static final SimulateRiskContent FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 21;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SimulateRiskContent simulateRiskContent = (SimulateRiskContent) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 75;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return simulateRiskContent;
    }

    private static final SimulateRiskContent FlutterError(SimulateInteractor simulateInteractor, RequestSimulate requestSimulate, SimulateResultVO simulateResultVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 117;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(simulateInteractor, "");
        Intrinsics.checkNotNullParameter(requestSimulate, "");
        Intrinsics.checkNotNullParameter(simulateResultVO, "");
        SimulateRiskContent simulateRiskContentIsEnabledMessageCompanion = GenioSimulateMapperKt.IsEnabledMessageCompanion(simulateResultVO);
        simulateInteractor.IsEnabledMessage.FlutterError(simulateRiskContentIsEnabledMessageCompanion);
        simulateInteractor.ToggleMessage.IsEnabledMessage(simulateRiskContentIsEnabledMessageCompanion.getState());
        simulateInteractor.ColorUtilsCompanion(simulateResultVO, requestSimulate.isScheduledOrder(), requestSimulate.getShouldAuthorize());
        int i4 = WakelockPlusApiCompanioncodec2 + 99;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return simulateRiskContentIsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final SimulateInteractor simulateInteractor = (SimulateInteractor) objArr[0];
        final RequestSimulate requestSimulate = (RequestSimulate) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(requestSimulate, "");
        Single singleIsEnabledMessage = RetryWhenUtilKt.IsEnabledMessage(simulateInteractor.IsEnabledMessageCompanion.IsEnabledMessage(GenioSimulateMapperKt.IsEnabledMessageCompanion(requestSimulate)), simulateInteractor.WakelockPlusApiCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.simulate.domain.SimulateInteractor$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 63;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    return (SimulateRiskContent) SimulateInteractor.IsEnabledMessageCompanion(-300030677, new Object[]{this.IsEnabledMessageCompanion, requestSimulate, (SimulateResultVO) obj}, d.g.ColorUtils(), 300030679, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils());
                }
                throw null;
            }
        };
        Single map = singleIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.riskgenius.simulate.domain.SimulateInteractor$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 85;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SimulateRiskContent simulateRiskContentIsEnabledMessageCompanion = SimulateInteractor.IsEnabledMessageCompanion(function1, obj);
                int i5 = ColorUtilsCompanion + 65;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return simulateRiskContentIsEnabledMessageCompanion;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.riskgenius.simulate.domain.SimulateInteractor$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 1;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    SimulateInteractor.FlutterError(this.ColorUtilsCompanion, requestSimulate, (Throwable) obj);
                    obj2.hashCode();
                    throw null;
                }
                SingleSource singleSourceFlutterError = SimulateInteractor.FlutterError(this.ColorUtilsCompanion, requestSimulate, (Throwable) obj);
                int i4 = FlutterError + 47;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return singleSourceFlutterError;
                }
                throw null;
            }
        };
        Single singleOnErrorResumeNext = map.onErrorResumeNext(new Function() { // from class: br.com.xpinc.riskgenius.simulate.domain.SimulateInteractor$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 37;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Function1 function13 = function12;
                if (i4 == 0) {
                    return SimulateInteractor.ColorUtilsCompanion(function13, obj);
                }
                SimulateInteractor.ColorUtilsCompanion(function13, obj);
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleOnErrorResumeNext, "");
        int i2 = WakelockPlusApiCompanioncodec2 + 65;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 59 / 0;
        }
        return singleOnErrorResumeNext;
    }

    private static final SingleSource Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 69;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = WakelockPlusApiCompanioncodec2 + 53;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            return singleSource;
        }
        obj2.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 31;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SimulateRiskContent) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final SimulateRiskContent FlutterError(SimulateInteractor simulateInteractor, RiskGeniusRemoteConfigContentVO riskGeniusRemoteConfigContentVO) {
        SimulateRiskContent simulateRiskContentColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 15;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(simulateInteractor, "");
        Intrinsics.checkNotNullParameter(riskGeniusRemoteConfigContentVO, "");
        if (!simulateInteractor.IsEnabledMessage()) {
            simulateRiskContentColorUtilsCompanion = GenioSimulateMapperKt.ColorUtils(riskGeniusRemoteConfigContentVO, simulateInteractor.ColorUtilsCompanion.FlutterError());
        } else {
            int i4 = WakelockPlusApiCompanioncodec2 + 37;
            ArtificialStackFrames = i4 % 128;
            if (i4 % 2 != 0) {
                GenioSimulateMapperKt.ColorUtilsCompanion(riskGeniusRemoteConfigContentVO, simulateInteractor.ColorUtilsCompanion.IsEnabledMessageCompanion());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            simulateRiskContentColorUtilsCompanion = GenioSimulateMapperKt.ColorUtilsCompanion(riskGeniusRemoteConfigContentVO, simulateInteractor.ColorUtilsCompanion.IsEnabledMessageCompanion());
            int i5 = ArtificialStackFrames + 101;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
        }
        simulateInteractor.ToggleMessage.IsEnabledMessage(simulateRiskContentColorUtilsCompanion.getState());
        simulateInteractor.IsEnabledMessage.FlutterError(simulateRiskContentColorUtilsCompanion);
        return simulateRiskContentColorUtilsCompanion;
    }

    private static final SingleSource IsEnabledMessage(final SimulateInteractor simulateInteractor, RequestSimulate requestSimulate, Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(simulateInteractor, "");
        Intrinsics.checkNotNullParameter(requestSimulate, "");
        Intrinsics.checkNotNullParameter(th, "");
        simulateInteractor.Messages_gKt.FlutterError(th);
        simulateInteractor.ToggleMessageCompanion.IsEnabledMessage();
        simulateInteractor.ToggleMessage.IsEnabledMessageCompanion();
        if (!(!(th instanceof RiskGeniusNotAuthorizedRequestException))) {
            int i2 = ArtificialStackFrames + 65;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            if (i2 % 2 != 0) {
                simulateInteractor.IsEnabledMessage.ColorUtils();
                return Single.error(th);
            }
            simulateInteractor.IsEnabledMessage.ColorUtils();
            int i3 = 19 / 0;
            return Single.error(th);
        }
        simulateInteractor.WakelockPlusApi.ColorUtilsCompanion(RequestSimulateMapperKt.ColorUtilsCompanion(requestSimulate));
        Maybe<RiskGeniusRemoteConfigContentVO> maybeColorUtilsCompanion = simulateInteractor.FlutterError.ColorUtilsCompanion();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.riskgenius.simulate.domain.SimulateInteractor$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 109;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                SimulateInteractor simulateInteractor2 = this.IsEnabledMessageCompanion;
                RiskGeniusRemoteConfigContentVO riskGeniusRemoteConfigContentVO = (RiskGeniusRemoteConfigContentVO) obj;
                if (i6 == 0) {
                    return SimulateInteractor.IsEnabledMessage(simulateInteractor2, riskGeniusRemoteConfigContentVO);
                }
                SimulateInteractor.IsEnabledMessage(simulateInteractor2, riskGeniusRemoteConfigContentVO);
                throw null;
            }
        };
        Single single = maybeColorUtilsCompanion.map(new Function() { // from class: br.com.xpinc.riskgenius.simulate.domain.SimulateInteractor$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 49;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                SimulateRiskContent simulateRiskContentColorUtils = SimulateInteractor.ColorUtils(function1, obj);
                int i7 = IsEnabledMessage + 89;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return simulateRiskContentColorUtils;
            }
        }).toSingle();
        int i4 = WakelockPlusApiCompanioncodec2 + 77;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return single;
    }

    @Override // br.com.xpinc.riskgenius.simulate.domain.ISimulateInteractor
    public final Maybe<SimulateRiskContent> ColorUtils() {
        int i = 2 % 2;
        Maybe<SimulateRiskContent> maybeCreate = Maybe.create(new MaybeOnSubscribe() { // from class: br.com.xpinc.riskgenius.simulate.domain.SimulateInteractor$$ExternalSyntheticLambda6
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.MaybeOnSubscribe
            public final void subscribe(MaybeEmitter maybeEmitter) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 89;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SimulateInteractor.IsEnabledMessage(this.ColorUtils, maybeEmitter);
                int i5 = IsEnabledMessage + 57;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(maybeCreate, "");
        int i2 = ArtificialStackFrames + 69;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return maybeCreate;
    }

    private static final void IsEnabledMessageCompanion(SimulateInteractor simulateInteractor, MaybeEmitter maybeEmitter) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 65;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(simulateInteractor, "");
        Intrinsics.checkNotNullParameter(maybeEmitter, "");
        SimulateRiskContent simulateRiskContentIsEnabledMessage = simulateInteractor.IsEnabledMessage.IsEnabledMessage();
        if (simulateRiskContentIsEnabledMessage != null) {
            maybeEmitter.onSuccess(simulateRiskContentIsEnabledMessage);
            return;
        }
        maybeEmitter.onComplete();
        int i4 = ArtificialStackFrames + 1;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 74 / 0;
        }
    }

    @Override // br.com.xpinc.riskgenius.simulate.domain.ISimulateInteractor
    public final void ColorUtilsCompanion() {
        AuthorizeRequestCache authorizeRequestCache;
        boolean z;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 39;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessage.ColorUtils();
            authorizeRequestCache = this.ToggleMessageCompanion;
            z = true;
        } else {
            this.IsEnabledMessage.ColorUtils();
            authorizeRequestCache = this.ToggleMessageCompanion;
            z = false;
        }
        authorizeRequestCache.ColorUtils(z);
        int i3 = ArtificialStackFrames + 67;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void ColorUtilsCompanion(SimulateResultVO p0, boolean p1, boolean p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 125;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Map<String, ? extends Object> mapFlutterError = RequestSimulateMapperKt.FlutterError(p0.getAuthorizePayload(), p1);
        this.ToggleMessageCompanion.IsEnabledMessageCompanion(p2);
        this.ToggleMessageCompanion.ColorUtils(p1);
        this.WakelockPlusApi.ColorUtilsCompanion(mapFlutterError);
        this.ToggleMessageCompanion.ColorUtils(mapFlutterError);
        int i4 = WakelockPlusApiCompanioncodec2 + 61;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean IsEnabledMessage() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.riskgenius.simulate.domain.SimulateInteractor.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 71
            int r2 = r1 % 128
            br.com.xpinc.riskgenius.simulate.domain.SimulateInteractor.ArtificialStackFrames = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L19
            br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType r1 = r5.ColorUtils
            br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType r3 = br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType.AGRESSIVE
            r4 = 56
            int r4 = r4 / r2
            if (r1 != r3) goto L21
            goto L1f
        L19:
            br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType r1 = r5.ColorUtils
            br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType r3 = br.com.xpinc.mobile.commons.session.customer.model.SuitabilityType.AGRESSIVE
            if (r1 != r3) goto L21
        L1f:
            r1 = 1
            goto L22
        L21:
            r1 = r2
        L22:
            int r3 = br.com.xpinc.riskgenius.simulate.domain.SimulateInteractor.WakelockPlusApiCompanioncodec2
            int r3 = r3 + 109
            int r4 = r3 % 128
            br.com.xpinc.riskgenius.simulate.domain.SimulateInteractor.ArtificialStackFrames = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L30
            r0 = 15
            int r0 = r0 / r2
        L30:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.simulate.domain.SimulateInteractor.IsEnabledMessage():boolean");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SimulateInteractor simulateInteractor = (SimulateInteractor) objArr[0];
        RequestSimulate requestSimulate = (RequestSimulate) objArr[1];
        SimulateResultVO simulateResultVO = (SimulateResultVO) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 123;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        SimulateRiskContent simulateRiskContentFlutterError = FlutterError(simulateInteractor, requestSimulate, simulateResultVO);
        int i4 = ArtificialStackFrames + 23;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return simulateRiskContentFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.riskgenius.simulate.domain.ISimulateInteractor
    public final Single<SimulateRiskContent> ColorUtils(RequestSimulate p0) {
        return (Single) IsEnabledMessageCompanion(932725311, new Object[]{this, p0}, d.g.ColorUtils(), -932725310, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils());
    }

    private static final SimulateRiskContent IsEnabledMessage(Function1 function1, Object obj) {
        return (SimulateRiskContent) IsEnabledMessageCompanion(-1796887716, new Object[]{function1, obj}, d.g.ColorUtils(), 1796887716, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils());
    }

    public static /* synthetic */ SimulateRiskContent ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 101;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        SimulateRiskContent simulateRiskContent = (SimulateRiskContent) IsEnabledMessageCompanion(-1796887716, new Object[]{function1, obj}, d.g.ColorUtils(), 1796887716, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils());
        int i4 = WakelockPlusApiCompanioncodec2 + 75;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return simulateRiskContent;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 11;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceMessages_gKt = Messages_gKt(function1, obj);
        int i4 = ArtificialStackFrames + 33;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSourceMessages_gKt;
        }
        throw null;
    }

    public static /* synthetic */ SimulateRiskContent IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 35;
        ArtificialStackFrames = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            FlutterError(function1, obj);
            throw null;
        }
        SimulateRiskContent simulateRiskContentFlutterError = FlutterError(function1, obj);
        int i3 = ArtificialStackFrames + 27;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            return simulateRiskContentFlutterError;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource FlutterError(SimulateInteractor simulateInteractor, RequestSimulate requestSimulate, Throwable th) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 117;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(simulateInteractor, requestSimulate, th);
        }
        IsEnabledMessage(simulateInteractor, requestSimulate, th);
        throw null;
    }

    public static /* synthetic */ SimulateRiskContent IsEnabledMessage(SimulateInteractor simulateInteractor, RiskGeniusRemoteConfigContentVO riskGeniusRemoteConfigContentVO) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 67;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(simulateInteractor, riskGeniusRemoteConfigContentVO);
            throw null;
        }
        SimulateRiskContent simulateRiskContentFlutterError = FlutterError(simulateInteractor, riskGeniusRemoteConfigContentVO);
        int i3 = WakelockPlusApiCompanioncodec2 + 35;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return simulateRiskContentFlutterError;
    }

    public static /* synthetic */ SimulateRiskContent IsEnabledMessage(SimulateInteractor simulateInteractor, RequestSimulate requestSimulate, SimulateResultVO simulateResultVO) {
        return (SimulateRiskContent) IsEnabledMessageCompanion(-300030677, new Object[]{simulateInteractor, requestSimulate, simulateResultVO}, d.g.ColorUtils(), 300030679, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils());
    }

    public static /* synthetic */ void IsEnabledMessage(SimulateInteractor simulateInteractor, MaybeEmitter maybeEmitter) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(simulateInteractor, maybeEmitter);
        if (i3 == 0) {
            throw null;
        }
    }
}
