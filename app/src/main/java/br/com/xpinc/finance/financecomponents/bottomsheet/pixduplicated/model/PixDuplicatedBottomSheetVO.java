package br.com.xpinc.finance.financecomponents.bottomsheet.pixduplicated.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\r\u000eB!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\b\u001a\u0004\b\u000b\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\f\u0010\n\u0082\u0001\u0002\u000f\u0010"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/pixduplicated/model/PixDuplicatedBottomSheetVO;", "Landroid/os/Parcelable;", "", "leftButtonTextRes", "rightButtonTextRes", "iconRes", "<init>", "(III)V", "I", "getLeftButtonTextRes", "()I", "getRightButtonTextRes", "getIconRes", "Res", "Text", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/pixduplicated/model/PixDuplicatedBottomSheetVO$Res;", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/pixduplicated/model/PixDuplicatedBottomSheetVO$Text;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class PixDuplicatedBottomSheetVO implements Parcelable {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final int iconRes;
    private final int leftButtonTextRes;
    private final int rightButtonTextRes;

    private PixDuplicatedBottomSheetVO(int i, int i2, int i3) {
        this.leftButtonTextRes = i;
        this.rightButtonTextRes = i2;
        this.iconRes = i3;
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJL\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0002¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010\fR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b*\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/pixduplicated/model/PixDuplicatedBottomSheetVO$Res;", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/pixduplicated/model/PixDuplicatedBottomSheetVO;", "", "titleRes", "descriptionRes", "_leftButtonTextRes", "_rightButtonTextRes", "_iconRes", "_iconColorRes", "<init>", "(IIIIII)V", "component1", "()I", "component2", "component3", "component4", "component5", "component6", "copy", "(IIIIII)Lbr/com/xpinc/finance/financecomponents/bottomsheet/pixduplicated/model/PixDuplicatedBottomSheetVO$Res;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getTitleRes", "getDescriptionRes", "get_leftButtonTextRes", "get_rightButtonTextRes", "get_iconRes", "get_iconColorRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Res extends PixDuplicatedBottomSheetVO {
        public static final Parcelable.Creator<Res> CREATOR = new Creator();
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private final int _iconColorRes;
        private final int _iconRes;
        private final int _leftButtonTextRes;
        private final int _rightButtonTextRes;
        private final int descriptionRes;
        private final int titleRes;

        public Res(int i, int i2, int i3, int i4, int i5, int i6) {
            super(i3, i4, i5, null);
            this.titleRes = i;
            this.descriptionRes = i2;
            this._leftButtonTextRes = i3;
            this._rightButtonTextRes = i4;
            this._iconRes = i5;
            this._iconColorRes = i6;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 121;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(this.titleRes);
            dest.writeInt(this.descriptionRes);
            dest.writeInt(this._leftButtonTextRes);
            dest.writeInt(this._rightButtonTextRes);
            dest.writeInt(this._iconRes);
            dest.writeInt(this._iconColorRes);
            int i4 = ColorUtils + 31;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.titleRes;
            int i3 = this.descriptionRes;
            int i4 = this._leftButtonTextRes;
            int i5 = this._rightButtonTextRes;
            int i6 = this._iconRes;
            int i7 = this._iconColorRes;
            StringBuilder sb = new StringBuilder("Res(titleRes=");
            sb.append(i2);
            sb.append(", descriptionRes=");
            sb.append(i3);
            sb.append(", _leftButtonTextRes=");
            sb.append(i4);
            sb.append(", _rightButtonTextRes=");
            sb.append(i5);
            sb.append(", _iconRes=");
            sb.append(i6);
            sb.append(", _iconColorRes=");
            sb.append(i7);
            sb.append(")");
            String string = sb.toString();
            int i8 = ColorUtilsCompanion + 75;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 75 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 115;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.titleRes;
            return i3 != 0 ? (((((((((i4 + 79) + this.descriptionRes) + 8) >>> this._leftButtonTextRes) << 18) + this._rightButtonTextRes) / 25) >> this._iconRes) >>> 85) * this._iconColorRes : (((((((((i4 * 31) + this.descriptionRes) * 31) + this._leftButtonTextRes) * 31) + this._rightButtonTextRes) * 31) + this._iconRes) * 31) + this._iconColorRes;
        }

        public final int get_rightButtonTextRes() {
            int i = 2 % 2;
            int i2 = ColorUtils + 49;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this._rightButtonTextRes;
            }
            throw null;
        }

        public final int get_leftButtonTextRes() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 35;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this._leftButtonTextRes;
            int i6 = i2 + 91;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int get_iconRes() {
            int i = 2 % 2;
            int i2 = ColorUtils + 21;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this._iconRes;
            int i6 = i3 + 33;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int get_iconColorRes() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 59;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this._iconColorRes;
            int i6 = i2 + 47;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 78 / 0;
            }
            return i5;
        }

        public final int getTitleRes() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 109;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.titleRes;
            int i6 = i2 + 19;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int getDescriptionRes() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 113;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.descriptionRes;
            int i6 = i2 + 29;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtils + 41;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof Res)) {
                return false;
            }
            Res res = (Res) other;
            if (this.titleRes != res.titleRes) {
                return false;
            }
            if (this.descriptionRes != res.descriptionRes) {
                int i4 = ColorUtils + 109;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (this._leftButtonTextRes != res._leftButtonTextRes) {
                int i6 = ColorUtils + 59;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (this._rightButtonTextRes != res._rightButtonTextRes) {
                return false;
            }
            if (this._iconRes == res._iconRes) {
                return this._iconColorRes == res._iconColorRes;
            }
            int i8 = ColorUtilsCompanion + 9;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 19;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2 != 0 ? 1 : 0;
            int i5 = i2 + 15;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return i4;
            }
            throw null;
        }

        public final Res copy(int titleRes, int descriptionRes, int _leftButtonTextRes, int _rightButtonTextRes, int _iconRes, int _iconColorRes) {
            int i = 2 % 2;
            Res res = new Res(titleRes, descriptionRes, _leftButtonTextRes, _rightButtonTextRes, _iconRes, _iconColorRes);
            int i2 = ColorUtils + 71;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return res;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int component6() {
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 41;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                i = this._iconColorRes;
                int i5 = 48 / 0;
            } else {
                i = this._iconColorRes;
            }
            int i6 = i3 + 43;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 78 / 0;
            }
            return i;
        }

        public final int component5() {
            int i = 2 % 2;
            int i2 = ColorUtils + 77;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this._iconRes;
            int i6 = i3 + 81;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
            }
            throw null;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Res> {
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Res[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 19;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Res[] resArrIsEnabledMessage = IsEnabledMessage(i);
                int i5 = IsEnabledMessageCompanion + 109;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return resArrIsEnabledMessage;
            }

            private static Res[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 81;
                int i4 = i3 % 128;
                IsEnabledMessageCompanion = i4;
                Res[] resArr = new Res[i];
                if (i3 % 2 != 0) {
                    int i5 = 36 / 0;
                }
                int i6 = i4 + 95;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    return resArr;
                }
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Res createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 89;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Res resColorUtilsCompanion = ColorUtilsCompanion(parcel);
                if (i3 == 0) {
                    int i4 = 76 / 0;
                }
                int i5 = IsEnabledMessageCompanion + 19;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return resColorUtilsCompanion;
            }

            private static Res ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                Res res = new Res(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                int i2 = IsEnabledMessage + 11;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 44 / 0;
                }
                return res;
            }
        }

        public final int component4() {
            int i = 2 % 2;
            int i2 = ColorUtils + 105;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this._rightButtonTextRes;
            int i6 = i3 + 83;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int component3() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 49;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this._leftButtonTextRes;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int component2() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 67;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i4 = this.descriptionRes;
            int i5 = i2 + 115;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 53;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.titleRes;
            }
            throw null;
        }

        public static /* synthetic */ Res copy$default(Res res, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
            int i8;
            int i9;
            int i10;
            int i11 = 2 % 2;
            int i12 = ColorUtilsCompanion;
            int i13 = i12 + 25;
            ColorUtils = i13 % 128;
            int i14 = i13 % 2;
            int i15 = (i7 & 1) != 0 ? res.titleRes : i;
            if ((i7 & 2) != 0) {
                int i16 = i12 + 109;
                ColorUtils = i16 % 128;
                int i17 = i16 % 2;
                i8 = res.descriptionRes;
            } else {
                i8 = i2;
            }
            int i18 = (i7 & 4) != 0 ? res._leftButtonTextRes : i3;
            if ((i7 & 8) != 0) {
                int i19 = ColorUtils + 39;
                ColorUtilsCompanion = i19 % 128;
                if (i19 % 2 != 0) {
                    int i20 = res._rightButtonTextRes;
                    throw null;
                }
                i9 = res._rightButtonTextRes;
            } else {
                i9 = i4;
            }
            if ((i7 & 16) != 0) {
                int i21 = ColorUtils + 85;
                ColorUtilsCompanion = i21 % 128;
                int i22 = i21 % 2;
                i10 = res._iconRes;
            } else {
                i10 = i5;
            }
            return res.copy(i15, i8, i18, i9, i10, (i7 & 32) != 0 ? res._iconColorRes : i6);
        }

        static {
            int i = IsEnabledMessage + 17;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010JL\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0010J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010J\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rJ\u001d\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0005¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b)\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b*\u0010\u0010R\u001a\u0010\t\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b+\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/pixduplicated/model/PixDuplicatedBottomSheetVO$Text;", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/pixduplicated/model/PixDuplicatedBottomSheetVO;", "", "title", "description", "", "_leftButtonTextRes", "_rightButtonTextRes", "_iconRes", "_iconColorRes", "<init>", "(Ljava/lang/String;Ljava/lang/String;IIII)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;IIII)Lbr/com/xpinc/finance/financecomponents/bottomsheet/pixduplicated/model/PixDuplicatedBottomSheetVO$Text;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getDescription", "I", "get_leftButtonTextRes", "get_rightButtonTextRes", "get_iconRes", "get_iconColorRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Text extends PixDuplicatedBottomSheetVO {
        public static final Parcelable.Creator<Text> CREATOR = new Creator();
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion = 1;
        private final int _iconColorRes;
        private final int _iconRes;
        private final int _leftButtonTextRes;
        private final int _rightButtonTextRes;
        private final String description;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Text(String str, String str2, int i, int i2, int i3, int i4) {
            super(i, i2, i3, null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.title = str;
            this.description = str2;
            this._leftButtonTextRes = i;
            this._rightButtonTextRes = i2;
            this._iconRes = i3;
            this._iconColorRes = i4;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 91;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeString(this.title);
            dest.writeString(this.description);
            dest.writeInt(this._leftButtonTextRes);
            dest.writeInt(this._rightButtonTextRes);
            dest.writeInt(this._iconRes);
            dest.writeInt(this._iconColorRes);
            int i4 = IsEnabledMessage + 109;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.description;
            int i2 = this._leftButtonTextRes;
            int i3 = this._rightButtonTextRes;
            int i4 = this._iconRes;
            int i5 = this._iconColorRes;
            StringBuilder sb = new StringBuilder("Text(title=");
            sb.append(str);
            sb.append(", description=");
            sb.append(str2);
            sb.append(", _leftButtonTextRes=");
            sb.append(i2);
            sb.append(", _rightButtonTextRes=");
            sb.append(i3);
            sb.append(", _iconRes=");
            sb.append(i4);
            sb.append(", _iconColorRes=");
            sb.append(i5);
            sb.append(")");
            String string = sb.toString();
            int i6 = FlutterError + 75;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 93;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((((((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this._leftButtonTextRes) * 31) + this._rightButtonTextRes) * 31) + this._iconRes) * 31) + this._iconColorRes;
            int i4 = IsEnabledMessage + 99;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final int get_rightButtonTextRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 121;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this._rightButtonTextRes;
            int i6 = i2 + 37;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int get_leftButtonTextRes() {
            int i;
            int i2 = 2 % 2;
            int i3 = FlutterError + 125;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            if (i3 % 2 == 0) {
                i = this._leftButtonTextRes;
                int i5 = 89 / 0;
            } else {
                i = this._leftButtonTextRes;
            }
            int i6 = i4 + 5;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return i;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int get_iconRes() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 67;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this._iconRes;
            int i6 = i2 + 107;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int get_iconColorRes() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 69;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this._iconColorRes;
            int i6 = i2 + 55;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = FlutterError + 25;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 19;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 39;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.description;
            int i5 = i3 + 27;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 86 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Text)) {
                int i2 = IsEnabledMessage + 13;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            Text text = (Text) other;
            if (!Intrinsics.areEqual(this.title, text.title)) {
                int i4 = FlutterError + 85;
                IsEnabledMessage = i4 % 128;
                return i4 % 2 == 0;
            }
            if (Intrinsics.areEqual(this.description, text.description)) {
                return this._leftButtonTextRes == text._leftButtonTextRes && this._rightButtonTextRes == text._rightButtonTextRes && this._iconRes == text._iconRes && this._iconColorRes == text._iconColorRes;
            }
            int i5 = IsEnabledMessage + 35;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 57;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 39;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return 0;
            }
            throw null;
        }

        public final Text copy(String title, String description, int _leftButtonTextRes, int _rightButtonTextRes, int _iconRes, int _iconColorRes) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(description, "");
            Text text = new Text(title, description, _leftButtonTextRes, _rightButtonTextRes, _iconRes, _iconColorRes);
            int i2 = IsEnabledMessage + 63;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return text;
        }

        public final int component6() {
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return this._iconColorRes;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int component5() {
            int i = 2 % 2;
            int i2 = FlutterError + 53;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = this._iconRes;
            int i6 = i3 + 5;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Text> {
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Text[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 1;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Text[] textArrIsEnabledMessage = IsEnabledMessage(i);
                int i5 = IsEnabledMessage + 117;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return textArrIsEnabledMessage;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static Text[] IsEnabledMessage(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 87;
                int i4 = i3 % 128;
                IsEnabledMessage = i4;
                Text[] textArr = new Text[i];
                if (i3 % 2 != 0) {
                    throw null;
                }
                int i5 = i4 + 123;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return textArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Text createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 31;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                Text textColorUtils = ColorUtils(parcel);
                if (i3 != 0) {
                    int i4 = 75 / 0;
                }
                return textColorUtils;
            }

            private static Text ColorUtils(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                Text text = new Text(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                int i2 = IsEnabledMessageCompanion + 11;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return text;
            }
        }

        public final int component4() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 11;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i4 = this._rightButtonTextRes;
            int i5 = i2 + 63;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 23 / 0;
            }
            return i4;
        }

        public final int component3() {
            int i = 2 % 2;
            int i2 = FlutterError + 107;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = this._leftButtonTextRes;
            int i6 = i3 + 41;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 109;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            String str = this.description;
            int i5 = i2 + 77;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 115;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            String str = this.title;
            int i4 = i3 + 57;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public static /* synthetic */ Text copy$default(Text text, String str, String str2, int i, int i2, int i3, int i4, int i5, Object obj) {
            String str3;
            int i6;
            int i7;
            int i8 = 2 % 2;
            int i9 = FlutterError + 105;
            int i10 = i9 % 128;
            IsEnabledMessage = i10;
            int i11 = i9 % 2;
            String str4 = (i5 & 1) != 0 ? text.title : str;
            if ((i5 & 2) != 0) {
                str3 = text.description;
                int i12 = i10 + 73;
                FlutterError = i12 % 128;
                int i13 = i12 % 2;
            } else {
                str3 = str2;
            }
            if ((i5 & 4) != 0) {
                int i14 = FlutterError + 49;
                IsEnabledMessage = i14 % 128;
                if (i14 % 2 == 0) {
                    i6 = text._leftButtonTextRes;
                    int i15 = 40 / 0;
                } else {
                    i6 = text._leftButtonTextRes;
                }
            } else {
                i6 = i;
            }
            if ((i5 & 8) != 0) {
                int i16 = IsEnabledMessage + 121;
                FlutterError = i16 % 128;
                int i17 = i16 % 2;
                i7 = text._rightButtonTextRes;
            } else {
                i7 = i2;
            }
            return text.copy(str4, str3, i6, i7, (i5 & 16) != 0 ? text._iconRes : i3, (i5 & 32) != 0 ? text._iconColorRes : i4);
        }

        static {
            int i = ColorUtilsCompanion + 51;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public final int getRightButtonTextRes() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.rightButtonTextRes;
        int i6 = i2 + 113;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getLeftButtonTextRes() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.leftButtonTextRes;
        int i5 = i3 + 77;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 68 / 0;
        }
        return i4;
    }

    public final int getIconRes() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.iconRes;
        int i6 = i3 + 115;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public /* synthetic */ PixDuplicatedBottomSheetVO(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3);
    }
}
