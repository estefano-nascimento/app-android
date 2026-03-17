package br.com.xpinc.finance.transference.ted.presentation.steps.summary.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryIntent;", "", "<init>", "()V", "DescriptionChanged", "RetryClicked", "ContinueToAuthClicked", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryIntent$ContinueToAuthClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryIntent$DescriptionChanged;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryIntent$RetryClicked;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StepTransferenceSummaryIntent {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryIntent$DescriptionChanged;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryIntent;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DescriptionChanged extends StepTransferenceSummaryIntent {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final String IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DescriptionChanged(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.IsEnabledMessage = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("DescriptionChanged(IsEnabledMessage=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 25;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 13;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            String str = this.IsEnabledMessage;
            if (i3 == 0) {
                return str.hashCode();
            }
            str.hashCode();
            throw null;
        }

        public final String IsEnabledMessageCompanion() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 5;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                str = this.IsEnabledMessage;
                int i4 = 56 / 0;
            } else {
                str = this.IsEnabledMessage;
            }
            int i5 = i3 + 53;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 87;
            FlutterError = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                throw null;
            }
            if (this == p0) {
                int i4 = i2 + 19;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return true;
                }
                obj.hashCode();
                throw null;
            }
            if ((!(p0 instanceof DescriptionChanged)) || !Intrinsics.areEqual(this.IsEnabledMessage, ((DescriptionChanged) p0).IsEnabledMessage)) {
                return false;
            }
            int i5 = ColorUtilsCompanion + 55;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
    }

    private StepTransferenceSummaryIntent() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryIntent$RetryClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RetryClicked extends StepTransferenceSummaryIntent {
        private static int ColorUtils = 1;
        public static final RetryClicked INSTANCE = new RetryClicked();
        private static int IsEnabledMessageCompanion;

        private RetryClicked() {
            super(null);
        }

        static {
            int i = ColorUtils + 5;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryIntent$ContinueToAuthClicked;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/summary/presentation/StepTransferenceSummaryIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ContinueToAuthClicked extends StepTransferenceSummaryIntent {
        private static int FlutterError = 0;
        public static final ContinueToAuthClicked INSTANCE = new ContinueToAuthClicked();
        private static int IsEnabledMessage = 1;

        private ContinueToAuthClicked() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 79;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ StepTransferenceSummaryIntent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
