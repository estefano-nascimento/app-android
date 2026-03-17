package br.com.xp.main.v2.main.domain;

import br.com.xp.main.v2.main.domain.entity.GlobalInvestmentsHomeDestination;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/main/v2/main/domain/GlobalInvestmentsHomeNavigatorImpl;", "Lbr/com/xp/main/v2/main/domain/GlobalInvestmentsHomeNavigator;", "<init>", "()V", "", "p0", "", "p1", "Lbr/com/xp/main/v2/main/domain/entity/GlobalInvestmentsHomeDestination;", "ColorUtilsCompanion", "(ZLjava/lang/String;)Lbr/com/xp/main/v2/main/domain/entity/GlobalInvestmentsHomeDestination;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GlobalInvestmentsHomeNavigatorImpl implements GlobalInvestmentsHomeNavigator {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static final Companion Companion = new Companion(null);
    private static int FlutterError;
    private static int IsEnabledMessage;

    @Inject
    public GlobalInvestmentsHomeNavigatorImpl() {
    }

    @Override // br.com.xp.main.v2.main.domain.GlobalInvestmentsHomeNavigator
    public final GlobalInvestmentsHomeDestination ColorUtilsCompanion(boolean p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        if (p0) {
            int i2 = ColorUtilsCompanion + 39;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return GlobalInvestmentsHomeDestination.ShowInvestmentsHome.INSTANCE;
        }
        if (StringsKt.isBlank(p1)) {
            return GlobalInvestmentsHomeDestination.ShowInvestmentsHome.INSTANCE;
        }
        GlobalInvestmentsHomeDestination.ShowInvestmentsHome redirectToDigitalUs = Intrinsics.areEqual(p1, "global") ? new GlobalInvestmentsHomeDestination.RedirectToDigitalUs("appxpinvestimentos://global-investments-home?selectedTabId=global") : Intrinsics.areEqual(p1, "private_offshore") ? new GlobalInvestmentsHomeDestination.RedirectToDigitalUs("appxpinvestimentos://global-investments-home?selectedTabId=private_offshore") : GlobalInvestmentsHomeDestination.ShowInvestmentsHome.INSTANCE;
        int i4 = FlutterError + 95;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return redirectToDigitalUs;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/main/v2/main/domain/GlobalInvestmentsHomeNavigatorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 115;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 80 / 0;
        }
    }
}
