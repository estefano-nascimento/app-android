package br.com.xpinc.mobile.commons.analytics.v4.builders;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.dynamiclinks.DynamicLink;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\tJ\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0006\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/SelectContentAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/base/AnalyticsEventBuilder;", "<init>", "()V", "", "p0", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/SelectContentAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/SelectContentAnalyticsEventBuilder$ContentType;", "(Lbr/com/xpinc/mobile/commons/analytics/v4/builders/SelectContentAnalyticsEventBuilder$ContentType;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/SelectContentAnalyticsEventBuilder;", "IsEnabledMessageCompanion", "IsEnabledMessage", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "", "describeContents", "()I", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "contentType", "Ljava/lang/String;", "itemId", "itemLabel", "ContentType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectContentAnalyticsEventBuilder extends AnalyticsEventBuilder {
    public static final Parcelable.Creator<SelectContentAnalyticsEventBuilder> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private String contentType;
    private String itemId;
    private String itemLabel;

    @Override // br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder
    public final /* synthetic */ Bundle FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            throw null;
        }
        Bundle bundleColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ColorUtilsCompanion + 107;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return bundleColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    public final SelectContentAnalyticsEventBuilder ColorUtilsCompanion(ContentType p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.contentType = p0.IsEnabledMessageCompanion();
        int i4 = ColorUtils + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return this;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Bundle ColorUtilsCompanion() {
        int i = 2 % 2;
        String str = this.contentType;
        String str2 = this.itemId;
        String str3 = this.itemLabel;
        Object obj = null;
        if (str == null || str2 == null) {
            return null;
        }
        int i2 = ColorUtils;
        int i3 = i2 + 7;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (str3 == null) {
            return null;
        }
        int i5 = i2 + 33;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            super.FlutterError();
            obj.hashCode();
            throw null;
        }
        Bundle bundleFlutterError = super.FlutterError();
        if (bundleFlutterError == null) {
            return null;
        }
        int i6 = ColorUtils + 67;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            bundleFlutterError.putString(FirebaseAnalytics.Param.CONTENT_TYPE, str);
            bundleFlutterError.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
            bundleFlutterError.putString("item_label", str3);
            int i7 = 86 / 0;
        } else {
            bundleFlutterError.putString(FirebaseAnalytics.Param.CONTENT_TYPE, str);
            bundleFlutterError.putString(FirebaseAnalytics.Param.ITEM_ID, str2);
            bundleFlutterError.putString("item_label", str3);
        }
        return bundleFlutterError;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\u000bj\u0002\b\fj\u0002\b\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/SelectContentAnalyticsEventBuilder$ContentType;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "ToggleMessage", "Ljava/lang/String;", "IsEnabledMessageCompanion", "()Ljava/lang/String;", "ColorUtilsCompanion", "FlutterError", "ColorUtils", "WakelockPlusApiCompanion", "IsEnabledMessage", "WakelockPlusApi"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ContentType {
        private static int ArtificialStackFrames = 0;
        private static final /* synthetic */ EnumEntries Messages_gKt;
        private static final /* synthetic */ ContentType[] ToggleMessageCompanion;
        private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
        private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
        private static int WakelockPlusApiCompanioncodec2 = 1;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        private final String ColorUtilsCompanion;
        public static final ContentType FlutterError = new ContentType("ICON", 0, "icon");
        public static final ContentType ColorUtils = new ContentType("LINK", 1, DynamicLink.Builder.KEY_LINK);
        public static final ContentType ColorUtilsCompanion = new ContentType("BUTTON", 2, "button");
        public static final ContentType WakelockPlusApiCompanion = new ContentType("TAG", 3, "tag");
        public static final ContentType IsEnabledMessage = new ContentType("CARD", 4, "card");
        public static final ContentType WakelockPlusApi = new ContentType("TAB", 5, "tab");
        public static final ContentType IsEnabledMessageCompanion = new ContentType("CELL", 6, "cell");

        private ContentType(String str, int i, String str2) {
            this.ColorUtilsCompanion = str2;
        }

        static {
            ContentType[] contentTypeArrColorUtilsCompanion = ColorUtilsCompanion();
            ToggleMessageCompanion = contentTypeArrColorUtilsCompanion;
            Messages_gKt = EnumEntriesKt.enumEntries(contentTypeArrColorUtilsCompanion);
            int i = ArtificialStackFrames + 119;
            WakelockPlusApiCompanioncodec2 = i % 128;
            int i2 = i % 2;
        }

        public static ContentType valueOf(String str) {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 != 0) {
                return (ContentType) Enum.valueOf(ContentType.class, str);
            }
            int i3 = 76 / 0;
            return (ContentType) Enum.valueOf(ContentType.class, str);
        }

        public static ContentType[] values() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 85;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
            ContentType[] contentTypeArr = (ContentType[]) ToggleMessageCompanion.clone();
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 73;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            if (i4 % 2 == 0) {
                return contentTypeArr;
            }
            throw null;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 111;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            String str = this.ColorUtilsCompanion;
            if (i3 == 0) {
                int i4 = 51 / 0;
            }
            return str;
        }

        private static final /* synthetic */ ContentType[] ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1;
            int i3 = i2 + 113;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            ContentType[] contentTypeArr = {FlutterError, ColorUtils, ColorUtilsCompanion, WakelockPlusApiCompanion, IsEnabledMessage, WakelockPlusApi, IsEnabledMessageCompanion};
            int i5 = i2 + 73;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            return contentTypeArr;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SelectContentAnalyticsEventBuilder> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SelectContentAnalyticsEventBuilder[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 21;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            SelectContentAnalyticsEventBuilder[] selectContentAnalyticsEventBuilderArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            if (i4 != 0) {
                int i5 = 97 / 0;
            }
            int i6 = IsEnabledMessage + 109;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 62 / 0;
            }
            return selectContentAnalyticsEventBuilderArrIsEnabledMessageCompanion;
        }

        private static SelectContentAnalyticsEventBuilder[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 125;
            IsEnabledMessage = i3 % 128;
            SelectContentAnalyticsEventBuilder[] selectContentAnalyticsEventBuilderArr = new SelectContentAnalyticsEventBuilder[i];
            if (i3 % 2 == 0) {
                return selectContentAnalyticsEventBuilderArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SelectContentAnalyticsEventBuilder createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 75;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return FlutterError(parcel);
            }
            FlutterError(parcel);
            throw null;
        }

        private static SelectContentAnalyticsEventBuilder FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            parcel.readInt();
            SelectContentAnalyticsEventBuilder selectContentAnalyticsEventBuilder = new SelectContentAnalyticsEventBuilder();
            int i2 = ColorUtils + 49;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return selectContentAnalyticsEventBuilder;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeInt(1);
        int i4 = ColorUtilsCompanion + 53;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final SelectContentAnalyticsEventBuilder IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.itemLabel = p0;
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
        return this;
    }

    public final SelectContentAnalyticsEventBuilder IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.itemId = p0;
        int i4 = ColorUtilsCompanion + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return this;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 35;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final SelectContentAnalyticsEventBuilder ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.contentType = p0;
        int i4 = ColorUtilsCompanion + 109;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    static {
        int i = FlutterError + 93;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
