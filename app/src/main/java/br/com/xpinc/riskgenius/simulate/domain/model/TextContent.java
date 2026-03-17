package br.com.xpinc.riskgenius.simulate.domain.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/domain/model/TextContent;", "", "", "icon", "title", "content", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/riskgenius/simulate/domain/model/TextContent;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "getTitle", "getContent"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TextContent {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String content;
    private final String icon;
    private final String title;

    @JsonCreator
    public TextContent(@JsonProperty("icon") String str, @JsonProperty("title") String str2, @JsonProperty("content") String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.icon = str;
        this.title = str2;
        this.content = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.icon;
        String str2 = this.title;
        String str3 = this.content;
        StringBuilder sb = new StringBuilder("TextContent(icon=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", content=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.content.hashCode();
        int i4 = FlutterError + 103;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 16 / 0;
        }
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getContent() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.content;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 27 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 87;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 109;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 61 / 0;
            }
            return true;
        }
        if (!(other instanceof TextContent)) {
            int i7 = FlutterError + 9;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        TextContent textContent = (TextContent) other;
        if (!Intrinsics.areEqual(this.icon, textContent.icon)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.title, textContent.title)) {
            int i9 = FlutterError + 51;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.content, textContent.content)) {
            return true;
        }
        int i11 = IsEnabledMessageCompanion + 61;
        FlutterError = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final TextContent copy(@JsonProperty("icon") String icon, @JsonProperty("title") String title, @JsonProperty("content") String content) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(icon, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(content, "");
        TextContent textContent = new TextContent(icon, title, content);
        int i2 = FlutterError + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return textContent;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.content;
        int i4 = i3 + 85;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.icon;
            int i4 = 14 / 0;
        } else {
            str = this.icon;
        }
        int i5 = i3 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ TextContent copy$default(TextContent textContent, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 103;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 103;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = textContent.icon;
        }
        if ((i & 2) != 0) {
            int i8 = IsEnabledMessageCompanion + 101;
            FlutterError = i8 % 128;
            if (i8 % 2 != 0) {
                String str4 = textContent.title;
                throw null;
            }
            str2 = textContent.title;
        }
        if ((i & 4) != 0) {
            int i9 = FlutterError;
            int i10 = i9 + 65;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                String str5 = textContent.content;
                throw null;
            }
            String str6 = textContent.content;
            int i11 = i9 + 27;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            str3 = str6;
        }
        TextContent textContentCopy = textContent.copy(str, str2, str3);
        int i13 = FlutterError + 59;
        IsEnabledMessageCompanion = i13 % 128;
        int i14 = i13 % 2;
        return textContentCopy;
    }
}
