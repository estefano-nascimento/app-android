package br.com.xpinc.finance.navigations.model.directdebit;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/directdebit/DirectDebitLandingNavigation;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Landroid/os/Parcelable;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DirectDebitLandingNavigation implements NavDirection, Parcelable {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public static final DirectDebitLandingNavigation INSTANCE = new DirectDebitLandingNavigation();
    public static final Parcelable.Creator<DirectDebitLandingNavigation> CREATOR = new Creator();

    private DirectDebitLandingNavigation() {
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DirectDebitLandingNavigation> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DirectDebitLandingNavigation[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 71;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            DirectDebitLandingNavigation[] directDebitLandingNavigationArrColorUtils = ColorUtils(i);
            int i5 = ColorUtilsCompanion + 55;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return directDebitLandingNavigationArrColorUtils;
        }

        private static DirectDebitLandingNavigation[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 33;
            int i4 = i3 % 128;
            FlutterError = i4;
            DirectDebitLandingNavigation[] directDebitLandingNavigationArr = new DirectDebitLandingNavigation[i];
            if (i3 % 2 != 0) {
                throw null;
            }
            int i5 = i4 + 121;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return directDebitLandingNavigationArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DirectDebitLandingNavigation createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 39;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                IsEnabledMessage(parcel);
                throw null;
            }
            DirectDebitLandingNavigation directDebitLandingNavigationIsEnabledMessage = IsEnabledMessage(parcel);
            int i3 = FlutterError + 29;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return directDebitLandingNavigationIsEnabledMessage;
        }

        private static DirectDebitLandingNavigation IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            parcel.readInt();
            DirectDebitLandingNavigation directDebitLandingNavigation = DirectDebitLandingNavigation.INSTANCE;
            int i4 = ColorUtilsCompanion + 27;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return directDebitLandingNavigation;
            }
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeInt(1);
        int i4 = ColorUtils + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 95;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 125;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
