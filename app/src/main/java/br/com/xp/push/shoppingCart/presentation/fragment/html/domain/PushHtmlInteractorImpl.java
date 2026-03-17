package br.com.xp.push.shoppingCart.presentation.fragment.html.domain;

import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import com.google.common.net.HttpHeaders;
import java.util.HashMap;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\bj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/html/domain/PushHtmlInteractorImpl;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/html/domain/PushHtmlInteractor;", "", "p0", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p1", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;)V", "Ljava/util/HashMap;", "Lkotlin/collections/IsEnabledMessage;", "IsEnabledMessageCompanion", "()Ljava/util/HashMap;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "FlutterError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushHtmlInteractorImpl implements PushHtmlInteractor {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private final String ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final BearerProviderSession FlutterError;

    @Inject
    public PushHtmlInteractorImpl(@Named(IsEnabledMessage = "SubscriptionKey") String str, BearerProviderSession bearerProviderSession) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(bearerProviderSession, "");
        this.ColorUtils = str;
        this.FlutterError = bearerProviderSession;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/html/domain/PushHtmlInteractorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xp.push.shoppingCart.presentation.fragment.html.domain.PushHtmlInteractor
    public final HashMap<String, String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Pair pair = TuplesKt.to("Ocp-Apim-Subscription-Key", this.ColorUtils);
        String strFlutterError = this.FlutterError.FlutterError();
        StringBuilder sb = new StringBuilder("Bearer ");
        sb.append(strFlutterError);
        HashMap<String, String> mapHashMapOf = MapsKt.hashMapOf(pair, TuplesKt.to(HttpHeaders.AUTHORIZATION, sb.toString()));
        int i2 = IsEnabledMessageCompanion + 45;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return mapHashMapOf;
    }

    static {
        int i = ColorUtilsCompanion + 37;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            int i2 = 43 / 0;
        }
    }
}
