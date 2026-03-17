package br.com.xpinc.stock.exchange.di;

import br.com.xpinc.mobile.commons.dynamiclink.domain.SelectedDynamicLinkEnvironmentImpl_Factory;
import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import br.com.xpinc.stock.commons.p000enum.PlatformBrand;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.logging.HttpLoggingInterceptor;
import rico.com.br.library.bull.socketsdk.BullSdk;
import rico.com.br.library.bull.socketsdk.connection.socket.config.MacAddressEnum;
import rico.com.br.library.bull.socketsdk.connection.socket.config.PlatformEnum;
import rico.com.br.library.bull.socketsdk.connection.socket.config.SocketConfig;
import rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider;
import rico.com.br.library.bull.socketsdk.data.model.CustomerConfig;
import rico.com.br.library.bull.socketsdk.data.model.Environment;
import rico.com.br.library.bull.socketsdk.data.model.SocketEnvironment;
import rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\t\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\u000eJ\u0017\u0010\t\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\r\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\r\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0015\u0010\u0014J'\u0010\u000b\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u000b\u0010\u001aJG\u0010\u0015\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u0015\u0010\"JG\u0010\u000b\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u000b\u0010\"J\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u000b\u0010$J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0015\u0010$J\u001f\u0010\u000b\u001a\u00020%2\u0006\u0010\u0005\u001a\u00020!2\u0006\u0010\u0007\u001a\u00020!H\u0007¢\u0006\u0004\b\u000b\u0010&"}, d2 = {"Lbr/com/xpinc/stock/exchange/di/SocketModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p0", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/StringValueProvider;", "p1", "Lrico/com/br/library/bull/socketsdk/data/model/WebSocketEnvironment;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;Lrico/com/br/library/bull/socketsdk/connection/socket/config/StringValueProvider;)Lrico/com/br/library/bull/socketsdk/data/model/WebSocketEnvironment;", "ColorUtils", "Lrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment;", "IsEnabledMessage", "(Lrico/com/br/library/bull/socketsdk/data/model/WebSocketEnvironment;)Lrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment;", "", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;)I", "Lokhttp3/logging/HttpLoggingInterceptor$Level;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;)Lokhttp3/logging/HttpLoggingInterceptor$Level;", "()I", "FlutterError", "", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "p2", "Lrico/com/br/library/bull/socketsdk/data/model/CustomerConfig;", "(ILjava/lang/String;Lbr/com/xpinc/mobile/commons/environment/Environments;)Lrico/com/br/library/bull/socketsdk/data/model/CustomerConfig;", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p3", "p4", "p5", "p6", "Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", "(Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;ILokhttp3/logging/HttpLoggingInterceptor$Level;ILrico/com/br/library/bull/socketsdk/data/model/SocketEnvironment;Lrico/com/br/library/bull/socketsdk/data/model/CustomerConfig;)Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "(Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;Lbr/com/xpinc/mobile/commons/environment/Environments;)Lrico/com/br/library/bull/socketsdk/connection/socket/config/StringValueProvider;", "Lrico/com/br/library/bull/socketsdk/BullSdk;", "(Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;Lrico/com/br/library/bull/socketsdk/connection/socket/config/SocketConfig;)Lrico/com/br/library/bull/socketsdk/BullSdk;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class SocketModule {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = ~(i7 | i4);
        int i9 = ~i4;
        int i10 = ~((~i5) | i9);
        int i11 = ~(i9 | i6);
        int i12 = i10 | i11;
        int i13 = (~(i5 | i7)) | i11 | i8;
        int i14 = i4 + i6 + i3 + ((-168536539) * i) + (1787681333 * i2);
        int i15 = i14 * i14;
        int i16 = ((-1349843359) * i4) + 1460535296 + ((-923239215) * i6) + ((-1716058528) * i8) + (i12 * (-1289454384)) + ((-1289454384) * i13) + (366215168 * i3) + (1604583424 * i) + (216268800 * i2) + (1778253824 * i15);
        int i17 = (i4 * (-925914073)) + 175428941 + (i6 * (-925912777)) + (i8 * (-864)) + (i12 * 432) + (i13 * 432) + (i3 * (-925913209)) + (i * 1252505731) + (i2 * 30625011) + (i15 * (-2030960640));
        return i16 + ((i17 * i17) * 899809280) != 1 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004d, code lost:
    
        if ((r1 % 2) != 0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004f, code lost:
    
        if (r5 == 2) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0052, code lost:
    
        if (r5 == 2) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0055, code lost:
    
        if (r5 == 3) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0079, code lost:
    
        return new rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment(r6, 443, "quote", rico.com.br.library.bull.socketsdk.data.model.SocketEnvironment.ChannelType.QUOTE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:?, code lost:
    
        return rico.com.br.library.bull.socketsdk.data.model.Environment.WebSocket.INSTANCE.getQUOTE_PROD();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return rico.com.br.library.bull.socketsdk.data.model.Environment.WebSocket.INSTANCE.getDEV();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:?, code lost:
    
        return new rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment(r6, 443, "Corporate.Platforms.Hub/Quote?ListenerName=MainWS", rico.com.br.library.bull.socketsdk.data.model.SocketEnvironment.ChannelType.QUOTE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0028, code lost:
    
        if (r5 != 0) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0042, code lost:
    
        if (r5 != 1) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0044, code lost:
    
        r1 = br.com.xpinc.stock.exchange.di.SocketModule.IsEnabledMessage + 27;
        br.com.xpinc.stock.exchange.di.SocketModule.IsEnabledMessageCompanion = r1 % 128;
     */
    @dagger.Provides
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment ColorUtilsCompanion(br.com.xpinc.mobile.commons.environment.SelectedEnvironment r5, rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider r6) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.exchange.di.SocketModule.IsEnabledMessageCompanion
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.di.SocketModule.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 443(0x1bb, float:6.21E-43)
            java.lang.String r3 = ""
            if (r1 == 0) goto L2b
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            br.com.xpinc.mobile.commons.environment.Environments r5 = r5.IsEnabledMessageCompanion()
            br.com.xpinc.mobile.commons.environment.EnvironmentType r5 = r5.ToggleMessage()
            int[] r1 = br.com.xpinc.stock.exchange.di.SocketModule.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r5 = r1[r5]
            if (r5 == 0) goto L6f
            goto L44
        L2b:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
            br.com.xpinc.mobile.commons.environment.Environments r5 = r5.IsEnabledMessageCompanion()
            br.com.xpinc.mobile.commons.environment.EnvironmentType r5 = r5.ToggleMessage()
            int[] r1 = br.com.xpinc.stock.exchange.di.SocketModule.WhenMappings.$EnumSwitchMapping$0
            int r5 = r5.ordinal()
            r5 = r1[r5]
            r1 = 1
            if (r5 == r1) goto L6f
        L44:
            int r1 = br.com.xpinc.stock.exchange.di.SocketModule.IsEnabledMessage
            int r1 = r1 + 27
            int r3 = r1 % 128
            br.com.xpinc.stock.exchange.di.SocketModule.IsEnabledMessageCompanion = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L52
            if (r5 == r0) goto L65
            goto L54
        L52:
            if (r5 == r0) goto L65
        L54:
            r6 = 3
            if (r5 == r6) goto L5e
            rico.com.br.library.bull.socketsdk.data.model.Environment$WebSocket r5 = rico.com.br.library.bull.socketsdk.data.model.Environment.WebSocket.INSTANCE
            rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment r5 = r5.getQUOTE_PROD()
            goto L79
        L5e:
            rico.com.br.library.bull.socketsdk.data.model.Environment$WebSocket r5 = rico.com.br.library.bull.socketsdk.data.model.Environment.WebSocket.INSTANCE
            rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment r5 = r5.getDEV()
            goto L79
        L65:
            rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment r5 = new rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment
            java.lang.String r0 = "Corporate.Platforms.Hub/Quote?ListenerName=MainWS"
            rico.com.br.library.bull.socketsdk.data.model.SocketEnvironment$ChannelType r1 = rico.com.br.library.bull.socketsdk.data.model.SocketEnvironment.ChannelType.QUOTE
            r5.<init>(r6, r2, r0, r1)
            goto L79
        L6f:
            rico.com.br.library.bull.socketsdk.data.model.SocketEnvironment$ChannelType r5 = rico.com.br.library.bull.socketsdk.data.model.SocketEnvironment.ChannelType.QUOTE
            rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment r0 = new rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment
            java.lang.String r1 = "quote"
            r0.<init>(r6, r2, r1, r5)
            r5 = r0
        L79:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.di.SocketModule.ColorUtilsCompanion(br.com.xpinc.mobile.commons.environment.SelectedEnvironment, rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider):rico.com.br.library.bull.socketsdk.data.model.WebSocketEnvironment");
    }

    @Provides
    public final WebSocketEnvironment ColorUtils(SelectedEnvironment p0, StringValueProvider p1) {
        WebSocketEnvironment webSocketEnvironment;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        int i2 = WhenMappings.$EnumSwitchMapping$0[p0.IsEnabledMessageCompanion().ToggleMessage().ordinal()];
        if (i2 != 1) {
            int i3 = IsEnabledMessageCompanion + 33;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0 ? i2 == 2 : i2 == 3) {
                webSocketEnvironment = new WebSocketEnvironment(p1, 443, "Corporate.Platforms.Hub/Trade?ListenerName=MainWS", SocketEnvironment.ChannelType.TRADE);
                int i4 = IsEnabledMessage + 93;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            } else {
                webSocketEnvironment = i2 != 3 ? Environment.WebSocket.INSTANCE.getTRADE_PROD() : Environment.WebSocket.INSTANCE.getDEV();
            }
        } else {
            webSocketEnvironment = new WebSocketEnvironment(p1, 443, "trade", SocketEnvironment.ChannelType.TRADE);
        }
        int i6 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return webSocketEnvironment;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    public final SocketEnvironment IsEnabledMessage(WebSocketEnvironment p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        WebSocketEnvironment webSocketEnvironment = p0;
        int i4 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return webSocketEnvironment;
    }

    @Provides
    public final SocketEnvironment ColorUtilsCompanion(WebSocketEnvironment p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        WebSocketEnvironment webSocketEnvironment = p0;
        int i3 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return webSocketEnvironment;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
    @dagger.Provides
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int ColorUtilsCompanion(br.com.xpinc.mobile.commons.environment.SelectedEnvironment r4) {
        /*
            r3 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.exchange.di.SocketModule.IsEnabledMessage
            int r1 = r1 + 59
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.di.SocketModule.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            br.com.xpinc.mobile.commons.environment.Environments r4 = r4.IsEnabledMessageCompanion()
            br.com.xpinc.mobile.commons.environment.EnvironmentType r4 = r4.ToggleMessage()
            br.com.xpinc.mobile.commons.environment.EnvironmentType r1 = br.com.xpinc.mobile.commons.environment.EnvironmentType.ColorUtils
            r2 = 41
            int r2 = r2 / 0
            if (r4 == r1) goto L35
            goto L33
        L24:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            br.com.xpinc.mobile.commons.environment.Environments r4 = r4.IsEnabledMessageCompanion()
            br.com.xpinc.mobile.commons.environment.EnvironmentType r4 = r4.ToggleMessage()
            br.com.xpinc.mobile.commons.environment.EnvironmentType r1 = br.com.xpinc.mobile.commons.environment.EnvironmentType.ColorUtils
            if (r4 == r1) goto L35
        L33:
            r4 = 1
            goto L37
        L35:
            r4 = 9
        L37:
            int r1 = br.com.xpinc.stock.exchange.di.SocketModule.IsEnabledMessage
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.di.SocketModule.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.di.SocketModule.ColorUtilsCompanion(br.com.xpinc.mobile.commons.environment.SelectedEnvironment):int");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SelectedEnvironment selectedEnvironment = (SelectedEnvironment) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(selectedEnvironment, "");
        if (selectedEnvironment.IsEnabledMessageCompanion().ToggleMessage() == EnvironmentType.ColorUtils) {
            return HttpLoggingInterceptor.Level.NONE;
        }
        int i4 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return HttpLoggingInterceptor.Level.BODY;
        }
        HttpLoggingInterceptor.Level level = HttpLoggingInterceptor.Level.BODY;
        throw null;
    }

    @Provides
    public final CustomerConfig ColorUtils(int p0, String p1, Environments p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            PlatformBrand.Companion companion = PlatformBrand.INSTANCE;
            PlatformBrand.Companion.FlutterError(p2);
            PlatformBrand platformBrand = PlatformBrand.IsEnabledMessageCompanion;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        PlatformBrand.Companion companion2 = PlatformBrand.INSTANCE;
        if (PlatformBrand.Companion.FlutterError(p2) == PlatformBrand.IsEnabledMessageCompanion) {
            return new CustomerConfig(p0, MacAddressEnum.ColorUtils, PlatformEnum.ColorUtils, p1, 0, false, 48, null);
        }
        CustomerConfig customerConfig = new CustomerConfig(p0, null, PlatformEnum.IsEnabledMessageCompanion, p1, 0, false, 50, null);
        int i3 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return customerConfig;
    }

    @Provides
    public final SocketConfig FlutterError(final UserSessionManager p0, final BearerProviderSession p1, int p2, HttpLoggingInterceptor.Level p3, int p4, SocketEnvironment p5, CustomerConfig p6) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p3, "");
        Intrinsics.checkNotNullParameter(p5, "");
        Intrinsics.checkNotNullParameter(p6, "");
        SocketConfig socketConfig = new SocketConfig(p4, 0L, p5, 0L, 0L, p2, p3, p6, new StringValueProvider() { // from class: br.com.xpinc.stock.exchange.di.SocketModule$provideConfigQuote$1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider
            public final String IsEnabledMessage() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 25;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    return p1.FlutterError();
                }
                p1.FlutterError();
                throw null;
            }
        }, new StringValueProvider() { // from class: br.com.xpinc.stock.exchange.di.SocketModule$provideConfigQuote$2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider
            public final String IsEnabledMessage() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    p0.ColorUtilsCompanion();
                    throw null;
                }
                String strColorUtilsCompanion = p0.ColorUtilsCompanion();
                int i4 = FlutterError + 99;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return strColorUtilsCompanion;
            }
        }, 26, null);
        int i2 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return socketConfig;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final UserSessionManager userSessionManager = (UserSessionManager) objArr[1];
        final BearerProviderSession bearerProviderSession = (BearerProviderSession) objArr[2];
        int iIntValue = ((Number) objArr[3]).intValue();
        HttpLoggingInterceptor.Level level = (HttpLoggingInterceptor.Level) objArr[4];
        int iIntValue2 = ((Number) objArr[5]).intValue();
        SocketEnvironment socketEnvironment = (SocketEnvironment) objArr[6];
        CustomerConfig customerConfig = (CustomerConfig) objArr[7];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(userSessionManager, "");
        Intrinsics.checkNotNullParameter(bearerProviderSession, "");
        Intrinsics.checkNotNullParameter(level, "");
        Intrinsics.checkNotNullParameter(socketEnvironment, "");
        Intrinsics.checkNotNullParameter(customerConfig, "");
        SocketConfig socketConfig = new SocketConfig(iIntValue2, 0L, socketEnvironment, 0L, 0L, iIntValue, level, customerConfig, new StringValueProvider() { // from class: br.com.xpinc.stock.exchange.di.SocketModule$provideConfigTrade$1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider
            public final String IsEnabledMessage() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return bearerProviderSession.FlutterError();
                }
                bearerProviderSession.FlutterError();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }, new StringValueProvider() { // from class: br.com.xpinc.stock.exchange.di.SocketModule$provideConfigTrade$2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // rico.com.br.library.bull.socketsdk.connection.socket.config.StringValueProvider
            public final String IsEnabledMessage() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 67;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                String strColorUtilsCompanion = userSessionManager.ColorUtilsCompanion();
                int i5 = ColorUtils + 121;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return strColorUtilsCompanion;
            }
        }, 26, null);
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return socketConfig;
    }

    @Provides
    public final StringValueProvider ColorUtils(RemoteConfigRepository p0, Environments p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        WebSocketQuoteUrl webSocketQuoteUrl = new WebSocketQuoteUrl(p0, p1);
        int i2 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return webSocketQuoteUrl;
        }
        throw null;
    }

    @Provides
    public final StringValueProvider FlutterError(RemoteConfigRepository p0, Environments p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        WebSocketTradeUrl webSocketTradeUrl = new WebSocketTradeUrl(p0, p1);
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return webSocketTradeUrl;
    }

    @Provides
    public final BullSdk ColorUtils(SocketConfig p0, SocketConfig p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        BullSdk bullSdk = new BullSdk(p0, p1);
        int i2 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return bullSdk;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    public final int FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return -1;
        }
        throw null;
    }

    @Provides
    public final HttpLoggingInterceptor.Level IsEnabledMessageCompanion(SelectedEnvironment p0) {
        Object[] objArr = {this, p0};
        return (HttpLoggingInterceptor.Level) FlutterError(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -1564450676, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 1564450676, objArr);
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[EnvironmentType.values().length];
            try {
                iArr[EnvironmentType.ColorUtils.ordinal()] = 1;
                int i = IsEnabledMessageCompanion + 63;
                FlutterError = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnvironmentType.ColorUtilsCompanion.ordinal()] = 2;
                int i3 = IsEnabledMessageCompanion + 79;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 3 / 5;
                } else {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnvironmentType.IsEnabledMessage.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Provides
    public final int IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2 == 0 ? 89 : 9;
        int i5 = i2 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        throw null;
    }

    @Provides
    public final SocketConfig ColorUtils(UserSessionManager p0, BearerProviderSession p1, int p2, HttpLoggingInterceptor.Level p3, int p4, SocketEnvironment p5, CustomerConfig p6) {
        Object[] objArr = {this, p0, p1, Integer.valueOf(p2), p3, Integer.valueOf(p4), p5, p6};
        return (SocketConfig) FlutterError(SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), -220423155, SelectedDynamicLinkEnvironmentImpl_Factory.IsEnabledMessage(), 220423156, objArr);
    }
}
