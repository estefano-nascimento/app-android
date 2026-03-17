package br.com.xpinc.mobile.commons.network.ret;

import android.net.Uri;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.network.crypto.XPCipher;
import br.com.xpinc.mobile.commons.network.ret.model.RemoteEndpointToggleListModel;
import br.com.xpinc.mobile.commons.network.ret.model.RemoteEndpointToggleModel;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000b\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\u00188CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0019R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001b"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/ret/RemoteEndpointToggleImpl;", "Lbr/com/xpinc/mobile/commons/network/ret/RemoteEndpointToggle;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p0", "Lbr/com/xpinc/mobile/commons/network/crypto/XPCipher;", "p1", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Lbr/com/xpinc/mobile/commons/network/crypto/XPCipher;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "", "IsEnabledMessage", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/net/Uri;", "IsEnabledMessageCompanion", "(Landroid/net/Uri;)Ljava/lang/String;", "", "ColorUtils", "()V", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "FlutterError", "Lbr/com/xpinc/mobile/commons/network/crypto/XPCipher;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "", "()Z", "Lbr/com/xpinc/mobile/commons/network/ret/model/RemoteEndpointToggleListModel;", "Lbr/com/xpinc/mobile/commons/network/ret/model/RemoteEndpointToggleListModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RemoteEndpointToggleImpl implements RemoteEndpointToggle {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RemoteConfig IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IReporter FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final XPCipher ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private RemoteEndpointToggleListModel ColorUtils;

    @Inject
    public RemoteEndpointToggleImpl(RemoteConfig remoteConfig, XPCipher xPCipher, IReporter iReporter) {
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        Intrinsics.checkNotNullParameter(xPCipher, "");
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.IsEnabledMessageCompanion = remoteConfig;
        this.ColorUtilsCompanion = xPCipher;
        this.FlutterError = iReporter;
    }

    private final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        RemoteConfig remoteConfig = this.IsEnabledMessageCompanion;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        Object objFromJson = null;
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            int i4 = Messages_gKt + 121;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("isRemoteEndpointsToggleEnabled"));
                objFromJson.hashCode();
                throw null;
            }
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("isRemoteEndpointsToggleEnabled"));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            remoteConfig.IsEnabledMessageCompanion().getLong("isRemoteEndpointsToggleEnabled");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            int i5 = Messages_gKt + 93;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            remoteConfig.IsEnabledMessageCompanion().getDouble("isRemoteEndpointsToggleEnabled");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            int i7 = Messages_gKt + 25;
            WakelockPlusApiCompanion = i7 % 128;
            int i8 = i7 % 2;
            remoteConfig.IsEnabledMessageCompanion().getString("isRemoteEndpointsToggleEnabled");
        } else {
            try {
                String string = remoteConfig.IsEnabledMessageCompanion().getString("isRemoteEndpointsToggleEnabled");
                Intrinsics.checkNotNullExpressionValue(string, "");
                objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
            } catch (Exception unused) {
            }
        }
        Boolean bool = (Boolean) objFromJson;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // br.com.xpinc.mobile.commons.network.ret.RemoteEndpointToggle
    public final String IsEnabledMessage(String p0) {
        Map<String, RemoteEndpointToggleModel> endpoints;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        try {
            IsEnabledMessage();
            if (!IsEnabledMessage()) {
                return p0;
            }
            ColorUtils();
            RemoteEndpointToggleListModel remoteEndpointToggleListModel = this.ColorUtils;
            Object obj = null;
            if (remoteEndpointToggleListModel != null) {
                int i4 = WakelockPlusApiCompanion + 105;
                Messages_gKt = i4 % 128;
                if (i4 % 2 == 0) {
                    remoteEndpointToggleListModel.getEndpoints();
                    obj.hashCode();
                    throw null;
                }
                endpoints = remoteEndpointToggleListModel.getEndpoints();
            } else {
                endpoints = null;
            }
            if (endpoints != null && !endpoints.isEmpty()) {
                Uri uri = Uri.parse(p0);
                Intrinsics.checkNotNull(uri);
                String strIsEnabledMessage = IsEnabledMessage(uri);
                if (strIsEnabledMessage != null) {
                    return strIsEnabledMessage;
                }
                int i5 = Messages_gKt + 79;
                WakelockPlusApiCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    IsEnabledMessageCompanion(uri);
                    obj.hashCode();
                    throw null;
                }
                String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(uri);
                if (strIsEnabledMessageCompanion != null) {
                    return strIsEnabledMessageCompanion;
                }
                int i6 = WakelockPlusApiCompanion + 5;
                Messages_gKt = i6 % 128;
                int i7 = i6 % 2;
                return p0;
            }
            return p0;
        } catch (Exception e) {
            this.FlutterError.FlutterError(e);
            return p0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0065 A[EDGE_INSN: B:87:0x0065->B:24:0x0065 BREAK  A[LOOP:0: B:9:0x001e->B:90:0x001e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x001e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String IsEnabledMessageCompanion(android.net.Uri r17) {
        /*
            Method dump skipped, instruction units count: 355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.network.ret.RemoteEndpointToggleImpl.IsEnabledMessageCompanion(android.net.Uri):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String IsEnabledMessage(android.net.Uri r10) {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.mobile.commons.network.ret.model.RemoteEndpointToggleListModel r1 = r9.ColorUtils
            r2 = 0
            if (r1 == 0) goto L31
            int r3 = br.com.xpinc.mobile.commons.network.ret.RemoteEndpointToggleImpl.Messages_gKt
            int r3 = r3 + 95
            int r4 = r3 % 128
            br.com.xpinc.mobile.commons.network.ret.RemoteEndpointToggleImpl.WakelockPlusApiCompanion = r4
            int r3 = r3 % r0
            java.util.Map r1 = r1.getEndpoints()
            if (r1 == 0) goto L31
            java.lang.String r3 = r10.getPath()
            if (r3 == 0) goto L29
            java.lang.String r4 = "/"
            java.lang.String r5 = ""
            r6 = 0
            r7 = 4
            r8 = 0
            java.lang.String r3 = kotlin.text.StringsKt.replaceFirst$default(r3, r4, r5, r6, r7, r8)
            goto L2a
        L29:
            r3 = r2
        L2a:
            java.lang.Object r1 = r1.get(r3)
            br.com.xpinc.mobile.commons.network.ret.model.RemoteEndpointToggleModel r1 = (br.com.xpinc.mobile.commons.network.ret.model.RemoteEndpointToggleModel) r1
            goto L32
        L31:
            r1 = r2
        L32:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r10.getScheme()
            r3.append(r4)
            java.lang.String r4 = "://"
            r3.append(r4)
            if (r1 == 0) goto L53
            java.lang.String r4 = r1.getBaseURL()
            int r5 = br.com.xpinc.mobile.commons.network.ret.RemoteEndpointToggleImpl.Messages_gKt
            int r5 = r5 + 75
            int r6 = r5 % 128
            br.com.xpinc.mobile.commons.network.ret.RemoteEndpointToggleImpl.WakelockPlusApiCompanion = r6
            int r5 = r5 % r0
            goto L54
        L53:
            r4 = r2
        L54:
            r3.append(r4)
            if (r1 == 0) goto L5e
            java.lang.String r4 = r1.getRewritePath()
            goto L5f
        L5e:
            r4 = r2
        L5f:
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            if (r4 == 0) goto L83
            int r5 = br.com.xpinc.mobile.commons.network.ret.RemoteEndpointToggleImpl.WakelockPlusApiCompanion
            int r5 = r5 + 99
            int r6 = r5 % 128
            br.com.xpinc.mobile.commons.network.ret.RemoteEndpointToggleImpl.Messages_gKt = r6
            int r5 = r5 % r0
            boolean r4 = kotlin.text.StringsKt.isBlank(r4)
            if (r4 != 0) goto L83
            java.lang.String r4 = "/"
            r3.append(r4)
            if (r1 == 0) goto L7e
            java.lang.String r4 = r1.getRewritePath()
            goto L7f
        L7e:
            r4 = r2
        L7f:
            r3.append(r4)
            goto L8a
        L83:
            java.lang.String r4 = r10.getPath()
            r3.append(r4)
        L8a:
            java.lang.String r4 = r10.getQuery()
            if (r4 == 0) goto La6
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            boolean r4 = kotlin.text.StringsKt.isBlank(r4)
            r5 = 1
            r4 = r4 ^ r5
            if (r4 != r5) goto La6
            java.lang.String r4 = "?"
            r3.append(r4)
            java.lang.String r10 = r10.getQuery()
            r3.append(r10)
        La6:
            java.lang.String r10 = r3.toString()
            java.lang.String r3 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r3)
            if (r1 == 0) goto Lbb
            int r1 = br.com.xpinc.mobile.commons.network.ret.RemoteEndpointToggleImpl.WakelockPlusApiCompanion
            int r1 = r1 + 11
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.network.ret.RemoteEndpointToggleImpl.Messages_gKt = r2
            int r1 = r1 % r0
            r2 = r10
        Lbb:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.network.ret.RemoteEndpointToggleImpl.IsEnabledMessage(android.net.Uri):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils() {
        /*
            Method dump skipped, instruction units count: 426
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.network.ret.RemoteEndpointToggleImpl.ColorUtils():void");
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/ret/RemoteEndpointToggleImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 15;
        ToggleMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 41 / 0;
        }
    }
}
