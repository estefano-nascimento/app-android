package br.com.xpinc.mobile.commons.flutter.facade.remoteconfig;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.facade.RemoteConfigChannel;
import io.flutter.plugins.firebase.crashlytics.Constants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/remoteconfig/RemoteConfigChannelImpl;", "Lbr/com/xpinc/mobile/facade/RemoteConfigChannel;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "remoteConfig", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "", Constants.KEY, "paramTypeDescription", "", "get", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RemoteConfigChannelImpl implements RemoteConfigChannel {
    public static final String BOOLEAN = "bool";
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String DOUBLE = "double";
    private static int FlutterError = 0;
    public static final String INT = "int";
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    public static final String STRING = "string";
    private final RemoteConfig remoteConfig;

    @Inject
    public RemoteConfigChannelImpl(RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.remoteConfig = remoteConfig;
    }

    @Override // br.com.xpinc.mobile.facade.RemoteConfigChannel, br.com.xpinc.mobile.facade.BaseChannel
    public final String getChannelName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String channelName = RemoteConfigChannel.DefaultImpls.getChannelName(this);
        int i4 = FlutterError + 43;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return channelName;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:106:?, code lost:
    
        return br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt.FlutterError().adapter(java.lang.Long.class).lenient().fromJson(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00f1, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(java.lang.Boolean.TYPE)) != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0106, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(java.lang.Boolean.TYPE)) != false) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0108, code lost:
    
        r8.IsEnabledMessageCompanion().getBoolean(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x011b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(java.lang.Long.TYPE)) == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0135, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(java.lang.Double.TYPE)) == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0137, code lost:
    
        r1 = br.com.xpinc.mobile.commons.flutter.facade.remoteconfig.RemoteConfigChannelImpl.IsEnabledMessageCompanion + 33;
        br.com.xpinc.mobile.commons.flutter.facade.remoteconfig.RemoteConfigChannelImpl.FlutterError = r1 % 128;
        r1 = r1 % 2;
        r8.IsEnabledMessageCompanion().getDouble(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0153, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(java.lang.String.class)) == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0155, code lost:
    
        r8.IsEnabledMessageCompanion().getString(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x015e, code lost:
    
        r7 = r8.IsEnabledMessageCompanion().getString(r7);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:?, code lost:
    
        return java.lang.Long.valueOf(r8.IsEnabledMessageCompanion().getLong(r7));
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:?, code lost:
    
        return null;
     */
    @Override // br.com.xpinc.mobile.facade.RemoteConfigChannel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object get(java.lang.String r7, java.lang.String r8) {
        /*
            Method dump skipped, instruction units count: 724
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.facade.remoteconfig.RemoteConfigChannelImpl.get(java.lang.String, java.lang.String):java.lang.Object");
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/remoteconfig/RemoteConfigChannelImpl$Companion;", "", "<init>", "()V", "", "STRING", "Ljava/lang/String;", "INT", "DOUBLE", "BOOLEAN"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 79;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
