package br.com.xpinc.credit.rotativeloan.data.response;

import br.com.xp.push.summary.domain.model.PendingItemContent;
import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001:\u0002-.BY\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u000e\b\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0006\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0010Jb\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0003\u0010\u000b\u001a\u00020\n2\b\b\u0003\u0010\f\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\u0010R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0014R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b)\u0010\u0014R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\u0017R\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b,\u0010\u0010"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse;", "", "", "title", "subtitle", "description", "", "benefits", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse$TermResponse;", "terms", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse$InfoResponse;", "info", "buttonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse$InfoResponse;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "component5", "component6", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse$InfoResponse;", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse$InfoResponse;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getSubtitle", "getDescription", "Ljava/util/List;", "getBenefits", "getTerms", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse$InfoResponse;", "getInfo", "getButtonTitle", "TermResponse", "InfoResponse"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanActivationTermsResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final List<String> benefits;
    private final String buttonTitle;
    private final String description;
    private final InfoResponse info;
    private final String subtitle;
    private final List<TermResponse> terms;
    private final String title;

    public RotativeLoanActivationTermsResponse(@Json(name = "title") String str, @Json(name = "subtitle") String str2, @Json(name = "description") String str3, @Json(name = "benefits") List<String> list, @Json(name = "terms") List<TermResponse> list2, @Json(name = "info") InfoResponse infoResponse, @Json(name = "buttonTitle") String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(infoResponse, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.title = str;
        this.subtitle = str2;
        this.description = str3;
        this.benefits = list;
        this.terms = list2;
        this.info = infoResponse;
        this.buttonTitle = str4;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse$TermResponse;", "", "", "label", PendingItemContent.TYPE_HTML, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse$TermResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getHtml"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class TermResponse {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;
        private final String html;
        private final String label;

        public TermResponse(@Json(name = "label") String str, @Json(name = PendingItemContent.TYPE_HTML) String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.label = str;
            this.html = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.html;
            StringBuilder sb = new StringBuilder("TermResponse(label=");
            sb.append(str);
            sb.append(", html=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 83;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 15;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.label.hashCode() * 31) + this.html.hashCode();
            int i4 = ColorUtils + 91;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 94 / 0;
            }
            return iHashCode;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = ColorUtils + 57;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.label;
            int i4 = i3 + 117;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String getHtml() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 15;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.html;
            int i5 = i2 + 125;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof TermResponse)) {
                int i2 = IsEnabledMessage + 51;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            TermResponse termResponse = (TermResponse) other;
            if (!Intrinsics.areEqual(this.label, termResponse.label)) {
                return false;
            }
            if (Intrinsics.areEqual(this.html, termResponse.html)) {
                return true;
            }
            int i4 = ColorUtils + 29;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final TermResponse copy(@Json(name = "label") String label, @Json(name = PendingItemContent.TYPE_HTML) String html) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(html, "");
            TermResponse termResponse = new TermResponse(label, html);
            int i2 = ColorUtils + 33;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 28 / 0;
            }
            return termResponse;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 107;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.html;
            }
            int i3 = 2 / 0;
            return this.html;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 47;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.label;
            }
            throw null;
        }

        public static /* synthetic */ TermResponse copy$default(TermResponse termResponse, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 33;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
                str = termResponse.label;
            }
            if ((i & 2) != 0) {
                str2 = termResponse.html;
            }
            TermResponse termResponseCopy = termResponse.copy(str, str2);
            int i4 = ColorUtils + 119;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 57 / 0;
            }
            return termResponseCopy;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse$InfoResponse;", "", "", "icon", "title", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse$InfoResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getTitle", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class InfoResponse {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final String description;
        private final String icon;
        private final String title;

        public InfoResponse(@Json(name = "icon") String str, @Json(name = "title") String str2, @Json(name = "description") String str3) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            this.icon = str;
            this.title = str2;
            this.description = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.icon;
            String str2 = this.title;
            String str3 = this.description;
            StringBuilder sb = new StringBuilder("InfoResponse(icon=");
            sb.append(str);
            sb.append(", title=");
            sb.append(str2);
            sb.append(", description=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 27;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 109;
            ColorUtilsCompanion = i2 % 128;
            int iHashCode = i2 % 2 == 0 ? (((this.icon.hashCode() % 126) - this.title.hashCode()) << 105) << this.description.hashCode() : (((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode();
            int i3 = IsEnabledMessage + 51;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 25;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String str = this.title;
            if (i3 != 0) {
                int i4 = 30 / 0;
            }
            return str;
        }

        public final String getIcon() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 59;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.icon;
            int i5 = i2 + 17;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 25;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.description;
            int i5 = i3 + 69;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtilsCompanion + 109;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof InfoResponse)) {
                return false;
            }
            InfoResponse infoResponse = (InfoResponse) other;
            if (!Intrinsics.areEqual(this.icon, infoResponse.icon)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.title, infoResponse.title)) {
                int i4 = ColorUtilsCompanion + 59;
                IsEnabledMessage = i4 % 128;
                return i4 % 2 != 0;
            }
            if (Intrinsics.areEqual(this.description, infoResponse.description)) {
                return true;
            }
            int i5 = ColorUtilsCompanion + 59;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return false;
            }
            throw null;
        }

        public final InfoResponse copy(@Json(name = "icon") String icon, @Json(name = "title") String title, @Json(name = "description") String description) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(icon, "");
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(description, "");
            InfoResponse infoResponse = new InfoResponse(icon, title, description);
            int i2 = ColorUtilsCompanion + 3;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return infoResponse;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 85;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.description;
            int i4 = i3 + 73;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 11;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.title;
            int i4 = i3 + 121;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 31;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.icon;
            int i5 = i3 + 93;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public static /* synthetic */ InfoResponse copy$default(InfoResponse infoResponse, String str, String str2, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessage + 35;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                str = infoResponse.icon;
            }
            if ((i & 2) != 0) {
                str2 = infoResponse.title;
            }
            if ((i & 4) != 0) {
                int i5 = ColorUtilsCompanion + 39;
                int i6 = i5 % 128;
                IsEnabledMessage = i6;
                int i7 = i5 % 2;
                str3 = infoResponse.description;
                int i8 = i6 + 7;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
            }
            return infoResponse.copy(str, str2, str3);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.description;
        List<String> list = this.benefits;
        List<TermResponse> list2 = this.terms;
        InfoResponse infoResponse = this.info;
        String str4 = this.buttonTitle;
        StringBuilder sb = new StringBuilder("RotativeLoanActivationTermsResponse(title=");
        sb.append(str);
        sb.append(", subtitle=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", benefits=");
        sb.append(list);
        sb.append(", terms=");
        sb.append(list2);
        sb.append(", info=");
        sb.append(infoResponse);
        sb.append(", buttonTitle=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31) + this.description.hashCode()) * 31) + this.benefits.hashCode()) * 31) + this.terms.hashCode()) * 31) + this.info.hashCode()) * 31) + this.buttonTitle.hashCode();
        int i4 = ColorUtils + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.title;
            int i4 = 82 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 105;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final List<TermResponse> getTerms() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<TermResponse> list = this.terms;
        int i5 = i3 + 67;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 23;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final InfoResponse getInfo() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        InfoResponse infoResponse = this.info;
        int i5 = i3 + 99;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return infoResponse;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getButtonTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.buttonTitle;
        int i5 = i3 + 107;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<String> getBenefits() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 51;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<String> list = this.benefits;
        int i4 = i2 + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof RotativeLoanActivationTermsResponse)) {
            int i2 = ColorUtils + 25;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        RotativeLoanActivationTermsResponse rotativeLoanActivationTermsResponse = (RotativeLoanActivationTermsResponse) other;
        if (!Intrinsics.areEqual(this.title, rotativeLoanActivationTermsResponse.title)) {
            int i4 = FlutterError + 73;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.subtitle, rotativeLoanActivationTermsResponse.subtitle)) {
            int i6 = FlutterError + 5;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.description, rotativeLoanActivationTermsResponse.description)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.benefits, rotativeLoanActivationTermsResponse.benefits)) {
            int i8 = FlutterError + 35;
            ColorUtils = i8 % 128;
            return i8 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.terms, rotativeLoanActivationTermsResponse.terms)) {
            int i9 = FlutterError + 1;
            ColorUtils = i9 % 128;
            return i9 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.info, rotativeLoanActivationTermsResponse.info) || !Intrinsics.areEqual(this.buttonTitle, rotativeLoanActivationTermsResponse.buttonTitle)) {
            return false;
        }
        int i10 = FlutterError + 107;
        ColorUtils = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 56 / 0;
        }
        return true;
    }

    public final RotativeLoanActivationTermsResponse copy(@Json(name = "title") String title, @Json(name = "subtitle") String subtitle, @Json(name = "description") String description, @Json(name = "benefits") List<String> benefits, @Json(name = "terms") List<TermResponse> terms, @Json(name = "info") InfoResponse info, @Json(name = "buttonTitle") String buttonTitle) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(benefits, "");
        Intrinsics.checkNotNullParameter(terms, "");
        Intrinsics.checkNotNullParameter(info, "");
        Intrinsics.checkNotNullParameter(buttonTitle, "");
        RotativeLoanActivationTermsResponse rotativeLoanActivationTermsResponse = new RotativeLoanActivationTermsResponse(title, subtitle, description, benefits, terms, info, buttonTitle);
        int i2 = FlutterError + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 47 / 0;
        }
        return rotativeLoanActivationTermsResponse;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.buttonTitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final InfoResponse component6() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 49;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        InfoResponse infoResponse = this.info;
        int i5 = i2 + 53;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return infoResponse;
    }

    public final List<TermResponse> component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<TermResponse> list = this.terms;
        int i4 = i3 + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final List<String> component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        List<String> list = this.benefits;
        int i4 = i3 + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.subtitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RotativeLoanActivationTermsResponse copy$default(RotativeLoanActivationTermsResponse rotativeLoanActivationTermsResponse, String str, String str2, String str3, List list, List list2, InfoResponse infoResponse, String str4, int i, Object obj) {
        String str5;
        List list3;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 71;
        int i4 = i3 % 128;
        FlutterError = i4;
        String str6 = (i3 % 2 == 0 || (i & 1) == 0) ? str : rotativeLoanActivationTermsResponse.title;
        if ((i & 2) != 0) {
            int i5 = i4 + 37;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str5 = rotativeLoanActivationTermsResponse.subtitle;
        } else {
            str5 = str2;
        }
        String str7 = (i & 4) != 0 ? rotativeLoanActivationTermsResponse.description : str3;
        List list4 = (i & 8) != 0 ? rotativeLoanActivationTermsResponse.benefits : list;
        if ((i & 16) != 0) {
            int i7 = i4 + 45;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            list3 = rotativeLoanActivationTermsResponse.terms;
            if (i8 != 0) {
                int i9 = 48 / 0;
            }
        } else {
            list3 = list2;
        }
        return rotativeLoanActivationTermsResponse.copy(str6, str5, str7, list4, list3, (i & 32) != 0 ? rotativeLoanActivationTermsResponse.info : infoResponse, (i & 64) != 0 ? rotativeLoanActivationTermsResponse.buttonTitle : str4);
    }
}
