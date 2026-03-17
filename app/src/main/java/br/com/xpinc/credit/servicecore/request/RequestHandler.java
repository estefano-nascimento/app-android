package br.com.xpinc.credit.servicecore.request;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u0000 \u0003*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0003"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RequestHandler;", "T", "", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RequestHandler<T> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    private static final RestfulRequestUnwrapper IsEnabledMessage() {
        int i = 2 % 2;
        RestfulRequestUnwrapper restfulRequestUnwrapper = new RestfulRequestUnwrapper();
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return restfulRequestUnwrapper;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/servicecore/request/RequestHandler$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 59;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ RestfulRequestUnwrapper ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        RestfulRequestUnwrapper restfulRequestUnwrapperIsEnabledMessage = IsEnabledMessage();
        int i3 = FlutterError + 115;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return restfulRequestUnwrapperIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }
}
