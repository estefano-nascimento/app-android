package br.com.xpinc.riskgenius.summary.domain;

import br.com.xpinc.riskgenius.core.cache.SimulateRiskCache;
import br.com.xpinc.riskgenius.simulate.domain.model.CardRiskContent;
import br.com.xpinc.riskgenius.simulate.domain.model.SimulateRiskContent;
import io.reactivex.Maybe;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/riskgenius/summary/domain/GetSummaryUseCase;", "", "Lbr/com/xpinc/riskgenius/core/cache/SimulateRiskCache;", "p0", "<init>", "(Lbr/com/xpinc/riskgenius/core/cache/SimulateRiskCache;)V", "Lio/reactivex/Maybe;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/CardRiskContent;", "IsEnabledMessage", "()Lio/reactivex/Maybe;", "ColorUtils", "Lbr/com/xpinc/riskgenius/core/cache/SimulateRiskCache;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GetSummaryUseCase {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SimulateRiskCache IsEnabledMessageCompanion;

    @Inject
    public GetSummaryUseCase(SimulateRiskCache simulateRiskCache) {
        Intrinsics.checkNotNullParameter(simulateRiskCache, "");
        this.IsEnabledMessageCompanion = simulateRiskCache;
    }

    public final Maybe<CardRiskContent> IsEnabledMessage() {
        int i = 2 % 2;
        Maybe<CardRiskContent> maybeCreate = Maybe.create(new MaybeOnSubscribe() { // from class: br.com.xpinc.riskgenius.summary.domain.GetSummaryUseCase$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.MaybeOnSubscribe
            public final void subscribe(MaybeEmitter maybeEmitter) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 123;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                GetSummaryUseCase.IsEnabledMessage(this.IsEnabledMessageCompanion, maybeEmitter);
                int i5 = ColorUtilsCompanion + 71;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        Intrinsics.checkNotNullExpressionValue(maybeCreate, "");
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return maybeCreate;
    }

    private static final void IsEnabledMessageCompanion(GetSummaryUseCase getSummaryUseCase, MaybeEmitter maybeEmitter) {
        CardRiskContent cardRiskContent;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(getSummaryUseCase, "");
            Intrinsics.checkNotNullParameter(maybeEmitter, "");
            getSummaryUseCase.IsEnabledMessageCompanion.IsEnabledMessage();
            throw null;
        }
        Intrinsics.checkNotNullParameter(getSummaryUseCase, "");
        Intrinsics.checkNotNullParameter(maybeEmitter, "");
        SimulateRiskContent simulateRiskContentIsEnabledMessage = getSummaryUseCase.IsEnabledMessageCompanion.IsEnabledMessage();
        if (simulateRiskContentIsEnabledMessage != null && (cardRiskContent = simulateRiskContentIsEnabledMessage.getCardRiskContent()) != null) {
            if (cardRiskContent.getCardScore() == null) {
                cardRiskContent = null;
            }
            if (cardRiskContent != null) {
                maybeEmitter.onSuccess(cardRiskContent);
                return;
            }
        }
        maybeEmitter.onComplete();
        int i3 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(GetSummaryUseCase getSummaryUseCase, MaybeEmitter maybeEmitter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(getSummaryUseCase, maybeEmitter);
        int i4 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
