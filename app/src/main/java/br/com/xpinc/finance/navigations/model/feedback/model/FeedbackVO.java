package br.com.xpinc.finance.navigations.model.feedback.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.antifraud.AntifraudProductActionResult;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u001f !BH\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\r\u0010\f\u001a\t\u0018\u00010\n¢\u0006\u0002\b\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017R!\u0010\f\u001a\t\u0018\u00010\n¢\u0006\u0002\b\u000b8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\f\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\u0082\u0001\u0003\"#$"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "Landroid/os/Parcelable;", "", "icon", "iconColor", "", "iconResourceName", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "analyticsInfo", "deepLink", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lkotlinx/parcelize/RawValue;", "navDirection", "<init>", "(ILjava/lang/Integer;Ljava/lang/String;Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;)V", "I", "getIcon", "()I", "Ljava/lang/Integer;", "getIconColor", "()Ljava/lang/Integer;", "Ljava/lang/String;", "getIconResourceName", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "getAnalyticsInfo", "()Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "getDeepLink", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "getNavDirection", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Values", "Res", "AntifraudValues", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$AntifraudValues;", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Res;", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Values;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class FeedbackVO implements Parcelable {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final FeedbackAnalyticsDataVO analyticsInfo;
    private final String deepLink;
    private final int icon;
    private final Integer iconColor;
    private final String iconResourceName;
    private final NavDirection navDirection;

    private FeedbackVO(int i, Integer num, String str, FeedbackAnalyticsDataVO feedbackAnalyticsDataVO, String str2, NavDirection navDirection) {
        this.icon = i;
        this.iconColor = num;
        this.iconResourceName = str;
        this.analyticsInfo = feedbackAnalyticsDataVO;
        this.deepLink = str2;
        this.navDirection = navDirection;
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001Bh\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000f\b\u0002\u0010\r\u001a\t\u0018\u00010\u000b¢\u0006\u0002\b\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0013J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\t\u0018\u00010\u000b¢\u0006\u0002\b\fHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0013J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0013Jy\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u000f\b\u0002\u0010\r\u001a\t\u0018\u00010\u000b¢\u0006\u0002\b\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\u0018J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b'\u0010\u0018J\u0010\u0010(\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b(\u0010\u0013J\u001d\u0010-\u001a\u00020,2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\u0007¢\u0006\u0004\b-\u0010.R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b0\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010/\u001a\u0004\b1\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b2\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b3\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\b\u00104\u001a\u0004\b5\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b7\u0010\u001aR!\u0010\r\u001a\t\u0018\u00010\u000b¢\u0006\u0002\b\f8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\r\u00108\u001a\u0004\b9\u0010\u001cR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010/\u001a\u0004\b:\u0010\u0013R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b;\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Values;", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "", "title", "description", "buttonText", "deepLink", "", "icon", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "analyticsInfo", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lkotlinx/parcelize/RawValue;", "navDirection", "infoDescription", "iconResName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()I", "component6", "()Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "component7", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Values;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getDescription", "getButtonText", "getDeepLink", "I", "getIcon", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "getAnalyticsInfo", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "getNavDirection", "getInfoDescription", "getIconResName"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Values extends FeedbackVO {
        public static final Parcelable.Creator<Values> CREATOR = new Creator();
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private static int IsEnabledMessageCompanion;
        private final FeedbackAnalyticsDataVO analyticsInfo;
        private final String buttonText;
        private final String deepLink;
        private final String description;
        private final int icon;
        private final String iconResName;
        private final String infoDescription;
        private final NavDirection navDirection;
        private final String title;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Values(String str, String str2, String str3, String str4, int i, FeedbackAnalyticsDataVO feedbackAnalyticsDataVO, NavDirection navDirection, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            String str7;
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO2;
            NavDirection navDirection2;
            String str8;
            Object obj = null;
            if ((i2 & 8) != 0) {
                int i3 = 2 % 2;
                str7 = null;
            } else {
                str7 = str4;
            }
            if ((i2 & 32) != 0) {
                int i4 = IsEnabledMessageCompanion + 109;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 5 / 0;
                }
                feedbackAnalyticsDataVO2 = null;
            } else {
                feedbackAnalyticsDataVO2 = feedbackAnalyticsDataVO;
            }
            if ((i2 & 64) != 0) {
                int i6 = ColorUtilsCompanion + 45;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    obj.hashCode();
                    throw null;
                }
                navDirection2 = null;
            } else {
                navDirection2 = navDirection;
            }
            String str9 = (i2 & 128) != 0 ? null : str5;
            if ((i2 & 256) != 0) {
                int i7 = IsEnabledMessageCompanion + 53;
                int i8 = i7 % 128;
                ColorUtilsCompanion = i8;
                if (i7 % 2 == 0) {
                    throw null;
                }
                int i9 = i8 + 15;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    int i10 = 2 % 2;
                }
                str8 = null;
            } else {
                str8 = str6;
            }
            this(str, str2, str3, str7, i, feedbackAnalyticsDataVO2, navDirection2, str9, str8);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Values(String str, String str2, String str3, String str4, int i, FeedbackAnalyticsDataVO feedbackAnalyticsDataVO, NavDirection navDirection, String str5, String str6) {
            super(i, null, str6, feedbackAnalyticsDataVO, str4, navDirection, null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            this.title = str;
            this.description = str2;
            this.buttonText = str3;
            this.deepLink = str4;
            this.icon = i;
            this.analyticsInfo = feedbackAnalyticsDataVO;
            this.navDirection = navDirection;
            this.infoDescription = str5;
            this.iconResName = str6;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeString(this.title);
            dest.writeString(this.description);
            dest.writeString(this.buttonText);
            dest.writeString(this.deepLink);
            dest.writeInt(this.icon);
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO = this.analyticsInfo;
            if (feedbackAnalyticsDataVO == null) {
                int i2 = ColorUtilsCompanion + 75;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                dest.writeInt(0);
                int i4 = ColorUtilsCompanion + 23;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            } else {
                dest.writeInt(1);
                feedbackAnalyticsDataVO.writeToParcel(dest, flags);
            }
            dest.writeValue(this.navDirection);
            dest.writeString(this.infoDescription);
            dest.writeString(this.iconResName);
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.description;
            String str3 = this.buttonText;
            String str4 = this.deepLink;
            int i2 = this.icon;
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO = this.analyticsInfo;
            NavDirection navDirection = this.navDirection;
            String str5 = this.infoDescription;
            String str6 = this.iconResName;
            StringBuilder sb = new StringBuilder("Values(title=");
            sb.append(str);
            sb.append(", description=");
            sb.append(str2);
            sb.append(", buttonText=");
            sb.append(str3);
            sb.append(", deepLink=");
            sb.append(str4);
            sb.append(", icon=");
            sb.append(i2);
            sb.append(", analyticsInfo=");
            sb.append(feedbackAnalyticsDataVO);
            sb.append(", navDirection=");
            sb.append(navDirection);
            sb.append(", infoDescription=");
            sb.append(str5);
            sb.append(", iconResName=");
            sb.append(str6);
            sb.append(")");
            String string = sb.toString();
            int i3 = IsEnabledMessageCompanion + 45;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x003e A[PHI: r1 r3 r4 r5
          0x003e: PHI (r1v24 int) = (r1v5 int), (r1v26 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
          0x003e: PHI (r3v4 int) = (r3v1 int), (r3v6 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
          0x003e: PHI (r4v4 int) = (r4v1 int), (r4v6 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
          0x003e: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v5 java.lang.String) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x003c A[PHI: r1 r3 r4
          0x003c: PHI (r1v6 int) = (r1v5 int), (r1v26 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
          0x003c: PHI (r3v2 int) = (r3v1 int), (r3v6 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
          0x003c: PHI (r4v2 int) = (r4v1 int), (r4v6 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final int hashCode() {
            /*
                r13 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO.Values.IsEnabledMessageCompanion
                int r1 = r1 + 99
                int r2 = r1 % 128
                br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO.Values.ColorUtilsCompanion = r2
                int r1 = r1 % r0
                r2 = 0
                if (r1 != 0) goto L26
                java.lang.String r1 = r13.title
                int r1 = r1.hashCode()
                java.lang.String r3 = r13.description
                int r3 = r3.hashCode()
                java.lang.String r4 = r13.buttonText
                int r4 = r4.hashCode()
                java.lang.String r5 = r13.deepLink
                if (r5 != 0) goto L3e
                goto L3c
            L26:
                java.lang.String r1 = r13.title
                int r1 = r1.hashCode()
                java.lang.String r3 = r13.description
                int r3 = r3.hashCode()
                java.lang.String r4 = r13.buttonText
                int r4 = r4.hashCode()
                java.lang.String r5 = r13.deepLink
                if (r5 != 0) goto L3e
            L3c:
                r5 = r2
                goto L42
            L3e:
                int r5 = r5.hashCode()
            L42:
                int r6 = r13.icon
                br.com.xpinc.finance.navigations.model.feedback.model.FeedbackAnalyticsDataVO r7 = r13.analyticsInfo
                if (r7 != 0) goto L5e
                int r7 = br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO.Values.ColorUtilsCompanion
                int r8 = r7 + 5
                int r9 = r8 % 128
                br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO.Values.IsEnabledMessageCompanion = r9
                int r8 = r8 % r0
                if (r8 == 0) goto L55
                r8 = 1
                goto L56
            L55:
                r8 = r2
            L56:
                int r7 = r7 + 55
            L58:
                int r9 = r7 % 128
                br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO.Values.IsEnabledMessageCompanion = r9
                int r7 = r7 % r0
                goto L67
            L5e:
                int r8 = r7.hashCode()
                int r7 = br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO.Values.ColorUtilsCompanion
                int r7 = r7 + 113
                goto L58
            L67:
                br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection r7 = r13.navDirection
                if (r7 != 0) goto L6d
                r7 = r2
                goto L7a
            L6d:
                int r7 = r7.hashCode()
                int r9 = br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO.Values.IsEnabledMessageCompanion
                int r9 = r9 + 35
                int r10 = r9 % 128
                br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO.Values.ColorUtilsCompanion = r10
                int r9 = r9 % r0
            L7a:
                java.lang.String r9 = r13.infoDescription
                if (r9 != 0) goto L80
                r9 = r2
                goto L84
            L80:
                int r9 = r9.hashCode()
            L84:
                java.lang.String r10 = r13.iconResName
                if (r10 == 0) goto La0
                int r11 = br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO.Values.IsEnabledMessageCompanion
                int r11 = r11 + 35
                int r12 = r11 % 128
                br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO.Values.ColorUtilsCompanion = r12
                int r11 = r11 % r0
                if (r11 != 0) goto L9c
                int r0 = r10.hashCode()
                r10 = 17
                int r10 = r10 / r2
                r2 = r0
                goto La0
            L9c:
                int r2 = r10.hashCode()
            La0:
                int r1 = r1 * 31
                int r1 = r1 + r3
                int r1 = r1 * 31
                int r1 = r1 + r4
                int r1 = r1 * 31
                int r1 = r1 + r5
                int r1 = r1 * 31
                int r1 = r1 + r6
                int r1 = r1 * 31
                int r1 = r1 + r8
                int r1 = r1 * 31
                int r1 = r1 + r7
                int r1 = r1 * 31
                int r1 = r1 + r9
                int r1 = r1 * 31
                int r1 = r1 + r2
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO.Values.hashCode():int");
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 97;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            String str = this.title;
            int i4 = i2 + 45;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 84 / 0;
            }
            return str;
        }

        @Override // br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO
        public final NavDirection getNavDirection() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 55;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            NavDirection navDirection = this.navDirection;
            int i5 = i2 + 77;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return navDirection;
        }

        public final String getInfoDescription() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 103;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.infoDescription;
            int i5 = i3 + 39;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getIconResName() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 53;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.iconResName;
            int i5 = i2 + 41;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        @Override // br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO
        public final int getIcon() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 59;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.icon;
            if (i3 == 0) {
                int i5 = 11 / 0;
            }
            return i4;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 39;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.description;
            int i5 = i2 + 27;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        @Override // br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO
        public final String getDeepLink() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 45;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.deepLink;
            }
            throw null;
        }

        public final String getButtonText() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 41;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.buttonText;
            int i5 = i3 + 71;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO
        public final FeedbackAnalyticsDataVO getAnalyticsInfo() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 109;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO = this.analyticsInfo;
            int i5 = i3 + 125;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return feedbackAnalyticsDataVO;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Values)) {
                int i2 = ColorUtilsCompanion + 27;
                int i3 = i2 % 128;
                IsEnabledMessageCompanion = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 63;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            Values values = (Values) other;
            if (!Intrinsics.areEqual(this.title, values.title)) {
                int i7 = IsEnabledMessageCompanion + 23;
                ColorUtilsCompanion = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.description, values.description)) {
                int i9 = IsEnabledMessageCompanion + 29;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.buttonText, values.buttonText) || !Intrinsics.areEqual(this.deepLink, values.deepLink)) {
                return false;
            }
            if (this.icon != values.icon) {
                int i11 = ColorUtilsCompanion + 111;
                IsEnabledMessageCompanion = i11 % 128;
                return i11 % 2 != 0;
            }
            if (!Intrinsics.areEqual(this.analyticsInfo, values.analyticsInfo) || (!Intrinsics.areEqual(this.navDirection, values.navDirection)) || !Intrinsics.areEqual(this.infoDescription, values.infoDescription)) {
                return false;
            }
            if (Intrinsics.areEqual(this.iconResName, values.iconResName)) {
                return true;
            }
            int i12 = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 9;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }

        public final Values copy(String title, String description, String buttonText, String deepLink, int icon, FeedbackAnalyticsDataVO analyticsInfo, NavDirection navDirection, String infoDescription, String iconResName) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(description, "");
            Intrinsics.checkNotNullParameter(buttonText, "");
            Values values = new Values(title, description, buttonText, deepLink, icon, analyticsInfo, navDirection, infoDescription, iconResName);
            int i2 = IsEnabledMessageCompanion + 43;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return values;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component9() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 13;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.iconResName;
            int i5 = i3 + 13;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component8() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 75;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                str = this.infoDescription;
                int i4 = 9 / 0;
            } else {
                str = this.infoDescription;
            }
            int i5 = i2 + 13;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final NavDirection component7() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 17;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            NavDirection navDirection = this.navDirection;
            int i5 = i3 + 33;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 68 / 0;
            }
            return navDirection;
        }

        public final FeedbackAnalyticsDataVO component6() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 105;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO = this.analyticsInfo;
            int i4 = i2 + 1;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return feedbackAnalyticsDataVO;
            }
            obj.hashCode();
            throw null;
        }

        public final int component5() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 107;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.icon;
            int i6 = i2 + 109;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Values> {
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Values[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 9;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Values[] valuesArrIsEnabledMessage = IsEnabledMessage(i);
                int i5 = ColorUtilsCompanion + 109;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return valuesArrIsEnabledMessage;
            }

            private static Values[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion;
                int i4 = i3 + 57;
                ColorUtils = i4 % 128;
                Object obj = null;
                Values[] valuesArr = new Values[i];
                if (i4 % 2 != 0) {
                    obj.hashCode();
                    throw null;
                }
                int i5 = i3 + 33;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return valuesArr;
                }
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Values createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 31;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Values valuesColorUtilsCompanion = ColorUtilsCompanion(parcel);
                int i4 = ColorUtilsCompanion + 101;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    return valuesColorUtilsCompanion;
                }
                throw null;
            }

            private static Values ColorUtilsCompanion(Parcel parcel) {
                FeedbackAnalyticsDataVO feedbackAnalyticsDataVO;
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 61;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                int i4 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    feedbackAnalyticsDataVO = null;
                } else {
                    FeedbackAnalyticsDataVO feedbackAnalyticsDataVOCreateFromParcel = FeedbackAnalyticsDataVO.CREATOR.createFromParcel(parcel);
                    int i5 = ColorUtils + 109;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    feedbackAnalyticsDataVO = feedbackAnalyticsDataVOCreateFromParcel;
                }
                return new Values(string, string2, string3, string4, i4, feedbackAnalyticsDataVO, (NavDirection) parcel.readValue(Values.class.getClassLoader()), parcel.readString(), parcel.readString());
            }
        }

        public final String component4() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 53;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.deepLink;
            }
            throw null;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 111;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.buttonText;
            int i5 = i2 + 111;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final String component2() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 83;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                str = this.description;
                int i4 = 69 / 0;
            } else {
                str = this.description;
            }
            int i5 = i2 + 67;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 72 / 0;
            }
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 103;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.title;
            }
            throw null;
        }

        public static /* synthetic */ Values copy$default(Values values, String str, String str2, String str3, String str4, int i, FeedbackAnalyticsDataVO feedbackAnalyticsDataVO, NavDirection navDirection, String str5, String str6, int i2, Object obj) {
            String str7;
            String str8;
            String str9;
            int i3 = 2 % 2;
            int i4 = IsEnabledMessageCompanion + 91;
            int i5 = i4 % 128;
            ColorUtilsCompanion = i5;
            int i6 = i4 % 2;
            if ((i2 & 1) != 0) {
                int i7 = i5 + 117;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    String str10 = values.title;
                    throw null;
                }
                str7 = values.title;
            } else {
                str7 = str;
            }
            if ((i2 & 2) != 0) {
                int i8 = i5 + 1;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    String str11 = values.description;
                    throw null;
                }
                str8 = values.description;
            } else {
                str8 = str2;
            }
            String str12 = (i2 & 4) != 0 ? values.buttonText : str3;
            String str13 = (i2 & 8) != 0 ? values.deepLink : str4;
            int i9 = (i2 & 16) != 0 ? values.icon : i;
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO2 = (i2 & 32) != 0 ? values.analyticsInfo : feedbackAnalyticsDataVO;
            NavDirection navDirection2 = (i2 & 64) != 0 ? values.navDirection : navDirection;
            String str14 = (i2 & 128) != 0 ? values.infoDescription : str5;
            if ((i2 & 256) != 0) {
                str9 = values.iconResName;
                int i10 = i5 + 19;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
            } else {
                str9 = str6;
            }
            return values.copy(str7, str8, str12, str13, i9, feedbackAnalyticsDataVO2, navDirection2, str14, str9);
        }

        static {
            int i = IsEnabledMessage + 63;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 33 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\\\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000f\b\u0002\u0010\f\u001a\t\u0018\u00010\n¢\u0006\u0002\b\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\t\u0018\u00010\n¢\u0006\u0002\b\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0016Jm\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u000f\b\u0002\u0010\f\u001a\t\u0018\u00010\n¢\u0006\u0002\b\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u0011J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0011J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001d\u0010,\u001a\u00020+2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0002¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b0\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b1\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b2\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u00103\u001a\u0004\b4\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\t\u00105\u001a\u0004\b6\u0010\u0018R!\u0010\f\u001a\t\u0018\u00010\n¢\u0006\u0002\b\u000b8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\f\u00107\u001a\u0004\b8\u0010\u001aR\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00103\u001a\u0004\b9\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Res;", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "", "titleRes", "descriptionRes", "buttonTextRes", "icon", "iconColor", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "analyticsInfo", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lkotlinx/parcelize/RawValue;", "navDirection", "infoDescription", "<init>", "(IIIILjava/lang/Integer;Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;Ljava/lang/Integer;)V", "component1", "()I", "component2", "component3", "component4", "component5", "()Ljava/lang/Integer;", "component6", "()Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "component7", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "component8", "copy", "(IIIILjava/lang/Integer;Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;Ljava/lang/Integer;)Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$Res;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getTitleRes", "getDescriptionRes", "getButtonTextRes", "getIcon", "Ljava/lang/Integer;", "getIconColor", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "getAnalyticsInfo", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "getNavDirection", "getInfoDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Res extends FeedbackVO {
        public static final Parcelable.Creator<Res> CREATOR = new Creator();
        private static int ColorUtils = 0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion = 1;
        private final FeedbackAnalyticsDataVO analyticsInfo;
        private final int buttonTextRes;
        private final int descriptionRes;
        private final int icon;
        private final Integer iconColor;
        private final Integer infoDescription;
        private final NavDirection navDirection;
        private final int titleRes;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Res(int i, int i2, int i3, int i4, Integer num, FeedbackAnalyticsDataVO feedbackAnalyticsDataVO, NavDirection navDirection, Integer num2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            Integer num3;
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO2;
            NavDirection navDirection2;
            Integer num4;
            if ((i5 & 16) != 0) {
                int i6 = FlutterError + 97;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 83 / 0;
                }
                num3 = null;
            } else {
                num3 = num;
            }
            if ((i5 & 32) != 0) {
                int i8 = IsEnabledMessage + 53;
                FlutterError = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 38 / 0;
                }
                int i10 = 2 % 2;
                feedbackAnalyticsDataVO2 = null;
            } else {
                feedbackAnalyticsDataVO2 = feedbackAnalyticsDataVO;
            }
            if ((i5 & 64) != 0) {
                int i11 = 2 % 2;
                navDirection2 = null;
            } else {
                navDirection2 = navDirection;
            }
            if ((i5 & 128) != 0) {
                int i12 = IsEnabledMessage + 59;
                FlutterError = i12 % 128;
                int i13 = i12 % 2;
                num4 = null;
            } else {
                num4 = num2;
            }
            this(i, i2, i3, i4, num3, feedbackAnalyticsDataVO2, navDirection2, num4);
        }

        public Res(int i, int i2, int i3, int i4, Integer num, FeedbackAnalyticsDataVO feedbackAnalyticsDataVO, NavDirection navDirection, Integer num2) {
            super(i4, num, null, feedbackAnalyticsDataVO, null, navDirection, null);
            this.titleRes = i;
            this.descriptionRes = i2;
            this.buttonTextRes = i3;
            this.icon = i4;
            this.iconColor = num;
            this.analyticsInfo = feedbackAnalyticsDataVO;
            this.navDirection = navDirection;
            this.infoDescription = num2;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(this.titleRes);
            dest.writeInt(this.descriptionRes);
            dest.writeInt(this.buttonTextRes);
            dest.writeInt(this.icon);
            Integer num = this.iconColor;
            if (num == null) {
                int i2 = FlutterError + 69;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    dest.writeInt(1);
                } else {
                    dest.writeInt(0);
                }
            } else {
                dest.writeInt(1);
                dest.writeInt(num.intValue());
                int i3 = FlutterError + 69;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
            }
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO = this.analyticsInfo;
            if (feedbackAnalyticsDataVO == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                feedbackAnalyticsDataVO.writeToParcel(dest, flags);
            }
            dest.writeValue(this.navDirection);
            Integer num2 = this.infoDescription;
            if (num2 == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num2.intValue());
            }
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.titleRes;
            int i3 = this.descriptionRes;
            int i4 = this.buttonTextRes;
            int i5 = this.icon;
            Integer num = this.iconColor;
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO = this.analyticsInfo;
            NavDirection navDirection = this.navDirection;
            Integer num2 = this.infoDescription;
            StringBuilder sb = new StringBuilder("Res(titleRes=");
            sb.append(i2);
            sb.append(", descriptionRes=");
            sb.append(i3);
            sb.append(", buttonTextRes=");
            sb.append(i4);
            sb.append(", icon=");
            sb.append(i5);
            sb.append(", iconColor=");
            sb.append(num);
            sb.append(", analyticsInfo=");
            sb.append(feedbackAnalyticsDataVO);
            sb.append(", navDirection=");
            sb.append(navDirection);
            sb.append(", infoDescription=");
            sb.append(num2);
            sb.append(")");
            String string = sb.toString();
            int i6 = FlutterError + 113;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int iHashCode2;
            int i = 2 % 2;
            int i2 = FlutterError + 101;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.titleRes;
            int i5 = this.descriptionRes;
            int i6 = this.buttonTextRes;
            int i7 = this.icon;
            Integer num = this.iconColor;
            if (num == null) {
                iHashCode = 0;
            } else {
                iHashCode = num.hashCode();
                int i8 = IsEnabledMessage + 3;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
            }
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO = this.analyticsInfo;
            int iHashCode3 = feedbackAnalyticsDataVO == null ? 0 : feedbackAnalyticsDataVO.hashCode();
            NavDirection navDirection = this.navDirection;
            if (navDirection == null) {
                int i10 = IsEnabledMessage + 117;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
                iHashCode2 = 0;
            } else {
                iHashCode2 = navDirection.hashCode();
            }
            Integer num2 = this.infoDescription;
            return (((((((((((((i4 * 31) + i5) * 31) + i6) * 31) + i7) * 31) + iHashCode) * 31) + iHashCode3) * 31) + iHashCode2) * 31) + (num2 != null ? num2.hashCode() : 0);
        }

        public final int getTitleRes() {
            int i = 2 % 2;
            int i2 = FlutterError + 99;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = this.titleRes;
            int i6 = i3 + 41;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        @Override // br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO
        public final NavDirection getNavDirection() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 43;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            NavDirection navDirection = this.navDirection;
            int i5 = i2 + 113;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return navDirection;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Integer getInfoDescription() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 47;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            Integer num = this.infoDescription;
            int i5 = i3 + 85;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 74 / 0;
            }
            return num;
        }

        @Override // br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO
        public final Integer getIconColor() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 79;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Integer num = this.iconColor;
            int i4 = i2 + 49;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return num;
        }

        @Override // br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO
        public final int getIcon() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 87;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.icon;
            int i6 = i2 + 111;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int getDescriptionRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 111;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = this.descriptionRes;
            int i6 = i3 + 3;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int getButtonTextRes() {
            int i = 2 % 2;
            int i2 = FlutterError + 119;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = this.buttonTextRes;
            int i6 = i3 + 25;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO
        public final FeedbackAnalyticsDataVO getAnalyticsInfo() {
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO;
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 37;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                feedbackAnalyticsDataVO = this.analyticsInfo;
                int i4 = 36 / 0;
            } else {
                feedbackAnalyticsDataVO = this.analyticsInfo;
            }
            int i5 = i2 + 1;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return feedbackAnalyticsDataVO;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = FlutterError + 17;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof Res)) {
                return false;
            }
            Res res = (Res) other;
            if (this.titleRes != res.titleRes || this.descriptionRes != res.descriptionRes || this.buttonTextRes != res.buttonTextRes || this.icon != res.icon || !Intrinsics.areEqual(this.iconColor, res.iconColor)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.analyticsInfo, res.analyticsInfo)) {
                int i4 = FlutterError + 19;
                IsEnabledMessage = i4 % 128;
                return i4 % 2 == 0;
            }
            if (Intrinsics.areEqual(this.navDirection, res.navDirection)) {
                if (Intrinsics.areEqual(this.infoDescription, res.infoDescription)) {
                    return true;
                }
                int i5 = IsEnabledMessage + 39;
                FlutterError = i5 % 128;
                return i5 % 2 != 0;
            }
            int i6 = IsEnabledMessage + 71;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 107;
            FlutterError = i2 % 128;
            return i2 % 2 != 0 ? 1 : 0;
        }

        public final Res copy(int titleRes, int descriptionRes, int buttonTextRes, int icon, Integer iconColor, FeedbackAnalyticsDataVO analyticsInfo, NavDirection navDirection, Integer infoDescription) {
            int i = 2 % 2;
            Res res = new Res(titleRes, descriptionRes, buttonTextRes, icon, iconColor, analyticsInfo, navDirection, infoDescription);
            int i2 = FlutterError + 105;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 22 / 0;
            }
            return res;
        }

        public final Integer component8() {
            Integer num;
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 3;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                num = this.infoDescription;
                int i4 = 75 / 0;
            } else {
                num = this.infoDescription;
            }
            int i5 = i2 + 29;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return num;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final NavDirection component7() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 5;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            NavDirection navDirection = this.navDirection;
            int i5 = i3 + 25;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return navDirection;
        }

        public final FeedbackAnalyticsDataVO component6() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 43;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO = this.analyticsInfo;
            if (i3 != 0) {
                int i4 = 48 / 0;
            }
            return feedbackAnalyticsDataVO;
        }

        public final Integer component5() {
            Integer num;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 119;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                num = this.iconColor;
                int i4 = 73 / 0;
            } else {
                num = this.iconColor;
            }
            int i5 = i3 + 15;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return num;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Res> {
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Res[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 111;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Res[] resArrIsEnabledMessage = IsEnabledMessage(i);
                int i5 = IsEnabledMessage + 119;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return resArrIsEnabledMessage;
            }

            private static Res[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 113;
                int i4 = i3 % 128;
                IsEnabledMessageCompanion = i4;
                int i5 = i3 % 2;
                Res[] resArr = new Res[i];
                int i6 = i4 + 65;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    return resArr;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Res createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 39;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Res resFlutterError = FlutterError(parcel);
                int i4 = IsEnabledMessageCompanion + 23;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return resFlutterError;
            }

            private static Res FlutterError(Parcel parcel) {
                Integer num;
                Integer numValueOf;
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                int i2 = parcel.readInt();
                int i3 = parcel.readInt();
                int i4 = parcel.readInt();
                int i5 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    num = null;
                } else {
                    Integer numValueOf2 = Integer.valueOf(parcel.readInt());
                    int i6 = IsEnabledMessageCompanion + 59;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    num = numValueOf2;
                }
                FeedbackAnalyticsDataVO feedbackAnalyticsDataVOCreateFromParcel = parcel.readInt() == 0 ? null : FeedbackAnalyticsDataVO.CREATOR.createFromParcel(parcel);
                NavDirection navDirection = (NavDirection) parcel.readValue(Res.class.getClassLoader());
                if (parcel.readInt() == 0) {
                    int i8 = IsEnabledMessage + 49;
                    IsEnabledMessageCompanion = i8 % 128;
                    if (i8 % 2 == 0) {
                        int i9 = 83 / 0;
                    }
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(parcel.readInt());
                }
                return new Res(i2, i3, i4, i5, num, feedbackAnalyticsDataVOCreateFromParcel, navDirection, numValueOf);
            }
        }

        public final int component4() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 61;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = this.icon;
            int i6 = i3 + 79;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 79;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = this.buttonTextRes;
            int i6 = i3 + 77;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 93;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.descriptionRes;
            int i6 = i2 + 99;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 75;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = this.titleRes;
            int i6 = i3 + 87;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public static /* synthetic */ Res copy$default(Res res, int i, int i2, int i3, int i4, Integer num, FeedbackAnalyticsDataVO feedbackAnalyticsDataVO, NavDirection navDirection, Integer num2, int i5, Object obj) {
            int i6;
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO2;
            Integer num3;
            int i7 = 2 % 2;
            int i8 = (i5 & 1) != 0 ? res.titleRes : i;
            int i9 = (i5 & 2) != 0 ? res.descriptionRes : i2;
            int i10 = (i5 & 4) != 0 ? res.buttonTextRes : i3;
            if ((i5 & 8) != 0) {
                int i11 = IsEnabledMessage + 95;
                FlutterError = i11 % 128;
                if (i11 % 2 != 0) {
                    int i12 = res.icon;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                i6 = res.icon;
            } else {
                i6 = i4;
            }
            Integer num4 = (i5 & 16) != 0 ? res.iconColor : num;
            if ((i5 & 32) != 0) {
                feedbackAnalyticsDataVO2 = res.analyticsInfo;
                int i13 = FlutterError + 45;
                IsEnabledMessage = i13 % 128;
                int i14 = i13 % 2;
            } else {
                feedbackAnalyticsDataVO2 = feedbackAnalyticsDataVO;
            }
            NavDirection navDirection2 = (i5 & 64) != 0 ? res.navDirection : navDirection;
            if ((i5 & 128) != 0) {
                int i15 = FlutterError + 75;
                IsEnabledMessage = i15 % 128;
                int i16 = i15 % 2;
                num3 = res.infoDescription;
            } else {
                num3 = num2;
            }
            return res.copy(i8, i9, i10, i6, num4, feedbackAnalyticsDataVO2, navDirection2, num3);
        }

        static {
            int i = IsEnabledMessageCompanion + 71;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0010J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJZ\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b\u001d\u0010\u0010J\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0010J\u0010\u0010$\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b$\u0010\u0012J\u001d\u0010)\u001a\u00020(2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0002¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b1\u0010\u0010R\u001a\u0010\t\u001a\u00020\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b2\u0010\u0010R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b4\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b6\u0010\u001a"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$AntifraudValues;", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "", "titleRes", "", "customerMessage", "Lbr/com/xpinc/antifraud/AntifraudProductActionResult;", "productAction", "buttonTextRes", "icon", "iconColor", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "analyticsInfo", "<init>", "(ILjava/lang/String;Lbr/com/xpinc/antifraud/AntifraudProductActionResult;IILjava/lang/Integer;Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Lbr/com/xpinc/antifraud/AntifraudProductActionResult;", "component4", "component5", "component6", "()Ljava/lang/Integer;", "component7", "()Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "copy", "(ILjava/lang/String;Lbr/com/xpinc/antifraud/AntifraudProductActionResult;IILjava/lang/Integer;Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;)Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO$AntifraudValues;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getTitleRes", "Ljava/lang/String;", "getCustomerMessage", "Lbr/com/xpinc/antifraud/AntifraudProductActionResult;", "getProductAction", "getButtonTextRes", "getIcon", "Ljava/lang/Integer;", "getIconColor", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackAnalyticsDataVO;", "getAnalyticsInfo"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class AntifraudValues extends FeedbackVO {
        public static final Parcelable.Creator<AntifraudValues> CREATOR = new Creator();
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private static int IsEnabledMessageCompanion;
        private final FeedbackAnalyticsDataVO analyticsInfo;
        private final int buttonTextRes;
        private final String customerMessage;
        private final int icon;
        private final Integer iconColor;
        private final AntifraudProductActionResult productAction;
        private final int titleRes;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ AntifraudValues(int i, String str, AntifraudProductActionResult antifraudProductActionResult, int i2, int i3, Integer num, FeedbackAnalyticsDataVO feedbackAnalyticsDataVO, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            Integer num2;
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO2;
            Object obj = null;
            if ((i4 & 32) != 0) {
                int i5 = ColorUtils + 113;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    obj.hashCode();
                    throw null;
                }
                int i6 = 2 % 2;
                num2 = null;
            } else {
                num2 = num;
            }
            if ((i4 & 64) != 0) {
                int i7 = ColorUtils;
                int i8 = i7 + 3;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                int i10 = i7 + 11;
                IsEnabledMessageCompanion = i10 % 128;
                if (i10 % 2 == 0) {
                    int i11 = 2 % 2;
                }
                feedbackAnalyticsDataVO2 = null;
            } else {
                feedbackAnalyticsDataVO2 = feedbackAnalyticsDataVO;
            }
            this(i, str, antifraudProductActionResult, i2, i3, num2, feedbackAnalyticsDataVO2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AntifraudValues(int i, String str, AntifraudProductActionResult antifraudProductActionResult, int i2, int i3, Integer num, FeedbackAnalyticsDataVO feedbackAnalyticsDataVO) {
            super(i3, num, null, feedbackAnalyticsDataVO, null, null, null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(antifraudProductActionResult, "");
            this.titleRes = i;
            this.customerMessage = str;
            this.productAction = antifraudProductActionResult;
            this.buttonTextRes = i2;
            this.icon = i3;
            this.iconColor = num;
            this.analyticsInfo = feedbackAnalyticsDataVO;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(this.titleRes);
            dest.writeString(this.customerMessage);
            dest.writeString(this.productAction.name());
            dest.writeInt(this.buttonTextRes);
            dest.writeInt(this.icon);
            Integer num = this.iconColor;
            if (num == null) {
                int i2 = IsEnabledMessageCompanion + 41;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                dest.writeInt(num.intValue());
            }
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO = this.analyticsInfo;
            if (feedbackAnalyticsDataVO != null) {
                dest.writeInt(1);
                feedbackAnalyticsDataVO.writeToParcel(dest, flags);
            } else {
                int i4 = ColorUtils + 45;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                dest.writeInt(0);
            }
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.titleRes;
            String str = this.customerMessage;
            AntifraudProductActionResult antifraudProductActionResult = this.productAction;
            int i3 = this.buttonTextRes;
            int i4 = this.icon;
            Integer num = this.iconColor;
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO = this.analyticsInfo;
            StringBuilder sb = new StringBuilder("AntifraudValues(titleRes=");
            sb.append(i2);
            sb.append(", customerMessage=");
            sb.append(str);
            sb.append(", productAction=");
            sb.append(antifraudProductActionResult);
            sb.append(", buttonTextRes=");
            sb.append(i3);
            sb.append(", icon=");
            sb.append(i4);
            sb.append(", iconColor=");
            sb.append(num);
            sb.append(", analyticsInfo=");
            sb.append(feedbackAnalyticsDataVO);
            sb.append(")");
            String string = sb.toString();
            int i5 = IsEnabledMessageCompanion + 53;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = this.titleRes;
            int iHashCode2 = this.customerMessage.hashCode();
            int iHashCode3 = this.productAction.hashCode();
            int i3 = this.buttonTextRes;
            int i4 = this.icon;
            Integer num = this.iconColor;
            int iHashCode4 = 0;
            if (num == null) {
                int i5 = ColorUtils + 117;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                iHashCode = 0;
            } else {
                iHashCode = num.hashCode();
            }
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO = this.analyticsInfo;
            if (feedbackAnalyticsDataVO != null) {
                int i7 = ColorUtils + 121;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                iHashCode4 = feedbackAnalyticsDataVO.hashCode();
            }
            return (((((((((((i2 * 31) + iHashCode2) * 31) + iHashCode3) * 31) + i3) * 31) + i4) * 31) + iHashCode) * 31) + iHashCode4;
        }

        public final int getTitleRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 77;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = this.titleRes;
            int i6 = i3 + 105;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 60 / 0;
            }
            return i5;
        }

        public final AntifraudProductActionResult getProductAction() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 119;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.productAction;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO
        public final Integer getIconColor() {
            int i = 2 % 2;
            int i2 = ColorUtils + 67;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Integer num = this.iconColor;
            int i4 = i3 + 63;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 25 / 0;
            }
            return num;
        }

        @Override // br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO
        public final int getIcon() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 121;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            int i4 = this.icon;
            int i5 = i2 + 3;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final String getCustomerMessage() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 15;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.customerMessage;
            }
            throw null;
        }

        public final int getButtonTextRes() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 103;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.buttonTextRes;
            int i6 = i2 + 11;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        @Override // br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO
        public final FeedbackAnalyticsDataVO getAnalyticsInfo() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 119;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.analyticsInfo;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof AntifraudValues)) {
                int i2 = ColorUtils + 3;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            AntifraudValues antifraudValues = (AntifraudValues) other;
            if (this.titleRes != antifraudValues.titleRes) {
                int i4 = IsEnabledMessageCompanion + 11;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.customerMessage, antifraudValues.customerMessage)) {
                int i6 = ColorUtils + 23;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (this.productAction != antifraudValues.productAction) {
                return false;
            }
            if (this.buttonTextRes != antifraudValues.buttonTextRes) {
                int i8 = ColorUtils + 121;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                return false;
            }
            if (this.icon != antifraudValues.icon) {
                return false;
            }
            if (Intrinsics.areEqual(this.iconColor, antifraudValues.iconColor)) {
                return Intrinsics.areEqual(this.analyticsInfo, antifraudValues.analyticsInfo);
            }
            int i10 = ColorUtils + 99;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtils + 125;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 85;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return 0;
            }
            throw null;
        }

        public final AntifraudValues copy(int titleRes, String customerMessage, AntifraudProductActionResult productAction, int buttonTextRes, int icon, Integer iconColor, FeedbackAnalyticsDataVO analyticsInfo) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(customerMessage, "");
            Intrinsics.checkNotNullParameter(productAction, "");
            AntifraudValues antifraudValues = new AntifraudValues(titleRes, customerMessage, productAction, buttonTextRes, icon, iconColor, analyticsInfo);
            int i2 = IsEnabledMessageCompanion + 3;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return antifraudValues;
            }
            throw null;
        }

        public final FeedbackAnalyticsDataVO component7() {
            int i = 2 % 2;
            int i2 = ColorUtils + 9;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO = this.analyticsInfo;
            int i5 = i3 + 55;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return feedbackAnalyticsDataVO;
        }

        public final Integer component6() {
            int i = 2 % 2;
            int i2 = ColorUtils + 125;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Integer num = this.iconColor;
            if (i3 != 0) {
                int i4 = 96 / 0;
            }
            return num;
        }

        public final int component5() {
            int i = 2 % 2;
            int i2 = ColorUtils + 121;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.icon;
            }
            throw null;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<AntifraudValues> {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ AntifraudValues[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 69;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                AntifraudValues[] antifraudValuesArrColorUtils = ColorUtils(i);
                int i5 = IsEnabledMessageCompanion + 81;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return antifraudValuesArrColorUtils;
            }

            private static AntifraudValues[] ColorUtils(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 111;
                ColorUtilsCompanion = i3 % 128;
                AntifraudValues[] antifraudValuesArr = new AntifraudValues[i];
                if (i3 % 2 == 0) {
                    return antifraudValuesArr;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ AntifraudValues createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 13;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                AntifraudValues antifraudValuesColorUtilsCompanion = ColorUtilsCompanion(parcel);
                int i4 = IsEnabledMessageCompanion + 43;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return antifraudValuesColorUtilsCompanion;
                }
                throw null;
            }

            private static AntifraudValues ColorUtilsCompanion(Parcel parcel) {
                Integer numValueOf;
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 41;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                int i4 = parcel.readInt();
                String string = parcel.readString();
                AntifraudProductActionResult antifraudProductActionResultValueOf = AntifraudProductActionResult.valueOf(parcel.readString());
                int i5 = parcel.readInt();
                int i6 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    int i7 = IsEnabledMessageCompanion + 93;
                    ColorUtilsCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(parcel.readInt());
                }
                AntifraudValues antifraudValues = new AntifraudValues(i4, string, antifraudProductActionResultValueOf, i5, i6, numValueOf, parcel.readInt() != 0 ? FeedbackAnalyticsDataVO.CREATOR.createFromParcel(parcel) : null);
                int i9 = ColorUtilsCompanion + 111;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                return antifraudValues;
            }
        }

        public final int component4() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 35;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.buttonTextRes;
            int i6 = i2 + 61;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
            }
            throw null;
        }

        public final AntifraudProductActionResult component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 51;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            AntifraudProductActionResult antifraudProductActionResult = this.productAction;
            int i5 = i3 + 93;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return antifraudProductActionResult;
            }
            throw null;
        }

        public final String component2() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 55;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                str = this.customerMessage;
                int i4 = 2 / 0;
            } else {
                str = this.customerMessage;
            }
            int i5 = i2 + 25;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final int component1() {
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtils + 47;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            if (i3 % 2 != 0) {
                i = this.titleRes;
                int i5 = 94 / 0;
            } else {
                i = this.titleRes;
            }
            int i6 = i4 + 81;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return i;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ AntifraudValues copy$default(AntifraudValues antifraudValues, int i, String str, AntifraudProductActionResult antifraudProductActionResult, int i2, int i3, Integer num, FeedbackAnalyticsDataVO feedbackAnalyticsDataVO, int i4, Object obj) {
            int i5;
            int i6;
            FeedbackAnalyticsDataVO feedbackAnalyticsDataVO2;
            int i7 = 2 % 2;
            int i8 = IsEnabledMessageCompanion + 11;
            int i9 = i8 % 128;
            ColorUtils = i9;
            int i10 = (i8 % 2 == 0 || (i4 & 1) == 0) ? i : antifraudValues.titleRes;
            String str2 = (i4 & 2) != 0 ? antifraudValues.customerMessage : str;
            AntifraudProductActionResult antifraudProductActionResult2 = (i4 & 4) != 0 ? antifraudValues.productAction : antifraudProductActionResult;
            if ((i4 & 8) != 0) {
                int i11 = i9 + 7;
                IsEnabledMessageCompanion = i11 % 128;
                if (i11 % 2 != 0) {
                    int i12 = antifraudValues.buttonTextRes;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                i5 = antifraudValues.buttonTextRes;
            } else {
                i5 = i2;
            }
            if ((i4 & 16) != 0) {
                int i13 = IsEnabledMessageCompanion + 93;
                ColorUtils = i13 % 128;
                int i14 = i13 % 2;
                i6 = antifraudValues.icon;
            } else {
                i6 = i3;
            }
            Integer num2 = (i4 & 32) != 0 ? antifraudValues.iconColor : num;
            if ((i4 & 64) != 0) {
                int i15 = IsEnabledMessageCompanion + 117;
                ColorUtils = i15 % 128;
                int i16 = i15 % 2;
                feedbackAnalyticsDataVO2 = antifraudValues.analyticsInfo;
            } else {
                feedbackAnalyticsDataVO2 = feedbackAnalyticsDataVO;
            }
            AntifraudValues antifraudValuesCopy = antifraudValues.copy(i10, str2, antifraudProductActionResult2, i5, i6, num2, feedbackAnalyticsDataVO2);
            int i17 = IsEnabledMessageCompanion + 69;
            ColorUtils = i17 % 128;
            int i18 = i17 % 2;
            return antifraudValuesCopy;
        }

        static {
            int i = ColorUtilsCompanion + 5;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    public NavDirection getNavDirection() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 65;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        NavDirection navDirection = this.navDirection;
        int i5 = i2 + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return navDirection;
    }

    public String getIconResourceName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.iconResourceName;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 53 / 0;
        }
        return str;
    }

    public Integer getIconColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.iconColor;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public int getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public String getDeepLink() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.deepLink;
        }
        throw null;
    }

    public FeedbackAnalyticsDataVO getAnalyticsInfo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 95;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        FeedbackAnalyticsDataVO feedbackAnalyticsDataVO = this.analyticsInfo;
        int i5 = i2 + 9;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return feedbackAnalyticsDataVO;
        }
        throw null;
    }

    public /* synthetic */ FeedbackVO(int i, Integer num, String str, FeedbackAnalyticsDataVO feedbackAnalyticsDataVO, String str2, NavDirection navDirection, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, num, str, feedbackAnalyticsDataVO, str2, navDirection);
    }
}
