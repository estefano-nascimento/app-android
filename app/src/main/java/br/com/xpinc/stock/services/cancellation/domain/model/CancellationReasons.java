package br.com.xpinc.stock.services.cancellation.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JN\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b%\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b&\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b*\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReasons;", "", "", "hasOtp", "", "toolbarTitle", "title", "description", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationForm;", "form", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationFooter;", "footer", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationForm;Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationFooter;)V", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationForm;", "component6", "()Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationFooter;", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationForm;Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationFooter;)Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReasons;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/Boolean;", "getHasOtp", "Ljava/lang/String;", "getToolbarTitle", "getTitle", "getDescription", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationForm;", "getForm", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationFooter;", "getFooter"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CancellationReasons {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final String description;
    private final CancellationFooter footer;
    private final CancellationForm form;
    private final Boolean hasOtp;
    private final String title;
    private final String toolbarTitle;

    public CancellationReasons(Boolean bool, String str, String str2, String str3, CancellationForm cancellationForm, CancellationFooter cancellationFooter) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(cancellationForm, "");
        Intrinsics.checkNotNullParameter(cancellationFooter, "");
        this.hasOtp = bool;
        this.toolbarTitle = str;
        this.title = str2;
        this.description = str3;
        this.form = cancellationForm;
        this.footer = cancellationFooter;
    }

    public final String toString() {
        int i = 2 % 2;
        Boolean bool = this.hasOtp;
        String str = this.toolbarTitle;
        String str2 = this.title;
        String str3 = this.description;
        CancellationForm cancellationForm = this.form;
        CancellationFooter cancellationFooter = this.footer;
        StringBuilder sb = new StringBuilder("CancellationReasons(hasOtp=");
        sb.append(bool);
        sb.append(", toolbarTitle=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", form=");
        sb.append(cancellationForm);
        sb.append(", footer=");
        sb.append(cancellationFooter);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        Boolean bool = this.hasOtp;
        if (bool == null) {
            int i2 = ColorUtils + 47;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 17;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = bool.hashCode();
        }
        return (((((((((iHashCode * 31) + this.toolbarTitle.hashCode()) * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.form.hashCode()) * 31) + this.footer.hashCode();
    }

    public final String getToolbarTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.toolbarTitle;
        int i5 = i3 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Boolean getHasOtp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Boolean bool = this.hasOtp;
        int i4 = i2 + 81;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public final CancellationForm getForm() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        CancellationForm cancellationForm = this.form;
        int i5 = i2 + 85;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 28 / 0;
        }
        return cancellationForm;
    }

    public final CancellationFooter getFooter() {
        CancellationFooter cancellationFooter;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            cancellationFooter = this.footer;
            int i4 = 34 / 0;
        } else {
            cancellationFooter = this.footer;
        }
        int i5 = i2 + 83;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return cancellationFooter;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 79;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i2 + 27;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CancellationReasons)) {
            int i2 = ColorUtils + 49;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        CancellationReasons cancellationReasons = (CancellationReasons) other;
        if (!Intrinsics.areEqual(this.hasOtp, cancellationReasons.hasOtp)) {
            int i4 = ColorUtils + 65;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.toolbarTitle, cancellationReasons.toolbarTitle) || !Intrinsics.areEqual(this.title, cancellationReasons.title) || !Intrinsics.areEqual(this.description, cancellationReasons.description)) {
            return false;
        }
        if (Intrinsics.areEqual(this.form, cancellationReasons.form)) {
            return Intrinsics.areEqual(this.footer, cancellationReasons.footer);
        }
        int i6 = ColorUtils;
        int i7 = i6 + 121;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        int i9 = i6 + 113;
        IsEnabledMessageCompanion = i9 % 128;
        if (i9 % 2 != 0) {
            int i10 = 11 / 0;
        }
        return false;
    }

    public final CancellationReasons copy(Boolean hasOtp, String toolbarTitle, String title, String description, CancellationForm form, CancellationFooter footer) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(toolbarTitle, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(form, "");
        Intrinsics.checkNotNullParameter(footer, "");
        CancellationReasons cancellationReasons = new CancellationReasons(hasOtp, toolbarTitle, title, description, form, footer);
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return cancellationReasons;
    }

    public final CancellationFooter component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CancellationFooter cancellationFooter = this.footer;
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        return cancellationFooter;
    }

    public final CancellationForm component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        CancellationForm cancellationForm = this.form;
        int i5 = i3 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 85 / 0;
        }
        return cancellationForm;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 31;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.toolbarTitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.hasOtp;
        int i5 = i2 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public static /* synthetic */ CancellationReasons copy$default(CancellationReasons cancellationReasons, Boolean bool, String str, String str2, String str3, CancellationForm cancellationForm, CancellationFooter cancellationFooter, int i, Object obj) {
        String str4;
        String str5;
        CancellationForm cancellationForm2;
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        Boolean bool2 = (i & 1) != 0 ? cancellationReasons.hasOtp : bool;
        if ((i & 2) != 0) {
            str4 = cancellationReasons.toolbarTitle;
            int i6 = i3 + 95;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            str4 = str;
        }
        String str6 = (i & 4) != 0 ? cancellationReasons.title : str2;
        if ((i & 8) != 0) {
            int i8 = i3 + 77;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                String str7 = cancellationReasons.description;
                throw null;
            }
            str5 = cancellationReasons.description;
        } else {
            str5 = str3;
        }
        if ((i & 16) != 0) {
            cancellationForm2 = cancellationReasons.form;
            int i9 = IsEnabledMessageCompanion + 1;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
        } else {
            cancellationForm2 = cancellationForm;
        }
        return cancellationReasons.copy(bool2, str4, str6, str5, cancellationForm2, (i & 32) != 0 ? cancellationReasons.footer : cancellationFooter);
    }
}
