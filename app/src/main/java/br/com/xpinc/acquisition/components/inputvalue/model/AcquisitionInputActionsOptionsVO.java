package br.com.xpinc.acquisition.components.inputvalue.model;

import com.xpinc.soma.buttons.model.Action;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputActionsOptionsVO;", "", "", "title", "value", "Lcom/xpinc/soma/buttons/model/Action$Operation;", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/xpinc/soma/buttons/model/Action$Operation;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/xpinc/soma/buttons/model/Action$Operation;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/xpinc/soma/buttons/model/Action$Operation;)Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputActionsOptionsVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getValue", "Lcom/xpinc/soma/buttons/model/Action$Operation;", "getAction", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionInputActionsOptionsVO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final AcquisitionInputActionsOptionsVO DEFAULT = new AcquisitionInputActionsOptionsVO("", "", Action.Operation.UNKNOWN);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Action.Operation action;
    private final String title;
    private final String value;

    public AcquisitionInputActionsOptionsVO(String str, String str2, Action.Operation operation) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(operation, "");
        this.title = str;
        this.value = str2;
        this.action = operation;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputActionsOptionsVO$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputActionsOptionsVO;", "DEFAULT", "Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputActionsOptionsVO;", "getDEFAULT", "()Lbr/com/xpinc/acquisition/components/inputvalue/model/AcquisitionInputActionsOptionsVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        public final AcquisitionInputActionsOptionsVO getDEFAULT() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 37;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionInputActionsOptionsVO acquisitionInputActionsOptionsVOAccess$getDEFAULT$cp = AcquisitionInputActionsOptionsVO.access$getDEFAULT$cp();
            int i4 = ColorUtilsCompanion + 93;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return acquisitionInputActionsOptionsVOAccess$getDEFAULT$cp;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.value;
        Action.Operation operation = this.action;
        StringBuilder sb = new StringBuilder("AcquisitionInputActionsOptionsVO(title=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", action=");
        sb.append(operation);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        IsEnabledMessage = i2 % 128;
        int iHashCode = (i2 % 2 != 0 ? ((this.title.hashCode() - 68) / this.value.hashCode()) >> 67 : ((this.title.hashCode() * 31) + this.value.hashCode()) * 31) + this.action.hashCode();
        int i3 = IsEnabledMessage + 91;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Action.Operation getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Action.Operation operation = this.action;
        int i5 = i3 + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return operation;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 9;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (other instanceof AcquisitionInputActionsOptionsVO) {
            AcquisitionInputActionsOptionsVO acquisitionInputActionsOptionsVO = (AcquisitionInputActionsOptionsVO) other;
            if (!Intrinsics.areEqual(this.title, acquisitionInputActionsOptionsVO.title) || !Intrinsics.areEqual(this.value, acquisitionInputActionsOptionsVO.value)) {
                return false;
            }
            if (this.action == acquisitionInputActionsOptionsVO.action) {
                return true;
            }
            int i4 = ColorUtils + 31;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        return false;
    }

    public final AcquisitionInputActionsOptionsVO copy(String title, String value, Action.Operation action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(value, "");
        Intrinsics.checkNotNullParameter(action, "");
        AcquisitionInputActionsOptionsVO acquisitionInputActionsOptionsVO = new AcquisitionInputActionsOptionsVO(title, value, action);
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionInputActionsOptionsVO;
    }

    public final Action.Operation component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.action;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.value;
        if (i3 != 0) {
            int i4 = 28 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionInputActionsOptionsVO copy$default(AcquisitionInputActionsOptionsVO acquisitionInputActionsOptionsVO, String str, String str2, Action.Operation operation, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 39;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = acquisitionInputActionsOptionsVO.title;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 47;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str2 = acquisitionInputActionsOptionsVO.value;
        }
        if ((i & 4) != 0) {
            operation = acquisitionInputActionsOptionsVO.action;
            int i8 = i3 + 31;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
        }
        return acquisitionInputActionsOptionsVO.copy(str, str2, operation);
    }

    public static final /* synthetic */ AcquisitionInputActionsOptionsVO access$getDEFAULT$cp() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionInputActionsOptionsVO acquisitionInputActionsOptionsVO = DEFAULT;
        int i5 = i3 + 121;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionInputActionsOptionsVO;
    }
}
