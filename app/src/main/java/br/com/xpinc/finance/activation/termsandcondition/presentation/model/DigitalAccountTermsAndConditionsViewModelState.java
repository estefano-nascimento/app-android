package br.com.xpinc.finance.activation.termsandcondition.presentation.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountTermsAndConditionsViewModelState;", "", "OnUI", "OnError", "OnLoading", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountTermsAndConditionsViewModelState$OnError;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountTermsAndConditionsViewModelState$OnLoading;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountTermsAndConditionsViewModelState$OnUI;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DigitalAccountTermsAndConditionsViewModelState {

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ>\u0010\u0013\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\b\u0010\u0011R\u001a\u0010\t\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b\"\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountTermsAndConditionsViewModelState$OnUI;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountTermsAndConditionsViewModelState;", "", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionListElementVO;", "terms", "", "buttonMessage", "", "isButtonEnabled", "checkBoxMessage", "<init>", "(Ljava/util/List;IZI)V", "component1", "()Ljava/util/List;", "component2", "()I", "component3", "()Z", "component4", "copy", "(Ljava/util/List;IZI)Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountTermsAndConditionsViewModelState$OnUI;", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getTerms", "I", "getButtonMessage", "Z", "getCheckBoxMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnUI implements DigitalAccountTermsAndConditionsViewModelState {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final int buttonMessage;
        private final int checkBoxMessage;
        private final boolean isButtonEnabled;
        private final List<TermAndConditionListElementVO> terms;

        /* JADX WARN: Multi-variable type inference failed */
        public OnUI(List<? extends TermAndConditionListElementVO> list, int i, boolean z, int i2) {
            Intrinsics.checkNotNullParameter(list, "");
            this.terms = list;
            this.buttonMessage = i;
            this.isButtonEnabled = z;
            this.checkBoxMessage = i2;
        }

        public final String toString() {
            int i = 2 % 2;
            List<TermAndConditionListElementVO> list = this.terms;
            int i2 = this.buttonMessage;
            boolean z = this.isButtonEnabled;
            int i3 = this.checkBoxMessage;
            StringBuilder sb = new StringBuilder("OnUI(terms=");
            sb.append(list);
            sb.append(", buttonMessage=");
            sb.append(i2);
            sb.append(", isButtonEnabled=");
            sb.append(z);
            sb.append(", checkBoxMessage=");
            sb.append(i3);
            sb.append(")");
            String string = sb.toString();
            int i4 = IsEnabledMessage + 89;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return string;
        }

        public final boolean isButtonEnabled() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 1;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.isButtonEnabled;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 21;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((((this.terms.hashCode() * 31) + this.buttonMessage) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isButtonEnabled)) * 31) + this.checkBoxMessage;
            int i4 = ColorUtilsCompanion + 17;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final List<TermAndConditionListElementVO> getTerms() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 37;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            List<TermAndConditionListElementVO> list = this.terms;
            if (i3 == 0) {
                int i4 = 43 / 0;
            }
            return list;
        }

        public final int getCheckBoxMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 97;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.checkBoxMessage;
            }
            throw null;
        }

        public final int getButtonMessage() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 45;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.buttonMessage;
            int i6 = i2 + 65;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessage + 15;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof OnUI)) {
                return false;
            }
            OnUI onUI = (OnUI) other;
            if (!Intrinsics.areEqual(this.terms, onUI.terms)) {
                return false;
            }
            if (this.buttonMessage == onUI.buttonMessage) {
                return this.isButtonEnabled == onUI.isButtonEnabled && this.checkBoxMessage == onUI.checkBoxMessage;
            }
            int i4 = IsEnabledMessage + 33;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 == 0;
        }

        public final OnUI copy(List<? extends TermAndConditionListElementVO> terms, int buttonMessage, boolean isButtonEnabled, int checkBoxMessage) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(terms, "");
            OnUI onUI = new OnUI(terms, buttonMessage, isButtonEnabled, checkBoxMessage);
            int i2 = ColorUtilsCompanion + 45;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return onUI;
        }

        public final int component4() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 119;
            ColorUtilsCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = this.checkBoxMessage;
            int i5 = i2 + 83;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return i4;
            }
            obj.hashCode();
            throw null;
        }

        public final boolean component3() {
            boolean z;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 69;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                z = this.isButtonEnabled;
                int i4 = 98 / 0;
            } else {
                z = this.isButtonEnabled;
            }
            int i5 = i3 + 109;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 24 / 0;
            }
            return z;
        }

        public final int component2() {
            int i;
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 9;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                i = this.buttonMessage;
                int i5 = 16 / 0;
            } else {
                i = this.buttonMessage;
            }
            int i6 = i3 + 111;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return i;
        }

        public final List<TermAndConditionListElementVO> component1() {
            List<TermAndConditionListElementVO> list;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 3;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                list = this.terms;
                int i4 = 23 / 0;
            } else {
                list = this.terms;
            }
            int i5 = i3 + 123;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OnUI copy$default(OnUI onUI, List list, int i, boolean z, int i2, int i3, Object obj) {
            int i4 = 2 % 2;
            int i5 = ColorUtilsCompanion + 115;
            int i6 = i5 % 128;
            IsEnabledMessage = i6;
            int i7 = i5 % 2;
            if ((i3 & 1) != 0) {
                list = onUI.terms;
                int i8 = i6 + 17;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
            }
            if ((i3 & 2) != 0) {
                int i10 = i6 + 43;
                ColorUtilsCompanion = i10 % 128;
                if (i10 % 2 == 0) {
                    i = onUI.buttonMessage;
                    int i11 = 75 / 0;
                } else {
                    i = onUI.buttonMessage;
                }
            }
            if ((i3 & 4) != 0) {
                int i12 = i6 + 83;
                ColorUtilsCompanion = i12 % 128;
                int i13 = i12 % 2;
                z = onUI.isButtonEnabled;
            }
            if ((i3 & 8) != 0) {
                i2 = onUI.checkBoxMessage;
            }
            return onUI.copy(list, i, z, i2);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\bJ\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountTermsAndConditionsViewModelState$OnError;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountTermsAndConditionsViewModelState;", "", "title", "subTitle", "<init>", "(II)V", "component1", "()I", "component2", "copy", "(II)Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountTermsAndConditionsViewModelState$OnError;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getTitle", "getSubTitle"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class OnError implements DigitalAccountTermsAndConditionsViewModelState {
        private static int ColorUtils = 1;
        private static int FlutterError;
        private final int subTitle;
        private final int title;

        public OnError(int i, int i2) {
            this.title = i;
            this.subTitle = i2;
        }

        public final String toString() {
            int i = 2 % 2;
            int i2 = this.title;
            int i3 = this.subTitle;
            StringBuilder sb = new StringBuilder("OnError(title=");
            sb.append(i2);
            sb.append(", subTitle=");
            sb.append(i3);
            sb.append(")");
            String string = sb.toString();
            int i4 = ColorUtils + 49;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 115;
            FlutterError = i3 % 128;
            int i4 = i3 % 2 != 0 ? (this.title / 102) / this.subTitle : (this.title * 31) + this.subTitle;
            int i5 = i2 + 47;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return i4;
            }
            throw null;
        }

        public final int getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtils + 25;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = this.title;
            int i6 = i3 + 19;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return i5;
            }
            throw null;
        }

        public final int getSubTitle() {
            int i;
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 119;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                i = this.subTitle;
                int i5 = 89 / 0;
            } else {
                i = this.subTitle;
            }
            int i6 = i3 + 31;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return i;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtils + 81;
                FlutterError = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!(other instanceof OnError)) {
                return false;
            }
            OnError onError = (OnError) other;
            if (this.title == onError.title) {
                return this.subTitle == onError.subTitle;
            }
            int i3 = FlutterError + 125;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }

        public final OnError copy(int title, int subTitle) {
            int i = 2 % 2;
            OnError onError = new OnError(title, subTitle);
            int i2 = FlutterError + 89;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return onError;
        }

        public final int component2() {
            int i = 2 % 2;
            int i2 = FlutterError + 67;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = this.subTitle;
            int i6 = i3 + 105;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final int component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 33;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            int i4 = this.title;
            int i5 = i3 + 75;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public static /* synthetic */ OnError copy$default(OnError onError, int i, int i2, int i3, Object obj) {
            int i4 = 2 % 2;
            if ((i3 & 1) != 0) {
                int i5 = ColorUtils + 63;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                i = onError.title;
            }
            if ((i3 & 2) != 0) {
                int i7 = FlutterError + 3;
                ColorUtils = i7 % 128;
                if (i7 % 2 == 0) {
                    int i8 = onError.subTitle;
                    throw null;
                }
                i2 = onError.subTitle;
            }
            return onError.copy(i, i2);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountTermsAndConditionsViewModelState$OnLoading;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountTermsAndConditionsViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class OnLoading implements DigitalAccountTermsAndConditionsViewModelState {
        public static final OnLoading INSTANCE = new OnLoading();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private OnLoading() {
        }

        static {
            int i = IsEnabledMessage + 39;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 95 / 0;
            }
        }
    }
}
