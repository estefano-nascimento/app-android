package br.com.xpinc.acquisition.components.toolbar.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarInfoComponentVO;", "", "", "label", "icon", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "androidAction", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;)Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarInfoComponentVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getIcon", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionActionVO;", "getAndroidAction", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionToolbarInfoComponentVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionToolbarInfoComponentVO DEFAULT = new AcquisitionToolbarInfoComponentVO("", "", AcquisitionActionVO.INSTANCE.getDEFAULT());
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private final AcquisitionActionVO androidAction;
    private final String icon;
    private final String label;

    public AcquisitionToolbarInfoComponentVO(String str, String str2, AcquisitionActionVO acquisitionActionVO) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(acquisitionActionVO, "");
        this.label = str;
        this.icon = str2;
        this.androidAction = acquisitionActionVO;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarInfoComponentVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarInfoComponentVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarInfoComponentVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionToolbarInfoComponentVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public final AcquisitionToolbarInfoComponentVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 21;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionToolbarInfoComponentVO acquisitionToolbarInfoComponentVOAccess$getDEFAULT$cp = AcquisitionToolbarInfoComponentVO.access$getDEFAULT$cp();
            int i4 = IsEnabledMessageCompanion + 99;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 28 / 0;
            }
            return acquisitionToolbarInfoComponentVOAccess$getDEFAULT$cp;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 109;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        String str2 = this.icon;
        AcquisitionActionVO acquisitionActionVO = this.androidAction;
        StringBuilder sb = new StringBuilder("AcquisitionToolbarInfoComponentVO(label=");
        sb.append(str);
        sb.append(", icon=");
        sb.append(str2);
        sb.append(", androidAction=");
        sb.append(acquisitionActionVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((this.label.hashCode() << 46) - this.icon.hashCode()) - 122) >>> this.androidAction.hashCode() : (((this.label.hashCode() * 31) + this.icon.hashCode()) * 31) + this.androidAction.hashCode();
        int i3 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 53;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getIcon() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.icon;
            int i4 = 9 / 0;
        } else {
            str = this.icon;
        }
        int i5 = i2 + 103;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final AcquisitionActionVO getAndroidAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.androidAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 71;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionToolbarInfoComponentVO)) {
            int i4 = i2 + 95;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        AcquisitionToolbarInfoComponentVO acquisitionToolbarInfoComponentVO = (AcquisitionToolbarInfoComponentVO) other;
        if (!Intrinsics.areEqual(this.label, acquisitionToolbarInfoComponentVO.label) || !Intrinsics.areEqual(this.icon, acquisitionToolbarInfoComponentVO.icon)) {
            return false;
        }
        if (Intrinsics.areEqual(this.androidAction, acquisitionToolbarInfoComponentVO.androidAction)) {
            return true;
        }
        int i6 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final AcquisitionToolbarInfoComponentVO copy(String label, String icon, AcquisitionActionVO androidAction) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(icon, "");
        Intrinsics.checkNotNullParameter(androidAction, "");
        AcquisitionToolbarInfoComponentVO acquisitionToolbarInfoComponentVO = new AcquisitionToolbarInfoComponentVO(label, icon, androidAction);
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionToolbarInfoComponentVO;
    }

    public final AcquisitionActionVO component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 95;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionActionVO acquisitionActionVO = this.androidAction;
        int i5 = i2 + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionActionVO;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.icon;
        int i5 = i3 + 125;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 32 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 99;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionToolbarInfoComponentVO copy$default(AcquisitionToolbarInfoComponentVO acquisitionToolbarInfoComponentVO, String str, String str2, AcquisitionActionVO acquisitionActionVO, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 71;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = acquisitionToolbarInfoComponentVO.label;
            int i6 = i3 + 121;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 3 / 2;
            }
        }
        if ((i & 2) != 0) {
            str2 = acquisitionToolbarInfoComponentVO.icon;
        }
        if ((i & 4) != 0) {
            acquisitionActionVO = acquisitionToolbarInfoComponentVO.androidAction;
        }
        return acquisitionToolbarInfoComponentVO.copy(str, str2, acquisitionActionVO);
    }

    public static final /* synthetic */ AcquisitionToolbarInfoComponentVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return DEFAULT;
        }
        throw null;
    }
}
