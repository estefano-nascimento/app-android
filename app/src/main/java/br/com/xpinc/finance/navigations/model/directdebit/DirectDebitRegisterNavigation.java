package br.com.xpinc.finance.navigations.model.directdebit;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/directdebit/DirectDebitRegisterNavigation;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Landroid/os/Parcelable;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DirectDebitRegisterNavigation implements NavDirection, Parcelable {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    public static final DirectDebitRegisterNavigation INSTANCE = new DirectDebitRegisterNavigation();
    public static final Parcelable.Creator<DirectDebitRegisterNavigation> CREATOR = new Creator();

    private DirectDebitRegisterNavigation() {
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DirectDebitRegisterNavigation> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DirectDebitRegisterNavigation[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 27;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            DirectDebitRegisterNavigation[] directDebitRegisterNavigationArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = FlutterError + 105;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return directDebitRegisterNavigationArrIsEnabledMessageCompanion;
            }
            throw null;
        }

        private static DirectDebitRegisterNavigation[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 19;
            ColorUtilsCompanion = i3 % 128;
            DirectDebitRegisterNavigation[] directDebitRegisterNavigationArr = new DirectDebitRegisterNavigation[i];
            if (i3 % 2 != 0) {
                return directDebitRegisterNavigationArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DirectDebitRegisterNavigation createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 57;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                FlutterError(parcel);
                throw null;
            }
            DirectDebitRegisterNavigation directDebitRegisterNavigationFlutterError = FlutterError(parcel);
            int i3 = FlutterError + 33;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return directDebitRegisterNavigationFlutterError;
        }

        private static DirectDebitRegisterNavigation FlutterError(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 117;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            parcel.readInt();
            DirectDebitRegisterNavigation directDebitRegisterNavigation = DirectDebitRegisterNavigation.INSTANCE;
            if (i3 == 0) {
                int i4 = 97 / 0;
            }
            return directDebitRegisterNavigation;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeInt(1);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    static {
        int i = ColorUtilsCompanion + 105;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
