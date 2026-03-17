package br.com.xpinc.treasury.main.presentation.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionRequestBodyVO;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t"}, d2 = {"Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryNavigation;", "", "WebView", "Navigation", "Deeplink", "Signature", "Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryNavigation$Deeplink;", "Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryNavigation$Navigation;", "Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryNavigation$Signature;", "Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryNavigation$WebView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ITreasuryNavigation {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryNavigation$WebView;", "Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryNavigation;", "", "url", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryNavigation$WebView;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUrl"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class WebView implements ITreasuryNavigation {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final String url;

        public WebView(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            this.url = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.url;
            StringBuilder sb = new StringBuilder("WebView(url=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 27;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 59;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.url.hashCode();
            int i4 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getUrl() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 3;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.url;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessage + 53;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (other instanceof WebView) {
                return Intrinsics.areEqual(this.url, ((WebView) other).url);
            }
            int i4 = IsEnabledMessage + 95;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final WebView copy(String url) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(url, "");
            WebView webView = new WebView(url);
            int i2 = IsEnabledMessage + 89;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return webView;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 13;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.url;
            int i5 = i2 + 105;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ WebView copy$default(WebView webView, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 99;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            if (i3 % 2 != 0 && (i & 1) != 0) {
                int i5 = i4 + 111;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    String str2 = webView.url;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str = webView.url;
                int i6 = i4 + 121;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
            }
            return webView.copy(str);
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ:\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b#\u0010\u000e"}, d2 = {"Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryNavigation$Navigation;", "Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryNavigation;", "Lbr/com/xpinc/treasury/main/presentation/model/TreasuryScreens;", "screen", "", "path", "", FirebaseAnalytics.Param.QUANTITY, "scheduleDate", "<init>", "(Lbr/com/xpinc/treasury/main/presentation/model/TreasuryScreens;Ljava/lang/String;DLjava/lang/String;)V", "component1", "()Lbr/com/xpinc/treasury/main/presentation/model/TreasuryScreens;", "component2", "()Ljava/lang/String;", "component3", "()D", "component4", "copy", "(Lbr/com/xpinc/treasury/main/presentation/model/TreasuryScreens;Ljava/lang/String;DLjava/lang/String;)Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryNavigation$Navigation;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/treasury/main/presentation/model/TreasuryScreens;", "getScreen", "Ljava/lang/String;", "getPath", "D", "getQuantity", "getScheduleDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Navigation implements ITreasuryNavigation {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final String path;
        private final double quantity;
        private final String scheduleDate;
        private final TreasuryScreens screen;

        public Navigation(TreasuryScreens treasuryScreens, String str, double d, String str2) {
            Intrinsics.checkNotNullParameter(treasuryScreens, "");
            Intrinsics.checkNotNullParameter(str, "");
            this.screen = treasuryScreens;
            this.path = str;
            this.quantity = d;
            this.scheduleDate = str2;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Navigation(TreasuryScreens treasuryScreens, String str, double d, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            String str3;
            if ((i & 8) != 0) {
                int i2 = FlutterError + 119;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                Object obj = null;
                if (i2 % 2 == 0) {
                    obj.hashCode();
                    throw null;
                }
                int i4 = i3 + 31;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 2 % 2;
                }
                str3 = null;
            } else {
                str3 = str2;
            }
            this(treasuryScreens, str, d, str3);
        }

        public final String toString() {
            int i = 2 % 2;
            TreasuryScreens treasuryScreens = this.screen;
            String str = this.path;
            double d = this.quantity;
            String str2 = this.scheduleDate;
            StringBuilder sb = new StringBuilder("Navigation(screen=");
            sb.append(treasuryScreens);
            sb.append(", path=");
            sb.append(str);
            sb.append(", quantity=");
            sb.append(d);
            sb.append(", scheduleDate=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 121;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 62 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 103;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                this.screen.hashCode();
                this.path.hashCode();
                UByte$$ExternalSyntheticBackport0.m(this.quantity);
                throw null;
            }
            int iHashCode = this.screen.hashCode();
            int iHashCode2 = this.path.hashCode();
            int iM = UByte$$ExternalSyntheticBackport0.m(this.quantity);
            String str = this.scheduleDate;
            int iHashCode3 = (((((iHashCode * 31) + iHashCode2) * 31) + iM) * 31) + (str == null ? 0 : str.hashCode());
            int i3 = FlutterError + 21;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                return iHashCode3;
            }
            obj.hashCode();
            throw null;
        }

        public final TreasuryScreens getScreen() {
            int i = 2 % 2;
            int i2 = FlutterError + 113;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.screen;
            }
            throw null;
        }

        public final String getScheduleDate() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 13;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.scheduleDate;
            int i5 = i3 + 123;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 60 / 0;
            }
            return str;
        }

        public final double getQuantity() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 79;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            double d = this.quantity;
            int i5 = i2 + 63;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return d;
        }

        public final String getPath() {
            int i = 2 % 2;
            int i2 = FlutterError + 15;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.path;
            int i5 = i3 + 119;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Navigation)) {
                int i2 = IsEnabledMessage + 77;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            Navigation navigation = (Navigation) other;
            if (this.screen != navigation.screen) {
                int i4 = FlutterError + 121;
                IsEnabledMessage = i4 % 128;
                return i4 % 2 == 0;
            }
            if (!Intrinsics.areEqual(this.path, navigation.path)) {
                return false;
            }
            if (Double.compare(this.quantity, navigation.quantity) != 0) {
                int i5 = FlutterError + 73;
                IsEnabledMessage = i5 % 128;
                return i5 % 2 == 0;
            }
            if (Intrinsics.areEqual(this.scheduleDate, navigation.scheduleDate)) {
                return true;
            }
            int i6 = FlutterError;
            int i7 = i6 + 27;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i6 + 27;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 != 0) {
                return false;
            }
            throw null;
        }

        public final Navigation copy(TreasuryScreens screen, String path, double quantity, String scheduleDate) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(screen, "");
            Intrinsics.checkNotNullParameter(path, "");
            Navigation navigation = new Navigation(screen, path, quantity, scheduleDate);
            int i2 = IsEnabledMessage + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return navigation;
        }

        public final String component4() {
            int i = 2 % 2;
            int i2 = FlutterError + 13;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            Object obj = null;
            if (i2 % 2 == 0) {
                throw null;
            }
            String str = this.scheduleDate;
            int i4 = i3 + 7;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public final double component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 123;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            double d = this.quantity;
            int i5 = i3 + 47;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return d;
        }

        public final String component2() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 111;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                str = this.path;
                int i4 = 91 / 0;
            } else {
                str = this.path;
            }
            int i5 = i3 + 99;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final TreasuryScreens component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 119;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            TreasuryScreens treasuryScreens = this.screen;
            int i5 = i3 + 109;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return treasuryScreens;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ Navigation copy$default(Navigation navigation, TreasuryScreens treasuryScreens, String str, double d, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 87;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
                treasuryScreens = navigation.screen;
            }
            TreasuryScreens treasuryScreens2 = treasuryScreens;
            if ((i & 2) != 0) {
                str = navigation.path;
            }
            String str3 = str;
            if ((i & 4) != 0) {
                int i5 = i4 + 107;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                d = navigation.quantity;
                if (i6 != 0) {
                    int i7 = 84 / 0;
                }
            }
            double d2 = d;
            if ((i & 8) != 0) {
                int i8 = FlutterError + 65;
                IsEnabledMessage = i8 % 128;
                if (i8 % 2 == 0) {
                    String str4 = navigation.scheduleDate;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str2 = navigation.scheduleDate;
            }
            return navigation.copy(treasuryScreens2, str3, d2, str2);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryNavigation$Deeplink;", "Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryNavigation;", "", "path", "", "clearStack", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryNavigation$Deeplink;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getPath", "Z", "getClearStack"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Deeplink implements ITreasuryNavigation {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final boolean clearStack;
        private final String path;

        public Deeplink(String str, boolean z) {
            Intrinsics.checkNotNullParameter(str, "");
            this.path = str;
            this.clearStack = z;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.path;
            boolean z = this.clearStack;
            StringBuilder sb = new StringBuilder("Deeplink(path=");
            sb.append(str);
            sb.append(", clearStack=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 67;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 42 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 103;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.path.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.clearStack);
            int i4 = FlutterError + 111;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getPath() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 3;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.path;
            int i5 = i2 + 29;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean getClearStack() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 49;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.clearStack;
            int i5 = i2 + 105;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
        
            r6 = 71 / 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
        
            if ((r6 instanceof br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink) != false) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
        
            r1 = r1 + 89;
            br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink.FlutterError = r1 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0030, code lost:
        
            if ((r1 % 2) == 0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
        
            r6 = (br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink) r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.path, r6.path) != false) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0040, code lost:
        
            r6 = br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink.FlutterError + 43;
            br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink.IsEnabledMessageCompanion = r6 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
        
            if ((r6 % 2) != 0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
        
            if (r5.clearStack == r6.clearStack) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0054, code lost:
        
            r6 = br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink.FlutterError;
            r1 = r6 + 41;
            br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink.IsEnabledMessageCompanion = r1 % 128;
            r1 = r1 % 2;
            r6 = r6 + 53;
            br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink.IsEnabledMessageCompanion = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0064, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0065, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r1 = r1 + 115;
            br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink.FlutterError = r1 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        
            if ((r1 % 2) == 0) goto L11;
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
                int r1 = br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink.IsEnabledMessageCompanion
                int r2 = r1 + 23
                int r3 = r2 % 128
                br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink.FlutterError = r3
                int r2 = r2 % r0
                r3 = 1
                r4 = 0
                if (r2 == 0) goto L16
                r2 = 45
                int r2 = r2 / r4
                if (r5 != r6) goto L25
                goto L18
            L16:
                if (r5 != r6) goto L25
            L18:
                int r1 = r1 + 115
                int r6 = r1 % 128
                br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink.FlutterError = r6
                int r1 = r1 % r0
                if (r1 == 0) goto L24
                r6 = 71
                int r6 = r6 / r4
            L24:
                return r3
            L25:
                boolean r2 = r6 instanceof br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink
                if (r2 != 0) goto L34
                int r1 = r1 + 89
                int r6 = r1 % 128
                br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink.FlutterError = r6
                int r1 = r1 % r0
                if (r1 == 0) goto L33
                return r3
            L33:
                return r4
            L34:
                br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation$Deeplink r6 = (br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink) r6
                java.lang.String r1 = r5.path
                java.lang.String r2 = r6.path
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                if (r1 != 0) goto L4e
                int r6 = br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink.FlutterError
                int r6 = r6 + 43
                int r1 = r6 % 128
                br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink.IsEnabledMessageCompanion = r1
                int r6 = r6 % r0
                if (r6 != 0) goto L4c
                goto L4d
            L4c:
                r3 = r4
            L4d:
                return r3
            L4e:
                boolean r1 = r5.clearStack
                boolean r6 = r6.clearStack
                if (r1 == r6) goto L65
                int r6 = br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink.FlutterError
                int r1 = r6 + 41
                int r2 = r1 % 128
                br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                int r6 = r6 + 53
                int r1 = r6 % 128
                br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink.IsEnabledMessageCompanion = r1
                int r6 = r6 % r0
                return r4
            L65:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Deeplink.equals(java.lang.Object):boolean");
        }

        public final Deeplink copy(String path, boolean clearStack) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(path, "");
            Deeplink deeplink = new Deeplink(path, clearStack);
            int i2 = IsEnabledMessageCompanion + 97;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 65 / 0;
            }
            return deeplink;
        }

        public final boolean component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 23;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.clearStack;
            int i5 = i2 + 53;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return z;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 97;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.path;
            }
            throw null;
        }

        public static /* synthetic */ Deeplink copy$default(Deeplink deeplink, String str, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 125;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
                str = deeplink.path;
            }
            if ((i & 2) != 0) {
                int i5 = i3 + 77;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                z = deeplink.clearStack;
                if (i6 == 0) {
                    int i7 = 4 / 0;
                }
            }
            return deeplink.copy(str, z);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b"}, d2 = {"Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryNavigation$Signature;", "Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryNavigation;", "", "path", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;", "requestBody", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;)Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryNavigation$Signature;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getPath", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;", "getRequestBody"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Signature implements ITreasuryNavigation {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final String path;
        private final AcquisitionRequestBodyVO requestBody;

        public Signature(String str, AcquisitionRequestBodyVO acquisitionRequestBodyVO) {
            Intrinsics.checkNotNullParameter(str, "");
            this.path = str;
            this.requestBody = acquisitionRequestBodyVO;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.path;
            AcquisitionRequestBodyVO acquisitionRequestBodyVO = this.requestBody;
            StringBuilder sb = new StringBuilder("Signature(path=");
            sb.append(str);
            sb.append(", requestBody=");
            sb.append(acquisitionRequestBodyVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 113;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0028 A[PHI: r1 r3
          0x0028: PHI (r1v9 int) = (r1v5 int), (r1v11 int) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]
          0x0028: PHI (r3v1 br.com.xpinc.acquisition.components.model.vo.AcquisitionRequestBodyVO) = 
          (r3v0 br.com.xpinc.acquisition.components.model.vo.AcquisitionRequestBodyVO)
          (r3v5 br.com.xpinc.acquisition.components.model.vo.AcquisitionRequestBodyVO)
         binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int hashCode() {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Signature.ColorUtilsCompanion
                int r1 = r1 + 121
                int r2 = r1 % 128
                br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Signature.IsEnabledMessage = r2
                int r1 = r1 % r0
                r2 = 0
                if (r1 == 0) goto L1d
                java.lang.String r1 = r5.path
                int r1 = r1.hashCode()
                br.com.xpinc.acquisition.components.model.vo.AcquisitionRequestBodyVO r3 = r5.requestBody
                r4 = 98
                int r4 = r4 / r2
                if (r3 != 0) goto L28
                goto L35
            L1d:
                java.lang.String r1 = r5.path
                int r1 = r1.hashCode()
                br.com.xpinc.acquisition.components.model.vo.AcquisitionRequestBodyVO r3 = r5.requestBody
                if (r3 != 0) goto L28
                goto L35
            L28:
                int r2 = r3.hashCode()
                int r3 = br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Signature.ColorUtilsCompanion
                int r3 = r3 + 91
                int r4 = r3 % 128
                br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Signature.IsEnabledMessage = r4
                int r3 = r3 % r0
            L35:
                int r1 = r1 * 31
                int r1 = r1 + r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.treasury.main.presentation.model.ITreasuryNavigation.Signature.hashCode():int");
        }

        public final AcquisitionRequestBodyVO getRequestBody() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 85;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            AcquisitionRequestBodyVO acquisitionRequestBodyVO = this.requestBody;
            int i5 = i3 + 91;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 62 / 0;
            }
            return acquisitionRequestBodyVO;
        }

        public final String getPath() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 105;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.path;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 81;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            if (this == other) {
                int i5 = i3 + 15;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 3 / 0;
                }
                return true;
            }
            if (other instanceof Signature) {
                if (!Intrinsics.areEqual(this.path, ((Signature) other).path)) {
                    int i7 = IsEnabledMessage + 65;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    return false;
                }
                if (!(!Intrinsics.areEqual(this.requestBody, r6.requestBody))) {
                    return true;
                }
            }
            return false;
        }

        public final Signature copy(String path, AcquisitionRequestBodyVO requestBody) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(path, "");
            Signature signature = new Signature(path, requestBody);
            int i2 = ColorUtilsCompanion + 59;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return signature;
            }
            throw null;
        }

        public final AcquisitionRequestBodyVO component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 117;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            AcquisitionRequestBodyVO acquisitionRequestBodyVO = this.requestBody;
            int i5 = i2 + 39;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 4 / 0;
            }
            return acquisitionRequestBodyVO;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 19;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            String str = this.path;
            int i4 = i3 + 59;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public static /* synthetic */ Signature copy$default(Signature signature, String str, AcquisitionRequestBodyVO acquisitionRequestBodyVO, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessage + 87;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    String str2 = signature.path;
                    throw null;
                }
                str = signature.path;
            }
            if ((i & 2) != 0) {
                int i4 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    acquisitionRequestBodyVO = signature.requestBody;
                    int i5 = 54 / 0;
                } else {
                    acquisitionRequestBodyVO = signature.requestBody;
                }
            }
            return signature.copy(str, acquisitionRequestBodyVO);
        }
    }
}
