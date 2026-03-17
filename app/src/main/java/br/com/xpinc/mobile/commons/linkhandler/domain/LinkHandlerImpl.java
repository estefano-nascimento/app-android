package br.com.xpinc.mobile.commons.linkhandler.domain;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.flutter.deeplink.FlutterDeeplinkHandlerImpl;
import br.com.xpinc.mobile.commons.linkhandler.OptionsLink;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import java.util.Iterator;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB,\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0011\u0010\t\u001a\r\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0015\u001a\t\u0018\u00010\u0007¢\u0006\u0002\b\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u001f\u0010\u0018\u001a\r\u0012\t\u0012\u00070\u0007¢\u0006\u0002\b\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001e"}, d2 = {"Lbr/com/xpinc/mobile/commons/linkhandler/domain/LinkHandlerImpl;", "Lbr/com/xpinc/mobile/commons/linkhandler/domain/LinkHandler;", "Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "", "Lbr/com/xpinc/mobile/commons/linkhandler/OptionsLink;", "Lkotlin/jvm/JvmSuppressWildcards;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Ljava/util/Set;)V", "Landroid/app/Activity;", "", "FlutterError", "(Landroid/app/Activity;)V", "Landroid/net/Uri;", "", "IsEnabledMessageCompanion", "(Landroid/app/Activity;Landroid/net/Uri;Z)V", "", "ColorUtils", "(Landroid/app/Activity;Ljava/lang/String;)V", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/linkhandler/OptionsLink;", "ColorUtilsCompanion", "()Z", "IsEnabledMessage", "(Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/commons/cache/deeplink/IDeeplinkCache;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Ljava/util/Set;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LinkHandlerImpl implements LinkHandler {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CustomerCache IsEnabledMessageCompanion;
    private final IDeeplinkCache IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Set<OptionsLink> ColorUtilsCompanion;

    @Inject
    public LinkHandlerImpl(IDeeplinkCache iDeeplinkCache, CustomerCache customerCache, Set<OptionsLink> set) {
        Intrinsics.checkNotNullParameter(iDeeplinkCache, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(set, "");
        this.IsEnabledMessage = iDeeplinkCache;
        this.IsEnabledMessageCompanion = customerCache;
        this.ColorUtilsCompanion = set;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.domain.LinkHandler
    public final void FlutterError(Activity p0) {
        Uri data;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intent intent = p0.getIntent();
        if (intent == null || (data = intent.getData()) == null) {
            return;
        }
        int i4 = WakelockPlusApi + 11;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            IsEnabledMessageCompanion(p0, data, Boolean.parseBoolean(data.getQueryParameter(FlutterDeeplinkHandlerImpl.ARG_IS_INTERNAL_DEEPLINK)));
            return;
        }
        IsEnabledMessageCompanion(p0, data, Boolean.parseBoolean(data.getQueryParameter(FlutterDeeplinkHandlerImpl.ARG_IS_INTERNAL_DEEPLINK)));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(android.app.Activity r8, android.net.Uri r9, boolean r10) {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.linkhandler.domain.LinkHandlerImpl.ToggleMessage
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.linkhandler.domain.LinkHandlerImpl.WakelockPlusApi = r2
            int r1 = r1 % r0
            java.lang.String r1 = r9.toString()
            java.lang.String r2 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.String r2 = r9.getPath()
            br.com.xpinc.mobile.commons.linkhandler.OptionsLink r2 = r7.ColorUtils(r2)
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L5a
            boolean r5 = r2.ColorUtils()
            if (r5 == 0) goto L42
            int r5 = br.com.xpinc.mobile.commons.linkhandler.domain.LinkHandlerImpl.ToggleMessage
            int r5 = r5 + 59
            int r6 = r5 % 128
            br.com.xpinc.mobile.commons.linkhandler.domain.LinkHandlerImpl.WakelockPlusApi = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L3e
            boolean r5 = r7.ColorUtilsCompanion()
            if (r5 != 0) goto L42
            r7.ColorUtils(r8, r1)
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            goto L58
        L3e:
            r7.ColorUtilsCompanion()
            throw r4
        L42:
            boolean r5 = r2.ColorUtilsCompanion()
            if (r5 == 0) goto L51
            if (r10 == r3) goto L51
            r10 = r8
            android.content.Context r10 = (android.content.Context) r10
            r2.ColorUtils(r10, r9)
            goto L57
        L51:
            r10 = r8
            android.content.Context r10 = (android.content.Context) r10
            r2.ColorUtils(r10, r9)
        L57:
            r9 = r4
        L58:
            if (r9 != 0) goto L77
        L5a:
            r9 = r7
            br.com.xpinc.mobile.commons.linkhandler.domain.LinkHandlerImpl r9 = (br.com.xpinc.mobile.commons.linkhandler.domain.LinkHandlerImpl) r9
            boolean r9 = r7.ColorUtilsCompanion()
            r9 = r9 ^ r3
            if (r9 == 0) goto L77
            int r9 = br.com.xpinc.mobile.commons.linkhandler.domain.LinkHandlerImpl.WakelockPlusApi
            int r9 = r9 + 91
            int r10 = r9 % 128
            br.com.xpinc.mobile.commons.linkhandler.domain.LinkHandlerImpl.ToggleMessage = r10
            int r9 = r9 % r0
            r7.ColorUtils(r8, r1)
            if (r9 == 0) goto L73
            goto L77
        L73:
            r4.hashCode()
            throw r4
        L77:
            int r8 = br.com.xpinc.mobile.commons.linkhandler.domain.LinkHandlerImpl.WakelockPlusApi
            int r8 = r8 + 15
            int r9 = r8 % 128
            br.com.xpinc.mobile.commons.linkhandler.domain.LinkHandlerImpl.ToggleMessage = r9
            int r8 = r8 % r0
            if (r8 != 0) goto L86
            r8 = 61
            int r8 = r8 / 0
        L86:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.linkhandler.domain.LinkHandlerImpl.IsEnabledMessageCompanion(android.app.Activity, android.net.Uri, boolean):void");
    }

    private final void ColorUtils(Activity p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 23;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(p1);
        Activity activity = p0;
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.FlutterError(activity, FlutterDeeplinkHandlerImpl.SPLASH_DEEP_LINK)), activity);
        p0.finish();
        int i4 = ToggleMessage + 57;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.WakelockPlusApiCompanion();
            throw null;
        }
        boolean zWakelockPlusApiCompanion = this.IsEnabledMessageCompanion.WakelockPlusApiCompanion();
        int i3 = ToggleMessage + 67;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return zWakelockPlusApiCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 43;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage.ColorUtils(p0);
        int i4 = ToggleMessage + 59;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/linkhandler/domain/LinkHandlerImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final OptionsLink ColorUtils(String p0) {
        Object next;
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Iterator<T> it = this.ColorUtilsCompanion.iterator();
        int i4 = WakelockPlusApi + 113;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            int i6 = WakelockPlusApi + 37;
            ToggleMessage = i6 % 128;
            if (i6 % 2 == 0) {
                next = it.next();
                int i7 = 72 / 0;
                if (Intrinsics.areEqual(((OptionsLink) next).IsEnabledMessage(), p0)) {
                    break;
                }
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((OptionsLink) next).IsEnabledMessage(), p0)) {
                    break;
                }
            }
        }
        return (OptionsLink) next;
    }

    static {
        int i = ColorUtilsCompanion + 117;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
