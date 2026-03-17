package br.com.xpinc.mobile.commons.flutter.facade.router;

import br.com.xpinc.mobile.facade.RouterChannel;
import com.microsoft.appcenter.analytics.ingestion.models.PageLog;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/router/RouterChannelImpl;", "Lbr/com/xpinc/mobile/facade/RouterChannel;", "<init>", "()V", "", "previousPage", "", "didPopPage", "(Ljava/lang/String;)V", PageLog.TYPE, "didNavigatePage", "deeplink", "openNativeiOSDeeplink"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RouterChannelImpl implements RouterChannel {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    @Inject
    public RouterChannelImpl() {
    }

    @Override // br.com.xpinc.mobile.facade.RouterChannel, br.com.xpinc.mobile.facade.BaseChannel
    public final String getChannelName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String channelName = RouterChannel.DefaultImpls.getChannelName(this);
        int i4 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 73 / 0;
        }
        return channelName;
    }

    @Override // br.com.xpinc.mobile.facade.RouterChannel
    public final void openNativeiOSDeeplink(String deeplink) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(deeplink, "");
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.facade.RouterChannel
    public final void didPopPage(String previousPage) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.facade.RouterChannel
    public final void didNavigatePage(String page) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(page, "");
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
