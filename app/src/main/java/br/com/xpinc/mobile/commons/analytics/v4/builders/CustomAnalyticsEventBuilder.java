package br.com.xpinc.mobile.commons.analytics.v4.builders;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/CustomAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/base/AnalyticsEventBuilder;", "<init>", "()V", "Landroid/os/Bundle;", "IsEnabledMessage", "()Landroid/os/Bundle;", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CustomAnalyticsEventBuilder extends AnalyticsEventBuilder {
    public static final Parcelable.Creator<CustomAnalyticsEventBuilder> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder
    public final /* synthetic */ Bundle FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Bundle bundleIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 23;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return bundleIsEnabledMessage;
    }

    private Bundle IsEnabledMessage() {
        Bundle bundleFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            bundleFlutterError = super.FlutterError();
            int i3 = 39 / 0;
        } else {
            bundleFlutterError = super.FlutterError();
        }
        int i4 = ColorUtils + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return bundleFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CustomAnalyticsEventBuilder> {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CustomAnalyticsEventBuilder[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 87;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                IsEnabledMessageCompanion(i);
                throw null;
            }
            CustomAnalyticsEventBuilder[] customAnalyticsEventBuilderArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i4 = ColorUtilsCompanion + 33;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 4 / 0;
            }
            return customAnalyticsEventBuilderArrIsEnabledMessageCompanion;
        }

        private static CustomAnalyticsEventBuilder[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 61;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            CustomAnalyticsEventBuilder[] customAnalyticsEventBuilderArr = new CustomAnalyticsEventBuilder[i];
            int i6 = i4 + 97;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return customAnalyticsEventBuilderArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CustomAnalyticsEventBuilder createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 27;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            CustomAnalyticsEventBuilder customAnalyticsEventBuilderColorUtils = ColorUtils(parcel);
            int i4 = ColorUtilsCompanion + 35;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return customAnalyticsEventBuilderColorUtils;
        }

        private static CustomAnalyticsEventBuilder ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            parcel.readInt();
            CustomAnalyticsEventBuilder customAnalyticsEventBuilder = new CustomAnalyticsEventBuilder();
            int i2 = ColorUtils + 51;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return customAnalyticsEventBuilder;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeInt(1);
        int i4 = FlutterError + 39;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 47;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 71;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
