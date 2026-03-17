package br.com.xpinc.mobile.commons.webview.component.model;

import com.google.firebase.dynamiclinks.DynamicLink;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewContent;", "", "<init>", "()V", "WithCookie", "WithoutCookie", "Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewContent$WithCookie;", "Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewContent$WithoutCookie;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class WebViewContent {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewContent$WithCookie;", "Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewContent;", "", "url", DynamicLink.Builder.KEY_DOMAIN, "cookie", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewContent$WithCookie;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUrl", "getDomain", "getCookie"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class WithCookie extends WebViewContent {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        private final String cookie;
        private final String domain;
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WithCookie(String str, String str2, String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            this.url = str;
            this.domain = str2;
            this.cookie = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.url;
            String str2 = this.domain;
            String str3 = this.cookie;
            StringBuilder sb = new StringBuilder("WithCookie(url=");
            sb.append(str);
            sb.append(", domain=");
            sb.append(str2);
            sb.append(", cookie=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 57;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 73;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((this.url.hashCode() * 31) + this.domain.hashCode()) * 31) + this.cookie.hashCode();
            int i4 = ColorUtils + 53;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final String getUrl() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtils + 97;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                str = this.url;
                int i4 = 72 / 0;
            } else {
                str = this.url;
            }
            int i5 = i3 + 89;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getDomain() {
            int i = 2 % 2;
            int i2 = FlutterError + 59;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            String str = this.domain;
            if (i3 != 0) {
                int i4 = 39 / 0;
            }
            return str;
        }

        public final String getCookie() {
            int i = 2 % 2;
            int i2 = ColorUtils + 59;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.cookie;
            int i5 = i3 + 67;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof WithCookie)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.url, ((WithCookie) other).url)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.domain, r6.domain)) {
                int i2 = FlutterError + 87;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.cookie, r6.cookie)) {
                int i4 = FlutterError + 49;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            int i6 = FlutterError + 85;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final WithCookie copy(String url, String domain, String cookie) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(url, "");
            Intrinsics.checkNotNullParameter(domain, "");
            Intrinsics.checkNotNullParameter(cookie, "");
            WithCookie withCookie = new WithCookie(url, domain, cookie);
            int i2 = ColorUtils + 73;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return withCookie;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 117;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.cookie;
            int i5 = i2 + 31;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = FlutterError + 117;
            int i3 = i2 % 128;
            ColorUtils = i3;
            Object obj = null;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.domain;
            int i4 = i3 + 41;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            String str;
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 63;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                str = this.url;
                int i4 = 91 / 0;
            } else {
                str = this.url;
            }
            int i5 = i2 + 31;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public static /* synthetic */ WithCookie copy$default(WithCookie withCookie, String str, String str2, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 107;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                str = withCookie.url;
            }
            if ((i & 2) != 0) {
                int i6 = i3 + 57;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                str2 = withCookie.domain;
            }
            if ((i & 4) != 0) {
                int i8 = FlutterError + 39;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    String str4 = withCookie.cookie;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str3 = withCookie.cookie;
            }
            return withCookie.copy(str, str2, str3);
        }
    }

    private WebViewContent() {
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewContent$WithoutCookie;", "Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewContent;", "", "url", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/webview/component/model/WebViewContent$WithoutCookie;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUrl"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class WithoutCookie extends WebViewContent {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WithoutCookie(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.url = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.url;
            StringBuilder sb = new StringBuilder("WithoutCookie(url=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 57;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 111;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.url.hashCode();
            int i4 = IsEnabledMessage + 95;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getUrl() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 67;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.url;
            int i5 = i2 + 55;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r5 instanceof br.com.xpinc.mobile.commons.webview.component.model.WebViewContent.WithoutCookie) != false) goto L12;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
        
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(r4.url, ((br.com.xpinc.mobile.commons.webview.component.model.WebViewContent.WithoutCookie) r5).url)) == false) goto L18;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
        
            r5 = br.com.xpinc.mobile.commons.webview.component.model.WebViewContent.WithoutCookie.IsEnabledMessage + 121;
            br.com.xpinc.mobile.commons.webview.component.model.WebViewContent.WithoutCookie.FlutterError = r5 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
        
            if ((r5 % 2) != 0) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0037, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r4 == r5) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r4 == r5) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r5) {
            /*
                r4 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.mobile.commons.webview.component.model.WebViewContent.WithoutCookie.FlutterError
                int r1 = r1 + 35
                int r2 = r1 % 128
                br.com.xpinc.mobile.commons.webview.component.model.WebViewContent.WithoutCookie.IsEnabledMessage = r2
                int r1 = r1 % r0
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L16
                r1 = 52
                int r1 = r1 / r2
                if (r4 != r5) goto L19
                goto L18
            L16:
                if (r4 != r5) goto L19
            L18:
                return r3
            L19:
                boolean r1 = r5 instanceof br.com.xpinc.mobile.commons.webview.component.model.WebViewContent.WithoutCookie
                if (r1 != 0) goto L1e
                return r2
            L1e:
                br.com.xpinc.mobile.commons.webview.component.model.WebViewContent$WithoutCookie r5 = (br.com.xpinc.mobile.commons.webview.component.model.WebViewContent.WithoutCookie) r5
                java.lang.String r1 = r4.url
                java.lang.String r5 = r5.url
                boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
                r5 = r5 ^ r3
                if (r5 == 0) goto L38
                int r5 = br.com.xpinc.mobile.commons.webview.component.model.WebViewContent.WithoutCookie.IsEnabledMessage
                int r5 = r5 + 121
                int r1 = r5 % 128
                br.com.xpinc.mobile.commons.webview.component.model.WebViewContent.WithoutCookie.FlutterError = r1
                int r5 = r5 % r0
                if (r5 != 0) goto L37
                r2 = r3
            L37:
                return r2
            L38:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.webview.component.model.WebViewContent.WithoutCookie.equals(java.lang.Object):boolean");
        }

        public final WithoutCookie copy(String url) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(url, "");
            WithoutCookie withoutCookie = new WithoutCookie(url);
            int i2 = FlutterError + 95;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return withoutCookie;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 33;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.url;
            int i5 = i2 + 109;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ WithoutCookie copy$default(WithoutCookie withoutCookie, String str, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessage + 71;
                int i4 = i3 % 128;
                FlutterError = i4;
                if (i3 % 2 == 0) {
                    String str2 = withoutCookie.url;
                    throw null;
                }
                str = withoutCookie.url;
                int i5 = i4 + 83;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
            WithoutCookie withoutCookieCopy = withoutCookie.copy(str);
            int i7 = FlutterError + 73;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return withoutCookieCopy;
        }
    }

    public /* synthetic */ WebViewContent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
