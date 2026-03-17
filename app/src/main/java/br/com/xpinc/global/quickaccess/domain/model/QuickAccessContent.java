package br.com.xpinc.global.quickaccess.domain.model;

import br.com.xpinc.global.quickaccess.data.service.model.QuickAccessVO;
import com.xpinc.soma.view.StateComponent;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f"}, d2 = {"Lbr/com/xpinc/global/quickaccess/domain/model/QuickAccessContent;", "Ljava/io/Serializable;", "Lcom/xpinc/soma/view/StateComponent$State;", "state", "", "errorMessage", "Lbr/com/xpinc/global/quickaccess/data/service/model/QuickAccessVO;", "shortcuts", "<init>", "(Lcom/xpinc/soma/view/StateComponent$State;Ljava/lang/String;Lbr/com/xpinc/global/quickaccess/data/service/model/QuickAccessVO;)V", "component1", "()Lcom/xpinc/soma/view/StateComponent$State;", "component2", "()Ljava/lang/String;", "component3", "()Lbr/com/xpinc/global/quickaccess/data/service/model/QuickAccessVO;", "copy", "(Lcom/xpinc/soma/view/StateComponent$State;Ljava/lang/String;Lbr/com/xpinc/global/quickaccess/data/service/model/QuickAccessVO;)Lbr/com/xpinc/global/quickaccess/domain/model/QuickAccessContent;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lcom/xpinc/soma/view/StateComponent$State;", "getState", "Ljava/lang/String;", "getErrorMessage", "Lbr/com/xpinc/global/quickaccess/data/service/model/QuickAccessVO;", "getShortcuts"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuickAccessContent implements Serializable {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String errorMessage;
    private final QuickAccessVO shortcuts;
    private final StateComponent.State state;

    public QuickAccessContent(StateComponent.State state, String str, QuickAccessVO quickAccessVO) {
        Intrinsics.checkNotNullParameter(state, "");
        this.state = state;
        this.errorMessage = str;
        this.shortcuts = quickAccessVO;
    }

    public final String toString() {
        int i = 2 % 2;
        StateComponent.State state = this.state;
        String str = this.errorMessage;
        QuickAccessVO quickAccessVO = this.shortcuts;
        StringBuilder sb = new StringBuilder("QuickAccessContent(state=");
        sb.append(state);
        sb.append(", errorMessage=");
        sb.append(str);
        sb.append(", shortcuts=");
        sb.append(quickAccessVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int iHashCode = this.state.hashCode();
        String str = this.errorMessage;
        int iHashCode2 = 0;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        QuickAccessVO quickAccessVO = this.shortcuts;
        if (quickAccessVO != null) {
            iHashCode2 = quickAccessVO.hashCode();
            int i2 = IsEnabledMessageCompanion + 35;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 / 4;
            }
        }
        int i4 = (((iHashCode * 31) + iHashCode3) * 31) + iHashCode2;
        int i5 = FlutterError + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final StateComponent.State getState() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StateComponent.State state = this.state;
        int i5 = i2 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return state;
        }
        throw null;
    }

    public final QuickAccessVO getShortcuts() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 125;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        QuickAccessVO quickAccessVO = this.shortcuts;
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return quickAccessVO;
    }

    public final String getErrorMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 87;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.errorMessage;
        int i5 = i2 + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 51;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (other instanceof QuickAccessContent) {
            QuickAccessContent quickAccessContent = (QuickAccessContent) other;
            return this.state == quickAccessContent.state && Intrinsics.areEqual(this.errorMessage, quickAccessContent.errorMessage) && !(Intrinsics.areEqual(this.shortcuts, quickAccessContent.shortcuts) ^ true);
        }
        int i4 = IsEnabledMessageCompanion + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final QuickAccessContent copy(StateComponent.State state, String errorMessage, QuickAccessVO shortcuts) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(state, "");
        QuickAccessContent quickAccessContent = new QuickAccessContent(state, errorMessage, shortcuts);
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return quickAccessContent;
    }

    public final QuickAccessVO component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 93;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        QuickAccessVO quickAccessVO = this.shortcuts;
        int i4 = i2 + 91;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return quickAccessVO;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.errorMessage;
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final StateComponent.State component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StateComponent.State state = this.state;
        int i4 = i2 + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return state;
    }

    public static /* synthetic */ QuickAccessContent copy$default(QuickAccessContent quickAccessContent, StateComponent.State state, String str, QuickAccessVO quickAccessVO, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 31;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            state = quickAccessContent.state;
        }
        if ((i & 2) != 0) {
            str = quickAccessContent.errorMessage;
        }
        if ((i & 4) != 0) {
            quickAccessVO = quickAccessContent.shortcuts;
            int i6 = i3 + 35;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return quickAccessContent.copy(state, str, quickAccessVO);
    }
}
