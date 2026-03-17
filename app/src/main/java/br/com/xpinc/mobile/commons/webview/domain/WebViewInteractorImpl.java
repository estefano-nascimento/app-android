package br.com.xpinc.mobile.commons.webview.domain;

import android.net.Uri;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.commons.webview.component.model.WebViewRequest;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/webview/domain/WebViewInteractorImpl;", "Lbr/com/xpinc/mobile/commons/webview/domain/WebViewInteractor;", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;)V", "Landroid/net/Uri;", "Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewRequest;", "IsEnabledMessage", "(Landroid/net/Uri;)Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewRequest;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WebViewInteractorImpl implements WebViewInteractor {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final BearerProviderSession IsEnabledMessageCompanion;

    @Inject
    public WebViewInteractorImpl(BearerProviderSession bearerProviderSession) {
        Intrinsics.checkNotNullParameter(bearerProviderSession, "");
        this.IsEnabledMessageCompanion = bearerProviderSession;
    }

    @Override // br.com.xpinc.mobile.commons.webview.domain.WebViewInteractor
    public final WebViewRequest IsEnabledMessage(Uri p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        String str = "";
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.getQueryParameter("url");
            p0.getQueryParameter("title");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        String queryParameter = p0.getQueryParameter("url");
        String queryParameter2 = p0.getQueryParameter("title");
        if (queryParameter2 == null) {
            int i3 = ColorUtils + 121;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            str = queryParameter2;
        }
        return new WebViewRequest(queryParameter, str, this.IsEnabledMessageCompanion.FlutterError());
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/webview/domain/WebViewInteractorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessage + 77;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
