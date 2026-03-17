package br.com.xpinc.finance.navigations.model.portability;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/portability/PortabilityRegisterNavigation;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Landroid/os/Parcelable;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortabilityRegisterNavigation implements NavDirection, Parcelable {
    private static int ColorUtils = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    public static final PortabilityRegisterNavigation INSTANCE = new PortabilityRegisterNavigation();
    public static final Parcelable.Creator<PortabilityRegisterNavigation> CREATOR = new Creator();

    private PortabilityRegisterNavigation() {
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PortabilityRegisterNavigation> {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PortabilityRegisterNavigation[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 35;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            PortabilityRegisterNavigation[] portabilityRegisterNavigationArrFlutterError = FlutterError(i);
            int i5 = IsEnabledMessageCompanion + 43;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return portabilityRegisterNavigationArrFlutterError;
        }

        private static PortabilityRegisterNavigation[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 35;
            IsEnabledMessageCompanion = i3 % 128;
            PortabilityRegisterNavigation[] portabilityRegisterNavigationArr = new PortabilityRegisterNavigation[i];
            if (i3 % 2 != 0) {
                return portabilityRegisterNavigationArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PortabilityRegisterNavigation createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 31;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            PortabilityRegisterNavigation portabilityRegisterNavigationColorUtils = ColorUtils(parcel);
            if (i3 == 0) {
                int i4 = 69 / 0;
            }
            return portabilityRegisterNavigationColorUtils;
        }

        private static PortabilityRegisterNavigation ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 115;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            parcel.readInt();
            PortabilityRegisterNavigation portabilityRegisterNavigation = PortabilityRegisterNavigation.INSTANCE;
            int i4 = FlutterError + 91;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return portabilityRegisterNavigation;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeInt(1);
        int i4 = FlutterError + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 3;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 123;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessage + 27;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 59 / 0;
        }
    }
}
