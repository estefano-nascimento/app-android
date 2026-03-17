package br.com.xpinc.financecomponenents.success.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.financecomponenents.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0006\u000b\f\r\u000e\u000f\u0010B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\t\u0082\u0001\u0006\u0011\u0012\u0013\u0014\u0015\u0016"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon;", "Landroid/os/Parcelable;", "", "iconRes", "themeRes", "<init>", "(II)V", "I", "getIconRes", "()I", "getThemeRes", "Check", "PayedCircle", "Alert", "AlertOutlined", "Clock", "Close", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon$Alert;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon$AlertOutlined;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon$Check;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon$Clock;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon$Close;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon$PayedCircle;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ReceiptVOStatusIcon implements Parcelable {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final int iconRes;
    private final int themeRes;

    private ReceiptVOStatusIcon(int i, int i2) {
        this.iconRes = i;
        this.themeRes = i2;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon$Check;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Check extends ReceiptVOStatusIcon {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion = 1;
        public static final Check INSTANCE = new Check();
        public static final Parcelable.Creator<Check> CREATOR = new Creator();

        private Check() {
            super(R.drawable.WakelockPlusApiCodec, R.style.ColorUtilsCompanion, null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Check> {
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Check[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 57;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Check[] checkArrColorUtils = ColorUtils(i);
                int i5 = ColorUtils + 63;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return checkArrColorUtils;
                }
                throw null;
            }

            private static Check[] ColorUtils(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 25;
                int i4 = i3 % 128;
                ColorUtils = i4;
                int i5 = i3 % 2;
                Check[] checkArr = new Check[i];
                int i6 = i4 + 13;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 96 / 0;
                }
                return checkArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Check createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 73;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Check checkFlutterError = FlutterError(parcel);
                if (i3 == 0) {
                    int i4 = 16 / 0;
                }
                return checkFlutterError;
            }

            private static Check FlutterError(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 109;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                if (i3 == 0) {
                    return Check.INSTANCE;
                }
                Check check = Check.INSTANCE;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 37;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = ColorUtilsCompanion + 111;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 65;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0 ? 1 : 0;
        }

        static {
            int i = ColorUtils + 91;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon$PayedCircle;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class PayedCircle extends ReceiptVOStatusIcon {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        public static final PayedCircle INSTANCE = new PayedCircle();
        public static final Parcelable.Creator<PayedCircle> CREATOR = new Creator();

        private PayedCircle() {
            super(R.drawable._BOUNDARY, R.style.ToggleMessageCompanion, null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<PayedCircle> {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ PayedCircle[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 85;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                PayedCircle[] payedCircleArrColorUtilsCompanion = ColorUtilsCompanion(i);
                int i5 = ColorUtilsCompanion + 17;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return payedCircleArrColorUtilsCompanion;
            }

            private static PayedCircle[] ColorUtilsCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 37;
                int i4 = i3 % 128;
                ColorUtilsCompanion = i4;
                PayedCircle[] payedCircleArr = new PayedCircle[i];
                if (i3 % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i5 = i4 + 53;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return payedCircleArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ PayedCircle createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 77;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                PayedCircle payedCircleFlutterError = FlutterError(parcel);
                int i4 = IsEnabledMessage + 45;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 17 / 0;
                }
                return payedCircleFlutterError;
            }

            private static PayedCircle FlutterError(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 31;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                PayedCircle payedCircle = PayedCircle.INSTANCE;
                int i4 = ColorUtilsCompanion + 67;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return payedCircle;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtils + 81;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = ColorUtils + 111;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 59;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return 0;
        }

        static {
            int i = IsEnabledMessage + 9;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon$Alert;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Alert extends ReceiptVOStatusIcon {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        public static final Alert INSTANCE = new Alert();
        public static final Parcelable.Creator<Alert> CREATOR = new Creator();

        private Alert() {
            super(R.drawable.WakelockPlusApiCompanion, R.style.ToggleMessageCompanion, null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Alert> {
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Alert[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 117;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return ColorUtilsCompanion(i);
                }
                ColorUtilsCompanion(i);
                throw null;
            }

            private static Alert[] ColorUtilsCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 59;
                int i4 = i3 % 128;
                IsEnabledMessageCompanion = i4;
                int i5 = i3 % 2;
                Alert[] alertArr = new Alert[i];
                int i6 = i4 + 11;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return alertArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Alert createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 11;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Alert alertIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
                int i4 = FlutterError + 47;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return alertIsEnabledMessageCompanion;
                }
                throw null;
            }

            private static Alert IsEnabledMessageCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 7;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                if (i3 != 0) {
                    return Alert.INSTANCE;
                }
                Alert alert = Alert.INSTANCE;
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtils + 45;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = ColorUtils + 97;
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
            int i2 = ColorUtils;
            int i3 = i2 + 45;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 43;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 55 / 0;
            }
            return 0;
        }

        static {
            int i = FlutterError + 65;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon$AlertOutlined;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AlertOutlined extends ReceiptVOStatusIcon {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private static int IsEnabledMessageCompanion;
        public static final AlertOutlined INSTANCE = new AlertOutlined();
        public static final Parcelable.Creator<AlertOutlined> CREATOR = new Creator();

        private AlertOutlined() {
            super(R.drawable.ToggleMessage, R.style.ToggleMessageCompanion, null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<AlertOutlined> {
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ AlertOutlined[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 99;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                AlertOutlined[] alertOutlinedArrColorUtilsCompanion = ColorUtilsCompanion(i);
                int i5 = FlutterError + 125;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 2 / 0;
                }
                return alertOutlinedArrColorUtilsCompanion;
            }

            private static AlertOutlined[] ColorUtilsCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 3;
                int i4 = i3 % 128;
                ColorUtils = i4;
                int i5 = i3 % 2;
                AlertOutlined[] alertOutlinedArr = new AlertOutlined[i];
                int i6 = i4 + 35;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return alertOutlinedArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ AlertOutlined createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 69;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return IsEnabledMessage(parcel);
                }
                IsEnabledMessage(parcel);
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static AlertOutlined IsEnabledMessage(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 55;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                if (i3 == 0) {
                    return AlertOutlined.INSTANCE;
                }
                AlertOutlined alertOutlined = AlertOutlined.INSTANCE;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 1;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 13;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 != 0 ? 1 : 0;
        }

        static {
            int i = FlutterError + 77;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon$Clock;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Clock extends ReceiptVOStatusIcon {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion = 1;
        public static final Clock INSTANCE = new Clock();
        public static final Parcelable.Creator<Clock> CREATOR = new Creator();

        private Clock() {
            super(R.drawable.ArtificialStackFrames, R.style.IsEnabledMessage, null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Clock> {
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Clock[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 71;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    ColorUtils(i);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Clock[] clockArrColorUtils = ColorUtils(i);
                int i4 = IsEnabledMessageCompanion + 31;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 94 / 0;
                }
                return clockArrColorUtils;
            }

            private static Clock[] ColorUtils(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 53;
                int i4 = i3 % 128;
                IsEnabledMessageCompanion = i4;
                int i5 = i3 % 2;
                Clock[] clockArr = new Clock[i];
                int i6 = i4 + 99;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return clockArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Clock createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 41;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return IsEnabledMessage(parcel);
                }
                IsEnabledMessage(parcel);
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static Clock IsEnabledMessage(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 99;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                Clock clock = Clock.INSTANCE;
                int i4 = IsEnabledMessageCompanion + 119;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return clock;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 29;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = IsEnabledMessage + 67;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 9;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 101;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 88 / 0;
            }
            return 0;
        }

        static {
            int i = IsEnabledMessageCompanion + 49;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon$Close;", "Lbr/com/xpinc/financecomponenents/success/model/ReceiptVOStatusIcon;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Close extends ReceiptVOStatusIcon {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        public static final Close INSTANCE = new Close();
        public static final Parcelable.Creator<Close> CREATOR = new Creator();

        private Close() {
            super(R.drawable.CoroutineDebuggingKt, R.style.IsEnabledMessageCompanion, null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Close> {
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Close[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 79;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    IsEnabledMessage(i);
                    throw null;
                }
                Close[] closeArrIsEnabledMessage = IsEnabledMessage(i);
                int i4 = FlutterError + 25;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return closeArrIsEnabledMessage;
            }

            private static Close[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError;
                int i4 = i3 + 77;
                ColorUtils = i4 % 128;
                Close[] closeArr = new Close[i];
                if (i4 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i5 = i3 + 9;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 6 / 0;
                }
                return closeArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Close createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 61;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Close closeFlutterError = FlutterError(parcel);
                int i4 = FlutterError + 103;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return closeFlutterError;
            }

            private static Close FlutterError(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 109;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                if (i3 == 0) {
                    return Close.INSTANCE;
                }
                Close close = Close.INSTANCE;
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(1);
            int i4 = IsEnabledMessageCompanion + 55;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 43;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 125;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return 0;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        static {
            int i = ColorUtilsCompanion + 57;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    public final int getThemeRes() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.themeRes;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getIconRes() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.iconRes;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public /* synthetic */ ReceiptVOStatusIcon(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2);
    }
}
