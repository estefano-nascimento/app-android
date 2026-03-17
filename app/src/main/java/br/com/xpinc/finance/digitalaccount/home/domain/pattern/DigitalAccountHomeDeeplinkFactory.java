package br.com.xpinc.finance.digitalaccount.home.domain.pattern;

import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.financecomponenents.patterns.IDeeplinkFactory;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/DigitalAccountHomeDeeplinkFactory;", "Lbr/com/xpinc/financecomponenents/patterns/IDeeplinkFactory;", "", "p0", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "p1", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;)V", "Lbr/com/xpinc/financecomponenents/patterns/HomeDeeplink;", "ColorUtils", "(Lbr/com/xpinc/financecomponenents/patterns/HomeDeeplink;)Ljava/lang/String;", "Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountHomeDeeplinkFactory implements IDeeplinkFactory {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IRunningAppStrategy IsEnabledMessage;

    @Inject
    public DigitalAccountHomeDeeplinkFactory(String str, IRunningAppStrategy iRunningAppStrategy) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(iRunningAppStrategy, "");
        this.ColorUtils = str;
        this.IsEnabledMessage = iRunningAppStrategy;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0071  */
    @Override // br.com.xpinc.financecomponenents.patterns.IDeeplinkFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String ColorUtils(br.com.xpinc.financecomponenents.patterns.HomeDeeplink r4) {
        /*
            Method dump skipped, instruction units count: 205
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.home.domain.pattern.DigitalAccountHomeDeeplinkFactory.ColorUtils(br.com.xpinc.financecomponenents.patterns.HomeDeeplink):java.lang.String");
    }
}
