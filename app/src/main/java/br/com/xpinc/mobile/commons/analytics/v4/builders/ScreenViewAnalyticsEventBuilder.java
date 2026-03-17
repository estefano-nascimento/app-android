package br.com.xpinc.mobile.commons.analytics.v4.builders;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\fJ\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0006\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ScreenViewAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/base/AnalyticsEventBuilder;", "<init>", "()V", "", "p0", "IsEnabledMessage", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ScreenViewAnalyticsEventBuilder;", "Landroid/app/Activity;", "FlutterError", "(Landroid/app/Activity;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ScreenViewAnalyticsEventBuilder;", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ScreenViewAnalyticsEventBuilder;", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "", "describeContents", "()I", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "screenName", "Ljava/lang/String;", "screenClass", "productFlow"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScreenViewAnalyticsEventBuilder extends AnalyticsEventBuilder {
    public static final Parcelable.Creator<ScreenViewAnalyticsEventBuilder> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private String productFlow;
    private String screenClass;
    private String screenName;

    @Override // br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder
    public final /* synthetic */ Bundle FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Bundle bundleIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return bundleIsEnabledMessage;
        }
        throw null;
    }

    public final ScreenViewAnalyticsEventBuilder FlutterError(Activity p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.screenClass = p0.getClass().getSimpleName();
        int i4 = FlutterError + 61;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    public final ScreenViewAnalyticsEventBuilder FlutterError(Fragment p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.screenClass = p0.getClass().getSimpleName();
            return this;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.screenClass = p0.getClass().getSimpleName();
        throw null;
    }

    private Bundle IsEnabledMessage() {
        Bundle bundleFlutterError;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.screenName;
        String str2 = this.screenClass;
        Bundle bundle = null;
        if (str != null) {
            int i5 = i3 + 11;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                bundle.hashCode();
                throw null;
            }
            if (str2 != null && (bundleFlutterError = super.FlutterError()) != null) {
                int i6 = IsEnabledMessage + 5;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                bundleFlutterError.putString(FirebaseAnalytics.Param.SCREEN_NAME, str);
                bundleFlutterError.putString(FirebaseAnalytics.Param.SCREEN_CLASS, str2);
                String str3 = this.productFlow;
                if (str3 != null) {
                    bundleFlutterError.putString("product_flow", str3);
                }
                bundle = bundleFlutterError;
            }
        }
        int i8 = FlutterError + 105;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return bundle;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ScreenViewAnalyticsEventBuilder> {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ScreenViewAnalyticsEventBuilder[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 17;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            ScreenViewAnalyticsEventBuilder[] screenViewAnalyticsEventBuilderArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = ColorUtilsCompanion + 125;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return screenViewAnalyticsEventBuilderArrIsEnabledMessageCompanion;
        }

        private static ScreenViewAnalyticsEventBuilder[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 13;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            ScreenViewAnalyticsEventBuilder[] screenViewAnalyticsEventBuilderArr = new ScreenViewAnalyticsEventBuilder[i];
            int i6 = i4 + 91;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return screenViewAnalyticsEventBuilderArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ScreenViewAnalyticsEventBuilder createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 71;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilderFlutterError = FlutterError(parcel);
            if (i3 != 0) {
                int i4 = 82 / 0;
            }
            return screenViewAnalyticsEventBuilderFlutterError;
        }

        private static ScreenViewAnalyticsEventBuilder FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            parcel.readInt();
            ScreenViewAnalyticsEventBuilder screenViewAnalyticsEventBuilder = new ScreenViewAnalyticsEventBuilder();
            int i2 = ColorUtilsCompanion + 67;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return screenViewAnalyticsEventBuilder;
            }
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeInt(1);
        int i4 = FlutterError + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final ScreenViewAnalyticsEventBuilder IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.screenName = p0;
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 65;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    public final ScreenViewAnalyticsEventBuilder FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.screenClass = p0;
        if (i3 != 0) {
            int i4 = 8 / 0;
        }
        return this;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    static {
        int i = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
