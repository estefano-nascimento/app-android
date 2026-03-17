package br.com.xpinc.credit.component.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.flutter.plugin.editing.SpellCheckPlugin;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJd\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b*\u0010$J\u0010\u0010+\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b+\u0010\u0013J\u001d\u00100\u001a\u00020/2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\"¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b4\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b5\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b7\u0010\u0017R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00108\u001a\u0004\b9\u0010\u0019R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010:\u001a\u0004\b;\u0010\u001bR\u001a\u0010\r\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010<\u001a\u0004\b=\u0010\u001dR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010>\u001a\u0004\b?\u0010\u001f"}, d2 = {"Lbr/com/xpinc/credit/component/data/model/CollateralizedCreditLandingPage;", "Landroid/os/Parcelable;", "", "title", "subtitle", "info", "Lbr/com/xpinc/credit/component/data/model/CallToAction;", "callToAction", "Lbr/com/xpinc/credit/component/data/model/Suggestions;", SpellCheckPlugin.SUGGESTIONS_KEY, "Lbr/com/xpinc/credit/component/data/model/HowItWorks;", "howItWorks", "Lbr/com/xpinc/credit/component/data/model/Rules;", "rules", "Lbr/com/xpinc/credit/component/data/model/FloatingAction;", "floatingAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/component/data/model/CallToAction;Lbr/com/xpinc/credit/component/data/model/Suggestions;Lbr/com/xpinc/credit/component/data/model/HowItWorks;Lbr/com/xpinc/credit/component/data/model/Rules;Lbr/com/xpinc/credit/component/data/model/FloatingAction;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lbr/com/xpinc/credit/component/data/model/CallToAction;", "component5", "()Lbr/com/xpinc/credit/component/data/model/Suggestions;", "component6", "()Lbr/com/xpinc/credit/component/data/model/HowItWorks;", "component7", "()Lbr/com/xpinc/credit/component/data/model/Rules;", "component8", "()Lbr/com/xpinc/credit/component/data/model/FloatingAction;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/component/data/model/CallToAction;Lbr/com/xpinc/credit/component/data/model/Suggestions;Lbr/com/xpinc/credit/component/data/model/HowItWorks;Lbr/com/xpinc/credit/component/data/model/Rules;Lbr/com/xpinc/credit/component/data/model/FloatingAction;)Lbr/com/xpinc/credit/component/data/model/CollateralizedCreditLandingPage;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getSubtitle", "getInfo", "Lbr/com/xpinc/credit/component/data/model/CallToAction;", "getCallToAction", "Lbr/com/xpinc/credit/component/data/model/Suggestions;", "getSuggestions", "Lbr/com/xpinc/credit/component/data/model/HowItWorks;", "getHowItWorks", "Lbr/com/xpinc/credit/component/data/model/Rules;", "getRules", "Lbr/com/xpinc/credit/component/data/model/FloatingAction;", "getFloatingAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CollateralizedCreditLandingPage implements Parcelable {
    public static final Parcelable.Creator<CollateralizedCreditLandingPage> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final CallToAction callToAction;
    private final FloatingAction floatingAction;
    private final HowItWorks howItWorks;
    private final String info;
    private final Rules rules;
    private final String subtitle;
    private final Suggestions suggestions;
    private final String title;

    public CollateralizedCreditLandingPage(String str, String str2, String str3, CallToAction callToAction, Suggestions suggestions, HowItWorks howItWorks, Rules rules, FloatingAction floatingAction) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(suggestions, "");
        Intrinsics.checkNotNullParameter(howItWorks, "");
        Intrinsics.checkNotNullParameter(rules, "");
        this.title = str;
        this.subtitle = str2;
        this.info = str3;
        this.callToAction = callToAction;
        this.suggestions = suggestions;
        this.howItWorks = howItWorks;
        this.rules = rules;
        this.floatingAction = floatingAction;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 != 0) {
            dest.writeString(this.title);
            dest.writeString(this.subtitle);
            dest.writeString(this.info);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        dest.writeString(this.title);
        dest.writeString(this.subtitle);
        dest.writeString(this.info);
        CallToAction callToAction = this.callToAction;
        if (callToAction == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            callToAction.writeToParcel(dest, flags);
            int i4 = IsEnabledMessageCompanion + 79;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        this.suggestions.writeToParcel(dest, flags);
        this.howItWorks.writeToParcel(dest, flags);
        this.rules.writeToParcel(dest, flags);
        FloatingAction floatingAction = this.floatingAction;
        if (floatingAction != null) {
            dest.writeInt(1);
            floatingAction.writeToParcel(dest, flags);
            int i6 = ColorUtilsCompanion + 5;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return;
        }
        dest.writeInt(0);
        int i8 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            int i9 = 49 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.info;
        CallToAction callToAction = this.callToAction;
        Suggestions suggestions = this.suggestions;
        HowItWorks howItWorks = this.howItWorks;
        Rules rules = this.rules;
        FloatingAction floatingAction = this.floatingAction;
        StringBuilder sb = new StringBuilder("CollateralizedCreditLandingPage(title=");
        sb.append(str);
        sb.append(", subtitle=");
        sb.append(str2);
        sb.append(", info=");
        sb.append(str3);
        sb.append(", callToAction=");
        sb.append(callToAction);
        sb.append(", suggestions=");
        sb.append(suggestions);
        sb.append(", howItWorks=");
        sb.append(howItWorks);
        sb.append(", rules=");
        sb.append(rules);
        sb.append(", floatingAction=");
        sb.append(floatingAction);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int iHashCode = this.title.hashCode();
        int iHashCode2 = this.subtitle.hashCode();
        int iHashCode3 = this.info.hashCode();
        CallToAction callToAction = this.callToAction;
        int iHashCode4 = 0;
        int iHashCode5 = callToAction == null ? 0 : callToAction.hashCode();
        int iHashCode6 = this.suggestions.hashCode();
        int iHashCode7 = this.howItWorks.hashCode();
        int iHashCode8 = this.rules.hashCode();
        FloatingAction floatingAction = this.floatingAction;
        if (floatingAction != null) {
            int i2 = IsEnabledMessageCompanion + 77;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode4 = floatingAction.hashCode();
            int i4 = ColorUtilsCompanion + 45;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return (((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode4;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 89 / 0;
        }
        return str;
    }

    public final Suggestions getSuggestions() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Suggestions suggestions = this.suggestions;
        int i5 = i3 + 31;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return suggestions;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 115;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Rules getRules() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.rules;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getInfo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.info;
        int i5 = i3 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 54 / 0;
        }
        return str;
    }

    public final HowItWorks getHowItWorks() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        HowItWorks howItWorks = this.howItWorks;
        if (i3 == 0) {
            int i4 = 8 / 0;
        }
        return howItWorks;
    }

    public final FloatingAction getFloatingAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FloatingAction floatingAction = this.floatingAction;
        int i4 = i3 + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return floatingAction;
    }

    public final CallToAction getCallToAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.callToAction;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollateralizedCreditLandingPage)) {
            return false;
        }
        CollateralizedCreditLandingPage collateralizedCreditLandingPage = (CollateralizedCreditLandingPage) other;
        if (!Intrinsics.areEqual(this.title, collateralizedCreditLandingPage.title)) {
            int i2 = ColorUtilsCompanion + 19;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.subtitle, collateralizedCreditLandingPage.subtitle) || !Intrinsics.areEqual(this.info, collateralizedCreditLandingPage.info) || !Intrinsics.areEqual(this.callToAction, collateralizedCreditLandingPage.callToAction)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.suggestions, collateralizedCreditLandingPage.suggestions)) {
            int i4 = ColorUtilsCompanion + 55;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.howItWorks, collateralizedCreditLandingPage.howItWorks) || !Intrinsics.areEqual(this.rules, collateralizedCreditLandingPage.rules)) {
            return false;
        }
        if (Intrinsics.areEqual(this.floatingAction, collateralizedCreditLandingPage.floatingAction)) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 119;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 7 / 0;
        }
        return 0;
    }

    public final CollateralizedCreditLandingPage copy(String title, String subtitle, String info, CallToAction callToAction, Suggestions suggestions, HowItWorks howItWorks, Rules rules, FloatingAction floatingAction) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        Intrinsics.checkNotNullParameter(info, "");
        Intrinsics.checkNotNullParameter(suggestions, "");
        Intrinsics.checkNotNullParameter(howItWorks, "");
        Intrinsics.checkNotNullParameter(rules, "");
        CollateralizedCreditLandingPage collateralizedCreditLandingPage = new CollateralizedCreditLandingPage(title, subtitle, info, callToAction, suggestions, howItWorks, rules, floatingAction);
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 59 / 0;
        }
        return collateralizedCreditLandingPage;
    }

    public final FloatingAction component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        FloatingAction floatingAction = this.floatingAction;
        int i4 = i3 + 117;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return floatingAction;
        }
        obj.hashCode();
        throw null;
    }

    public final Rules component7() {
        Rules rules;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            rules = this.rules;
            int i4 = 22 / 0;
        } else {
            rules = this.rules;
        }
        int i5 = i3 + 43;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return rules;
    }

    public final HowItWorks component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        HowItWorks howItWorks = this.howItWorks;
        if (i3 != 0) {
            int i4 = 23 / 0;
        }
        return howItWorks;
    }

    public final Suggestions component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Suggestions suggestions = this.suggestions;
        int i5 = i3 + 23;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return suggestions;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CollateralizedCreditLandingPage> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CollateralizedCreditLandingPage[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 57;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            CollateralizedCreditLandingPage[] collateralizedCreditLandingPageArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = ColorUtils + 77;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 95 / 0;
            }
            return collateralizedCreditLandingPageArrIsEnabledMessage;
        }

        private static CollateralizedCreditLandingPage[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 123;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            CollateralizedCreditLandingPage[] collateralizedCreditLandingPageArr = new CollateralizedCreditLandingPage[i];
            int i6 = i3 + 9;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                return collateralizedCreditLandingPageArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CollateralizedCreditLandingPage createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 115;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                FlutterError(parcel);
                throw null;
            }
            CollateralizedCreditLandingPage collateralizedCreditLandingPageFlutterError = FlutterError(parcel);
            int i3 = ColorUtils + 43;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return collateralizedCreditLandingPageFlutterError;
        }

        private static CollateralizedCreditLandingPage FlutterError(Parcel parcel) {
            CallToAction callToActionCreateFromParcel;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            FloatingAction floatingActionCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                int i2 = IsEnabledMessage + 31;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                callToActionCreateFromParcel = null;
            } else {
                callToActionCreateFromParcel = CallToAction.CREATOR.createFromParcel(parcel);
            }
            CallToAction callToAction = callToActionCreateFromParcel;
            Suggestions suggestionsCreateFromParcel = Suggestions.CREATOR.createFromParcel(parcel);
            HowItWorks howItWorksCreateFromParcel = HowItWorks.CREATOR.createFromParcel(parcel);
            Rules rulesCreateFromParcel = Rules.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                floatingActionCreateFromParcel = FloatingAction.CREATOR.createFromParcel(parcel);
                int i4 = IsEnabledMessage + 73;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
            return new CollateralizedCreditLandingPage(string, string2, string3, callToAction, suggestionsCreateFromParcel, howItWorksCreateFromParcel, rulesCreateFromParcel, floatingActionCreateFromParcel);
        }
    }

    public final CallToAction component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.callToAction;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.info;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.subtitle;
        if (i3 != 0) {
            int i4 = 82 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 91;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ CollateralizedCreditLandingPage copy$default(CollateralizedCreditLandingPage collateralizedCreditLandingPage, String str, String str2, String str3, CallToAction callToAction, Suggestions suggestions, HowItWorks howItWorks, Rules rules, FloatingAction floatingAction, int i, Object obj) {
        String str4;
        Suggestions suggestions2;
        HowItWorks howItWorks2;
        Rules rules2;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 3;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str4 = collateralizedCreditLandingPage.title;
        } else {
            str4 = str;
        }
        String str5 = (i & 2) != 0 ? collateralizedCreditLandingPage.subtitle : str2;
        String str6 = (i & 4) != 0 ? collateralizedCreditLandingPage.info : str3;
        CallToAction callToAction2 = (i & 8) != 0 ? collateralizedCreditLandingPage.callToAction : callToAction;
        if ((i & 16) != 0) {
            int i5 = ColorUtilsCompanion + 29;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                suggestions2 = collateralizedCreditLandingPage.suggestions;
                int i6 = 79 / 0;
            } else {
                suggestions2 = collateralizedCreditLandingPage.suggestions;
            }
        } else {
            suggestions2 = suggestions;
        }
        if ((i & 32) != 0) {
            int i7 = ColorUtilsCompanion + 25;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            howItWorks2 = collateralizedCreditLandingPage.howItWorks;
        } else {
            howItWorks2 = howItWorks;
        }
        if ((i & 64) != 0) {
            int i9 = IsEnabledMessageCompanion + 59;
            ColorUtilsCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                Rules rules3 = collateralizedCreditLandingPage.rules;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            rules2 = collateralizedCreditLandingPage.rules;
        } else {
            rules2 = rules;
        }
        return collateralizedCreditLandingPage.copy(str4, str5, str6, callToAction2, suggestions2, howItWorks2, rules2, (i & 128) != 0 ? collateralizedCreditLandingPage.floatingAction : floatingAction);
    }

    static {
        int i = ColorUtils + 57;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
