package br.com.xpinc.riskgenius.library.riskgenius;

import br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusEnvironment;
import com.squareup.moshi.Moshi;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B\u0019\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u001a\u0010\u0010\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig;", "", "", "p0", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig$XpRiskGeniusNetworkConfig;", "p1", "<init>", "(ZLbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig$XpRiskGeniusNetworkConfig;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Z", "()Z", "IsEnabledMessageCompanion", "FlutterError", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig$XpRiskGeniusNetworkConfig;", "ColorUtils", "()Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig$XpRiskGeniusNetworkConfig;", "XpRiskGeniusNetworkConfig", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XpRiskGeniusConfig {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final XpRiskGeniusNetworkConfig IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    public XpRiskGeniusConfig(boolean z, XpRiskGeniusNetworkConfig xpRiskGeniusNetworkConfig) {
        Intrinsics.checkNotNullParameter(xpRiskGeniusNetworkConfig, "");
        this.IsEnabledMessageCompanion = z;
        this.IsEnabledMessage = xpRiskGeniusNetworkConfig;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001:\u0001$BA\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001a\u0010\u001d\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001a\u0010 \u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u001a\u0010!\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b!\u0010\u001fR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b \u0010#"}, d2 = {"Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig$XpRiskGeniusNetworkConfig;", "", "", "Lokhttp3/Interceptor;", "p0", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment;", "p1", "", "p2", "p3", "Lcom/squareup/moshi/Moshi;", "p4", "<init>", "(Ljava/util/List;Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment;JJLcom/squareup/moshi/Moshi;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/util/List;", "()Ljava/util/List;", "FlutterError", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment;", "()Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment;", "ColorUtilsCompanion", "J", "()J", "IsEnabledMessage", "ColorUtils", "Lcom/squareup/moshi/Moshi;", "()Lcom/squareup/moshi/Moshi;", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class XpRiskGeniusNetworkConfig {
        private static int ToggleMessage = 1;
        private static int ToggleMessageCompanion;
        private final long ColorUtils;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final long IsEnabledMessage;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final XpRiskGeniusEnvironment ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final Moshi IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final List<Interceptor> FlutterError;

        /* JADX WARN: Multi-variable type inference failed */
        private XpRiskGeniusNetworkConfig(List<? extends Interceptor> list, XpRiskGeniusEnvironment xpRiskGeniusEnvironment, long j, long j2, Moshi moshi) {
            Intrinsics.checkNotNullParameter(list, "");
            Intrinsics.checkNotNullParameter(xpRiskGeniusEnvironment, "");
            this.FlutterError = list;
            this.ColorUtilsCompanion = xpRiskGeniusEnvironment;
            this.IsEnabledMessage = j;
            this.ColorUtils = j2;
            this.IsEnabledMessageCompanion = moshi;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ XpRiskGeniusNetworkConfig(List list, XpRiskGeniusEnvironment.Prod prod, long j, long j2, Moshi moshi, int i, DefaultConstructorMarker defaultConstructorMarker) {
            long j3;
            if ((i & 1) != 0) {
                int i2 = ToggleMessageCompanion + 93;
                ToggleMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    list = CollectionsKt.emptyList();
                    int i3 = 73 / 0;
                } else {
                    list = CollectionsKt.emptyList();
                }
            }
            XpRiskGeniusEnvironment prod2 = (i & 2) != 0 ? new XpRiskGeniusEnvironment.Prod(null, 1, null) : prod;
            long j4 = 30;
            if ((i & 4) != 0) {
                int i4 = 2 % 2;
                j3 = 30;
            } else {
                j3 = j;
            }
            if ((i & 8) != 0) {
                int i5 = ToggleMessage;
                int i6 = i5 + 61;
                ToggleMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    moshi.hashCode();
                    throw null;
                }
                int i7 = i5 + 89;
                ToggleMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = 2 % 2;
                }
            } else {
                j4 = j2;
            }
            this(list, prod2, j3, j4, (i & 16) == 0 ? moshi : null);
        }

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\"\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0007@\u0006X\u0086\f¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u00020\r8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u000b\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u000f\u001a\u00020\u00118\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00148\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\u0005\u0010\u0015\"\u0004\b\u0012\u0010\u0016"}, d2 = {"Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig$XpRiskGeniusNetworkConfig$Builder;", "", "<init>", "()V", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig$XpRiskGeniusNetworkConfig;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig$XpRiskGeniusNetworkConfig;", "", "Lokhttp3/Interceptor;", "FlutterError", "Ljava/util/List;", "IsEnabledMessage", "()Ljava/util/List;", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment;", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment;", "ColorUtilsCompanion", "(Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment;)V", "", "ColorUtils", "J", "Lcom/squareup/moshi/Moshi;", "Lcom/squareup/moshi/Moshi;", "(Lcom/squareup/moshi/Moshi;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Builder {
            private static int ToggleMessage = 1;
            private static int ToggleMessageCompanion;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private Moshi IsEnabledMessage;
            private List<Interceptor> FlutterError = new ArrayList();

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            private XpRiskGeniusEnvironment IsEnabledMessageCompanion = new XpRiskGeniusEnvironment.Prod(null, 1, null);
            public long ColorUtils = 30;
            public long ColorUtilsCompanion = 30;

            public final XpRiskGeniusNetworkConfig IsEnabledMessageCompanion() {
                int i = 2 % 2;
                XpRiskGeniusNetworkConfig xpRiskGeniusNetworkConfig = new XpRiskGeniusNetworkConfig(this.FlutterError, this.IsEnabledMessageCompanion, this.ColorUtils, this.ColorUtilsCompanion, null, 16, null);
                int i2 = ToggleMessageCompanion + 43;
                ToggleMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    return xpRiskGeniusNetworkConfig;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final void ColorUtils(Moshi moshi) {
                int i = 2 % 2;
                int i2 = ToggleMessageCompanion + 17;
                int i3 = i2 % 128;
                ToggleMessage = i3;
                int i4 = i2 % 2;
                this.IsEnabledMessage = moshi;
                int i5 = i3 + 77;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }

            public final void ColorUtilsCompanion(XpRiskGeniusEnvironment xpRiskGeniusEnvironment) {
                int i = 2 % 2;
                int i2 = ToggleMessage + 77;
                ToggleMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(xpRiskGeniusEnvironment, "");
                this.IsEnabledMessageCompanion = xpRiskGeniusEnvironment;
                if (i3 != 0) {
                    throw null;
                }
                int i4 = ToggleMessageCompanion + 91;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
            }

            public final List<Interceptor> IsEnabledMessage() {
                List<Interceptor> list;
                int i = 2 % 2;
                int i2 = ToggleMessage + 71;
                int i3 = i2 % 128;
                ToggleMessageCompanion = i3;
                if (i2 % 2 != 0) {
                    list = this.FlutterError;
                    int i4 = 76 / 0;
                } else {
                    list = this.FlutterError;
                }
                int i5 = i3 + 21;
                ToggleMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 10 / 0;
                }
                return list;
            }
        }

        public final String toString() {
            int i = 2 % 2;
            List<Interceptor> list = this.FlutterError;
            XpRiskGeniusEnvironment xpRiskGeniusEnvironment = this.ColorUtilsCompanion;
            long j = this.IsEnabledMessage;
            long j2 = this.ColorUtils;
            Moshi moshi = this.IsEnabledMessageCompanion;
            StringBuilder sb = new StringBuilder("XpRiskGeniusNetworkConfig(FlutterError=");
            sb.append(list);
            sb.append(", ColorUtilsCompanion=");
            sb.append(xpRiskGeniusEnvironment);
            sb.append(", IsEnabledMessage=");
            sb.append(j);
            sb.append(", ColorUtils=");
            sb.append(j2);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(moshi);
            sb.append(")");
            String string = sb.toString();
            int i2 = ToggleMessageCompanion + 37;
            ToggleMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i;
            int i2 = 2 % 2;
            int i3 = ToggleMessageCompanion + 115;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            int iHashCode = this.FlutterError.hashCode();
            int iHashCode2 = this.ColorUtilsCompanion.hashCode();
            int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
            int iM2 = UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
            Moshi moshi = this.IsEnabledMessageCompanion;
            if (moshi == null) {
                i = 0;
            } else {
                int iHashCode3 = moshi.hashCode();
                int i5 = ToggleMessage + 93;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                i = iHashCode3;
            }
            return (((((((iHashCode * 31) + iHashCode2) * 31) + iM) * 31) + iM2) * 31) + i;
        }

        public final long ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion;
            int i3 = i2 + 113;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            long j = this.IsEnabledMessage;
            int i5 = i2 + 27;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            return j;
        }

        public final Moshi IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ToggleMessage + 79;
            int i3 = i2 % 128;
            ToggleMessageCompanion = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Moshi moshi = this.IsEnabledMessageCompanion;
            int i4 = i3 + 87;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            return moshi;
        }

        public final List<Interceptor> IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 37;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            List<Interceptor> list = this.FlutterError;
            if (i3 == 0) {
                int i4 = 90 / 0;
            }
            return list;
        }

        public final XpRiskGeniusEnvironment FlutterError() {
            XpRiskGeniusEnvironment xpRiskGeniusEnvironment;
            int i = 2 % 2;
            int i2 = ToggleMessage + 119;
            int i3 = i2 % 128;
            ToggleMessageCompanion = i3;
            if (i2 % 2 != 0) {
                xpRiskGeniusEnvironment = this.ColorUtilsCompanion;
                int i4 = 3 / 0;
            } else {
                xpRiskGeniusEnvironment = this.ColorUtilsCompanion;
            }
            int i5 = i3 + 23;
            ToggleMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 56 / 0;
            }
            return xpRiskGeniusEnvironment;
        }

        public final long ColorUtils() {
            int i = 2 % 2;
            int i2 = ToggleMessage;
            int i3 = i2 + 73;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            long j = this.ColorUtils;
            int i5 = i2 + 45;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return j;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ToggleMessageCompanion + 97;
                ToggleMessage = i2 % 128;
                return i2 % 2 != 0;
            }
            if (!(p0 instanceof XpRiskGeniusNetworkConfig)) {
                return false;
            }
            XpRiskGeniusNetworkConfig xpRiskGeniusNetworkConfig = (XpRiskGeniusNetworkConfig) p0;
            if (!Intrinsics.areEqual(this.FlutterError, xpRiskGeniusNetworkConfig.FlutterError)) {
                int i3 = ToggleMessageCompanion + 119;
                ToggleMessage = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.ColorUtilsCompanion, xpRiskGeniusNetworkConfig.ColorUtilsCompanion)) {
                return false;
            }
            if (this.IsEnabledMessage != xpRiskGeniusNetworkConfig.IsEnabledMessage) {
                int i5 = ToggleMessage + 69;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (this.ColorUtils != xpRiskGeniusNetworkConfig.ColorUtils) {
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, xpRiskGeniusNetworkConfig.IsEnabledMessageCompanion)) {
                return true;
            }
            int i7 = ToggleMessage + 11;
            ToggleMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        public XpRiskGeniusNetworkConfig() {
            this(null, null, 0L, 0L, null, 31, null);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u000b\u001a\u00020\u00078\u0006@\u0007X\u0086\u000e¢\u0006\f\n\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0003R\u001c\u0010\u000e\u001a\u00020\f8\u0006@\u0007X\u0087\u000e¢\u0006\f\n\u0004\b\n\u0010\r\"\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig$Builder;", "", "<init>", "()V", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig;", "IsEnabledMessage", "()Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig;", "", "FlutterError", "Z", "ColorUtils", "ColorUtilsCompanion", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig$XpRiskGeniusNetworkConfig;", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig$XpRiskGeniusNetworkConfig;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusConfig$XpRiskGeniusNetworkConfig;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private XpRiskGeniusNetworkConfig IsEnabledMessageCompanion = new XpRiskGeniusNetworkConfig(null, null, 0, 0, null, 31, null);

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private boolean ColorUtilsCompanion;

        public final XpRiskGeniusConfig IsEnabledMessage() {
            int i = 2 % 2;
            XpRiskGeniusConfig xpRiskGeniusConfig = new XpRiskGeniusConfig(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion);
            int i2 = ColorUtilsCompanion + 1;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return xpRiskGeniusConfig;
        }

        public final void IsEnabledMessageCompanion(XpRiskGeniusNetworkConfig xpRiskGeniusNetworkConfig) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(xpRiskGeniusNetworkConfig, "");
            this.IsEnabledMessageCompanion = xpRiskGeniusNetworkConfig;
            int i4 = IsEnabledMessageCompanion + 77;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        public final void ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 91;
            IsEnabledMessageCompanion = i2 % 128;
            this.ColorUtilsCompanion = i2 % 2 == 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.IsEnabledMessageCompanion;
        XpRiskGeniusNetworkConfig xpRiskGeniusNetworkConfig = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("XpRiskGeniusConfig(IsEnabledMessageCompanion=");
        sb.append(z);
        sb.append(", IsEnabledMessage=");
        sb.append(xpRiskGeniusNetworkConfig);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessageCompanion);
        return i3 != 0 ? (iM - 78) * this.IsEnabledMessage.hashCode() : (iM * 31) + this.IsEnabledMessage.hashCode();
    }

    public final XpRiskGeniusNetworkConfig ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        XpRiskGeniusNetworkConfig xpRiskGeniusNetworkConfig = this.IsEnabledMessage;
        int i5 = i3 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return xpRiskGeniusNetworkConfig;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r7 instanceof br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        if (r6.IsEnabledMessageCompanion == ((br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig) r7).IsEnabledMessageCompanion) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r2 = r2 + 15;
        br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig.IsEnabledMessageCompanion = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        if ((r2 % 2) != 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r6.IsEnabledMessage, r7.IsEnabledMessage)) == true) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        r7 = br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig.IsEnabledMessageCompanion + 81;
        br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig.ColorUtilsCompanion = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0045, code lost:
    
        if ((r7 % 2) == 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0047, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0049, code lost:
    
        r2 = r2 + 91;
        br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig.IsEnabledMessageCompanion = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0050, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig.IsEnabledMessageCompanion
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L16
            r1 = 45
            int r1 = r1 / r3
            if (r6 != r7) goto L19
            goto L18
        L16:
            if (r6 != r7) goto L19
        L18:
            return r4
        L19:
            boolean r1 = r7 instanceof br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig
            if (r1 == 0) goto L49
            br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig r7 = (br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig) r7
            boolean r1 = r6.IsEnabledMessageCompanion
            boolean r5 = r7.IsEnabledMessageCompanion
            if (r1 == r5) goto L30
            int r2 = r2 + 15
            int r7 = r2 % 128
            br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig.IsEnabledMessageCompanion = r7
            int r2 = r2 % r0
            if (r2 != 0) goto L2f
            r3 = r4
        L2f:
            return r3
        L30:
            br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig$XpRiskGeniusNetworkConfig r1 = r6.IsEnabledMessage
            br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig$XpRiskGeniusNetworkConfig r7 = r7.IsEnabledMessage
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            r7 = r7 ^ r4
            if (r7 == r4) goto L3c
            return r4
        L3c:
            int r7 = br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig.IsEnabledMessageCompanion
            int r7 = r7 + 81
            int r1 = r7 % 128
            br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig.ColorUtilsCompanion = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L48
            return r4
        L48:
            return r3
        L49:
            int r2 = r2 + 91
            int r7 = r2 % 128
            br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig.IsEnabledMessageCompanion = r7
            int r2 = r2 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusConfig.equals(java.lang.Object):boolean");
    }
}
