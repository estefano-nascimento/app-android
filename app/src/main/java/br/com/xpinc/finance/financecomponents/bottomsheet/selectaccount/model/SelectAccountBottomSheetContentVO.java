package br.com.xpinc.finance.financecomponents.bottomsheet.selectaccount.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J>\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\fJ\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\fR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/bottomsheet/selectaccount/model/SelectAccountBottomSheetContentVO;", "Landroid/os/Parcelable;", "", "titleRes", "descriptionRes", "buttonRes", "", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/selectaccount/model/AccountVO;", "accountsVO", "<init>", "(IIILjava/util/List;)V", "component1", "()I", "component2", "component3", "component4", "()Ljava/util/List;", "copy", "(IIILjava/util/List;)Lbr/com/xpinc/finance/financecomponents/bottomsheet/selectaccount/model/SelectAccountBottomSheetContentVO;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getTitleRes", "getDescriptionRes", "getButtonRes", "Ljava/util/List;", "getAccountsVO"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SelectAccountBottomSheetContentVO implements Parcelable {
    public static final Parcelable.Creator<SelectAccountBottomSheetContentVO> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final List<AccountVO> accountsVO;
    private final int buttonRes;
    private final int descriptionRes;
    private final int titleRes;

    public SelectAccountBottomSheetContentVO(int i, int i2, int i3, List<AccountVO> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.titleRes = i;
        this.descriptionRes = i2;
        this.buttonRes = i3;
        this.accountsVO = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeInt(this.titleRes);
        dest.writeInt(this.descriptionRes);
        dest.writeInt(this.buttonRes);
        List<AccountVO> list = this.accountsVO;
        dest.writeInt(list.size());
        Iterator<AccountVO> it = list.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                int i4 = FlutterError + 41;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
            int i5 = IsEnabledMessage + 117;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                it.next().writeToParcel(dest, flags);
                obj.hashCode();
                throw null;
            }
            it.next().writeToParcel(dest, flags);
        }
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.titleRes;
        int i3 = this.descriptionRes;
        int i4 = this.buttonRes;
        List<AccountVO> list = this.accountsVO;
        StringBuilder sb = new StringBuilder("SelectAccountBottomSheetContentVO(titleRes=");
        sb.append(i2);
        sb.append(", descriptionRes=");
        sb.append(i3);
        sb.append(", buttonRes=");
        sb.append(i4);
        sb.append(", accountsVO=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i5 = FlutterError + 49;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessage = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (((((this.titleRes % 111) >>> this.descriptionRes) >>> 67) - this.buttonRes) % 46) / this.accountsVO.hashCode() : (((((this.titleRes * 31) + this.descriptionRes) * 31) + this.buttonRes) * 31) + this.accountsVO.hashCode();
        int i3 = IsEnabledMessage + 13;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final int getTitleRes() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.titleRes;
        int i5 = i2 + 25;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int getDescriptionRes() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.descriptionRes;
        int i6 = i2 + 3;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getButtonRes() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.buttonRes;
        int i6 = i3 + 121;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final List<AccountVO> getAccountsVO() {
        List<AccountVO> list;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            list = this.accountsVO;
            int i4 = 67 / 0;
        } else {
            list = this.accountsVO;
        }
        int i5 = i2 + 47;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 23 / 0;
        }
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectAccountBottomSheetContentVO)) {
            int i2 = IsEnabledMessage + 9;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return false;
            }
            throw null;
        }
        SelectAccountBottomSheetContentVO selectAccountBottomSheetContentVO = (SelectAccountBottomSheetContentVO) other;
        if (this.titleRes != selectAccountBottomSheetContentVO.titleRes) {
            return false;
        }
        if (this.descriptionRes != selectAccountBottomSheetContentVO.descriptionRes) {
            int i3 = IsEnabledMessage + 83;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (this.buttonRes != selectAccountBottomSheetContentVO.buttonRes) {
            return false;
        }
        if (Intrinsics.areEqual(this.accountsVO, selectAccountBottomSheetContentVO.accountsVO)) {
            return true;
        }
        int i5 = IsEnabledMessage + 91;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        return i2 % 2 != 0 ? 1 : 0;
    }

    public final SelectAccountBottomSheetContentVO copy(int titleRes, int descriptionRes, int buttonRes, List<AccountVO> accountsVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(accountsVO, "");
        SelectAccountBottomSheetContentVO selectAccountBottomSheetContentVO = new SelectAccountBottomSheetContentVO(titleRes, descriptionRes, buttonRes, accountsVO);
        int i2 = FlutterError + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return selectAccountBottomSheetContentVO;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SelectAccountBottomSheetContentVO> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SelectAccountBottomSheetContentVO[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 43;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            SelectAccountBottomSheetContentVO[] selectAccountBottomSheetContentVOArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = ColorUtilsCompanion + 123;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return selectAccountBottomSheetContentVOArrIsEnabledMessageCompanion;
        }

        private static SelectAccountBottomSheetContentVO[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 95;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            SelectAccountBottomSheetContentVO[] selectAccountBottomSheetContentVOArr = new SelectAccountBottomSheetContentVO[i];
            int i6 = i4 + 119;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return selectAccountBottomSheetContentVOArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SelectAccountBottomSheetContentVO createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 75;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            SelectAccountBottomSheetContentVO selectAccountBottomSheetContentVOColorUtils = ColorUtils(parcel);
            int i4 = IsEnabledMessageCompanion + 33;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return selectAccountBottomSheetContentVOColorUtils;
        }

        private static SelectAccountBottomSheetContentVO ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            int i5 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i5);
            int i6 = ColorUtilsCompanion + 1;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 0;
            while (i8 != i5) {
                int i9 = ColorUtilsCompanion + 3;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    arrayList.add(AccountVO.CREATOR.createFromParcel(parcel));
                    i8 += 48;
                } else {
                    arrayList.add(AccountVO.CREATOR.createFromParcel(parcel));
                    i8++;
                }
            }
            return new SelectAccountBottomSheetContentVO(i2, i3, i4, arrayList);
        }
    }

    public final List<AccountVO> component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        List<AccountVO> list = this.accountsVO;
        int i5 = i2 + 65;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 4 / 0;
        }
        return list;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.buttonRes;
        if (i3 != 0) {
            int i5 = 43 / 0;
        }
        return i4;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 83;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.descriptionRes;
        int i6 = i2 + 45;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 96 / 0;
        }
        return i5;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.titleRes;
        int i6 = i3 + 87;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SelectAccountBottomSheetContentVO copy$default(SelectAccountBottomSheetContentVO selectAccountBottomSheetContentVO, int i, int i2, int i3, List list, int i4, Object obj) {
        int i5 = 2 % 2;
        int i6 = IsEnabledMessage + 31;
        int i7 = i6 % 128;
        FlutterError = i7;
        int i8 = i6 % 2;
        if ((i4 & 1) != 0) {
            int i9 = i7 + 99;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            i = selectAccountBottomSheetContentVO.titleRes;
        }
        if ((i4 & 2) != 0) {
            i2 = selectAccountBottomSheetContentVO.descriptionRes;
            int i11 = IsEnabledMessage + 17;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
        }
        if ((i4 & 4) != 0) {
            int i13 = IsEnabledMessage + 77;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
            i3 = selectAccountBottomSheetContentVO.buttonRes;
        }
        if ((i4 & 8) != 0) {
            list = selectAccountBottomSheetContentVO.accountsVO;
        }
        return selectAccountBottomSheetContentVO.copy(i, i2, i3, list);
    }

    static {
        int i = ColorUtilsCompanion + 65;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 96 / 0;
        }
    }
}
