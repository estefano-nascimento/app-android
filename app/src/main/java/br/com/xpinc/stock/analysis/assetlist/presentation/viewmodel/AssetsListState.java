package br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel;

import br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/AssetsListState;", "", "<init>", "()V", "Loading", "Empty", "Success", "Update", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/AssetsListState$Empty;", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/AssetsListState$Loading;", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/AssetsListState$Success;", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/AssetsListState$Update;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AssetsListState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/AssetsListState$Loading;", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/AssetsListState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Loading extends AssetsListState {
        private static int ColorUtilsCompanion = 1;
        public static final Loading INSTANCE = new Loading();
        private static int IsEnabledMessage;

        private Loading() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 19;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 62 / 0;
            }
        }
    }

    private AssetsListState() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/AssetsListState$Empty;", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/AssetsListState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Empty extends AssetsListState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 49;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/AssetsListState$Success;", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/AssetsListState;", "", "Lbr/com/xpinc/stock/analysis/assetlist/domain/model/StockAssetItemVO;", "p0", "<init>", "(Ljava/util/List;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Ljava/util/List;", "()Ljava/util/List;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends AssetsListState {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final List<StockAssetItemVO> IsEnabledMessage;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<StockAssetItemVO> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.IsEnabledMessage = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<StockAssetItemVO> list = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Success(IsEnabledMessage=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 29;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 29;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.IsEnabledMessage.hashCode();
            int i4 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final List<StockAssetItemVO> ColorUtilsCompanion() {
            List<StockAssetItemVO> list;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 23;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                list = this.IsEnabledMessage;
                int i4 = 64 / 0;
            } else {
                list = this.IsEnabledMessage;
            }
            int i5 = i3 + 31;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return list;
            }
            throw null;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 81;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            if (this != p0) {
                if (p0 instanceof Success) {
                    return Intrinsics.areEqual(this.IsEnabledMessage, ((Success) p0).IsEnabledMessage);
                }
                int i5 = i3 + 111;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return false;
            }
            int i7 = i3 + 45;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/AssetsListState$Update;", "Lbr/com/xpinc/stock/analysis/assetlist/presentation/viewmodel/AssetsListState;", "Lbr/com/xpinc/stock/analysis/assetlist/domain/model/StockAssetItemVO;", "p0", "<init>", "(Lbr/com/xpinc/stock/analysis/assetlist/domain/model/StockAssetItemVO;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/analysis/assetlist/domain/model/StockAssetItemVO;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/analysis/assetlist/domain/model/StockAssetItemVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Update extends AssetsListState {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;
        private final StockAssetItemVO ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Update(StockAssetItemVO stockAssetItemVO) {
            super(null);
            Intrinsics.checkNotNullParameter(stockAssetItemVO, "");
            this.ColorUtilsCompanion = stockAssetItemVO;
        }

        public final String toString() {
            int i = 2 % 2;
            StockAssetItemVO stockAssetItemVO = this.ColorUtilsCompanion;
            StringBuilder sb = new StringBuilder("Update(ColorUtilsCompanion=");
            sb.append(stockAssetItemVO);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessage + 7;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 99;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                iHashCode = this.ColorUtilsCompanion.hashCode();
                int i3 = 42 / 0;
            } else {
                iHashCode = this.ColorUtilsCompanion.hashCode();
            }
            int i4 = ColorUtils + 65;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final StockAssetItemVO IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 115;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            StockAssetItemVO stockAssetItemVO = this.ColorUtilsCompanion;
            int i4 = i3 + 43;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return stockAssetItemVO;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                int i2 = ColorUtils + 23;
                IsEnabledMessage = i2 % 128;
                return i2 % 2 == 0;
            }
            if (!(p0 instanceof Update) || !Intrinsics.areEqual(this.ColorUtilsCompanion, ((Update) p0).ColorUtilsCompanion)) {
                return false;
            }
            int i3 = ColorUtils + 43;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return true;
        }
    }

    public /* synthetic */ AssetsListState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
