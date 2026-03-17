package br.com.xpinc.treasury.main.presentation.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t"}, d2 = {"Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryEvent;", "", "HideToolbar", "HideProgressbar", "DefaultPop", "PopToShowCase", "Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryEvent$DefaultPop;", "Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryEvent$HideProgressbar;", "Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryEvent$HideToolbar;", "Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryEvent$PopToShowCase;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ITreasuryEvent {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryEvent$HideToolbar;", "Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryEvent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class HideToolbar implements ITreasuryEvent {
        private static int ColorUtilsCompanion = 0;
        public static final HideToolbar INSTANCE = new HideToolbar();
        private static int IsEnabledMessageCompanion = 1;

        private HideToolbar() {
        }

        static {
            int i = ColorUtilsCompanion + 33;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryEvent$HideProgressbar;", "Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryEvent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class HideProgressbar implements ITreasuryEvent {
        private static int ColorUtils = 1;
        public static final HideProgressbar INSTANCE = new HideProgressbar();
        private static int IsEnabledMessage;

        private HideProgressbar() {
        }

        static {
            int i = ColorUtils + 123;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryEvent$DefaultPop;", "Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryEvent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultPop implements ITreasuryEvent {
        private static int ColorUtils = 0;
        public static final DefaultPop INSTANCE = new DefaultPop();
        private static int IsEnabledMessageCompanion = 1;

        private DefaultPop() {
        }

        static {
            int i = ColorUtils + 103;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0003\u0010\u0007"}, d2 = {"Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryEvent$PopToShowCase;", "Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryEvent;", "", "isRico", "<init>", "(Z)V", "component1", "()Z", "copy", "(Z)Lbr/com/xpinc/treasury/main/presentation/model/ITreasuryEvent$PopToShowCase;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PopToShowCase implements ITreasuryEvent {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final boolean isRico;

        public PopToShowCase(boolean z) {
            this.isRico = z;
        }

        public final String toString() {
            int i = 2 % 2;
            boolean z = this.isRico;
            StringBuilder sb = new StringBuilder("PopToShowCase(isRico=");
            sb.append(z);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 119;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 76 / 0;
            }
            return string;
        }

        public final boolean isRico() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 59;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.isRico;
            int i5 = i2 + 37;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return z;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 91;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iM = UByte$$ExternalSyntheticBackport0.m(this.isRico);
            int i4 = IsEnabledMessageCompanion + 27;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iM;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = FlutterError + 91;
                IsEnabledMessageCompanion = i2 % 128;
                return i2 % 2 != 0;
            }
            if (!(other instanceof PopToShowCase)) {
                return false;
            }
            if (this.isRico == ((PopToShowCase) other).isRico) {
                return true;
            }
            int i3 = FlutterError + 99;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return false;
            }
            throw null;
        }

        public final PopToShowCase copy(boolean isRico) {
            int i = 2 % 2;
            PopToShowCase popToShowCase = new PopToShowCase(isRico);
            int i2 = FlutterError + 81;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return popToShowCase;
        }

        public final boolean component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 107;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            boolean z = this.isRico;
            int i5 = i2 + 101;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return z;
        }

        public static /* synthetic */ PopToShowCase copy$default(PopToShowCase popToShowCase, boolean z, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 39;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0 && (i & 1) != 0) {
                int i5 = i3 + 89;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                z = popToShowCase.isRico;
            }
            return popToShowCase.copy(z);
        }
    }
}
