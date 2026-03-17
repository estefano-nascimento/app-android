package br.com.xpinc.global.customeradditionalquestions.features.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;", "", "", "theme", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Text;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTheme", "getText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Text {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final String text;
    private final String theme;

    public Text(String str, String str2) {
        this.theme = str;
        this.text = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.theme;
        String str2 = this.text;
        StringBuilder sb = new StringBuilder("Text(theme=");
        sb.append(str);
        sb.append(", text=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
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
        String str = this.theme;
        if (str == null) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 71;
            ColorUtilsCompanion = i3 % 128;
            iHashCode = i3 % 2 == 0 ? 1 : 0;
            int i4 = i2 + 57;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.text;
        return (iHashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final String getTheme() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.theme;
        int i4 = i3 + 29;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 35 / 0;
        }
        return str;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 57 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 39;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof Text)) {
            return false;
        }
        Text text = (Text) other;
        if (!Intrinsics.areEqual(this.theme, text.theme)) {
            int i4 = ColorUtilsCompanion + 45;
            IsEnabledMessageCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.text, text.text)) {
            int i5 = IsEnabledMessageCompanion + 81;
            ColorUtilsCompanion = i5 % 128;
            return i5 % 2 == 0;
        }
        int i6 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    public final Text copy(String theme, String text) {
        int i = 2 % 2;
        Text text2 = new Text(theme, text);
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return text2;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.text;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.theme;
        int i5 = i2 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ Text copy$default(Text text, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            str = text.theme;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 17;
            int i6 = i5 % 128;
            ColorUtilsCompanion = i6;
            int i7 = i5 % 2;
            String str3 = text.text;
            int i8 = i6 + 93;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            str2 = str3;
        }
        return text.copy(str, str2);
    }
}
