package br.com.xpinc.riskgenius.simulate.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent;", "", "<init>", "()V", "Full", "Empty", "Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent$Empty;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent$Full;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SimulateTextContent {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent$Full;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/TextContent;", "content", "<init>", "(Lbr/com/xpinc/riskgenius/simulate/domain/model/TextContent;)V", "component1", "()Lbr/com/xpinc/riskgenius/simulate/domain/model/TextContent;", "copy", "(Lbr/com/xpinc/riskgenius/simulate/domain/model/TextContent;)Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent$Full;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/TextContent;", "getContent"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Full extends SimulateTextContent {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;
        private final TextContent content;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Full(TextContent textContent) {
            super(null);
            Intrinsics.checkNotNullParameter(textContent, "");
            this.content = textContent;
        }

        public final String toString() {
            int i = 2 % 2;
            TextContent textContent = this.content;
            StringBuilder sb = new StringBuilder("Full(content=");
            sb.append(textContent);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 43;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 53;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                iHashCode = this.content.hashCode();
                int i3 = 30 / 0;
            } else {
                iHashCode = this.content.hashCode();
            }
            int i4 = ColorUtilsCompanion + 117;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 11 / 0;
            }
            return iHashCode;
        }

        public final TextContent getContent() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 19;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            TextContent textContent = this.content;
            int i4 = i3 + 9;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return textContent;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 81;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (this == other) {
                int i4 = i3 + 109;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
            if (other instanceof Full) {
                return Intrinsics.areEqual(this.content, ((Full) other).content);
            }
            int i6 = i3 + 3;
            ColorUtilsCompanion = i6 % 128;
            return i6 % 2 == 0;
        }

        public final Full copy(TextContent content) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(content, "");
            Full full = new Full(content);
            int i2 = IsEnabledMessageCompanion + 101;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return full;
            }
            throw null;
        }

        public final TextContent component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 21;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            TextContent textContent = this.content;
            int i5 = i2 + 91;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return textContent;
        }

        public static /* synthetic */ Full copy$default(Full full, TextContent textContent, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 23;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i & 1;
            if (i4 % 2 == 0 ? i5 != 0 : i5 != 0) {
                textContent = full.content;
                int i6 = i3 + 73;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            return full.copy(textContent);
        }
    }

    private SimulateTextContent() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent$Empty;", "Lbr/com/xpinc/riskgenius/simulate/domain/model/SimulateTextContent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Empty extends SimulateTextContent {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 95;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                int i2 = 23 / 0;
            }
        }
    }

    public /* synthetic */ SimulateTextContent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
