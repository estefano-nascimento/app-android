package br.com.xpinc.credit.rotativeloan.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001:\u000b0123456789:BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJV\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b-\u0010\u0018R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b/\u0010\u001a"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel;", "", "", "navigationTitle", "helpCenter", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Resume;", "resume", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Disclaimer;", "disclaimer", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Options;", "options", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItem;", "menu", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Resume;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Disclaimer;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Options;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Resume;", "component4", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Disclaimer;", "component5", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Options;", "component6", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Resume;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Disclaimer;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Options;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getNavigationTitle", "getHelpCenter", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Resume;", "getResume", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Disclaimer;", "getDisclaimer", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Options;", "getOptions", "Ljava/util/List;", "getMenu", "Resume", "Detail", "Info", "InfoDescriptionItem", "Description", "LinkText", "Disclaimer", "Options", "OptionsItem", "MenuItem", "MenuItemAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanHomeModel {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Disclaimer disclaimer;
    private final String helpCenter;
    private final List<MenuItem> menu;
    private final String navigationTitle;
    private final Options options;
    private final Resume resume;

    public RotativeLoanHomeModel(String str, String str2, Resume resume, Disclaimer disclaimer, Options options, List<MenuItem> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(resume, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.navigationTitle = str;
        this.helpCenter = str2;
        this.resume = resume;
        this.disclaimer = disclaimer;
        this.options = options;
        this.menu = list;
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JP\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b)\u0010\u0012R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b-\u0010\u0017"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Resume;", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Detail;", "limitDetail", "consumedDetail", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Info;", "limitInfo", "conditionsInfo", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Description;", "description", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$LinkText;", "linkText", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Detail;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Detail;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Info;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Info;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Description;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$LinkText;)V", "component1", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Detail;", "component2", "component3", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Info;", "component4", "component5", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Description;", "component6", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$LinkText;", "copy", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Detail;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Detail;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Info;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Info;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Description;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$LinkText;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Resume;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Detail;", "getLimitDetail", "getConsumedDetail", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Info;", "getLimitInfo", "getConditionsInfo", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Description;", "getDescription", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$LinkText;", "getLinkText"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Resume {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final Info conditionsInfo;
        private final Detail consumedDetail;
        private final Description description;
        private final Detail limitDetail;
        private final Info limitInfo;
        private final LinkText linkText;

        public Resume(Detail detail, Detail detail2, Info info, Info info2, Description description, LinkText linkText) {
            Intrinsics.checkNotNullParameter(detail, "");
            Intrinsics.checkNotNullParameter(info, "");
            Intrinsics.checkNotNullParameter(description, "");
            Intrinsics.checkNotNullParameter(linkText, "");
            this.limitDetail = detail;
            this.consumedDetail = detail2;
            this.limitInfo = info;
            this.conditionsInfo = info2;
            this.description = description;
            this.linkText = linkText;
        }

        public final String toString() {
            int i = 2 % 2;
            Detail detail = this.limitDetail;
            Detail detail2 = this.consumedDetail;
            Info info = this.limitInfo;
            Info info2 = this.conditionsInfo;
            Description description = this.description;
            LinkText linkText = this.linkText;
            StringBuilder sb = new StringBuilder("Resume(limitDetail=");
            sb.append(detail);
            sb.append(", consumedDetail=");
            sb.append(detail2);
            sb.append(", limitInfo=");
            sb.append(info);
            sb.append(", conditionsInfo=");
            sb.append(info2);
            sb.append(", description=");
            sb.append(description);
            sb.append(", linkText=");
            sb.append(linkText);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 13;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int iHashCode2 = this.limitDetail.hashCode();
            Detail detail = this.consumedDetail;
            if (detail == null) {
                int i2 = FlutterError + 67;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                iHashCode = 0;
            } else {
                iHashCode = detail.hashCode();
            }
            int iHashCode3 = this.limitInfo.hashCode();
            Info info = this.conditionsInfo;
            int iHashCode4 = (((((((((iHashCode2 * 31) + iHashCode) * 31) + iHashCode3) * 31) + (info != null ? info.hashCode() : 0)) * 31) + this.description.hashCode()) * 31) + this.linkText.hashCode();
            int i4 = IsEnabledMessageCompanion + 53;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode4;
        }

        public final LinkText getLinkText() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 23;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            LinkText linkText = this.linkText;
            int i5 = i2 + 113;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return linkText;
        }

        public final Info getLimitInfo() {
            Info info;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 57;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                info = this.limitInfo;
                int i4 = 20 / 0;
            } else {
                info = this.limitInfo;
            }
            int i5 = i2 + 111;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 43 / 0;
            }
            return info;
        }

        public final Detail getLimitDetail() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 99;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return this.limitDetail;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Description getDescription() {
            int i = 2 % 2;
            int i2 = FlutterError + 15;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.description;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Detail getConsumedDetail() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 13;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            Detail detail = this.consumedDetail;
            int i5 = i3 + 91;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return detail;
        }

        public final Info getConditionsInfo() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 11;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            Info info = this.conditionsInfo;
            int i5 = i3 + 79;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return info;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Resume)) {
                return false;
            }
            Resume resume = (Resume) other;
            if (!Intrinsics.areEqual(this.limitDetail, resume.limitDetail) || (!Intrinsics.areEqual(this.consumedDetail, resume.consumedDetail)) || !Intrinsics.areEqual(this.limitInfo, resume.limitInfo) || !Intrinsics.areEqual(this.conditionsInfo, resume.conditionsInfo) || !Intrinsics.areEqual(this.description, resume.description)) {
                return false;
            }
            if (Intrinsics.areEqual(this.linkText, resume.linkText)) {
                int i2 = IsEnabledMessageCompanion + 97;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            int i4 = FlutterError + 63;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final Resume copy(Detail limitDetail, Detail consumedDetail, Info limitInfo, Info conditionsInfo, Description description, LinkText linkText) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(limitDetail, "");
            Intrinsics.checkNotNullParameter(limitInfo, "");
            Intrinsics.checkNotNullParameter(description, "");
            Intrinsics.checkNotNullParameter(linkText, "");
            Resume resume = new Resume(limitDetail, consumedDetail, limitInfo, conditionsInfo, description, linkText);
            int i2 = FlutterError + 15;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 28 / 0;
            }
            return resume;
        }

        public final LinkText component6() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 83;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            LinkText linkText = this.linkText;
            int i5 = i2 + 89;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return linkText;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Description component5() {
            int i = 2 % 2;
            int i2 = FlutterError + 123;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            Description description = this.description;
            int i5 = i3 + 55;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return description;
        }

        public final Info component4() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 103;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return this.conditionsInfo;
            }
            throw null;
        }

        public final Info component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Info info = this.limitInfo;
            if (i3 != 0) {
                int i4 = 72 / 0;
            }
            return info;
        }

        public final Detail component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 35;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Detail detail = this.consumedDetail;
            int i5 = i2 + 35;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return detail;
        }

        public final Detail component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 71;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.limitDetail;
            }
            throw null;
        }

        public static /* synthetic */ Resume copy$default(Resume resume, Detail detail, Detail detail2, Info info, Info info2, Description description, LinkText linkText, int i, Object obj) {
            Info info3;
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 101;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            Detail detail3 = (i & 1) != 0 ? resume.limitDetail : detail;
            Detail detail4 = (i & 2) != 0 ? resume.consumedDetail : detail2;
            Info info4 = (i & 4) != 0 ? resume.limitInfo : info;
            if ((i & 8) != 0) {
                int i6 = i4 + 37;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    info3 = resume.conditionsInfo;
                    int i7 = 19 / 0;
                } else {
                    info3 = resume.conditionsInfo;
                }
            } else {
                info3 = info2;
            }
            Resume resumeCopy = resume.copy(detail3, detail4, info4, info3, (i & 16) != 0 ? resume.description : description, (i & 32) != 0 ? resume.linkText : linkText);
            int i8 = FlutterError + 9;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return resumeCopy;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Detail;", "", "", "label", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Detail;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Detail {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private final String label;
        private final String value;

        public Detail(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.label = str;
            this.value = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.value;
            StringBuilder sb = new StringBuilder("Detail(label=");
            sb.append(str);
            sb.append(", value=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 21;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 31;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.label.hashCode() * 31) + this.value.hashCode();
            int i4 = IsEnabledMessage + 97;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 55;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.value;
            int i5 = i2 + 83;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getLabel() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 121;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                str = this.label;
                int i4 = 49 / 0;
            } else {
                str = this.label;
            }
            int i5 = i2 + 35;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 29 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Detail)) {
                int i2 = IsEnabledMessage + 109;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return false;
                }
                throw null;
            }
            Detail detail = (Detail) other;
            if (Intrinsics.areEqual(this.label, detail.label)) {
                return Intrinsics.areEqual(this.value, detail.value);
            }
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 95;
            IsEnabledMessage = i4 % 128;
            boolean z = i4 % 2 == 0;
            int i5 = i3 + 33;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public final Detail copy(String label, String value) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(value, "");
            Detail detail = new Detail(label, value);
            int i2 = IsEnabledMessage + 15;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return detail;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 25;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.value;
            int i5 = i2 + 81;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 37;
            ColorUtilsCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                throw null;
            }
            String str = this.label;
            int i4 = i2 + 79;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ Detail copy$default(Detail detail, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 95;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 5;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    String str3 = detail.label;
                    throw null;
                }
                str = detail.label;
            }
            if ((i & 2) != 0) {
                int i7 = i3 + 7;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    String str4 = detail.value;
                    throw null;
                }
                str2 = detail.value;
            }
            return detail.copy(str, str2);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ4\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u000bR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Info;", "", "", "navigationTitle", "title", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$InfoDescriptionItem;", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Info;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getNavigationTitle", "getTitle", "Ljava/util/List;", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Info {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;
        private final List<InfoDescriptionItem> description;
        private final String navigationTitle;
        private final String title;

        public Info(String str, String str2, List<InfoDescriptionItem> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.navigationTitle = str;
            this.title = str2;
            this.description = list;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.navigationTitle;
            String str2 = this.title;
            List<InfoDescriptionItem> list = this.description;
            StringBuilder sb = new StringBuilder("Info(navigationTitle=");
            sb.append(str);
            sb.append(", title=");
            sb.append(str2);
            sb.append(", description=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 95;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            List<InfoDescriptionItem> list;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode2 = this.navigationTitle.hashCode();
            if (i3 == 0) {
                iHashCode = ((iHashCode2 % 33) << this.title.hashCode()) / 82;
                list = this.description;
            } else {
                iHashCode = ((iHashCode2 * 31) + this.title.hashCode()) * 31;
                list = this.description;
            }
            return iHashCode + list.hashCode();
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 113;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 59;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final String getNavigationTitle() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 25;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.navigationTitle;
            int i5 = i2 + 59;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 69 / 0;
            }
            return str;
        }

        public final List<InfoDescriptionItem> getDescription() {
            int i = 2 % 2;
            int i2 = FlutterError + 9;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            List<InfoDescriptionItem> list = this.description;
            if (i3 != 0) {
                int i4 = 53 / 0;
            }
            return list;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Info)) {
                int i2 = IsEnabledMessageCompanion + 17;
                FlutterError = i2 % 128;
                return i2 % 2 == 0;
            }
            Info info = (Info) other;
            if (!Intrinsics.areEqual(this.navigationTitle, info.navigationTitle) || !Intrinsics.areEqual(this.title, info.title)) {
                return false;
            }
            if (Intrinsics.areEqual(this.description, info.description)) {
                return true;
            }
            int i3 = FlutterError;
            int i4 = i3 + 1;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 95;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final Info copy(String navigationTitle, String title, List<InfoDescriptionItem> description) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(navigationTitle, "");
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(description, "");
            Info info = new Info(navigationTitle, title, description);
            int i2 = IsEnabledMessageCompanion + 93;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return info;
        }

        public final List<InfoDescriptionItem> component3() {
            int i = 2 % 2;
            int i2 = FlutterError + 27;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.description;
            }
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 23;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 63;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 43;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.navigationTitle;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Info copy$default(Info info, String str, String str2, List list, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 103;
            int i4 = i3 % 128;
            FlutterError = i4;
            if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
                str = info.navigationTitle;
            }
            if ((i & 2) != 0) {
                str2 = info.title;
            }
            if ((i & 4) != 0) {
                int i5 = i4 + 55;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                list = info.description;
                int i7 = i4 + 21;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 2 / 2;
                }
            }
            return info.copy(str, str2, list);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$InfoDescriptionItem;", "", "", "label", "accessibilityLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$InfoDescriptionItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getAccessibilityLabel"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class InfoDescriptionItem {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;
        private final String accessibilityLabel;
        private final String label;

        public InfoDescriptionItem(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.label = str;
            this.accessibilityLabel = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.accessibilityLabel;
            StringBuilder sb = new StringBuilder("InfoDescriptionItem(label=");
            sb.append(str);
            sb.append(", accessibilityLabel=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 123;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 67;
            IsEnabledMessageCompanion = i2 % 128;
            int iHashCode = i2 % 2 != 0 ? (this.label.hashCode() >>> 26) >>> this.accessibilityLabel.hashCode() : (this.label.hashCode() * 31) + this.accessibilityLabel.hashCode();
            int i3 = FlutterError + 53;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 11 / 0;
            }
            return iHashCode;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = FlutterError + 115;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            Object obj = null;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.label;
            int i4 = i3 + 75;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final String getAccessibilityLabel() {
            int i = 2 % 2;
            int i2 = FlutterError + 49;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.accessibilityLabel;
            if (i3 != 0) {
                int i4 = 9 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof InfoDescriptionItem)) {
                int i2 = FlutterError + 5;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            InfoDescriptionItem infoDescriptionItem = (InfoDescriptionItem) other;
            if (Intrinsics.areEqual(this.label, infoDescriptionItem.label)) {
                return Intrinsics.areEqual(this.accessibilityLabel, infoDescriptionItem.accessibilityLabel);
            }
            int i4 = FlutterError + 109;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final InfoDescriptionItem copy(String label, String accessibilityLabel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(accessibilityLabel, "");
            InfoDescriptionItem infoDescriptionItem = new InfoDescriptionItem(label, accessibilityLabel);
            int i2 = IsEnabledMessageCompanion + 5;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return infoDescriptionItem;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 33;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.accessibilityLabel;
            int i5 = i2 + 53;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 67;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.label;
            int i5 = i3 + 9;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ InfoDescriptionItem copy$default(InfoDescriptionItem infoDescriptionItem, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = FlutterError + 73;
                int i4 = i3 % 128;
                IsEnabledMessageCompanion = i4;
                int i5 = i3 % 2;
                str = infoDescriptionItem.label;
                int i6 = i4 + 101;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
            if ((i & 2) != 0) {
                str2 = infoDescriptionItem.accessibilityLabel;
            }
            InfoDescriptionItem infoDescriptionItemCopy = infoDescriptionItem.copy(str, str2);
            int i8 = FlutterError + 45;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                return infoDescriptionItemCopy;
            }
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ&\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Description;", "", "", "label", "icon", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Description;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Description {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final String icon;
        private final String label;

        public Description(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            this.label = str;
            this.icon = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.icon;
            StringBuilder sb = new StringBuilder("Description(label=");
            sb.append(str);
            sb.append(", icon=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 23;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0034 A[PHI: r1 r3
          0x0034: PHI (r1v10 int) = (r1v5 int), (r1v12 int) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]
          0x0034: PHI (r3v5 java.lang.String) = (r3v0 java.lang.String), (r3v6 java.lang.String) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0027 A[PHI: r1
          0x0027: PHI (r1v6 int) = (r1v5 int), (r1v12 int) binds: [B:8:0x0025, B:5:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int hashCode() {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.Description.FlutterError
                int r1 = r1 + 37
                int r2 = r1 % 128
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.Description.IsEnabledMessage = r2
                int r1 = r1 % r0
                r2 = 0
                if (r1 != 0) goto L1d
                java.lang.String r1 = r5.label
                int r1 = r1.hashCode()
                java.lang.String r3 = r5.icon
                r4 = 79
                int r4 = r4 / r2
                if (r3 != 0) goto L34
                goto L27
            L1d:
                java.lang.String r1 = r5.label
                int r1 = r1.hashCode()
                java.lang.String r3 = r5.icon
                if (r3 != 0) goto L34
            L27:
                int r3 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.Description.FlutterError
                int r3 = r3 + 19
                int r4 = r3 % 128
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.Description.IsEnabledMessage = r4
                int r3 = r3 % r0
                if (r3 != 0) goto L38
                r2 = 1
                goto L38
            L34:
                int r2 = r3.hashCode()
            L38:
                int r1 = r1 * 31
                int r1 = r1 + r2
                int r2 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.Description.IsEnabledMessage
                int r2 = r2 + 31
                int r3 = r2 % 128
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.Description.FlutterError = r3
                int r2 = r2 % r0
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.Description.hashCode():int");
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 89;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            String str = this.label;
            int i4 = i2 + 17;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String getIcon() {
            int i = 2 % 2;
            int i2 = FlutterError + 27;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.icon;
            int i5 = i3 + 29;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 89;
            FlutterError = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                throw null;
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof Description)) {
                int i4 = i2 + 123;
                FlutterError = i4 % 128;
                return i4 % 2 != 0;
            }
            Description description = (Description) other;
            if (Intrinsics.areEqual(this.label, description.label)) {
                if (Intrinsics.areEqual(this.icon, description.icon)) {
                    return true;
                }
                int i5 = FlutterError + 105;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            int i7 = IsEnabledMessage;
            int i8 = i7 + 57;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            int i10 = i7 + 117;
            FlutterError = i10 % 128;
            if (i10 % 2 == 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }

        public final Description copy(String label, String icon) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Description description = new Description(label, icon);
            int i2 = IsEnabledMessage + 47;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return description;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 35;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String str = this.icon;
            if (i3 != 0) {
                int i4 = 99 / 0;
            }
            return str;
        }

        public final String component1() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 61;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                str = this.label;
                int i4 = 8 / 0;
            } else {
                str = this.label;
            }
            int i5 = i2 + 113;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 78 / 0;
            }
            return str;
        }

        public static /* synthetic */ Description copy$default(Description description, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 97;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0 && (i & 1) != 0) {
                str = description.label;
            }
            if ((i & 2) != 0) {
                str2 = description.icon;
            }
            Description descriptionCopy = description.copy(str, str2);
            int i4 = IsEnabledMessage + 111;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return descriptionCopy;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ&\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$LinkText;", "", "", "label", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$LinkText;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class LinkText {
        private static int ColorUtils = 1;
        private static int FlutterError;
        private final String action;
        private final String label;

        public LinkText(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            this.label = str;
            this.action = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.action;
            StringBuilder sb = new StringBuilder("LinkText(label=");
            sb.append(str);
            sb.append(", action=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 85;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int iHashCode2 = this.label.hashCode();
            String str = this.action;
            if (str == null) {
                int i2 = FlutterError + 107;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 2 / 2;
                }
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            int i4 = (iHashCode2 * 31) + iHashCode;
            int i5 = FlutterError + 33;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 12 / 0;
            }
            return i4;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = ColorUtils + 19;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.label;
            int i5 = i3 + 67;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final String getAction() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 25;
            ColorUtils = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                throw null;
            }
            String str = this.action;
            int i4 = i2 + 69;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtils + 113;
                FlutterError = i2 % 128;
                if (i2 % 2 == 0) {
                    return true;
                }
                throw null;
            }
            if (!(!(other instanceof LinkText))) {
                LinkText linkText = (LinkText) other;
                return Intrinsics.areEqual(this.label, linkText.label) && !(Intrinsics.areEqual(this.action, linkText.action) ^ true);
            }
            int i3 = ColorUtils + 51;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }

        public final LinkText copy(String label, String action) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            LinkText linkText = new LinkText(label, action);
            int i2 = FlutterError + 33;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return linkText;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtils + 119;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return this.action;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 7;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return this.label;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ LinkText copy$default(LinkText linkText, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 91;
            int i4 = i3 % 128;
            ColorUtils = i4;
            if (i3 % 2 != 0 && (i & 1) != 0) {
                str = linkText.label;
            }
            if ((i & 2) != 0) {
                int i5 = i4 + 45;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                str2 = linkText.action;
                if (i6 != 0) {
                    int i7 = 58 / 0;
                }
            }
            return linkText.copy(str, str2);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Disclaimer;", "", "", "icon", "title", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Disclaimer;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getTitle", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Disclaimer {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private final String description;
        private final String icon;
        private final String title;

        public Disclaimer(String str, String str2, String str3) {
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
            StringBuilder sb = new StringBuilder("Disclaimer(icon=");
            sb.append(str);
            sb.append(", title=");
            sb.append(str2);
            sb.append(", description=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 23;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 45;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode();
            int i4 = IsEnabledMessage + 83;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = FlutterError + 79;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 103;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getIcon() {
            String str;
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 67;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                str = this.icon;
                int i4 = 99 / 0;
            } else {
                str = this.icon;
            }
            int i5 = i2 + 77;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getDescription() {
            String str;
            int i = 2 % 2;
            int i2 = FlutterError + 25;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                str = this.description;
                int i4 = 16 / 0;
            } else {
                str = this.description;
            }
            int i5 = i3 + 105;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 93;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Disclaimer)) {
                return false;
            }
            Disclaimer disclaimer = (Disclaimer) other;
            if (!Intrinsics.areEqual(this.icon, disclaimer.icon)) {
                int i4 = IsEnabledMessage + 77;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.title, disclaimer.title)) {
                return Intrinsics.areEqual(this.description, disclaimer.description);
            }
            int i6 = IsEnabledMessage + 95;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final Disclaimer copy(String icon, String title, String description) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(icon, "");
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(description, "");
            Disclaimer disclaimer = new Disclaimer(icon, title, description);
            int i2 = FlutterError + 17;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return disclaimer;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 123;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.description;
            int i5 = i3 + 103;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 91;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.title;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 69;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.icon;
            int i4 = i3 + 1;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public static /* synthetic */ Disclaimer copy$default(Disclaimer disclaimer, String str, String str2, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                str = disclaimer.icon;
            }
            if ((i & 2) != 0) {
                str2 = disclaimer.title;
            }
            if ((i & 4) != 0) {
                int i3 = IsEnabledMessage + 119;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                str3 = disclaimer.description;
            }
            Disclaimer disclaimerCopy = disclaimer.copy(str, str2, str3);
            int i5 = IsEnabledMessage + 3;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return disclaimerCopy;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Options;", "", "", "title", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$OptionsItem;", "list", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$Options;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getList"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Options {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final List<OptionsItem> list;
        private final String title;

        public Options(String str, List<OptionsItem> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.title = str;
            this.list = list;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            List<OptionsItem> list = this.list;
            StringBuilder sb = new StringBuilder("Options(title=");
            sb.append(str);
            sb.append(", list=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 83;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 107;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.title.hashCode() * 31) + this.list.hashCode();
            int i4 = IsEnabledMessageCompanion + 83;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 7 / 0;
            }
            return iHashCode;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtils + 97;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 101;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final List<OptionsItem> getList() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 75;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            List<OptionsItem> list = this.list;
            int i5 = i2 + 61;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return list;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtils + 91;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof Options)) {
                return false;
            }
            Options options = (Options) other;
            if (!Intrinsics.areEqual(this.title, options.title)) {
                int i4 = IsEnabledMessageCompanion + 99;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.list, options.list)) {
                return false;
            }
            int i6 = ColorUtils + 77;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return true;
            }
            throw null;
        }

        public final Options copy(String title, List<OptionsItem> list) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(list, "");
            Options options = new Options(title, list);
            int i2 = IsEnabledMessageCompanion + 13;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return options;
        }

        public final List<OptionsItem> component2() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 65;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            List<OptionsItem> list = this.list;
            int i5 = i2 + 9;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 45;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.title;
            }
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Options copy$default(Options options, String str, List list, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                str = options.title;
                int i3 = IsEnabledMessageCompanion + 75;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }
            if ((i & 2) != 0) {
                list = options.list;
            }
            Options optionsCopy = options.copy(str, list);
            int i5 = ColorUtils + 15;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return optionsCopy;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$OptionsItem;", "", "", "icon", "title", "description", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$OptionsItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getTitle", "getDescription", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OptionsItem {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private final String action;
        private final String description;
        private final String icon;
        private final String title;

        public OptionsItem(String str, String str2, String str3, String str4) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(str4, "");
            this.icon = str;
            this.title = str2;
            this.description = str3;
            this.action = str4;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.icon;
            String str2 = this.title;
            String str3 = this.description;
            String str4 = this.action;
            StringBuilder sb = new StringBuilder("OptionsItem(icon=");
            sb.append(str);
            sb.append(", title=");
            sb.append(str2);
            sb.append(", description=");
            sb.append(str3);
            sb.append(", action=");
            sb.append(str4);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 115;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            String str;
            int i = 2 % 2;
            int i2 = ColorUtils + 103;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                iHashCode = ((((this.icon.hashCode() * 75) % this.title.hashCode()) << 64) >>> this.description.hashCode()) >> 104;
                str = this.action;
            } else {
                iHashCode = ((((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31;
                str = this.action;
            }
            int iHashCode2 = iHashCode + str.hashCode();
            int i3 = ColorUtils + 31;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode2;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtils + 67;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 37;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getIcon() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 121;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.icon;
            int i5 = i3 + 33;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 81 / 0;
            }
            return str;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 33;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.description;
            int i5 = i2 + 103;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getAction() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 3;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return this.action;
            }
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
        
            throw null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
        
            if ((r6 instanceof br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem) != false) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0028, code lost:
        
            r6 = (br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem) r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.icon, r6.icon) != false) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
        
            r6 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtilsCompanion + 79;
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtils = r6 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
        
            if ((r6 % 2) == 0) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0049, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title) != false) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x004b, code lost:
        
            r6 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtilsCompanion + 55;
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtils = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x0054, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.description, r6.description) != false) goto L30;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
        
            r6 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtils + 99;
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtilsCompanion = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0068, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0071, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.action, r6.action) != false) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0073, code lost:
        
            r6 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtilsCompanion + 13;
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtils = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x007c, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x007d, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
        
            r2 = r2 + 89;
            br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtils = r2 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
        
            if ((r2 % 2) != 0) goto L11;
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
                int r1 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtils
                int r1 = r1 + 31
                int r2 = r1 % 128
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtilsCompanion = r2
                int r1 = r1 % r0
                r3 = 1
                r4 = 0
                if (r1 != 0) goto L15
                r1 = 6
                int r1 = r1 / r4
                if (r5 != r6) goto L23
                goto L17
            L15:
                if (r5 != r6) goto L23
            L17:
                int r2 = r2 + 89
                int r6 = r2 % 128
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtils = r6
                int r2 = r2 % r0
                if (r2 != 0) goto L21
                return r3
            L21:
                r6 = 0
                throw r6
            L23:
                boolean r1 = r6 instanceof br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem
                if (r1 != 0) goto L28
                return r4
            L28:
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel$OptionsItem r6 = (br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem) r6
                java.lang.String r1 = r5.icon
                java.lang.String r2 = r6.icon
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                if (r1 != 0) goto L41
                int r6 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtilsCompanion
                int r6 = r6 + 79
                int r1 = r6 % 128
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtils = r1
                int r6 = r6 % r0
                if (r6 == 0) goto L40
                return r3
            L40:
                return r4
            L41:
                java.lang.String r1 = r5.title
                java.lang.String r2 = r6.title
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                if (r1 != 0) goto L55
                int r6 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtilsCompanion
                int r6 = r6 + 55
                int r1 = r6 % 128
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtils = r1
                int r6 = r6 % r0
                return r4
            L55:
                java.lang.String r1 = r5.description
                java.lang.String r2 = r6.description
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
                if (r1 != 0) goto L69
                int r6 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtils
                int r6 = r6 + 99
                int r1 = r6 % 128
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtilsCompanion = r1
                int r6 = r6 % r0
                return r4
            L69:
                java.lang.String r1 = r5.action
                java.lang.String r6 = r6.action
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                if (r6 != 0) goto L7d
                int r6 = br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtilsCompanion
                int r6 = r6 + 13
                int r1 = r6 % 128
                br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.ColorUtils = r1
                int r6 = r6 % r0
                return r4
            L7d:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanHomeModel.OptionsItem.equals(java.lang.Object):boolean");
        }

        public final OptionsItem copy(String icon, String title, String description, String action) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(icon, "");
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(description, "");
            Intrinsics.checkNotNullParameter(action, "");
            OptionsItem optionsItem = new OptionsItem(icon, title, description, action);
            int i2 = ColorUtils + 41;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return optionsItem;
        }

        public final String component4() {
            int i = 2 % 2;
            int i2 = ColorUtils + 25;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.action;
            int i5 = i3 + 99;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component3() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 39;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                str = this.description;
                int i4 = 72 / 0;
            } else {
                str = this.description;
            }
            int i5 = i2 + 65;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtils + 1;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 121;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 83;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.icon;
            int i4 = i3 + 69;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 76 / 0;
            }
            return str;
        }

        public static /* synthetic */ OptionsItem copy$default(OptionsItem optionsItem, String str, String str2, String str3, String str4, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 59;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                str = optionsItem.icon;
            }
            if ((i & 2) != 0) {
                int i6 = i4 + 83;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    String str5 = optionsItem.title;
                    throw null;
                }
                str2 = optionsItem.title;
            }
            if ((i & 4) != 0) {
                int i7 = ColorUtils + 73;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                str3 = optionsItem.description;
            }
            if ((i & 8) != 0) {
                int i9 = ColorUtils + 103;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    str4 = optionsItem.action;
                    int i10 = 99 / 0;
                } else {
                    str4 = optionsItem.action;
                }
            }
            return optionsItem.copy(str, str2, str3, str4);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001f\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItem;", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItemAction;", "action", "", "icon", "description", "analyticsItemId", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItemAction;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItemAction;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItemAction;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItemAction;", "getAction", "Ljava/lang/String;", "getIcon", "getDescription", "getAnalyticsItemId"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class MenuItem {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private final MenuItemAction action;
        private final String analyticsItemId;
        private final String description;
        private final String icon;

        public MenuItem(MenuItemAction menuItemAction, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(menuItemAction, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            this.action = menuItemAction;
            this.icon = str;
            this.description = str2;
            this.analyticsItemId = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            MenuItemAction menuItemAction = this.action;
            String str = this.icon;
            String str2 = this.description;
            String str3 = this.analyticsItemId;
            StringBuilder sb = new StringBuilder("MenuItem(action=");
            sb.append(menuItemAction);
            sb.append(", icon=");
            sb.append(str);
            sb.append(", description=");
            sb.append(str2);
            sb.append(", analyticsItemId=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 71;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 91;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((((this.action.hashCode() * 31) + this.icon.hashCode()) * 31) + this.description.hashCode()) * 31) + this.analyticsItemId.hashCode();
            int i4 = FlutterError + 121;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getIcon() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 5;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return this.icon;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 57;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String str = this.description;
            if (i3 != 0) {
                int i4 = 64 / 0;
            }
            return str;
        }

        public final String getAnalyticsItemId() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 87;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String str = this.analyticsItemId;
            if (i3 != 0) {
                int i4 = 40 / 0;
            }
            return str;
        }

        public final MenuItemAction getAction() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 95;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return this.action;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 21;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            if (this == other) {
                int i5 = i2 + 55;
                ColorUtilsCompanion = i5 % 128;
                return i5 % 2 != 0;
            }
            if (!(other instanceof MenuItem)) {
                return false;
            }
            MenuItem menuItem = (MenuItem) other;
            if (!Intrinsics.areEqual(this.action, menuItem.action)) {
                int i6 = ColorUtilsCompanion + 115;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.icon, menuItem.icon)) {
                return false;
            }
            if (Intrinsics.areEqual(this.description, menuItem.description)) {
                return Intrinsics.areEqual(this.analyticsItemId, menuItem.analyticsItemId);
            }
            int i8 = FlutterError + 69;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }

        public final MenuItem copy(MenuItemAction action, String icon, String description, String analyticsItemId) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(action, "");
            Intrinsics.checkNotNullParameter(icon, "");
            Intrinsics.checkNotNullParameter(description, "");
            Intrinsics.checkNotNullParameter(analyticsItemId, "");
            MenuItem menuItem = new MenuItem(action, icon, description, analyticsItemId);
            int i2 = FlutterError + 101;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return menuItem;
        }

        public final String component4() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 67;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.analyticsItemId;
            int i4 = i3 + 9;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 53 / 0;
            }
            return str;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = FlutterError + 57;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            String str = this.description;
            int i4 = i3 + 99;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 9;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.icon;
            int i5 = i3 + 1;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final MenuItemAction component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 35;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.action;
            }
            throw null;
        }

        public static /* synthetic */ MenuItem copy$default(MenuItem menuItem, MenuItemAction menuItemAction, String str, String str2, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                menuItemAction = menuItem.action;
            }
            if ((i & 2) != 0) {
                str = menuItem.icon;
            }
            if ((i & 4) != 0) {
                str2 = menuItem.description;
                int i3 = FlutterError + 45;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
            if ((i & 8) != 0) {
                str3 = menuItem.analyticsItemId;
                int i5 = ColorUtilsCompanion + 89;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 3 / 4;
                }
            }
            return menuItem.copy(menuItemAction, str, str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItemAction;", "", "", "type", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanHomeModel$MenuItemAction;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class MenuItemAction {
        private static int ColorUtils = 1;
        private static int FlutterError;
        private final String type;
        private final String value;

        public MenuItemAction(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.type = str;
            this.value = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.type;
            String str2 = this.value;
            StringBuilder sb = new StringBuilder("MenuItemAction(type=");
            sb.append(str);
            sb.append(", value=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 61;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 85;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.type.hashCode() * 31) + this.value.hashCode();
            int i4 = FlutterError + 23;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 19;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.value;
            int i5 = i2 + 57;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 57 / 0;
            }
            return str;
        }

        public final String getType() {
            int i = 2 % 2;
            int i2 = ColorUtils + 77;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.type;
            int i5 = i3 + 1;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 55 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof MenuItemAction)) {
                int i2 = ColorUtils + 13;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            MenuItemAction menuItemAction = (MenuItemAction) other;
            if (!Intrinsics.areEqual(this.type, menuItemAction.type)) {
                int i4 = ColorUtils + 27;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.value, menuItemAction.value)) {
                return true;
            }
            int i6 = ColorUtils + 43;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final MenuItemAction copy(String type, String value) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(type, "");
            Intrinsics.checkNotNullParameter(value, "");
            MenuItemAction menuItemAction = new MenuItemAction(type, value);
            int i2 = ColorUtils + 63;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return menuItemAction;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = FlutterError + 19;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            String str = this.value;
            if (i3 == 0) {
                int i4 = 20 / 0;
            }
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 63;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.type;
            int i5 = i3 + 97;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ MenuItemAction copy$default(MenuItemAction menuItemAction, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtils + 49;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                str = menuItemAction.type;
            }
            if ((i & 2) != 0) {
                int i5 = FlutterError + 69;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    String str3 = menuItemAction.value;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str2 = menuItemAction.value;
            }
            return menuItemAction.copy(str, str2);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.navigationTitle;
        String str2 = this.helpCenter;
        Resume resume = this.resume;
        Disclaimer disclaimer = this.disclaimer;
        Options options = this.options;
        List<MenuItem> list = this.menu;
        StringBuilder sb = new StringBuilder("RotativeLoanHomeModel(navigationTitle=");
        sb.append(str);
        sb.append(", helpCenter=");
        sb.append(str2);
        sb.append(", resume=");
        sb.append(resume);
        sb.append(", disclaimer=");
        sb.append(disclaimer);
        sb.append(", options=");
        sb.append(options);
        sb.append(", menu=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int iHashCode = this.navigationTitle.hashCode();
        int iHashCode2 = this.helpCenter.hashCode();
        int iHashCode3 = this.resume.hashCode();
        Disclaimer disclaimer = this.disclaimer;
        int iHashCode4 = 0;
        int iHashCode5 = disclaimer == null ? 0 : disclaimer.hashCode();
        Options options = this.options;
        if (options != null) {
            int i2 = FlutterError + 95;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode4 = options.hashCode();
        }
        int iHashCode6 = (((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode5) * 31) + iHashCode4) * 31) + this.menu.hashCode();
        int i4 = FlutterError + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode6;
    }

    public final Resume getResume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Resume resume = this.resume;
        int i5 = i2 + 95;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return resume;
    }

    public final Options getOptions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Options options = this.options;
        int i4 = i3 + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return options;
    }

    public final String getNavigationTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.navigationTitle;
        int i5 = i3 + 53;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<MenuItem> getMenu() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<MenuItem> list = this.menu;
        int i5 = i3 + 85;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getHelpCenter() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.helpCenter;
            int i4 = 13 / 0;
        } else {
            str = this.helpCenter;
        }
        int i5 = i2 + 95;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Disclaimer getDisclaimer() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.disclaimer;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 31;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof RotativeLoanHomeModel)) {
            int i4 = IsEnabledMessage + 117;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        RotativeLoanHomeModel rotativeLoanHomeModel = (RotativeLoanHomeModel) other;
        if (!Intrinsics.areEqual(this.navigationTitle, rotativeLoanHomeModel.navigationTitle)) {
            int i6 = FlutterError + 117;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.helpCenter, rotativeLoanHomeModel.helpCenter)) {
            int i8 = FlutterError + 119;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.resume, rotativeLoanHomeModel.resume)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.disclaimer, rotativeLoanHomeModel.disclaimer)) {
            int i10 = FlutterError + 83;
            IsEnabledMessage = i10 % 128;
            return i10 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.options, rotativeLoanHomeModel.options)) {
            return false;
        }
        if (Intrinsics.areEqual(this.menu, rotativeLoanHomeModel.menu)) {
            return true;
        }
        int i11 = IsEnabledMessage + 111;
        FlutterError = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 26 / 0;
        }
        return false;
    }

    public final RotativeLoanHomeModel copy(String navigationTitle, String helpCenter, Resume resume, Disclaimer disclaimer, Options options, List<MenuItem> menu) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(navigationTitle, "");
        Intrinsics.checkNotNullParameter(helpCenter, "");
        Intrinsics.checkNotNullParameter(resume, "");
        Intrinsics.checkNotNullParameter(menu, "");
        RotativeLoanHomeModel rotativeLoanHomeModel = new RotativeLoanHomeModel(navigationTitle, helpCenter, resume, disclaimer, options, menu);
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanHomeModel;
    }

    public final List<MenuItem> component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.menu;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Options component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Options options = this.options;
        int i5 = i2 + 9;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return options;
    }

    public final Disclaimer component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Disclaimer disclaimer = this.disclaimer;
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
        return disclaimer;
    }

    public final Resume component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 115;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Resume resume = this.resume;
        int i4 = i2 + 35;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return resume;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.helpCenter;
        int i5 = i3 + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.navigationTitle;
        int i5 = i3 + 101;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RotativeLoanHomeModel copy$default(RotativeLoanHomeModel rotativeLoanHomeModel, String str, String str2, Resume resume, Disclaimer disclaimer, Options options, List list, int i, Object obj) {
        Resume resume2;
        Disclaimer disclaimer2;
        int i2 = 2 % 2;
        int i3 = FlutterError + 15;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        String str3 = (i3 % 2 == 0 && (i & 1) != 0) ? rotativeLoanHomeModel.navigationTitle : str;
        String str4 = (i & 2) != 0 ? rotativeLoanHomeModel.helpCenter : str2;
        if ((i & 4) != 0) {
            int i5 = i4 + 11;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                Resume resume3 = rotativeLoanHomeModel.resume;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            resume2 = rotativeLoanHomeModel.resume;
        } else {
            resume2 = resume;
        }
        if ((i & 8) != 0) {
            int i6 = i4 + 105;
            int i7 = i6 % 128;
            FlutterError = i7;
            int i8 = i6 % 2;
            disclaimer2 = rotativeLoanHomeModel.disclaimer;
            int i9 = i7 + 115;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 5 / 4;
            }
        } else {
            disclaimer2 = disclaimer;
        }
        return rotativeLoanHomeModel.copy(str3, str4, resume2, disclaimer2, (i & 16) != 0 ? rotativeLoanHomeModel.options : options, (i & 32) != 0 ? rotativeLoanHomeModel.menu : list);
    }
}
