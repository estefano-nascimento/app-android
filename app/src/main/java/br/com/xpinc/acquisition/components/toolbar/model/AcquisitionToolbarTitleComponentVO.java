package br.com.xpinc.acquisition.components.toolbar.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarTitleComponentVO;", "", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "component", "<init>", "(Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;)V", "component1", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "copy", "(Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;)Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarTitleComponentVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "getComponent", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionToolbarTitleComponentVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionToolbarTitleComponentVO DEFAULT = new AcquisitionToolbarTitleComponentVO(AcquisitionComponentVO.INSTANCE.getDEFAULT());
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final AcquisitionComponentVO component;

    public AcquisitionToolbarTitleComponentVO(AcquisitionComponentVO acquisitionComponentVO) {
        Intrinsics.checkNotNullParameter(acquisitionComponentVO, "");
        this.component = acquisitionComponentVO;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarTitleComponentVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarTitleComponentVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarTitleComponentVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarTitleComponentVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public final AcquisitionToolbarTitleComponentVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = FlutterError + 41;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return AcquisitionToolbarTitleComponentVO.access$getDEFAULT$cp();
            }
            AcquisitionToolbarTitleComponentVO.access$getDEFAULT$cp();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 103;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            int i2 = 49 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        AcquisitionComponentVO acquisitionComponentVO = this.component;
        StringBuilder sb = new StringBuilder("AcquisitionToolbarTitleComponentVO(component=");
        sb.append(acquisitionComponentVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionComponentVO acquisitionComponentVO = this.component;
        if (i3 != 0) {
            return acquisitionComponentVO.hashCode();
        }
        acquisitionComponentVO.hashCode();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionComponentVO getComponent() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionComponentVO acquisitionComponentVO = this.component;
        if (i3 == 0) {
            int i4 = 60 / 0;
        }
        return acquisitionComponentVO;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 109;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if ((!(other instanceof AcquisitionToolbarTitleComponentVO)) || !Intrinsics.areEqual(this.component, ((AcquisitionToolbarTitleComponentVO) other).component)) {
            return false;
        }
        int i4 = IsEnabledMessage + 99;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    public final AcquisitionToolbarTitleComponentVO copy(AcquisitionComponentVO component) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(component, "");
        AcquisitionToolbarTitleComponentVO acquisitionToolbarTitleComponentVO = new AcquisitionToolbarTitleComponentVO(component);
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionToolbarTitleComponentVO;
    }

    public final AcquisitionComponentVO component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionComponentVO acquisitionComponentVO = this.component;
        int i5 = i3 + 111;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 18 / 0;
        }
        return acquisitionComponentVO;
    }

    public static /* synthetic */ AcquisitionToolbarTitleComponentVO copy$default(AcquisitionToolbarTitleComponentVO acquisitionToolbarTitleComponentVO, AcquisitionComponentVO acquisitionComponentVO, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 27;
        FlutterError = i3 % 128;
        int i4 = i & 1;
        if (i3 % 2 != 0 ? i4 != 0 : i4 != 0) {
            acquisitionComponentVO = acquisitionToolbarTitleComponentVO.component;
        }
        AcquisitionToolbarTitleComponentVO acquisitionToolbarTitleComponentVOCopy = acquisitionToolbarTitleComponentVO.copy(acquisitionComponentVO);
        int i5 = IsEnabledMessage + 35;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionToolbarTitleComponentVOCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static final /* synthetic */ AcquisitionToolbarTitleComponentVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionToolbarTitleComponentVO acquisitionToolbarTitleComponentVO = DEFAULT;
        int i5 = i2 + 39;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionToolbarTitleComponentVO;
    }
}
