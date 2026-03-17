package br.com.xpinc.finance.digitalaccount.home.domain.mapper;

import br.com.xpinc.finance.digitalaccount.home.domain.model.ElegibilityStatus;
import br.com.xpinc.finance.digitalaccount.home.domain.model.Overdraft;
import br.com.xpinc.finance.digitalaccount.service.model.OverdraftResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/OverdraftMapper;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/IOverdraftMapper;", "<init>", "()V", "Lbr/com/xpinc/finance/digitalaccount/service/model/OverdraftResponse;", "p0", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/Overdraft;", "ColorUtils", "(Lbr/com/xpinc/finance/digitalaccount/service/model/OverdraftResponse;)Lbr/com/xpinc/finance/digitalaccount/home/domain/model/Overdraft;", "FlutterError", "()Lbr/com/xpinc/finance/digitalaccount/home/domain/model/Overdraft;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OverdraftMapper implements IOverdraftMapper {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Inject
    public OverdraftMapper() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/OverdraftMapper$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.mapper.IOverdraftMapper
    public final Overdraft ColorUtils(OverdraftResponse p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Overdraft.Companion companion = Overdraft.INSTANCE;
            Overdraft.Companion.ColorUtilsCompanion(p0);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Overdraft.Companion companion2 = Overdraft.INSTANCE;
        Overdraft overdraftColorUtilsCompanion = Overdraft.Companion.ColorUtilsCompanion(p0);
        int i3 = FlutterError + 15;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return overdraftColorUtilsCompanion;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.mapper.IOverdraftMapper
    public final Overdraft FlutterError() {
        int i = 2 % 2;
        Overdraft overdraft = new Overdraft("", ElegibilityStatus.UNKNOWN);
        int i2 = ColorUtilsCompanion + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return overdraft;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 13 / 0;
        }
    }
}
