package br.com.xpinc.login.tokenlegacy.core.domain;

import br.com.xpinc.mobile.commons.environment.Environments;
import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\r\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0019\u001a\u00020\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0016\u0010\u0018R\"\u0010\u0016\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u0014\u0010\u001dR\u001c\u0010\u001c\u001a\u00020\u00068\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u001c\u0010\u001e\"\u0004\b\u0016\u0010\u001fR\"\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u0016\u0010 \"\u0004\b\u001c\u0010!"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/domain/XpTokenClientConfig;", "", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "p0", "", "p1", "", "p2", "", "Lokhttp3/Interceptor;", "p3", "<init>", "(Lbr/com/xpinc/mobile/commons/environment/Environments;Ljava/lang/String;ZLjava/util/List;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "ColorUtils", "()Lbr/com/xpinc/mobile/commons/environment/Environments;", "(Lbr/com/xpinc/mobile/commons/environment/Environments;)V", "IsEnabledMessage", "IsEnabledMessageCompanion", "Ljava/lang/String;", "FlutterError", "(Ljava/lang/String;)V", "Z", "(Z)V", "Ljava/util/List;", "(Ljava/util/List;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XpTokenClientConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private List<? extends Interceptor> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Environments IsEnabledMessage;
    private boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private String ColorUtils;

    private XpTokenClientConfig(Environments environments, String str, boolean z, List<? extends Interceptor> list) {
        Intrinsics.checkNotNullParameter(environments, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessage = environments;
        this.ColorUtils = str;
        this.FlutterError = z;
        this.IsEnabledMessageCompanion = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XpTokenClientConfig(Environments environments, String str, boolean z, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str2;
        boolean z2;
        List listEmptyList;
        Environments environments2 = (i & 1) != 0 ? new Environments(null, null, null, null, null, false, null, null, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null) : environments;
        if ((i & 2) != 0) {
            str2 = "";
            int i2 = 2 % 2;
        } else {
            str2 = str;
        }
        if ((i & 4) != 0) {
            int i3 = ToggleMessageCompanion + 89;
            WakelockPlusApiCompanion = i3 % 128;
            z2 = i3 % 2 == 0;
            int i4 = 2 % 2;
        } else {
            z2 = z;
        }
        if ((i & 8) != 0) {
            int i5 = WakelockPlusApiCompanion + 29;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            listEmptyList = CollectionsKt.emptyList();
        } else {
            listEmptyList = list;
        }
        this(environments2, str2, z2, listEmptyList);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\t\u001a\u00020\u00052\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/domain/XpTokenClientConfig$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lbr/com/xpinc/login/tokenlegacy/core/domain/XpTokenClientConfig;", "", "Lkotlin/ExtensionFunctionType;", "p0", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/login/tokenlegacy/core/domain/XpTokenClientConfig;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static XpTokenClientConfig ColorUtilsCompanion(Function1<? super XpTokenClientConfig, Unit> p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            XpTokenClientConfig xpTokenClientConfig = new XpTokenClientConfig(null, null, false, null, 15, null);
            p0.invoke(xpTokenClientConfig);
            int i2 = IsEnabledMessage + 21;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return xpTokenClientConfig;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        Environments environments = this.IsEnabledMessage;
        String str = this.ColorUtils;
        boolean z = this.FlutterError;
        List<? extends Interceptor> list = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("XpTokenClientConfig(IsEnabledMessage=");
        sb.append(environments);
        sb.append(", ColorUtils=");
        sb.append(str);
        sb.append(", FlutterError=");
        sb.append(z);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ToggleMessageCompanion + 87;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils = str;
        int i4 = WakelockPlusApiCompanion + 17;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void FlutterError(List<? extends Interceptor> list) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 75;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessageCompanion = list;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(Environments environments) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(environments, "");
        this.IsEnabledMessage = environments;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 25;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.FlutterError = z;
        int i5 = i2 + 95;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.IsEnabledMessage.hashCode();
        return i3 != 0 ? (((((iHashCode + 65) >> this.ColorUtils.hashCode()) / 123) + UByte$$ExternalSyntheticBackport0.m(this.FlutterError)) >> 27) / this.IsEnabledMessageCompanion.hashCode() : (((((iHashCode * 31) + this.ColorUtils.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.FlutterError)) * 31) + this.IsEnabledMessageCompanion.hashCode();
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        String str = this.ColorUtils;
        int i5 = i3 + 83;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Environments ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 49;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        Environments environments = this.IsEnabledMessage;
        int i5 = i3 + 81;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return environments;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r2 = r2 + 111;
        br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig.WakelockPlusApiCompanion = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.IsEnabledMessage, r6.IsEnabledMessage) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        r6 = br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig.WakelockPlusApiCompanion + 73;
        br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig.ToggleMessageCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.ColorUtils, r6.ColorUtils)) == true) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004a, code lost:
    
        if (r5.FlutterError == r6.FlutterError) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.IsEnabledMessageCompanion, r6.IsEnabledMessageCompanion) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
    
        r6 = br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig.ToggleMessageCompanion + 121;
        br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig.WakelockPlusApiCompanion = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        if ((r6 % 2) == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0064, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
    
        r6 = null;
        r6.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0069, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig.WakelockPlusApiCompanion
            int r1 = r1 + 55
            int r2 = r1 % 128
            br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig.ToggleMessageCompanion = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L16
            r1 = 69
            int r1 = r1 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig
            if (r1 != 0) goto L25
            int r2 = r2 + 111
            int r6 = r2 % 128
            br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig.WakelockPlusApiCompanion = r6
            int r2 = r2 % r0
            return r4
        L25:
            br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig r6 = (br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig) r6
            br.com.xpinc.mobile.commons.environment.Environments r1 = r5.IsEnabledMessage
            br.com.xpinc.mobile.commons.environment.Environments r2 = r6.IsEnabledMessage
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L3b
            int r6 = br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig.WakelockPlusApiCompanion
            int r6 = r6 + 73
            int r1 = r6 % 128
            br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig.ToggleMessageCompanion = r1
            int r6 = r6 % r0
            return r4
        L3b:
            java.lang.String r1 = r5.ColorUtils
            java.lang.String r2 = r6.ColorUtils
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r1 = r1 ^ r3
            if (r1 == r3) goto L59
            boolean r0 = r5.FlutterError
            boolean r1 = r6.FlutterError
            if (r0 == r1) goto L4d
            return r4
        L4d:
            java.util.List<? extends okhttp3.Interceptor> r0 = r5.IsEnabledMessageCompanion
            java.util.List<? extends okhttp3.Interceptor> r6 = r6.IsEnabledMessageCompanion
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L58
            return r4
        L58:
            return r3
        L59:
            int r6 = br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig.ToggleMessageCompanion
            int r6 = r6 + 121
            int r1 = r6 % 128
            br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig.WakelockPlusApiCompanion = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L65
            return r4
        L65:
            r6 = 0
            r6.hashCode()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig.equals(java.lang.Object):boolean");
    }

    public XpTokenClientConfig() {
        this(null, null, false, null, 15, null);
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ToggleMessage + 95;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
