package br.com.xpinc.acquisition.components.model.types;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000 \t2\u00020\u0001:\u0005\n\u000b\f\r\tB\u0013\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0004\u000e\u000f\u0010\u0011"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType;", "", "", "type", "<init>", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getType", "()Ljava/lang/Integer;", "Companion", "Fgc", "ActiveCategory", "FgcAndActiveCategory", "UnknownType", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType$ActiveCategory;", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType$Fgc;", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType$FgcAndActiveCategory;", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType$UnknownType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AcquisitionTermType {
    private static final int ACTIVE_CATEGORY = 2;
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int FGC = 1;
    private static final int FGC_AND_ACTIVE_CATEGORY = 3;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Integer type;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType$Fgc;", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Fgc extends AcquisitionTermType {
        private static int FlutterError = 0;
        public static final Fgc INSTANCE = new Fgc();
        private static int IsEnabledMessageCompanion = 1;

        private Fgc() {
            super(1, null);
        }

        static {
            int i = IsEnabledMessageCompanion + 81;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                int i2 = 30 / 0;
            }
        }
    }

    private AcquisitionTermType(Integer num) {
        this.type = num;
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType$ActiveCategory;", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ActiveCategory extends AcquisitionTermType {
        public static final ActiveCategory INSTANCE = new ActiveCategory();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private ActiveCategory() {
            super(2, null);
        }

        static {
            int i = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType$FgcAndActiveCategory;", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FgcAndActiveCategory extends AcquisitionTermType {
        private static int FlutterError = 0;
        public static final FgcAndActiveCategory INSTANCE = new FgcAndActiveCategory();
        private static int IsEnabledMessage = 1;

        private FgcAndActiveCategory() {
            super(3, null);
        }

        static {
            int i = FlutterError + 17;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType$UnknownType;", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType;", "", "code", "<init>", "(Ljava/lang/Integer;)V", "component1", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/Integer;)Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType$UnknownType;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getCode"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class UnknownType extends AcquisitionTermType {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;
        private final Integer code;

        public UnknownType(Integer num) {
            super(num, null);
            this.code = num;
        }

        public final String toString() {
            int i = 2 % 2;
            Integer num = this.code;
            StringBuilder sb = new StringBuilder("UnknownType(code=");
            sb.append(num);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 61;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            Integer num = this.code;
            if (num != null) {
                int iHashCode = num.hashCode();
                int i2 = IsEnabledMessageCompanion + 7;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return iHashCode;
            }
            int i4 = IsEnabledMessageCompanion + 89;
            int i5 = i4 % 128;
            ColorUtilsCompanion = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 3;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return 0;
        }

        public final Integer getCode() {
            Integer num;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 115;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                num = this.code;
                int i4 = 8 / 0;
            } else {
                num = this.code;
            }
            int i5 = i2 + 69;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 81 / 0;
            }
            return num;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 29;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (other instanceof UnknownType) {
                if (Intrinsics.areEqual(this.code, ((UnknownType) other).code)) {
                    return true;
                }
                int i4 = IsEnabledMessageCompanion + 13;
                ColorUtilsCompanion = i4 % 128;
                return i4 % 2 == 0;
            }
            int i5 = ColorUtilsCompanion + 13;
            int i6 = i5 % 128;
            IsEnabledMessageCompanion = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 89;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                return false;
            }
            throw null;
        }

        public final UnknownType copy(Integer code) {
            int i = 2 % 2;
            UnknownType unknownType = new UnknownType(code);
            int i2 = IsEnabledMessageCompanion + 39;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return unknownType;
        }

        public final Integer component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 91;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            Integer num = this.code;
            int i4 = i2 + 117;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return num;
        }

        public static /* synthetic */ UnknownType copy$default(UnknownType unknownType, Integer num, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtilsCompanion + 29;
                int i4 = i3 % 128;
                IsEnabledMessageCompanion = i4;
                int i5 = i3 % 2;
                num = unknownType.code;
                int i6 = i4 + 85;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            UnknownType unknownTypeCopy = unknownType.copy(num);
            int i8 = IsEnabledMessageCompanion + 7;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return unknownTypeCopy;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\n"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType;", "ColorUtilsCompanion", "(Ljava/lang/Integer;)Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType;", "FGC", "I", "ACTIVE_CATEGORY", "FGC_AND_ACTIVE_CATEGORY"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        public static AcquisitionTermType ColorUtilsCompanion(Integer p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 87;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (p0 != null && p0.intValue() == 1) {
                int i4 = ColorUtils + 37;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return Fgc.INSTANCE;
            }
            if (p0 == null || p0.intValue() != 2) {
                return (p0 == null || p0.intValue() != 3) ? new UnknownType(p0) : FgcAndActiveCategory.INSTANCE;
            }
            int i6 = ColorUtils + 59;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return ActiveCategory.INSTANCE;
            }
            ActiveCategory activeCategory = ActiveCategory.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final Integer getType() {
        Integer num;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 45;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            num = this.type;
            int i4 = 84 / 0;
        } else {
            num = this.type;
        }
        int i5 = i2 + 121;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public /* synthetic */ AcquisitionTermType(Integer num, DefaultConstructorMarker defaultConstructorMarker) {
        this(num);
    }

    static {
        int i = IsEnabledMessageCompanion + 19;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 93 / 0;
        }
    }
}
