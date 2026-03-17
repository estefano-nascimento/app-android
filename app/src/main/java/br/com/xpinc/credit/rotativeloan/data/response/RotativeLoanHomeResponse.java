package br.com.xpinc.credit.rotativeloan.data.response;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b\u0080\b\u0018\u00002\u00020\u0001:\u000b0123456789:BM\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0001\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJV\u0010\u001b\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\b\u0003\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b-\u0010\u0018R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b/\u0010\u001a"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse;", "", "", "navigationTitle", "helpCenter", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$ResumeResponse;", "resume", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DisclaimerResponse;", "disclaimer", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$OptionsResponse;", "options", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$MenuItemResponse;", "menu", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$ResumeResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DisclaimerResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$OptionsResponse;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$ResumeResponse;", "component4", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DisclaimerResponse;", "component5", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$OptionsResponse;", "component6", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$ResumeResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DisclaimerResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$OptionsResponse;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getNavigationTitle", "getHelpCenter", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$ResumeResponse;", "getResume", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DisclaimerResponse;", "getDisclaimer", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$OptionsResponse;", "getOptions", "Ljava/util/List;", "getMenu", "ResumeResponse", "DetailResponse", "InfoResponse", "InfoDescriptionItemResponse", "DescriptionResponse", "LinkTextResponse", "DisclaimerResponse", "OptionsResponse", "OptionsItemResponse", "MenuItemResponse", "MenuItemActionResponse"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanHomeResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final DisclaimerResponse disclaimer;
    private final String helpCenter;
    private final List<MenuItemResponse> menu;
    private final String navigationTitle;
    private final OptionsResponse options;
    private final ResumeResponse resume;

    public RotativeLoanHomeResponse(@Json(name = "navigationTitle") String str, @Json(name = "helpCenter") String str2, @Json(name = "resume") ResumeResponse resumeResponse, @Json(name = "disclaimer") DisclaimerResponse disclaimerResponse, @Json(name = "options") OptionsResponse optionsResponse, @Json(name = "menu") List<MenuItemResponse> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(resumeResponse, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.navigationTitle = str;
        this.helpCenter = str2;
        this.resume = resumeResponse;
        this.disclaimer = disclaimerResponse;
        this.options = optionsResponse;
        this.menu = list;
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JP\u0010\u0018\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0003\u0010\t\u001a\u00020\b2\b\b\u0003\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b)\u0010\u0012R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b-\u0010\u0017"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$ResumeResponse;", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DetailResponse;", "limitDetail", "consumedDetail", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$InfoResponse;", "limitInfo", "conditionsInfo", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DescriptionResponse;", "description", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$LinkTextResponse;", "linkText", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DetailResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DetailResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$InfoResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$InfoResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DescriptionResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$LinkTextResponse;)V", "component1", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DetailResponse;", "component2", "component3", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$InfoResponse;", "component4", "component5", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DescriptionResponse;", "component6", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$LinkTextResponse;", "copy", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DetailResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DetailResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$InfoResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$InfoResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DescriptionResponse;Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$LinkTextResponse;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$ResumeResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DetailResponse;", "getLimitDetail", "getConsumedDetail", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$InfoResponse;", "getLimitInfo", "getConditionsInfo", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DescriptionResponse;", "getDescription", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$LinkTextResponse;", "getLinkText"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ResumeResponse {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final InfoResponse conditionsInfo;
        private final DetailResponse consumedDetail;
        private final DescriptionResponse description;
        private final DetailResponse limitDetail;
        private final InfoResponse limitInfo;
        private final LinkTextResponse linkText;

        public ResumeResponse(@Json(name = "limit") DetailResponse detailResponse, @Json(name = "consumed") DetailResponse detailResponse2, @Json(name = "limitInfo") InfoResponse infoResponse, @Json(name = "conditionsInfo") InfoResponse infoResponse2, @Json(name = "description") DescriptionResponse descriptionResponse, @Json(name = "linkText") LinkTextResponse linkTextResponse) {
            Intrinsics.checkNotNullParameter(detailResponse, "");
            Intrinsics.checkNotNullParameter(infoResponse, "");
            Intrinsics.checkNotNullParameter(descriptionResponse, "");
            Intrinsics.checkNotNullParameter(linkTextResponse, "");
            this.limitDetail = detailResponse;
            this.consumedDetail = detailResponse2;
            this.limitInfo = infoResponse;
            this.conditionsInfo = infoResponse2;
            this.description = descriptionResponse;
            this.linkText = linkTextResponse;
        }

        public final String toString() {
            int i = 2 % 2;
            DetailResponse detailResponse = this.limitDetail;
            DetailResponse detailResponse2 = this.consumedDetail;
            InfoResponse infoResponse = this.limitInfo;
            InfoResponse infoResponse2 = this.conditionsInfo;
            DescriptionResponse descriptionResponse = this.description;
            LinkTextResponse linkTextResponse = this.linkText;
            StringBuilder sb = new StringBuilder("ResumeResponse(limitDetail=");
            sb.append(detailResponse);
            sb.append(", consumedDetail=");
            sb.append(detailResponse2);
            sb.append(", limitInfo=");
            sb.append(infoResponse);
            sb.append(", conditionsInfo=");
            sb.append(infoResponse2);
            sb.append(", description=");
            sb.append(descriptionResponse);
            sb.append(", linkText=");
            sb.append(linkTextResponse);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 57;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0039 A[PHI: r1 r3 r4
          0x0039: PHI (r1v18 int) = (r1v6 int), (r1v19 int) binds: [B:14:0x0034, B:11:0x0030] A[DONT_GENERATE, DONT_INLINE]
          0x0039: PHI (r3v4 int) = (r3v1 int), (r3v0 int) binds: [B:14:0x0034, B:11:0x0030] A[DONT_GENERATE, DONT_INLINE]
          0x0039: PHI (r4v10 int) = (r4v3 int), (r4v11 int) binds: [B:14:0x0034, B:11:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int hashCode() {
            /*
                r7 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.ResumeResponse.IsEnabledMessage
                int r1 = r1 + 7
                int r2 = r1 % 128
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.ResumeResponse.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                r2 = 1
                r3 = 0
                if (r1 != 0) goto L1c
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$DetailResponse r1 = r7.limitDetail
                int r1 = r1.hashCode()
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$DetailResponse r4 = r7.consumedDetail
                if (r4 != 0) goto L34
                r4 = r2
                goto L27
            L1c:
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$DetailResponse r1 = r7.limitDetail
                int r1 = r1.hashCode()
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$DetailResponse r4 = r7.consumedDetail
                if (r4 != 0) goto L33
                r4 = r3
            L27:
                int r5 = br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.ResumeResponse.IsEnabledMessage
                int r5 = r5 + 91
                int r6 = r5 % 128
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.ResumeResponse.IsEnabledMessageCompanion = r6
                int r5 = r5 % r0
                if (r5 != 0) goto L39
                goto L3a
            L33:
                r2 = r3
            L34:
                int r3 = r4.hashCode()
                r4 = r2
            L39:
                r2 = r3
            L3a:
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$InfoResponse r3 = r7.limitInfo
                int r3 = r3.hashCode()
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$InfoResponse r5 = r7.conditionsInfo
                if (r5 == 0) goto L5c
                int r4 = br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.ResumeResponse.IsEnabledMessage
                int r4 = r4 + 31
                int r6 = r4 % 128
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.ResumeResponse.IsEnabledMessageCompanion = r6
                int r4 = r4 % r0
                if (r4 == 0) goto L54
                int r4 = r5.hashCode()
                goto L5c
            L54:
                r5.hashCode()
                r0 = 0
                r0.hashCode()
                throw r0
            L5c:
                int r1 = r1 * 31
                int r1 = r1 + r2
                int r1 = r1 * 31
                int r1 = r1 + r3
                int r1 = r1 * 31
                int r1 = r1 + r4
                int r1 = r1 * 31
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$DescriptionResponse r0 = r7.description
                int r0 = r0.hashCode()
                int r1 = r1 + r0
                int r1 = r1 * 31
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$LinkTextResponse r0 = r7.linkText
                int r0 = r0.hashCode()
                int r1 = r1 + r0
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.ResumeResponse.hashCode():int");
        }

        public final LinkTextResponse getLinkText() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 47;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            LinkTextResponse linkTextResponse = this.linkText;
            int i4 = i2 + 9;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return linkTextResponse;
        }

        public final InfoResponse getLimitInfo() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 69;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            InfoResponse infoResponse = this.limitInfo;
            int i5 = i2 + 37;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return infoResponse;
        }

        public final DetailResponse getLimitDetail() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 77;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            DetailResponse detailResponse = this.limitDetail;
            if (i3 == 0) {
                int i4 = 54 / 0;
            }
            return detailResponse;
        }

        public final DescriptionResponse getDescription() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 21;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            DescriptionResponse descriptionResponse = this.description;
            int i5 = i2 + 81;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return descriptionResponse;
        }

        public final DetailResponse getConsumedDetail() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 51;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            DetailResponse detailResponse = this.consumedDetail;
            int i5 = i2 + 37;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return detailResponse;
        }

        public final InfoResponse getConditionsInfo() {
            InfoResponse infoResponse;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 103;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                infoResponse = this.conditionsInfo;
                int i4 = 40 / 0;
            } else {
                infoResponse = this.conditionsInfo;
            }
            int i5 = i2 + 125;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return infoResponse;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 23;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 27;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            if (!(other instanceof ResumeResponse)) {
                return false;
            }
            ResumeResponse resumeResponse = (ResumeResponse) other;
            if (!Intrinsics.areEqual(this.limitDetail, resumeResponse.limitDetail)) {
                int i7 = IsEnabledMessageCompanion + 3;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.consumedDetail, resumeResponse.consumedDetail)) {
                int i9 = IsEnabledMessageCompanion + 83;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.limitInfo, resumeResponse.limitInfo)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.conditionsInfo, resumeResponse.conditionsInfo)) {
                int i11 = IsEnabledMessage + 17;
                IsEnabledMessageCompanion = i11 % 128;
                int i12 = i11 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.description, resumeResponse.description)) {
                return Intrinsics.areEqual(this.linkText, resumeResponse.linkText);
            }
            int i13 = IsEnabledMessage + 7;
            IsEnabledMessageCompanion = i13 % 128;
            int i14 = i13 % 2;
            return false;
        }

        public final ResumeResponse copy(@Json(name = "limit") DetailResponse limitDetail, @Json(name = "consumed") DetailResponse consumedDetail, @Json(name = "limitInfo") InfoResponse limitInfo, @Json(name = "conditionsInfo") InfoResponse conditionsInfo, @Json(name = "description") DescriptionResponse description, @Json(name = "linkText") LinkTextResponse linkText) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(limitDetail, "");
            Intrinsics.checkNotNullParameter(limitInfo, "");
            Intrinsics.checkNotNullParameter(description, "");
            Intrinsics.checkNotNullParameter(linkText, "");
            ResumeResponse resumeResponse = new ResumeResponse(limitDetail, consumedDetail, limitInfo, conditionsInfo, description, linkText);
            int i2 = IsEnabledMessageCompanion + 89;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return resumeResponse;
            }
            throw null;
        }

        public final LinkTextResponse component6() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 5;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.linkText;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final DescriptionResponse component5() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 11;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            DescriptionResponse descriptionResponse = this.description;
            int i5 = i2 + 29;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 52 / 0;
            }
            return descriptionResponse;
        }

        public final InfoResponse component4() {
            InfoResponse infoResponse;
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 5;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                infoResponse = this.conditionsInfo;
                int i4 = 26 / 0;
            } else {
                infoResponse = this.conditionsInfo;
            }
            int i5 = i2 + 13;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return infoResponse;
            }
            throw null;
        }

        public final InfoResponse component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.limitInfo;
            }
            throw null;
        }

        public final DetailResponse component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 101;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            DetailResponse detailResponse = this.consumedDetail;
            int i4 = i2 + 61;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return detailResponse;
        }

        public final DetailResponse component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 117;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.limitDetail;
            }
            throw null;
        }

        public static /* synthetic */ ResumeResponse copy$default(ResumeResponse resumeResponse, DetailResponse detailResponse, DetailResponse detailResponse2, InfoResponse infoResponse, InfoResponse infoResponse2, DescriptionResponse descriptionResponse, LinkTextResponse linkTextResponse, int i, Object obj) {
            InfoResponse infoResponse3;
            LinkTextResponse linkTextResponse2;
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 25;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            DetailResponse detailResponse3 = (i3 % 2 == 0 && (i & 1) != 0) ? resumeResponse.limitDetail : detailResponse;
            DetailResponse detailResponse4 = (i & 2) != 0 ? resumeResponse.consumedDetail : detailResponse2;
            InfoResponse infoResponse4 = (i & 4) != 0 ? resumeResponse.limitInfo : infoResponse;
            if ((i & 8) != 0) {
                int i5 = i4 + 27;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    infoResponse3 = resumeResponse.conditionsInfo;
                    int i6 = 30 / 0;
                } else {
                    infoResponse3 = resumeResponse.conditionsInfo;
                }
            } else {
                infoResponse3 = infoResponse2;
            }
            DescriptionResponse descriptionResponse2 = (i & 16) != 0 ? resumeResponse.description : descriptionResponse;
            if ((i & 32) != 0) {
                int i7 = i4 + 99;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                linkTextResponse2 = resumeResponse.linkText;
            } else {
                linkTextResponse2 = linkTextResponse;
            }
            return resumeResponse.copy(detailResponse3, detailResponse4, infoResponse4, infoResponse3, descriptionResponse2, linkTextResponse2);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DetailResponse;", "", "", "label", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DetailResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DetailResponse {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;
        private final String label;
        private final String value;

        public DetailResponse(@Json(name = "label") String str, @Json(name = "value") String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.label = str;
            this.value = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.value;
            StringBuilder sb = new StringBuilder("DetailResponse(label=");
            sb.append(str);
            sb.append(", value=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 79;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 81;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.label.hashCode() * 31) + this.value.hashCode();
            int i4 = FlutterError + 39;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 57;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.value;
            int i5 = i2 + 7;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = FlutterError + 43;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.label;
            int i5 = i3 + 101;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError + 27;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof DetailResponse)) {
                int i4 = i3 + 75;
                FlutterError = i4 % 128;
                return i4 % 2 == 0;
            }
            DetailResponse detailResponse = (DetailResponse) other;
            if (!Intrinsics.areEqual(this.label, detailResponse.label)) {
                return false;
            }
            if (Intrinsics.areEqual(this.value, detailResponse.value)) {
                int i5 = IsEnabledMessageCompanion + 91;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return true;
            }
            int i7 = IsEnabledMessageCompanion + 55;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        public final DetailResponse copy(@Json(name = "label") String label, @Json(name = "value") String value) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(value, "");
            DetailResponse detailResponse = new DetailResponse(label, value);
            int i2 = IsEnabledMessageCompanion + 41;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return detailResponse;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = FlutterError + 63;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.value;
            int i5 = i3 + 109;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 61;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.label;
            int i5 = i3 + 13;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public static /* synthetic */ DetailResponse copy$default(DetailResponse detailResponse, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 119;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                str = detailResponse.label;
            }
            if ((i & 2) != 0) {
                int i6 = i3 + 111;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                str2 = detailResponse.value;
                if (i7 == 0) {
                    int i8 = 94 / 0;
                }
            }
            return detailResponse.copy(str, str2);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ4\u0010\u000f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\u000e\b\u0003\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u000bR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$InfoResponse;", "", "", "navigationTitle", "title", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$InfoDescriptionItemResponse;", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$InfoResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getNavigationTitle", "getTitle", "Ljava/util/List;", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class InfoResponse {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final List<InfoDescriptionItemResponse> description;
        private final String navigationTitle;
        private final String title;

        public InfoResponse(@Json(name = "navigationTitle") String str, @Json(name = "title") String str2, @Json(name = "description") List<InfoDescriptionItemResponse> list) {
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
            List<InfoDescriptionItemResponse> list = this.description;
            StringBuilder sb = new StringBuilder("InfoResponse(navigationTitle=");
            sb.append(str);
            sb.append(", title=");
            sb.append(str2);
            sb.append(", description=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 89;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 45;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.navigationTitle.hashCode();
            return i3 != 0 ? (((iHashCode >> 47) % this.title.hashCode()) % 127) >> this.description.hashCode() : (((iHashCode * 31) + this.title.hashCode()) * 31) + this.description.hashCode();
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 13;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.title;
            int i4 = i2 + 77;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String getNavigationTitle() {
            int i = 2 % 2;
            int i2 = ColorUtils + 71;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.navigationTitle;
            int i5 = i3 + 73;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final List<InfoDescriptionItemResponse> getDescription() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 45;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            List<InfoDescriptionItemResponse> list = this.description;
            int i5 = i2 + 65;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return list;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 15;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof InfoResponse)) {
                int i4 = IsEnabledMessageCompanion + 95;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            InfoResponse infoResponse = (InfoResponse) other;
            if (Intrinsics.areEqual(this.navigationTitle, infoResponse.navigationTitle)) {
                return Intrinsics.areEqual(this.title, infoResponse.title) && Intrinsics.areEqual(this.description, infoResponse.description);
            }
            int i6 = IsEnabledMessageCompanion + 3;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return false;
            }
            throw null;
        }

        public final InfoResponse copy(@Json(name = "navigationTitle") String navigationTitle, @Json(name = "title") String title, @Json(name = "description") List<InfoDescriptionItemResponse> description) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(navigationTitle, "");
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(description, "");
            InfoResponse infoResponse = new InfoResponse(navigationTitle, title, description);
            int i2 = IsEnabledMessageCompanion + 25;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 58 / 0;
            }
            return infoResponse;
        }

        public final List<InfoDescriptionItemResponse> component3() {
            int i = 2 % 2;
            int i2 = ColorUtils + 27;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            List<InfoDescriptionItemResponse> list = this.description;
            if (i3 != 0) {
                int i4 = 52 / 0;
            }
            return list;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 71;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.title;
            int i4 = i2 + 99;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 21;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                str = this.navigationTitle;
                int i4 = 24 / 0;
            } else {
                str = this.navigationTitle;
            }
            int i5 = i2 + 59;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InfoResponse copy$default(InfoResponse infoResponse, String str, String str2, List list, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 15;
            int i4 = i3 % 128;
            ColorUtils = i4;
            if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
                str = infoResponse.navigationTitle;
            }
            if ((i & 2) != 0) {
                str2 = infoResponse.title;
            }
            if ((i & 4) != 0) {
                int i5 = i4 + 5;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    List<InfoDescriptionItemResponse> list2 = infoResponse.description;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                list = infoResponse.description;
            }
            return infoResponse.copy(str, str2, list);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$InfoDescriptionItemResponse;", "", "", "label", "accessibilityLabel", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$InfoDescriptionItemResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getAccessibilityLabel"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class InfoDescriptionItemResponse {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        private final String accessibilityLabel;
        private final String label;

        public InfoDescriptionItemResponse(@Json(name = "label") String str, @Json(name = "accessibilityLabel") String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.label = str;
            this.accessibilityLabel = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.accessibilityLabel;
            StringBuilder sb = new StringBuilder("InfoDescriptionItemResponse(label=");
            sb.append(str);
            sb.append(", accessibilityLabel=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 33;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 65;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.label.hashCode() * 31) + this.accessibilityLabel.hashCode();
            int i4 = IsEnabledMessage + 103;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 62 / 0;
            }
            return iHashCode;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = ColorUtils + 9;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.label;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getAccessibilityLabel() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 17;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.accessibilityLabel;
            int i5 = i2 + 93;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtils + 37;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof InfoDescriptionItemResponse)) {
                int i4 = IsEnabledMessage + 27;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.label, ((InfoDescriptionItemResponse) other).label)) {
                int i6 = IsEnabledMessage + 87;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (!(!Intrinsics.areEqual(this.accessibilityLabel, r6.accessibilityLabel))) {
                return true;
            }
            int i8 = ColorUtils + 61;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }

        public final InfoDescriptionItemResponse copy(@Json(name = "label") String label, @Json(name = "accessibilityLabel") String accessibilityLabel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            Intrinsics.checkNotNullParameter(accessibilityLabel, "");
            InfoDescriptionItemResponse infoDescriptionItemResponse = new InfoDescriptionItemResponse(label, accessibilityLabel);
            int i2 = ColorUtils + 33;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 38 / 0;
            }
            return infoDescriptionItemResponse;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtils + 69;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.accessibilityLabel;
            int i5 = i3 + 59;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 61;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.label;
            int i5 = i3 + 77;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ InfoDescriptionItemResponse copy$default(InfoDescriptionItemResponse infoDescriptionItemResponse, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 51;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
                int i5 = i4 + 71;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    String str3 = infoDescriptionItemResponse.label;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str = infoDescriptionItemResponse.label;
            }
            if ((i & 2) != 0) {
                int i6 = ColorUtils + 3;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                str2 = infoDescriptionItemResponse.accessibilityLabel;
            }
            return infoDescriptionItemResponse.copy(str, str2);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ&\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DescriptionResponse;", "", "", "label", "icon", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DescriptionResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DescriptionResponse {
        private static int ColorUtils = 1;
        private static int FlutterError;
        private final String icon;
        private final String label;

        public DescriptionResponse(@Json(name = "label") String str, @Json(name = "icon") String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            this.label = str;
            this.icon = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.icon;
            StringBuilder sb = new StringBuilder("DescriptionResponse(label=");
            sb.append(str);
            sb.append(", icon=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 21;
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
            int i2 = ColorUtils + 29;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode2 = this.label.hashCode();
            String str = this.icon;
            if (str == null) {
                int i4 = ColorUtils + 73;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            return (iHashCode2 * 31) + iHashCode;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 43;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            String str = this.label;
            int i5 = i2 + 103;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getIcon() {
            int i = 2 % 2;
            int i2 = ColorUtils + 31;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return this.icon;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof DescriptionResponse)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.label, ((DescriptionResponse) other).label)) {
                int i2 = FlutterError + 43;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (!(!Intrinsics.areEqual(this.icon, r6.icon))) {
                return true;
            }
            int i4 = ColorUtils + 123;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final DescriptionResponse copy(@Json(name = "label") String label, @Json(name = "icon") String icon) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            DescriptionResponse descriptionResponse = new DescriptionResponse(label, icon);
            int i2 = FlutterError + 77;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return descriptionResponse;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 119;
            ColorUtils = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.icon;
            int i4 = i2 + 5;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 85;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.label;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ DescriptionResponse copy$default(DescriptionResponse descriptionResponse, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = FlutterError + 85;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    String str3 = descriptionResponse.label;
                    throw null;
                }
                str = descriptionResponse.label;
            }
            if ((i & 2) != 0) {
                int i4 = FlutterError + 69;
                int i5 = i4 % 128;
                ColorUtils = i5;
                if (i4 % 2 == 0) {
                    String str4 = descriptionResponse.icon;
                    throw null;
                }
                str2 = descriptionResponse.icon;
                int i6 = i5 + 95;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
            return descriptionResponse.copy(str, str2);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ&\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$LinkTextResponse;", "", "", "label", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$LinkTextResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class LinkTextResponse {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private final String action;
        private final String label;

        public LinkTextResponse(@Json(name = "label") String str, @Json(name = "action") String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            this.label = str;
            this.action = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.label;
            String str2 = this.action;
            StringBuilder sb = new StringBuilder("LinkTextResponse(label=");
            sb.append(str);
            sb.append(", action=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 53;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 87 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = FlutterError + 59;
            ColorUtilsCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                this.label.hashCode();
                obj.hashCode();
                throw null;
            }
            int iHashCode2 = this.label.hashCode();
            String str = this.action;
            if (str == null) {
                int i3 = ColorUtilsCompanion + 79;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            int i5 = (iHashCode2 * 31) + iHashCode;
            int i6 = ColorUtilsCompanion + 73;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return i5;
            }
            throw null;
        }

        public final String getLabel() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 123;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.label;
            int i5 = i3 + 125;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getAction() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 105;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.action;
            int i5 = i2 + 39;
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
                int i2 = FlutterError + 121;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof LinkTextResponse)) {
                return false;
            }
            LinkTextResponse linkTextResponse = (LinkTextResponse) other;
            if (!Intrinsics.areEqual(this.label, linkTextResponse.label)) {
                int i4 = ColorUtilsCompanion + 109;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.action, linkTextResponse.action)) {
                return true;
            }
            int i6 = FlutterError;
            int i7 = i6 + 65;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i6 + 31;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }

        public final LinkTextResponse copy(@Json(name = "label") String label, @Json(name = "action") String action) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(label, "");
            LinkTextResponse linkTextResponse = new LinkTextResponse(label, action);
            int i2 = FlutterError + 77;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return linkTextResponse;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 53;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.action;
            int i5 = i2 + 109;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 47;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.label;
            int i4 = i2 + 99;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public static /* synthetic */ LinkTextResponse copy$default(LinkTextResponse linkTextResponse, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 17;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                str = linkTextResponse.label;
            }
            if ((i & 2) != 0) {
                int i6 = i3 + 77;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    String str3 = linkTextResponse.action;
                    throw null;
                }
                str2 = linkTextResponse.action;
            }
            return linkTextResponse.copy(str, str2);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DisclaimerResponse;", "", "", "icon", "title", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$DisclaimerResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getTitle", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DisclaimerResponse {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final String description;
        private final String icon;
        private final String title;

        public DisclaimerResponse(@Json(name = "icon") String str, @Json(name = "title") String str2, @Json(name = "description") String str3) {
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
            StringBuilder sb = new StringBuilder("DisclaimerResponse(icon=");
            sb.append(str);
            sb.append(", title=");
            sb.append(str2);
            sb.append(", description=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 123;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 89;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode();
            int i4 = FlutterError + 65;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 81;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String str = this.title;
            if (i3 != 0) {
                int i4 = 3 / 0;
            }
            return str;
        }

        public final String getIcon() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 43;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            String str = this.icon;
            int i4 = i2 + 121;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 5;
            FlutterError = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                throw null;
            }
            String str = this.description;
            int i4 = i2 + 105;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 21;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == other) {
                int i4 = i2 + 117;
                FlutterError = i4 % 128;
                return i4 % 2 == 0;
            }
            if (!(other instanceof DisclaimerResponse)) {
                return false;
            }
            DisclaimerResponse disclaimerResponse = (DisclaimerResponse) other;
            if (!Intrinsics.areEqual(this.icon, disclaimerResponse.icon)) {
                int i5 = FlutterError + 15;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.title, disclaimerResponse.title)) {
                return Intrinsics.areEqual(this.description, disclaimerResponse.description);
            }
            int i7 = FlutterError + 1;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        public final DisclaimerResponse copy(@Json(name = "icon") String icon, @Json(name = "title") String title, @Json(name = "description") String description) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(icon, "");
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(description, "");
            DisclaimerResponse disclaimerResponse = new DisclaimerResponse(icon, title, description);
            int i2 = FlutterError + 115;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return disclaimerResponse;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 93;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.description;
            int i5 = i2 + 65;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 11;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.title;
            int i4 = i2 + 105;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 17 / 0;
            }
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 79;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.icon;
            int i5 = i3 + 45;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public static /* synthetic */ DisclaimerResponse copy$default(DisclaimerResponse disclaimerResponse, String str, String str2, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 99;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
                str = disclaimerResponse.icon;
            }
            if ((i & 2) != 0) {
                str2 = disclaimerResponse.title;
            }
            if ((i & 4) != 0) {
                int i5 = i3 + 125;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    String str4 = disclaimerResponse.description;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str3 = disclaimerResponse.description;
            }
            DisclaimerResponse disclaimerResponseCopy = disclaimerResponse.copy(str, str2, str3);
            int i6 = IsEnabledMessage + 83;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return disclaimerResponseCopy;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$OptionsResponse;", "", "", "title", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$OptionsItemResponse;", "list", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$OptionsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Ljava/util/List;", "getList"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OptionsResponse {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        private final List<OptionsItemResponse> list;
        private final String title;

        public OptionsResponse(@Json(name = "title") String str, @Json(name = "list") List<OptionsItemResponse> list) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.title = str;
            this.list = list;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            List<OptionsItemResponse> list = this.list;
            StringBuilder sb = new StringBuilder("OptionsResponse(title=");
            sb.append(str);
            sb.append(", list=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 63;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 87;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.title.hashCode() * 31) + this.list.hashCode();
            int i4 = ColorUtils + 3;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtils + 15;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 69;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final List<OptionsItemResponse> getList() {
            int i = 2 % 2;
            int i2 = ColorUtils + 113;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.list;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtils + 59;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (other instanceof OptionsResponse) {
                OptionsResponse optionsResponse = (OptionsResponse) other;
                return Intrinsics.areEqual(this.title, optionsResponse.title) && Intrinsics.areEqual(this.list, optionsResponse.list);
            }
            int i4 = IsEnabledMessage + 97;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final OptionsResponse copy(@Json(name = "title") String title, @Json(name = "list") List<OptionsItemResponse> list) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(list, "");
            OptionsResponse optionsResponse = new OptionsResponse(title, list);
            int i2 = IsEnabledMessage + 15;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return optionsResponse;
        }

        public final List<OptionsItemResponse> component2() {
            List<OptionsItemResponse> list;
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 105;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                list = this.list;
                int i4 = 17 / 0;
            } else {
                list = this.list;
            }
            int i5 = i2 + 85;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return list;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 75;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 101;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OptionsResponse copy$default(OptionsResponse optionsResponse, String str, List list, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 63;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 89;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                str = optionsResponse.title;
                int i8 = i4 + 43;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
            }
            if ((i & 2) != 0) {
                list = optionsResponse.list;
            }
            return optionsResponse.copy(str, list);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$OptionsItemResponse;", "", "", "icon", "title", "description", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$OptionsItemResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getTitle", "getDescription", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OptionsItemResponse {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final String action;
        private final String description;
        private final String icon;
        private final String title;

        public OptionsItemResponse(@Json(name = "icon") String str, @Json(name = "title") String str2, @Json(name = "description") String str3, @Json(name = "action") String str4) {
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
            StringBuilder sb = new StringBuilder("OptionsItemResponse(icon=");
            sb.append(str);
            sb.append(", title=");
            sb.append(str2);
            sb.append(", description=");
            sb.append(str3);
            sb.append(", action=");
            sb.append(str4);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 43;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 1;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.icon.hashCode();
            return i3 == 0 ? (((((iHashCode - 92) / this.title.hashCode()) >>> 85) >>> this.description.hashCode()) / 89) / this.action.hashCode() : (((((iHashCode * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.action.hashCode();
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 21;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 43;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getIcon() {
            int i = 2 % 2;
            int i2 = FlutterError + 69;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.icon;
            int i4 = i3 + 75;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 87;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.description;
            int i5 = i2 + 99;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getAction() {
            int i = 2 % 2;
            int i2 = FlutterError + 51;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.action;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessage + 63;
                FlutterError = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!(other instanceof OptionsItemResponse)) {
                int i3 = IsEnabledMessage + 23;
                FlutterError = i3 % 128;
                return i3 % 2 != 0;
            }
            OptionsItemResponse optionsItemResponse = (OptionsItemResponse) other;
            if (!Intrinsics.areEqual(this.icon, optionsItemResponse.icon)) {
                int i4 = FlutterError + 63;
                IsEnabledMessage = i4 % 128;
                return i4 % 2 == 0;
            }
            if (!Intrinsics.areEqual(this.title, optionsItemResponse.title)) {
                int i5 = IsEnabledMessage + 47;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.description, optionsItemResponse.description)) {
                int i7 = FlutterError + 63;
                IsEnabledMessage = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.action, optionsItemResponse.action)) {
                return true;
            }
            int i9 = IsEnabledMessage + 41;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }

        public final OptionsItemResponse copy(@Json(name = "icon") String icon, @Json(name = "title") String title, @Json(name = "description") String description, @Json(name = "action") String action) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(icon, "");
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(description, "");
            Intrinsics.checkNotNullParameter(action, "");
            OptionsItemResponse optionsItemResponse = new OptionsItemResponse(icon, title, description, action);
            int i2 = IsEnabledMessage + 59;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return optionsItemResponse;
        }

        public final String component4() {
            int i = 2 % 2;
            int i2 = FlutterError + 111;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.action;
            }
            throw null;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = FlutterError + 71;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.description;
            int i5 = i3 + 95;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 101;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 53;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 37;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this.icon;
            }
            throw null;
        }

        public static /* synthetic */ OptionsItemResponse copy$default(OptionsItemResponse optionsItemResponse, String str, String str2, String str3, String str4, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 19;
            int i4 = i3 % 128;
            FlutterError = i4;
            if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
                int i5 = i4 + 35;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                str = optionsItemResponse.icon;
            }
            if ((i & 2) != 0) {
                int i7 = IsEnabledMessage + 91;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                str2 = optionsItemResponse.title;
            }
            if ((i & 4) != 0) {
                int i9 = FlutterError + 123;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                str3 = optionsItemResponse.description;
            }
            if ((i & 8) != 0) {
                str4 = optionsItemResponse.action;
            }
            return optionsItemResponse.copy(str, str2, str3, str4);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001f\u0010\r"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$MenuItemResponse;", "", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$MenuItemActionResponse;", "action", "", "icon", "description", "analyticsItemId", "<init>", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$MenuItemActionResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$MenuItemActionResponse;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$MenuItemActionResponse;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$MenuItemResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$MenuItemActionResponse;", "getAction", "Ljava/lang/String;", "getIcon", "getDescription", "getAnalyticsItemId"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class MenuItemResponse {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private final MenuItemActionResponse action;
        private final String analyticsItemId;
        private final String description;
        private final String icon;

        public MenuItemResponse(@Json(name = "action") MenuItemActionResponse menuItemActionResponse, @Json(name = "icon") String str, @Json(name = "description") String str2, @Json(name = "analyticsItemId") String str3) {
            Intrinsics.checkNotNullParameter(menuItemActionResponse, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            this.action = menuItemActionResponse;
            this.icon = str;
            this.description = str2;
            this.analyticsItemId = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            MenuItemActionResponse menuItemActionResponse = this.action;
            String str = this.icon;
            String str2 = this.description;
            String str3 = this.analyticsItemId;
            StringBuilder sb = new StringBuilder("MenuItemResponse(action=");
            sb.append(menuItemActionResponse);
            sb.append(", icon=");
            sb.append(str);
            sb.append(", description=");
            sb.append(str2);
            sb.append(", analyticsItemId=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 5;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 81;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.action.hashCode();
            return i3 == 0 ? (((((iHashCode << 111) - this.icon.hashCode()) >>> 91) - this.description.hashCode()) % 60) >> this.analyticsItemId.hashCode() : (((((iHashCode * 31) + this.icon.hashCode()) * 31) + this.description.hashCode()) * 31) + this.analyticsItemId.hashCode();
        }

        public final String getIcon() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 45;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.icon;
            int i5 = i3 + 43;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = FlutterError + 97;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.description;
            }
            throw null;
        }

        public final String getAnalyticsItemId() {
            int i = 2 % 2;
            int i2 = FlutterError + 71;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.analyticsItemId;
            int i4 = i3 + 9;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final MenuItemActionResponse getAction() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 51;
            IsEnabledMessage = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            MenuItemActionResponse menuItemActionResponse = this.action;
            int i4 = i2 + 15;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return menuItemActionResponse;
            }
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            Object obj = null;
            if (this == other) {
                int i2 = FlutterError + 115;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    return true;
                }
                obj.hashCode();
                throw null;
            }
            if (!(other instanceof MenuItemResponse)) {
                int i3 = FlutterError + 39;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    return false;
                }
                obj.hashCode();
                throw null;
            }
            MenuItemResponse menuItemResponse = (MenuItemResponse) other;
            if (!Intrinsics.areEqual(this.action, menuItemResponse.action) || !Intrinsics.areEqual(this.icon, menuItemResponse.icon) || !Intrinsics.areEqual(this.description, menuItemResponse.description)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.analyticsItemId, menuItemResponse.analyticsItemId)) {
                int i4 = IsEnabledMessage + 39;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            int i6 = FlutterError + 115;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 19 / 0;
            }
            return true;
        }

        public final MenuItemResponse copy(@Json(name = "action") MenuItemActionResponse action, @Json(name = "icon") String icon, @Json(name = "description") String description, @Json(name = "analyticsItemId") String analyticsItemId) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(action, "");
            Intrinsics.checkNotNullParameter(icon, "");
            Intrinsics.checkNotNullParameter(description, "");
            Intrinsics.checkNotNullParameter(analyticsItemId, "");
            MenuItemResponse menuItemResponse = new MenuItemResponse(action, icon, description, analyticsItemId);
            int i2 = IsEnabledMessage + 95;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return menuItemResponse;
            }
            throw null;
        }

        public final String component4() {
            int i = 2 % 2;
            int i2 = FlutterError + 41;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.analyticsItemId;
            }
            throw null;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 5;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.description;
            int i5 = i3 + 115;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component2() {
            String str;
            int i = 2 % 2;
            int i2 = FlutterError + 15;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                str = this.icon;
                int i4 = 35 / 0;
            } else {
                str = this.icon;
            }
            int i5 = i3 + 5;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final MenuItemActionResponse component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 123;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            MenuItemActionResponse menuItemActionResponse = this.action;
            if (i3 != 0) {
                int i4 = 89 / 0;
            }
            return menuItemActionResponse;
        }

        public static /* synthetic */ MenuItemResponse copy$default(MenuItemResponse menuItemResponse, MenuItemActionResponse menuItemActionResponse, String str, String str2, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 57;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
                menuItemActionResponse = menuItemResponse.action;
            }
            if ((i & 2) != 0) {
                str = menuItemResponse.icon;
            }
            if ((i & 4) != 0) {
                str2 = menuItemResponse.description;
                int i5 = i4 + 97;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 2 / 3;
                }
            }
            if ((i & 8) != 0) {
                int i7 = i4 + 83;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                str3 = menuItemResponse.analyticsItemId;
            }
            return menuItemResponse.copy(menuItemActionResponse, str, str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$MenuItemActionResponse;", "", "", "type", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanHomeResponse$MenuItemActionResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class MenuItemActionResponse {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;
        private final String type;
        private final String value;

        public MenuItemActionResponse(@Json(name = "type") String str, @Json(name = "value") String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.type = str;
            this.value = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.type;
            String str2 = this.value;
            StringBuilder sb = new StringBuilder("MenuItemActionResponse(type=");
            sb.append(str);
            sb.append(", value=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 35;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 77;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.type.hashCode();
            return i3 != 0 ? (iHashCode >> 60) - this.value.hashCode() : (iHashCode * 31) + this.value.hashCode();
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 31;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.value;
            if (i3 != 0) {
                int i4 = 54 / 0;
            }
            return str;
        }

        public final String getType() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 123;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.type;
            int i4 = i2 + 73;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
        
            if ((r6 instanceof br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.MenuItemActionResponse) != false) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
        
            r2 = r2 + 29;
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.MenuItemActionResponse.IsEnabledMessageCompanion = r2 % 128;
            r2 = r2 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
        
            r6 = (br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.MenuItemActionResponse) r6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.type, r6.type) != false) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.value, r6.value) != false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            return true;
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
                int r1 = br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.MenuItemActionResponse.IsEnabledMessageCompanion
                int r1 = r1 + 3
                int r2 = r1 % 128
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.MenuItemActionResponse.ColorUtilsCompanion = r2
                int r1 = r1 % r0
                r3 = 1
                r4 = 0
                if (r1 != 0) goto L16
                r1 = 51
                int r1 = r1 / r4
                if (r5 != r6) goto L19
                goto L18
            L16:
                if (r5 != r6) goto L19
            L18:
                return r3
            L19:
                boolean r1 = r6 instanceof br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.MenuItemActionResponse
                if (r1 != 0) goto L25
                int r2 = r2 + 29
                int r6 = r2 % 128
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.MenuItemActionResponse.IsEnabledMessageCompanion = r6
                int r2 = r2 % r0
                return r4
            L25:
                br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$MenuItemActionResponse r6 = (br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.MenuItemActionResponse) r6
                java.lang.String r0 = r5.type
                java.lang.String r1 = r6.type
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                if (r0 != 0) goto L32
                return r4
            L32:
                java.lang.String r0 = r5.value
                java.lang.String r6 = r6.value
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
                if (r6 != 0) goto L3d
                return r4
            L3d:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.MenuItemActionResponse.equals(java.lang.Object):boolean");
        }

        public final MenuItemActionResponse copy(@Json(name = "type") String type, @Json(name = "value") String value) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(type, "");
            Intrinsics.checkNotNullParameter(value, "");
            MenuItemActionResponse menuItemActionResponse = new MenuItemActionResponse(type, value);
            int i2 = ColorUtilsCompanion + 49;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return menuItemActionResponse;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 63;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.value;
            int i5 = i3 + 3;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 75;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.type;
            int i5 = i2 + 125;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ MenuItemActionResponse copy$default(MenuItemActionResponse menuItemActionResponse, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessageCompanion + 33;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    str = menuItemActionResponse.type;
                    int i4 = 76 / 0;
                } else {
                    str = menuItemActionResponse.type;
                }
            }
            if ((i & 2) != 0) {
                int i5 = ColorUtilsCompanion + 91;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    str2 = menuItemActionResponse.value;
                    int i6 = 11 / 0;
                } else {
                    str2 = menuItemActionResponse.value;
                }
            }
            return menuItemActionResponse.copy(str, str2);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.navigationTitle;
        String str2 = this.helpCenter;
        ResumeResponse resumeResponse = this.resume;
        DisclaimerResponse disclaimerResponse = this.disclaimer;
        OptionsResponse optionsResponse = this.options;
        List<MenuItemResponse> list = this.menu;
        StringBuilder sb = new StringBuilder("RotativeLoanHomeResponse(navigationTitle=");
        sb.append(str);
        sb.append(", helpCenter=");
        sb.append(str2);
        sb.append(", resume=");
        sb.append(resumeResponse);
        sb.append(", disclaimer=");
        sb.append(disclaimerResponse);
        sb.append(", options=");
        sb.append(optionsResponse);
        sb.append(", menu=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0040 A[PHI: r1 r3 r4 r5 r6
      0x0040: PHI (r1v18 int) = (r1v5 int), (r1v20 int) binds: [B:8:0x003c, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r3v9 int) = (r3v1 int), (r3v11 int) binds: [B:8:0x003c, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r4v5 int) = (r4v1 int), (r4v7 int) binds: [B:8:0x003c, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r5v3 br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$DisclaimerResponse) = 
      (r5v0 br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$DisclaimerResponse)
      (r5v5 br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$DisclaimerResponse)
     binds: [B:8:0x003c, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r6v8 int) = (r6v0 int), (r6v9 int) binds: [B:8:0x003c, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003e A[PHI: r1 r3 r4 r6
      0x003e: PHI (r1v6 int) = (r1v5 int), (r1v20 int) binds: [B:8:0x003c, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r3v2 int) = (r3v1 int), (r3v11 int) binds: [B:8:0x003c, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r4v2 int) = (r4v1 int), (r4v7 int) binds: [B:8:0x003c, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r6v1 int) = (r6v0 int), (r6v9 int) binds: [B:8:0x003c, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.ColorUtilsCompanion
            int r1 = r1 + 125
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L27
            java.lang.String r1 = r9.navigationTitle
            int r1 = r1.hashCode()
            java.lang.String r3 = r9.helpCenter
            int r3 = r3.hashCode()
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$ResumeResponse r4 = r9.resume
            int r4 = r4.hashCode()
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$DisclaimerResponse r5 = r9.disclaimer
            r6 = 1
            if (r5 != 0) goto L40
            goto L3e
        L27:
            java.lang.String r1 = r9.navigationTitle
            int r1 = r1.hashCode()
            java.lang.String r3 = r9.helpCenter
            int r3 = r3.hashCode()
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$ResumeResponse r4 = r9.resume
            int r4 = r4.hashCode()
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$DisclaimerResponse r5 = r9.disclaimer
            r6 = r2
            if (r5 != 0) goto L40
        L3e:
            r5 = r2
            goto L44
        L40:
            int r5 = r5.hashCode()
        L44:
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$OptionsResponse r7 = r9.options
            if (r7 == 0) goto L5d
            int r6 = br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.IsEnabledMessage
            int r6 = r6 + 49
            int r8 = r6 % 128
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.ColorUtilsCompanion = r8
            int r6 = r6 % r0
            if (r6 != 0) goto L58
            int r6 = r7.hashCode()
            goto L5d
        L58:
            r7.hashCode()
            r0 = 0
            throw r0
        L5d:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r5
            int r1 = r1 * 31
            int r1 = r1 + r6
            int r1 = r1 * 31
            java.util.List<br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$MenuItemResponse> r3 = r9.menu
            int r3 = r3.hashCode()
            int r1 = r1 + r3
            int r3 = br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.IsEnabledMessage
            int r3 = r3 + 55
            int r4 = r3 % 128
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.ColorUtilsCompanion = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L80
            r0 = 12
            int r0 = r0 / r2
        L80:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.hashCode():int");
    }

    public final ResumeResponse getResume() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.resume;
        }
        throw null;
    }

    public final OptionsResponse getOptions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        OptionsResponse optionsResponse = this.options;
        int i5 = i2 + 11;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 97 / 0;
        }
        return optionsResponse;
    }

    public final String getNavigationTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.navigationTitle;
        int i5 = i2 + 3;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<MenuItemResponse> getMenu() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.menu;
        }
        throw null;
    }

    public final String getHelpCenter() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.helpCenter;
        int i4 = i2 + 45;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final DisclaimerResponse getDisclaimer() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DisclaimerResponse disclaimerResponse = this.disclaimer;
        if (i3 != 0) {
            int i4 = 7 / 0;
        }
        return disclaimerResponse;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        if ((r6 instanceof br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        r2 = r2 + 113;
        br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.IsEnabledMessage = r2 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        if ((r2 % 2) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = 98 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
    
        r6 = (br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.navigationTitle, r6.navigationTitle) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.helpCenter, r6.helpCenter) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0040, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.resume, r6.resume) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004b, code lost:
    
        r6 = br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.IsEnabledMessage + 15;
        br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.ColorUtilsCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.disclaimer, r6.disclaimer)) == true) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0068, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.options, r6.options) != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006a, code lost:
    
        r6 = br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.ColorUtilsCompanion + 59;
        br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0073, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.menu, r6.menu) != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0080, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        return true;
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
            int r1 = br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.IsEnabledMessage
            int r1 = r1 + 3
            int r2 = r1 % 128
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L15
            r1 = 7
            int r1 = r1 / r4
            if (r5 != r6) goto L18
            goto L17
        L15:
            if (r5 != r6) goto L18
        L17:
            return r3
        L18:
            boolean r1 = r6 instanceof br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse
            if (r1 != 0) goto L29
            int r2 = r2 + 113
            int r6 = r2 % 128
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.IsEnabledMessage = r6
            int r2 = r2 % r0
            if (r2 != 0) goto L28
            r6 = 98
            int r6 = r6 / r4
        L28:
            return r4
        L29:
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse r6 = (br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse) r6
            java.lang.String r1 = r5.navigationTitle
            java.lang.String r2 = r6.navigationTitle
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L36
            return r4
        L36:
            java.lang.String r1 = r5.helpCenter
            java.lang.String r2 = r6.helpCenter
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L41
            return r4
        L41:
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$ResumeResponse r1 = r5.resume
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$ResumeResponse r2 = r6.resume
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L55
            int r6 = br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.IsEnabledMessage
            int r6 = r6 + 15
            int r1 = r6 % 128
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            return r4
        L55:
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$DisclaimerResponse r1 = r5.disclaimer
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$DisclaimerResponse r2 = r6.disclaimer
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            r1 = r1 ^ r3
            if (r1 == r3) goto L80
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$OptionsResponse r1 = r5.options
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$OptionsResponse r2 = r6.options
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L74
            int r6 = br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.ColorUtilsCompanion
            int r6 = r6 + 59
            int r1 = r6 % 128
            br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.IsEnabledMessage = r1
            int r6 = r6 % r0
            return r4
        L74:
            java.util.List<br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$MenuItemResponse> r0 = r5.menu
            java.util.List<br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse$MenuItemResponse> r6 = r6.menu
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L7f
            return r4
        L7f:
            return r3
        L80:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanHomeResponse.equals(java.lang.Object):boolean");
    }

    public final RotativeLoanHomeResponse copy(@Json(name = "navigationTitle") String navigationTitle, @Json(name = "helpCenter") String helpCenter, @Json(name = "resume") ResumeResponse resume, @Json(name = "disclaimer") DisclaimerResponse disclaimer, @Json(name = "options") OptionsResponse options, @Json(name = "menu") List<MenuItemResponse> menu) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(navigationTitle, "");
        Intrinsics.checkNotNullParameter(helpCenter, "");
        Intrinsics.checkNotNullParameter(resume, "");
        Intrinsics.checkNotNullParameter(menu, "");
        RotativeLoanHomeResponse rotativeLoanHomeResponse = new RotativeLoanHomeResponse(navigationTitle, helpCenter, resume, disclaimer, options, menu);
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 23 / 0;
        }
        return rotativeLoanHomeResponse;
    }

    public final List<MenuItemResponse> component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<MenuItemResponse> list = this.menu;
        int i4 = i2 + 67;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final OptionsResponse component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        OptionsResponse optionsResponse = this.options;
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 39 / 0;
        }
        return optionsResponse;
    }

    public final DisclaimerResponse component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        DisclaimerResponse disclaimerResponse = this.disclaimer;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return disclaimerResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ResumeResponse component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 111;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ResumeResponse resumeResponse = this.resume;
        int i5 = i2 + 15;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return resumeResponse;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.helpCenter;
            int i4 = 13 / 0;
        } else {
            str = this.helpCenter;
        }
        int i5 = i3 + 37;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.navigationTitle;
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RotativeLoanHomeResponse copy$default(RotativeLoanHomeResponse rotativeLoanHomeResponse, String str, String str2, ResumeResponse resumeResponse, DisclaimerResponse disclaimerResponse, OptionsResponse optionsResponse, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = rotativeLoanHomeResponse.navigationTitle;
        }
        String str3 = str;
        if ((i & 2) != 0) {
            str2 = rotativeLoanHomeResponse.helpCenter;
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            resumeResponse = rotativeLoanHomeResponse.resume;
        }
        ResumeResponse resumeResponse2 = resumeResponse;
        if ((i & 8) != 0) {
            disclaimerResponse = rotativeLoanHomeResponse.disclaimer;
        }
        DisclaimerResponse disclaimerResponse2 = disclaimerResponse;
        if ((i & 16) != 0) {
            int i3 = ColorUtilsCompanion + 87;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                OptionsResponse optionsResponse2 = rotativeLoanHomeResponse.options;
                throw null;
            }
            optionsResponse = rotativeLoanHomeResponse.options;
        }
        OptionsResponse optionsResponse3 = optionsResponse;
        if ((i & 32) != 0) {
            list = rotativeLoanHomeResponse.menu;
        }
        RotativeLoanHomeResponse rotativeLoanHomeResponseCopy = rotativeLoanHomeResponse.copy(str3, str4, resumeResponse2, disclaimerResponse2, optionsResponse3, list);
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanHomeResponseCopy;
    }
}
