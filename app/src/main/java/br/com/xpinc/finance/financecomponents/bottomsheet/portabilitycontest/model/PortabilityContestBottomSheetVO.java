package br.com.xpinc.finance.financecomponents.bottomsheet.portabilitycontest.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\t\u0082\u0001\u0002\r\u000e"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/portabilitycontest/model/PortabilityContestBottomSheetVO;", "Landroid/os/Parcelable;", "", "bottomButtonMessageRes", "topButtonMessageRes", "<init>", "(II)V", "I", "getBottomButtonMessageRes", "()I", "getTopButtonMessageRes", "Res", "Text", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/portabilitycontest/model/PortabilityContestBottomSheetVO$Res;", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/portabilitycontest/model/PortabilityContestBottomSheetVO$Text;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class PortabilityContestBottomSheetVO implements Parcelable {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final int bottomButtonMessageRes;
    private final int topButtonMessageRes;

    private PortabilityContestBottomSheetVO(int i, int i2) {
        this.bottomButtonMessageRes = i;
        this.topButtonMessageRes = i2;
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/portabilitycontest/model/PortabilityContestBottomSheetVO$Res;", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/portabilitycontest/model/PortabilityContestBottomSheetVO;", "", "titleRes", "descriptionRes", "_bottomButtonMessageRes", "_topButtonMessageRes", "<init>", "(IIII)V", "component1", "()I", "component2", "component3", "component4", "copy", "(IIII)Lbr/com/xpinc/finance/financecomponents/bottomsheet/portabilitycontest/model/PortabilityContestBottomSheetVO$Res;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getTitleRes", "getDescriptionRes", "get_bottomButtonMessageRes", "get_topButtonMessageRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Res extends PortabilityContestBottomSheetVO {
        public static final Parcelable.Creator<Res> CREATOR = new Creator();
        private static int ColorUtils = 1;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final int _bottomButtonMessageRes;
        private final int _topButtonMessageRes;
        private final int descriptionRes;
        private final int titleRes;

        public Res(int i, int i2, int i3, int i4) {
            super(i3, i4, null);
            this.titleRes = i;
            this.descriptionRes = i2;
            this._bottomButtonMessageRes = i3;
            this._topButtonMessageRes = i4;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 71;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            dest.writeInt(this.titleRes);
            dest.writeInt(this.descriptionRes);
            dest.writeInt(this._bottomButtonMessageRes);
            dest.writeInt(this._topButtonMessageRes);
            int i4 = IsEnabledMessageCompanion + 99;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.titleRes;
            int i3 = this.descriptionRes;
            int i4 = this._bottomButtonMessageRes;
            int i5 = this._topButtonMessageRes;
            StringBuilder sb = new StringBuilder("Res(titleRes=");
            sb.append(i2);
            sb.append(", descriptionRes=");
            sb.append(i3);
            sb.append(", _bottomButtonMessageRes=");
            sb.append(i4);
            sb.append(", _topButtonMessageRes=");
            sb.append(i5);
            sb.append(")");
            String string = sb.toString();
            int i6 = IsEnabledMessageCompanion + 65;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 87;
            FlutterError = i3 % 128;
            int i4 = (i3 % 2 != 0 ? ((((this.titleRes + 77) >>> this.descriptionRes) >>> 113) * this._bottomButtonMessageRes) >> 102 : ((((this.titleRes * 31) + this.descriptionRes) * 31) + this._bottomButtonMessageRes) * 31) + this._topButtonMessageRes;
            int i5 = i2 + 49;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return i4;
            }
            throw null;
        }

        public final int get_topButtonMessageRes() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 57;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this._topButtonMessageRes;
            int i6 = i2 + 11;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int get_bottomButtonMessageRes() {
            int i = 2 % 2;
            int i2 = FlutterError + 109;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i4 = this._bottomButtonMessageRes;
            int i5 = i3 + 27;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 83 / 0;
            }
            return i4;
        }

        public final int getTitleRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 15;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.titleRes;
            int i6 = i2 + 27;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int getDescriptionRes() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 123;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.descriptionRes;
            int i6 = i2 + 7;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 115;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof Res)) {
                int i4 = FlutterError + 97;
                int i5 = i4 % 128;
                IsEnabledMessageCompanion = i5;
                int i6 = i4 % 2;
                int i7 = i5 + 49;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                return false;
            }
            Res res = (Res) other;
            if (this.titleRes != res.titleRes) {
                return false;
            }
            if (this.descriptionRes == res.descriptionRes) {
                return this._bottomButtonMessageRes == res._bottomButtonMessageRes && this._topButtonMessageRes == res._topButtonMessageRes;
            }
            int i9 = FlutterError;
            int i10 = i9 + 29;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            int i12 = i9 + 73;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 109;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2 != 0 ? 1 : 0;
            int i5 = i3 + 111;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final Res copy(int titleRes, int descriptionRes, int _bottomButtonMessageRes, int _topButtonMessageRes) {
            int i = 2 % 2;
            Res res = new Res(titleRes, descriptionRes, _bottomButtonMessageRes, _topButtonMessageRes);
            int i2 = IsEnabledMessageCompanion + 109;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return res;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Res> {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Res[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 7;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Res[] resArrColorUtilsCompanion = ColorUtilsCompanion(i);
                int i5 = ColorUtilsCompanion + 61;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return resArrColorUtilsCompanion;
            }

            private static Res[] ColorUtilsCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage;
                int i4 = i3 + 103;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                Res[] resArr = new Res[i];
                int i6 = i3 + 61;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    return resArr;
                }
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Res createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 9;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    ColorUtils(parcel);
                    throw null;
                }
                Res resColorUtils = ColorUtils(parcel);
                int i3 = ColorUtilsCompanion + 7;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return resColorUtils;
            }

            private static Res ColorUtils(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                Res res = new Res(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                int i2 = ColorUtilsCompanion + 115;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return res;
            }
        }

        public final int component4() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 47;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = this._topButtonMessageRes;
            int i6 = i3 + 91;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 71 / 0;
            }
            return i5;
        }

        public final int component3() {
            int i;
            int i2 = 2 % 2;
            int i3 = FlutterError + 119;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            if (i3 % 2 == 0) {
                i = this._bottomButtonMessageRes;
                int i5 = 14 / 0;
            } else {
                i = this._bottomButtonMessageRes;
            }
            int i6 = i4 + 121;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return i;
        }

        public final int component2() {
            int i = 2 % 2;
            int i2 = FlutterError + 113;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.descriptionRes;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 13;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return this.titleRes;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ Res copy$default(Res res, int i, int i2, int i3, int i4, int i5, Object obj) {
            int i6 = 2 % 2;
            if ((i5 & 1) != 0) {
                int i7 = FlutterError + 5;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    i = res.titleRes;
                    int i8 = 65 / 0;
                } else {
                    i = res.titleRes;
                }
            }
            if ((i5 & 2) != 0) {
                i2 = res.descriptionRes;
            }
            if ((i5 & 4) != 0) {
                int i9 = IsEnabledMessageCompanion + 19;
                FlutterError = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = res._bottomButtonMessageRes;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                i3 = res._bottomButtonMessageRes;
            }
            if ((i5 & 8) != 0) {
                int i11 = IsEnabledMessageCompanion + 23;
                FlutterError = i11 % 128;
                int i12 = i11 % 2;
                i4 = res._topButtonMessageRes;
            }
            return res.copy(i, i2, i3, i4);
        }

        static {
            int i = ColorUtils + 33;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u000eJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bJ\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b%\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/portabilitycontest/model/PortabilityContestBottomSheetVO$Text;", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/portabilitycontest/model/PortabilityContestBottomSheetVO;", "", "title", "description", "", "_bottomButtonMessageRes", "_topButtonMessageRes", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;II)Lbr/com/xpinc/finance/financecomponents/bottomsheet/portabilitycontest/model/PortabilityContestBottomSheetVO$Text;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getDescription", "I", "get_bottomButtonMessageRes", "get_topButtonMessageRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Text extends PortabilityContestBottomSheetVO {
        public static final Parcelable.Creator<Text> CREATOR = new Creator();
        private static int ColorUtils = 1;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        private static int IsEnabledMessageCompanion;
        private final int _bottomButtonMessageRes;
        private final int _topButtonMessageRes;
        private final String description;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Text(String str, String str2, int i, int i2) {
            super(i, i2, null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.title = str;
            this.description = str2;
            this._bottomButtonMessageRes = i;
            this._topButtonMessageRes = i2;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 51;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(dest, "");
            if (i3 == 0) {
                dest.writeString(this.title);
                dest.writeString(this.description);
                dest.writeInt(this._bottomButtonMessageRes);
                dest.writeInt(this._topButtonMessageRes);
                int i4 = 26 / 0;
            } else {
                dest.writeString(this.title);
                dest.writeString(this.description);
                dest.writeInt(this._bottomButtonMessageRes);
                dest.writeInt(this._topButtonMessageRes);
            }
            int i5 = FlutterError + 63;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.title;
            String str2 = this.description;
            int i2 = this._bottomButtonMessageRes;
            int i3 = this._topButtonMessageRes;
            StringBuilder sb = new StringBuilder("Text(title=");
            sb.append(str);
            sb.append(", description=");
            sb.append(str2);
            sb.append(", _bottomButtonMessageRes=");
            sb.append(i2);
            sb.append(", _topButtonMessageRes=");
            sb.append(i3);
            sb.append(")");
            String string = sb.toString();
            int i4 = FlutterError + 11;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 13;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this._bottomButtonMessageRes) * 31) + this._topButtonMessageRes;
            int i4 = IsEnabledMessageCompanion + 73;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final int get_topButtonMessageRes() {
            int i = 2 % 2;
            int i2 = FlutterError + 15;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this._topButtonMessageRes;
            int i6 = i3 + 47;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int get_bottomButtonMessageRes() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 85;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this._bottomButtonMessageRes;
            int i6 = i2 + 27;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 67;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.title;
            int i5 = i2 + 37;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getDescription() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 119;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.description;
            int i5 = i2 + 47;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError + 1;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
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
                int i3 = FlutterError + 45;
                IsEnabledMessageCompanion = i3 % 128;
                return i3 % 2 != 0;
            }
            if (Intrinsics.areEqual(this.description, text.description)) {
                return this._bottomButtonMessageRes == text._bottomButtonMessageRes && this._topButtonMessageRes == text._topButtonMessageRes;
            }
            int i4 = IsEnabledMessageCompanion + 69;
            FlutterError = i4 % 128;
            return i4 % 2 == 0;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = FlutterError + 101;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 47;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return 0;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Text copy(String title, String description, int _bottomButtonMessageRes, int _topButtonMessageRes) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(description, "");
            Text text = new Text(title, description, _bottomButtonMessageRes, _topButtonMessageRes);
            int i2 = IsEnabledMessageCompanion + 75;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 45 / 0;
            }
            return text;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Text> {
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Text[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 103;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return ColorUtils(i);
                }
                ColorUtils(i);
                throw null;
            }

            private static Text[] ColorUtils(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 35;
                IsEnabledMessageCompanion = i3 % 128;
                Text[] textArr = new Text[i];
                if (i3 % 2 != 0) {
                    return textArr;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Text createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 65;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return ColorUtils(parcel);
                }
                ColorUtils(parcel);
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static Text ColorUtils(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                Text text = new Text(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt());
                int i2 = IsEnabledMessageCompanion + 19;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return text;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        public final int component4() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 49;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = this._topButtonMessageRes;
            int i6 = i3 + 119;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return i5;
            }
            throw null;
        }

        public final int component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 105;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this._bottomButtonMessageRes;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = FlutterError + 41;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.description;
            int i4 = i3 + 81;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 93;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.title;
            int i4 = i3 + 33;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public static /* synthetic */ Text copy$default(Text text, String str, String str2, int i, int i2, int i3, Object obj) {
            int i4 = 2 % 2;
            if ((i3 & 1) != 0) {
                int i5 = IsEnabledMessageCompanion + 105;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    String str3 = text.title;
                    throw null;
                }
                str = text.title;
            }
            if ((i3 & 2) != 0) {
                str2 = text.description;
            }
            if ((i3 & 4) != 0) {
                int i6 = IsEnabledMessageCompanion + 17;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                i = text._bottomButtonMessageRes;
            }
            if ((i3 & 8) != 0) {
                i2 = text._topButtonMessageRes;
            }
            return text.copy(str, str2, i, i2);
        }

        static {
            int i = ColorUtils + 123;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    public final int getTopButtonMessageRes() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.topButtonMessageRes;
        if (i3 != 0) {
            int i5 = 18 / 0;
        }
        return i4;
    }

    public final int getBottomButtonMessageRes() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.bottomButtonMessageRes;
        int i6 = i2 + 105;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public /* synthetic */ PortabilityContestBottomSheetVO(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2);
    }
}
