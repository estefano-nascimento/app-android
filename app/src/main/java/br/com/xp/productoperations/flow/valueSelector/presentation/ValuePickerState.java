package br.com.xp.productoperations.flow.valueSelector.presentation;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerState;", "", "<init>", "()V", "RemoveRiskGeniusListener", "DisableButtonNext", "LoadingBottomSheet", "isGeniusOfflne", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerState$DisableButtonNext;", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerState$LoadingBottomSheet;", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerState$RemoveRiskGeniusListener;", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerState$isGeniusOfflne;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ValuePickerState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerState$RemoveRiskGeniusListener;", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class RemoveRiskGeniusListener extends ValuePickerState {
        private static int ColorUtils = 0;
        public static final RemoveRiskGeniusListener INSTANCE = new RemoveRiskGeniusListener();
        private static int IsEnabledMessage = 1;

        private RemoveRiskGeniusListener() {
            super(null);
        }

        static {
            int i = ColorUtils + 73;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                int i2 = 76 / 0;
            }
        }
    }

    private ValuePickerState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerState$DisableButtonNext;", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DisableButtonNext extends ValuePickerState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final DisableButtonNext INSTANCE = new DisableButtonNext();

        private DisableButtonNext() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 83;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerState$LoadingBottomSheet;", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class LoadingBottomSheet extends ValuePickerState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final LoadingBottomSheet INSTANCE = new LoadingBottomSheet();

        private LoadingBottomSheet() {
            super(null);
        }

        static {
            int i = ColorUtils + 77;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerState$isGeniusOfflne;", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerState;", "value", "", "<init>", "(D)V", "getValue", "()D", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "productoperations_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class isGeniusOfflne extends ValuePickerState {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final double ColorUtilsCompanion;

        public isGeniusOfflne(double d) {
            super(null);
            this.ColorUtilsCompanion = d;
        }

        public final String toString() {
            int i = 2 % 2;
            double d = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("isGeniusOfflne(value=");
            sb.append(d);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 83;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 87;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iM = ResponseStatus$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
            int i4 = ColorUtils + 29;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iM;
        }

        public final double FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 33;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            double d = this.ColorUtilsCompanion;
            int i5 = i2 + 97;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 40 / 0;
            }
            return d;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtils + 31;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (other instanceof isGeniusOfflne) {
                return Double.compare(this.ColorUtilsCompanion, ((isGeniusOfflne) other).ColorUtilsCompanion) == 0;
            }
            int i4 = ColorUtils + 75;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        private static isGeniusOfflne IsEnabledMessage(double d) {
            int i = 2 % 2;
            isGeniusOfflne isgeniusofflne = new isGeniusOfflne(d);
            int i2 = IsEnabledMessageCompanion + 57;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return isgeniusofflne;
        }

        public static /* synthetic */ isGeniusOfflne copy$default(isGeniusOfflne isgeniusofflne, double d, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 19;
            ColorUtils = i4 % 128;
            int i5 = i & 1;
            if (i4 % 2 != 0 ? i5 != 0 : i5 != 0) {
                int i6 = i3 + 75;
                int i7 = i6 % 128;
                ColorUtils = i7;
                if (i6 % 2 == 0) {
                    double d2 = isgeniusofflne.ColorUtilsCompanion;
                    throw null;
                }
                double d3 = isgeniusofflne.ColorUtilsCompanion;
                int i8 = i7 + 53;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                d = d3;
            }
            return IsEnabledMessage(d);
        }
    }

    public /* synthetic */ ValuePickerState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
