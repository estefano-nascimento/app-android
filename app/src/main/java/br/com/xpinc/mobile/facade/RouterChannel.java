package br.com.xpinc.mobile.facade;

import com.microsoft.appcenter.analytics.ingestion.models.PageLog;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\u0006J\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/facade/RouterChannel;", "Lbr/com/xpinc/mobile/facade/BaseChannel;", "", PageLog.TYPE, "", "didNavigatePage", "(Ljava/lang/String;)V", "previousPage", "didPopPage", "getChannelName", "()Ljava/lang/String;", "deeplink", "openNativeiOSDeeplink"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface RouterChannel extends BaseChannel {
    void didNavigatePage(String page);

    void didPopPage(String previousPage);

    @Override // br.com.xpinc.mobile.facade.BaseChannel
    String getChannelName();

    void openNativeiOSDeeplink(String deeplink);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        public static String getChannelName(RouterChannel routerChannel) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 117;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 93;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return "xpinc.flutter.facade/router";
            }
            throw null;
        }
    }
}
