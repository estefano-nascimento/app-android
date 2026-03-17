package br.com.xpinc.acquisition.components.header.model;

import br.com.xpinc.acquisition.components.toolbar.model.AcquisitionProgressBarVO;
import br.com.xpinc.acquisition.components.toolbar.model.AcquisitionToolbarVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/components/header/model/AcquisitionHeaderVO;", "", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionProgressBarVO;", "progressBarVO", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;", "toolbarVO", "<init>", "(Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionProgressBarVO;Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;)V", "component1", "()Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionProgressBarVO;", "component2", "()Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;", "copy", "(Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionProgressBarVO;Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;)Lbr/com/xpinc/acquisition/components/header/model/AcquisitionHeaderVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionProgressBarVO;", "getProgressBarVO", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;", "getToolbarVO"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionHeaderVO {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final AcquisitionProgressBarVO progressBarVO;
    private final AcquisitionToolbarVO toolbarVO;

    public AcquisitionHeaderVO(AcquisitionProgressBarVO acquisitionProgressBarVO, AcquisitionToolbarVO acquisitionToolbarVO) {
        Intrinsics.checkNotNullParameter(acquisitionToolbarVO, "");
        this.progressBarVO = acquisitionProgressBarVO;
        this.toolbarVO = acquisitionToolbarVO;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionHeaderVO(AcquisitionProgressBarVO acquisitionProgressBarVO, AcquisitionToolbarVO acquisitionToolbarVO, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 107;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 111;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            acquisitionProgressBarVO = null;
        }
        this(acquisitionProgressBarVO, acquisitionToolbarVO);
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionProgressBarVO acquisitionProgressBarVO = this.progressBarVO;
        AcquisitionToolbarVO acquisitionToolbarVO = this.toolbarVO;
        StringBuilder sb = new StringBuilder("AcquisitionHeaderVO(progressBarVO=");
        sb.append(acquisitionProgressBarVO);
        sb.append(", toolbarVO=");
        sb.append(acquisitionToolbarVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        AcquisitionProgressBarVO acquisitionProgressBarVO = this.progressBarVO;
        if (acquisitionProgressBarVO == null) {
            int i3 = IsEnabledMessage + 23;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            int iHashCode = acquisitionProgressBarVO.hashCode();
            int i5 = IsEnabledMessageCompanion + 35;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            i = iHashCode;
        }
        return (i * 31) + this.toolbarVO.hashCode();
    }

    public final AcquisitionToolbarVO getToolbarVO() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionToolbarVO acquisitionToolbarVO = this.toolbarVO;
        int i4 = i3 + 99;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionToolbarVO;
    }

    public final AcquisitionProgressBarVO getProgressBarVO() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 53;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionProgressBarVO acquisitionProgressBarVO = this.progressBarVO;
        int i5 = i2 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionProgressBarVO;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionHeaderVO)) {
            int i2 = IsEnabledMessageCompanion + 63;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        AcquisitionHeaderVO acquisitionHeaderVO = (AcquisitionHeaderVO) other;
        if (!Intrinsics.areEqual(this.progressBarVO, acquisitionHeaderVO.progressBarVO)) {
            int i4 = IsEnabledMessage + 123;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.toolbarVO, acquisitionHeaderVO.toolbarVO)) {
            return false;
        }
        int i6 = IsEnabledMessage + 111;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    public final AcquisitionHeaderVO copy(AcquisitionProgressBarVO progressBarVO, AcquisitionToolbarVO toolbarVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(toolbarVO, "");
        AcquisitionHeaderVO acquisitionHeaderVO = new AcquisitionHeaderVO(progressBarVO, toolbarVO);
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionHeaderVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionToolbarVO component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.toolbarVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionProgressBarVO component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 49;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        AcquisitionProgressBarVO acquisitionProgressBarVO = this.progressBarVO;
        int i4 = i2 + 67;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionProgressBarVO;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionHeaderVO copy$default(AcquisitionHeaderVO acquisitionHeaderVO, AcquisitionProgressBarVO acquisitionProgressBarVO, AcquisitionToolbarVO acquisitionToolbarVO, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i3 + 7;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            acquisitionProgressBarVO = acquisitionHeaderVO.progressBarVO;
        }
        if ((i & 2) != 0) {
            acquisitionToolbarVO = acquisitionHeaderVO.toolbarVO;
        }
        return acquisitionHeaderVO.copy(acquisitionProgressBarVO, acquisitionToolbarVO);
    }
}
