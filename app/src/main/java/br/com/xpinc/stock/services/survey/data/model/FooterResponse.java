package br.com.xpinc.stock.services.survey.data.model;

import br.com.xpinc.stock.services.survey.domain.model.Footer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ0\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/services/survey/data/model/FooterResponse;", "", "", "buttonNextQuestion", "buttonSend", "checkbox", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xpinc/stock/services/survey/domain/model/Footer;", "toDomain", "()Lbr/com/xpinc/stock/services/survey/domain/model/Footer;", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/services/survey/data/model/FooterResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getButtonNextQuestion", "getButtonSend", "getCheckbox"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FooterResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String buttonNextQuestion;
    private final String buttonSend;
    private final String checkbox;

    public FooterResponse(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.buttonNextQuestion = str;
        this.buttonSend = str2;
        this.checkbox = str3;
    }

    public final Footer toDomain() {
        int i = 2 % 2;
        Footer footer = new Footer(this.buttonNextQuestion, this.buttonSend, this.checkbox);
        int i2 = IsEnabledMessage + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return footer;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.buttonNextQuestion;
        String str2 = this.buttonSend;
        String str3 = this.checkbox;
        StringBuilder sb = new StringBuilder("FooterResponse(buttonNextQuestion=");
        sb.append(str);
        sb.append(", buttonSend=");
        sb.append(str2);
        sb.append(", checkbox=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.buttonNextQuestion.hashCode();
        int iHashCode3 = this.buttonSend.hashCode();
        String str = this.checkbox;
        if (str == null) {
            int i4 = IsEnabledMessage + 27;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 % 2;
            }
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int i6 = (((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode;
        int i7 = IsEnabledMessage + 57;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return i6;
    }

    public final String getCheckbox() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.checkbox;
        int i5 = i3 + 45;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 96 / 0;
        }
        return str;
    }

    public final String getButtonSend() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.buttonSend;
        }
        throw null;
    }

    public final String getButtonNextQuestion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.buttonNextQuestion;
        int i5 = i3 + 121;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 21;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof FooterResponse)) {
            return false;
        }
        FooterResponse footerResponse = (FooterResponse) other;
        if ((!Intrinsics.areEqual(this.buttonNextQuestion, footerResponse.buttonNextQuestion)) || !Intrinsics.areEqual(this.buttonSend, footerResponse.buttonSend) || !Intrinsics.areEqual(this.checkbox, footerResponse.checkbox)) {
            return false;
        }
        int i4 = IsEnabledMessage + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FooterResponse copy(String buttonNextQuestion, String buttonSend, String checkbox) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(buttonNextQuestion, "");
        Intrinsics.checkNotNullParameter(buttonSend, "");
        FooterResponse footerResponse = new FooterResponse(buttonNextQuestion, buttonSend, checkbox);
        int i2 = IsEnabledMessage + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return footerResponse;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.checkbox;
        int i5 = i2 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.buttonSend;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.buttonNextQuestion;
        if (i3 == 0) {
            int i4 = 44 / 0;
        }
        return str;
    }

    public static /* synthetic */ FooterResponse copy$default(FooterResponse footerResponse, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = footerResponse.buttonNextQuestion;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 53;
            int i7 = i6 % 128;
            IsEnabledMessage = i7;
            if (i6 % 2 != 0) {
                String str4 = footerResponse.buttonSend;
                throw null;
            }
            String str5 = footerResponse.buttonSend;
            int i8 = i7 + 29;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            str2 = str5;
        }
        if ((i & 4) != 0) {
            str3 = footerResponse.checkbox;
        }
        return footerResponse.copy(str, str2, str3);
    }
}
