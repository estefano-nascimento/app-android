package br.com.xpinc.antifraud;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000 \t2\u00020\u0001:\u0003\n\u000b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\f\r"}, d2 = {"Lbr/com/xpinc/antifraud/MFAResultStatus;", "Landroid/os/Parcelable;", "", "value", "<init>", "(I)V", "I", "getValue", "()I", "Companion", "SUCCESS", "FAILED", "Lbr/com/xpinc/antifraud/MFAResultStatus$FAILED;", "Lbr/com/xpinc/antifraud/MFAResultStatus$SUCCESS;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class MFAResultStatus implements Parcelable {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final int value;

    private MFAResultStatus(int i) {
        this.value = i;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/antifraud/MFAResultStatus$SUCCESS;", "Lbr/com/xpinc/antifraud/MFAResultStatus;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SUCCESS extends MFAResultStatus {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        public static final SUCCESS INSTANCE = new SUCCESS();
        public static final Parcelable.Creator<SUCCESS> CREATOR = new Creator();

        private SUCCESS() {
            super(0, null);
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<SUCCESS> {
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ SUCCESS[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 37;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SUCCESS[] successArrColorUtils = ColorUtils(i);
                int i5 = ColorUtils + 5;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return successArrColorUtils;
            }

            private static SUCCESS[] ColorUtils(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion;
                int i4 = i3 + 3;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                SUCCESS[] successArr = new SUCCESS[i];
                int i6 = i3 + 55;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return successArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ SUCCESS createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 39;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                SUCCESS successColorUtilsCompanion = ColorUtilsCompanion(parcel);
                int i4 = ColorUtils + 21;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return successColorUtilsCompanion;
            }

            private static SUCCESS ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 107;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                SUCCESS success = SUCCESS.INSTANCE;
                if (i3 != 0) {
                    int i4 = 87 / 0;
                }
                int i5 = ColorUtilsCompanion + 115;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return success;
                }
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 61;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeInt(1);
            int i4 = IsEnabledMessage + 111;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 15 / 0;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 25;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 67;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        static {
            int i = ColorUtilsCompanion + 59;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/antifraud/MFAResultStatus$FAILED;", "Lbr/com/xpinc/antifraud/MFAResultStatus;", "Lbr/com/xpinc/antifraud/MFAFailStatus;", "failStatus", "<init>", "(Lbr/com/xpinc/antifraud/MFAFailStatus;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/antifraud/MFAFailStatus;", "getFailStatus", "()Lbr/com/xpinc/antifraud/MFAFailStatus;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FAILED extends MFAResultStatus {
        public static final Parcelable.Creator<FAILED> CREATOR = new Creator();
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private static int IsEnabledMessageCompanion;
        private final MFAFailStatus failStatus;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FAILED(MFAFailStatus mFAFailStatus) {
            super(1, null);
            Intrinsics.checkNotNullParameter(mFAFailStatus, "");
            this.failStatus = mFAFailStatus;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 3;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeString(this.failStatus.name());
            int i4 = ColorUtilsCompanion + 5;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<FAILED> {
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FAILED[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 111;
                ColorUtilsCompanion = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    ColorUtils(i);
                    throw null;
                }
                FAILED[] failedArrColorUtils = ColorUtils(i);
                int i4 = ColorUtilsCompanion + 41;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return failedArrColorUtils;
                }
                obj.hashCode();
                throw null;
            }

            private static FAILED[] ColorUtils(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage;
                int i4 = i3 + 125;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                FAILED[] failedArr = new FAILED[i];
                int i6 = i3 + 123;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    return failedArr;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ FAILED createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 123;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                FAILED failedColorUtilsCompanion = ColorUtilsCompanion(parcel);
                int i4 = ColorUtilsCompanion + 125;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return failedColorUtilsCompanion;
            }

            private static FAILED ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                FAILED failed = new FAILED(MFAFailStatus.valueOf(parcel.readString()));
                int i2 = ColorUtilsCompanion + 69;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return failed;
            }
        }

        public final String toString() {
            int i = 2 % 2;
            MFAFailStatus mFAFailStatus = this.failStatus;
            StringBuilder sb = new StringBuilder("FAILED(failStatus=");
            sb.append(mFAFailStatus);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 113;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 30 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 15;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.failStatus.hashCode();
            int i4 = IsEnabledMessageCompanion + 123;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final MFAFailStatus getFailStatus() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 53;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            MFAFailStatus mFAFailStatus = this.failStatus;
            int i4 = i2 + 109;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return mFAFailStatus;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            Object obj = null;
            if (this == p0) {
                int i2 = ColorUtilsCompanion;
                int i3 = i2 + 41;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 71;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return true;
                }
                throw null;
            }
            if (!(p0 instanceof FAILED)) {
                int i6 = ColorUtilsCompanion + 45;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (this.failStatus != ((FAILED) p0).failStatus) {
                return false;
            }
            int i8 = IsEnabledMessageCompanion + 95;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                return true;
            }
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 23;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 103;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        static {
            int i = ColorUtils + 103;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/antifraud/MFAResultStatus$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final int getValue() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 65;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 == 0) {
            i = this.value;
            int i5 = 38 / 0;
        } else {
            i = this.value;
        }
        int i6 = i4 + 11;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 99 / 0;
        }
        return i;
    }

    public /* synthetic */ MFAResultStatus(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    static {
        int i = ColorUtils + 33;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
