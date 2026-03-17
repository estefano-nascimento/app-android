package br.com.xpinc.finance.navigations.model.pix;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/PixChargeScreen;", "Landroid/os/Parcelable;", "<init>", "()V", "InputValue", "Lbr/com/xpinc/finance/navigations/model/pix/PixChargeScreen$InputValue;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class PixChargeScreen implements Parcelable {
    private PixChargeScreen() {
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/PixChargeScreen$InputValue;", "Lbr/com/xpinc/finance/navigations/model/pix/PixChargeScreen;", "", "toolbarTitle", "header", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/pix/PixChargeScreen$InputValue;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getToolbarTitle", "getHeader"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class InputValue extends PixChargeScreen {
        public static final Parcelable.Creator<InputValue> CREATOR = new Creator();
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final String header;
        private final String toolbarTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InputValue(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.toolbarTitle = str;
            this.header = str2;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 1;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeString(this.toolbarTitle);
            dest.writeString(this.header);
            int i4 = ColorUtilsCompanion + 73;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.toolbarTitle;
            String str2 = this.header;
            StringBuilder sb = new StringBuilder("InputValue(toolbarTitle=");
            sb.append(str);
            sb.append(", header=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 74 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 21;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.toolbarTitle.hashCode() * 31) + this.header.hashCode();
            int i4 = ColorUtilsCompanion + 69;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getToolbarTitle() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 67;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.toolbarTitle;
            int i4 = i3 + 79;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String getHeader() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 21;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.header;
            int i5 = i2 + 1;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 89;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof InputValue)) {
                return false;
            }
            InputValue inputValue = (InputValue) other;
            if (!Intrinsics.areEqual(this.toolbarTitle, inputValue.toolbarTitle)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.header, inputValue.header)) {
                int i3 = ColorUtilsCompanion + 27;
                IsEnabledMessage = i3 % 128;
                return i3 % 2 == 0;
            }
            int i4 = ColorUtilsCompanion + 115;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return true;
            }
            throw null;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<InputValue> {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ InputValue[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 89;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    ColorUtilsCompanion(i);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                InputValue[] inputValueArrColorUtilsCompanion = ColorUtilsCompanion(i);
                int i4 = IsEnabledMessage + 105;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return inputValueArrColorUtilsCompanion;
            }

            private static InputValue[] ColorUtilsCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 73;
                int i4 = i3 % 128;
                IsEnabledMessage = i4;
                int i5 = i3 % 2;
                InputValue[] inputValueArr = new InputValue[i];
                int i6 = i4 + 113;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    return inputValueArr;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ InputValue createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 83;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                InputValue inputValueColorUtilsCompanion = ColorUtilsCompanion(parcel);
                int i4 = ColorUtilsCompanion + 107;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return inputValueColorUtilsCompanion;
            }

            private static InputValue ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                InputValue inputValue = new InputValue(parcel.readString(), parcel.readString());
                int i2 = ColorUtilsCompanion + 11;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return inputValue;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 99;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 97;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return 0;
            }
            throw null;
        }

        public final InputValue copy(String toolbarTitle, String header) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(toolbarTitle, "");
            Intrinsics.checkNotNullParameter(header, "");
            InputValue inputValue = new InputValue(toolbarTitle, header);
            int i2 = ColorUtilsCompanion + 3;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return inputValue;
            }
            throw null;
        }

        public final String component2() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 55;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                str = this.header;
                int i4 = 18 / 0;
            } else {
                str = this.header;
            }
            int i5 = i3 + 63;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 111;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            String str = this.toolbarTitle;
            if (i3 == 0) {
                int i4 = 76 / 0;
            }
            return str;
        }

        public static /* synthetic */ InputValue copy$default(InputValue inputValue, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 109;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 41;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    String str3 = inputValue.toolbarTitle;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str = inputValue.toolbarTitle;
            }
            if ((i & 2) != 0) {
                str2 = inputValue.header;
            }
            return inputValue.copy(str, str2);
        }

        static {
            int i = FlutterError + 109;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ PixChargeScreen(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
