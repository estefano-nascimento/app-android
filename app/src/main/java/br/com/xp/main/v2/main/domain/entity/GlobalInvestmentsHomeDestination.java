package br.com.xp.main.v2.main.domain.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xp/main/v2/main/domain/entity/GlobalInvestmentsHomeDestination;", "", "<init>", "()V", "ShowInvestmentsHome", "RedirectToDigitalUs", "Lbr/com/xp/main/v2/main/domain/entity/GlobalInvestmentsHomeDestination$RedirectToDigitalUs;", "Lbr/com/xp/main/v2/main/domain/entity/GlobalInvestmentsHomeDestination$ShowInvestmentsHome;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class GlobalInvestmentsHomeDestination {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/main/v2/main/domain/entity/GlobalInvestmentsHomeDestination$ShowInvestmentsHome;", "Lbr/com/xp/main/v2/main/domain/entity/GlobalInvestmentsHomeDestination;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowInvestmentsHome extends GlobalInvestmentsHomeDestination {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final ShowInvestmentsHome INSTANCE = new ShowInvestmentsHome();

        private ShowInvestmentsHome() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 99;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    private GlobalInvestmentsHomeDestination() {
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lbr/com/xp/main/v2/main/domain/entity/GlobalInvestmentsHomeDestination$RedirectToDigitalUs;", "Lbr/com/xp/main/v2/main/domain/entity/GlobalInvestmentsHomeDestination;", "deeplink", "", "<init>", "(Ljava/lang/String;)V", "getDeeplink", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "main_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class RedirectToDigitalUs extends GlobalInvestmentsHomeDestination {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RedirectToDigitalUs(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.FlutterError = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.FlutterError;
            StringBuilder sb = new StringBuilder("RedirectToDigitalUs(deeplink=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 59;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 3;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.FlutterError;
            if (i3 == 0) {
                return str.hashCode();
            }
            str.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 29;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.FlutterError;
            int i4 = i2 + 1;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 67;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (this == other) {
                int i5 = i4 + 33;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(other instanceof RedirectToDigitalUs)) {
                int i7 = i2 + 117;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.FlutterError, ((RedirectToDigitalUs) other).FlutterError)) {
                return true;
            }
            int i9 = IsEnabledMessageCompanion + 37;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }

        private static RedirectToDigitalUs FlutterError(String str) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            RedirectToDigitalUs redirectToDigitalUs = new RedirectToDigitalUs(str);
            int i2 = IsEnabledMessageCompanion + 109;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return redirectToDigitalUs;
        }

        public static /* synthetic */ RedirectToDigitalUs copy$default(RedirectToDigitalUs redirectToDigitalUs, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 57;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                str = redirectToDigitalUs.FlutterError;
                int i6 = i4 + 15;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            return FlutterError(str);
        }
    }

    public /* synthetic */ GlobalInvestmentsHomeDestination(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
