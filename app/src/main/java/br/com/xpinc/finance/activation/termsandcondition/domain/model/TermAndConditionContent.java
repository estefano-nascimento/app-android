package br.com.xpinc.finance.activation.termsandcondition.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndConditionContent;", "", "", "content", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/TermAndConditionContent;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getContent"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TermAndConditionContent {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String content;

    public TermAndConditionContent(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.content = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.content;
        StringBuilder sb = new StringBuilder("TermAndConditionContent(content=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            iHashCode = this.content.hashCode();
            int i3 = 7 / 0;
        } else {
            iHashCode = this.content.hashCode();
        }
        int i4 = FlutterError + 3;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getContent() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.content;
        int i5 = i2 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (other instanceof TermAndConditionContent) {
            return Intrinsics.areEqual(this.content, ((TermAndConditionContent) other).content);
        }
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i2 + 117;
        FlutterError = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final TermAndConditionContent copy(String content) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(content, "");
        TermAndConditionContent termAndConditionContent = new TermAndConditionContent(content);
        int i2 = FlutterError + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return termAndConditionContent;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.content;
        }
        throw null;
    }

    public static /* synthetic */ TermAndConditionContent copy$default(TermAndConditionContent termAndConditionContent, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 105;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i & 1;
        if (i3 % 2 == 0 ? i4 != 0 : i4 != 0) {
            str = termAndConditionContent.content;
        }
        TermAndConditionContent termAndConditionContentCopy = termAndConditionContent.copy(str);
        int i5 = FlutterError + 73;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return termAndConditionContentCopy;
    }
}
