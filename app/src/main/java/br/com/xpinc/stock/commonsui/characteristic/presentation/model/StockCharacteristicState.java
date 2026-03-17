package br.com.xpinc.stock.commonsui.characteristic.presentation.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/stock/commonsui/characteristic/presentation/model/StockCharacteristicState;", "", "<init>", "()V", "Empty", "Success", "Lbr/com/xpinc/stock/commonsui/characteristic/presentation/model/StockCharacteristicState$Empty;", "Lbr/com/xpinc/stock/commonsui/characteristic/presentation/model/StockCharacteristicState$Success;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StockCharacteristicState {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commonsui/characteristic/presentation/model/StockCharacteristicState$Empty;", "Lbr/com/xpinc/stock/commonsui/characteristic/presentation/model/StockCharacteristicState;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Empty extends StockCharacteristicState {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        public static final Empty INSTANCE = new Empty();

        private Empty() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 101;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                int i2 = 68 / 0;
            }
        }
    }

    private StockCharacteristicState() {
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/commonsui/characteristic/presentation/model/StockCharacteristicState$Success;", "Lbr/com/xpinc/stock/commonsui/characteristic/presentation/model/StockCharacteristicState;", "", "Lbr/com/xpinc/stock/commonsui/characteristic/presentation/model/StockCharacteristicUIModel;", "list", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/stock/commonsui/characteristic/presentation/model/StockCharacteristicState$Success;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getList"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Success extends StockCharacteristicState {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final List<StockCharacteristicUIModel> list;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(List<StockCharacteristicUIModel> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "");
            this.list = list;
        }

        public final String toString() {
            int i = 2 % 2;
            List<StockCharacteristicUIModel> list = this.list;
            StringBuilder sb = new StringBuilder("Success(list=");
            sb.append(list);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 3;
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
            int i2 = IsEnabledMessage + 69;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.list.hashCode();
            int i4 = ColorUtilsCompanion + 119;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final List<StockCharacteristicUIModel> getList() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 45;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            List<StockCharacteristicUIModel> list = this.list;
            int i5 = i3 + 37;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtilsCompanion + 41;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            if (!(!Intrinsics.areEqual(this.list, ((Success) other).list))) {
                return true;
            }
            int i4 = ColorUtilsCompanion + 107;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final Success copy(List<StockCharacteristicUIModel> list) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(list, "");
            Success success = new Success(list);
            int i2 = IsEnabledMessage + 37;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return success;
        }

        public final List<StockCharacteristicUIModel> component1() {
            List<StockCharacteristicUIModel> list;
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 27;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                list = this.list;
                int i4 = 59 / 0;
            } else {
                list = this.list;
            }
            int i5 = i2 + 125;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, List list, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 107;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 57;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                list = success.list;
            }
            Success successCopy = success.copy(list);
            int i8 = IsEnabledMessage + 5;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return successCopy;
        }
    }

    public /* synthetic */ StockCharacteristicState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
