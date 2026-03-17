package br.com.xpinc.finance.navigations.model.directdebit;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.finance.navigations.model.directdebit.model.DirectDebitFlow;
import br.com.xpinc.finance.navigations.model.directdebit.model.DirectDebitVO;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ$\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0011J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010!\u001a\u0004\b\"\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/directdebit/DirectDebitCancellationNavigation;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Landroid/os/Parcelable;", "Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitVO;", "directDebitVO", "Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitFlow;", "flow", "<init>", "(Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitVO;Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitFlow;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitVO;", "component2", "()Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitFlow;", "copy", "(Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitVO;Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitFlow;)Lbr/com/xpinc/finance/navigations/model/directdebit/DirectDebitCancellationNavigation;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitVO;", "getDirectDebitVO", "Lbr/com/xpinc/finance/navigations/model/directdebit/model/DirectDebitFlow;", "getFlow"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DirectDebitCancellationNavigation implements NavDirection, Parcelable {
    public static final Parcelable.Creator<DirectDebitCancellationNavigation> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final DirectDebitVO directDebitVO;
    private final DirectDebitFlow flow;

    public DirectDebitCancellationNavigation(DirectDebitVO directDebitVO, DirectDebitFlow directDebitFlow) {
        Intrinsics.checkNotNullParameter(directDebitVO, "");
        Intrinsics.checkNotNullParameter(directDebitFlow, "");
        this.directDebitVO = directDebitVO;
        this.flow = directDebitFlow;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            this.directDebitVO.writeToParcel(dest, flags);
            dest.writeParcelable(this.flow, flags);
            int i4 = 81 / 0;
        } else {
            this.directDebitVO.writeToParcel(dest, flags);
            dest.writeParcelable(this.flow, flags);
        }
        int i5 = ColorUtilsCompanion + 87;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        DirectDebitVO directDebitVO = this.directDebitVO;
        DirectDebitFlow directDebitFlow = this.flow;
        StringBuilder sb = new StringBuilder("DirectDebitCancellationNavigation(directDebitVO=");
        sb.append(directDebitVO);
        sb.append(", flow=");
        sb.append(directDebitFlow);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.directDebitVO.hashCode() * 31) + this.flow.hashCode();
        int i4 = FlutterError + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final DirectDebitFlow getFlow() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        DirectDebitFlow directDebitFlow = this.flow;
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 91 / 0;
        }
        return directDebitFlow;
    }

    public final DirectDebitVO getDirectDebitVO() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        DirectDebitVO directDebitVO = this.directDebitVO;
        int i5 = i3 + 23;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return directDebitVO;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DirectDebitCancellationNavigation)) {
            int i2 = FlutterError + 7;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        DirectDebitCancellationNavigation directDebitCancellationNavigation = (DirectDebitCancellationNavigation) other;
        if (!Intrinsics.areEqual(this.directDebitVO, directDebitCancellationNavigation.directDebitVO)) {
            int i4 = ColorUtilsCompanion + 33;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.flow, directDebitCancellationNavigation.flow)) {
            return true;
        }
        int i6 = FlutterError;
        int i7 = i6 + 111;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        int i9 = i6 + 77;
        ColorUtilsCompanion = i9 % 128;
        if (i9 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<DirectDebitCancellationNavigation> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DirectDebitCancellationNavigation[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 99;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                ColorUtilsCompanion(i);
                throw null;
            }
            DirectDebitCancellationNavigation[] directDebitCancellationNavigationArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i4 = IsEnabledMessageCompanion + 45;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 20 / 0;
            }
            return directDebitCancellationNavigationArrColorUtilsCompanion;
        }

        private static DirectDebitCancellationNavigation[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 61;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            DirectDebitCancellationNavigation[] directDebitCancellationNavigationArr = new DirectDebitCancellationNavigation[i];
            int i6 = i3 + 65;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return directDebitCancellationNavigationArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ DirectDebitCancellationNavigation createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 5;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return ColorUtilsCompanion(parcel);
            }
            ColorUtilsCompanion(parcel);
            throw null;
        }

        private static DirectDebitCancellationNavigation ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            DirectDebitCancellationNavigation directDebitCancellationNavigation = new DirectDebitCancellationNavigation(DirectDebitVO.CREATOR.createFromParcel(parcel), (DirectDebitFlow) parcel.readParcelable(DirectDebitCancellationNavigation.class.getClassLoader()));
            int i2 = IsEnabledMessageCompanion + 103;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return directDebitCancellationNavigation;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 93;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 25;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final DirectDebitCancellationNavigation copy(DirectDebitVO directDebitVO, DirectDebitFlow flow) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(directDebitVO, "");
        Intrinsics.checkNotNullParameter(flow, "");
        DirectDebitCancellationNavigation directDebitCancellationNavigation = new DirectDebitCancellationNavigation(directDebitVO, flow);
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return directDebitCancellationNavigation;
    }

    public final DirectDebitFlow component2() {
        DirectDebitFlow directDebitFlow;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            directDebitFlow = this.flow;
            int i4 = 31 / 0;
        } else {
            directDebitFlow = this.flow;
        }
        int i5 = i3 + 75;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return directDebitFlow;
    }

    public final DirectDebitVO component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.directDebitVO;
        }
        throw null;
    }

    public static /* synthetic */ DirectDebitCancellationNavigation copy$default(DirectDebitCancellationNavigation directDebitCancellationNavigation, DirectDebitVO directDebitVO, DirectDebitFlow directDebitFlow, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 31;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            directDebitVO = directDebitCancellationNavigation.directDebitVO;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 31;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                DirectDebitFlow directDebitFlow2 = directDebitCancellationNavigation.flow;
                throw null;
            }
            directDebitFlow = directDebitCancellationNavigation.flow;
        }
        return directDebitCancellationNavigation.copy(directDebitVO, directDebitFlow);
    }

    static {
        int i = IsEnabledMessage + 75;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
