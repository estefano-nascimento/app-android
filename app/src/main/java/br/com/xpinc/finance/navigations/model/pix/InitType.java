package br.com.xpinc.finance.navigations.model.pix;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0001\u0002\u0082\u0001\u0001\u0003"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/InitType;", "", "CopyAndPaste", "Lbr/com/xpinc/finance/navigations/model/pix/InitType$CopyAndPaste;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface InitType {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/InitType$CopyAndPaste;", "Lbr/com/xpinc/finance/navigations/model/pix/InitType;", "", "value", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/pix/InitType$CopyAndPaste;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class CopyAndPaste implements InitType {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private final String value;

        public CopyAndPaste(String str) {
            Intrinsics.checkNotNullParameter(str, "");
            this.value = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.value;
            StringBuilder sb = new StringBuilder("CopyAndPaste(value=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 13;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 77;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                iHashCode = this.value.hashCode();
                int i3 = 41 / 0;
            } else {
                iHashCode = this.value.hashCode();
            }
            int i4 = IsEnabledMessage + 49;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getValue() {
            String str;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 31;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                str = this.value;
                int i4 = 52 / 0;
            } else {
                str = this.value;
            }
            int i5 = i3 + 77;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof CopyAndPaste)) {
                int i2 = ColorUtilsCompanion + 109;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.value, ((CopyAndPaste) other).value)) {
                int i4 = IsEnabledMessage + 55;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            int i6 = ColorUtilsCompanion + 49;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 82 / 0;
            }
            return true;
        }

        public final CopyAndPaste copy(String value) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(value, "");
            CopyAndPaste copyAndPaste = new CopyAndPaste(value);
            int i2 = ColorUtilsCompanion + 35;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return copyAndPaste;
            }
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 7;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            String str = this.value;
            int i4 = i2 + 105;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public static /* synthetic */ CopyAndPaste copy$default(CopyAndPaste copyAndPaste, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 101;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 27;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                str = copyAndPaste.value;
            }
            return copyAndPaste.copy(str);
        }
    }
}
