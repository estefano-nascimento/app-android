package br.com.xpinc.stock.home.content.presentation.viewmodel;

import br.com.xpinc.stock.home.content.presentation.model.ContentItemUiModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t"}, d2 = {"Lbr/com/xpinc/stock/home/content/presentation/viewmodel/UiState;", "", "<init>", "()V", "Loading", "Error", "Success", "Lbr/com/xpinc/stock/home/content/presentation/viewmodel/UiState$Error;", "Lbr/com/xpinc/stock/home/content/presentation/viewmodel/UiState$Loading;", "Lbr/com/xpinc/stock/home/content/presentation/viewmodel/UiState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class UiState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/content/presentation/viewmodel/UiState$Loading;", "Lbr/com/xpinc/stock/home/content/presentation/viewmodel/UiState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends UiState {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        static {
            int i = FlutterError + 81;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    private UiState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/home/content/presentation/viewmodel/UiState$Error;", "Lbr/com/xpinc/stock/home/content/presentation/viewmodel/UiState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends UiState {
        private static int ColorUtils = 0;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessage = 1;

        private Error() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 113;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/home/content/presentation/viewmodel/UiState$Success;", "Lbr/com/xpinc/stock/home/content/presentation/viewmodel/UiState;", "", "Lbr/com/xpinc/stock/home/content/presentation/model/ContentItemUiModel;", "p0", "<init>", "(Ljava/util/List;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/util/List;", "ColorUtils", "()Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends UiState {
        private static int ColorUtils = 1;
        private static int FlutterError;
        private final List<ContentItemUiModel> ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<ContentItemUiModel> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.ColorUtilsCompanion = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<ContentItemUiModel> list = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Success(ColorUtilsCompanion=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 5;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 27;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.ColorUtilsCompanion.hashCode();
            int i4 = FlutterError + 79;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final List<ContentItemUiModel> ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtils + 117;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return this.ColorUtilsCompanion;
            }
            throw null;
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
        
            if ((r6 instanceof br.com.xpinc.stock.home.content.presentation.viewmodel.UiState.Success) != false) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.areEqual(r5.ColorUtilsCompanion, ((br.com.xpinc.stock.home.content.presentation.viewmodel.UiState.Success) r6).ColorUtilsCompanion) != false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
        
            r6 = br.com.xpinc.stock.home.content.presentation.viewmodel.UiState.Success.ColorUtils + 1;
            br.com.xpinc.stock.home.content.presentation.viewmodel.UiState.Success.FlutterError = r6 % 128;
            r6 = r6 % 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
        
            return false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:?, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
        
            if (r5 == r6) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r1 = r1 + 29;
            br.com.xpinc.stock.home.content.presentation.viewmodel.UiState.Success.ColorUtils = r1 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        
            if ((r1 % 2) != 0) goto L20;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean equals(java.lang.Object r6) {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.home.content.presentation.viewmodel.UiState.Success.FlutterError
                int r2 = r1 + 113
                int r3 = r2 % 128
                br.com.xpinc.stock.home.content.presentation.viewmodel.UiState.Success.ColorUtils = r3
                int r2 = r2 % r0
                r3 = 1
                r4 = 0
                if (r2 != 0) goto L16
                r2 = 97
                int r2 = r2 / r4
                if (r5 != r6) goto L23
                goto L18
            L16:
                if (r5 != r6) goto L23
            L18:
                int r1 = r1 + 29
                int r6 = r1 % 128
                br.com.xpinc.stock.home.content.presentation.viewmodel.UiState.Success.ColorUtils = r6
                int r1 = r1 % r0
                if (r1 != 0) goto L22
                r3 = r4
            L22:
                return r3
            L23:
                boolean r1 = r6 instanceof br.com.xpinc.stock.home.content.presentation.viewmodel.UiState.Success
                if (r1 != 0) goto L28
                return r4
            L28:
                br.com.xpinc.stock.home.content.presentation.viewmodel.UiState$Success r6 = (br.com.xpinc.stock.home.content.presentation.viewmodel.UiState.Success) r6
                java.util.List<br.com.xpinc.stock.home.content.presentation.model.ContentItemUiModel> r1 = r5.ColorUtilsCompanion
                java.util.List<br.com.xpinc.stock.home.content.presentation.model.ContentItemUiModel> r6 = r6.ColorUtilsCompanion
                boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
                if (r6 != 0) goto L3d
                int r6 = br.com.xpinc.stock.home.content.presentation.viewmodel.UiState.Success.ColorUtils
                int r6 = r6 + r3
                int r1 = r6 % 128
                br.com.xpinc.stock.home.content.presentation.viewmodel.UiState.Success.FlutterError = r1
                int r6 = r6 % r0
                return r4
            L3d:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.content.presentation.viewmodel.UiState.Success.equals(java.lang.Object):boolean");
        }
    }

    public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
