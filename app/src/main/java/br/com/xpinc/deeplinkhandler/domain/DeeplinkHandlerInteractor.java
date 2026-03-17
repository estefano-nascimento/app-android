package br.com.xpinc.deeplinkhandler.domain;

import br.com.xpinc.deeplinkhandler.XpFinanceDeepLink;
import br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import java.util.Iterator;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B,\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0011\u0010\t\u001a\r\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ \u0010\r\u001a\t\u0018\u00010\u0007¢\u0006\u0002\b\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\r\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\r\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u001f\u0010\u0014\u001a\r\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b0\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0018"}, d2 = {"Lbr/com/xpinc/deeplinkhandler/domain/DeeplinkHandlerInteractor;", "Lbr/com/xpinc/deeplinkhandler/domain/IDeeplinkHandlerInteractor;", "Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "", "Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "Lkotlin/jvm/JvmSuppressWildcards;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Ljava/util/Set;)V", "", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "", "()Z", "", "FlutterError", "(Ljava/lang/String;)V", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Ljava/util/Set;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DeeplinkHandlerInteractor implements IDeeplinkHandlerInteractor {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Set<XpFinanceDeepLink> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CustomerCache ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IDeeplinkCache IsEnabledMessageCompanion;

    @Inject
    public DeeplinkHandlerInteractor(IDeeplinkCache iDeeplinkCache, CustomerCache customerCache, Set<XpFinanceDeepLink> set) {
        Intrinsics.checkNotNullParameter(iDeeplinkCache, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(set, "");
        this.IsEnabledMessageCompanion = iDeeplinkCache;
        this.ColorUtilsCompanion = customerCache;
        this.IsEnabledMessage = set;
    }

    @Override // br.com.xpinc.deeplinkhandler.domain.IDeeplinkHandlerInteractor
    public final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean zWakelockPlusApiCompanion = this.ColorUtilsCompanion.WakelockPlusApiCompanion();
        int i4 = ColorUtils + 31;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zWakelockPlusApiCompanion;
    }

    @Override // br.com.xpinc.deeplinkhandler.domain.IDeeplinkHandlerInteractor
    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessageCompanion.ColorUtils(p0);
            int i3 = 12 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.IsEnabledMessageCompanion.ColorUtils(p0);
        }
        int i4 = IsEnabledMessageCompanion + 89;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.deeplinkhandler.domain.IDeeplinkHandlerInteractor
    public final XpFinanceDeepLink ColorUtilsCompanion(String p0) {
        Object obj;
        int i = 2 % 2;
        Iterator<T> it = this.IsEnabledMessage.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            int i2 = IsEnabledMessageCompanion + 3;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Object next = it.next();
            if (Intrinsics.areEqual(((XpFinanceDeepLink) next).FlutterError(), p0)) {
                int i4 = IsEnabledMessageCompanion + 3;
                int i5 = i4 % 128;
                ColorUtils = i5;
                int i6 = i4 % 2;
                int i7 = i5 + 43;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                obj = next;
                break;
            }
        }
        return (XpFinanceDeepLink) obj;
    }
}
