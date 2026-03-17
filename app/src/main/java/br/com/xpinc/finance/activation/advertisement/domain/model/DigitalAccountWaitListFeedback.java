package br.com.xpinc.finance.activation.advertisement.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountWaitListFeedback;", "", "", "title", "illustration", "description", "button", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountWaitListFeedback;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getIllustration", "getDescription", "getButton"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigitalAccountWaitListFeedback {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String button;
    private final String description;
    private final String illustration;
    private final String title;

    public DigitalAccountWaitListFeedback(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.title = str;
        this.illustration = str2;
        this.description = str3;
        this.button = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.illustration;
        String str3 = this.description;
        String str4 = this.button;
        StringBuilder sb = new StringBuilder("DigitalAccountWaitListFeedback(title=");
        sb.append(str);
        sb.append(", illustration=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", button=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 45;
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
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.title.hashCode() * 31) + this.illustration.hashCode()) * 31) + this.description.hashCode()) * 31) + this.button.hashCode();
        int i4 = FlutterError + 109;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIllustration() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.illustration;
        int i5 = i3 + 53;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 43;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getButton() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 57;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.button;
        int i5 = i2 + 83;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DigitalAccountWaitListFeedback)) {
            int i5 = i3 + 81;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        DigitalAccountWaitListFeedback digitalAccountWaitListFeedback = (DigitalAccountWaitListFeedback) other;
        if (Intrinsics.areEqual(this.title, digitalAccountWaitListFeedback.title)) {
            if (!Intrinsics.areEqual(this.illustration, digitalAccountWaitListFeedback.illustration)) {
                return false;
            }
            if (Intrinsics.areEqual(this.description, digitalAccountWaitListFeedback.description)) {
                return Intrinsics.areEqual(this.button, digitalAccountWaitListFeedback.button);
            }
            int i7 = FlutterError + 29;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        int i9 = FlutterError + 61;
        int i10 = i9 % 128;
        ColorUtils = i10;
        int i11 = i9 % 2;
        int i12 = i10 + 109;
        FlutterError = i12 % 128;
        if (i12 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final DigitalAccountWaitListFeedback copy(String title, String illustration, String description, String button) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(illustration, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(button, "");
        DigitalAccountWaitListFeedback digitalAccountWaitListFeedback = new DigitalAccountWaitListFeedback(title, illustration, description, button);
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountWaitListFeedback;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.button;
        if (i3 == 0) {
            int i4 = 59 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 73;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.illustration;
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 97 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ DigitalAccountWaitListFeedback copy$default(DigitalAccountWaitListFeedback digitalAccountWaitListFeedback, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 53;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = digitalAccountWaitListFeedback.title;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 43;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            str2 = digitalAccountWaitListFeedback.illustration;
        }
        if ((i & 4) != 0) {
            str3 = digitalAccountWaitListFeedback.description;
        }
        if ((i & 8) != 0) {
            int i8 = FlutterError + 23;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                String str5 = digitalAccountWaitListFeedback.button;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str4 = digitalAccountWaitListFeedback.button;
        }
        return digitalAccountWaitListFeedback.copy(str, str2, str3, str4);
    }
}
