package br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.base.CheckoutProductAnalyticsEventBuilder;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/OperationPerformedAnalyticsEventBuilder;", "Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/base/CheckoutProductAnalyticsEventBuilder;", "<init>", "()V", "", "p0", "FlutterError", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/analytics/v4/builders/ecommerce/OperationPerformedAnalyticsEventBuilder;", "ColorUtils", "Landroid/os/Bundle;", "IsEnabledMessage", "()Landroid/os/Bundle;", "", "describeContents", "()I", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "transactionId", "Ljava/lang/String;", FirebaseAnalytics.Param.AFFILIATION}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OperationPerformedAnalyticsEventBuilder extends CheckoutProductAnalyticsEventBuilder {
    public static final Parcelable.Creator<OperationPerformedAnalyticsEventBuilder> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private String affiliation;
    private String transactionId;

    @Override // br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.base.CheckoutProductAnalyticsEventBuilder, br.com.xpinc.mobile.commons.analytics.v4.builders.ecommerce.base.ProductAnalyticsEventBuilder, br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder
    public final /* synthetic */ Bundle FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Bundle bundleIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 123;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return bundleIsEnabledMessage;
    }

    private Bundle IsEnabledMessage() {
        Bundle bundleFlutterError;
        int i = 2 % 2;
        String str = this.transactionId;
        String str2 = this.affiliation;
        Bundle bundle = null;
        if (str != null) {
            int i2 = ColorUtilsCompanion + 63;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                bundle.hashCode();
                throw null;
            }
            if (str2 != null && (bundleFlutterError = super.FlutterError()) != null) {
                bundleFlutterError.putString(FirebaseAnalytics.Param.TRANSACTION_ID, str);
                bundleFlutterError.putString(FirebaseAnalytics.Param.AFFILIATION, str2);
                bundle = bundleFlutterError;
            }
        }
        int i3 = ColorUtilsCompanion + 85;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 1 / 0;
        }
        return bundle;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OperationPerformedAnalyticsEventBuilder> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ OperationPerformedAnalyticsEventBuilder[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 97;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            OperationPerformedAnalyticsEventBuilder[] operationPerformedAnalyticsEventBuilderArrColorUtils = ColorUtils(i);
            int i5 = ColorUtilsCompanion + 25;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 0 / 0;
            }
            return operationPerformedAnalyticsEventBuilderArrColorUtils;
        }

        private static OperationPerformedAnalyticsEventBuilder[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 45;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            OperationPerformedAnalyticsEventBuilder[] operationPerformedAnalyticsEventBuilderArr = new OperationPerformedAnalyticsEventBuilder[i];
            int i6 = i4 + 63;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return operationPerformedAnalyticsEventBuilderArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ OperationPerformedAnalyticsEventBuilder createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 65;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return IsEnabledMessage(parcel);
            }
            IsEnabledMessage(parcel);
            throw null;
        }

        private static OperationPerformedAnalyticsEventBuilder IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            parcel.readInt();
            OperationPerformedAnalyticsEventBuilder operationPerformedAnalyticsEventBuilder = new OperationPerformedAnalyticsEventBuilder();
            int i2 = IsEnabledMessage + 71;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return operationPerformedAnalyticsEventBuilder;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeInt(1);
        int i4 = ColorUtils + 19;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final OperationPerformedAnalyticsEventBuilder FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.transactionId = p0;
        if (i3 == 0) {
            int i4 = 18 / 0;
        }
        int i5 = ColorUtilsCompanion + 85;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return this;
        }
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        ColorUtils = i2 % 128;
        return i2 % 2 == 0 ? 1 : 0;
    }

    public final OperationPerformedAnalyticsEventBuilder ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.affiliation = p0;
        if (i3 == 0) {
            int i4 = 66 / 0;
        }
        int i5 = ColorUtils + 83;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return this;
    }

    static {
        int i = FlutterError + 73;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
