package br.com.xpinc.mobile.commons.deeplink.domain;

import android.net.Uri;
import br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache;
import br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB,\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0011\u0010\t\u001a\r\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u000e\u0010\u0011J\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0016J\u0017\u0010\u000e\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0019R\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001bR\u001f\u0010\u001c\u001a\r\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/mobile/commons/deeplink/domain/BaseDeeplinkUseCaseImpl;", "Lbr/com/xpinc/mobile/commons/deeplink/domain/BaseDeeplinkUseCase;", "Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "", "Lbr/com/xpinc/mobile/commons/deeplink/domain/BaseDeeplinkRouteModel;", "Lkotlin/jvm/JvmSuppressWildcards;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Ljava/util/Set;)V", "Landroid/net/Uri;", "", "FlutterError", "(Landroid/net/Uri;)Ljava/lang/String;", "", "(Ljava/lang/String;Z)Ljava/lang/String;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/deeplink/domain/BaseDeeplinkRouteModel;", "ColorUtilsCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "()Z", "", "(Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "IsEnabledMessage", "Ljava/util/Set;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BaseDeeplinkUseCaseImpl implements BaseDeeplinkUseCase {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IDeeplinkCache ColorUtils;
    private final CustomerCache FlutterError;
    private final Set<BaseDeeplinkRouteModel> IsEnabledMessage;

    @Inject
    public BaseDeeplinkUseCaseImpl(IDeeplinkCache iDeeplinkCache, CustomerCache customerCache, Set<BaseDeeplinkRouteModel> set) {
        Intrinsics.checkNotNullParameter(iDeeplinkCache, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(set, "");
        this.ColorUtils = iDeeplinkCache;
        this.FlutterError = customerCache;
        this.IsEnabledMessage = set;
    }

    @Override // br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkUseCase
    public final String FlutterError(Uri p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            IsEnabledMessageCompanion(p0.getPath());
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        BaseDeeplinkRouteModel baseDeeplinkRouteModelIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0.getPath());
        if (baseDeeplinkRouteModelIsEnabledMessageCompanion == null) {
            return FlutterDeeplinkHandlerImpl.SPLASH_DEEP_LINK;
        }
        String string = p0.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        String strFlutterError = FlutterError(string, baseDeeplinkRouteModelIsEnabledMessageCompanion.FlutterError());
        int i3 = ToggleMessage + 29;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return strFlutterError;
    }

    private final String FlutterError(String p0, boolean p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (!(!p1) && !ColorUtilsCompanion()) {
            FlutterError(strColorUtilsCompanion);
            strColorUtilsCompanion = FlutterDeeplinkHandlerImpl.SPLASH_DEEP_LINK;
        }
        int i4 = ToggleMessageCompanion + 59;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    private static String ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        String strReplace$default = StringsKt.replace$default(p0, "base-one-link/", "", false, 4, (Object) null);
        int i4 = ToggleMessageCompanion + 95;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return strReplace$default;
    }

    private final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zWakelockPlusApiCompanion = this.FlutterError.WakelockPlusApiCompanion();
        int i4 = ToggleMessage + 85;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zWakelockPlusApiCompanion;
    }

    private final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.ColorUtils(p0);
        int i4 = ToggleMessageCompanion + 59;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/deeplink/domain/BaseDeeplinkUseCaseImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        return (br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkRouteModel) r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkRouteModel IsEnabledMessageCompanion(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            java.util.Set<br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkRouteModel> r1 = r6.IsEnabledMessage
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        Lb:
            boolean r2 = r1.hasNext()
            r3 = 0
            if (r2 == 0) goto L3f
            int r2 = br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkUseCaseImpl.ToggleMessageCompanion
            int r2 = r2 + 115
            int r4 = r2 % 128
            br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkUseCaseImpl.ToggleMessage = r4
            int r2 = r2 % r0
            java.lang.Object r2 = r1.next()
            r4 = r2
            br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkRouteModel r4 = (br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkRouteModel) r4
            java.lang.String r4 = r4.ColorUtilsCompanion()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r7)
            r5 = 1
            if (r4 == r5) goto L2e
            goto Lb
        L2e:
            int r7 = br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkUseCaseImpl.ToggleMessageCompanion
            int r7 = r7 + 31
            int r1 = r7 % 128
            br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkUseCaseImpl.ToggleMessage = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L3b
            r3 = r2
            goto L3f
        L3b:
            r3.hashCode()
            throw r3
        L3f:
            br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkRouteModel r3 = (br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkRouteModel) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkUseCaseImpl.IsEnabledMessageCompanion(java.lang.String):br.com.xpinc.mobile.commons.deeplink.domain.BaseDeeplinkRouteModel");
    }

    static {
        int i = ColorUtils + 49;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 83 / 0;
        }
    }
}
