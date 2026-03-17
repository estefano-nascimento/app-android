package br.com.xp.productoperations.success.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xp/productoperations/success/domain/model/EventStatus;", "Landroid/os/Parcelable;", "", "title", "text", "", "dotted", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "describeContents", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getText", "Z", "getDotted", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EventStatus implements Parcelable {
    public static final Parcelable.Creator<EventStatus> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final boolean dotted;
    private final String text;
    private final String title;

    public EventStatus(String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.text = str2;
        this.dotted = z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (!(other instanceof EventStatus)) {
            return super.equals(other);
        }
        int i2 = ColorUtils + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        EventStatus eventStatus = (EventStatus) other;
        if (!Intrinsics.areEqual(this.title, eventStatus.title) || !Intrinsics.areEqual(this.text, eventStatus.text) || this.dotted != eventStatus.dotted) {
            return false;
        }
        int i4 = ColorUtils + 19;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        int iHashCode2 = (((iHashCode * 31) + this.text.hashCode()) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.dotted);
        int i4 = ColorUtils + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<EventStatus> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ EventStatus[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 77;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            EventStatus[] eventStatusArrFlutterError = FlutterError(i);
            int i5 = ColorUtils + 9;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return eventStatusArrFlutterError;
        }

        private static EventStatus[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 73;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            Object obj = null;
            EventStatus[] eventStatusArr = new EventStatus[i];
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i5 = i4 + 93;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return eventStatusArr;
            }
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ EventStatus createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 103;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                IsEnabledMessageCompanion(parcel);
                throw null;
            }
            EventStatus eventStatusIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i3 = ColorUtils + 101;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return eventStatusIsEnabledMessageCompanion;
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x0034 A[PHI: r1 r3
          0x0034: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v7 java.lang.String) binds: [B:8:0x0032, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
          0x0034: PHI (r3v2 java.lang.String) = (r3v1 java.lang.String), (r3v4 java.lang.String) binds: [B:8:0x0032, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static br.com.xp.productoperations.success.domain.model.EventStatus IsEnabledMessageCompanion(android.os.Parcel r5) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xp.productoperations.success.domain.model.EventStatus.Creator.IsEnabledMessage
                int r1 = r1 + 85
                int r2 = r1 % 128
                br.com.xp.productoperations.success.domain.model.EventStatus.Creator.ColorUtils = r2
                int r1 = r1 % r0
                r2 = 0
                java.lang.String r3 = ""
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
                if (r1 != 0) goto L26
                java.lang.String r1 = r5.readString()
                java.lang.String r3 = r5.readString()
                int r5 = r5.readInt()
                r4 = 89
                int r4 = r4 / r2
                if (r5 == 0) goto L3e
                goto L34
            L26:
                java.lang.String r1 = r5.readString()
                java.lang.String r3 = r5.readString()
                int r5 = r5.readInt()
                if (r5 == 0) goto L3e
            L34:
                int r5 = br.com.xp.productoperations.success.domain.model.EventStatus.Creator.ColorUtils
                int r5 = r5 + 105
                int r2 = r5 % 128
                br.com.xp.productoperations.success.domain.model.EventStatus.Creator.IsEnabledMessage = r2
                int r5 = r5 % r0
                r2 = 1
            L3e:
                br.com.xp.productoperations.success.domain.model.EventStatus r5 = new br.com.xp.productoperations.success.domain.model.EventStatus
                r5.<init>(r1, r3, r2)
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.success.domain.model.EventStatus.Creator.IsEnabledMessageCompanion(android.os.Parcel):br.com.xp.productoperations.success.domain.model.EventStatus");
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        String str = this.title;
        if (i3 == 0) {
            dest.writeString(str);
            dest.writeString(this.text);
            dest.writeInt(this.dotted ? 1 : 0);
        } else {
            dest.writeString(str);
            dest.writeString(this.text);
            dest.writeInt(this.dotted ? 1 : 0);
            throw null;
        }
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 39;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.text;
        int i5 = i2 + 101;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean getDotted() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        boolean z = this.dotted;
        int i4 = i2 + 123;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        return i2 % 2 == 0 ? 1 : 0;
    }

    static {
        int i = IsEnabledMessageCompanion + 31;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
