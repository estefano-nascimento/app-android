package br.com.xpinc.finance.appconfig.firestore.activation.datasource.digitalaccountwaitlist.model;

import com.google.firebase.firestore.PropertyName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\t\u001a\u0004\b\f\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\r\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\u000e\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firestore/activation/datasource/digitalaccountwaitlist/model/DigitalAccountWaitListFeedbackDTO;", "", "", "title", "illustration", "description", "button", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getIllustration", "getDescription", "getButton"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountWaitListFeedbackDTO {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    @PropertyName("button")
    private final String button;

    @PropertyName("description")
    private final String description;

    @PropertyName("illustration")
    private final String illustration;

    @PropertyName("title")
    private final String title;

    public DigitalAccountWaitListFeedbackDTO(String str, String str2, String str3, String str4) {
        this.title = str;
        this.illustration = str2;
        this.description = str3;
        this.button = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DigitalAccountWaitListFeedbackDTO(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        str = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 67;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str2 = null;
        }
        str3 = (i & 4) != 0 ? null : str3;
        if ((i & 8) != 0) {
            int i5 = ColorUtils + 51;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str4 = null;
        }
        this(str, str2, str3, str4);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 61 / 0;
        }
        return str;
    }

    public final String getIllustration() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.illustration;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 49;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.description;
            int i4 = 66 / 0;
        } else {
            str = this.description;
        }
        int i5 = i2 + 39;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getButton() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.button;
        int i5 = i3 + 11;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public DigitalAccountWaitListFeedbackDTO() {
        this(null, null, null, null, 15, null);
    }
}
