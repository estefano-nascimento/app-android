package br.com.xpinc.antifraud.sse.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00018\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0007"}, d2 = {"Lbr/com/xpinc/antifraud/sse/model/SSEThrowable;", "", "Landroid/os/Parcelable;", "throwable", "<init>", "(Ljava/lang/Throwable;)V", "component1", "()Ljava/lang/Throwable;", "copy", "(Ljava/lang/Throwable;)Lbr/com/xpinc/antifraud/sse/model/SSEThrowable;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/Throwable;", "getThrowable"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SSEThrowable extends Throwable implements Parcelable {
    public static final Parcelable.Creator<SSEThrowable> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final Throwable throwable;

    public SSEThrowable(Throwable th) {
        this.throwable = th;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeSerializable(this.throwable);
        int i4 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        int i = 2 % 2;
        Throwable th = this.throwable;
        StringBuilder sb = new StringBuilder("SSEThrowable(throwable=");
        sb.append(th);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Throwable th = this.throwable;
        if (th == null) {
            iHashCode = 0;
        } else {
            iHashCode = th.hashCode();
            int i4 = ColorUtilsCompanion + 109;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 9 / 0;
        }
        return iHashCode;
    }

    public final Throwable getThrowable() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 53;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Throwable th = this.throwable;
        int i5 = i2 + 81;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return th;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SSEThrowable> {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SSEThrowable[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 5;
            FlutterError = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                FlutterError(i);
                obj.hashCode();
                throw null;
            }
            SSEThrowable[] sSEThrowableArrFlutterError = FlutterError(i);
            int i4 = FlutterError + 9;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return sSEThrowableArrFlutterError;
            }
            obj.hashCode();
            throw null;
        }

        private static SSEThrowable[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 23;
            ColorUtils = i3 % 128;
            SSEThrowable[] sSEThrowableArr = new SSEThrowable[i];
            if (i3 % 2 == 0) {
                return sSEThrowableArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SSEThrowable createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 85;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return IsEnabledMessageCompanion(parcel);
            }
            IsEnabledMessageCompanion(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static SSEThrowable IsEnabledMessageCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            SSEThrowable sSEThrowable = new SSEThrowable((Throwable) parcel.readSerializable());
            int i2 = ColorUtils + 65;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return sSEThrowable;
        }
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            int i5 = i3 + 79;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof SSEThrowable) || !Intrinsics.areEqual(this.throwable, ((SSEThrowable) other).throwable)) {
            return false;
        }
        int i7 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SSEThrowable copy(Throwable throwable) {
        int i = 2 % 2;
        SSEThrowable sSEThrowable = new SSEThrowable(throwable);
        int i2 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return sSEThrowable;
    }

    public final Throwable component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 101;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Throwable th = this.throwable;
        int i4 = i2 + 37;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return th;
    }

    public static /* synthetic */ SSEThrowable copy$default(SSEThrowable sSEThrowable, Throwable th, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 53;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            int i5 = i3 + 67;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                Throwable th2 = sSEThrowable.throwable;
                throw null;
            }
            th = sSEThrowable.throwable;
        }
        return sSEThrowable.copy(th);
    }

    static {
        int i = IsEnabledMessageCompanion + 29;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
