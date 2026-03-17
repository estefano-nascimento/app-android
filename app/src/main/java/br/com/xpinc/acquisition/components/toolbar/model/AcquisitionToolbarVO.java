package br.com.xpinc.acquisition.components.toolbar.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;", "", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarTitleComponentVO;", "titleComponent", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarInfoComponentVO;", "infoComponent", "<init>", "(Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarTitleComponentVO;Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarInfoComponentVO;)V", "component1", "()Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarTitleComponentVO;", "component2", "()Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarInfoComponentVO;", "copy", "(Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarTitleComponentVO;Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarInfoComponentVO;)Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarTitleComponentVO;", "getTitleComponent", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarInfoComponentVO;", "getInfoComponent", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionToolbarVO {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final AcquisitionToolbarVO DEFAULT = new AcquisitionToolbarVO(AcquisitionToolbarTitleComponentVO.INSTANCE.getDEFAULT(), AcquisitionToolbarInfoComponentVO.INSTANCE.getDEFAULT());
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final AcquisitionToolbarInfoComponentVO infoComponent;
    private final AcquisitionToolbarTitleComponentVO titleComponent;

    public AcquisitionToolbarVO(AcquisitionToolbarTitleComponentVO acquisitionToolbarTitleComponentVO, AcquisitionToolbarInfoComponentVO acquisitionToolbarInfoComponentVO) {
        Intrinsics.checkNotNullParameter(acquisitionToolbarTitleComponentVO, "");
        Intrinsics.checkNotNullParameter(acquisitionToolbarInfoComponentVO, "");
        this.titleComponent = acquisitionToolbarTitleComponentVO;
        this.infoComponent = acquisitionToolbarInfoComponentVO;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public final AcquisitionToolbarVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = ColorUtils + 61;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                AcquisitionToolbarVO.access$getDEFAULT$cp();
                throw null;
            }
            AcquisitionToolbarVO acquisitionToolbarVOAccess$getDEFAULT$cp = AcquisitionToolbarVO.access$getDEFAULT$cp();
            int i3 = ColorUtils + 27;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return acquisitionToolbarVOAccess$getDEFAULT$cp;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = FlutterError + 39;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionToolbarTitleComponentVO acquisitionToolbarTitleComponentVO = this.titleComponent;
        AcquisitionToolbarInfoComponentVO acquisitionToolbarInfoComponentVO = this.infoComponent;
        StringBuilder sb = new StringBuilder("AcquisitionToolbarVO(titleComponent=");
        sb.append(acquisitionToolbarTitleComponentVO);
        sb.append(", infoComponent=");
        sb.append(acquisitionToolbarInfoComponentVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.titleComponent.hashCode() * 31) + this.infoComponent.hashCode();
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionToolbarTitleComponentVO getTitleComponent() {
        AcquisitionToolbarTitleComponentVO acquisitionToolbarTitleComponentVO;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            acquisitionToolbarTitleComponentVO = this.titleComponent;
            int i4 = 87 / 0;
        } else {
            acquisitionToolbarTitleComponentVO = this.titleComponent;
        }
        int i5 = i3 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 14 / 0;
        }
        return acquisitionToolbarTitleComponentVO;
    }

    public final AcquisitionToolbarInfoComponentVO getInfoComponent() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 111;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionToolbarInfoComponentVO acquisitionToolbarInfoComponentVO = this.infoComponent;
        int i4 = i2 + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionToolbarInfoComponentVO;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionToolbarVO)) {
            return false;
        }
        AcquisitionToolbarVO acquisitionToolbarVO = (AcquisitionToolbarVO) other;
        if (!Intrinsics.areEqual(this.titleComponent, acquisitionToolbarVO.titleComponent) || !Intrinsics.areEqual(this.infoComponent, acquisitionToolbarVO.infoComponent)) {
            return false;
        }
        int i4 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    public final AcquisitionToolbarVO copy(AcquisitionToolbarTitleComponentVO titleComponent, AcquisitionToolbarInfoComponentVO infoComponent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(titleComponent, "");
        Intrinsics.checkNotNullParameter(infoComponent, "");
        AcquisitionToolbarVO acquisitionToolbarVO = new AcquisitionToolbarVO(titleComponent, infoComponent);
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionToolbarVO;
    }

    public final AcquisitionToolbarInfoComponentVO component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionToolbarInfoComponentVO acquisitionToolbarInfoComponentVO = this.infoComponent;
        int i5 = i3 + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionToolbarInfoComponentVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionToolbarTitleComponentVO component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionToolbarTitleComponentVO acquisitionToolbarTitleComponentVO = this.titleComponent;
        int i5 = i3 + 93;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionToolbarTitleComponentVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionToolbarVO copy$default(AcquisitionToolbarVO acquisitionToolbarVO, AcquisitionToolbarTitleComponentVO acquisitionToolbarTitleComponentVO, AcquisitionToolbarInfoComponentVO acquisitionToolbarInfoComponentVO, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 23;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                AcquisitionToolbarTitleComponentVO acquisitionToolbarTitleComponentVO2 = acquisitionToolbarVO.titleComponent;
                obj2.hashCode();
                throw null;
            }
            acquisitionToolbarTitleComponentVO = acquisitionToolbarVO.titleComponent;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 111;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                AcquisitionToolbarInfoComponentVO acquisitionToolbarInfoComponentVO2 = acquisitionToolbarVO.infoComponent;
                obj2.hashCode();
                throw null;
            }
            acquisitionToolbarInfoComponentVO = acquisitionToolbarVO.infoComponent;
        }
        AcquisitionToolbarVO acquisitionToolbarVOCopy = acquisitionToolbarVO.copy(acquisitionToolbarTitleComponentVO, acquisitionToolbarInfoComponentVO);
        int i5 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionToolbarVOCopy;
    }

    public static final /* synthetic */ AcquisitionToolbarVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionToolbarVO acquisitionToolbarVO = DEFAULT;
        int i5 = i3 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionToolbarVO;
    }
}
