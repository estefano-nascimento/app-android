package br.com.xpinc.mobile.commons.analytics.v4.builders;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import io.flutter.plugins.firebase.analytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\b\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/LoginAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/base/AnalyticsEventBuilder;", "<init>", "()V", "", "p0", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/LoginAnalyticsEventBuilder;", "ColorUtilsCompanion", "FlutterError", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "", "describeContents", "()I", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "method", "Ljava/lang/String;", Constants.USER_ID, "hashId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LoginAnalyticsEventBuilder extends AnalyticsEventBuilder {
    public static final Parcelable.Creator<LoginAnalyticsEventBuilder> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private String hashId;
    private String method;
    private String userId;

    @Override // br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder
    public final /* synthetic */ Bundle FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Bundle bundleColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return bundleColorUtilsCompanion;
        }
        throw null;
    }

    private Bundle ColorUtilsCompanion() {
        Bundle bundleFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.method;
        String str2 = this.hashId;
        if (str == null) {
            return null;
        }
        int i4 = i2 + 93;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        if (str2 == null || (bundleFlutterError = super.FlutterError()) == null) {
            return null;
        }
        bundleFlutterError.putString("method", str);
        String str3 = this.userId;
        if (str3 != null) {
            int i5 = IsEnabledMessageCompanion + 109;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                bundleFlutterError.putString("user_id", str3);
                obj.hashCode();
                throw null;
            }
            bundleFlutterError.putString("user_id", str3);
            int i6 = ColorUtils + 55;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        bundleFlutterError.putString("hash_id", str2);
        return bundleFlutterError;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<LoginAnalyticsEventBuilder> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LoginAnalyticsEventBuilder[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 113;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            LoginAnalyticsEventBuilder[] loginAnalyticsEventBuilderArrColorUtils = ColorUtils(i);
            int i5 = IsEnabledMessageCompanion + 47;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return loginAnalyticsEventBuilderArrColorUtils;
        }

        private static LoginAnalyticsEventBuilder[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 3;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            LoginAnalyticsEventBuilder[] loginAnalyticsEventBuilderArr = new LoginAnalyticsEventBuilder[i];
            int i6 = i3 + 95;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return loginAnalyticsEventBuilderArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ LoginAnalyticsEventBuilder createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 67;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return ColorUtils(parcel);
            }
            ColorUtils(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static LoginAnalyticsEventBuilder ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            parcel.readInt();
            LoginAnalyticsEventBuilder loginAnalyticsEventBuilder = new LoginAnalyticsEventBuilder();
            int i2 = ColorUtilsCompanion + 55;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return loginAnalyticsEventBuilder;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeInt(1);
        int i4 = IsEnabledMessageCompanion + 11;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final LoginAnalyticsEventBuilder ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.userId = p0;
        int i4 = ColorUtils + 35;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return this;
    }

    public final LoginAnalyticsEventBuilder IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.method = p0;
        int i4 = ColorUtils + 19;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return this;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final LoginAnalyticsEventBuilder FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.hashId = p0;
        if (i3 == 0) {
            return this;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    static {
        int i = IsEnabledMessage + 121;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
