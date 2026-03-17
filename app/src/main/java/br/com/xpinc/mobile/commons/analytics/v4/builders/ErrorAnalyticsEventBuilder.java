package br.com.xpinc.mobile.commons.analytics.v4.builders;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ErrorAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/base/AnalyticsEventBuilder;", "<init>", "()V", "", "p0", "ColorUtils", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ErrorAnalyticsEventBuilder;", "FlutterError", "ColorUtilsCompanion", "Landroid/os/Bundle;", "IsEnabledMessageCompanion", "()Landroid/os/Bundle;", "", "describeContents", "()I", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "errorMessage", "Ljava/lang/String;", "errorType", "screenName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ErrorAnalyticsEventBuilder extends AnalyticsEventBuilder {
    public static final Parcelable.Creator<ErrorAnalyticsEventBuilder> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private String errorMessage;
    private String errorType;
    private String screenName;

    @Override // br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder
    public final /* synthetic */ Bundle FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Bundle bundleIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return bundleIsEnabledMessageCompanion;
    }

    private Bundle IsEnabledMessageCompanion() {
        Bundle bundleFlutterError;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        Bundle bundle = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.errorMessage;
        if (str != null && (bundleFlutterError = super.FlutterError()) != null) {
            bundleFlutterError.putString("mensagem_erro", str);
            String str2 = this.errorType;
            if (str2 != null) {
                bundleFlutterError.putString("tipo_erro", str2);
            }
            String str3 = this.screenName;
            if (str3 != null) {
                int i3 = IsEnabledMessageCompanion + 95;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                bundleFlutterError.putString(FirebaseAnalytics.Param.SCREEN_NAME, str3);
            }
            bundle = bundleFlutterError;
        }
        int i5 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 94 / 0;
        }
        return bundle;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ErrorAnalyticsEventBuilder> {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ErrorAnalyticsEventBuilder[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 91;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            ErrorAnalyticsEventBuilder[] errorAnalyticsEventBuilderArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return errorAnalyticsEventBuilderArrColorUtilsCompanion;
        }

        private static ErrorAnalyticsEventBuilder[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 71;
            IsEnabledMessage = i3 % 128;
            ErrorAnalyticsEventBuilder[] errorAnalyticsEventBuilderArr = new ErrorAnalyticsEventBuilder[i];
            if (i3 % 2 != 0) {
                return errorAnalyticsEventBuilderArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ ErrorAnalyticsEventBuilder createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 51;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            ErrorAnalyticsEventBuilder errorAnalyticsEventBuilderColorUtils = ColorUtils(parcel);
            if (i3 != 0) {
                int i4 = 83 / 0;
            }
            int i5 = IsEnabledMessage + 89;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return errorAnalyticsEventBuilderColorUtils;
        }

        private static ErrorAnalyticsEventBuilder ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            parcel.readInt();
            ErrorAnalyticsEventBuilder errorAnalyticsEventBuilder = new ErrorAnalyticsEventBuilder();
            int i2 = IsEnabledMessageCompanion + 17;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return errorAnalyticsEventBuilder;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeInt(1);
    }

    public final ErrorAnalyticsEventBuilder ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.screenName = p0;
        int i4 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return this;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ErrorAnalyticsEventBuilder FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.errorType = p0;
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    public final ErrorAnalyticsEventBuilder ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.errorMessage = p0;
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    static {
        int i = ColorUtilsCompanion + 109;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
