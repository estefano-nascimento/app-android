package br.com.xpinc.riskgenius.library.riskgenius;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\b\t\n\u000b\fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0005\r\u000e\u000f\u0010\u0011"}, d2 = {"Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment;", "", "<init>", "()V", "", "IsEnabledMessage", "()Ljava/lang/String;", "ColorUtils", "Prod", "Homol", "Develop", "Mock", "Custom", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment$Custom;", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment$Develop;", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment$Homol;", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment$Mock;", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment$Prod;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class XpRiskGeniusEnvironment {
    public abstract String IsEnabledMessage();

    private XpRiskGeniusEnvironment() {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\b\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment$Prod;", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment;", "", "p0", "<init>", "(Ljava/lang/String;)V", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessage", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Prod extends XpRiskGeniusEnvironment {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Prod(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = FlutterError + 125;
                int i3 = i2 % 128;
                IsEnabledMessageCompanion = i3;
                if (i2 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i4 = i3 + 107;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
                str = "https://api.xpi.com.br";
            }
            this(str);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Prod(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage = str;
        }

        @Override // br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusEnvironment
        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = FlutterError + 35;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.IsEnabledMessage;
            if (i3 == 0) {
                int i4 = 48 / 0;
            }
            return str;
        }

        public Prod() {
            this(null, 1, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\b\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment$Homol;", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment;", "", "p0", "<init>", "(Ljava/lang/String;)V", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Homol extends XpRiskGeniusEnvironment {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final String IsEnabledMessage;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Homol(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = ColorUtilsCompanion + 55;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i3 = 2 % 2;
                str = "https://api-hml.xpi.com.br/";
            }
            this(str);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private Homol(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage = str;
        }

        @Override // br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusEnvironment
        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 23;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.IsEnabledMessage;
            int i4 = i2 + 27;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public Homol() {
            this(null, 1, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\n\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment$Develop;", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment;", "", "p0", "<init>", "(Ljava/lang/String;)V", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessage", "()Ljava/lang/String;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Develop extends XpRiskGeniusEnvironment {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final String FlutterError;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Develop(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = ColorUtilsCompanion + 31;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 80 / 0;
                }
                int i4 = 2 % 2;
                str = "https://api-dsv.xpi.com.br/";
            }
            this(str);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private Develop(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.FlutterError = str;
        }

        @Override // br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusEnvironment
        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 109;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            String str = this.FlutterError;
            int i4 = i2 + 103;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public Develop() {
            this(null, 1, 0 == true ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b"}, d2 = {"Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment$Mock;", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment;", "", "p0", "<init>", "(Ljava/lang/String;)V", "IsEnabledMessage", "Ljava/lang/String;", "()Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Mock extends XpRiskGeniusEnvironment {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Mock(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = ColorUtils;
                int i3 = i2 + 43;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                int i4 = i2 + 23;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
                str = "https://api-dsv.xpi.com.br/wiremock/";
            }
            this(str);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private Mock(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtilsCompanion = str;
        }

        @Override // br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusEnvironment
        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtils + 33;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.ColorUtilsCompanion;
            }
            throw null;
        }

        public Mock() {
            this(null, 1, 0 == true ? 1 : 0);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment$Custom;", "Lbr/com/xpinc/riskgenius/library/riskgenius/XpRiskGeniusEnvironment;", "", "IsEnabledMessageCompanion", "Ljava/lang/String;", "IsEnabledMessage", "()Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Custom extends XpRiskGeniusEnvironment {
        private static int ColorUtils = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;

        @Override // br.com.xpinc.riskgenius.library.riskgenius.XpRiskGeniusEnvironment
        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 121;
            FlutterError = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.ColorUtilsCompanion;
            int i4 = i2 + 57;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            throw null;
        }
    }

    public /* synthetic */ XpRiskGeniusEnvironment(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
