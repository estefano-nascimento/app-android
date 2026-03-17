package br.com.xpinc.finance.navigations.model.pix;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/ToPixChargeNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lbr/com/xpinc/finance/navigations/model/pix/PixChargeVO;", "vo", "<init>", "(Lbr/com/xpinc/finance/navigations/model/pix/PixChargeVO;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/pix/PixChargeVO;", "copy", "(Lbr/com/xpinc/finance/navigations/model/pix/PixChargeVO;)Lbr/com/xpinc/finance/navigations/model/pix/ToPixChargeNavDirection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/navigations/model/pix/PixChargeVO;", "getVo"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToPixChargeNavDirection implements NavDirection {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final PixChargeVO vo;

    public ToPixChargeNavDirection(PixChargeVO pixChargeVO) {
        Intrinsics.checkNotNullParameter(pixChargeVO, "");
        this.vo = pixChargeVO;
    }

    public final String toString() {
        int i = 2 % 2;
        PixChargeVO pixChargeVO = this.vo;
        StringBuilder sb = new StringBuilder("ToPixChargeNavDirection(vo=");
        sb.append(pixChargeVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.vo.hashCode();
            throw null;
        }
        int iHashCode = this.vo.hashCode();
        int i3 = IsEnabledMessage + 77;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 81 / 0;
        }
        return iHashCode;
    }

    public final PixChargeVO getVo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        PixChargeVO pixChargeVO = this.vo;
        int i4 = i3 + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return pixChargeVO;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToPixChargeNavDirection)) {
            int i2 = IsEnabledMessage + 51;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.vo, ((ToPixChargeNavDirection) other).vo)) {
            return true;
        }
        int i4 = IsEnabledMessage + 59;
        int i5 = i4 % 128;
        FlutterError = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 21;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final ToPixChargeNavDirection copy(PixChargeVO vo) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(vo, "");
        ToPixChargeNavDirection toPixChargeNavDirection = new ToPixChargeNavDirection(vo);
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return toPixChargeNavDirection;
    }

    public final PixChargeVO component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PixChargeVO pixChargeVO = this.vo;
        if (i3 == 0) {
            int i4 = 38 / 0;
        }
        return pixChargeVO;
    }

    public static /* synthetic */ ToPixChargeNavDirection copy$default(ToPixChargeNavDirection toPixChargeNavDirection, PixChargeVO pixChargeVO, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if ((i & 1) != 0) {
            pixChargeVO = toPixChargeNavDirection.vo;
        }
        ToPixChargeNavDirection toPixChargeNavDirectionCopy = toPixChargeNavDirection.copy(pixChargeVO);
        int i5 = FlutterError + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return toPixChargeNavDirectionCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
