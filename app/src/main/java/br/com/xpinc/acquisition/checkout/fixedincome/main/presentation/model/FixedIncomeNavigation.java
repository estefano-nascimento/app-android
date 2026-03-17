package br.com.xpinc.acquisition.checkout.fixedincome.main.presentation.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionRequestBodyVO;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation;", "", "WebView", "Navigation", "Deeplink", "Signature", "DatePicker", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation$DatePicker;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation$Deeplink;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation$Navigation;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation$Signature;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation$WebView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FixedIncomeNavigation {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation$WebView;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation;", "", "url", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation$WebView;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUrl"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class WebView implements FixedIncomeNavigation {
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
            int i2 = IsEnabledMessage + 19;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 69;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.url.hashCode();
            int i4 = ColorUtilsCompanion + 89;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getUrl() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 109;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.url;
            int i5 = i2 + 5;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessage + 119;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof WebView)) {
                int i4 = ColorUtilsCompanion + 123;
                IsEnabledMessage = i4 % 128;
                return i4 % 2 != 0;
            }
            if (Intrinsics.areEqual(this.url, ((WebView) other).url)) {
                return true;
            }
            int i5 = ColorUtilsCompanion + 31;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }

        public final WebView copy(String url) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(url, "");
            WebView webView = new WebView(url);
            int i2 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return webView;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 83;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.url;
            int i5 = i2 + 123;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ WebView copy$default(WebView webView, String str, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtilsCompanion;
                int i4 = i3 + 109;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                String str2 = webView.url;
                int i6 = i3 + 51;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 4 % 4;
                }
                str = str2;
            }
            return webView.copy(str);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation$Navigation;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeScreens;", "screen", "", "path", "", "finishCurrentScreen", "<init>", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeScreens;Ljava/lang/String;Z)V", "component1", "()Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeScreens;", "component2", "()Ljava/lang/String;", "component3", "()Z", "copy", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeScreens;Ljava/lang/String;Z)Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation$Navigation;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeScreens;", "getScreen", "Ljava/lang/String;", "getPath", "Z", "getFinishCurrentScreen"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Navigation implements FixedIncomeNavigation {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private final boolean finishCurrentScreen;
        private final String path;
        private final FixedIncomeScreens screen;

        public Navigation(FixedIncomeScreens fixedIncomeScreens, String str, boolean z) {
            Intrinsics.checkNotNullParameter(fixedIncomeScreens, "");
            Intrinsics.checkNotNullParameter(str, "");
            this.screen = fixedIncomeScreens;
            this.path = str;
            this.finishCurrentScreen = z;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Navigation(FixedIncomeScreens fixedIncomeScreens, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 4) != 0) {
                int i2 = IsEnabledMessage;
                int i3 = i2 + 91;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 59;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 2 % 2;
                }
                z = false;
            }
            this(fixedIncomeScreens, str, z);
        }

        public final String toString() {
            int i = 2 % 2;
            FixedIncomeScreens fixedIncomeScreens = this.screen;
            String str = this.path;
            boolean z = this.finishCurrentScreen;
            StringBuilder sb = new StringBuilder("Navigation(screen=");
            sb.append(fixedIncomeScreens);
            sb.append(", path=");
            sb.append(str);
            sb.append(", finishCurrentScreen=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 99;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 11 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 91;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((this.screen.hashCode() * 31) + this.path.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.finishCurrentScreen);
            int i4 = IsEnabledMessage + 9;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final FixedIncomeScreens getScreen() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 21;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.screen;
            }
            throw null;
        }

        public final String getPath() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 51;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            String str = this.path;
            int i4 = i3 + 1;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final boolean getFinishCurrentScreen() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 37;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            boolean z = this.finishCurrentScreen;
            int i5 = i3 + 49;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Navigation)) {
                int i2 = ColorUtilsCompanion + 19;
                IsEnabledMessage = i2 % 128;
                return i2 % 2 == 0;
            }
            Navigation navigation = (Navigation) other;
            if (this.screen != navigation.screen) {
                int i3 = IsEnabledMessage + 29;
                ColorUtilsCompanion = i3 % 128;
                return i3 % 2 != 0;
            }
            if (!Intrinsics.areEqual(this.path, navigation.path)) {
                return false;
            }
            if (this.finishCurrentScreen == navigation.finishCurrentScreen) {
                return true;
            }
            int i4 = ColorUtilsCompanion + 83;
            int i5 = i4 % 128;
            IsEnabledMessage = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 85;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        public final Navigation copy(FixedIncomeScreens screen, String path, boolean finishCurrentScreen) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(screen, "");
            Intrinsics.checkNotNullParameter(path, "");
            Navigation navigation = new Navigation(screen, path, finishCurrentScreen);
            int i2 = IsEnabledMessage + 85;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return navigation;
        }

        public final boolean component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 49;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            boolean z = this.finishCurrentScreen;
            int i4 = i2 + 75;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return z;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 103;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.path;
            int i4 = i3 + 7;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final FixedIncomeScreens component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 21;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            FixedIncomeScreens fixedIncomeScreens = this.screen;
            int i5 = i2 + 89;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return fixedIncomeScreens;
        }

        public static /* synthetic */ Navigation copy$default(Navigation navigation, FixedIncomeScreens fixedIncomeScreens, String str, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtilsCompanion + 93;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                fixedIncomeScreens = navigation.screen;
            }
            if ((i & 2) != 0) {
                int i5 = IsEnabledMessage;
                int i6 = i5 + 123;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                String str2 = navigation.path;
                int i8 = i5 + 13;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 3 / 3;
                }
                str = str2;
            }
            if ((i & 4) != 0) {
                z = navigation.finishCurrentScreen;
            }
            return navigation.copy(fixedIncomeScreens, str, z);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation$Deeplink;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation;", "", "path", "", "clearStack", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation$Deeplink;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getPath", "Z", "getClearStack"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Deeplink implements FixedIncomeNavigation {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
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
            int i2 = FlutterError + 27;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 27;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.path.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.clearStack);
            int i4 = FlutterError + 95;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getPath() {
            int i = 2 % 2;
            int i2 = FlutterError + 105;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.path;
            }
            throw null;
        }

        public final boolean getClearStack() {
            int i = 2 % 2;
            int i2 = FlutterError + 11;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            boolean z = this.clearStack;
            if (i3 != 0) {
                int i4 = 96 / 0;
            }
            return z;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Deeplink)) {
                return false;
            }
            Deeplink deeplink = (Deeplink) other;
            if (Intrinsics.areEqual(this.path, deeplink.path)) {
                if (this.clearStack != deeplink.clearStack) {
                    return false;
                }
                int i2 = FlutterError + 13;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            int i4 = IsEnabledMessage;
            int i5 = i4 + 55;
            FlutterError = i5 % 128;
            boolean z = i5 % 2 == 0;
            int i6 = i4 + 23;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return z;
        }

        public final Deeplink copy(String path, boolean clearStack) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(path, "");
            Deeplink deeplink = new Deeplink(path, clearStack);
            int i2 = IsEnabledMessage + 39;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 21 / 0;
            }
            return deeplink;
        }

        public final boolean component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 99;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            boolean z = this.clearStack;
            int i5 = i3 + 15;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 95;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.path;
            int i5 = i2 + 9;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public static /* synthetic */ Deeplink copy$default(Deeplink deeplink, String str, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessage + 3;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    str = deeplink.path;
                    int i4 = 62 / 0;
                } else {
                    str = deeplink.path;
                }
            }
            if ((i & 2) != 0) {
                int i5 = FlutterError + 99;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    boolean z2 = deeplink.clearStack;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                z = deeplink.clearStack;
            }
            return deeplink.copy(str, z);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation$Signature;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation;", "", "path", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;", "requestBody", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;)Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation$Signature;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getPath", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;", "getRequestBody"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Signature implements FixedIncomeNavigation {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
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
            int i2 = IsEnabledMessageCompanion + 79;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i;
            int i2 = 2 % 2;
            int iHashCode = this.path.hashCode();
            AcquisitionRequestBodyVO acquisitionRequestBodyVO = this.requestBody;
            if (acquisitionRequestBodyVO == null) {
                int i3 = IsEnabledMessageCompanion + 3;
                ColorUtils = i3 % 128;
                i = 1 ^ (i3 % 2 == 0 ? 0 : 1);
            } else {
                int iHashCode2 = acquisitionRequestBodyVO.hashCode();
                int i4 = ColorUtils + 29;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                i = iHashCode2;
            }
            return (iHashCode * 31) + i;
        }

        public final AcquisitionRequestBodyVO getRequestBody() {
            int i = 2 % 2;
            int i2 = ColorUtils + 121;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionRequestBodyVO acquisitionRequestBodyVO = this.requestBody;
            if (i3 != 0) {
                int i4 = 40 / 0;
            }
            return acquisitionRequestBodyVO;
        }

        public final String getPath() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 7;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.path;
            int i5 = i2 + 39;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 61;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (this == other) {
                int i5 = i4 + 65;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(other instanceof Signature)) {
                int i7 = i2 + 57;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            Signature signature = (Signature) other;
            if (!Intrinsics.areEqual(this.path, signature.path)) {
                int i9 = IsEnabledMessageCompanion + 125;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.requestBody, signature.requestBody)) {
                return true;
            }
            int i11 = ColorUtils + 25;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }

        public final Signature copy(String path, AcquisitionRequestBodyVO requestBody) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(path, "");
            Signature signature = new Signature(path, requestBody);
            int i2 = IsEnabledMessageCompanion + 5;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return signature;
        }

        public final AcquisitionRequestBodyVO component2() {
            int i = 2 % 2;
            int i2 = ColorUtils + 49;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            Object obj = null;
            if (i2 % 2 != 0) {
                throw null;
            }
            AcquisitionRequestBodyVO acquisitionRequestBodyVO = this.requestBody;
            int i4 = i3 + 25;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return acquisitionRequestBodyVO;
            }
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 17;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.path;
            int i5 = i3 + 41;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ Signature copy$default(Signature signature, String str, AcquisitionRequestBodyVO acquisitionRequestBodyVO, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 79;
            int i4 = i3 % 128;
            ColorUtils = i4;
            if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
                int i5 = i4 + 89;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                str = signature.path;
                if (i6 != 0) {
                    int i7 = 12 / 0;
                }
            }
            if ((i & 2) != 0) {
                acquisitionRequestBodyVO = signature.requestBody;
                int i8 = IsEnabledMessageCompanion + 115;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
            }
            return signature.copy(str, acquisitionRequestBodyVO);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation$DatePicker;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/main/presentation/model/FixedIncomeNavigation;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DatePicker implements FixedIncomeNavigation {
        private static int ColorUtils = 1;
        public static final DatePicker INSTANCE = new DatePicker();
        private static int IsEnabledMessageCompanion;

        private DatePicker() {
        }

        static {
            int i = IsEnabledMessageCompanion + 19;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }
}
