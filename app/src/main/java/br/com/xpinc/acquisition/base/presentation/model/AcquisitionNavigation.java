package br.com.xpinc.acquisition.base.presentation.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionRequestBodyVO;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0001:\u0004\u0003\u0004\u0005\u0006\u0082\u0001\u0004\u0007\b\t\n"}, d2 = {"Lbr/com/xpinc/acquisition/base/presentation/model/AcquisitionNavigation;", "", "T", "WebView", "Navigation", "Deeplink", "Signature", "Lbr/com/xpinc/acquisition/base/presentation/model/AcquisitionNavigation$Deeplink;", "Lbr/com/xpinc/acquisition/base/presentation/model/AcquisitionNavigation$Navigation;", "Lbr/com/xpinc/acquisition/base/presentation/model/AcquisitionNavigation$Signature;", "Lbr/com/xpinc/acquisition/base/presentation/model/AcquisitionNavigation$WebView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface AcquisitionNavigation<T> {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ \u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\t"}, d2 = {"Lbr/com/xpinc/acquisition/base/presentation/model/AcquisitionNavigation$WebView;", "", "T", "Lbr/com/xpinc/acquisition/base/presentation/model/AcquisitionNavigation;", "", "url", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/presentation/model/AcquisitionNavigation$WebView;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUrl"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class WebView<T> implements AcquisitionNavigation<T> {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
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
            int i2 = IsEnabledMessage + 35;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 125;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.url;
            if (i3 == 0) {
                return str.hashCode();
            }
            str.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getUrl() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 25;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.url;
            int i4 = i2 + 115;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof WebView)) {
                return false;
            }
            if (Intrinsics.areEqual(this.url, ((WebView) other).url)) {
                int i2 = IsEnabledMessage + 47;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            int i4 = IsEnabledMessage + 83;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final WebView<T> copy(String url) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(url, "");
            WebView<T> webView = new WebView<>(url);
            int i2 = IsEnabledMessageCompanion + 49;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 40 / 0;
            }
            return webView;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.url;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ WebView copy$default(WebView webView, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 35;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            if (i3 % 2 == 0 && (i & 1) != 0) {
                str = webView.url;
                int i5 = i4 + 75;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
            return webView.copy(str);
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B#\u0012\u0006\u0010\u0004\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00028\u0001HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ6\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0018\u0010\rR\u0017\u0010\u0004\u001a\u00028\u00018\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001d\u0010\r"}, d2 = {"Lbr/com/xpinc/acquisition/base/presentation/model/AcquisitionNavigation$Navigation;", "", "T", "Lbr/com/xpinc/acquisition/base/presentation/model/AcquisitionNavigation;", "screen", "", "path", "signatureKeys", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/Object;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/presentation/model/AcquisitionNavigation$Navigation;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/Object;", "getScreen", "Ljava/lang/String;", "getPath", "getSignatureKeys"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Navigation<T> implements AcquisitionNavigation<T> {
        private static int ColorUtils = 1;
        private static int FlutterError;
        private final String path;
        private final T screen;
        private final String signatureKeys;

        public Navigation(T t, String str, String str2) {
            Intrinsics.checkNotNullParameter(t, "");
            Intrinsics.checkNotNullParameter(str, "");
            this.screen = t;
            this.path = str;
            this.signatureKeys = str2;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Navigation(Object obj, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 4) != 0) {
                int i2 = ColorUtils;
                int i3 = i2 + 19;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                int i4 = i2 + 9;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 2 % 2;
                }
                str2 = null;
            }
            this(obj, str, str2);
        }

        public final String toString() {
            int i = 2 % 2;
            T t = this.screen;
            String str = this.path;
            String str2 = this.signatureKeys;
            StringBuilder sb = new StringBuilder("Navigation(screen=");
            sb.append(t);
            sb.append(", path=");
            sb.append(str);
            sb.append(", signatureKeys=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 41;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int iHashCode2 = this.screen.hashCode();
            int iHashCode3 = this.path.hashCode();
            String str = this.signatureKeys;
            if (str == null) {
                int i2 = FlutterError;
                int i3 = i2 + 73;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 119;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            return (((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode;
        }

        public final String getSignatureKeys() {
            int i = 2 % 2;
            int i2 = ColorUtils + 103;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.signatureKeys;
            int i5 = i3 + 95;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final T getScreen() {
            T t;
            int i = 2 % 2;
            int i2 = ColorUtils + 61;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                t = this.screen;
                int i4 = 55 / 0;
            } else {
                t = this.screen;
            }
            int i5 = i3 + 113;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 90 / 0;
            }
            return t;
        }

        public final String getPath() {
            int i = 2 % 2;
            int i2 = ColorUtils + 53;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String str = this.path;
            if (i3 != 0) {
                int i4 = 32 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtils + 117;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof Navigation)) {
                return false;
            }
            Navigation navigation = (Navigation) other;
            if ((!Intrinsics.areEqual(this.screen, navigation.screen)) || !Intrinsics.areEqual(this.path, navigation.path) || !Intrinsics.areEqual(this.signatureKeys, navigation.signatureKeys)) {
                return false;
            }
            int i4 = ColorUtils + 17;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }

        public final Navigation<T> copy(T screen, String path, String signatureKeys) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(screen, "");
            Intrinsics.checkNotNullParameter(path, "");
            Navigation<T> navigation = new Navigation<>(screen, path, signatureKeys);
            int i2 = ColorUtils + 85;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 39 / 0;
            }
            return navigation;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = FlutterError + 73;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.signatureKeys;
            int i5 = i3 + 95;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 99;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.path;
            int i5 = i2 + 51;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final T component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 39;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            T t = this.screen;
            int i5 = i3 + 115;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return t;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Navigation copy$default(Navigation navigation, Object obj, String str, String str2, int i, Object obj2) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 107;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
                int i5 = i3 + 77;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                obj = navigation.screen;
            }
            if ((i & 2) != 0) {
                int i7 = i3 + 49;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                str = navigation.path;
                if (i8 == 0) {
                    int i9 = 29 / 0;
                }
            }
            if ((i & 4) != 0) {
                str2 = navigation.signatureKeys;
            }
            return navigation.copy(obj, str, str2);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ*\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001a\u0010\r"}, d2 = {"Lbr/com/xpinc/acquisition/base/presentation/model/AcquisitionNavigation$Deeplink;", "", "T", "Lbr/com/xpinc/acquisition/base/presentation/model/AcquisitionNavigation;", "", "path", "", "clearStack", "<init>", "(Ljava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "copy", "(Ljava/lang/String;Z)Lbr/com/xpinc/acquisition/base/presentation/model/AcquisitionNavigation$Deeplink;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getPath", "Z", "getClearStack"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Deeplink<T> implements AcquisitionNavigation<T> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private final boolean clearStack;
        private final String path;

        public Deeplink(String str, boolean z) {
            Intrinsics.checkNotNullParameter(str, "");
            this.path = str;
            this.clearStack = z;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Deeplink(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 2) != 0) {
                int i2 = IsEnabledMessage + 79;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                int i4 = 2 % 2;
                z = false;
            }
            this(str, z);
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
            int i2 = IsEnabledMessage + 33;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 69;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.path.hashCode();
            return i3 == 0 ? (iHashCode + 124) << UByte$$ExternalSyntheticBackport0.m(this.clearStack) : (iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.clearStack);
        }

        public final String getPath() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 75;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.path;
            if (i3 != 0) {
                int i4 = 50 / 0;
            }
            return str;
        }

        public final boolean getClearStack() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 99;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            boolean z = this.clearStack;
            int i5 = i3 + 111;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 93;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof Deeplink)) {
                return false;
            }
            Deeplink deeplink = (Deeplink) other;
            if (!(!Intrinsics.areEqual(this.path, deeplink.path))) {
                return this.clearStack == deeplink.clearStack;
            }
            int i3 = IsEnabledMessage + 109;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return false;
            }
            throw null;
        }

        public final Deeplink<T> copy(String path, boolean clearStack) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(path, "");
            Deeplink<T> deeplink = new Deeplink<>(path, clearStack);
            int i2 = ColorUtilsCompanion + 113;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 75 / 0;
            }
            return deeplink;
        }

        public final boolean component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 91;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.clearStack;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 23;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.path;
            }
            throw null;
        }

        public static /* synthetic */ Deeplink copy$default(Deeplink deeplink, String str, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 83;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 65;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    str = deeplink.path;
                    int i7 = 87 / 0;
                } else {
                    str = deeplink.path;
                }
            }
            if ((i & 2) != 0) {
                z = deeplink.clearStack;
                int i8 = i3 + 87;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
            }
            return deeplink.copy(str, z);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ,\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\r"}, d2 = {"Lbr/com/xpinc/acquisition/base/presentation/model/AcquisitionNavigation$Signature;", "", "T", "Lbr/com/xpinc/acquisition/base/presentation/model/AcquisitionNavigation;", "", "path", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;", "requestBody", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;)Lbr/com/xpinc/acquisition/base/presentation/model/AcquisitionNavigation$Signature;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getPath", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;", "getRequestBody"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Signature<T> implements AcquisitionNavigation<T> {
        private static int ColorUtilsCompanion = 1;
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
            int i2 = ColorUtilsCompanion + 3;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 25;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode2 = this.path.hashCode();
            AcquisitionRequestBodyVO acquisitionRequestBodyVO = this.requestBody;
            if (acquisitionRequestBodyVO == null) {
                int i4 = ColorUtilsCompanion + 111;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                iHashCode = 0;
            } else {
                iHashCode = acquisitionRequestBodyVO.hashCode();
            }
            int i6 = (iHashCode2 * 31) + iHashCode;
            int i7 = ColorUtilsCompanion + 113;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return i6;
        }

        public final AcquisitionRequestBodyVO getRequestBody() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 79;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionRequestBodyVO acquisitionRequestBodyVO = this.requestBody;
            if (i3 == 0) {
                int i4 = 36 / 0;
            }
            return acquisitionRequestBodyVO;
        }

        public final String getPath() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 53;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.path;
            int i5 = i2 + 51;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 41 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 95;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (this == other) {
                int i5 = i2 + 81;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(other instanceof Signature)) {
                return false;
            }
            Signature signature = (Signature) other;
            if (!Intrinsics.areEqual(this.path, signature.path)) {
                return false;
            }
            if (Intrinsics.areEqual(this.requestBody, signature.requestBody)) {
                return true;
            }
            int i7 = IsEnabledMessageCompanion + 67;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        public final Signature<T> copy(String path, AcquisitionRequestBodyVO requestBody) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(path, "");
            Signature<T> signature = new Signature<>(path, requestBody);
            int i2 = ColorUtilsCompanion + 57;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return signature;
        }

        public final AcquisitionRequestBodyVO component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 25;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            AcquisitionRequestBodyVO acquisitionRequestBodyVO = this.requestBody;
            int i5 = i3 + 65;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return acquisitionRequestBodyVO;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 83;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.path;
            int i5 = i3 + 93;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ Signature copy$default(Signature signature, String str, AcquisitionRequestBodyVO acquisitionRequestBodyVO, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 13;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                str = signature.path;
                int i6 = i3 + 45;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 3 / 3;
                }
            }
            if ((i & 2) != 0) {
                int i8 = ColorUtilsCompanion + 71;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    AcquisitionRequestBodyVO acquisitionRequestBodyVO2 = signature.requestBody;
                    throw null;
                }
                acquisitionRequestBodyVO = signature.requestBody;
            }
            return signature.copy(str, acquisitionRequestBodyVO);
        }
    }
}
