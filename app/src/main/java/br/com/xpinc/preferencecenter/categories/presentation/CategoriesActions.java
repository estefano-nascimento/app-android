package br.com.xpinc.preferencecenter.categories.presentation;

import br.com.xpinc.preferencecenter.core.domain.model.PreferenceCenterModal;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/presentation/CategoriesActions;", "", "<init>", "()V", "ShowModalConfirmSaving", "SavingChangesSuccess", "SavingChangesError", "NavigateTo", "FinishActivity", "Lbr/com/xpinc/preferencecenter/categories/presentation/CategoriesActions$FinishActivity;", "Lbr/com/xpinc/preferencecenter/categories/presentation/CategoriesActions$NavigateTo;", "Lbr/com/xpinc/preferencecenter/categories/presentation/CategoriesActions$SavingChangesError;", "Lbr/com/xpinc/preferencecenter/categories/presentation/CategoriesActions$SavingChangesSuccess;", "Lbr/com/xpinc/preferencecenter/categories/presentation/CategoriesActions$ShowModalConfirmSaving;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class CategoriesActions {

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/presentation/CategoriesActions$ShowModalConfirmSaving;", "Lbr/com/xpinc/preferencecenter/categories/presentation/CategoriesActions;", "Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;", "p0", "<init>", "(Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;", "()Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterModal;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ShowModalConfirmSaving extends CategoriesActions {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final PreferenceCenterModal FlutterError;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowModalConfirmSaving(PreferenceCenterModal preferenceCenterModal) {
            super(null);
            Intrinsics.checkNotNullParameter(preferenceCenterModal, "");
            this.FlutterError = preferenceCenterModal;
        }

        public final String toString() {
            int i = 2 % 2;
            PreferenceCenterModal preferenceCenterModal = this.FlutterError;
            StringBuilder sb = new StringBuilder("ShowModalConfirmSaving(FlutterError=");
            sb.append(preferenceCenterModal);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 105;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 119;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.FlutterError.hashCode();
            int i4 = IsEnabledMessage + 87;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final PreferenceCenterModal ColorUtils() {
            PreferenceCenterModal preferenceCenterModal;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 45;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                preferenceCenterModal = this.FlutterError;
                int i4 = 0 / 0;
            } else {
                preferenceCenterModal = this.FlutterError;
            }
            int i5 = i2 + 103;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return preferenceCenterModal;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 53;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            if (this == p0) {
                int i5 = i3 + 49;
                int i6 = i5 % 128;
                ColorUtilsCompanion = i6;
                int i7 = i5 % 2;
                int i8 = i6 + 37;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                return true;
            }
            if (!(p0 instanceof ShowModalConfirmSaving)) {
                int i10 = i3 + 69;
                ColorUtilsCompanion = i10 % 128;
                int i11 = i10 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.FlutterError, ((ShowModalConfirmSaving) p0).FlutterError)) {
                return true;
            }
            int i12 = IsEnabledMessage + 79;
            ColorUtilsCompanion = i12 % 128;
            return i12 % 2 != 0;
        }
    }

    private CategoriesActions() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/presentation/CategoriesActions$SavingChangesSuccess;", "Lbr/com/xpinc/preferencecenter/categories/presentation/CategoriesActions;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SavingChangesSuccess extends CategoriesActions {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final SavingChangesSuccess INSTANCE = new SavingChangesSuccess();

        private SavingChangesSuccess() {
            super(null);
        }

        static {
            int i = FlutterError + 65;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/presentation/CategoriesActions$SavingChangesError;", "Lbr/com/xpinc/preferencecenter/categories/presentation/CategoriesActions;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SavingChangesError extends CategoriesActions {
        private static int FlutterError = 1;
        public static final SavingChangesError INSTANCE = new SavingChangesError();
        private static int IsEnabledMessageCompanion;

        private SavingChangesError() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 27;
            FlutterError = i % 128;
            if (i % 2 == 0) {
                int i2 = 25 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/presentation/CategoriesActions$NavigateTo;", "Lbr/com/xpinc/preferencecenter/categories/presentation/CategoriesActions;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/lang/String;", "IsEnabledMessageCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class NavigateTo extends CategoriesActions {
        private static int ColorUtils = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NavigateTo(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.ColorUtils = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.ColorUtils;
            StringBuilder sb = new StringBuilder("NavigateTo(ColorUtils=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 121;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 9;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                this.ColorUtils.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.ColorUtils.hashCode();
            int i3 = ColorUtils + 75;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return iHashCode;
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError + 55;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            String str = this.ColorUtils;
            int i5 = i3 + 31;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 53;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof NavigateTo)) {
                int i4 = i3 + 103;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtils, ((NavigateTo) p0).ColorUtils)) {
                return true;
            }
            int i6 = ColorUtils + 1;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/presentation/CategoriesActions$FinishActivity;", "Lbr/com/xpinc/preferencecenter/categories/presentation/CategoriesActions;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class FinishActivity extends CategoriesActions {
        public static final FinishActivity INSTANCE = new FinishActivity();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private FinishActivity() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 55;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ CategoriesActions(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
