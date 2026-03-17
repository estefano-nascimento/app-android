package br.com.xpinc.termspolicy.core;

import com.google.firebase.firestore.local.SQLitePersistence;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy;", "", "<init>", "()V", "Settings", "Brand", "Environment"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsPolicy {
    private static int FlutterError = 1;
    public static final TermsPolicy INSTANCE = new TermsPolicy();
    private static int IsEnabledMessageCompanion;

    private TermsPolicy() {
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0006\u000e\u000f\u0010\u0011\u0012\u0013B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0010X\u0090\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\u00048\u0010X\u0090\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\u0082\u0001\u0006\u0014\u0015\u0016\u0017\u0018\u0019"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand;", "", "", "p0", "", "p1", "<init>", "(ILjava/lang/String;)V", "IsEnabledMessage", "I", "IsEnabledMessageCompanion", "FlutterError", "Ljava/lang/String;", "ColorUtilsCompanion", "RicoLegacy", "Rico", "Xp", "Clear", "InfoMoney", "Custom", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand$Clear;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand$Custom;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand$InfoMoney;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand$Rico;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand$RicoLegacy;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand$Xp;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class Brand {

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final int IsEnabledMessageCompanion;

        private Brand(int i, String str) {
            this.IsEnabledMessageCompanion = i;
            this.ColorUtilsCompanion = str;
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand$RicoLegacy;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class RicoLegacy extends Brand {
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;
            public static final RicoLegacy INSTANCE = new RicoLegacy();

            private RicoLegacy() {
                super(386, "Rico", null);
            }

            static {
                int i = ColorUtilsCompanion + 125;
                ColorUtils = i % 128;
                int i2 = i % 2;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand$Rico;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Rico extends Brand {
            private static int FlutterError = 1;
            public static final Rico INSTANCE = new Rico();
            private static int IsEnabledMessageCompanion;

            private Rico() {
                super(386, "Rico", null);
            }

            static {
                int i = IsEnabledMessageCompanion + 41;
                FlutterError = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand$Xp;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Xp extends Brand {
            private static int FlutterError = 1;
            public static final Xp INSTANCE = new Xp();
            private static int IsEnabledMessage;

            private Xp() {
                super(3, "xp", null);
            }

            static {
                int i = IsEnabledMessage + 103;
                FlutterError = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand$Clear;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Clear extends Brand {
            private static int ColorUtils = 0;
            public static final Clear INSTANCE = new Clear();
            private static int IsEnabledMessageCompanion = 1;

            private Clear() {
                super(StatusLine.HTTP_PERM_REDIRECT, "clear", null);
            }

            static {
                int i = IsEnabledMessageCompanion + 13;
                ColorUtils = i % 128;
                int i2 = i % 2;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand$InfoMoney;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class InfoMoney extends Brand {
            public static final InfoMoney INSTANCE = new InfoMoney();
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            private InfoMoney() {
                super(SQLitePersistence.MAX_ARGS, "Infomoney", null);
            }

            static {
                int i = IsEnabledMessageCompanion + 67;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00078\u0010X\u0090\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\r\u001a\u00020\n8\u0010X\u0090\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand$Custom;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "I", "FlutterError", "IsEnabledMessageCompanion", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class Custom extends Brand {
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private final int FlutterError;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private final String ColorUtilsCompanion;

            public final String toString() {
                int i = 2 % 2;
                int i2 = this.FlutterError;
                String str = this.ColorUtilsCompanion;
                StringBuilder sb = new StringBuilder("Custom(FlutterError=");
                sb.append(i2);
                sb.append(", ColorUtilsCompanion=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i3 = IsEnabledMessage + 55;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return string;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = ColorUtils + 103;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = (this.FlutterError * 31) + this.ColorUtilsCompanion.hashCode();
                int i4 = ColorUtils + 61;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return iHashCode;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = ColorUtils + 5;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                if (i2 % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof Custom)) {
                    return false;
                }
                Custom custom = (Custom) p0;
                if (this.FlutterError == custom.FlutterError) {
                    return Intrinsics.areEqual(this.ColorUtilsCompanion, custom.ColorUtilsCompanion);
                }
                int i4 = i3 + 1;
                int i5 = i4 % 128;
                ColorUtils = i5;
                int i6 = i4 % 2;
                int i7 = i5 + 51;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
        }

        public /* synthetic */ Brand(int i, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0007\u000b\f\r\u000e\u000f\u0010\u0011B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\n\u001a\u00020\u00028\u0011X\u0090\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0007\u0012\u0013\u0014\u0015\u0016\u0017\u0018"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "FlutterError", "Ljava/lang/String;", "ColorUtils", "()Ljava/lang/String;", "ColorUtilsCompanion", "RicoLegacy", "Rico", "XP", "Clear", "InfoMoney", "CustomDomain", "CustomUrls", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Clear;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$CustomDomain;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$CustomUrls;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$InfoMoney;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Rico;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$RicoLegacy;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$XP;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class Environment {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        private Environment(String str) {
            this.ColorUtilsCompanion = str;
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$RicoLegacy;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment;", "", "p0", "<init>", "(Ljava/lang/String;)V", "DSV", "HML", "STG", "PRD", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$RicoLegacy$DSV;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$RicoLegacy$HML;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$RicoLegacy$PRD;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$RicoLegacy$STG;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static abstract class RicoLegacy extends Environment {

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$RicoLegacy$DSV;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$RicoLegacy;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class DSV extends RicoLegacy {
                private static int ColorUtilsCompanion = 0;
                public static final DSV INSTANCE = new DSV();
                private static int IsEnabledMessage = 1;

                private DSV() {
                    super("https://dgatewaymobile.rico.com.vc/app/", null);
                }

                static {
                    int i = ColorUtilsCompanion + 29;
                    IsEnabledMessage = i % 128;
                    int i2 = i % 2;
                }
            }

            private RicoLegacy(String str) {
                super(str, null);
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$RicoLegacy$HML;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$RicoLegacy;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class HML extends RicoLegacy {
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;
                public static final HML INSTANCE = new HML();

                private HML() {
                    super("https://hgatewaymobile.rico.com.vc/app/", null);
                }

                static {
                    int i = FlutterError + 69;
                    ColorUtilsCompanion = i % 128;
                    int i2 = i % 2;
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$RicoLegacy$STG;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$RicoLegacy;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class STG extends RicoLegacy {
                private static int ColorUtilsCompanion = 1;
                public static final STG INSTANCE = new STG();
                private static int IsEnabledMessageCompanion;

                private STG() {
                    super("https://sgatewaymobile.rico.com.vc/app/", null);
                }

                static {
                    int i = IsEnabledMessageCompanion + 115;
                    ColorUtilsCompanion = i % 128;
                    int i2 = i % 2;
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$RicoLegacy$PRD;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$RicoLegacy;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class PRD extends RicoLegacy {
                private static int ColorUtils = 1;
                private static int FlutterError;
                public static final PRD INSTANCE = new PRD();

                private PRD() {
                    super("https://gatewaymobile.rico.com.vc/app/", null);
                }

                static {
                    int i = ColorUtils + 81;
                    FlutterError = i % 128;
                    if (i % 2 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }

            public /* synthetic */ RicoLegacy(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Rico;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment;", "", "p0", "<init>", "(Ljava/lang/String;)V", "HML", "STG", "PRD", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Rico$HML;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Rico$PRD;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Rico$STG;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static abstract class Rico extends Environment {

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Rico$HML;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Rico;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class HML extends Rico {
                private static int ColorUtilsCompanion = 0;
                private static int FlutterError = 1;
                public static final HML INSTANCE = new HML();

                private HML() {
                    super("https://api-hml.rico.com.vc/mobile/", null);
                }

                static {
                    int i = FlutterError + 5;
                    ColorUtilsCompanion = i % 128;
                    if (i % 2 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }

            private Rico(String str) {
                super(str, null);
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Rico$STG;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Rico;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class STG extends Rico {
                private static int ColorUtils = 1;
                public static final STG INSTANCE = new STG();
                private static int IsEnabledMessageCompanion;

                private STG() {
                    super("https://api.rico.com.vc/mobile/", null);
                }

                static {
                    int i = IsEnabledMessageCompanion + 123;
                    ColorUtils = i % 128;
                    if (i % 2 == 0) {
                        int i2 = 66 / 0;
                    }
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Rico$PRD;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Rico;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class PRD extends Rico {
                private static int ColorUtils = 0;
                public static final PRD INSTANCE = new PRD();
                private static int IsEnabledMessageCompanion = 1;

                private PRD() {
                    super("https://api.rico.com.vc/mobile/", null);
                }

                static {
                    int i = IsEnabledMessageCompanion + 55;
                    ColorUtils = i % 128;
                    int i2 = i % 2;
                }
            }

            public /* synthetic */ Rico(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\b\u001a\u00020\u00028\u0011X\u0090\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\r\u000e\u000f"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$XP;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment;", "", "p0", "<init>", "(Ljava/lang/String;)V", "FlutterError", "Ljava/lang/String;", "ColorUtils", "()Ljava/lang/String;", "DSV", "HML", "PRD", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$XP$DSV;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$XP$HML;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$XP$PRD;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static abstract class XP extends Environment {
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            private final String ColorUtils;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$XP$DSV;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$XP;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class DSV extends XP {
                private static int ColorUtils = 1;
                public static final DSV INSTANCE = new DSV();
                private static int IsEnabledMessageCompanion;

                private DSV() {
                    super("https://api-dsv.xpi.com.br/", null);
                }

                static {
                    int i = ColorUtils + 13;
                    IsEnabledMessageCompanion = i % 128;
                    int i2 = i % 2;
                }
            }

            private XP(String str) {
                super(str, null);
                this.ColorUtils = str;
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$XP$HML;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$XP;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class HML extends XP {
                private static int ColorUtilsCompanion = 1;
                public static final HML INSTANCE = new HML();
                private static int IsEnabledMessage;

                private HML() {
                    super("https://api-hml.xpi.com.br/", null);
                }

                static {
                    int i = IsEnabledMessage + 101;
                    ColorUtilsCompanion = i % 128;
                    if (i % 2 == 0) {
                        throw null;
                    }
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$XP$PRD;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$XP;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class PRD extends XP {
                private static int ColorUtils = 0;
                private static int FlutterError = 1;
                public static final PRD INSTANCE = new PRD();

                private PRD() {
                    super("https://api.xpi.com.br/", null);
                }

                static {
                    int i = ColorUtils + 45;
                    FlutterError = i % 128;
                    int i2 = i % 2;
                }
            }

            @Override // br.com.xpinc.termspolicy.core.TermsPolicy.Environment
            public final String ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 41;
                int i3 = i2 % 128;
                IsEnabledMessageCompanion = i3;
                int i4 = i2 % 2;
                String str = this.ColorUtils;
                int i5 = i3 + 17;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return str;
            }

            public /* synthetic */ XP(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\b\u001a\u00020\u00028\u0011X\u0090\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\r\u000e\u000f"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Clear;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment;", "", "p0", "<init>", "(Ljava/lang/String;)V", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtils", "()Ljava/lang/String;", "DSV", "HML", "PRD", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Clear$DSV;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Clear$HML;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Clear$PRD;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static abstract class Clear extends Environment {
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            private final String ColorUtils;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Clear$DSV;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Clear;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class DSV extends Clear {
                public static final DSV INSTANCE = new DSV();
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                private DSV() {
                    super("Term not defined", null);
                }

                static {
                    int i = IsEnabledMessage + 115;
                    IsEnabledMessageCompanion = i % 128;
                    int i2 = i % 2;
                }
            }

            private Clear(String str) {
                super(str, null);
                this.ColorUtils = str;
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Clear$HML;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Clear;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class HML extends Clear {
                private static int ColorUtils = 1;
                public static final HML INSTANCE = new HML();
                private static int IsEnabledMessage;

                private HML() {
                    super("Term not defined", null);
                }

                static {
                    int i = ColorUtils + 77;
                    IsEnabledMessage = i % 128;
                    int i2 = i % 2;
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Clear$PRD;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$Clear;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class PRD extends Clear {
                private static int FlutterError = 1;
                public static final PRD INSTANCE = new PRD();
                private static int IsEnabledMessage;

                private PRD() {
                    super("Term not defined", null);
                }

                static {
                    int i = IsEnabledMessage + 3;
                    FlutterError = i % 128;
                    int i2 = i % 2;
                }
            }

            @Override // br.com.xpinc.termspolicy.core.TermsPolicy.Environment
            public final String ColorUtils() {
                int i = 2 % 2;
                int i2 = ColorUtils;
                int i3 = i2 + 19;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                String str = this.ColorUtils;
                int i5 = i2 + 35;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return str;
            }

            public /* synthetic */ Clear(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\n\u001a\u00020\u00028\u0011X\u0090\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0002\r\u000e"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$InfoMoney;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment;", "", "p0", "<init>", "(Ljava/lang/String;)V", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtils", "()Ljava/lang/String;", "ColorUtilsCompanion", "PRD", "OTHER", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$InfoMoney$OTHER;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$InfoMoney$PRD;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static abstract class InfoMoney extends Environment {
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            private final String ColorUtilsCompanion;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$InfoMoney$PRD;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$InfoMoney;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final class PRD extends InfoMoney {
                private static int ColorUtilsCompanion = 1;
                public static final PRD INSTANCE = new PRD();
                private static int IsEnabledMessageCompanion;

                private PRD() {
                    super("https://api.infomoney.com.br/", null);
                }

                static {
                    int i = ColorUtilsCompanion + 71;
                    IsEnabledMessageCompanion = i % 128;
                    if (i % 2 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }

            private InfoMoney(String str) {
                super(str, null);
                this.ColorUtilsCompanion = str;
            }

            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\n8\u0011X\u0090\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\f"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$InfoMoney$OTHER;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$InfoMoney;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
            public static final /* data */ class OTHER extends InfoMoney {
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
                private final String IsEnabledMessage;

                public final String toString() {
                    int i = 2 % 2;
                    String str = this.IsEnabledMessage;
                    StringBuilder sb = new StringBuilder("OTHER(IsEnabledMessage=");
                    sb.append(str);
                    sb.append(")");
                    String string = sb.toString();
                    int i2 = IsEnabledMessageCompanion + 73;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    return string;
                }

                public final int hashCode() {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessageCompanion + 27;
                    IsEnabledMessage = i2 % 128;
                    int i3 = i2 % 2;
                    int iHashCode = this.IsEnabledMessage.hashCode();
                    int i4 = IsEnabledMessage + 89;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        return iHashCode;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                @Override // br.com.xpinc.termspolicy.core.TermsPolicy.Environment.InfoMoney, br.com.xpinc.termspolicy.core.TermsPolicy.Environment
                public final String ColorUtils() {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 93;
                    int i3 = i2 % 128;
                    IsEnabledMessageCompanion = i3;
                    int i4 = i2 % 2;
                    String str = this.IsEnabledMessage;
                    int i5 = i3 + 15;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 != 0) {
                        return str;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }

                public final boolean equals(Object p0) {
                    int i = 2 % 2;
                    int i2 = IsEnabledMessage + 47;
                    int i3 = i2 % 128;
                    IsEnabledMessageCompanion = i3;
                    int i4 = i2 % 2;
                    if (this == p0) {
                        return true;
                    }
                    if (p0 instanceof OTHER) {
                        return Intrinsics.areEqual(this.IsEnabledMessage, ((OTHER) p0).IsEnabledMessage);
                    }
                    int i5 = i3 + 99;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 != 0) {
                        return false;
                    }
                    throw null;
                }
            }

            @Override // br.com.xpinc.termspolicy.core.TermsPolicy.Environment
            public String ColorUtils() {
                int i = 2 % 2;
                int i2 = FlutterError + 27;
                int i3 = i2 % 128;
                IsEnabledMessageCompanion = i3;
                int i4 = i2 % 2;
                String str = this.ColorUtilsCompanion;
                int i5 = i3 + 81;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return str;
            }

            public /* synthetic */ InfoMoney(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\n8\u0011X\u0090\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\fR\u001c\u0010\u000f\u001a\u00020\n8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\fR\u001c\u0010\u0012\u001a\u00020\n8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0011\u0010\fR\u001c\u0010\u0011\u001a\u00020\n8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u0010\u0010\u000e\u001a\u0004\b\r\u0010\fR\u001c\u0010\r\u001a\u00020\n8\u0007@\u0006X\u0087\f¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0010\u0010\f"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$CustomUrls;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "ColorUtils", "ColorUtilsCompanion", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class CustomUrls extends Environment {
            private static int Messages_gKt = 0;
            private static int WakelockPlusApiCompanion = 1;

            /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
            private String IsEnabledMessageCompanion;

            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
            private String IsEnabledMessage;

            /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
            private final String ColorUtilsCompanion;

            /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
            private String ColorUtils;

            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
            private String FlutterError;

            public final String toString() {
                int i = 2 % 2;
                String str = this.ColorUtilsCompanion;
                String str2 = this.ColorUtils;
                String str3 = this.IsEnabledMessageCompanion;
                String str4 = this.IsEnabledMessage;
                String str5 = this.FlutterError;
                StringBuilder sb = new StringBuilder("CustomUrls(ColorUtilsCompanion=");
                sb.append(str);
                sb.append(", ColorUtils=");
                sb.append(str2);
                sb.append(", IsEnabledMessageCompanion=");
                sb.append(str3);
                sb.append(", IsEnabledMessage=");
                sb.append(str4);
                sb.append(", FlutterError=");
                sb.append(str5);
                sb.append(")");
                String string = sb.toString();
                int i2 = WakelockPlusApiCompanion + 75;
                Messages_gKt = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 7 / 0;
                }
                return string;
            }

            public final int hashCode() {
                int i = 2 % 2;
                int i2 = WakelockPlusApiCompanion + 119;
                Messages_gKt = i2 % 128;
                int i3 = i2 % 2;
                int iHashCode = (((((((this.ColorUtilsCompanion.hashCode() * 31) + this.ColorUtils.hashCode()) * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + this.IsEnabledMessage.hashCode()) * 31) + this.FlutterError.hashCode();
                int i4 = WakelockPlusApiCompanion + 111;
                Messages_gKt = i4 % 128;
                if (i4 % 2 == 0) {
                    return iHashCode;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            public final String IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = WakelockPlusApiCompanion + 55;
                Messages_gKt = i2 % 128;
                int i3 = i2 % 2;
                String str = this.ColorUtils;
                if (i3 != 0) {
                    int i4 = 43 / 0;
                }
                return str;
            }

            public final String FlutterError() {
                int i = 2 % 2;
                int i2 = Messages_gKt;
                int i3 = i2 + 1;
                WakelockPlusApiCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                String str = this.IsEnabledMessage;
                int i4 = i2 + 79;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
                return str;
            }

            public final String IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = WakelockPlusApiCompanion;
                int i3 = i2 + 59;
                Messages_gKt = i3 % 128;
                int i4 = i3 % 2;
                String str = this.IsEnabledMessageCompanion;
                int i5 = i2 + 81;
                Messages_gKt = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 30 / 0;
                }
                return str;
            }

            public final String ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = WakelockPlusApiCompanion + 63;
                int i3 = i2 % 128;
                Messages_gKt = i3;
                int i4 = i2 % 2;
                String str = this.FlutterError;
                int i5 = i3 + 109;
                WakelockPlusApiCompanion = i5 % 128;
                int i6 = i5 % 2;
                return str;
            }

            @Override // br.com.xpinc.termspolicy.core.TermsPolicy.Environment
            public final String ColorUtils() {
                int i = 2 % 2;
                int i2 = WakelockPlusApiCompanion + 55;
                Messages_gKt = i2 % 128;
                if (i2 % 2 == 0) {
                    return this.ColorUtilsCompanion;
                }
                throw null;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof CustomUrls)) {
                    int i2 = Messages_gKt + 67;
                    WakelockPlusApiCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    return false;
                }
                CustomUrls customUrls = (CustomUrls) p0;
                if (!Intrinsics.areEqual(this.ColorUtilsCompanion, customUrls.ColorUtilsCompanion) || !Intrinsics.areEqual(this.ColorUtils, customUrls.ColorUtils)) {
                    return false;
                }
                if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, customUrls.IsEnabledMessageCompanion)) {
                    int i4 = WakelockPlusApiCompanion + 25;
                    Messages_gKt = i4 % 128;
                    int i5 = i4 % 2;
                    return false;
                }
                if (Intrinsics.areEqual(this.IsEnabledMessage, customUrls.IsEnabledMessage)) {
                    return Intrinsics.areEqual(this.FlutterError, customUrls.FlutterError);
                }
                int i6 = WakelockPlusApiCompanion + 69;
                Messages_gKt = i6 % 128;
                if (i6 % 2 == 0) {
                    return false;
                }
                throw null;
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\u00020\n8\u0011X\u0090\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\f"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment$CustomDomain;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final /* data */ class CustomDomain extends Environment {
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
            private final String IsEnabledMessageCompanion;

            public final String toString() {
                int i = 2 % 2;
                String str = this.IsEnabledMessageCompanion;
                StringBuilder sb = new StringBuilder("CustomDomain(IsEnabledMessageCompanion=");
                sb.append(str);
                sb.append(")");
                String string = sb.toString();
                int i2 = FlutterError + 11;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 79 / 0;
                }
                return string;
            }

            public final int hashCode() {
                int iHashCode;
                int i = 2 % 2;
                int i2 = FlutterError + 43;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    iHashCode = this.IsEnabledMessageCompanion.hashCode();
                    int i3 = 34 / 0;
                } else {
                    iHashCode = this.IsEnabledMessageCompanion.hashCode();
                }
                int i4 = ColorUtilsCompanion + 55;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return iHashCode;
            }

            @Override // br.com.xpinc.termspolicy.core.TermsPolicy.Environment
            public final String ColorUtils() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 61;
                int i3 = i2 % 128;
                FlutterError = i3;
                int i4 = i2 % 2;
                String str = this.IsEnabledMessageCompanion;
                int i5 = i3 + 63;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 34 / 0;
                }
                return str;
            }

            public final boolean equals(Object p0) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion;
                int i3 = i2 + 39;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                if (this == p0) {
                    return true;
                }
                if (!(p0 instanceof CustomDomain)) {
                    int i4 = i2 + 13;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    return false;
                }
                if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, ((CustomDomain) p0).IsEnabledMessageCompanion)) {
                    return true;
                }
                int i6 = ColorUtilsCompanion + 99;
                int i7 = i6 % 128;
                FlutterError = i7;
                int i8 = i6 % 2;
                int i9 = i7 + 63;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                return false;
            }
        }

        public String ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 35;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.ColorUtilsCompanion;
            int i5 = i2 + 49;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public /* synthetic */ Environment(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }
    }

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0007\u0013\u0014\u0015\u0016\u0017\u0018\u0019R\u001a\u0010\u0007\u001a\u00020\u00028\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\f\u001a\u00020\b8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\r8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\f\u0010\u000fR \u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\r0\u00108\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\f\u0010\u0011\u001a\u0004\b\t\u0010\u0012\u0082\u0001\u0007\u001a\u001b\u001c\u001d\u001e\u001f "}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings;", "", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand;", "ColorUtilsCompanion", "()Lbr/com/xpinc/termspolicy/core/TermsPolicy$Brand;", "FlutterError", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment;", "ColorUtils", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment;", "()Lbr/com/xpinc/termspolicy/core/TermsPolicy$Environment;", "IsEnabledMessage", "Lokhttp3/Interceptor;", "Lokhttp3/Interceptor;", "()Lokhttp3/Interceptor;", "", "Ljava/util/List;", "()Ljava/util/List;", "RicoLegacy", "Rico", "XP", "Clear", "InfoMoney", "CustomDomain", "CustomUrls", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings$Clear;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings$CustomDomain;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings$CustomUrls;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings$InfoMoney;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings$Rico;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings$RicoLegacy;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings$XP;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class Settings {
        private static int FlutterError = 0;
        private static int ToggleMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final Environment IsEnabledMessage;
        private final Interceptor ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final List<Interceptor> IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final Brand FlutterError;

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings$Clear;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Clear extends Settings {
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings$CustomDomain;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class CustomDomain extends Settings {
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings$CustomUrls;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class CustomUrls extends Settings {
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings$InfoMoney;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class InfoMoney extends Settings {
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings$Rico;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Rico extends Settings {
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings$RicoLegacy;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class RicoLegacy extends Settings {
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings$XP;", "Lbr/com/xpinc/termspolicy/core/TermsPolicy$Settings;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class XP extends Settings {
        }

        public final List<Interceptor> ColorUtils() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 33;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            List<Interceptor> list = this.IsEnabledMessageCompanion;
            int i5 = i3 + 45;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        public final Environment IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 93;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Environment environment = this.IsEnabledMessage;
            int i5 = i2 + 37;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return environment;
        }

        public final Brand ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 65;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.FlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Interceptor IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion;
            int i3 = i2 + 51;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Interceptor interceptor = this.ColorUtilsCompanion;
            int i5 = i2 + 77;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return interceptor;
        }
    }

    static {
        int i = FlutterError + 65;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 90 / 0;
        }
    }
}
