package br.com.xpinc.antifraud.domain.exception;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\bJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00018\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/antifraud/domain/exception/AntifraudResponseListenerException;", "", "Landroid/os/Parcelable;", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/Throwable;", "getThrowable", "()Ljava/lang/Throwable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AntifraudResponseListenerException extends Throwable implements Parcelable {
    public static final Parcelable.Creator<AntifraudResponseListenerException> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Throwable throwable;

    public AntifraudResponseListenerException(Throwable th) {
        this.throwable = th;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AntifraudResponseListenerException(Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 45;
            IsEnabledMessage = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            th = null;
        }
        this(th);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (i3 != 0) {
            p0.writeSerializable(this.throwable);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        p0.writeSerializable(this.throwable);
        int i4 = IsEnabledMessage + 23;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        Throwable th = this.throwable;
        StringBuilder sb = new StringBuilder("AntifraudResponseListenerException(throwable=");
        sb.append(th);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AntifraudResponseListenerException> {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AntifraudResponseListenerException[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 35;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            AntifraudResponseListenerException[] antifraudResponseListenerExceptionArrIsEnabledMessage = IsEnabledMessage(i);
            int i5 = FlutterError + 29;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                return antifraudResponseListenerExceptionArrIsEnabledMessage;
            }
            throw null;
        }

        private static AntifraudResponseListenerException[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 121;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            AntifraudResponseListenerException[] antifraudResponseListenerExceptionArr = new AntifraudResponseListenerException[i];
            int i6 = i4 + 61;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return antifraudResponseListenerExceptionArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ AntifraudResponseListenerException createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 59;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            AntifraudResponseListenerException antifraudResponseListenerExceptionIsEnabledMessage = IsEnabledMessage(parcel);
            int i4 = ColorUtils + 79;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 16 / 0;
            }
            return antifraudResponseListenerExceptionIsEnabledMessage;
        }

        private static AntifraudResponseListenerException IsEnabledMessage(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            AntifraudResponseListenerException antifraudResponseListenerException = new AntifraudResponseListenerException((Throwable) parcel.readSerializable());
            int i2 = ColorUtils + 69;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return antifraudResponseListenerException;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        Throwable th = this.throwable;
        if (th == null) {
            int i2 = ColorUtils + 63;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = th.hashCode();
            int i4 = IsEnabledMessage + 33;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = IsEnabledMessage + 41;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return iHashCode;
    }

    public final Throwable getThrowable() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Throwable th = this.throwable;
        int i5 = i3 + 45;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return th;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof AntifraudResponseListenerException)) {
            int i2 = ColorUtils + 91;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.throwable, ((AntifraudResponseListenerException) p0).throwable)) {
            int i4 = IsEnabledMessage + 77;
            ColorUtils = i4 % 128;
            return i4 % 2 != 0;
        }
        int i5 = ColorUtils + 9;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return true;
        }
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 77;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public AntifraudResponseListenerException() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    static {
        int i = ColorUtilsCompanion + 91;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
