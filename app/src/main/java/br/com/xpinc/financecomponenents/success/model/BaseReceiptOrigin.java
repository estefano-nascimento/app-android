package br.com.xpinc.financecomponenents.success.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/BaseReceiptOrigin;", "Landroid/os/Parcelable;", "<init>", "()V", "FromPaymentSlip", "FromPaymentSchedule", "FromPaymentReceipt", "Lbr/com/xpinc/financecomponenents/success/model/BaseReceiptOrigin$FromPaymentReceipt;", "Lbr/com/xpinc/financecomponenents/success/model/BaseReceiptOrigin$FromPaymentSchedule;", "Lbr/com/xpinc/financecomponenents/success/model/BaseReceiptOrigin$FromPaymentSlip;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseReceiptOrigin implements Parcelable {
    private BaseReceiptOrigin() {
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/BaseReceiptOrigin$FromPaymentSlip;", "Lbr/com/xpinc/financecomponenents/success/model/BaseReceiptOrigin;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FromPaymentSlip extends BaseReceiptOrigin {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion = 1;
        public static final FromPaymentSlip INSTANCE = new FromPaymentSlip();
        public static final Parcelable.Creator<FromPaymentSlip> CREATOR = new Creator();

        private FromPaymentSlip() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FromPaymentSlip> {
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FromPaymentSlip[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 123;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return IsEnabledMessage(i);
                }
                IsEnabledMessage(i);
                throw null;
            }

            private static FromPaymentSlip[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils;
                int i4 = i3 + 87;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                FromPaymentSlip[] fromPaymentSlipArr = new FromPaymentSlip[i];
                int i6 = i3 + 101;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 74 / 0;
                }
                return fromPaymentSlipArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FromPaymentSlip createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 121;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                FromPaymentSlip fromPaymentSlipColorUtilsCompanion = ColorUtilsCompanion(parcel);
                int i4 = IsEnabledMessageCompanion + 25;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return fromPaymentSlipColorUtilsCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static FromPaymentSlip ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 3;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                FromPaymentSlip fromPaymentSlip = FromPaymentSlip.INSTANCE;
                if (i3 == 0) {
                    return fromPaymentSlip;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 19;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = ColorUtilsCompanion + 117;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 103;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 83;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 36 / 0;
            }
            return 0;
        }

        static {
            int i = FlutterError + 43;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/BaseReceiptOrigin$FromPaymentSchedule;", "Lbr/com/xpinc/financecomponenents/success/model/BaseReceiptOrigin;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FromPaymentSchedule extends BaseReceiptOrigin {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        public static final FromPaymentSchedule INSTANCE = new FromPaymentSchedule();
        public static final Parcelable.Creator<FromPaymentSchedule> CREATOR = new Creator();

        private FromPaymentSchedule() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FromPaymentSchedule> {
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FromPaymentSchedule[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 95;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                FromPaymentSchedule[] fromPaymentScheduleArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
                if (i4 != 0) {
                    int i5 = 82 / 0;
                }
                return fromPaymentScheduleArrIsEnabledMessageCompanion;
            }

            private static FromPaymentSchedule[] IsEnabledMessageCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion;
                int i4 = i3 + 87;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                FromPaymentSchedule[] fromPaymentScheduleArr = new FromPaymentSchedule[i];
                int i6 = i3 + 105;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return fromPaymentScheduleArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FromPaymentSchedule createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 75;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return IsEnabledMessageCompanion(parcel);
                }
                IsEnabledMessageCompanion(parcel);
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static FromPaymentSchedule IsEnabledMessageCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 67;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                FromPaymentSchedule fromPaymentSchedule = FromPaymentSchedule.INSTANCE;
                int i4 = ColorUtils + 47;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return fromPaymentSchedule;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 91;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(i3 != 0 ? 0 : 1);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 17;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }

        static {
            int i = FlutterError + 67;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/BaseReceiptOrigin$FromPaymentReceipt;", "Lbr/com/xpinc/financecomponenents/success/model/BaseReceiptOrigin;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FromPaymentReceipt extends BaseReceiptOrigin {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        public static final FromPaymentReceipt INSTANCE = new FromPaymentReceipt();
        public static final Parcelable.Creator<FromPaymentReceipt> CREATOR = new Creator();

        private FromPaymentReceipt() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FromPaymentReceipt> {
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FromPaymentReceipt[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 11;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                FromPaymentReceipt[] fromPaymentReceiptArrColorUtils = ColorUtils(i);
                int i5 = FlutterError + 37;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return fromPaymentReceiptArrColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static FromPaymentReceipt[] ColorUtils(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 109;
                IsEnabledMessage = i3 % 128;
                FromPaymentReceipt[] fromPaymentReceiptArr = new FromPaymentReceipt[i];
                if (i3 % 2 != 0) {
                    return fromPaymentReceiptArr;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FromPaymentReceipt createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 47;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    ColorUtils(parcel);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                FromPaymentReceipt fromPaymentReceiptColorUtils = ColorUtils(parcel);
                int i3 = IsEnabledMessage + 57;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return fromPaymentReceiptColorUtils;
            }

            private static FromPaymentReceipt ColorUtils(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 107;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                FromPaymentReceipt fromPaymentReceipt = FromPaymentReceipt.INSTANCE;
                int i4 = FlutterError + 33;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return fromPaymentReceipt;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 75;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = IsEnabledMessage + 79;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 45;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 == 0 ? 1 : 0;
        }

        static {
            int i = FlutterError + 51;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    public /* synthetic */ BaseReceiptOrigin(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
