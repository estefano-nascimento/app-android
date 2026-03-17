package br.com.xpinc.finance.digitalaccount.home.data.model;

import br.com.xpinc.finance.digitalaccount.service.model.PortabilityWidgetDataResponse;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/data/model/PortabilityWidgetInfoWrapper;", "", "", "hasSucceed", "Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetDataResponse;", "data", "<init>", "(ZLbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetDataResponse;)V", "component1", "()Z", "component2", "()Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetDataResponse;", "copy", "(ZLbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetDataResponse;)Lbr/com/xpinc/finance/digitalaccount/home/data/model/PortabilityWidgetInfoWrapper;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "getHasSucceed", "Lbr/com/xpinc/finance/digitalaccount/service/model/PortabilityWidgetDataResponse;", "getData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PortabilityWidgetInfoWrapper {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final PortabilityWidgetDataResponse data;
    private final boolean hasSucceed;

    public PortabilityWidgetInfoWrapper(boolean z, PortabilityWidgetDataResponse portabilityWidgetDataResponse) {
        this.hasSucceed = z;
        this.data = portabilityWidgetDataResponse;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.hasSucceed;
        PortabilityWidgetDataResponse portabilityWidgetDataResponse = this.data;
        StringBuilder sb = new StringBuilder("PortabilityWidgetInfoWrapper(hasSucceed=");
        sb.append(z);
        sb.append(", data=");
        sb.append(portabilityWidgetDataResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            UByte$$ExternalSyntheticBackport0.m(this.hasSucceed);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.hasSucceed);
        PortabilityWidgetDataResponse portabilityWidgetDataResponse = this.data;
        if (portabilityWidgetDataResponse == null) {
            int i3 = FlutterError + 5;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = portabilityWidgetDataResponse.hashCode();
        }
        return (iM * 31) + iHashCode;
    }

    public final boolean getHasSucceed() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.hasSucceed;
        }
        throw null;
    }

    public final PortabilityWidgetDataResponse getData() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.data;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 81;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 55;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof PortabilityWidgetInfoWrapper)) {
            int i7 = FlutterError + 31;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        PortabilityWidgetInfoWrapper portabilityWidgetInfoWrapper = (PortabilityWidgetInfoWrapper) other;
        if (this.hasSucceed != portabilityWidgetInfoWrapper.hasSucceed) {
            return false;
        }
        if (Intrinsics.areEqual(this.data, portabilityWidgetInfoWrapper.data)) {
            return true;
        }
        int i9 = FlutterError + 69;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final PortabilityWidgetInfoWrapper copy(boolean hasSucceed, PortabilityWidgetDataResponse data) {
        int i = 2 % 2;
        PortabilityWidgetInfoWrapper portabilityWidgetInfoWrapper = new PortabilityWidgetInfoWrapper(hasSucceed, data);
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 90 / 0;
        }
        return portabilityWidgetInfoWrapper;
    }

    public final PortabilityWidgetDataResponse component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        PortabilityWidgetDataResponse portabilityWidgetDataResponse = this.data;
        int i5 = i3 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 6 / 0;
        }
        return portabilityWidgetDataResponse;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.hasSucceed;
        }
        throw null;
    }

    public static /* synthetic */ PortabilityWidgetInfoWrapper copy$default(PortabilityWidgetInfoWrapper portabilityWidgetInfoWrapper, boolean z, PortabilityWidgetDataResponse portabilityWidgetDataResponse, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 55;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            z = portabilityWidgetInfoWrapper.hasSucceed;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 123;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            portabilityWidgetDataResponse = portabilityWidgetInfoWrapper.data;
        }
        PortabilityWidgetInfoWrapper portabilityWidgetInfoWrapperCopy = portabilityWidgetInfoWrapper.copy(z, portabilityWidgetDataResponse);
        int i7 = ColorUtils + 125;
        FlutterError = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 80 / 0;
        }
        return portabilityWidgetInfoWrapperCopy;
    }
}
