package br.com.xpinc.acquisition.base.error.presentation.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorLinkTextVO;", "", "", "label", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "action", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;)Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorLinkTextVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "getAction", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionErrorLinkTextVO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionErrorLinkTextVO DEFAULT = new AcquisitionErrorLinkTextVO("", AcquisitionActionVO.INSTANCE.getDEFAULT());
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;
    private final AcquisitionActionVO action;
    private final String label;

    public AcquisitionErrorLinkTextVO(String str, AcquisitionActionVO acquisitionActionVO) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(acquisitionActionVO, "");
        this.label = str;
        this.action = acquisitionActionVO;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorLinkTextVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorLinkTextVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorLinkTextVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/base/error/presentation/model/AcquisitionErrorLinkTextVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        public final AcquisitionErrorLinkTextVO getDEFAULT() {
            AcquisitionErrorLinkTextVO acquisitionErrorLinkTextVOAccess$getDEFAULT$cp;
            int i = 2 % 2;
            int i2 = FlutterError + 123;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                acquisitionErrorLinkTextVOAccess$getDEFAULT$cp = AcquisitionErrorLinkTextVO.access$getDEFAULT$cp();
                int i3 = 21 / 0;
            } else {
                acquisitionErrorLinkTextVOAccess$getDEFAULT$cp = AcquisitionErrorLinkTextVO.access$getDEFAULT$cp();
            }
            int i4 = FlutterError + 69;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return acquisitionErrorLinkTextVOAccess$getDEFAULT$cp;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 79;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        AcquisitionActionVO acquisitionActionVO = this.action;
        StringBuilder sb = new StringBuilder("AcquisitionErrorLinkTextVO(label=");
        sb.append(str);
        sb.append(", action=");
        sb.append(acquisitionActionVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.label.hashCode();
        return i3 != 0 ? (iHashCode * 7) >>> this.action.hashCode() : (iHashCode * 31) + this.action.hashCode();
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionActionVO getAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AcquisitionActionVO acquisitionActionVO = this.action;
        int i5 = i3 + 5;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionActionVO;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorLinkTextVO) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r1 = r1 + 39;
        br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorLinkTextVO.FlutterError = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.label, ((br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorLinkTextVO) r6).label) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.action, r6.action)) == true) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        r6 = br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorLinkTextVO.ColorUtilsCompanion + 39;
        br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorLinkTextVO.FlutterError = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorLinkTextVO.ColorUtilsCompanion
            int r2 = r1 + 97
            int r3 = r2 % 128
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorLinkTextVO.FlutterError = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            r2 = 98
            int r2 = r2 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r2 = r6 instanceof br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorLinkTextVO
            if (r2 != 0) goto L25
            int r1 = r1 + 39
            int r6 = r1 % 128
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorLinkTextVO.FlutterError = r6
            int r1 = r1 % r0
            return r4
        L25:
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorLinkTextVO r6 = (br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorLinkTextVO) r6
            java.lang.String r1 = r5.label
            java.lang.String r2 = r6.label
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L32
            return r4
        L32:
            br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO r1 = r5.action
            br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO r6 = r6.action
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            r6 = r6 ^ r3
            if (r6 == r3) goto L47
            int r6 = br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorLinkTextVO.ColorUtilsCompanion
            int r6 = r6 + 39
            int r1 = r6 % 128
            br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorLinkTextVO.FlutterError = r1
            int r6 = r6 % r0
            return r3
        L47:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.base.error.presentation.model.AcquisitionErrorLinkTextVO.equals(java.lang.Object):boolean");
    }

    public final AcquisitionErrorLinkTextVO copy(String label, AcquisitionActionVO action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(action, "");
        AcquisitionErrorLinkTextVO acquisitionErrorLinkTextVO = new AcquisitionErrorLinkTextVO(label, action);
        int i2 = ColorUtilsCompanion + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionErrorLinkTextVO;
        }
        throw null;
    }

    public final AcquisitionActionVO component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AcquisitionActionVO acquisitionActionVO = this.action;
        int i5 = i3 + 79;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionActionVO;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.label;
        if (i3 == 0) {
            int i4 = 40 / 0;
        }
        return str;
    }

    public static /* synthetic */ AcquisitionErrorLinkTextVO copy$default(AcquisitionErrorLinkTextVO acquisitionErrorLinkTextVO, String str, AcquisitionActionVO acquisitionActionVO, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 125;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = acquisitionErrorLinkTextVO.label;
        }
        if ((i & 2) != 0) {
            int i6 = i4 + 13;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                AcquisitionActionVO acquisitionActionVO2 = acquisitionErrorLinkTextVO.action;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            acquisitionActionVO = acquisitionErrorLinkTextVO.action;
        }
        return acquisitionErrorLinkTextVO.copy(str, acquisitionActionVO);
    }

    public static final /* synthetic */ AcquisitionErrorLinkTextVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AcquisitionErrorLinkTextVO acquisitionErrorLinkTextVO = DEFAULT;
        if (i3 != 0) {
            int i4 = 20 / 0;
        }
        return acquisitionErrorLinkTextVO;
    }
}
