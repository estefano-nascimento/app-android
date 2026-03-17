package br.com.xpinc.stock.commonsui.selectionfilter;

import android.net.Uri;
import br.com.xpinc.stock.dynamic.data.model.OptionFilterVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f"}, d2 = {"Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState;", "", "<init>", "()V", "Loading", "Error", "Success", "TryAgain", "FilterItemSelected", "AddMoreSelected", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState$AddMoreSelected;", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState$Error;", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState$FilterItemSelected;", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState$Loading;", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState$Success;", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState$TryAgain;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class LoadingSelectionViewModelState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState$Loading;", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends LoadingSelectionViewModelState {
        private static int FlutterError = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 49;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    private LoadingSelectionViewModelState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState$Error;", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends LoadingSelectionViewModelState {
        private static int FlutterError = 0;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessageCompanion = 1;

        private Error() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 101;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState$Success;", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Success extends LoadingSelectionViewModelState {
        private static int ColorUtilsCompanion = 1;
        public static final Success INSTANCE = new Success();
        private static int IsEnabledMessageCompanion;

        private Success() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 13;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState$TryAgain;", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TryAgain extends LoadingSelectionViewModelState {
        private static int ColorUtilsCompanion = 1;
        public static final TryAgain INSTANCE = new TryAgain();
        private static int IsEnabledMessageCompanion;

        private TryAgain() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 19;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState$FilterItemSelected;", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState;", "Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "p0", "<init>", "(Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "()Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FilterItemSelected extends LoadingSelectionViewModelState {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final OptionFilterVO ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FilterItemSelected(OptionFilterVO optionFilterVO) {
            super(null);
            Intrinsics.checkNotNullParameter(optionFilterVO, "");
            this.ColorUtils = optionFilterVO;
        }

        public final String toString() {
            int i = 2 % 2;
            OptionFilterVO optionFilterVO = this.ColorUtils;
            StringBuilder sb = new StringBuilder("FilterItemSelected(ColorUtils=");
            sb.append(optionFilterVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 73;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 123;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            int i4 = ColorUtils + 17;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final OptionFilterVO IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtils + 5;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.ColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 115;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (p0 instanceof FilterItemSelected) {
                return Intrinsics.areEqual(this.ColorUtils, ((FilterItemSelected) p0).ColorUtils);
            }
            int i4 = ColorUtils + 101;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState$AddMoreSelected;", "Lbr/com/xpinc/stock/commonsui/selectionfilter/LoadingSelectionViewModelState;", "Landroid/net/Uri;", "p0", "<init>", "(Landroid/net/Uri;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Landroid/net/Uri;", "IsEnabledMessageCompanion", "()Landroid/net/Uri;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class AddMoreSelected extends LoadingSelectionViewModelState {
        private static int ColorUtils = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Uri ColorUtils;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AddMoreSelected(Uri uri) {
            super(null);
            Intrinsics.checkNotNullParameter(uri, "");
            this.ColorUtils = uri;
        }

        public final String toString() {
            int i = 2 % 2;
            Uri uri = this.ColorUtils;
            StringBuilder sb = new StringBuilder("AddMoreSelected(ColorUtils=");
            sb.append(uri);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 79;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 85 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 37;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtils.hashCode();
            int i4 = FlutterError + 25;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final Uri IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 19;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Uri uri = this.ColorUtils;
            int i5 = i2 + 17;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return uri;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtils + 49;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(p0 instanceof AddMoreSelected)) {
                return false;
            }
            if (Intrinsics.areEqual(this.ColorUtils, ((AddMoreSelected) p0).ColorUtils)) {
                return true;
            }
            int i4 = FlutterError + 27;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 76 / 0;
            }
            return false;
        }
    }

    public /* synthetic */ LoadingSelectionViewModelState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
