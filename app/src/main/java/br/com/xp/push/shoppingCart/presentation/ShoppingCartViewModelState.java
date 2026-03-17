package br.com.xp.push.shoppingCart.presentation;

import br.com.xp.push.shoppingCart.data.model.XPDynamicPushOrder;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushPdf;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushRolloutOrder;
import br.com.xp.push.shoppingCart.data.model.XPPushSignContent;
import br.com.xp.push.summary.domain.model.PendingItemContent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState;", "", "<init>", "()V", "GoToPdfFragment", "GoToHtmlFragment", "GoToOrderFragmentWithAnOrder", "GoToSignFragment", "GoToOrderFragmentWithAnRolloutOrder", "ShowEletronicSignature", "ShowLoading", "HideLoading", "ShowOrderSuccess", "ShowOrderFailure", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$GoToHtmlFragment;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$GoToOrderFragmentWithAnOrder;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$GoToOrderFragmentWithAnRolloutOrder;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$GoToPdfFragment;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$GoToSignFragment;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$HideLoading;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$ShowEletronicSignature;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$ShowLoading;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$ShowOrderFailure;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$ShowOrderSuccess;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class ShoppingCartViewModelState {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$GoToPdfFragment;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState;", PendingItemContent.TYPE_PDF, "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;", "<init>", "(Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;)V", "getPdf", "()Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "push_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class GoToPdfFragment extends ShoppingCartViewModelState {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;
        private final XPDynamicPushPdf ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GoToPdfFragment(XPDynamicPushPdf xPDynamicPushPdf) {
            super(null);
            Intrinsics.checkNotNullParameter(xPDynamicPushPdf, "");
            this.ColorUtils = xPDynamicPushPdf;
        }

        public final String toString() {
            int i = 2 % 2;
            XPDynamicPushPdf xPDynamicPushPdf = this.ColorUtils;
            StringBuilder sb = new StringBuilder("GoToPdfFragment(pdf=");
            sb.append(xPDynamicPushPdf);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 65;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 111;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            int i4 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final XPDynamicPushPdf ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 1;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            XPDynamicPushPdf xPDynamicPushPdf = this.ColorUtils;
            int i5 = i3 + 21;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 78 / 0;
            }
            return xPDynamicPushPdf;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 57;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this == other) {
                int i4 = i2 + 11;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
            if (!(other instanceof GoToPdfFragment)) {
                int i6 = i2 + 95;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtils, ((GoToPdfFragment) other).ColorUtils)) {
                return true;
            }
            int i8 = IsEnabledMessage + 81;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 41 / 0;
            }
            return false;
        }

        private static GoToPdfFragment ColorUtilsCompanion(XPDynamicPushPdf xPDynamicPushPdf) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(xPDynamicPushPdf, "");
            GoToPdfFragment goToPdfFragment = new GoToPdfFragment(xPDynamicPushPdf);
            int i2 = ColorUtilsCompanion + 115;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 75 / 0;
            }
            return goToPdfFragment;
        }

        public static /* synthetic */ GoToPdfFragment copy$default(GoToPdfFragment goToPdfFragment, XPDynamicPushPdf xPDynamicPushPdf, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 99;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 77;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    XPDynamicPushPdf xPDynamicPushPdf2 = goToPdfFragment.ColorUtils;
                    throw null;
                }
                xPDynamicPushPdf = goToPdfFragment.ColorUtils;
            }
            return ColorUtilsCompanion(xPDynamicPushPdf);
        }
    }

    private ShoppingCartViewModelState() {
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$GoToHtmlFragment;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState;", PendingItemContent.TYPE_HTML, "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;", "<init>", "(Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;)V", "getHtml", "()Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "push_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class GoToHtmlFragment extends ShoppingCartViewModelState {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final XPDynamicPushPdf FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GoToHtmlFragment(XPDynamicPushPdf xPDynamicPushPdf) {
            super(null);
            Intrinsics.checkNotNullParameter(xPDynamicPushPdf, "");
            this.FlutterError = xPDynamicPushPdf;
        }

        public final String toString() {
            int i = 2 % 2;
            XPDynamicPushPdf xPDynamicPushPdf = this.FlutterError;
            StringBuilder sb = new StringBuilder("GoToHtmlFragment(html=");
            sb.append(xPDynamicPushPdf);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 105;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 67;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.FlutterError.hashCode();
            int i4 = ColorUtilsCompanion + 25;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final XPDynamicPushPdf FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 77;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.FlutterError;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessage + 27;
                ColorUtilsCompanion = i2 % 128;
                return i2 % 2 != 0;
            }
            if (!(other instanceof GoToHtmlFragment)) {
                int i3 = ColorUtilsCompanion + 5;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.FlutterError, ((GoToHtmlFragment) other).FlutterError)) {
                int i5 = ColorUtilsCompanion + 19;
                IsEnabledMessage = i5 % 128;
                return i5 % 2 != 0;
            }
            int i6 = ColorUtilsCompanion + 71;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }

        private static GoToHtmlFragment IsEnabledMessage(XPDynamicPushPdf xPDynamicPushPdf) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(xPDynamicPushPdf, "");
            GoToHtmlFragment goToHtmlFragment = new GoToHtmlFragment(xPDynamicPushPdf);
            int i2 = IsEnabledMessage + 41;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return goToHtmlFragment;
            }
            throw null;
        }

        public static /* synthetic */ GoToHtmlFragment copy$default(GoToHtmlFragment goToHtmlFragment, XPDynamicPushPdf xPDynamicPushPdf, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 17;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 19;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                XPDynamicPushPdf xPDynamicPushPdf2 = goToHtmlFragment.FlutterError;
                if (i7 != 0) {
                    int i8 = 96 / 0;
                }
                xPDynamicPushPdf = xPDynamicPushPdf2;
            }
            return IsEnabledMessage(xPDynamicPushPdf);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$GoToOrderFragmentWithAnOrder;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState;", "order", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushOrder;", "<init>", "(Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushOrder;)V", "getOrder", "()Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushOrder;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "push_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class GoToOrderFragmentWithAnOrder extends ShoppingCartViewModelState {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final XPDynamicPushOrder FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GoToOrderFragmentWithAnOrder(XPDynamicPushOrder xPDynamicPushOrder) {
            super(null);
            Intrinsics.checkNotNullParameter(xPDynamicPushOrder, "");
            this.FlutterError = xPDynamicPushOrder;
        }

        public final String toString() {
            int i = 2 % 2;
            XPDynamicPushOrder xPDynamicPushOrder = this.FlutterError;
            StringBuilder sb = new StringBuilder("GoToOrderFragmentWithAnOrder(order=");
            sb.append(xPDynamicPushOrder);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 93;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 111;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                this.FlutterError.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.FlutterError.hashCode();
            int i3 = IsEnabledMessageCompanion + 83;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final XPDynamicPushOrder FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtils + 31;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            XPDynamicPushOrder xPDynamicPushOrder = this.FlutterError;
            int i5 = i3 + 101;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 59 / 0;
            }
            return xPDynamicPushOrder;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof GoToOrderFragmentWithAnOrder)) {
                return false;
            }
            if (Intrinsics.areEqual(this.FlutterError, ((GoToOrderFragmentWithAnOrder) other).FlutterError)) {
                int i2 = IsEnabledMessageCompanion + 19;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    int i3 = 67 / 0;
                }
                return true;
            }
            int i4 = IsEnabledMessageCompanion + 99;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 46 / 0;
            }
            return false;
        }

        private static GoToOrderFragmentWithAnOrder IsEnabledMessage(XPDynamicPushOrder xPDynamicPushOrder) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(xPDynamicPushOrder, "");
            GoToOrderFragmentWithAnOrder goToOrderFragmentWithAnOrder = new GoToOrderFragmentWithAnOrder(xPDynamicPushOrder);
            int i2 = ColorUtils + 55;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return goToOrderFragmentWithAnOrder;
            }
            throw null;
        }

        public static /* synthetic */ GoToOrderFragmentWithAnOrder copy$default(GoToOrderFragmentWithAnOrder goToOrderFragmentWithAnOrder, XPDynamicPushOrder xPDynamicPushOrder, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 69;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0 && (i & 1) != 0) {
                xPDynamicPushOrder = goToOrderFragmentWithAnOrder.FlutterError;
            }
            GoToOrderFragmentWithAnOrder goToOrderFragmentWithAnOrderIsEnabledMessage = IsEnabledMessage(xPDynamicPushOrder);
            int i4 = IsEnabledMessageCompanion + 55;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return goToOrderFragmentWithAnOrderIsEnabledMessage;
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$GoToSignFragment;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState;", "sign", "Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;", "<init>", "(Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;)V", "getSign", "()Lbr/com/xp/push/shoppingCart/data/model/XPPushSignContent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "push_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class GoToSignFragment extends ShoppingCartViewModelState {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final XPPushSignContent ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GoToSignFragment(XPPushSignContent xPPushSignContent) {
            super(null);
            Intrinsics.checkNotNullParameter(xPPushSignContent, "");
            this.ColorUtils = xPPushSignContent;
        }

        public final String toString() {
            int i = 2 % 2;
            XPPushSignContent xPPushSignContent = this.ColorUtils;
            StringBuilder sb = new StringBuilder("GoToSignFragment(sign=");
            sb.append(xPPushSignContent);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 23;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 73;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            int i4 = IsEnabledMessage + 5;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final XPPushSignContent ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 13;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            XPPushSignContent xPPushSignContent = this.ColorUtils;
            if (i3 == 0) {
                int i4 = 0 / 0;
            }
            return xPPushSignContent;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessage + 17;
                ColorUtilsCompanion = i2 % 128;
                return i2 % 2 != 0;
            }
            if (other instanceof GoToSignFragment) {
                if (Intrinsics.areEqual(this.ColorUtils, ((GoToSignFragment) other).ColorUtils)) {
                    return true;
                }
                int i3 = ColorUtilsCompanion + 9;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return false;
            }
            int i5 = IsEnabledMessage + 15;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static GoToSignFragment ColorUtils(XPPushSignContent xPPushSignContent) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(xPPushSignContent, "");
            GoToSignFragment goToSignFragment = new GoToSignFragment(xPPushSignContent);
            int i2 = ColorUtilsCompanion + 21;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 35 / 0;
            }
            return goToSignFragment;
        }

        public static /* synthetic */ GoToSignFragment copy$default(GoToSignFragment goToSignFragment, XPPushSignContent xPPushSignContent, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 77;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                xPPushSignContent = goToSignFragment.ColorUtils;
                int i6 = i3 + 91;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 4 / 2;
                }
            }
            return ColorUtils(xPPushSignContent);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$GoToOrderFragmentWithAnRolloutOrder;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState;", "rolloutOrder", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushRolloutOrder;", "<init>", "(Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushRolloutOrder;)V", "getRolloutOrder", "()Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushRolloutOrder;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "push_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class GoToOrderFragmentWithAnRolloutOrder extends ShoppingCartViewModelState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private final XPDynamicPushRolloutOrder ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GoToOrderFragmentWithAnRolloutOrder(XPDynamicPushRolloutOrder xPDynamicPushRolloutOrder) {
            super(null);
            Intrinsics.checkNotNullParameter(xPDynamicPushRolloutOrder, "");
            this.ColorUtils = xPDynamicPushRolloutOrder;
        }

        public final String toString() {
            int i = 2 % 2;
            XPDynamicPushRolloutOrder xPDynamicPushRolloutOrder = this.ColorUtils;
            StringBuilder sb = new StringBuilder("GoToOrderFragmentWithAnRolloutOrder(rolloutOrder=");
            sb.append(xPDynamicPushRolloutOrder);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 13;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 119;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                this.ColorUtils.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.ColorUtils.hashCode();
            int i3 = ColorUtilsCompanion + 43;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 88 / 0;
            }
            return iHashCode;
        }

        public final XPDynamicPushRolloutOrder IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 105;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return this.ColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        
            if ((r7 instanceof br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder) == true) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            r3 = r3 + 13;
            br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder.FlutterError = r3 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
        
            if ((r3 % 2) == 0) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x002e, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0039, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r6.ColorUtils, ((br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder) r7).ColorUtils) == false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003b, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
        
            r7 = br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder.FlutterError + 89;
            br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder.ColorUtilsCompanion = r7 % 128;
            r7 = r7 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r6 == r7) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r6 == r7) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r1 = r1 + 15;
            br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder.ColorUtilsCompanion = r1 % 128;
            r1 = r1 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        
            return true;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r7) {
            /*
                r6 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder.FlutterError
                int r2 = r1 + 27
                int r3 = r2 % 128
                br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder.ColorUtilsCompanion = r3
                int r2 = r2 % r0
                r4 = 0
                r5 = 1
                if (r2 != 0) goto L16
                r2 = 97
                int r2 = r2 / r4
                if (r6 != r7) goto L20
                goto L18
            L16:
                if (r6 != r7) goto L20
            L18:
                int r1 = r1 + 15
                int r7 = r1 % 128
                br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder.ColorUtilsCompanion = r7
                int r1 = r1 % r0
                return r5
            L20:
                boolean r1 = r7 instanceof br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder
                if (r1 == r5) goto L2f
                int r3 = r3 + 13
                int r7 = r3 % 128
                br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder.FlutterError = r7
                int r3 = r3 % r0
                if (r3 == 0) goto L2e
                return r5
            L2e:
                return r4
            L2f:
                br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModelState$GoToOrderFragmentWithAnRolloutOrder r7 = (br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder) r7
                br.com.xp.push.shoppingCart.data.model.XPDynamicPushRolloutOrder r1 = r6.ColorUtils
                br.com.xp.push.shoppingCart.data.model.XPDynamicPushRolloutOrder r7 = r7.ColorUtils
                boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
                if (r7 == 0) goto L3c
                return r5
            L3c:
                int r7 = br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder.FlutterError
                int r7 = r7 + 89
                int r1 = r7 % 128
                br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder.ColorUtilsCompanion = r1
                int r7 = r7 % r0
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.shoppingCart.presentation.ShoppingCartViewModelState.GoToOrderFragmentWithAnRolloutOrder.equals(java.lang.Object):boolean");
        }

        private static GoToOrderFragmentWithAnRolloutOrder ColorUtils(XPDynamicPushRolloutOrder xPDynamicPushRolloutOrder) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(xPDynamicPushRolloutOrder, "");
            GoToOrderFragmentWithAnRolloutOrder goToOrderFragmentWithAnRolloutOrder = new GoToOrderFragmentWithAnRolloutOrder(xPDynamicPushRolloutOrder);
            int i2 = ColorUtilsCompanion + 29;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 17 / 0;
            }
            return goToOrderFragmentWithAnRolloutOrder;
        }

        public static /* synthetic */ GoToOrderFragmentWithAnRolloutOrder copy$default(GoToOrderFragmentWithAnRolloutOrder goToOrderFragmentWithAnRolloutOrder, XPDynamicPushRolloutOrder xPDynamicPushRolloutOrder, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 1;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                xPDynamicPushRolloutOrder = goToOrderFragmentWithAnRolloutOrder.ColorUtils;
                int i6 = i4 + 89;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
            }
            return ColorUtils(xPDynamicPushRolloutOrder);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$ShowEletronicSignature;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowEletronicSignature extends ShoppingCartViewModelState {
        private static int ColorUtils = 1;
        private static int FlutterError;
        public static final ShowEletronicSignature INSTANCE = new ShowEletronicSignature();

        private ShowEletronicSignature() {
            super(null);
        }

        static {
            int i = FlutterError + 109;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$ShowLoading;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowLoading extends ShoppingCartViewModelState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final ShowLoading INSTANCE = new ShowLoading();

        private ShowLoading() {
            super(null);
        }

        static {
            int i = FlutterError + 27;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$HideLoading;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class HideLoading extends ShoppingCartViewModelState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final HideLoading INSTANCE = new HideLoading();

        private HideLoading() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 81;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$ShowOrderSuccess;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowOrderSuccess extends ShoppingCartViewModelState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final ShowOrderSuccess INSTANCE = new ShowOrderSuccess();

        private ShowOrderSuccess() {
            super(null);
        }

        static {
            int i = FlutterError + 13;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState$ShowOrderFailure;", "Lbr/com/xp/push/shoppingCart/presentation/ShoppingCartViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ShowOrderFailure extends ShoppingCartViewModelState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        public static final ShowOrderFailure INSTANCE = new ShowOrderFailure();

        private ShowOrderFailure() {
            super(null);
        }

        static {
            int i = FlutterError + 125;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ ShoppingCartViewModelState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
