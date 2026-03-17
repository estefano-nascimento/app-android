package br.com.xpinc.finance.activation.termsandcondition.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermActionVO;", "", "ShowTerm", "ReOpenLastShownTerm", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermActionVO$ReOpenLastShownTerm;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermActionVO$ShowTerm;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TermActionVO {

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermActionVO$ShowTerm;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermActionVO;", "", "content", "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermActionVO$ShowTerm;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getContent", "getId"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowTerm implements TermActionVO {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final String content;
        private final String id;

        public ShowTerm(String str, String str2) {
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            this.content = str;
            this.id = str2;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.content;
            String str2 = this.id;
            StringBuilder sb = new StringBuilder("ShowTerm(content=");
            sb.append(str);
            sb.append(", id=");
            sb.append(str2);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 85;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 51;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.content.hashCode() * 31) + this.id.hashCode();
            int i4 = ColorUtilsCompanion + 91;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final String getId() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 9;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.id;
            int i5 = i3 + 31;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getContent() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 37;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.content;
            int i5 = i3 + 109;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtilsCompanion + 67;
                IsEnabledMessage = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!(other instanceof ShowTerm)) {
                return false;
            }
            ShowTerm showTerm = (ShowTerm) other;
            if (Intrinsics.areEqual(this.content, showTerm.content)) {
                if (Intrinsics.areEqual(this.id, showTerm.id)) {
                    return true;
                }
                int i3 = ColorUtilsCompanion + 59;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            int i5 = ColorUtilsCompanion + 111;
            int i6 = i5 % 128;
            IsEnabledMessage = i6;
            boolean z = i5 % 2 != 0;
            int i7 = i6 + 85;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return z;
        }

        public final ShowTerm copy(String content, String id) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(content, "");
            Intrinsics.checkNotNullParameter(id, "");
            ShowTerm showTerm = new ShowTerm(content, id);
            int i2 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return showTerm;
            }
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 15;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.id;
            int i5 = i2 + 83;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 121;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.content;
            }
            throw null;
        }

        public static /* synthetic */ ShowTerm copy$default(ShowTerm showTerm, String str, String str2, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtilsCompanion + 31;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                str = showTerm.content;
            }
            if ((i & 2) != 0) {
                int i5 = IsEnabledMessage + 3;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                str2 = showTerm.id;
            }
            ShowTerm showTermCopy = showTerm.copy(str, str2);
            int i7 = ColorUtilsCompanion + 95;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 == 0) {
                return showTermCopy;
            }
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermActionVO$ReOpenLastShownTerm;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermActionVO;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ReOpenLastShownTerm implements TermActionVO {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        public static final ReOpenLastShownTerm INSTANCE = new ReOpenLastShownTerm();

        private ReOpenLastShownTerm() {
        }

        static {
            int i = ColorUtils + 59;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }
}
