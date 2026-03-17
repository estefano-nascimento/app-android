package br.com.xp.push.pendingItem.fragments.html.domain;

import br.com.xp.push.pendingItem.fragments.html.domain.HtmlViewContract;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import com.google.common.net.HttpHeaders;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewInteractor;", "Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract$IInteractor;", "", "p0", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p1", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;)V", "Lkotlin/Pair;", "IsEnabledMessageCompanion", "()Lkotlin/Pair;", "IsEnabledMessage", "ColorUtilsCompanion", "Ljava/lang/String;", "FlutterError", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HtmlViewInteractor implements HtmlViewContract.IInteractor {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String FlutterError;
    private final BearerProviderSession IsEnabledMessage;

    @Inject
    public HtmlViewInteractor(@Named(IsEnabledMessage = "SubscriptionKey") String str, BearerProviderSession bearerProviderSession) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bearerProviderSession, "");
        this.FlutterError = str;
        this.IsEnabledMessage = bearerProviderSession;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewInteractor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xp.push.pendingItem.fragments.html.domain.HtmlViewContract.IInteractor
    public final Pair<String, String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Pair<String, String> pair = new Pair<>("Ocp-Apim-Subscription-Key", this.FlutterError);
        int i2 = ToggleMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pair;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.push.pendingItem.fragments.html.domain.HtmlViewContract.IInteractor
    public final Pair<String, String> IsEnabledMessage() {
        int i = 2 % 2;
        String strFlutterError = this.IsEnabledMessage.FlutterError();
        StringBuilder sb = new StringBuilder("Bearer ");
        sb.append(strFlutterError);
        Pair<String, String> pair = new Pair<>(HttpHeaders.AUTHORIZATION, sb.toString());
        int i2 = ToggleMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pair;
    }

    static {
        int i = ColorUtils + 63;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
