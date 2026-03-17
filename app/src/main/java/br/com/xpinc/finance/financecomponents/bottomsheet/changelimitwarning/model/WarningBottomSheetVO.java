package br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\r\u000eB!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\u000b\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\f\u0010\n\u0082\u0001\u0002\u000f\u0010"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "Landroid/os/Parcelable;", "", "leftButtonMessageRes", "rightButtonMessageRes", "iconRes", "<init>", "(III)V", "I", "getLeftButtonMessageRes", "()I", "getRightButtonMessageRes", "getIconRes", "Res", "Text", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO$Res;", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO$Text;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class WarningBottomSheetVO implements Parcelable {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final int iconRes;
    private final int leftButtonMessageRes;
    private final int rightButtonMessageRes;

    private WarningBottomSheetVO(int i, int i2, int i3) {
        this.leftButtonMessageRes = i;
        this.rightButtonMessageRes = i2;
        this.iconRes = i3;
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u000bJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0002¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b&\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b'\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO$Res;", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "", "titleRes", "descriptionRes", "_leftButtonMessageRes", "_rightButtonMessageRes", "_iconRes", "<init>", "(IIIII)V", "component1", "()I", "component2", "component3", "component4", "component5", "copy", "(IIIII)Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO$Res;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getTitleRes", "getDescriptionRes", "get_leftButtonMessageRes", "get_rightButtonMessageRes", "get_iconRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Res extends WarningBottomSheetVO {
        public static final Parcelable.Creator<Res> CREATOR = new Creator();
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion = 1;
        private final int _iconRes;
        private final int _leftButtonMessageRes;
        private final int _rightButtonMessageRes;
        private final int descriptionRes;
        private final int titleRes;

        public Res(int i, int i2, int i3, int i4, int i5) {
            super(i3, i4, i5, null);
            this.titleRes = i;
            this.descriptionRes = i2;
            this._leftButtonMessageRes = i3;
            this._rightButtonMessageRes = i4;
            this._iconRes = i5;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            int i4 = this.titleRes;
            if (i3 != 0) {
                dest.writeInt(i4);
                dest.writeInt(this.descriptionRes);
                dest.writeInt(this._leftButtonMessageRes);
                dest.writeInt(this._rightButtonMessageRes);
                dest.writeInt(this._iconRes);
                return;
            }
            dest.writeInt(i4);
            dest.writeInt(this.descriptionRes);
            dest.writeInt(this._leftButtonMessageRes);
            dest.writeInt(this._rightButtonMessageRes);
            dest.writeInt(this._iconRes);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.titleRes;
            int i3 = this.descriptionRes;
            int i4 = this._leftButtonMessageRes;
            int i5 = this._rightButtonMessageRes;
            int i6 = this._iconRes;
            StringBuilder sb = new StringBuilder("Res(titleRes=");
            sb.append(i2);
            sb.append(", descriptionRes=");
            sb.append(i3);
            sb.append(", _leftButtonMessageRes=");
            sb.append(i4);
            sb.append(", _rightButtonMessageRes=");
            sb.append(i5);
            sb.append(", _iconRes=");
            sb.append(i6);
            sb.append(")");
            String string = sb.toString();
            int i7 = ColorUtilsCompanion + 123;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 37;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = (((((((this.titleRes * 31) + this.descriptionRes) * 31) + this._leftButtonMessageRes) * 31) + this._rightButtonMessageRes) * 31) + this._iconRes;
            int i6 = i2 + 121;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
            }
            throw null;
        }

        public final int get_rightButtonMessageRes() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 45;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            int i4 = this._rightButtonMessageRes;
            int i5 = i2 + 37;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 75 / 0;
            }
            return i4;
        }

        public final int get_leftButtonMessageRes() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 105;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this._leftButtonMessageRes;
            int i6 = i2 + 107;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return i5;
            }
            throw null;
        }

        public final int get_iconRes() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 103;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this._iconRes;
            int i6 = i2 + 11;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int getTitleRes() {
            int i = 2 % 2;
            int i2 = FlutterError + 97;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.titleRes;
            }
            int i3 = 2 / 0;
            return this.titleRes;
        }

        public final int getDescriptionRes() {
            int i = 2 % 2;
            int i2 = FlutterError + 63;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.descriptionRes;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Res)) {
                int i2 = ColorUtilsCompanion + 33;
                FlutterError = i2 % 128;
                return i2 % 2 == 0;
            }
            Res res = (Res) other;
            if (this.titleRes != res.titleRes) {
                int i3 = ColorUtilsCompanion + 115;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (this.descriptionRes != res.descriptionRes || this._leftButtonMessageRes != res._leftButtonMessageRes) {
                return false;
            }
            if (this._rightButtonMessageRes != res._rightButtonMessageRes) {
                int i5 = ColorUtilsCompanion + 121;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            if (this._iconRes == res._iconRes) {
                return true;
            }
            int i7 = ColorUtilsCompanion + 49;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 63;
            FlutterError = i2 % 128;
            return 1 ^ (i2 % 2 == 0 ? 0 : 1);
        }

        public final Res copy(int titleRes, int descriptionRes, int _leftButtonMessageRes, int _rightButtonMessageRes, int _iconRes) {
            int i = 2 % 2;
            Res res = new Res(titleRes, descriptionRes, _leftButtonMessageRes, _rightButtonMessageRes, _iconRes);
            int i2 = ColorUtilsCompanion + 85;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return res;
        }

        public final int component5() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 17;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this._iconRes;
            int i6 = i2 + 111;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Res> {
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Res[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 11;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Res[] resArrIsEnabledMessage = IsEnabledMessage(i);
                if (i4 != 0) {
                    int i5 = 10 / 0;
                }
                int i6 = ColorUtilsCompanion + 45;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    return resArrIsEnabledMessage;
                }
                throw null;
            }

            private static Res[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 83;
                ColorUtils = i3 % 128;
                Res[] resArr = new Res[i];
                if (i3 % 2 == 0) {
                    return resArr;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Res createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 7;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    return IsEnabledMessage(parcel);
                }
                IsEnabledMessage(parcel);
                throw null;
            }

            private static Res IsEnabledMessage(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                Res res = new Res(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                int i2 = ColorUtils + 121;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return res;
            }
        }

        public final int component4() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 41;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this._rightButtonMessageRes;
            int i6 = i2 + 75;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
            }
            throw null;
        }

        public final int component3() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 75;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this._leftButtonMessageRes;
            int i6 = i2 + 67;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 19;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = this.descriptionRes;
            int i5 = i3 + 123;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 61;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this.titleRes;
            int i6 = i3 + 87;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 92 / 0;
            }
            return i5;
        }

        public static /* synthetic */ Res copy$default(Res res, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
            int i7 = 2 % 2;
            if ((i6 & 1) != 0) {
                int i8 = FlutterError + 121;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                i = res.titleRes;
            }
            int i10 = i;
            if ((i6 & 2) != 0) {
                i2 = res.descriptionRes;
            }
            int i11 = i2;
            if ((i6 & 4) != 0) {
                i3 = res._leftButtonMessageRes;
                int i12 = FlutterError + 113;
                ColorUtilsCompanion = i12 % 128;
                int i13 = i12 % 2;
            }
            int i14 = i3;
            if ((i6 & 8) != 0) {
                i4 = res._rightButtonMessageRes;
            }
            int i15 = i4;
            if ((i6 & 16) != 0) {
                i5 = res._iconRes;
            }
            Res resCopy = res.copy(i10, i11, i14, i15, i5);
            int i16 = ColorUtilsCompanion + 23;
            FlutterError = i16 % 128;
            if (i16 % 2 != 0) {
                return resCopy;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }

        static {
            int i = ColorUtils + 81;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u000fJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fJ\u001d\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0005¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b'\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b(\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO$Text;", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "", "title", "description", "", "_leftButtonMessageRes", "_rightButtonMessageRes", "_iconRes", "<init>", "(Ljava/lang/String;Ljava/lang/String;III)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;III)Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO$Text;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getDescription", "I", "get_leftButtonMessageRes", "get_rightButtonMessageRes", "get_iconRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Text extends WarningBottomSheetVO {
        public static final Parcelable.Creator<Text> CREATOR = new Creator();
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final int _iconRes;
        private final int _leftButtonMessageRes;
        private final int _rightButtonMessageRes;
        private final String description;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Text(String str, String str2, int i, int i2, int i3) {
            super(i, i2, i3, null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.title = str;
            this.description = str2;
            this._leftButtonMessageRes = i;
            this._rightButtonMessageRes = i2;
            this._iconRes = i3;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = FlutterError + 109;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeString(this.title);
            dest.writeString(this.description);
            dest.writeInt(this._leftButtonMessageRes);
            dest.writeInt(this._rightButtonMessageRes);
            dest.writeInt(this._iconRes);
            int i4 = FlutterError + 67;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.description;
            int i2 = this._leftButtonMessageRes;
            int i3 = this._rightButtonMessageRes;
            int i4 = this._iconRes;
            StringBuilder sb = new StringBuilder("Text(title=");
            sb.append(str);
            sb.append(", description=");
            sb.append(str2);
            sb.append(", _leftButtonMessageRes=");
            sb.append(i2);
            sb.append(", _rightButtonMessageRes=");
            sb.append(i3);
            sb.append(", _iconRes=");
            sb.append(i4);
            sb.append(")");
            String string = sb.toString();
            int i5 = ColorUtils + 15;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 7;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this._leftButtonMessageRes) * 31) + this._rightButtonMessageRes) * 31) + this._iconRes;
            int i4 = FlutterError + 31;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final int get_rightButtonMessageRes() {
            int i;
            int i2 = 2 % 2;
            int i3 = FlutterError + 67;
            int i4 = i3 % 128;
            ColorUtils = i4;
            if (i3 % 2 == 0) {
                i = this._rightButtonMessageRes;
                int i5 = 32 / 0;
            } else {
                i = this._rightButtonMessageRes;
            }
            int i6 = i4 + 61;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return i;
        }

        public final int get_leftButtonMessageRes() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 79;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = this._leftButtonMessageRes;
            int i5 = i2 + 19;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final int get_iconRes() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 25;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this._iconRes;
            int i6 = i2 + 15;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtils + 83;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 123;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 5;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.description;
            int i5 = i2 + 111;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtils + 43;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof Text)) {
                return false;
            }
            Text text = (Text) other;
            if (!Intrinsics.areEqual(this.title, text.title)) {
                int i3 = FlutterError + 49;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.description, text.description)) {
                return false;
            }
            if (this._leftButtonMessageRes != text._leftButtonMessageRes) {
                int i5 = FlutterError + 111;
                ColorUtils = i5 % 128;
                return i5 % 2 == 0;
            }
            if (this._rightButtonMessageRes == text._rightButtonMessageRes) {
                return this._iconRes == text._iconRes;
            }
            int i6 = FlutterError + 95;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtils + 117;
            FlutterError = i2 % 128;
            return 1 ^ (i2 % 2 != 0 ? 0 : 1);
        }

        public final Text copy(String title, String description, int _leftButtonMessageRes, int _rightButtonMessageRes, int _iconRes) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(description, "");
            Text text = new Text(title, description, _leftButtonMessageRes, _rightButtonMessageRes, _iconRes);
            int i2 = FlutterError + 17;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return text;
        }

        public final int component5() {
            int i = 2 % 2;
            int i2 = ColorUtils + 97;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this._iconRes;
            if (i3 != 0) {
                int i5 = 11 / 0;
            }
            return i4;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Text> {
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Text[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 61;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Text[] textArrFlutterError = FlutterError(i);
                if (i4 == 0) {
                    int i5 = 32 / 0;
                }
                int i6 = FlutterError + 51;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                return textArrFlutterError;
            }

            private static Text[] FlutterError(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 83;
                IsEnabledMessage = i3 % 128;
                Text[] textArr = new Text[i];
                if (i3 % 2 == 0) {
                    int i4 = 93 / 0;
                }
                return textArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Text createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 101;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Text textColorUtils = ColorUtils(parcel);
                int i4 = FlutterError + 41;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return textColorUtils;
                }
                throw null;
            }

            private static Text ColorUtils(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                Text text = new Text(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                int i2 = FlutterError + 61;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return text;
            }
        }

        public final int component4() {
            int i = 2 % 2;
            int i2 = FlutterError + 41;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = this._rightButtonMessageRes;
            int i6 = i3 + 25;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int component3() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 83;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this._leftButtonMessageRes;
            int i6 = i2 + 3;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return i5;
            }
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 59;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.description;
            int i5 = i2 + 99;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 103;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.title;
            int i4 = i3 + 31;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 12 / 0;
            }
            return str;
        }

        public static /* synthetic */ Text copy$default(Text text, String str, String str2, int i, int i2, int i3, int i4, Object obj) {
            int i5 = 2 % 2;
            if ((i4 & 1) != 0) {
                int i6 = FlutterError + 85;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                str = text.title;
            }
            String str3 = str;
            if ((i4 & 2) != 0) {
                str2 = text.description;
                int i8 = FlutterError + 109;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
            }
            String str4 = str2;
            if ((i4 & 4) != 0) {
                i = text._leftButtonMessageRes;
            }
            int i10 = i;
            if ((i4 & 8) != 0) {
                i2 = text._rightButtonMessageRes;
            }
            int i11 = i2;
            if ((i4 & 16) != 0) {
                int i12 = FlutterError + 95;
                ColorUtils = i12 % 128;
                if (i12 % 2 == 0) {
                    int i13 = text._iconRes;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                i3 = text._iconRes;
            }
            return text.copy(str3, str4, i10, i11, i3);
        }

        static {
            int i = IsEnabledMessage + 121;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final int getRightButtonMessageRes() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.rightButtonMessageRes;
        int i6 = i2 + 53;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getLeftButtonMessageRes() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.leftButtonMessageRes;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getIconRes() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.iconRes;
        if (i3 == 0) {
            int i5 = 5 / 0;
        }
        return i4;
    }

    public /* synthetic */ WarningBottomSheetVO(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3);
    }
}
