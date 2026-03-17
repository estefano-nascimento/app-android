package br.com.xpinc.finance.activation.service.model.cards;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/activation/service/model/cards/TermAndConditionContentResponse;", "", "", "title", "content", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/activation/service/model/cards/TermAndConditionContentResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getContent"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TermAndConditionContentResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String content;
    private final String title;

    public TermAndConditionContentResponse(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.content = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.content;
        StringBuilder sb = new StringBuilder("TermAndConditionContentResponse(title=");
        sb.append(str);
        sb.append(", content=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 63 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.title.hashCode() * 31) + this.content.hashCode();
        int i4 = IsEnabledMessage + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 82 / 0;
        }
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 87;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getContent() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.content;
            int i4 = 25 / 0;
        } else {
            str = this.content;
        }
        int i5 = i3 + 7;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 12 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 25;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (other instanceof TermAndConditionContentResponse) {
            TermAndConditionContentResponse termAndConditionContentResponse = (TermAndConditionContentResponse) other;
            return Intrinsics.areEqual(this.title, termAndConditionContentResponse.title) && Intrinsics.areEqual(this.content, termAndConditionContentResponse.content);
        }
        int i7 = i2 + 79;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final TermAndConditionContentResponse copy(String title, String content) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(content, "");
        TermAndConditionContentResponse termAndConditionContentResponse = new TermAndConditionContentResponse(title, content);
        int i2 = IsEnabledMessage + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return termAndConditionContentResponse;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.content;
        int i5 = i3 + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 11 / 0;
        }
        return str;
    }

    public static /* synthetic */ TermAndConditionContentResponse copy$default(TermAndConditionContentResponse termAndConditionContentResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 99;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = termAndConditionContentResponse.title;
            int i6 = i4 + 121;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            int i8 = IsEnabledMessage + 91;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                str2 = termAndConditionContentResponse.content;
                int i9 = 60 / 0;
            } else {
                str2 = termAndConditionContentResponse.content;
            }
        }
        return termAndConditionContentResponse.copy(str, str2);
    }
}
