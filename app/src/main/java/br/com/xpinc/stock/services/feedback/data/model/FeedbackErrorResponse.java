package br.com.xpinc.stock.services.feedback.data.model;

import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import br.com.xpinc.stock.services.feedback.domain.model.FeedbackType;
import br.com.xpinc.stock.services.feedback.domain.model.Link;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JD\u0010\u0017\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b#\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b$\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b%\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/services/feedback/data/model/FeedbackErrorResponse;", "", "", "code", "environment", "title", "message", "Lbr/com/xpinc/stock/services/feedback/data/model/LinkResponse;", DynamicLink.Builder.KEY_LINK, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/services/feedback/data/model/LinkResponse;)V", "Lbr/com/xpinc/stock/services/feedback/domain/model/FeedbackType;", "type", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "toDomain", "(Lbr/com/xpinc/stock/services/feedback/domain/model/FeedbackType;)Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lbr/com/xpinc/stock/services/feedback/data/model/LinkResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/services/feedback/data/model/LinkResponse;)Lbr/com/xpinc/stock/services/feedback/data/model/FeedbackErrorResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCode", "getEnvironment", "getTitle", "getMessage", "Lbr/com/xpinc/stock/services/feedback/data/model/LinkResponse;", "getLink"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FeedbackErrorResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String code;
    private final String environment;
    private final LinkResponse link;
    private final String message;
    private final String title;

    public FeedbackErrorResponse(@Json(name = "code") String str, @Json(name = "environment") String str2, @Json(name = "title") String str3, @Json(name = "message") String str4, @Json(name = DynamicLink.Builder.KEY_LINK) LinkResponse linkResponse) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.code = str;
        this.environment = str2;
        this.title = str3;
        this.message = str4;
        this.link = linkResponse;
    }

    public final Feedback toDomain(FeedbackType type) {
        Link domain;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        String str = this.title;
        String str2 = this.message;
        LinkResponse linkResponse = this.link;
        if (linkResponse != null) {
            int i4 = ColorUtilsCompanion + 59;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            domain = linkResponse.toDomain();
        } else {
            domain = null;
        }
        Feedback feedback = new Feedback(type, str, str2, null, null, domain);
        int i6 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return feedback;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.code;
        String str2 = this.environment;
        String str3 = this.title;
        String str4 = this.message;
        LinkResponse linkResponse = this.link;
        StringBuilder sb = new StringBuilder("FeedbackErrorResponse(code=");
        sb.append(str);
        sb.append(", environment=");
        sb.append(str2);
        sb.append(", title=");
        sb.append(str3);
        sb.append(", message=");
        sb.append(str4);
        sb.append(", link=");
        sb.append(linkResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.code.hashCode();
        int iHashCode3 = this.environment.hashCode();
        int iHashCode4 = this.title.hashCode();
        int iHashCode5 = this.message.hashCode();
        LinkResponse linkResponse = this.link;
        if (linkResponse == null) {
            int i4 = ColorUtilsCompanion + 105;
            int i5 = i4 % 128;
            IsEnabledMessage = i5;
            iHashCode = i4 % 2 == 0 ? 1 : 0;
            int i6 = i5 + 113;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            iHashCode = linkResponse.hashCode();
        }
        return (((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 87;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 79;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.message;
        int i4 = i2 + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final LinkResponse getLink() {
        LinkResponse linkResponse;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            linkResponse = this.link;
            int i4 = 18 / 0;
        } else {
            linkResponse = this.link;
        }
        int i5 = i3 + 107;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return linkResponse;
        }
        throw null;
    }

    public final String getEnvironment() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.environment;
        int i5 = i3 + 65;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.code;
        if (i3 != 0) {
            int i4 = 14 / 0;
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r6 = (br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.code, r6.code) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.environment, r6.environment)) == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        r6 = br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse.ColorUtilsCompanion + 9;
        br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        r6 = br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse.ColorUtilsCompanion + 111;
        br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse.IsEnabledMessage = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        if ((r6 % 2) != 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.message, r6.message) != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0062, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.link, r6.link) != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:?, code lost:
    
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
            int r1 = br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse.ColorUtilsCompanion
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L16
            r1 = 53
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse r6 = (br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse) r6
            java.lang.String r1 = r5.code
            java.lang.String r4 = r6.code
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L2b
            return r3
        L2b:
            java.lang.String r1 = r5.environment
            java.lang.String r4 = r6.environment
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            r1 = r1 ^ r2
            if (r1 == 0) goto L40
            int r6 = br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse.ColorUtilsCompanion
            int r6 = r6 + 9
            int r1 = r6 % 128
            br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse.IsEnabledMessage = r1
            int r6 = r6 % r0
            return r3
        L40:
            java.lang.String r1 = r5.title
            java.lang.String r4 = r6.title
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L58
            int r6 = br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse.ColorUtilsCompanion
            int r6 = r6 + 111
            int r1 = r6 % 128
            br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse.IsEnabledMessage = r1
            int r6 = r6 % r0
            if (r6 != 0) goto L56
            goto L57
        L56:
            r2 = r3
        L57:
            return r2
        L58:
            java.lang.String r0 = r5.message
            java.lang.String r1 = r6.message
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L63
            return r3
        L63:
            br.com.xpinc.stock.services.feedback.data.model.LinkResponse r0 = r5.link
            br.com.xpinc.stock.services.feedback.data.model.LinkResponse r6 = r6.link
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L6e
            return r3
        L6e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse.equals(java.lang.Object):boolean");
    }

    public final FeedbackErrorResponse copy(@Json(name = "code") String code, @Json(name = "environment") String environment, @Json(name = "title") String title, @Json(name = "message") String message, @Json(name = DynamicLink.Builder.KEY_LINK) LinkResponse link) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(code, "");
        Intrinsics.checkNotNullParameter(environment, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(message, "");
        FeedbackErrorResponse feedbackErrorResponse = new FeedbackErrorResponse(code, environment, title, message, link);
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return feedbackErrorResponse;
        }
        throw null;
    }

    public final LinkResponse component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        LinkResponse linkResponse = this.link;
        int i4 = i2 + 111;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return linkResponse;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.message;
        if (i3 == 0) {
            int i4 = 18 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 29;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 17;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.environment;
        int i5 = i3 + 109;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.code;
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 32 / 0;
        }
        return str;
    }

    public static /* synthetic */ FeedbackErrorResponse copy$default(FeedbackErrorResponse feedbackErrorResponse, String str, String str2, String str3, String str4, LinkResponse linkResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 101;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 109;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                String str5 = feedbackErrorResponse.code;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = feedbackErrorResponse.code;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            int i7 = ColorUtilsCompanion + 13;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str2 = feedbackErrorResponse.environment;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = feedbackErrorResponse.title;
            int i9 = IsEnabledMessage + 57;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = feedbackErrorResponse.message;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            linkResponse = feedbackErrorResponse.link;
        }
        return feedbackErrorResponse.copy(str6, str7, str8, str9, linkResponse);
    }
}
