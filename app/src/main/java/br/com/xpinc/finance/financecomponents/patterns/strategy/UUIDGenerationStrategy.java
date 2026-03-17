package br.com.xpinc.finance.financecomponents.patterns.strategy;

import java.util.UUID;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/patterns/strategy/UUIDGenerationStrategy;", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IUUIDGenerationStrategy;", "<init>", "()V", "Ljava/util/UUID;", "ColorUtilsCompanion", "()Ljava/util/UUID;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class UUIDGenerationStrategy implements IUUIDGenerationStrategy {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    @Inject
    public UUIDGenerationStrategy() {
    }

    @Override // br.com.xpinc.finance.financecomponents.patterns.strategy.IUUIDGenerationStrategy
    public final UUID ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "");
        int i4 = IsEnabledMessage + 109;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return uuidRandomUUID;
    }
}
