package br.com.xpinc.antifraud.domain.exception;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00018\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/antifraud/domain/exception/UserStatusErrorException;", "", "Landroid/os/Parcelable;", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/Throwable;", "getThrowable", "()Ljava/lang/Throwable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserStatusErrorException extends Throwable implements Parcelable {
    public static final Parcelable.Creator<UserStatusErrorException> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Throwable throwable;

    public UserStatusErrorException(Throwable th) {
        this.throwable = th;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UserStatusErrorException(Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 31;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            int i4 = i3 + 13;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
            th = null;
        }
        this(th);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 != 0) {
            p0.writeSerializable(this.throwable);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        p0.writeSerializable(this.throwable);
        int i4 = IsEnabledMessage + 79;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        Throwable th = this.throwable;
        StringBuilder sb = new StringBuilder("UserStatusErrorException(throwable=");
        sb.append(th);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<UserStatusErrorException> {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ UserStatusErrorException[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 89;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            UserStatusErrorException[] userStatusErrorExceptionArrFlutterError = FlutterError(i);
            int i5 = IsEnabledMessageCompanion + 61;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return userStatusErrorExceptionArrFlutterError;
        }

        private static UserStatusErrorException[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 53;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            UserStatusErrorException[] userStatusErrorExceptionArr = new UserStatusErrorException[i];
            int i6 = i4 + 61;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return userStatusErrorExceptionArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ UserStatusErrorException createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 19;
            IsEnabledMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                FlutterError(parcel);
                obj.hashCode();
                throw null;
            }
            UserStatusErrorException userStatusErrorExceptionFlutterError = FlutterError(parcel);
            int i3 = IsEnabledMessageCompanion + 7;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                return userStatusErrorExceptionFlutterError;
            }
            throw null;
        }

        private static UserStatusErrorException FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            UserStatusErrorException userStatusErrorException = new UserStatusErrorException((Throwable) parcel.readSerializable());
            int i2 = IsEnabledMessageCompanion + 19;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return userStatusErrorException;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 13;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Throwable th = this.throwable;
        if (th != null) {
            return th.hashCode();
        }
        int i4 = i2 + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return 0;
    }

    public final Throwable getThrowable() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Throwable th = this.throwable;
        int i4 = i3 + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return th;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == p0) {
            int i5 = i2 + 35;
            ColorUtils = i5 % 128;
            return i5 % 2 != 0;
        }
        if (!(p0 instanceof UserStatusErrorException)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.throwable, ((UserStatusErrorException) p0).throwable)) {
            int i6 = IsEnabledMessage + 25;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        int i8 = IsEnabledMessage + 5;
        ColorUtils = i8 % 128;
        if (i8 % 2 != 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 19;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public UserStatusErrorException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    static {
        int i = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
