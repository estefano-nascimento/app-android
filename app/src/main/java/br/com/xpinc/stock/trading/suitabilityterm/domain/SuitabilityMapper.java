package br.com.xpinc.stock.trading.suitabilityterm.domain;

import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.trading.suitabilityterm.domain.model.OrderResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/trading/suitabilityterm/domain/SuitabilityMapper;", "", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p0", "<init>", "(Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SuitabilityMapper {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final RemoteConfigRepository IsEnabledMessageCompanion;

    public SuitabilityMapper(RemoteConfigRepository remoteConfigRepository) {
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.IsEnabledMessageCompanion = remoteConfigRepository;
    }

    private static final OrderResult FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNull(OrderResult.Success.INSTANCE, "");
            throw null;
        }
        OrderResult.Success success = OrderResult.Success.INSTANCE;
        Intrinsics.checkNotNull(success, "");
        return success;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003b A[PHI: r5
      0x003b: PHI (r5v2 rico.com.br.library.bull.socketsdk.connection.socket.error.SocketResponseException) = 
      (r5v1 rico.com.br.library.bull.socketsdk.connection.socket.error.SocketResponseException)
      (r5v9 rico.com.br.library.bull.socketsdk.connection.socket.error.SocketResponseException)
     binds: [B:13:0x0039, B:10:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004f A[PHI: r5
      0x004f: PHI (r5v6 rico.com.br.library.bull.socketsdk.connection.socket.error.SocketResponseException) = 
      (r5v1 rico.com.br.library.bull.socketsdk.connection.socket.error.SocketResponseException)
      (r5v9 rico.com.br.library.bull.socketsdk.connection.socket.error.SocketResponseException)
     binds: [B:13:0x0039, B:10:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.stock.trading.suitabilityterm.domain.model.OrderResult IsEnabledMessage(br.com.xpinc.stock.trading.suitabilityterm.domain.SuitabilityMapper r4, java.lang.Throwable r5) throws java.lang.Throwable {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            boolean r1 = r5 instanceof rico.com.br.library.bull.socketsdk.connection.socket.error.SocketResponseException
            r2 = 1
            r1 = r1 ^ r2
            r3 = 0
            if (r1 == r2) goto L14
            r1 = r5
            goto L15
        L14:
            r1 = r3
        L15:
            if (r1 == 0) goto L6f
            int r1 = br.com.xpinc.stock.trading.suitabilityterm.domain.SuitabilityMapper.IsEnabledMessage
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.suitabilityterm.domain.SuitabilityMapper.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L2f
            rico.com.br.library.bull.socketsdk.connection.socket.error.SocketResponseException r5 = (rico.com.br.library.bull.socketsdk.connection.socket.error.SocketResponseException) r5
            rico.com.br.library.bull.socketsdk.data.model.SocketResponseBase r1 = r5.ColorUtilsCompanion
            int r1 = r1.getCode()
            r2 = 84
            if (r1 != r2) goto L4f
            goto L3b
        L2f:
            rico.com.br.library.bull.socketsdk.connection.socket.error.SocketResponseException r5 = (rico.com.br.library.bull.socketsdk.connection.socket.error.SocketResponseException) r5
            rico.com.br.library.bull.socketsdk.data.model.SocketResponseBase r1 = r5.ColorUtilsCompanion
            int r1 = r1.getCode()
            r2 = -102(0xffffffffffffff9a, float:NaN)
            if (r1 != r2) goto L4f
        L3b:
            rico.com.br.library.bull.socketsdk.data.model.SocketResponseBase r5 = r5.ColorUtilsCompanion
            int r5 = r5.getCode()
            br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository r4 = r4.IsEnabledMessageCompanion
            java.lang.String r4 = r4.WakelockPlusApiCodec()
            br.com.xpinc.stock.trading.suitabilityterm.domain.model.OrderResult$SuitabilityError r1 = new br.com.xpinc.stock.trading.suitabilityterm.domain.model.OrderResult$SuitabilityError
            r1.<init>(r5, r4)
            br.com.xpinc.stock.trading.suitabilityterm.domain.model.OrderResult r1 = (br.com.xpinc.stock.trading.suitabilityterm.domain.model.OrderResult) r1
            goto L62
        L4f:
            rico.com.br.library.bull.socketsdk.data.model.SocketResponseBase r4 = r5.ColorUtilsCompanion
            int r4 = r4.getCode()
            rico.com.br.library.bull.socketsdk.data.model.SocketResponseBase r5 = r5.ColorUtilsCompanion
            java.lang.String r5 = r5.getCodeMsg()
            br.com.xpinc.stock.trading.suitabilityterm.domain.model.OrderResult$Error r1 = new br.com.xpinc.stock.trading.suitabilityterm.domain.model.OrderResult$Error
            r1.<init>(r4, r5)
            br.com.xpinc.stock.trading.suitabilityterm.domain.model.OrderResult r1 = (br.com.xpinc.stock.trading.suitabilityterm.domain.model.OrderResult) r1
        L62:
            int r4 = br.com.xpinc.stock.trading.suitabilityterm.domain.SuitabilityMapper.ColorUtils
            int r4 = r4 + 27
            int r5 = r4 % 128
            br.com.xpinc.stock.trading.suitabilityterm.domain.SuitabilityMapper.IsEnabledMessage = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L6e
            return r1
        L6e:
            throw r3
        L6f:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.suitabilityterm.domain.SuitabilityMapper.IsEnabledMessage(br.com.xpinc.stock.trading.suitabilityterm.domain.SuitabilityMapper, java.lang.Throwable):br.com.xpinc.stock.trading.suitabilityterm.domain.model.OrderResult");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/suitabilityterm/domain/SuitabilityMapper$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 101;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ OrderResult ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        OrderResult orderResultFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 125;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 70 / 0;
        }
        return orderResultFlutterError;
    }

    public static /* synthetic */ OrderResult ColorUtils(SuitabilityMapper suitabilityMapper, Throwable th) throws Throwable {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OrderResult orderResultIsEnabledMessage = IsEnabledMessage(suitabilityMapper, th);
        if (i3 != 0) {
            int i4 = 36 / 0;
        }
        int i5 = ColorUtils + 33;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return orderResultIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
