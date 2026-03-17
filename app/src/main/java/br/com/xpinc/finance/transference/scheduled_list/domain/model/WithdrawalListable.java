package br.com.xpinc.finance.transference.scheduled_list.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/WithdrawalListable;", "Landroid/os/Parcelable;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class WithdrawalListable implements Parcelable {
    public static final Parcelable.Creator<WithdrawalListable> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<WithdrawalListable> {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ WithdrawalListable[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 65;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return FlutterError(i);
            }
            FlutterError(i);
            throw null;
        }

        private static WithdrawalListable[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 85;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            WithdrawalListable[] withdrawalListableArr = new WithdrawalListable[i];
            int i6 = i4 + 3;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return withdrawalListableArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ WithdrawalListable createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 51;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            WithdrawalListable withdrawalListableColorUtilsCompanion = ColorUtilsCompanion(parcel);
            if (i3 != 0) {
                int i4 = 73 / 0;
            }
            return withdrawalListableColorUtilsCompanion;
        }

        private static WithdrawalListable ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            parcel.readInt();
            WithdrawalListable withdrawalListable = new WithdrawalListable();
            int i2 = IsEnabledMessageCompanion + 91;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 10 / 0;
            }
            return withdrawalListable;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeInt(1);
        int i4 = IsEnabledMessageCompanion + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessageCompanion = i2 % 128;
        return i2 % 2 == 0 ? 1 : 0;
    }

    static {
        int i = ColorUtilsCompanion + 9;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
