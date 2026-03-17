package br.com.xp.productoperations.flow.bankSelector.data;

import br.com.xp.productoperations.redemption.data.model.BankAccount;
import br.com.xpinc.mobile.commons.cache.ICache;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\t\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\b*\b\u0012\u0004\u0012\u00020\b0\u00070\u00070\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\f2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000f"}, d2 = {"Lbr/com/xp/productoperations/flow/bankSelector/data/BankSelectorCache;", "Lbr/com/xp/productoperations/flow/bankSelector/data/IBankSelectorCache;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "Lio/reactivex/Single;", "", "Lbr/com/xp/productoperations/redemption/data/model/BankAccount;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "", "", "ColorUtils", "(Ljava/util/List;)V", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankSelectorCache implements IBankSelectorCache {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ICache IsEnabledMessage;

    @Inject
    public BankSelectorCache(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.IsEnabledMessage = iCache;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/flow/bankSelector/data/BankSelectorCache$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xp.productoperations.flow.bankSelector.data.IBankSelectorCache
    public final Single<List<BankAccount>> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ArrayList arrayList = (List) this.IsEnabledMessage.ColorUtils("bank_accounts");
        if (arrayList == null) {
            arrayList = new ArrayList();
            int i3 = ColorUtilsCompanion + 111;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 3 % 2;
            }
        }
        Single<List<BankAccount>> singleJust = Single.just(arrayList);
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        return singleJust;
    }

    @Override // br.com.xp.productoperations.flow.bankSelector.data.IBankSelectorCache
    public final void ColorUtils(List<BankAccount> p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<BankAccount> list = p0;
        if (list != null) {
            int i5 = i3 + 45;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                list.isEmpty();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (!list.isEmpty()) {
                this.IsEnabledMessage.ColorUtils("bank_accounts", p0);
                return;
            }
        }
        this.IsEnabledMessage.ColorUtils("bank_accounts", new ArrayList());
        int i6 = ColorUtilsCompanion + 35;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    static {
        int i = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 72 / 0;
        }
    }
}
