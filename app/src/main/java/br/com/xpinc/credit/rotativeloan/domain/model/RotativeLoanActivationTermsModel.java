package br.com.xpinc.credit.rotativeloan.domain.model;

import br.com.xp.push.summary.domain.model.PendingItemContent;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u0002\u001c\u001dBK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u001b\u0010\u0011"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel;", "", "", "title", "subtitle", "description", "", "benefits", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Term;", "terms", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Info;", "info", "buttonTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Info;Ljava/lang/String;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getDescription", "Ljava/util/List;", "getBenefits", "()Ljava/util/List;", "getTerms", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Info;", "getInfo", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Info;", "getButtonTitle", "Term", "Info"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanActivationTermsModel {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final List<String> benefits;
    private final String buttonTitle;
    private final String description;
    private final Info info;
    private final String subtitle;
    private final List<Term> terms;
    private final String title;

    public RotativeLoanActivationTermsModel(String str, String str2, String str3, List<String> list, List<Term> list2, Info info, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(info, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.title = str;
        this.subtitle = str2;
        this.description = str3;
        this.benefits = list;
        this.terms = list2;
        this.info = info;
        this.buttonTitle = str4;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Term;", "", "", "label", PendingItemContent.TYPE_HTML, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Term;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getHtml"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Term {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private final String html;
        private final String label;

        public Term(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.label = str;
            this.html = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.html;
            StringBuilder sb = new StringBuilder("Term(label=");
            sb.append(str);
            sb.append(", html=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 91;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 105;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.label.hashCode() * 31) + this.html.hashCode();
            int i4 = ColorUtilsCompanion + 9;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 71;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.label;
            int i5 = i2 + 39;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getHtml() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 77;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.html;
            int i5 = i3 + 37;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 47 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (this == other) {
                return true;
            }
            if (!(!(other instanceof Term))) {
                Term term = (Term) other;
                if (!(!Intrinsics.areEqual(this.label, term.label))) {
                    return Intrinsics.areEqual(this.html, term.html);
                }
                int i4 = ColorUtilsCompanion + 3;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
            return false;
        }

        public final Term copy(String label, String html) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(html, "");
            Term term = new Term(label, html);
            int i2 = ColorUtilsCompanion + 93;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return term;
            }
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 45;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.html;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 61;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.label;
            int i5 = i2 + 37;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ Term copy$default(Term term, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 25;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0 && (i & 1) != 0) {
                str = term.label;
            }
            if ((i & 2) != 0) {
                str2 = term.html;
            }
            Term termCopy = term.copy(str, str2);
            int i4 = ColorUtilsCompanion + 97;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return termCopy;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Info;", "", "", "icon", "title", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel$Info;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getTitle", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Info {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String description;
        private final String icon;
        private final String title;

        public Info(String str, String str2, String str3) {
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
            StringBuilder sb = new StringBuilder("Info(icon=");
            sb.append(str);
            sb.append(", title=");
            sb.append(str2);
            sb.append(", description=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 63;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 83;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode();
            int i4 = IsEnabledMessageCompanion + 93;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 59;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 51;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getIcon() {
            int i = 2 % 2;
            int i2 = FlutterError + 23;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.icon;
            int i5 = i3 + 85;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = FlutterError + 23;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.description;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Info)) {
                int i2 = FlutterError + 41;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            Info info = (Info) other;
            if (!Intrinsics.areEqual(this.icon, info.icon)) {
                int i4 = IsEnabledMessageCompanion + 11;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.title, info.title)) {
                int i6 = IsEnabledMessageCompanion + 49;
                FlutterError = i6 % 128;
                return i6 % 2 != 0;
            }
            if (Intrinsics.areEqual(this.description, info.description)) {
                return true;
            }
            int i7 = IsEnabledMessageCompanion + 67;
            int i8 = i7 % 128;
            FlutterError = i8;
            boolean z = i7 % 2 != 0;
            int i9 = i8 + 69;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                return z;
            }
            throw null;
        }

        public final Info copy(String icon, String title, String description) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(icon, "");
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(description, "");
            Info info = new Info(icon, title, description);
            int i2 = FlutterError + 79;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return info;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 101;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.description;
            int i5 = i2 + 123;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = FlutterError + 113;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 29;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 55 / 0;
            }
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 35;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.icon;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ Info copy$default(Info info, String str, String str2, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 79;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 117;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                str = info.icon;
                if (i7 == 0) {
                    int i8 = 75 / 0;
                }
            }
            if ((i & 2) != 0) {
                str2 = info.title;
            }
            if ((i & 4) != 0) {
                str3 = info.description;
            }
            return info.copy(str, str2, str3);
        }
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<Term> getTerms() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.terms;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Info getInfo() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.info;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 47;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getButtonTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 19;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.buttonTitle;
        int i4 = i2 + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final List<String> getBenefits() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        List<String> list = this.benefits;
        if (i3 != 0) {
            int i4 = 75 / 0;
        }
        return list;
    }
}
