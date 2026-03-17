package br.com.xpinc.mobile.soma.cells.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/model/StepActionVO;", "", "<init>", "()V", "ArrowAction", "NoneAction", "LinkTextAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class StepActionVO {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/model/StepActionVO$ArrowAction;", "Lbr/com/xpinc/mobile/soma/cells/model/StepActionVO;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class ArrowAction extends StepActionVO {
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/model/StepActionVO$NoneAction;", "Lbr/com/xpinc/mobile/soma/cells/model/StepActionVO;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class NoneAction extends StepActionVO {
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/mobile/soma/cells/model/StepActionVO$LinkTextAction;", "Lbr/com/xpinc/mobile/soma/cells/model/StepActionVO;", "", "action", "", "actionRes", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "Ljava/lang/String;", "getAction", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getActionRes", "()Ljava/lang/Integer;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static class LinkTextAction extends StepActionVO {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;
        private final String action;
        private final Integer actionRes;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ LinkTextAction(String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
            str = (i & 1) != 0 ? null : str;
            if ((i & 2) != 0) {
                int i2 = IsEnabledMessage + 109;
                int i3 = i2 % 128;
                ColorUtils = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 101;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                int i7 = 2 % 2;
                num = null;
            }
            this(str, num);
        }

        public LinkTextAction(String str, Integer num) {
            this.action = str;
            this.actionRes = num;
        }

        public final Integer getActionRes() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 119;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            Integer num = this.actionRes;
            int i5 = i2 + 105;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return num;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getAction() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtils + 25;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 != 0) {
                str = this.action;
                int i4 = 36 / 0;
            } else {
                str = this.action;
            }
            int i5 = i3 + 43;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            throw null;
        }

        public LinkTextAction() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }
    }
}
