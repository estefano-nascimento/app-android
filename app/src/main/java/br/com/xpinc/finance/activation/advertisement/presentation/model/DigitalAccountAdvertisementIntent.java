package br.com.xpinc.finance.activation.advertisement.presentation.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/model/DigitalAccountAdvertisementIntent;", "", "ActionButtonClicked", "CloseButtonClicked", "AnyDoubtsButtonClicked", "PageSelected", "Lbr/com/xpinc/finance/activation/advertisement/presentation/model/DigitalAccountAdvertisementIntent$ActionButtonClicked;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/model/DigitalAccountAdvertisementIntent$AnyDoubtsButtonClicked;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/model/DigitalAccountAdvertisementIntent$CloseButtonClicked;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/model/DigitalAccountAdvertisementIntent$PageSelected;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DigitalAccountAdvertisementIntent {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/model/DigitalAccountAdvertisementIntent$ActionButtonClicked;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/model/DigitalAccountAdvertisementIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ActionButtonClicked implements DigitalAccountAdvertisementIntent {
        private static int ColorUtilsCompanion = 0;
        public static final ActionButtonClicked INSTANCE = new ActionButtonClicked();
        private static int IsEnabledMessageCompanion = 1;

        private ActionButtonClicked() {
        }

        static {
            int i = IsEnabledMessageCompanion + 79;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                int i2 = 88 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/model/DigitalAccountAdvertisementIntent$CloseButtonClicked;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/model/DigitalAccountAdvertisementIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CloseButtonClicked implements DigitalAccountAdvertisementIntent {
        private static int ColorUtils = 1;
        public static final CloseButtonClicked INSTANCE = new CloseButtonClicked();
        private static int IsEnabledMessageCompanion;

        private CloseButtonClicked() {
        }

        static {
            int i = IsEnabledMessageCompanion + 43;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/model/DigitalAccountAdvertisementIntent$AnyDoubtsButtonClicked;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/model/DigitalAccountAdvertisementIntent;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AnyDoubtsButtonClicked implements DigitalAccountAdvertisementIntent {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final AnyDoubtsButtonClicked INSTANCE = new AnyDoubtsButtonClicked();

        private AnyDoubtsButtonClicked() {
        }

        static {
            int i = ColorUtilsCompanion + 15;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0007J\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/model/DigitalAccountAdvertisementIntent$PageSelected;", "Lbr/com/xpinc/finance/activation/advertisement/presentation/model/DigitalAccountAdvertisementIntent;", "", "position", "<init>", "(I)V", "component1", "()I", "copy", "(I)Lbr/com/xpinc/finance/activation/advertisement/presentation/model/DigitalAccountAdvertisementIntent$PageSelected;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getPosition"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class PageSelected implements DigitalAccountAdvertisementIntent {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final int position;

        public PageSelected(int i) {
            this.position = i;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.position;
            StringBuilder sb = new StringBuilder("PageSelected(position=");
            sb.append(i2);
            sb.append(")");
            String string = sb.toString();
            int i3 = IsEnabledMessageCompanion + 47;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 99;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.position;
            int i6 = i2 + 97;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int getPosition() {
            int i = 2 % 2;
            int i2 = ColorUtils + 77;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = this.position;
            int i6 = i3 + 43;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 23;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof PageSelected)) {
                int i4 = i3 + 89;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (this.position == ((PageSelected) other).position) {
                return true;
            }
            int i6 = i3 + 77;
            int i7 = i6 % 128;
            IsEnabledMessageCompanion = i7;
            int i8 = i6 % 2;
            int i9 = i7 + 123;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }

        public final PageSelected copy(int position) {
            int i = 2 % 2;
            PageSelected pageSelected = new PageSelected(position);
            int i2 = ColorUtils + 107;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return pageSelected;
            }
            throw null;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 53;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.position;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ PageSelected copy$default(PageSelected pageSelected, int i, int i2, Object obj) {
            int i3 = 2 % 2;
            int i4 = IsEnabledMessageCompanion + 57;
            int i5 = i4 % 128;
            ColorUtils = i5;
            int i6 = i2 & 1;
            if (i4 % 2 != 0 ? i6 != 0 : i6 != 0) {
                i = pageSelected.position;
                int i7 = i5 + 5;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
            PageSelected pageSelectedCopy = pageSelected.copy(i);
            int i9 = ColorUtils + 79;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return pageSelectedCopy;
        }
    }
}
