package br.com.xpinc.finance.navigations.model.pix;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.os.BundleKt;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\nB\u0015\b\u0004\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0001\u000b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/ToPixTransactionNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Landroid/os/Parcelable;", "Landroid/os/Bundle;", "bundle", "<init>", "(Landroid/os/Bundle;)V", "Landroid/os/Bundle;", "getBundle", "()Landroid/os/Bundle;", "InitTypeQRCode", "Lbr/com/xpinc/finance/navigations/model/pix/ToPixTransactionNavDirection$InitTypeQRCode;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ToPixTransactionNavDirection implements NavDirection, Parcelable {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Bundle bundle;

    private ToPixTransactionNavDirection(Bundle bundle) {
        this.bundle = bundle;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ToPixTransactionNavDirection(Bundle bundle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 23;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 87;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            bundle = null;
        }
        this(bundle, defaultConstructorMarker2);
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ&\u0010\t\u001a\u00020\u00002\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\u001bR#\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001d\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/ToPixTransactionNavDirection$InitTypeQRCode;", "Lbr/com/xpinc/finance/navigations/model/pix/ToPixTransactionNavDirection;", "Lkotlin/Pair;", "", "pair", "<init>", "(Lkotlin/Pair;)V", "component1", "()Lkotlin/Pair;", "copy", "(Lkotlin/Pair;)Lbr/com/xpinc/finance/navigations/model/pix/ToPixTransactionNavDirection$InitTypeQRCode;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lkotlin/Pair;", "getPair"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class InitTypeQRCode extends ToPixTransactionNavDirection {
        public static final Parcelable.Creator<InitTypeQRCode> CREATOR = new Creator();
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final Pair<String, String> pair;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InitTypeQRCode(Pair<String, String> pair) {
            super(BundleKt.ColorUtils(pair), null);
            Intrinsics.checkNotNullParameter(pair, "");
            this.pair = pair;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 49;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeSerializable(this.pair);
            if (i3 == 0) {
                int i4 = 95 / 0;
            }
        }

        public final String toString() {
            int i = 2 % 2;
            Pair<String, String> pair = this.pair;
            StringBuilder sb = new StringBuilder("InitTypeQRCode(pair=");
            sb.append(pair);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 43;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 27;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.pair.hashCode();
            int i4 = ColorUtils + 29;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        public final Pair<String, String> getPair() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 37;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            Pair<String, String> pair = this.pair;
            int i5 = i3 + 105;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 49 / 0;
            }
            return pair;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<InitTypeQRCode> {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ InitTypeQRCode[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 105;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    return IsEnabledMessage(i);
                }
                IsEnabledMessage(i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static InitTypeQRCode[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 125;
                IsEnabledMessageCompanion = i3 % 128;
                InitTypeQRCode[] initTypeQRCodeArr = new InitTypeQRCode[i];
                if (i3 % 2 == 0) {
                    int i4 = 3 / 0;
                }
                return initTypeQRCodeArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ InitTypeQRCode createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 25;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                InitTypeQRCode initTypeQRCodeFlutterError = FlutterError(parcel);
                int i4 = ColorUtilsCompanion + 21;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 7 / 0;
                }
                return initTypeQRCodeFlutterError;
            }

            private static InitTypeQRCode FlutterError(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                InitTypeQRCode initTypeQRCode = new InitTypeQRCode((Pair) parcel.readSerializable());
                int i2 = ColorUtilsCompanion + 45;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return initTypeQRCode;
                }
                throw null;
            }
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtilsCompanion + 15;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof InitTypeQRCode)) {
                return false;
            }
            if (Intrinsics.areEqual(this.pair, ((InitTypeQRCode) other).pair)) {
                return true;
            }
            int i4 = ColorUtils + 71;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 != 0;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtils + 19;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 23;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return 0;
            }
            throw null;
        }

        public final InitTypeQRCode copy(Pair<String, String> pair) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(pair, "");
            InitTypeQRCode initTypeQRCode = new InitTypeQRCode(pair);
            int i2 = ColorUtilsCompanion + 61;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return initTypeQRCode;
            }
            throw null;
        }

        public final Pair<String, String> component1() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 21;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            Pair<String, String> pair = this.pair;
            int i5 = i2 + 31;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return pair;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ InitTypeQRCode copy$default(InitTypeQRCode initTypeQRCode, Pair pair, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 21;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0 && (i & 1) != 0) {
                pair = initTypeQRCode.pair;
            }
            InitTypeQRCode initTypeQRCodeCopy = initTypeQRCode.copy(pair);
            int i4 = ColorUtilsCompanion + 45;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 21 / 0;
            }
            return initTypeQRCodeCopy;
        }

        static {
            int i = IsEnabledMessage + 95;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    public Bundle getBundle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Bundle bundle = this.bundle;
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
        return bundle;
    }

    public /* synthetic */ ToPixTransactionNavDirection(Bundle bundle, DefaultConstructorMarker defaultConstructorMarker) {
        this(bundle);
    }
}
