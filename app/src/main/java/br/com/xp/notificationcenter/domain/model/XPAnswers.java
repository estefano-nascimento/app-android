package br.com.xp.notificationcenter.domain.model;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ0\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0019\u0010\n"}, d2 = {"Lbr/com/xp/notificationcenter/domain/model/XPAnswers;", "", "", "Lbr/com/xp/notificationcenter/domain/model/XPAnswersItem;", "answers", "", "signatureKeys", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lbr/com/xp/notificationcenter/domain/model/XPAnswers;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getAnswers", "getSignatureKeys"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPAnswers {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final List<XPAnswersItem> answers;
    private final List<String> signatureKeys;

    public XPAnswers(List<XPAnswersItem> list, @Json(name = "SignatureKeys") List<String> list2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.answers = list;
        this.signatureKeys = list2;
    }

    public final String toString() {
        int i = 2 % 2;
        List<XPAnswersItem> list = this.answers;
        List<String> list2 = this.signatureKeys;
        StringBuilder sb = new StringBuilder("XPAnswers(answers=");
        sb.append(list);
        sb.append(", signatureKeys=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 92 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.answers.hashCode();
        return i3 != 0 ? (iHashCode >> 71) >>> this.signatureKeys.hashCode() : (iHashCode * 31) + this.signatureKeys.hashCode();
    }

    public final List<String> getSignatureKeys() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.signatureKeys;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<XPAnswersItem> getAnswers() {
        List<XPAnswersItem> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            list = this.answers;
            int i4 = 23 / 0;
        } else {
            list = this.answers;
        }
        int i5 = i3 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 82 / 0;
        }
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 17;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof XPAnswers)) {
            return false;
        }
        XPAnswers xPAnswers = (XPAnswers) other;
        if (!Intrinsics.areEqual(this.answers, xPAnswers.answers)) {
            int i7 = IsEnabledMessageCompanion + 95;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.signatureKeys, xPAnswers.signatureKeys)) {
            return true;
        }
        int i9 = IsEnabledMessageCompanion + 41;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final XPAnswers copy(List<XPAnswersItem> answers, @Json(name = "SignatureKeys") List<String> signatureKeys) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(answers, "");
        Intrinsics.checkNotNullParameter(signatureKeys, "");
        XPAnswers xPAnswers = new XPAnswers(answers, signatureKeys);
        int i2 = IsEnabledMessageCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return xPAnswers;
    }

    public final List<String> component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<String> list = this.signatureKeys;
        int i5 = i3 + 83;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<XPAnswersItem> component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.answers;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XPAnswers copy$default(XPAnswers xPAnswers, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 9;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            list = xPAnswers.answers;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion + 79;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                list2 = xPAnswers.signatureKeys;
                int i6 = 91 / 0;
            } else {
                list2 = xPAnswers.signatureKeys;
            }
        }
        return xPAnswers.copy(list, list2);
    }
}
