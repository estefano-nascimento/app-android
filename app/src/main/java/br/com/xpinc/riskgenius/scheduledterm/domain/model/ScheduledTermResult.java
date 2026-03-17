package br.com.xpinc.riskgenius.scheduledterm.domain.model;

import br.com.xpinc.riskgenius.simulate.domain.model.TextContent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/riskgenius/scheduledterm/domain/model/ScheduledTermResult;", "", "<init>", "()V", "Term", "Hide", "Lbr/com/xpinc/riskgenius/scheduledterm/domain/model/ScheduledTermResult$Hide;", "Lbr/com/xpinc/riskgenius/scheduledterm/domain/model/ScheduledTermResult$Term;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ScheduledTermResult {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/riskgenius/scheduledterm/domain/model/ScheduledTermResult$Term;", "Lbr/com/xpinc/riskgenius/scheduledterm/domain/model/ScheduledTermResult;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/TextContent;", "result", "<init>", "(Lbr/com/xpinc/riskgenius/simulate/domain/model/TextContent;)V", "component1", "()Lbr/com/xpinc/riskgenius/simulate/domain/model/TextContent;", "copy", "(Lbr/com/xpinc/riskgenius/simulate/domain/model/TextContent;)Lbr/com/xpinc/riskgenius/scheduledterm/domain/model/ScheduledTermResult$Term;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/TextContent;", "getResult"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Term extends ScheduledTermResult {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        private final TextContent result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Term(TextContent textContent) {
            super(null);
            Intrinsics.checkNotNullParameter(textContent, "");
            this.result = textContent;
        }

        public final String toString() {
            int i = 2 % 2;
            TextContent textContent = this.result;
            StringBuilder sb = new StringBuilder("Term(result=");
            sb.append(textContent);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 23;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 51;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.result.hashCode();
            int i4 = ColorUtils + 33;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final TextContent getResult() {
            TextContent textContent;
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 125;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                textContent = this.result;
                int i4 = 19 / 0;
            } else {
                textContent = this.result;
            }
            int i5 = i2 + 61;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 46 / 0;
            }
            return textContent;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 29;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            if (this == other) {
                int i6 = i2 + 89;
                ColorUtils = i6 % 128;
                return i6 % 2 == 0;
            }
            if (other instanceof Term) {
                return Intrinsics.areEqual(this.result, ((Term) other).result);
            }
            int i7 = i4 + 69;
            FlutterError = i7 % 128;
            boolean z = i7 % 2 == 0;
            int i8 = i4 + 13;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 1 / 0;
            }
            return z;
        }

        public final Term copy(TextContent result) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(result, "");
            Term term = new Term(result);
            int i2 = ColorUtils + 1;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return term;
            }
            throw null;
        }

        public final TextContent component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 27;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return this.result;
            }
            throw null;
        }

        public static /* synthetic */ Term copy$default(Term term, TextContent textContent, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtils + 33;
                int i4 = i3 % 128;
                FlutterError = i4;
                if (i3 % 2 == 0) {
                    textContent = term.result;
                    int i5 = 96 / 0;
                } else {
                    textContent = term.result;
                }
                int i6 = i4 + 109;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
            return term.copy(textContent);
        }
    }

    private ScheduledTermResult() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/scheduledterm/domain/model/ScheduledTermResult$Hide;", "Lbr/com/xpinc/riskgenius/scheduledterm/domain/model/ScheduledTermResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Hide extends ScheduledTermResult {
        private static int ColorUtilsCompanion = 0;
        public static final Hide INSTANCE = new Hide();
        private static int IsEnabledMessage = 1;

        private Hide() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 107;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ ScheduledTermResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
