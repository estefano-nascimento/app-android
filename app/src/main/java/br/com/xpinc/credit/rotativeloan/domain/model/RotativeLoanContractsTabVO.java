package br.com.xpinc.credit.rotativeloan.domain.model;

import br.com.xpinc.credit.network.model.NetworkErrorType;
import br.com.xpinc.credit.rotativeloan.R;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsHomeModel;
import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001*BA\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JJ\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0011J\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b%\u0010\u0011R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010\u0014R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010(\u001a\u0004\b)\u0010\u0016"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO;", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO$State;", "state", "", "emptyTitle", "emptyMessage", "", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel$Contract;", "list", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO$State;IILjava/util/List;Lbr/com/xpinc/credit/network/model/NetworkErrorType;)V", "component1", "()Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO$State;", "component2", "()I", "component3", "component4", "()Ljava/util/List;", "component5", "()Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "copy", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO$State;IILjava/util/List;Lbr/com/xpinc/credit/network/model/NetworkErrorType;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO$State;", "getState", "I", "getEmptyTitle", "getEmptyMessage", "Ljava/util/List;", "getList", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "getError", "State"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RotativeLoanContractsTabVO {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final int emptyMessage;
    private final int emptyTitle;
    private final NetworkErrorType error;
    private final List<RotativeLoanContractsHomeModel.Contract> list;
    private final State state;

    public RotativeLoanContractsTabVO(State state, int i, int i2, List<RotativeLoanContractsHomeModel.Contract> list, NetworkErrorType networkErrorType) {
        Intrinsics.checkNotNullParameter(state, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.state = state;
        this.emptyTitle = i;
        this.emptyMessage = i2;
        this.list = list;
        this.error = networkErrorType;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RotativeLoanContractsTabVO(State state, int i, int i2, List list, NetworkErrorType networkErrorType, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        NetworkErrorType networkErrorType2 = null;
        if ((i3 & 1) != 0) {
            int i4 = IsEnabledMessage + 55;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                State state2 = State.LOADING;
                throw null;
            }
            state = State.LOADING;
            int i5 = 2 % 2;
        }
        if ((i3 & 2) != 0) {
            int i6 = ColorUtilsCompanion + 97;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            i = R.string.ArtificialStackFrames;
        }
        int i8 = i;
        if ((i3 & 4) != 0) {
            int i9 = IsEnabledMessage + 99;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            i2 = R.string.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        int i11 = i2;
        if ((i3 & 8) != 0) {
            list = CollectionsKt.emptyList();
            int i12 = ColorUtilsCompanion + 49;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
            int i14 = 2 % 2;
        }
        List list2 = list;
        if ((i3 & 16) != 0) {
            int i15 = ColorUtilsCompanion + 35;
            IsEnabledMessage = i15 % 128;
            int i16 = i15 % 2;
            int i17 = 2 % 2;
        } else {
            networkErrorType2 = networkErrorType;
        }
        this(state, i8, i11, list2, networkErrorType2);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO$State;", "", "<init>", "(Ljava/lang/String;I)V", "LOADING", "ERROR", "SUCCESS"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class State extends Enum<State> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;
        public static final State LOADING = new State("LOADING", 0);
        public static final State ERROR = new State("ERROR", 1);
        public static final State SUCCESS = new State("SUCCESS", 2);

        private State(String str, int i) {
            super(str, i);
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr$values);
            int i = ColorUtils + 11;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }

        public static State valueOf(String str) {
            int i = 2 % 2;
            int i2 = FlutterError + 111;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            State state = (State) Enum.valueOf(State.class, str);
            int i3 = IsEnabledMessage + 53;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return state;
            }
            throw null;
        }

        public static State[] values() {
            int i = 2 % 2;
            int i2 = FlutterError + 45;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            State[] stateArr = (State[]) $VALUES.clone();
            int i3 = FlutterError + 123;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 13 / 0;
            }
            return stateArr;
        }

        public static EnumEntries<State> getEntries() {
            int i = 2 % 2;
            int i2 = FlutterError + 61;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            EnumEntries<State> enumEntries = $ENTRIES;
            int i4 = i3 + 55;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return enumEntries;
        }

        private static final /* synthetic */ State[] $values() {
            int i = 2 % 2;
            int i2 = FlutterError + 105;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return new State[]{LOADING, ERROR, SUCCESS};
            }
            State[] stateArr = new State[2];
            stateArr[0] = LOADING;
            stateArr[1] = ERROR;
            stateArr[2] = SUCCESS;
            return stateArr;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        State state = this.state;
        int i2 = this.emptyTitle;
        int i3 = this.emptyMessage;
        List<RotativeLoanContractsHomeModel.Contract> list = this.list;
        NetworkErrorType networkErrorType = this.error;
        StringBuilder sb = new StringBuilder("RotativeLoanContractsTabVO(state=");
        sb.append(state);
        sb.append(", emptyTitle=");
        sb.append(i2);
        sb.append(", emptyMessage=");
        sb.append(i3);
        sb.append(", list=");
        sb.append(list);
        sb.append(", error=");
        sb.append(networkErrorType);
        sb.append(")");
        String string = sb.toString();
        int i4 = IsEnabledMessage + 57;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.state.hashCode();
        int i4 = this.emptyTitle;
        int i5 = this.emptyMessage;
        int iHashCode3 = this.list.hashCode();
        NetworkErrorType networkErrorType = this.error;
        if (networkErrorType == null) {
            int i6 = IsEnabledMessage + 115;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode = 0;
        } else {
            iHashCode = networkErrorType.hashCode();
        }
        return (((((((iHashCode2 * 31) + i4) * 31) + i5) * 31) + iHashCode3) * 31) + iHashCode;
    }

    public final State getState() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.state;
        }
        throw null;
    }

    public final List<RotativeLoanContractsHomeModel.Contract> getList() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<RotativeLoanContractsHomeModel.Contract> list = this.list;
        int i5 = i3 + 89;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 11 / 0;
        }
        return list;
    }

    public final NetworkErrorType getError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.error;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getEmptyTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.emptyTitle;
        int i6 = i2 + 111;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getEmptyMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.emptyMessage;
        if (i3 == 0) {
            int i5 = 32 / 0;
        }
        return i4;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 27;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof RotativeLoanContractsTabVO)) {
            int i3 = IsEnabledMessage + 39;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        RotativeLoanContractsTabVO rotativeLoanContractsTabVO = (RotativeLoanContractsTabVO) other;
        if (this.state != rotativeLoanContractsTabVO.state) {
            int i5 = IsEnabledMessage + 121;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (this.emptyTitle != rotativeLoanContractsTabVO.emptyTitle) {
            int i7 = IsEnabledMessage + 21;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.emptyMessage != rotativeLoanContractsTabVO.emptyMessage) {
            int i9 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.list, rotativeLoanContractsTabVO.list)) {
            int i11 = IsEnabledMessage + 97;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.error, rotativeLoanContractsTabVO.error)) {
            return true;
        }
        int i13 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i13 % 128;
        int i14 = i13 % 2;
        return false;
    }

    public final RotativeLoanContractsTabVO copy(State state, int emptyTitle, int emptyMessage, List<RotativeLoanContractsHomeModel.Contract> list, NetworkErrorType networkErrorType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        Intrinsics.checkNotNullParameter(list, "");
        RotativeLoanContractsTabVO rotativeLoanContractsTabVO = new RotativeLoanContractsTabVO(state, emptyTitle, emptyMessage, list, networkErrorType);
        int i2 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanContractsTabVO;
    }

    public final NetworkErrorType component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 27;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        NetworkErrorType networkErrorType = this.error;
        int i5 = i2 + 13;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 43 / 0;
        }
        return networkErrorType;
    }

    public final List<RotativeLoanContractsHomeModel.Contract> component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 93;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<RotativeLoanContractsHomeModel.Contract> list = this.list;
        int i5 = i2 + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 125;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.emptyMessage;
        int i6 = i2 + 75;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.emptyTitle;
        int i6 = i3 + 51;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final State component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        State state = this.state;
        int i5 = i3 + 11;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 68 / 0;
        }
        return state;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RotativeLoanContractsTabVO copy$default(RotativeLoanContractsTabVO rotativeLoanContractsTabVO, State state, int i, int i2, List list, NetworkErrorType networkErrorType, int i3, Object obj) {
        int i4 = 2 % 2;
        if ((i3 & 1) != 0) {
            int i5 = ColorUtilsCompanion + 41;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            state = rotativeLoanContractsTabVO.state;
        }
        State state2 = state;
        if ((i3 & 2) != 0) {
            int i7 = IsEnabledMessage + 73;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            i = rotativeLoanContractsTabVO.emptyTitle;
            if (i8 != 0) {
                int i9 = 41 / 0;
            }
        }
        int i10 = i;
        if ((i3 & 4) != 0) {
            i2 = rotativeLoanContractsTabVO.emptyMessage;
        }
        int i11 = i2;
        Object obj2 = null;
        if ((i3 & 8) != 0) {
            int i12 = IsEnabledMessage + 17;
            ColorUtilsCompanion = i12 % 128;
            if (i12 % 2 != 0) {
                List<RotativeLoanContractsHomeModel.Contract> list2 = rotativeLoanContractsTabVO.list;
                obj2.hashCode();
                throw null;
            }
            list = rotativeLoanContractsTabVO.list;
        }
        List list3 = list;
        if ((i3 & 16) != 0) {
            int i13 = ColorUtilsCompanion + 55;
            IsEnabledMessage = i13 % 128;
            if (i13 % 2 == 0) {
                NetworkErrorType networkErrorType2 = rotativeLoanContractsTabVO.error;
                throw null;
            }
            networkErrorType = rotativeLoanContractsTabVO.error;
        }
        return rotativeLoanContractsTabVO.copy(state2, i10, i11, list3, networkErrorType);
    }

    public RotativeLoanContractsTabVO() {
        this(null, 0, 0, null, null, 31, null);
    }
}
