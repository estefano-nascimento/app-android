package br.com.xpinc.finance.navigations.model.directdebit.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitFlow;", "Landroid/os/Parcelable;", "Cancel", "Suspend", "Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitFlow$Cancel;", "Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitFlow$Suspend;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DirectDebitFlow extends Parcelable {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitFlow$Cancel;", "Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitFlow;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Cancel implements DirectDebitFlow {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private static int IsEnabledMessageCompanion;
        public static final Cancel INSTANCE = new Cancel();
        public static final Parcelable.Creator<Cancel> CREATOR = new Creator();

        private Cancel() {
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Cancel> {
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Cancel[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 1;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Cancel[] cancelArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
                int i5 = ColorUtils + 77;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return cancelArrIsEnabledMessageCompanion;
            }

            private static Cancel[] IsEnabledMessageCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 35;
                ColorUtils = i3 % 128;
                Cancel[] cancelArr = new Cancel[i];
                if (i3 % 2 != 0) {
                    int i4 = 9 / 0;
                }
                return cancelArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Cancel createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 39;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Cancel cancelIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
                int i4 = ColorUtils + 51;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return cancelIsEnabledMessageCompanion;
                }
                throw null;
            }

            private static Cancel IsEnabledMessageCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 39;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                Cancel cancel = Cancel.INSTANCE;
                int i4 = IsEnabledMessage + 19;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return cancel;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 37;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = IsEnabledMessage + 1;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 85;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2 != 0 ? 1 : 0;
            int i5 = i2 + 35;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        static {
            int i = IsEnabledMessageCompanion + 91;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitFlow$Suspend;", "Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitFlow;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Suspend implements DirectDebitFlow {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        public static final Suspend INSTANCE = new Suspend();
        public static final Parcelable.Creator<Suspend> CREATOR = new Creator();

        private Suspend() {
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Suspend> {
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Suspend[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 27;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return IsEnabledMessage(i);
                }
                IsEnabledMessage(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static Suspend[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion;
                int i4 = i3 + 97;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                Suspend[] suspendArr = new Suspend[i];
                int i6 = i3 + 107;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 89 / 0;
                }
                return suspendArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Suspend createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 41;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Suspend suspendColorUtilsCompanion = ColorUtilsCompanion(parcel);
                if (i3 == 0) {
                    int i4 = 52 / 0;
                }
                int i5 = IsEnabledMessageCompanion + 31;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return suspendColorUtilsCompanion;
            }

            private static Suspend ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 43;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                Suspend suspend = Suspend.INSTANCE;
                int i4 = IsEnabledMessage + 97;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return suspend;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 109;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = IsEnabledMessageCompanion + 23;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 119;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 17;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        static {
            int i = ColorUtilsCompanion + 107;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }
}
