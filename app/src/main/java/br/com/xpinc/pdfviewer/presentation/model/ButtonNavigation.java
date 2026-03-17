package br.com.xpinc.pdfviewer.presentation.model;

import android.content.Intent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation;", "", "<init>", "()V", "CloseAffinity", "CloseWithBundle", "CloseAffinityWithBundle", "Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation$CloseAffinity;", "Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation$CloseAffinityWithBundle;", "Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation$CloseWithBundle;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ButtonNavigation {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation$CloseAffinity;", "Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CloseAffinity extends ButtonNavigation {
        private static int ColorUtilsCompanion = 0;
        public static final CloseAffinity INSTANCE = new CloseAffinity();
        private static int IsEnabledMessage = 1;

        private CloseAffinity() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 93;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    private ButtonNavigation() {
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation$CloseWithBundle;", "Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation;", "Landroid/content/Intent;", "intent", "", "requestCode", "<init>", "(Landroid/content/Intent;Ljava/lang/Integer;)V", "component1", "()Landroid/content/Intent;", "component2", "()Ljava/lang/Integer;", "copy", "(Landroid/content/Intent;Ljava/lang/Integer;)Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation$CloseWithBundle;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroid/content/Intent;", "getIntent", "Ljava/lang/Integer;", "getRequestCode"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class CloseWithBundle extends ButtonNavigation {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        private final Intent intent;
        private final Integer requestCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CloseWithBundle(Intent intent, Integer num) {
            super(null);
            Intrinsics.checkNotNullParameter(intent, "");
            this.intent = intent;
            this.requestCode = num;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ CloseWithBundle(Intent intent, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 2) != 0) {
                int i2 = ColorUtilsCompanion;
                int i3 = i2 + 93;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                int i5 = i2 + 89;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 2 % 2;
                }
                num = null;
            }
            this(intent, num);
        }

        public final String toString() {
            int i = 2 % 2;
            Intent intent = this.intent;
            Integer num = this.requestCode;
            StringBuilder sb = new StringBuilder("CloseWithBundle(intent=");
            sb.append(intent);
            sb.append(", requestCode=");
            sb.append(num);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 77;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtils + 45;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int iHashCode = this.intent.hashCode();
            Integer num = this.requestCode;
            if (num == null) {
                i = 0;
            } else {
                int iHashCode2 = num.hashCode();
                int i5 = ColorUtilsCompanion + 41;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 4 % 3;
                }
                i = iHashCode2;
            }
            return (iHashCode * 31) + i;
        }

        public final Integer getRequestCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 91;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Integer num = this.requestCode;
            int i4 = i3 + 25;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return num;
        }

        public final Intent getIntent() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 5;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.intent;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 79;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            if (this == other) {
                int i6 = i2 + 97;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return true;
            }
            if (!(other instanceof CloseWithBundle)) {
                int i8 = i4 + 87;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                return false;
            }
            CloseWithBundle closeWithBundle = (CloseWithBundle) other;
            if (!Intrinsics.areEqual(this.intent, closeWithBundle.intent)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.requestCode, closeWithBundle.requestCode)) {
                int i10 = ColorUtils;
                int i11 = i10 + 119;
                ColorUtilsCompanion = i11 % 128;
                z = i11 % 2 != 0;
                int i12 = i10 + 31;
                ColorUtilsCompanion = i12 % 128;
                int i13 = i12 % 2;
            }
            return z;
        }

        public final CloseWithBundle copy(Intent intent, Integer requestCode) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(intent, "");
            CloseWithBundle closeWithBundle = new CloseWithBundle(intent, requestCode);
            int i2 = ColorUtils + 21;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return closeWithBundle;
        }

        public final Integer component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 71;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Integer num = this.requestCode;
            int i5 = i2 + 61;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return num;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Intent component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 19;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intent intent = this.intent;
            int i4 = i3 + 11;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return intent;
        }

        public static /* synthetic */ CloseWithBundle copy$default(CloseWithBundle closeWithBundle, Intent intent, Integer num, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 69;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                intent = closeWithBundle.intent;
            }
            if ((i & 2) != 0) {
                int i6 = i4 + 13;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    Integer num2 = closeWithBundle.requestCode;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                num = closeWithBundle.requestCode;
            }
            return closeWithBundle.copy(intent, num);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation$CloseAffinityWithBundle;", "Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation;", "Landroid/content/Intent;", "intent", "", "requestCode", "<init>", "(Landroid/content/Intent;Ljava/lang/Integer;)V", "component1", "()Landroid/content/Intent;", "component2", "()Ljava/lang/Integer;", "copy", "(Landroid/content/Intent;Ljava/lang/Integer;)Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation$CloseAffinityWithBundle;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroid/content/Intent;", "getIntent", "Ljava/lang/Integer;", "getRequestCode"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class CloseAffinityWithBundle extends ButtonNavigation {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final Intent intent;
        private final Integer requestCode;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CloseAffinityWithBundle(Intent intent, Integer num) {
            super(null);
            Intrinsics.checkNotNullParameter(intent, "");
            this.intent = intent;
            this.requestCode = num;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ CloseAffinityWithBundle(Intent intent, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 2) != 0) {
                int i2 = IsEnabledMessageCompanion + 3;
                ColorUtils = i2 % 128;
                Object obj = null;
                if (i2 % 2 == 0) {
                    obj.hashCode();
                    throw null;
                }
                int i3 = 2 % 2;
                num = null;
            }
            this(intent, num);
        }

        public final String toString() {
            int i = 2 % 2;
            Intent intent = this.intent;
            Integer num = this.requestCode;
            StringBuilder sb = new StringBuilder("CloseAffinityWithBundle(intent=");
            sb.append(intent);
            sb.append(", requestCode=");
            sb.append(num);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 11;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtils + 67;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int iHashCode = this.intent.hashCode();
            Integer num = this.requestCode;
            if (num == null) {
                int i5 = IsEnabledMessageCompanion + 11;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                i = 0;
            } else {
                int iHashCode2 = num.hashCode();
                int i7 = IsEnabledMessageCompanion + 23;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                i = iHashCode2;
            }
            return (iHashCode * 31) + i;
        }

        public final Integer getRequestCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 5;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.requestCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Intent getIntent() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 123;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.intent;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtils + 51;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof CloseAffinityWithBundle)) {
                int i4 = ColorUtils + 17;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.intent, ((CloseAffinityWithBundle) other).intent)) {
                int i6 = IsEnabledMessageCompanion + 87;
                ColorUtils = i6 % 128;
                return i6 % 2 == 0;
            }
            if (!(!Intrinsics.areEqual(this.requestCode, r6.requestCode))) {
                return true;
            }
            int i7 = IsEnabledMessageCompanion + 49;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 66 / 0;
            }
            return false;
        }

        public final CloseAffinityWithBundle copy(Intent intent, Integer requestCode) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(intent, "");
            CloseAffinityWithBundle closeAffinityWithBundle = new CloseAffinityWithBundle(intent, requestCode);
            int i2 = IsEnabledMessageCompanion + 95;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return closeAffinityWithBundle;
            }
            throw null;
        }

        public final Integer component2() {
            int i = 2 % 2;
            int i2 = ColorUtils + 29;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            Integer num = this.requestCode;
            int i5 = i3 + 113;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return num;
            }
            throw null;
        }

        public final Intent component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 53;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.intent;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ CloseAffinityWithBundle copy$default(CloseAffinityWithBundle closeAffinityWithBundle, Intent intent, Integer num, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 13;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 19;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    Intent intent2 = closeAffinityWithBundle.intent;
                    throw null;
                }
                intent = closeAffinityWithBundle.intent;
            }
            if ((i & 2) != 0) {
                num = closeAffinityWithBundle.requestCode;
            }
            return closeAffinityWithBundle.copy(intent, num);
        }
    }

    public /* synthetic */ ButtonNavigation(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
