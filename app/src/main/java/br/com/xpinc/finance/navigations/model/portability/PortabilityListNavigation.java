package br.com.xpinc.finance.navigations.model.portability;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/portability/PortabilityListNavigation;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Landroid/os/Parcelable;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortabilityListNavigation implements NavDirection, Parcelable {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    public static final PortabilityListNavigation INSTANCE = new PortabilityListNavigation();
    public static final Parcelable.Creator<PortabilityListNavigation> CREATOR = new Creator();

    private PortabilityListNavigation() {
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PortabilityListNavigation> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PortabilityListNavigation[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 111;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            PortabilityListNavigation[] portabilityListNavigationArrFlutterError = FlutterError(i);
            int i5 = FlutterError + 77;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 43 / 0;
            }
            return portabilityListNavigationArrFlutterError;
        }

        private static PortabilityListNavigation[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 19;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            PortabilityListNavigation[] portabilityListNavigationArr = new PortabilityListNavigation[i];
            int i6 = i4 + 95;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return portabilityListNavigationArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PortabilityListNavigation createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 55;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            PortabilityListNavigation portabilityListNavigationFlutterError = FlutterError(parcel);
            int i4 = ColorUtilsCompanion + 101;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return portabilityListNavigationFlutterError;
        }

        private static PortabilityListNavigation FlutterError(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 1;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            parcel.readInt();
            if (i3 != 0) {
                return PortabilityListNavigation.INSTANCE;
            }
            PortabilityListNavigation portabilityListNavigation = PortabilityListNavigation.INSTANCE;
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeInt(1);
        int i4 = ColorUtils + 57;
        IsEnabledMessageCompanion = i4 % 128;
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
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 41;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 20 / 0;
        }
        return 0;
    }

    static {
        int i = FlutterError + 41;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
