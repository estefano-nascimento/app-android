package br.com.xpinc.stock.searchasset.presentation;

import br.com.xpinc.stock.searchasset.presentation.model.AssetUIModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f"}, d2 = {"Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState;", "", "<init>", "()V", "Init", "Loading", "Error", "Empty", "Success", "AssetPicked", "Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState$AssetPicked;", "Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState$Empty;", "Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState$Error;", "Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState$Init;", "Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState$Loading;", "Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SearchAssetState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState$Init;", "Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Init extends SearchAssetState {
        private static int ColorUtils = 1;
        public static final Init INSTANCE = new Init();
        private static int IsEnabledMessage;

        private Init() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 123;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private SearchAssetState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState$Loading;", "Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends SearchAssetState {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final Loading INSTANCE = new Loading();

        private Loading() {
            super(null);
        }

        static {
            int i = ColorUtils + 75;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState$Error;", "Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Error extends SearchAssetState {
        private static int ColorUtils = 1;
        public static final Error INSTANCE = new Error();
        private static int IsEnabledMessage;

        private Error() {
            super(null);
        }

        static {
            int i = ColorUtils + 15;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState$Empty;", "Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Empty extends SearchAssetState {
        public static final Empty INSTANCE = new Empty();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Empty() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 103;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState$Success;", "Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState;", "", "Lbr/com/xpinc/stock/searchasset/presentation/model/AssetUIModel;", "p0", "<init>", "(Ljava/util/List;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/util/List;", "IsEnabledMessageCompanion", "()Ljava/util/List;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends SearchAssetState {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final List<AssetUIModel> IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<AssetUIModel> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.IsEnabledMessage = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<AssetUIModel> list = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Success(IsEnabledMessage=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 35;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 21;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                this.IsEnabledMessage.hashCode();
                throw null;
            }
            int iHashCode = this.IsEnabledMessage.hashCode();
            int i3 = IsEnabledMessageCompanion + 85;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return iHashCode;
            }
            throw null;
        }

        public final List<AssetUIModel> IsEnabledMessageCompanion() {
            List<AssetUIModel> list;
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 107;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                list = this.IsEnabledMessage;
                int i4 = 70 / 0;
            } else {
                list = this.IsEnabledMessage;
            }
            int i5 = i2 + 85;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 64 / 0;
            }
            return list;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 63;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Success)) {
                int i4 = i2 + 105;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.IsEnabledMessage, ((Success) p0).IsEnabledMessage)) {
                return true;
            }
            int i6 = IsEnabledMessage;
            int i7 = i6 + 45;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i6 + 91;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState$AssetPicked;", "Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetState;", "Lbr/com/xpinc/stock/searchasset/presentation/model/AssetUIModel;", "p0", "<init>", "(Lbr/com/xpinc/stock/searchasset/presentation/model/AssetUIModel;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/searchasset/presentation/model/AssetUIModel;", "ColorUtils", "()Lbr/com/xpinc/stock/searchasset/presentation/model/AssetUIModel;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class AssetPicked extends SearchAssetState {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final AssetUIModel IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AssetPicked(AssetUIModel assetUIModel) {
            super(null);
            Intrinsics.checkNotNullParameter(assetUIModel, "");
            this.IsEnabledMessage = assetUIModel;
        }

        public final String toString() {
            int i = 2 % 2;
            AssetUIModel assetUIModel = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("AssetPicked(IsEnabledMessage=");
            sb.append(assetUIModel);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 83;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 61 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 107;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessage.hashCode();
            int i4 = FlutterError + 65;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return iHashCode;
            }
            throw null;
        }

        public final AssetUIModel ColorUtils() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 119;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            AssetUIModel assetUIModel = this.IsEnabledMessage;
            int i4 = i2 + 39;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return assetUIModel;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = FlutterError + 115;
                int i3 = i2 % 128;
                ColorUtilsCompanion = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 9;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 11 / 0;
                }
                return true;
            }
            if (p0 instanceof AssetPicked) {
                return Intrinsics.areEqual(this.IsEnabledMessage, ((AssetPicked) p0).IsEnabledMessage);
            }
            int i7 = ColorUtilsCompanion;
            int i8 = i7 + 49;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            int i10 = i7 + 57;
            FlutterError = i10 % 128;
            if (i10 % 2 == 0) {
                return false;
            }
            throw null;
        }
    }

    public /* synthetic */ SearchAssetState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
